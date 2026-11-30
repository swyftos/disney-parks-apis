package di;

import ak.q5;
import ak.x8;
import android.webkit.WebView;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0014"}, d2 = {"Ldi/h;", "Lak/x8;", "defaultWebViewIdProvider", "<init>", "(Lak/x8;)V", "Landroid/webkit/WebView;", "webView", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Landroid/webkit/WebView;)J", "id", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/webkit/WebView;J)V", "c", "(Landroid/webkit/WebView;)V", "Lak/x8;", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "registeredWebViewIds", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h implements x8 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final x8 defaultWebViewIdProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final WeakHashMap<WebView, Long> registeredWebViewIds;

    public h(@NotNull x8 x8Var) {
        Intrinsics.checkNotNullParameter(x8Var, "defaultWebViewIdProvider");
        this.defaultWebViewIdProvider = x8Var;
        this.registeredWebViewIds = new WeakHashMap<>();
    }

    @Override // ak.x8
    public long a(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Long l = this.registeredWebViewIds.get(webView);
        return l == null ? this.defaultWebViewIdProvider.a(webView) : l.longValue();
    }

    public final void b(@NotNull WebView webView, long id) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.registeredWebViewIds.put(webView, Long.valueOf(id));
    }

    public final void c(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.registeredWebViewIds.remove(webView);
    }

    public /* synthetic */ h(x8 x8Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new q5() : x8Var);
    }
}
