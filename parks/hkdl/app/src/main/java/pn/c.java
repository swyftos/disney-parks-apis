package pn;

import android.os.Handler;
import android.os.Looper;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lpn/c;", "", "<init>", "()V", "", "Ljava/net/HttpCookie;", "cookies", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "", "g", "(Ljava/util/List;Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Landroid/webkit/CookieManager;", "cookieManager", "c", "(Landroid/webkit/CookieManager;)V", "", "cookieList", "e", "(Ljava/util/List;)V", "", "swid", "b", "(Ljava/lang/String;Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Ljava/lang/Runnable;", "runnable", "f", "(Ljava/lang/Runnable;)V", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHybridUtilities.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridUtilities.kt\ncom/disney/wdpro/commerce_hybrid_ui/dine/utils/HybridUtilities\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
public final class c {
    public static final c INSTANCE = new c();

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Boolean bool) {
    }

    private final void g(List<HttpCookie> cookies, HybridCoordinator coordinator) {
        SSOPlugin sSOPlugin;
        CookiePlugin cookiePlugin;
        List<HttpCookie> cookies2 = (coordinator == null || (cookiePlugin = coordinator.getCookiePlugin()) == null) ? null : cookiePlugin.getCookies();
        if (cookies2 == null) {
            cookies2 = new ArrayList<>();
        }
        e(cookies2);
        cookies2.addAll(cookies);
        if (coordinator == null || (sSOPlugin = coordinator.getSSOPlugin()) == null) {
            return;
        }
        sSOPlugin.setCookies(cookies2);
    }

    public final void b(String swid, HybridCoordinator coordinator) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpCookie("SWID", swid));
        g(arrayList, coordinator);
    }

    public final void c(CookieManager cookieManager) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        cookieManager.removeAllCookies(new ValueCallback() { // from class: pn.b
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                c.d((Boolean) obj);
            }
        });
        cookieManager.flush();
    }

    public final void e(List<HttpCookie> cookieList) {
        Intrinsics.checkNotNullParameter(cookieList, "cookieList");
        Iterator<HttpCookie> it = cookieList.iterator();
        while (it.hasNext()) {
            HttpCookie next = it.next();
            if (Intrinsics.areEqual(next.getName(), "pep_jwt_token") || Intrinsics.areEqual(next.getName(), "SESSION_TIMEOUT")) {
                it.remove();
            }
        }
    }

    public final void f(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            new Handler(Looper.getMainLooper()).post(runnable);
        } else {
            runnable.run();
        }
    }
}
