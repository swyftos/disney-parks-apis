package uq;

import androidx.lifecycle.r1;
import com.disney.wdpro.service.model.dining.DiningItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Luq/e;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "", "I", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "E", "()V", "J", "", "alertMessage", "K", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;)V", "G", "H", "F", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends r1 {
    private DiningItem diningItem;

    public final void E() {
        throw null;
    }

    public final void F() {
        DiningItem diningItem = this.diningItem;
        String facilityId = diningItem != null ? diningItem.getFacilityId() : null;
        if (facilityId == null) {
            facilityId = "";
        }
        new kq.a.c(null, null, facilityId, 3, null);
        throw null;
    }

    public final void G() {
        DiningItem diningItem = this.diningItem;
        String facilityId = diningItem != null ? diningItem.getFacilityId() : null;
        if (facilityId == null) {
            facilityId = "";
        }
        new kq.a.C0094a(null, null, facilityId, 3, null);
        throw null;
    }

    public final void H() {
        DiningItem diningItem = this.diningItem;
        String facilityId = diningItem != null ? diningItem.getFacilityId() : null;
        if (facilityId == null) {
            facilityId = "";
        }
        new kq.a.b(null, null, facilityId, 3, null);
        throw null;
    }

    public final void I(DiningItem diningItem) {
        Intrinsics.checkNotNullParameter(diningItem, "diningItem");
        throw null;
    }

    public final void J() {
        throw null;
    }

    public final void K(DiningItem diningItem, String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        this.diningItem = diningItem;
        throw null;
    }
}
