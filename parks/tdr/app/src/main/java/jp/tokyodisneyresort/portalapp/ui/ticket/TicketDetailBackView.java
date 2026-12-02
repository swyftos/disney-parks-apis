package jp.tokyodisneyresort.portalapp.ui.ticket;

import Ka.l;
import O7.N;
import O7.y0;
import U7.C1940p;
import U7.d1;
import U7.e1;
import U7.l1;
import U7.q1;
import U7.t1;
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
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailBackView;
import jp.tokyodisneyresort.portalapp.ui.webview.WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p052ra.J;
import p058ta.n;
import p068wa.C1682t;
import p068wa.P0;
import p079za.G;
import p079za.q;
import p079za.w;
import x7.v3;

/* JADX INFO: compiled from: TicketDetailBackView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 22\u00020\u0001:\u00013B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R6\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u00101\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailBackView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "Lza/G;", "setUseDateAndAvailablePark", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "onDetachedFromWindow", "()V", "animRes", "startVisibility", "endVisibility", "J", "(III)V", "Lx7/v3;", "y", "Lx7/v3;", "binding", "Lkotlin/Function0;", "value", "z", "LKa/a;", "getOnClickLister", "()LKa/a;", "setOnClickLister", "(LKa/a;)V", "onClickLister", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "getTicketGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "ticketGroup", "B", "I", "getSelectedTicketPosition", "()I", "setSelectedTicketPosition", "(I)V", "selectedTicketPosition", "C", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TicketDetailBackView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int selectedTicketPosition;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final v3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Ka.a<G> onClickLister;

    /* JADX INFO: compiled from: TicketDetailBackView.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailBackView$a", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "view", "Landroid/webkit/WebResourceRequest;", "request", "", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z", "", "url", "Lza/G;", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends WebViewClient {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final G b(TicketDetailBackView ticketDetailBackView, Intent intent) {
            C1346t.f(intent, "intent");
            q1.v(ticketDetailBackView, intent);
            return G.a;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            TicketDetailBackView.this.binding.x.scrollTo(0, 0);
        }

        /* JADX WARN: Type inference failed for: r11v2, types: [android.view.View, jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailBackView] */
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
                final ?? r11 = TicketDetailBackView.this;
                P0 p0 = P0.a;
                Context context = r11.getContext();
                C1346t.e(context, "getContext(...)");
                p0.k(context, url, new l() { // from class: ra.A
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return TicketDetailBackView.a.b(r11, (Intent) obj);
                    }
                });
                return true;
            }
            Uri url3 = request.getUrl();
            if (url3 == null || (strB = l1.b(url3)) == null) {
                strB = "";
            }
            String strH = s.H(strB, "webview://", "", false, 4, null);
            for (y0 y0Var2 : y0.values()) {
                if (C1346t.a(y0Var2.b(), strH)) {
                    y0Var = y0Var2;
                    break;
                }
            }
            if (y0Var != null) {
                ConstraintLayout constraintLayout = TicketDetailBackView.this;
                WebViewActivity.Companion companion = WebViewActivity.INSTANCE;
                Context context2 = constraintLayout.getContext();
                C1346t.e(context2, "getContext(...)");
                q1.v(constraintLayout, WebViewActivity.Companion.b(companion, context2, U7.y0.a(y0Var), false, n.c.b, 4, null));
            } else {
                P0 p1 = P0.a;
                Context context3 = TicketDetailBackView.this.getContext();
                C1346t.e(context3, "getContext(...)");
                p1.p(context3);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: TicketDetailBackView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketDetailBackView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I() {
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void K(TicketDetailBackView ticketDetailBackView, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = ticketDetailBackView.getVisibility();
        }
        if ((i4 & 4) != 0) {
            i3 = i2;
        }
        ticketDetailBackView.J(i, i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUseDateAndAvailablePark(TicketGroupTicketV3 ticket) {
        Date dateZm;
        TicketInfoV7 ticketInfoV7Bn;
        Date dateZn;
        q qVarA;
        this.binding.y.removeAllViews();
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 == null || (dateZm = ticketGroupV3.Zm()) == null || (ticketInfoV7Bn = ticket.bn()) == null || (dateZn = ticketInfoV7Bn.zn()) == null) {
            return;
        }
        if (e1.s(ticketInfoV7Bn)) {
            ConstraintLayout useDateAndSelectedPark = this.binding.J;
            C1346t.e(useDateAndSelectedPark, "useDateAndSelectedPark");
            useDateAndSelectedPark.setVisibility(!ticketInfoV7Bn.cn().isEmpty() ? 0 : 8);
            for (AvailablePark availablePark : ticketInfoV7Bn.cn()) {
                Context context = getContext();
                C1346t.e(context, "getContext(...)");
                J j = new J(context, null, 2, null);
                Date dateA = C1940p.a(dateZn, availablePark.bn() - 1);
                C1346t.c(availablePark);
                j.a(dateA, availablePark);
                this.binding.y.addView(j);
            }
            return;
        }
        W wQn = ticketInfoV7Bn.qn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wQn) {
            if (C1940p.l(((SpecifiedUseDate) obj).an(), dateZm)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((SpecifiedUseDate) it.next()).K6());
        }
        N n = (N) C1321q.n0(arrayList2);
        int i = n == null ? -1 : c.a[n.ordinal()];
        if (i == 1) {
            qVarA = w.a(Boolean.TRUE, Boolean.FALSE);
        } else if (i == 2) {
            qVarA = w.a(Boolean.FALSE, Boolean.TRUE);
        } else if (i != 3) {
            qVarA = w.a(Boolean.valueOf(e1.F(ticketInfoV7Bn)), Boolean.valueOf(e1.G(ticketInfoV7Bn)));
        } else {
            Boolean bool = Boolean.FALSE;
            qVarA = w.a(bool, bool);
        }
        boolean zBooleanValue = ((Boolean) qVarA.a()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) qVarA.b()).booleanValue();
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        J j2 = new J(context2, null, 2, null);
        j2.b(dateZm, zBooleanValue, zBooleanValue2);
        this.binding.y.addView(j2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J(int animRes, int startVisibility, int endVisibility) {
        q1.H(this, animRes, startVisibility, endVisibility, null, null, 24, null);
        this.binding.x.scrollTo(0, 0);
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

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        WebView webViewAnnotation = this.binding.K;
        C1346t.e(webViewAnnotation, "webViewAnnotation");
        t1.a(webViewAnnotation);
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public final void setOnClickLister(Ka.a<G> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.onClickLister, value)) {
            return;
        }
        this.onClickLister = value;
        ImageButton buttonMoveToFront = this.binding.w;
        C1346t.e(buttonMoveToFront, "buttonMoveToFront");
        buttonMoveToFront.setOnClickListener(new X(value));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setSelectedTicketPosition(int i) {
        W wAn;
        TicketGroupTicketV3 ticketGroupTicketV3;
        String strA;
        String strZm;
        Date dateGn;
        Integer numTn;
        if (this.selectedTicketPosition == i) {
            return;
        }
        this.selectedTicketPosition = i;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 == null || (wAn = ticketGroupV3.an()) == null || (ticketGroupTicketV3 = (TicketGroupTicketV3) wAn.get(i)) == null) {
            return;
        }
        TicketInfoV7 ticketInfoV7Bn = ticketGroupTicketV3.bn();
        TextView textBuyerName = this.binding.A;
        C1346t.e(textBuyerName, "textBuyerName");
        d1.j(textBuyerName, ticketInfoV7Bn != null ? ticketInfoV7Bn.dn() : null);
        TextView textBuyerNameTitle = this.binding.B;
        C1346t.e(textBuyerNameTitle, "textBuyerNameTitle");
        TextView textBuyerName2 = this.binding.A;
        C1346t.e(textBuyerName2, "textBuyerName");
        textBuyerNameTitle.setVisibility(textBuyerName2.getVisibility() == 0 ? 0 : 8);
        TextView textTicketType = this.binding.F;
        C1346t.e(textTicketType, "textTicketType");
        d1.j(textTicketType, ticketInfoV7Bn != null ? ticketInfoV7Bn.oe() : null);
        this.binding.C.setText(ticketInfoV7Bn != null ? e1.f(ticketInfoV7Bn) : null);
        ImageView parkEnterSecurityImage = this.binding.z;
        C1346t.e(parkEnterSecurityImage, "parkEnterSecurityImage");
        parkEnterSecurityImage.setVisibility(ticketInfoV7Bn != null ? C1346t.a(ticketInfoV7Bn.kn(), Boolean.TRUE) : false ? 0 : 8);
        setUseDateAndAvailablePark(ticketGroupTicketV3);
        TextView textTicketPrice = this.binding.D;
        C1346t.e(textTicketPrice, "textTicketPrice");
        d1.j(textTicketPrice, (ticketInfoV7Bn == null || (numTn = ticketInfoV7Bn.tn()) == null) ? null : getContext().getString(R.string.unit_yen, Integer.valueOf(numTn.intValue())));
        TextView textTicketPriceTitle = this.binding.E;
        C1346t.e(textTicketPriceTitle, "textTicketPriceTitle");
        TextView textTicketPrice2 = this.binding.D;
        C1346t.e(textTicketPrice2, "textTicketPrice");
        textTicketPriceTitle.setVisibility(textTicketPrice2.getVisibility() == 0 ? 0 : 8);
        TextView textUseValidDate = this.binding.H;
        C1346t.e(textUseValidDate, "textUseValidDate");
        if (ticketInfoV7Bn == null || (dateGn = ticketInfoV7Bn.gn()) == null) {
            strA = null;
        } else {
            String string = getContext().getString(R.string.label_date_format_5);
            C1346t.e(string, "getString(...)");
            strA = M.a(dateGn, string);
        }
        d1.j(textUseValidDate, strA);
        TextView textUseValidDateTitle = this.binding.I;
        C1346t.e(textUseValidDateTitle, "textUseValidDateTitle");
        TextView textUseValidDate2 = this.binding.H;
        C1346t.e(textUseValidDate2, "textUseValidDate");
        textUseValidDateTitle.setVisibility(textUseValidDate2.getVisibility() == 0 ? 0 : 8);
        if (ticketInfoV7Bn == null || (strZm = ticketInfoV7Bn.Zm()) == null) {
            this.binding.K.setVisibility(8);
            return;
        }
        this.binding.K.setVisibility(0);
        WebView webViewAnnotation = this.binding.K;
        C1346t.e(webViewAnnotation, "webViewAnnotation");
        t1.d(webViewAnnotation, strZm, null, 2, null);
    }

    public final void setTicketGroup(TicketGroupV3 ticketGroupV3) {
        this.ticketGroup = ticketGroupV3;
    }

    public /* synthetic */ TicketDetailBackView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TicketDetailBackView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onClickLister = new Ka.a() { // from class: ra.z
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailBackView.I();
            }
        };
        this.selectedTicketPosition = -1;
        v3 v3VarE = f.e(LayoutInflater.from(context), R.layout.custom_ticket_detail_back, this, true);
        this.binding = v3VarE;
        WebView webViewAnnotation = v3VarE.K;
        C1346t.e(webViewAnnotation, "webViewAnnotation");
        t1.b(webViewAnnotation);
        WebView webViewAnnotation2 = v3VarE.K;
        C1346t.e(webViewAnnotation2, "webViewAnnotation");
        t1.e(webViewAnnotation2, R.dimen.webview_font_size);
        v3VarE.K.setWebChromeClient(new C1682t());
        v3VarE.K.setWebViewClient(new a());
    }
}
