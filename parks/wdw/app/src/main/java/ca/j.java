package ca;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: loaded from: classes13.dex */
public class j extends ba.a {
    private final JsReplyProxyBoundaryInterface a;

    public j(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.a = jsReplyProxyBoundaryInterface;
    }

    public static /* synthetic */ Object b(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        return new j(jsReplyProxyBoundaryInterface);
    }

    public static j c(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) fq0.a.a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (j) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: ca.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return j.b(jsReplyProxyBoundaryInterface);
            }
        });
    }

    @Override // ba.a
    public void a(String str) {
        if (!r.V.c()) {
            throw r.a();
        }
        this.a.postMessage(str);
    }
}
