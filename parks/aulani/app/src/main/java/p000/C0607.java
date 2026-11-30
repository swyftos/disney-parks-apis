package p000;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖϖϖϖχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0607 implements InterfaceC0195 {

    /* JADX INFO: renamed from: п043F043F043Fппп, reason: contains not printable characters */
    private final MobileKeysCallback f2731043F043F043F;

    /* JADX INFO: renamed from: п043Fпп043Fпп, reason: contains not printable characters */
    private final InterfaceC0583 f2732043F043F;

    /* JADX INFO: renamed from: пппп043Fпп, reason: contains not printable characters */
    private final InterfaceC0305 f2733043F;

    public C0607(MobileKeysCallback mobileKeysCallback, InterfaceC0305 interfaceC0305, InterfaceC0583 interfaceC0583) {
        this.f2731043F043F043F = mobileKeysCallback;
        this.f2733043F = interfaceC0305;
        this.f2732043F043F = interfaceC0583;
    }

    @Override // p000.InterfaceC0195
    /* JADX INFO: renamed from: ї04570457їїї0457 */
    public InterfaceC0208 mo562045704570457() {
        this.f2732043F043F.mo220704450445044504450445();
        this.f2733043F.mo116304710471();
        return new C0573(this.f2731043F043F043F);
    }
}
