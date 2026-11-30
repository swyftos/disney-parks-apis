package com.contentsquare.android.api.bridge.xpf;

import android.webkit.WebView;
import bi.a;
import bi.h;
import com.contentsquare.android.api.bridge.xpf.XpfInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import t4.b;
import yj.d1;
import yj.gd;
import yj.ik;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/contentsquare/android/api/bridge/xpf/XpfInterface;", "", "<init>", "()V", "Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeInterface;", "externalBridge", "", "registerExternalBridge", "(Lcom/contentsquare/android/api/bridge/xpf/ExternalBridgeInterface;)V", "unregisterExternalBridge", "Landroid/webkit/WebView;", "webView", "", "id", "registerWebView", "(Landroid/webkit/WebView;J)V", "unregisterWebView", "(Landroid/webkit/WebView;)V", "Lbi/h;", "webViewIdProvider", "Lbi/h;", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class XpfInterface {
    public static final XpfInterface INSTANCE = new XpfInterface();
    private static final h webViewIdProvider = new h(null, 1, null);

    private XpfInterface() {
    }

    private final void registerExternalBridge(final ExternalBridgeInterface externalBridge) {
        d1.a.c(true, new b() { // from class: bi.e
            public final void accept(Object obj) {
                XpfInterface.registerExternalBridge$lambda$0(externalBridge, (ik) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerExternalBridge$lambda$0(ExternalBridgeInterface externalBridgeInterface, ik ikVar) {
        Intrinsics.checkNotNullParameter(externalBridgeInterface, "$externalBridge");
        uj.b bVarI = uj.b.i();
        a aVarC = bVarI != null ? bVarI.c() : null;
        if (aVarC != null) {
            aVarC.A(externalBridgeInterface);
        }
    }

    private final void registerWebView(WebView webView, long id) {
        h hVar = webViewIdProvider;
        hVar.b(webView, id);
        gd.c(webView, hVar);
    }

    private final void unregisterExternalBridge(final ExternalBridgeInterface externalBridge) {
        d1.a.c(true, new b() { // from class: bi.f
            public final void accept(Object obj) {
                XpfInterface.unregisterExternalBridge$lambda$1(externalBridge, (ik) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterExternalBridge$lambda$1(ExternalBridgeInterface externalBridgeInterface, ik ikVar) {
        Intrinsics.checkNotNullParameter(externalBridgeInterface, "$externalBridge");
        uj.b bVarI = uj.b.i();
        a aVarC = bVarI != null ? bVarI.c() : null;
        if (aVarC != null) {
            aVarC.C(externalBridgeInterface);
        }
    }

    private final void unregisterWebView(WebView webView) {
        webViewIdProvider.c(webView);
        gd.b(webView);
    }
}
