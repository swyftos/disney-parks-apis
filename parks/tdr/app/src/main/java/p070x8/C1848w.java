package p070x8;

import A8.EnumC0271f;
import D8.C0301c;
import U7.C1938o;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;
import v8.b;

/* JADX INFO: renamed from: x8.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditInfoScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nJA\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0014\u0010\nJ\u0019\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u0019\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lx8/w;", "", "LN7/a;", "creditLogic", "<init>", "(LN7/a;)V", "Lkotlin/Function0;", "Lw8/h;", "LD8/c;", "n", "()LKa/a;", "Lta/a;", "creditStep", "", "cardNumber", "cardHolder", "expiryDate", "securityCode", "l", "(Lta/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LKa/a;", "j", "f", "h", "a", "LN7/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1848w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final N7.a creditLogic;

    /* JADX INFO: renamed from: x8.w$a */
    /* JADX INFO: compiled from: CreditInfoScreenActionCreator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p058ta.a.values().length];
            try {
                iArr[p058ta.a.CREDIT_ADD_STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public C1848w(N7.a creditLogic) {
        C1346t.f(creditLogic, "creditLogic");
        this.creditLogic = creditLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h g() {
        return new h(new C0301c(null, false, null, null, false, false, null, 127, null), EnumC0271f.CLEAR_CARD_DELETED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h i() {
        return new h(new C0301c(null, false, null, null, false, false, null, 127, null), EnumC0271f.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h k(C1848w c1848w) {
        c1848w.creditLogic.b();
        return new h(new C0301c(null, false, new CreditCardResponse((String) null, (String) null, (String) null, 7, (C1338k) null), null, true, true, null, 73, null), EnumC0271f.DELETE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h m(String str, String str2, String str3, String str4, C1848w c1848w, p058ta.a aVar) {
        String strA = c1848w.creditLogic.d(new I7.a(str, str2, str3, str4, b.a.x(), "ja")).a();
        return new h(new C0301c(null, true, a.a[aVar.ordinal()] == 1 ? c1848w.creditLogic.a(strA) : c1848w.creditLogic.c(strA), aVar, true, false, null, 97, null), EnumC0271f.REGISTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o(C1848w c1848w) {
        CreditCardResponse creditCardResponseF = c1848w.creditLogic.f();
        return !C1938o.a(creditCardResponseF) ? new h(new C0301c(null, false, null, p058ta.a.CREDIT_CONFIRM_STEP, false, false, null, 117, null), EnumC0271f.INITIALIZE) : new h(new C0301c(null, true, creditCardResponseF, p058ta.a.CREDIT_CONFIRM_STEP, false, false, null, 113, null), EnumC0271f.INITIALIZE);
    }

    public final Ka.a<h<C0301c>> f() {
        return new Ka.a() { // from class: x8.s
            @Override // Ka.a
            public final Object invoke() {
                return C1848w.g();
            }
        };
    }

    public final Ka.a<h<C0301c>> h() {
        return new Ka.a() { // from class: x8.r
            @Override // Ka.a
            public final Object invoke() {
                return C1848w.i();
            }
        };
    }

    public final Ka.a<h<C0301c>> j() {
        return new Ka.a() { // from class: x8.v
            @Override // Ka.a
            public final Object invoke() {
                return C1848w.k(this.a);
            }
        };
    }

    public final Ka.a<h<C0301c>> l(final p058ta.a creditStep, final String cardNumber, final String cardHolder, final String expiryDate, final String securityCode) {
        C1346t.f(creditStep, "creditStep");
        C1346t.f(cardNumber, "cardNumber");
        C1346t.f(cardHolder, "cardHolder");
        C1346t.f(expiryDate, "expiryDate");
        C1346t.f(securityCode, "securityCode");
        return new Ka.a() { // from class: x8.u
            @Override // Ka.a
            public final Object invoke() {
                return C1848w.m(cardNumber, cardHolder, expiryDate, securityCode, this, creditStep);
            }
        };
    }

    public final Ka.a<h<C0301c>> n() {
        return new Ka.a() { // from class: x8.t
            @Override // Ka.a
            public final Object invoke() {
                return C1848w.o(this.a);
            }
        };
    }
}
