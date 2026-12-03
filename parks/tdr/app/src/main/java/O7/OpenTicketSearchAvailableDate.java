package O7;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: renamed from: O7.K, reason: from toString */
/* JADX INFO: compiled from: OpenTicketSearchAvailableDate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR(\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LO7/K;", "", "Ljava/util/Date;", "availableDate", "", "openTicketInventoryQuantityValue", "<init>", "(Ljava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "()Ljava/util/Date;", "setAvailableDate", "(Ljava/util/Date;)V", "b", "Ljava/lang/String;", "getOpenTicketInventoryQuantityValue", "setOpenTicketInventoryQuantityValue", "(Ljava/lang/String;)V", "LO7/I;", "value", "()LO7/I;", "setInventoryQuantity", "(LO7/I;)V", "inventoryQuantity", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenTicketSearchAvailableDate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("availableDate")
    private Date availableDate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("inventoryQuantity")
    private String openTicketInventoryQuantityValue;

    /* JADX WARN: Multi-variable type inference failed */
    public OpenTicketSearchAvailableDate() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getAvailableDate() {
        return this.availableDate;
    }

    public final I b() {
        for (I i : I.values()) {
            if (kotlin.jvm.internal.t.a(i.getValue(), this.openTicketInventoryQuantityValue)) {
                return i;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenTicketSearchAvailableDate)) {
            return false;
        }
        OpenTicketSearchAvailableDate openTicketSearchAvailableDate = (OpenTicketSearchAvailableDate) other;
        return kotlin.jvm.internal.t.a(this.availableDate, openTicketSearchAvailableDate.availableDate) && kotlin.jvm.internal.t.a(this.openTicketInventoryQuantityValue, openTicketSearchAvailableDate.openTicketInventoryQuantityValue);
    }

    public int hashCode() {
        Date date = this.availableDate;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        String str = this.openTicketInventoryQuantityValue;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "OpenTicketSearchAvailableDate(availableDate=" + this.availableDate + ", openTicketInventoryQuantityValue=" + this.openTicketInventoryQuantityValue + ")";
    }

    public OpenTicketSearchAvailableDate(Date date, String str) {
        this.availableDate = date;
        this.openTicketInventoryQuantityValue = str;
    }

    public /* synthetic */ OpenTicketSearchAvailableDate(Date date, String str, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? null : date, (i & 2) != 0 ? null : str);
    }
}
