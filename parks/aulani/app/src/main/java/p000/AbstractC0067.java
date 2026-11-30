package p000;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysProgressCallback;
import com.assaabloy.mobilekeys.api.ProgressEvent;
import com.assaabloy.mobilekeys.api.ProgressType;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήςήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0067 implements InterfaceC0195 {

    /* JADX INFO: renamed from: В0412ВВВ0412В, reason: contains not printable characters */
    private final MobileKeysCallback f37604120412;

    /* JADX INFO: renamed from: ВВВВВ0412В, reason: contains not printable characters */
    private final InterfaceC0605 f3770412;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήςήήή$ήήςςήήή, reason: contains not printable characters */
    public static class C0068 extends Exception {

        /* JADX INFO: renamed from: В0412В0412В0412В, reason: contains not printable characters */
        private final InternalErrorCode f378041204120412;

        public C0068(String str, InternalErrorCode internalErrorCode) {
            super(str);
            this.f378041204120412 = internalErrorCode;
        }

        /* JADX INFO: renamed from: ЁЁ040104010401ЁЁ, reason: contains not printable characters */
        public InternalErrorCode m563040104010401() {
            return this.f378041204120412;
        }
    }

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήςήήή$ήςήςήήή, reason: contains not printable characters */
    public static class C0069 {

        /* JADX INFO: renamed from: В04120412ВВ0412В, reason: contains not printable characters */
        private final String f379041204120412;

        /* JADX INFO: renamed from: ВВ0412ВВ0412В, reason: contains not printable characters */
        private final String f38004120412;

        /* JADX INFO: renamed from: ВВВ0412В0412В, reason: contains not printable characters */
        private final String f38104120412;

        public C0069(String str, String str2, String str3) {
            this.f38104120412 = str3;
            this.f38004120412 = str;
            this.f379041204120412 = str2;
        }

        /* JADX INFO: renamed from: Ё04010401Ё0401ЁЁ, reason: contains not printable characters */
        public String m567040104010401() {
            return this.f38104120412;
        }

        /* JADX INFO: renamed from: Ё0401Ё04010401ЁЁ, reason: contains not printable characters */
        public String m568040104010401() {
            return this.f379041204120412;
        }

        /* JADX INFO: renamed from: ЁЁЁ04010401ЁЁ, reason: contains not printable characters */
        public String m56904010401() {
            return this.f38004120412;
        }
    }

    public AbstractC0067(InterfaceC0605 interfaceC0605, MobileKeysCallback mobileKeysCallback) {
        this.f3770412 = interfaceC0605;
        this.f37604120412 = mobileKeysCallback;
    }

    /* JADX INFO: renamed from: Ё0401040104010401ЁЁ, reason: contains not printable characters */
    public void m5590401040104010401(ProgressType progressType) {
        MobileKeysProgressCallback mobileKeysProgressCallback = this.f37604120412;
        if (mobileKeysProgressCallback instanceof MobileKeysProgressCallback) {
            mobileKeysProgressCallback.handleMobileKeysTransactionProgress(new ProgressEvent(progressType));
        }
    }

    /* JADX INFO: renamed from: ѕ04550455ѕѕ04550455, reason: contains not printable characters */
    public abstract void mo5600455045504550455();

    /* JADX INFO: renamed from: ѕѕ0455ѕ045504550455 */
    public abstract C0578 mo5550455045504550455(InterfaceC0605 interfaceC0605) throws C0554;

    /* JADX INFO: renamed from: ѕѕѕѕ045504550455, reason: contains not printable characters */
    public abstract C0069 mo561045504550455(String str) throws C0068;

    @Override // p000.InterfaceC0195
    /* JADX INFO: renamed from: ї04570457їїї0457, reason: contains not printable characters */
    public InterfaceC0208 mo562045704570457() {
        try {
            C0578 c0578Mo5550455045504550455 = mo5550455045504550455(this.f3770412);
            while (c0578Mo5550455045504550455.m2253046C() && c0578Mo5550455045504550455.m2250046C046C()) {
                C0069 c0069Mo561045504550455 = mo561045504550455(c0578Mo5550455045504550455.m2252046C());
                c0578Mo5550455045504550455 = this.f3770412.mo2264040A040A040A040A040A(c0069Mo561045504550455.f379041204120412, c0069Mo561045504550455.f38004120412, InterfaceC0605.EnumC0606.f2728043F043F043F, c0069Mo561045504550455.f38104120412);
            }
            if (!c0578Mo5550455045504550455.m2253046C()) {
                return new C0573(this.f37604120412, new ApiException(InternalErrorCode.fromStatusCode(c0578Mo5550455045504550455.m2251046C046C()), C0441.m1557040F040F040F040F("\u0004\u0016!$\u0013  J\u0010\n\u0011\u0013\u000b\tC\u001a\u000b\u0015\b>\u0011\u0011|\u000f\u000f\f7y\u0005xx2", (char) (C0419.m1520046D046D046D() ^ 402053531), (char) (C0421.m1523046D046D046D046D() ^ (-2116079788)), (char) (C0419.m1520046D046D046D() ^ 402053594)) + c0578Mo5550455045504550455.m2251046C046C() + C0441.m1559040F040F040F("8+lxl\u0001@%", (char) (C0419.m1520046D046D046D() ^ 402053544), (char) (C0419.m1520046D046D046D() ^ 402053596)) + c0578Mo5550455045504550455.m2252046C()));
            }
            mo5600455045504550455();
            return new C0573(this.f37604120412);
        } catch (C0068 e) {
            return new C0573(this.f37604120412, new ApiException(e.m563040104010401(), e));
        } catch (C0554 e2) {
            return new C0573(this.f37604120412, new ApiException(InternalErrorCode.SERVER_COMMUNICATION_FAILED, e2));
        }
    }
}
