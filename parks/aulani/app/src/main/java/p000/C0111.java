package p000;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςςςήήή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0111 implements InterfaceC0195 {

    /* JADX INFO: renamed from: В041204120412В0412В, reason: contains not printable characters */
    private final C0514 f4710412041204120412;

    /* JADX INFO: renamed from: ВВ04120412В0412В, reason: contains not printable characters */
    private final MobileKeysCallback f472041204120412;

    public C0111(MobileKeysCallback mobileKeysCallback, C0514 c0514) {
        this.f472041204120412 = mobileKeysCallback;
        this.f4710412041204120412 = c0514;
    }

    @Override // p000.InterfaceC0195
    /* JADX INFO: renamed from: ї04570457їїї0457 */
    public InterfaceC0208 mo562045704570457() {
        this.f4710412041204120412.m1973046C046C046C046C046C();
        return new C0573(this.f472041204120412, new ApiException(InternalErrorCode.DATA_STORAGE_DECRYPTION_FAILED));
    }
}
