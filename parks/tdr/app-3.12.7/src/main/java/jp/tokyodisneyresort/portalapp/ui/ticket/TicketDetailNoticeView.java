package jp.tokyodisneyresort.portalapp.ui.ticket;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.ScrollView;
import androidx.databinding.f;
import java.util.Comparator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$style;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailNoticeView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5122z3;
import p285va.C5399t;
import p311xa.s1;
import p311xa.v1;
import p337za.G;

/* JADX INFO: compiled from: TicketDetailNoticeView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R6\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010-\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailNoticeView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onDetachedFromWindow", "()V", "animRes", "startVisibility", "endVisibility", "c", "(III)V", "Lt7/z3;", "a", "Lt7/z3;", "binding", "Lkotlin/Function0;", "value", "b", "LKa/a;", "getOnClickLister", "()LKa/a;", "setOnClickLister", "(LKa/a;)V", "onClickLister", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "Ljava/util/List;", "getTicketInfoList", "()Ljava/util/List;", "setTicketInfoList", "(Ljava/util/List;)V", "ticketInfoList", "d", "I", "getSelectedTicketPosition", "()I", "setSelectedTicketPosition", "(I)V", "selectedTicketPosition", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketDetailNoticeView extends ScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5122z3 binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickLister;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends TicketInfoV7> ticketInfoList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int selectedTicketPosition;

    /* JADX INFO: compiled from: TicketDetailNoticeView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailNoticeView$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "", "url", "Lza/G;", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            TicketDetailNoticeView.this.fullScroll(33);
            super.onPageFinished(view, url);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((TicketInfoV7) t10).zh(), ((TicketInfoV7) t11).zh());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketDetailNoticeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b() {
        return G.f62060a;
    }

    public static /* synthetic */ void d(TicketDetailNoticeView ticketDetailNoticeView, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = ticketDetailNoticeView.getVisibility();
        }
        if ((i13 & 4) != 0) {
            i12 = i11;
        }
        ticketDetailNoticeView.c(i10, i11, i12);
    }

    public final void c(int animRes, int startVisibility, int endVisibility) {
        s1.H(this, animRes, startVisibility, endVisibility, null, null, 24, null);
        fullScroll(33);
    }

    public final Ka.a<G> getOnClickLister() {
        return this.onClickLister;
    }

    public final int getSelectedTicketPosition() {
        return this.selectedTicketPosition;
    }

    public final List<TicketInfoV7> getTicketInfoList() {
        return this.ticketInfoList;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        WebView webViewNotice = this.binding.f54423x;
        C4448t.e(webViewNotice, "webViewNotice");
        v1.a(webViewNotice);
        super.onDetachedFromWindow();
    }

    public final void setOnClickLister(Ka.a<G> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.onClickLister, value)) {
            return;
        }
        this.onClickLister = value;
        ImageButton buttonMoveToFront = this.binding.f54422w;
        C4448t.e(buttonMoveToFront, "buttonMoveToFront");
        buttonMoveToFront.setOnClickListener(new Z(value));
    }

    public final void setSelectedTicketPosition(int i10) {
        if (this.selectedTicketPosition == i10) {
            return;
        }
        this.selectedTicketPosition = i10;
        String strPn = this.ticketInfoList.get(i10).Pn();
        if (strPn != null) {
            WebView webViewNotice = this.binding.f54423x;
            C4448t.e(webViewNotice, "webViewNotice");
            webViewNotice.setVisibility(0);
            WebView webViewNotice2 = this.binding.f54423x;
            C4448t.e(webViewNotice2, "webViewNotice");
            v1.d(webViewNotice2, strPn, null, 2, null);
        }
    }

    public final void setTicketInfoList(List<? extends TicketInfoV7> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.ticketInfoList, value)) {
            return;
        }
        this.ticketInfoList = C4423q.T0(value, new b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketDetailNoticeView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onClickLister = new Ka.a() { // from class: qa.G
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailNoticeView.b();
            }
        };
        this.ticketInfoList = C4423q.k();
        this.selectedTicketPosition = -1;
        AbstractC5122z3 abstractC5122z3 = (AbstractC5122z3) f.e(LayoutInflater.from(context), R$layout.custom_ticket_detail_notice, this, true);
        this.binding = abstractC5122z3;
        WebView webViewNotice = abstractC5122z3.f54423x;
        C4448t.e(webViewNotice, "webViewNotice");
        v1.b(webViewNotice);
        WebView webViewNotice2 = abstractC5122z3.f54423x;
        C4448t.e(webViewNotice2, "webViewNotice");
        v1.e(webViewNotice2, R$dimen.webview_font_size);
        abstractC5122z3.f54423x.setWebChromeClient(new C5399t());
        abstractC5122z3.f54423x.setWebViewClient(new a());
    }

    public /* synthetic */ TicketDetailNoticeView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R$style.ScrollBarNone : i10);
    }
}
