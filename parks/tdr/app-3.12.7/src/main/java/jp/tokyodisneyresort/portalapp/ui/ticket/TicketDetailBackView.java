package jp.tokyodisneyresort.portalapp.ui.ticket;

import Ka.l;
import L7.N;
import L7.y0;
import Ua.s;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailBackView;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.O;
import jp.tokyodisneyresort.portalapp.utils.Z;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p220qa.J;
import p246sa.n;
import p256t7.AbstractC5069t3;
import p285va.C5399t;
import p285va.P0;
import p311xa.C5737p;
import p311xa.Z0;
import p311xa.f1;
import p311xa.g1;
import p311xa.n1;
import p311xa.s1;
import p311xa.v1;
import p337za.G;
import p337za.q;
import p337za.w;

/* JADX INFO: compiled from: TicketDetailBackView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 22\u00020\u0001:\u00013B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R6\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u00101\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailBackView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Lza/G;", "setUseDateAndAvailablePark", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "onDetachedFromWindow", "()V", "animRes", "startVisibility", "endVisibility", "K", "(III)V", "Lt7/t3;", "y", "Lt7/t3;", "binding", "Lkotlin/Function0;", "value", "z", "LKa/a;", "getOnClickLister", "()LKa/a;", "setOnClickLister", "(LKa/a;)V", "onClickLister", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "getTicketGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "ticketGroup", "B", "I", "getSelectedTicketPosition", "()I", "setSelectedTicketPosition", "(I)V", "selectedTicketPosition", "C", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketDetailBackView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private int selectedTicketPosition;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5069t3 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickLister;

    /* JADX INFO: compiled from: TicketDetailBackView.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailBackView$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "", "url", "Lza/G;", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends WebViewClient {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G b(TicketDetailBackView ticketDetailBackView, Intent intent) {
            C4448t.f(intent, "intent");
            s1.v(ticketDetailBackView, intent);
            return G.f62060a;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            TicketDetailBackView.this.binding.f54109x.scrollTo(0, 0);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri url;
            String strB;
            Uri url2;
            y0 y0Var = null;
            String scheme = (request == null || (url2 = request.getUrl()) == null) ? null : url2.getScheme();
            if (scheme == null || scheme.hashCode() != 1224424441 || !scheme.equals("webview")) {
                if (request == null || (url = request.getUrl()) == null) {
                    return super.shouldOverrideUrlLoading(view, request);
                }
                final TicketDetailBackView ticketDetailBackView = TicketDetailBackView.this;
                P0 p10 = P0.f57553a;
                Context context = ticketDetailBackView.getContext();
                C4448t.e(context, "getContext(...)");
                p10.k(context, url, new l() { // from class: qa.A
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return TicketDetailBackView.a.b(ticketDetailBackView, (Intent) obj);
                    }
                });
                return true;
            }
            Uri url3 = request.getUrl();
            if (url3 == null || (strB = n1.b(url3)) == null) {
                strB = "";
            }
            String strH = s.H(strB, "webview://", "", false, 4, null);
            for (y0 y0Var2 : y0.values()) {
                if (C4448t.a(y0Var2.getValue(), strH)) {
                    y0Var = y0Var2;
                    break;
                }
            }
            if (y0Var != null) {
                TicketDetailBackView ticketDetailBackView2 = TicketDetailBackView.this;
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Context context2 = ticketDetailBackView2.getContext();
                C4448t.e(context2, "getContext(...)");
                s1.v(ticketDetailBackView2, WebViewActivity.Companion.b(companion, context2, Z0.a(y0Var), false, n.c.f51690b, 4, null));
            } else {
                P0 p11 = P0.f57553a;
                Context context3 = TicketDetailBackView.this.getContext();
                C4448t.e(context3, "getContext(...)");
                p11.p(context3);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: TicketDetailBackView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46465a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N.TDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46465a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketDetailBackView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J() {
        return G.f62060a;
    }

    public static /* synthetic */ void L(TicketDetailBackView ticketDetailBackView, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = ticketDetailBackView.getVisibility();
        }
        if ((i13 & 4) != 0) {
            i12 = i11;
        }
        ticketDetailBackView.K(i10, i11, i12);
    }

    private final void setUseDateAndAvailablePark(TicketGroupTicketV3 ticket) {
        Date dateFn;
        TicketInfoV7 ticketInfoV7Hn;
        Date dateGo;
        q qVarA;
        this.binding.f54110y.removeAllViews();
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 == null || (dateFn = ticketGroupV3.Fn()) == null || (ticketInfoV7Hn = ticket.Hn()) == null || (dateGo = ticketInfoV7Hn.go()) == null) {
            return;
        }
        if (g1.s(ticketInfoV7Hn)) {
            ConstraintLayout useDateAndSelectedPark = this.binding.f54106J;
            C4448t.e(useDateAndSelectedPark, "useDateAndSelectedPark");
            useDateAndSelectedPark.setVisibility(!ticketInfoV7Hn.In().isEmpty() ? 0 : 8);
            for (AvailablePark availablePark : ticketInfoV7Hn.In()) {
                Context context = getContext();
                C4448t.e(context, "getContext(...)");
                J j10 = new J(context, null, 2, null);
                Date dateA = C5737p.a(dateGo, availablePark.Hn() - 1);
                C4448t.c(availablePark);
                j10.a(dateA, availablePark);
                this.binding.f54110y.addView(j10);
            }
            return;
        }
        W<SpecifiedUseDate> wWn = ticketInfoV7Hn.Wn();
        ArrayList arrayList = new ArrayList();
        for (SpecifiedUseDate specifiedUseDate : wWn) {
            if (C5737p.l(specifiedUseDate.Gn(), dateFn)) {
                arrayList.add(specifiedUseDate);
            }
        }
        ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((SpecifiedUseDate) it.next()).K6());
        }
        N n10 = (N) C4423q.n0(arrayList2);
        int i10 = n10 == null ? -1 : c.f46465a[n10.ordinal()];
        if (i10 == 1) {
            qVarA = w.a(Boolean.TRUE, Boolean.FALSE);
        } else if (i10 == 2) {
            qVarA = w.a(Boolean.FALSE, Boolean.TRUE);
        } else if (i10 != 3) {
            qVarA = w.a(Boolean.valueOf(g1.F(ticketInfoV7Hn)), Boolean.valueOf(g1.G(ticketInfoV7Hn)));
        } else {
            Boolean bool = Boolean.FALSE;
            qVarA = w.a(bool, bool);
        }
        boolean zBooleanValue = ((Boolean) qVarA.a()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) qVarA.b()).booleanValue();
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        J j11 = new J(context2, null, 2, null);
        j11.b(dateFn, zBooleanValue, zBooleanValue2);
        this.binding.f54110y.addView(j11);
    }

    public final void K(int animRes, int startVisibility, int endVisibility) {
        s1.H(this, animRes, startVisibility, endVisibility, null, null, 24, null);
        this.binding.f54109x.scrollTo(0, 0);
    }

    public final Ka.a<G> getOnClickLister() {
        return this.onClickLister;
    }

    public final int getSelectedTicketPosition() {
        return this.selectedTicketPosition;
    }

    public final TicketGroupV3 getTicketGroup() {
        return this.ticketGroup;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        WebView webViewAnnotation = this.binding.f54107K;
        C4448t.e(webViewAnnotation, "webViewAnnotation");
        v1.a(webViewAnnotation);
        super.onDetachedFromWindow();
    }

    public final void setOnClickLister(Ka.a<G> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.onClickLister, value)) {
            return;
        }
        this.onClickLister = value;
        ImageButton buttonMoveToFront = this.binding.f54108w;
        C4448t.e(buttonMoveToFront, "buttonMoveToFront");
        buttonMoveToFront.setOnClickListener(new Z(value));
    }

    public final void setSelectedTicketPosition(int i10) {
        W<TicketGroupTicketV3> wGn;
        TicketGroupTicketV3 ticketGroupTicketV3;
        String strA;
        String strFn;
        Date dateMn;
        Integer numZn;
        if (this.selectedTicketPosition == i10) {
            return;
        }
        this.selectedTicketPosition = i10;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 == null || (wGn = ticketGroupV3.Gn()) == null || (ticketGroupTicketV3 = wGn.get(i10)) == null) {
            return;
        }
        TicketInfoV7 ticketInfoV7Hn = ticketGroupTicketV3.Hn();
        TextView textBuyerName = this.binding.f54097A;
        C4448t.e(textBuyerName, "textBuyerName");
        f1.j(textBuyerName, ticketInfoV7Hn != null ? ticketInfoV7Hn.Jn() : null);
        TextView textBuyerNameTitle = this.binding.f54098B;
        C4448t.e(textBuyerNameTitle, "textBuyerNameTitle");
        TextView textBuyerName2 = this.binding.f54097A;
        C4448t.e(textBuyerName2, "textBuyerName");
        textBuyerNameTitle.setVisibility(textBuyerName2.getVisibility() == 0 ? 0 : 8);
        TextView textTicketType = this.binding.f54102F;
        C4448t.e(textTicketType, "textTicketType");
        f1.j(textTicketType, ticketInfoV7Hn != null ? ticketInfoV7Hn.De() : null);
        this.binding.f54099C.setText(ticketInfoV7Hn != null ? g1.f(ticketInfoV7Hn) : null);
        ImageView parkEnterSecurityImage = this.binding.f54111z;
        C4448t.e(parkEnterSecurityImage, "parkEnterSecurityImage");
        parkEnterSecurityImage.setVisibility(ticketInfoV7Hn != null ? C4448t.a(ticketInfoV7Hn.Qn(), Boolean.TRUE) : false ? 0 : 8);
        setUseDateAndAvailablePark(ticketGroupTicketV3);
        TextView textTicketPrice = this.binding.f54100D;
        C4448t.e(textTicketPrice, "textTicketPrice");
        f1.j(textTicketPrice, (ticketInfoV7Hn == null || (numZn = ticketInfoV7Hn.Zn()) == null) ? null : getContext().getString(R$string.unit_yen, Integer.valueOf(numZn.intValue())));
        TextView textTicketPriceTitle = this.binding.f54101E;
        C4448t.e(textTicketPriceTitle, "textTicketPriceTitle");
        TextView textTicketPrice2 = this.binding.f54100D;
        C4448t.e(textTicketPrice2, "textTicketPrice");
        textTicketPriceTitle.setVisibility(textTicketPrice2.getVisibility() == 0 ? 0 : 8);
        TextView textUseValidDate = this.binding.f54104H;
        C4448t.e(textUseValidDate, "textUseValidDate");
        if (ticketInfoV7Hn == null || (dateMn = ticketInfoV7Hn.Mn()) == null) {
            strA = null;
        } else {
            String string = getContext().getString(R$string.label_date_format_5);
            C4448t.e(string, "getString(...)");
            strA = O.a(dateMn, string);
        }
        f1.j(textUseValidDate, strA);
        TextView textUseValidDateTitle = this.binding.f54105I;
        C4448t.e(textUseValidDateTitle, "textUseValidDateTitle");
        TextView textUseValidDate2 = this.binding.f54104H;
        C4448t.e(textUseValidDate2, "textUseValidDate");
        textUseValidDateTitle.setVisibility(textUseValidDate2.getVisibility() == 0 ? 0 : 8);
        if (ticketInfoV7Hn == null || (strFn = ticketInfoV7Hn.Fn()) == null) {
            this.binding.f54107K.setVisibility(8);
            return;
        }
        this.binding.f54107K.setVisibility(0);
        WebView webViewAnnotation = this.binding.f54107K;
        C4448t.e(webViewAnnotation, "webViewAnnotation");
        v1.d(webViewAnnotation, strFn, null, 2, null);
    }

    public final void setTicketGroup(TicketGroupV3 ticketGroupV3) {
        this.ticketGroup = ticketGroupV3;
    }

    public /* synthetic */ TicketDetailBackView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketDetailBackView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onClickLister = new Ka.a() { // from class: qa.z
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailBackView.J();
            }
        };
        this.selectedTicketPosition = -1;
        AbstractC5069t3 abstractC5069t3 = (AbstractC5069t3) f.e(LayoutInflater.from(context), R$layout.custom_ticket_detail_back, this, true);
        this.binding = abstractC5069t3;
        WebView webViewAnnotation = abstractC5069t3.f54107K;
        C4448t.e(webViewAnnotation, "webViewAnnotation");
        v1.b(webViewAnnotation);
        WebView webViewAnnotation2 = abstractC5069t3.f54107K;
        C4448t.e(webViewAnnotation2, "webViewAnnotation");
        v1.e(webViewAnnotation2, R$dimen.webview_font_size);
        abstractC5069t3.f54107K.setWebChromeClient(new C5399t());
        abstractC5069t3.f54107K.setWebViewClient(new a());
    }
}
