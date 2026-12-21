package p017b2;

import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: WebViewGlueCommunicator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: compiled from: WebViewGlueCommunicator.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f22641a = new k(g.d().getWebkitToCompatConverter());
    }

    /* JADX INFO: compiled from: WebViewGlueCommunicator.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f22642a = g.a();
    }

    static i a() {
        try {
            return new j((WebViewProviderFactoryBoundaryInterface) Rb.a.a(WebViewProviderFactoryBoundaryInterface.class, b()));
        } catch (ClassNotFoundException unused) {
            return new c();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private static InvocationHandler b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, e()).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke(null, new Object[0]);
    }

    public static k c() {
        return a.f22641a;
    }

    public static i d() {
        return b.f22642a;
    }

    public static ClassLoader e() {
        return WebView.getWebViewClassLoader();
    }
}
