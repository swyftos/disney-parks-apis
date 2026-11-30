package v9;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class j extends u9.a {
    private final JsReplyProxyBoundaryInterface a;

    public j(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.a = jsReplyProxyBoundaryInterface;
    }

    public static /* synthetic */ Object b(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        return new j(jsReplyProxyBoundaryInterface);
    }

    public static j c(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) mo0.a.a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (j) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: v9.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.b(jsReplyProxyBoundaryInterface);
            }
        });
    }

    @Override // u9.a
    public void a(String str) {
        if (!r.V.c()) {
            throw r.a();
        }
        this.a.postMessage(str);
    }
}
