package o10;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.OnboardingItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0018"}, d2 = {"Lo10/n;", "Lo10/g;", "Lo10/a;", "cardModel", "Lo10/o;", "permissionModel", "Lo10/i;", "textModel", "", "startOptedIn", "Lo10/b;", "source", "<init>", "(Lo10/a;Lo10/o;Lo10/i;ZLo10/b;)V", "f", "()Z", "Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "c", "()Lcom/disney/wdpro/support/dashboard/OnboardingItem;", "Lo10/a;", "Lo10/o;", "Lo10/i;", "Z", "Lo10/b;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public class n extends g {
    private final CardModel cardModel;
    private final PermissionModel permissionModel;
    private final b source;
    private final boolean startOptedIn;
    private final GuestStageTextModel textModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(CardModel cardModel, PermissionModel permissionModel, GuestStageTextModel guestStageTextModel, boolean z, b bVar) {
        super(cardModel, permissionModel, guestStageTextModel);
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        Intrinsics.checkNotNullParameter(permissionModel, "permissionModel");
        Intrinsics.checkNotNullParameter(guestStageTextModel, "textModel");
        Intrinsics.checkNotNullParameter(bVar, "source");
        this.cardModel = cardModel;
        this.permissionModel = permissionModel;
        this.textModel = guestStageTextModel;
        this.startOptedIn = z;
        this.source = bVar;
    }

    @Override // o10.g
    public OnboardingItem c() {
        return d(this.source.get_isOptedIn());
    }

    @Override // o10.g
    public boolean f() {
        return this.source.get_isEnabled() && !this.startOptedIn;
    }
}
