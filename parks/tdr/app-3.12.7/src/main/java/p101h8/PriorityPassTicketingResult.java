package p101h8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: h8.l, reason: from toString */
/* JADX INFO: compiled from: PriorityPassTicketingResult.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lh8/l;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "standard", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "ticketsSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "b", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassTicketingResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final FastPassStandardV2 standard;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<PriorityPassSelectionTime> ticketsSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassTicketingResult(FastPassStandardV2 fastPassStandardV2, List<? extends PriorityPassSelectionTime> ticketsSelectionTime) {
        C4448t.f(ticketsSelectionTime, "ticketsSelectionTime");
        this.standard = fastPassStandardV2;
        this.ticketsSelectionTime = ticketsSelectionTime;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FastPassStandardV2 getStandard() {
        return this.standard;
    }

    public final List<PriorityPassSelectionTime> b() {
        return this.ticketsSelectionTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassTicketingResult)) {
            return false;
        }
        PriorityPassTicketingResult priorityPassTicketingResult = (PriorityPassTicketingResult) other;
        return C4448t.a(this.standard, priorityPassTicketingResult.standard) && C4448t.a(this.ticketsSelectionTime, priorityPassTicketingResult.ticketsSelectionTime);
    }

    public int hashCode() {
        FastPassStandardV2 fastPassStandardV2 = this.standard;
        return ((fastPassStandardV2 == null ? 0 : fastPassStandardV2.hashCode()) * 31) + this.ticketsSelectionTime.hashCode();
    }

    public String toString() {
        return "PriorityPassTicketingResult(standard=" + this.standard + ", ticketsSelectionTime=" + this.ticketsSelectionTime + ")";
    }
}
