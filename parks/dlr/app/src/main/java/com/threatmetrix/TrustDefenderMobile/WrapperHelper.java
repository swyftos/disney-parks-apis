package com.threatmetrix.TrustDefenderMobile;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
class WrapperHelper {
    private static final String TAG = "com.threatmetrix.TrustDefenderMobile.WrapperHelper";

    WrapperHelper() {
    }

    static Class getClass(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e) {
            LogInstrumentation.e(TAG, str + " getClass failed: ", e);
            return null;
        }
    }

    static Field getField(Class cls, String str) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException | Exception unused) {
            return null;
        }
    }

    static Method getMethod(Class cls, String str, Class... clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException | Exception unused) {
            return null;
        }
    }

    static Object getValue(Object obj, Field field) {
        if (obj != null && field != null) {
            try {
                return field.get(obj);
            } catch (IllegalAccessException | IllegalArgumentException | Exception unused) {
            }
        }
        return null;
    }

    static <T> T invoke(Object obj, Method method, Object... objArr) {
        T t;
        if (method != null) {
            boolean z = true;
            try {
                t = (T) method.invoke(obj, objArr);
                z = false;
            } catch (ClassCastException e) {
                LogInstrumentation.e(TAG, method.getName() + " invoke failed: ", e);
                t = null;
            } catch (IllegalAccessException e2) {
                LogInstrumentation.e(TAG, method.getName() + " invoke failed: ", e2);
                t = null;
            } catch (IllegalArgumentException e3) {
                LogInstrumentation.e(TAG, method.getName() + " invoke failed: ", e3);
                t = null;
            } catch (InvocationTargetException e4) {
                LogInstrumentation.e(TAG, method.getName() + " invoke failed: ", e4);
                t = null;
            } catch (Exception e5) {
                LogInstrumentation.e(TAG, method.getName() + " invoke failed: ", e5);
                t = null;
            }
            if (!z) {
                return t;
            }
        }
        return null;
    }
}
