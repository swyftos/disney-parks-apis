package t30;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lt30/i;", "Ljava/util/Comparator;", "Lr30/b;", "Lkotlin/Comparator;", "", "rcFirst", "<init>", "(Z)V", "displayCard", "d", "(Lr30/b;)Z", "c", "b", "d1", "d2", "", "a", "(Lr30/b;Lr30/b;)I", "Z", "getRcFirst", "()Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class i implements Comparator<DisplayCard> {
    private final boolean rcFirst;

    public i(boolean z) {
        this.rcFirst = z;
    }

    private final boolean b(DisplayCard displayCard) {
        return j.h(displayCard.getDetails());
    }

    private final boolean c(DisplayCard displayCard) {
        return displayCard.getDetails().e() == g30.a.GIFT_CARD;
    }

    private final boolean d(DisplayCard displayCard) {
        return displayCard.getDetails().e() == g30.a.REWARDS_CARD;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DisplayCard d1, DisplayCard d2) {
        if (d1 == null || d2 == null) {
            return 0;
        }
        if (this.rcFirst && (d(d1) ^ d(d2))) {
            return Boolean.compare(d(d2), d(d1));
        }
        if (c(d1) ^ c(d2)) {
            return Boolean.compare(c(d2), c(d1));
        }
        if (!this.rcFirst && (d(d1) ^ d(d2))) {
            return Boolean.compare(d(d2), d(d1));
        }
        if (d1.getDetails().D() ^ d2.getDetails().D()) {
            return Boolean.compare(d2.getDetails().D(), d1.getDetails().D());
        }
        if (b(d1) ^ b(d2)) {
            return Boolean.compare(b(d2), b(d1));
        }
        return d1.getIsDisneyVisa() ^ d2.getIsDisneyVisa() ? Boolean.compare(d2.getIsDisneyVisa(), d1.getIsDisneyVisa()) : Intrinsics.compare(d2.getLocalEditCardTimeStamp(), d1.getLocalEditCardTimeStamp());
    }

    public /* synthetic */ i(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }
}
