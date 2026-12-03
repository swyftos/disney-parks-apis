package p014c2;

import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: WebViewGlueCommunicator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: compiled from: WebViewGlueCommunicator.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f13758a = new k(g.d().getWebkitToCompatConverter());
    }

    /* JADX INFO: compiled from: WebViewGlueCommunicator.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f13759a = g.a();
    }

    static i a() {
        try {
            return new j((WebViewProviderFactoryBoundaryInterface) Rb.a.a(WebViewProviderFactoryBoundaryInterface.class, b()));
        } catch (ClassNotFoundException unused) {
            return new c();
        } catch (IllegalAccessException e5) {
            throw new RuntimeException(e5);
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException(e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    private static InvocationHandler b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, e()).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke(null, new Object[0]);
    }

    public static k c() {
        return a.f13758a;
    }

    public static i d() {
        return b.f13759a;
    }

    public static ClassLoader e() {
        return WebView.getWebViewClassLoader();
    }
}
