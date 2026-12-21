package p296w8;

import C8.C0744c;
import F7.CardTokenForm;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p230r7.c;
import p283v8.i;
import p311xa.C5735o;
import p335z8.EnumC5799f;

/* JADX INFO: renamed from: w8.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditInfoScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\t\u0010\nJA\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0014\u0010\nJ\u0019\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0015\u0010\nJ\u0019\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lw8/w;", "", "LK7/a;", "creditLogic", "<init>", "(LK7/a;)V", "Lkotlin/Function0;", "Lv8/i;", "LC8/c;", "n", "()LKa/a;", "Lsa/a;", "creditStep", "", "cardNumber", "cardHolder", "expiryDate", "securityCode", "l", "(Lsa/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LKa/a;", "j", "f", "h", "a", "LK7/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5608w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final K7.a creditLogic;

    /* JADX INFO: renamed from: w8.w$a */
    /* JADX INFO: compiled from: CreditInfoScreenActionCreator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59663a;

        static {
            int[] iArr = new int[p246sa.a.values().length];
            try {
                iArr[p246sa.a.CREDIT_ADD_STEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f59663a = iArr;
        }
    }

    public C5608w(K7.a creditLogic) {
        C4448t.f(creditLogic, "creditLogic");
        this.creditLogic = creditLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i g() {
        return new i(new C0744c(null, false, null, null, false, false, null, 127, null), EnumC5799f.CLEAR_CARD_DELETED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i i() {
        return new i(new C0744c(null, false, null, null, false, false, null, 127, null), EnumC5799f.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i k(C5608w c5608w) throws IOException {
        c5608w.creditLogic.b();
        return new i(new C0744c(null, false, new CreditCardResponse(null, null, null, 7, null), null, true, true, null, 73, null), EnumC5799f.DELETE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i m(String str, String str2, String str3, String str4, C5608w c5608w, p246sa.a aVar) {
        String token = c5608w.creditLogic.d(new CardTokenForm(str, str2, str3, str4, c.f51053a.n(), "ja")).getToken();
        return new i(new C0744c(null, true, a.f59663a[aVar.ordinal()] == 1 ? c5608w.creditLogic.a(token) : c5608w.creditLogic.c(token), aVar, true, false, null, 97, null), EnumC5799f.REGISTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i o(C5608w c5608w) throws ServerErrorException {
        CreditCardResponse creditCardResponseF = c5608w.creditLogic.f();
        if (C5735o.a(creditCardResponseF)) {
            return new i(new C0744c(null, true, creditCardResponseF, p246sa.a.CREDIT_CONFIRM_STEP, false, false, null, 113, null), EnumC5799f.INITIALIZE);
        }
        return new i(new C0744c(null, false, null, p246sa.a.CREDIT_CONFIRM_STEP, false, false, null, 117, null), EnumC5799f.INITIALIZE);
    }

    public final Ka.a<i<C0744c>> f() {
        return new Ka.a() { // from class: w8.s
            @Override // Ka.a
            public final Object invoke() {
                return C5608w.g();
            }
        };
    }

    public final Ka.a<i<C0744c>> h() {
        return new Ka.a() { // from class: w8.r
            @Override // Ka.a
            public final Object invoke() {
                return C5608w.i();
            }
        };
    }

    public final Ka.a<i<C0744c>> j() {
        return new Ka.a() { // from class: w8.v
            @Override // Ka.a
            public final Object invoke() {
                return C5608w.k(this.f59654a);
            }
        };
    }

    public final Ka.a<i<C0744c>> l(final p246sa.a creditStep, final String cardNumber, final String cardHolder, final String expiryDate, final String securityCode) {
        C4448t.f(creditStep, "creditStep");
        C4448t.f(cardNumber, "cardNumber");
        C4448t.f(cardHolder, "cardHolder");
        C4448t.f(expiryDate, "expiryDate");
        C4448t.f(securityCode, "securityCode");
        return new Ka.a() { // from class: w8.u
            @Override // Ka.a
            public final Object invoke() {
                return C5608w.m(cardNumber, cardHolder, expiryDate, securityCode, this, creditStep);
            }
        };
    }

    public final Ka.a<i<C0744c>> n() {
        return new Ka.a() { // from class: w8.t
            @Override // Ka.a
            public final Object invoke() {
                return C5608w.o(this.f59621a);
            }
        };
    }
}
