package com.abuyemen.plus;

import android.content.Context;

import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.firestore.FirebaseFirestoreException;

/** يحوّل أخطاء Firebase إلى رسائل واضحة تساعد على معرفة السبب. */
public final class Errors {
    private Errors() {}

    public static String describe(Context c, Exception e) {
        if (e instanceof FirebaseNetworkException) {
            return c.getString(R.string.network_error);
        }
        if (e instanceof FirebaseFirestoreException) {
            FirebaseFirestoreException.Code code = ((FirebaseFirestoreException) e).getCode();
            switch (code) {
                case PERMISSION_DENIED:
                    return c.getString(R.string.err_permission);
                case NOT_FOUND:
                    return c.getString(R.string.err_db_missing);
                case UNAVAILABLE:
                    return c.getString(R.string.err_unavailable);
                default:
                    return c.getString(R.string.err_generic, code.name());
            }
        }
        if (e instanceof FirebaseAuthException) {
            return c.getString(R.string.err_auth, ((FirebaseAuthException) e).getErrorCode());
        }
        return c.getString(R.string.err_generic, e == null ? "unknown" : e.getClass().getSimpleName());
    }
}
