package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import com.microblink.blinkcard.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class lIlIIlllII {
    public static final Constructor IlIllIlIIl;
    public static final Constructor IllIIIllII;
    public static final Method llIIIlllll;
    public static final Constructor llIIlIlIIl;

    static {
        try {
            Class<?> cls = Class.forName("android.hardware.camera2.utils.TypeReference");
            llIIIlllll = cls.getMethod("createSpecializedTypeReference", Type.class);
            llIIlIlIIl = CameraCharacteristics.Key.class.getDeclaredConstructor(String.class, cls);
            IlIllIlIIl = CaptureRequest.Key.class.getDeclaredConstructor(String.class, cls);
            IllIIIllII = CaptureResult.Key.class.getDeclaredConstructor(String.class, cls);
        } catch (ClassNotFoundException e) {
            Log.e(lIlIIlllII.class, e, "Failed to find desired class!", new Object[0]);
        } catch (NoSuchMethodException e2) {
            Log.e(lIlIIlllII.class, e2, "Failed to find desired method!", new Object[0]);
        }
    }

    public static Object llIIlIlIIl(Object[] objArr) {
        Constructor constructor;
        if (objArr.length < 3) {
            throw new RuntimeException("Illegal arguments to createKey");
        }
        String str = (String) objArr[0];
        Type type = (Type) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        Method method = llIIIlllll;
        if (method == null) {
            Log.e(lIlIIlllII.class, "Unable to invoke method createSpecializedTypeReference", new Object[0]);
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, type);
            if (iIntValue == 0) {
                Constructor constructor2 = llIIlIlIIl;
                if (constructor2 != null) {
                    return constructor2.newInstance(str, objInvoke);
                }
                return null;
            }
            if (iIntValue != 1) {
                if (iIntValue == 2 && (constructor = IllIIIllII) != null) {
                    return constructor.newInstance(str, objInvoke);
                }
                return null;
            }
            Constructor constructor3 = IlIllIlIIl;
            if (constructor3 != null) {
                return constructor3.newInstance(str, objInvoke);
            }
            return null;
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            Log.e(lIlIIlllII.class, e, "Failed to invoke reflection method!", new Object[0]);
            return null;
        }
    }
}
