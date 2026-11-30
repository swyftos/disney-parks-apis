package lh0;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m3 {
    public static final Constructor a;
    public static final Constructor b;
    public static final Constructor c;
    public static final Method d;

    static {
        try {
            Class<?> cls = Class.forName("android.hardware.camera2.utils.TypeReference");
            d = cls.getMethod("createSpecializedTypeReference", Type.class);
            a = CameraCharacteristics.Key.class.getDeclaredConstructor(String.class, cls);
            b = CaptureRequest.Key.class.getDeclaredConstructor(String.class, cls);
            c = CaptureResult.Key.class.getDeclaredConstructor(String.class, cls);
        } catch (ClassNotFoundException e) {
            com.microblink.blinkcard.util.b.c(m3.class, e, "Failed to find desired class!", new Object[0]);
        } catch (NoSuchMethodException e2) {
            com.microblink.blinkcard.util.b.c(m3.class, e2, "Failed to find desired method!", new Object[0]);
        }
    }

    public static Object a(Object[] objArr) {
        Constructor constructor;
        if (objArr.length < 3) {
            throw new RuntimeException("Illegal arguments to createKey");
        }
        String str = (String) objArr[0];
        Type type = (Type) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        Method method = d;
        if (method == null) {
            com.microblink.blinkcard.util.b.b(m3.class, "Unable to invoke method createSpecializedTypeReference", new Object[0]);
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, type);
            if (iIntValue == 0) {
                Constructor constructor2 = a;
                if (constructor2 != null) {
                    return constructor2.newInstance(str, objInvoke);
                }
                return null;
            }
            if (iIntValue != 1) {
                if (iIntValue == 2 && (constructor = c) != null) {
                    return constructor.newInstance(str, objInvoke);
                }
                return null;
            }
            Constructor constructor3 = b;
            if (constructor3 != null) {
                return constructor3.newInstance(str, objInvoke);
            }
            return null;
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e) {
            com.microblink.blinkcard.util.b.c(m3.class, e, "Failed to invoke reflection method!", new Object[0]);
            return null;
        }
    }
}
