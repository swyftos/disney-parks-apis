package p335z8;

import M7.e;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import p101h8.PriorityPassOffer;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: compiled from: PriorityPassScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lz8/X;", "Lv8/a;", "<init>", "()V", "d", "e", "g", "b", "a", "f", "c", "h", "Lz8/X$a;", "Lz8/X$b;", "Lz8/X$c;", "Lz8/X$d;", "Lz8/X$e;", "Lz8/X$f;", "Lz8/X$g;", "Lz8/X$h;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class X implements a {

    /* JADX INFO: renamed from: z8.X$a, reason: from toString */
    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/X$a;", "Lz8/X;", "", "enabled", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AvailableSubmitUpdated extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean enabled;

        public AvailableSubmitUpdated(boolean z10) {
            super(null);
            this.enabled = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AvailableSubmitUpdated) && this.enabled == ((AvailableSubmitUpdated) other).enabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "AvailableSubmitUpdated(enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: z8.X$b, reason: from toString */
    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/X$b;", "Lz8/X;", "", "LM7/e;", "conflictedReservations", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ConflictChecked extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<e> conflictedReservations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ConflictChecked(List<? extends e> conflictedReservations) {
            super(null);
            C4448t.f(conflictedReservations, "conflictedReservations");
            this.conflictedReservations = conflictedReservations;
        }

        public final List<e> a() {
            return this.conflictedReservations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConflictChecked) && C4448t.a(this.conflictedReservations, ((ConflictChecked) other).conflictedReservations);
        }

        public int hashCode() {
            return this.conflictedReservations.hashCode();
        }

        public String toString() {
            return "ConflictChecked(conflictedReservations=" + this.conflictedReservations + ")";
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/X$c;", "Lz8/X;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f61588a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.X$d, reason: from toString */
    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"Lz8/X$d;", "Lz8/X;", "", "LN8/c;", "facilities", "", "requestId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FacilitiesRequested extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<N8.c> facilities;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String requestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FacilitiesRequested(List<? extends N8.c> facilities, String requestId) {
            super(null);
            C4448t.f(facilities, "facilities");
            C4448t.f(requestId, "requestId");
            this.facilities = facilities;
            this.requestId = requestId;
        }

        public final List<N8.c> a() {
            return this.facilities;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacilitiesRequested)) {
                return false;
            }
            FacilitiesRequested facilitiesRequested = (FacilitiesRequested) other;
            return C4448t.a(this.facilities, facilitiesRequested.facilities) && C4448t.a(this.requestId, facilitiesRequested.requestId);
        }

        public int hashCode() {
            return (this.facilities.hashCode() * 31) + this.requestId.hashCode();
        }

        public String toString() {
            return "FacilitiesRequested(facilities=" + this.facilities + ", requestId=" + this.requestId + ")";
        }
    }

    /* JADX INFO: renamed from: z8.X$e, reason: from toString */
    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/X$e;", "Lz8/X;", "LN8/c;", "facility", "<init>", "(LN8/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LN8/c;", "()LN8/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FacilitySelected extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final N8.c facility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilitySelected(N8.c facility) {
            super(null);
            C4448t.f(facility, "facility");
            this.facility = facility;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final N8.c getFacility() {
            return this.facility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FacilitySelected) && C4448t.a(this.facility, ((FacilitySelected) other).facility);
        }

        public int hashCode() {
            return this.facility.hashCode();
        }

        public String toString() {
            return "FacilitySelected(facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/X$f;", "Lz8/X;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f61592a = new f();

        private f() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.X$g, reason: from toString */
    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/X$g;", "Lz8/X;", "Lh8/j;", "offer", "<init>", "(Lh8/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lh8/j;", "()Lh8/j;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PriorityPassOffered extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PriorityPassOffer offer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PriorityPassOffered(PriorityPassOffer offer) {
            super(null);
            C4448t.f(offer, "offer");
            this.offer = offer;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PriorityPassOffer getOffer() {
            return this.offer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriorityPassOffered) && C4448t.a(this.offer, ((PriorityPassOffered) other).offer);
        }

        public int hashCode() {
            return this.offer.hashCode();
        }

        public String toString() {
            return "PriorityPassOffered(offer=" + this.offer + ")";
        }
    }

    public /* synthetic */ X(C4440k c4440k) {
        this();
    }

    /* JADX INFO: renamed from: z8.X$h, reason: from toString */
    /* JADX INFO: compiled from: PriorityPassScreenAction.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lz8/X$h;", "Lz8/X;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "standard", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "ticketsSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "b", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PriorityPassTicketingConfirmed extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final FastPassStandardV2 standard;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<PriorityPassSelectionTime> ticketsSelectionTime;

        public /* synthetic */ PriorityPassTicketingConfirmed(FastPassStandardV2 fastPassStandardV2, List list, int i10, C4440k c4440k) {
            this(fastPassStandardV2, (i10 & 2) != 0 ? C4423q.k() : list);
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
            if (!(other instanceof PriorityPassTicketingConfirmed)) {
                return false;
            }
            PriorityPassTicketingConfirmed priorityPassTicketingConfirmed = (PriorityPassTicketingConfirmed) other;
            return C4448t.a(this.standard, priorityPassTicketingConfirmed.standard) && C4448t.a(this.ticketsSelectionTime, priorityPassTicketingConfirmed.ticketsSelectionTime);
        }

        public int hashCode() {
            FastPassStandardV2 fastPassStandardV2 = this.standard;
            return ((fastPassStandardV2 == null ? 0 : fastPassStandardV2.hashCode()) * 31) + this.ticketsSelectionTime.hashCode();
        }

        public String toString() {
            return "PriorityPassTicketingConfirmed(standard=" + this.standard + ", ticketsSelectionTime=" + this.ticketsSelectionTime + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public PriorityPassTicketingConfirmed(FastPassStandardV2 fastPassStandardV2, List<? extends PriorityPassSelectionTime> ticketsSelectionTime) {
            super(null);
            C4448t.f(ticketsSelectionTime, "ticketsSelectionTime");
            this.standard = fastPassStandardV2;
            this.ticketsSelectionTime = ticketsSelectionTime;
        }
    }

    private X() {
    }
}
