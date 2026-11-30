package xz;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 02\u00020\u0001:\u00011J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012R\"\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\u001fR\u0017\u0010 \u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u0007R\u0019\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u0012R\u0017\u0010$\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0007R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010,\u001a\u0004\u0018\u00010+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00062"}, d2 = {"Lxz/b;", "Lxz/f;", "", "getViewType", "()I", "", "n", "()Z", "m", "", "obj", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "secondaryStatus", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "showMainButton", "Z", "Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "oppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "k", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/g;", "dateWithFormat", "h", "isShowAnimation", "p", "q", "(Z)V", "isFromDashboard", "o", "mainButtonCtaDisplayText", "j", "hideStatusProgressBar", "i", "Lxz/e;", "arrivalWindowModel", "Lxz/e;", "f", "()Lxz/e;", "Lxz/a;", "copyModel", "Lxz/a;", "g", "()Lxz/a;", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class b extends f {
    private final String dateWithFormat;
    private final boolean hideStatusProgressBar;
    private final boolean isFromDashboard;
    private boolean isShowAnimation;
    private final String mainButtonCtaDisplayText;
    private final com.disney.wdpro.opp.dine.data.services.order.model.g oppOrder;
    private final String secondaryStatus;
    private final boolean showMainButton;
    public static final int $stable = 8;

    @Override // xz.f
    public boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(b.class, obj.getClass()) || !super.equals(obj)) {
            return false;
        }
        return Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final e f() {
        return null;
    }

    public final a g() {
        return null;
    }

    @Override // xz.f
    public int getViewType() {
        switch (getState()) {
            case MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE /* 1 */:
            case 2:
            case ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION /* 3 */:
                return 2202;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            default:
                return 2201;
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDateWithFormat() {
        return this.dateWithFormat;
    }

    @Override // xz.f
    public int hashCode() {
        return super.hashCode() * 31;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getHideStatusProgressBar() {
        return this.hideStatusProgressBar;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMainButtonCtaDisplayText() {
        return this.mainButtonCtaDisplayText;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final com.disney.wdpro.opp.dine.data.services.order.model.g getOppOrder() {
        return this.oppOrder;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSecondaryStatus() {
        return this.secondaryStatus;
    }

    public final boolean m() {
        return false;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getShowMainButton() {
        return this.showMainButton;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsFromDashboard() {
        return this.isFromDashboard;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsShowAnimation() {
        return this.isShowAnimation;
    }

    public final void q(boolean z) {
        this.isShowAnimation = z;
    }
}
