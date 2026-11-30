package v9;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class s {

    private static class a {
        static final w a = new w(s.d().getWebkitToCompatConverter());
    }

    private static class b {
        static final u a = s.a();
    }

    static u a() {
        try {
            return new v((WebViewProviderFactoryBoundaryInterface) mo0.a.a(WebViewProviderFactoryBoundaryInterface.class, b()));
        } catch (ClassNotFoundException unused) {
            return new h();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static InvocationHandler b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, e()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static w c() {
        return a.a;
    }

    public static u d() {
        return b.a;
    }

    public static ClassLoader e() {
        return d.a();
    }
}
