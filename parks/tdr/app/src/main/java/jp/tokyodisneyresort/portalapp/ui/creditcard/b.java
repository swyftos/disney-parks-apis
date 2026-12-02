package jp.tokyodisneyresort.portalapp.ui.creditcard;

import Ka.s;
import R8.H;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: CreditInfoPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00150%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*RF\u00105\u001a&\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00150,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R*\u0010@\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR.\u0010J\u001a\u0004\u0018\u00010D2\b\u0010>\u001a\u0004\u0018\u00010D8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/creditcard/b;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "getOnClickConfirmListener", "()Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;", "B", "(Ljp/tokyodisneyresort/portalapp/ui/creditcard/a$a;)V", "onClickConfirmListener", "Lkotlin/Function0;", "LKa/a;", "getOnClickBackLister", "()LKa/a;", "A", "(LKa/a;)V", "onClickBackLister", "Lkotlin/Function5;", "Lta/a;", "", "f", "LKa/s;", "getOnClickRegisterListener", "()LKa/s;", "C", "(LKa/s;)V", "onClickRegisterListener", "LR8/H;", "g", "LR8/H;", "v", "()LR8/H;", "setCurrentInputView", "(LR8/H;)V", "currentInputView", "value", "Z", "isCardExists", "()Z", "y", "(Z)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "getCreditCardResponse", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "z", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "creditCardResponse", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private a.InterfaceC0097a onClickConfirmListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Ka.a<G> onClickBackLister;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private s<? super p058ta.a, ? super String, ? super String, ? super String, ? super String, G> onClickRegisterListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private H currentInputView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isCardExists;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private CreditCardResponse creditCardResponse;

    public b(Context context) {
        C1346t.f(context, "context");
        this.context = context;
        this.onClickBackLister = new Ka.a() { // from class: R8.I
            @Override // Ka.a
            public final Object invoke() {
                return jp.tokyodisneyresort.portalapp.ui.creditcard.b.w();
            }
        };
        this.onClickRegisterListener = new s() { // from class: R8.J
            @Override // Ka.s
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return jp.tokyodisneyresort.portalapp.ui.creditcard.b.x((p058ta.a) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x(p058ta.a aVar, String str, String str2, String str3, String str4) {
        C1346t.f(aVar, "<unused var>");
        C1346t.f(str, "<unused var>");
        C1346t.f(str2, "<unused var>");
        C1346t.f(str3, "<unused var>");
        C1346t.f(str4, "<unused var>");
        return G.a;
    }

    public final void A(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickBackLister = aVar;
    }

    public final void B(a.InterfaceC0097a interfaceC0097a) {
        this.onClickConfirmListener = interfaceC0097a;
    }

    public final void C(s<? super p058ta.a, ? super String, ? super String, ? super String, ? super String, G> sVar) {
        C1346t.f(sVar, "<set-?>");
        this.onClickRegisterListener = sVar;
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        container.removeView((View) view);
    }

    public int d() {
        return 2;
    }

    public int e(Object object) {
        C1346t.f(object, "object");
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public Object h(ViewGroup container, int position) {
        ?? r1;
        C1346t.f(container, "container");
        if (position == p058ta.a.CREDIT_CONFIRM_STEP.getPosition()) {
            a aVar = new a(this.context, null, 0, 6, null);
            aVar.G(this.isCardExists);
            aVar.setCardInfo(this.creditCardResponse);
            aVar.setOnClickConfirmListener(this.onClickConfirmListener);
            r1 = aVar;
        } else {
            H h = new H(this.context, null, 0, 6, null);
            h.setCreditStep(this.isCardExists ? p058ta.a.CREDIT_EDIT_STEP : p058ta.a.CREDIT_ADD_STEP);
            h.setOnClickBackLister(this.onClickBackLister);
            h.setOnClickRegisterListener(this.onClickRegisterListener);
            r1 = h;
        }
        container.addView(r1);
        if (r1 instanceof H) {
            this.currentInputView = (H) r1;
        }
        return r1;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final H getCurrentInputView() {
        return this.currentInputView;
    }

    public final void y(boolean z) {
        if (this.isCardExists == z) {
            return;
        }
        this.isCardExists = z;
        j();
    }

    public final void z(CreditCardResponse creditCardResponse) {
        if (C1346t.a(this.creditCardResponse, creditCardResponse)) {
            return;
        }
        this.creditCardResponse = creditCardResponse;
        j();
    }
}
