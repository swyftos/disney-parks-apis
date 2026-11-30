package p000;

import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖϖχϖϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0573 implements InterfaceC0208 {

    /* JADX INFO: renamed from: Ж0416Ж04160416ЖЖ, reason: contains not printable characters */
    private final ApiException f2653041604160416;

    /* JADX INFO: renamed from: ЖЖЖ04160416ЖЖ, reason: contains not printable characters */
    private final MobileKeysCallback f265404160416;

    public C0573(MobileKeysCallback mobileKeysCallback) {
        this(mobileKeysCallback, null);
    }

    public C0573(MobileKeysCallback mobileKeysCallback, ApiException apiException) {
        this.f265404160416 = mobileKeysCallback;
        this.f2653041604160416 = apiException;
    }

    @Override // p000.InterfaceC0208
    /* JADX INFO: renamed from: ї0457їїїї0457 */
    public void mo101704570457() {
        ApiException apiException = this.f2653041604160416;
        if (apiException != null) {
            this.f265404160416.handleMobileKeysTransactionFailed(new MobileKeysException(apiException.getErrorCode(), this.f2653041604160416.getCause(), this.f2653041604160416.getErrorStatus()));
        } else {
            this.f265404160416.handleMobileKeysTransactionCompleted();
        }
    }

    @Override // p000.InterfaceC0208
    /* JADX INFO: renamed from: її0457їїї0457 */
    public boolean mo101804570457() {
        return this.f2653041604160416 == null;
    }
}
