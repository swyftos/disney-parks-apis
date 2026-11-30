package androidx.camera.core.internal.compat;

import android.media.ImageWriter;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import t4.j;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class ImageWriterCompatApi26Impl {
    private static final String TAG = "ImageWriterCompatApi26";
    private static Method sNewInstanceMethod;

    static {
        try {
            Class cls = Integer.TYPE;
            sNewInstanceMethod = ImageWriter.class.getMethod("newInstance", Surface.class, cls, cls);
        } catch (NoSuchMethodException unused) {
        }
    }

    private ImageWriterCompatApi26Impl() {
    }

    static ImageWriter newInstance(Surface surface, int i6, int i7) {
        try {
            return (ImageWriter) j.j(sNewInstanceMethod.invoke(null, surface, Integer.valueOf(i6), Integer.valueOf(i7)));
        } catch (IllegalAccessException | InvocationTargetException e7) {
            throw new RuntimeException("Unable to invoke newInstance(Surface, int, int) via reflection.", e7);
        }
    }
}
