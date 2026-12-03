package A8;

import O7.K0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntryRequestScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u001d\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u001d!\"#$%&'()*+,-./0123456789:;<=¨\u0006>"}, d2 = {"LA8/m;", "Lw8/a;", "<init>", "()V", "i", "c", "o", "t", "h", "q", "s", "m", "C", "B", "p", "x", "A", "j", "f", "y", "l", "k", "w", "v", "a", "e", "g", "n", "u", "r", "z", "b", "d", "LA8/m$a;", "LA8/m$b;", "LA8/m$c;", "LA8/m$d;", "LA8/m$e;", "LA8/m$f;", "LA8/m$g;", "LA8/m$h;", "LA8/m$i;", "LA8/m$j;", "LA8/m$k;", "LA8/m$l;", "LA8/m$m;", "LA8/m$n;", "LA8/m$o;", "LA8/m$p;", "LA8/m$q;", "LA8/m$r;", "LA8/m$s;", "LA8/m$t;", "LA8/m$u;", "LA8/m$v;", "LA8/m$w;", "LA8/m$x;", "LA8/m$y;", "LA8/m$z;", "LA8/m$A;", "LA8/m$B;", "LA8/m$C;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0278m implements p066w8.a {

    /* JADX INFO: renamed from: A8.m$A, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/m$A;", "LA8/m;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "allTickets", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketsLoaded extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<TicketGroupTicketV3> allTickets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketsLoaded(List<? extends TicketGroupTicketV3> allTickets) {
            super(null);
            C1346t.f(allTickets, "allTickets");
            this.allTickets = allTickets;
        }

        public final List<TicketGroupTicketV3> a() {
            return this.allTickets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketsLoaded) && C1346t.a(this.allTickets, ((TicketsLoaded) other).allTickets);
        }

        public int hashCode() {
            return this.allTickets.hashCode();
        }

        public String toString() {
            return "TicketsLoaded(allTickets=" + this.allTickets + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$B, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/m$B;", "LA8/m;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class WinningEntryEntitlementIdUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WinningEntryEntitlementIdUpdated(String id) {
            super(null);
            C1346t.f(id, "id");
            this.id = id;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WinningEntryEntitlementIdUpdated) && C1346t.a(this.id, ((WinningEntryEntitlementIdUpdated) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "WinningEntryEntitlementIdUpdated(id=" + this.id + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$C, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/m$C;", "LA8/m;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class WinningEntryRequestGroupIdUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WinningEntryRequestGroupIdUpdated(String id) {
            super(null);
            C1346t.f(id, "id");
            this.id = id;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WinningEntryRequestGroupIdUpdated) && C1346t.a(this.id, ((WinningEntryRequestGroupIdUpdated) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "WinningEntryRequestGroupIdUpdated(id=" + this.id + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/m$a;", "LA8/m;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0279a extends AbstractC0278m {
        public static final C0279a a = new C0279a();

        private C0279a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.m$b, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/m$b;", "LA8/m;", "", "LP7/e;", "conflictedReservations", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ConflictChecked extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<P7.e> conflictedReservations;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConflictChecked(List<? extends P7.e> conflictedReservations) {
            super(null);
            C1346t.f(conflictedReservations, "conflictedReservations");
            this.conflictedReservations = conflictedReservations;
        }

        public final List<P7.e> a() {
            return this.conflictedReservations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConflictChecked) && C1346t.a(this.conflictedReservations, ((ConflictChecked) other).conflictedReservations);
        }

        public int hashCode() {
            return this.conflictedReservations.hashCode();
        }

        public String toString() {
            return "ConflictChecked(conflictedReservations=" + this.conflictedReservations + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$c, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$c;", "LA8/m;", "", "id", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class EntertainmentIdFromDetailUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long id;

        public EntertainmentIdFromDetailUpdated(long j) {
            super(null);
            this.id = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EntertainmentIdFromDetailUpdated) && this.id == ((EntertainmentIdFromDetailUpdated) other).id;
        }

        public int hashCode() {
            return Long.hashCode(this.id);
        }

        public String toString() {
            return "EntertainmentIdFromDetailUpdated(id=" + this.id + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$d */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"LA8/m$d;", "LA8/m;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "entryRequestAreaInfo", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final EntryRequestAreaInfo entryRequestAreaInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EntryRequestAreaInfo entryRequestAreaInfo) {
            super(null);
            C1346t.f(entryRequestAreaInfo, "entryRequestAreaInfo");
            this.entryRequestAreaInfo = entryRequestAreaInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestAreaInfo getEntryRequestAreaInfo() {
            return this.entryRequestAreaInfo;
        }
    }

    /* JADX INFO: renamed from: A8.m$e, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/m$e;", "LA8/m;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacilities", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FacilitiesGotten extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<EntryRequestFacilityV2> entryRequestFacilities;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilitiesGotten(List<? extends EntryRequestFacilityV2> entryRequestFacilities) {
            super(null);
            C1346t.f(entryRequestFacilities, "entryRequestFacilities");
            this.entryRequestFacilities = entryRequestFacilities;
        }

        public final List<EntryRequestFacilityV2> a() {
            return this.entryRequestFacilities;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FacilitiesGotten) && C1346t.a(this.entryRequestFacilities, ((FacilitiesGotten) other).entryRequestFacilities);
        }

        public int hashCode() {
            return this.entryRequestFacilities.hashCode();
        }

        public String toString() {
            return "FacilitiesGotten(entryRequestFacilities=" + this.entryRequestFacilities + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$f, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$f;", "LA8/m;", "LO7/l;", "facilityCategory", "<init>", "(LO7/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/l;", "()LO7/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FacilityCategorySelected extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.l facilityCategory;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilityCategorySelected(O7.l facilityCategory) {
            super(null);
            C1346t.f(facilityCategory, "facilityCategory");
            this.facilityCategory = facilityCategory;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.l getFacilityCategory() {
            return this.facilityCategory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FacilityCategorySelected) && this.facilityCategory == ((FacilityCategorySelected) other).facilityCategory;
        }

        public int hashCode() {
            return this.facilityCategory.hashCode();
        }

        public String toString() {
            return "FacilityCategorySelected(facilityCategory=" + this.facilityCategory + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$g, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$g;", "LA8/m;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FacilitySelected extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final EntryRequestFacilityV2 entryRequestFacility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FacilitySelected(EntryRequestFacilityV2 entryRequestFacility) {
            super(null);
            C1346t.f(entryRequestFacility, "entryRequestFacility");
            this.entryRequestFacility = entryRequestFacility;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestFacilityV2 getEntryRequestFacility() {
            return this.entryRequestFacility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FacilitySelected) && C1346t.a(this.entryRequestFacility, ((FacilitySelected) other).entryRequestFacility);
        }

        public int hashCode() {
            return this.entryRequestFacility.hashCode();
        }

        public String toString() {
            return "FacilitySelected(entryRequestFacility=" + this.entryRequestFacility + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$h, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$h;", "LA8/m;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FixedTicketEncryptNosUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<String> ids;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FixedTicketEncryptNosUpdated(List<String> ids) {
            super(null);
            C1346t.f(ids, "ids");
            this.ids = ids;
        }

        public final List<String> a() {
            return this.ids;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FixedTicketEncryptNosUpdated) && C1346t.a(this.ids, ((FixedTicketEncryptNosUpdated) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "FixedTicketEncryptNosUpdated(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$i, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LA8/m$i;", "LA8/m;", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "show", "LO7/N;", "selectedPark", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;LO7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "LO7/N;", "()LO7/N;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class Initialized extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Entertainment show;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final O7.N selectedPark;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(Entertainment entertainment, O7.N selectedPark) {
            super(null);
            C1346t.f(selectedPark, "selectedPark");
            this.show = entertainment;
            this.selectedPark = selectedPark;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.N getSelectedPark() {
            return this.selectedPark;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Entertainment getShow() {
            return this.show;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initialized)) {
                return false;
            }
            Initialized initialized = (Initialized) other;
            return C1346t.a(this.show, initialized.show) && this.selectedPark == initialized.selectedPark;
        }

        public int hashCode() {
            Entertainment entertainment = this.show;
            return ((entertainment == null ? 0 : entertainment.hashCode()) * 31) + this.selectedPark.hashCode();
        }

        public String toString() {
            return "Initialized(show=" + this.show + ", selectedPark=" + this.selectedPark + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$j, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$j;", "LA8/m;", "LO7/N;", "parkType", "<init>", "(LO7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/N;", "()LO7/N;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ParkSelected extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.N parkType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParkSelected(O7.N parkType) {
            super(null);
            C1346t.f(parkType, "parkType");
            this.parkType = parkType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.N getParkType() {
            return this.parkType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParkSelected) && this.parkType == ((ParkSelected) other).parkType;
        }

        public int hashCode() {
            return this.parkType.hashCode();
        }

        public String toString() {
            return "ParkSelected(parkType=" + this.parkType + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$k, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/m$k;", "LA8/m;", "", "encryptTicketNo", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ScannedTicketNoUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String encryptTicketNo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScannedTicketNoUpdated(String encryptTicketNo) {
            super(null);
            C1346t.f(encryptTicketNo, "encryptTicketNo");
            this.encryptTicketNo = encryptTicketNo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getEncryptTicketNo() {
            return this.encryptTicketNo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScannedTicketNoUpdated) && C1346t.a(this.encryptTicketNo, ((ScannedTicketNoUpdated) other).encryptTicketNo);
        }

        public int hashCode() {
            return this.encryptTicketNo.hashCode();
        }

        public String toString() {
            return "ScannedTicketNoUpdated(encryptTicketNo=" + this.encryptTicketNo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$l, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/m$l;", "LA8/m;", "", "encryptTicketNo", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ScannedTicketSelected extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String encryptTicketNo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScannedTicketSelected(String encryptTicketNo) {
            super(null);
            C1346t.f(encryptTicketNo, "encryptTicketNo");
            this.encryptTicketNo = encryptTicketNo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getEncryptTicketNo() {
            return this.encryptTicketNo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScannedTicketSelected) && C1346t.a(this.encryptTicketNo, ((ScannedTicketSelected) other).encryptTicketNo);
        }

        public int hashCode() {
            return this.encryptTicketNo.hashCode();
        }

        public String toString() {
            return "ScannedTicketSelected(encryptTicketNo=" + this.encryptTicketNo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$m, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/m$m;", "LA8/m;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SelectedAreaIdUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        public SelectedAreaIdUpdated(String str) {
            super(null);
            this.id = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedAreaIdUpdated) && C1346t.a(this.id, ((SelectedAreaIdUpdated) other).id);
        }

        public int hashCode() {
            String str = this.id;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "SelectedAreaIdUpdated(id=" + this.id + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$n */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/m$n;", "LA8/m;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class n extends AbstractC0278m {
        public static final n a = new n();

        private n() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.m$o, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$o;", "LA8/m;", "LO7/N;", "parkType", "<init>", "(LO7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/N;", "()LO7/N;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SelectedParkTypeUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.N parkType;

        public SelectedParkTypeUpdated(O7.N n) {
            super(null);
            this.parkType = n;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.N getParkType() {
            return this.parkType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedParkTypeUpdated) && this.parkType == ((SelectedParkTypeUpdated) other).parkType;
        }

        public int hashCode() {
            O7.N n = this.parkType;
            if (n == null) {
                return 0;
            }
            return n.hashCode();
        }

        public String toString() {
            return "SelectedParkTypeUpdated(parkType=" + this.parkType + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$p, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$p;", "LA8/m;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "seatTypeInfo", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SelectedSeatTypeInfoUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final EntryRequestSeatTypeInfo seatTypeInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedSeatTypeInfoUpdated(EntryRequestSeatTypeInfo seatTypeInfo) {
            super(null);
            C1346t.f(seatTypeInfo, "seatTypeInfo");
            this.seatTypeInfo = seatTypeInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestSeatTypeInfo getSeatTypeInfo() {
            return this.seatTypeInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedSeatTypeInfoUpdated) && C1346t.a(this.seatTypeInfo, ((SelectedSeatTypeInfoUpdated) other).seatTypeInfo);
        }

        public int hashCode() {
            return this.seatTypeInfo.hashCode();
        }

        public String toString() {
            return "SelectedSeatTypeInfoUpdated(seatTypeInfo=" + this.seatTypeInfo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$q, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$q;", "LA8/m;", "", "id", "<init>", "(Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SelectedShowIdUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Long id;

        public SelectedShowIdUpdated(Long l) {
            super(null);
            this.id = l;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedShowIdUpdated) && C1346t.a(this.id, ((SelectedShowIdUpdated) other).id);
        }

        public int hashCode() {
            Long l = this.id;
            if (l == null) {
                return 0;
            }
            return l.hashCode();
        }

        public String toString() {
            return "SelectedShowIdUpdated(id=" + this.id + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$r */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/m$r;", "LA8/m;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class r extends AbstractC0278m {
        public static final r a = new r();

        private r() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.m$s, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/m$s;", "LA8/m;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SelectedStageIdUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String id;

        public SelectedStageIdUpdated(String str) {
            super(null);
            this.id = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedStageIdUpdated) && C1346t.a(this.id, ((SelectedStageIdUpdated) other).id);
        }

        public int hashCode() {
            String str = this.id;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "SelectedStageIdUpdated(id=" + this.id + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$t, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$t;", "LA8/m;", "", "", "ids", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SelectedTicketEncryptNosUpdated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<String> ids;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedTicketEncryptNosUpdated(List<String> ids) {
            super(null);
            C1346t.f(ids, "ids");
            this.ids = ids;
        }

        public final List<String> a() {
            return this.ids;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedTicketEncryptNosUpdated) && C1346t.a(this.ids, ((SelectedTicketEncryptNosUpdated) other).ids);
        }

        public int hashCode() {
            return this.ids.hashCode();
        }

        public String toString() {
            return "SelectedTicketEncryptNosUpdated(ids=" + this.ids + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$u, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$u;", "LA8/m;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "item", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "()Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ShowStageTimeSelected extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.entryrequest.a item;

        public ShowStageTimeSelected(jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar) {
            super(null);
            this.item = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.entryrequest.a getItem() {
            return this.item;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowStageTimeSelected) && C1346t.a(this.item, ((ShowStageTimeSelected) other).item);
        }

        public int hashCode() {
            jp.tokyodisneyresort.portalapp.ui.entryrequest.a aVar = this.item;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public String toString() {
            return "ShowStageTimeSelected(item=" + this.item + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$v */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/m$v;", "LA8/m;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class v extends AbstractC0278m {
        public static final v a = new v();

        private v() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.m$w */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/m$w;", "LA8/m;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class w extends AbstractC0278m {
        public static final w a = new w();

        private w() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.m$x, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, d2 = {"LA8/m$x;", "LA8/m;", "", "Lta/l;", "ticketDeleteTypes", "LO7/K0;", "ticketSpecificCategories", "LB8/b;", "actionErrorInfo", "<init>", "(Ljava/util/List;Ljava/util/List;LB8/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "LB8/b;", "()LB8/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketGroupFetched extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<p058ta.l> ticketDeleteTypes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<K0> ticketSpecificCategories;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final B8.b actionErrorInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public TicketGroupFetched(List<? extends p058ta.l> ticketDeleteTypes, List<? extends K0> ticketSpecificCategories, B8.b bVar) {
            super(null);
            C1346t.f(ticketDeleteTypes, "ticketDeleteTypes");
            C1346t.f(ticketSpecificCategories, "ticketSpecificCategories");
            this.ticketDeleteTypes = ticketDeleteTypes;
            this.ticketSpecificCategories = ticketSpecificCategories;
            this.actionErrorInfo = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final B8.b getActionErrorInfo() {
            return this.actionErrorInfo;
        }

        public final List<p058ta.l> b() {
            return this.ticketDeleteTypes;
        }

        public final List<K0> c() {
            return this.ticketSpecificCategories;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TicketGroupFetched)) {
                return false;
            }
            TicketGroupFetched ticketGroupFetched = (TicketGroupFetched) other;
            return C1346t.a(this.ticketDeleteTypes, ticketGroupFetched.ticketDeleteTypes) && C1346t.a(this.ticketSpecificCategories, ticketGroupFetched.ticketSpecificCategories) && C1346t.a(this.actionErrorInfo, ticketGroupFetched.actionErrorInfo);
        }

        public int hashCode() {
            int iHashCode = ((this.ticketDeleteTypes.hashCode() * 31) + this.ticketSpecificCategories.hashCode()) * 31;
            B8.b bVar = this.actionErrorInfo;
            return iHashCode + (bVar == null ? 0 : bVar.hashCode());
        }

        public String toString() {
            return "TicketGroupFetched(ticketDeleteTypes=" + this.ticketDeleteTypes + ", ticketSpecificCategories=" + this.ticketSpecificCategories + ", actionErrorInfo=" + this.actionErrorInfo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$y, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/m$y;", "LA8/m;", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "selectedTicket", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketSelected extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TicketGroupTicketV3 selectedTicket;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketSelected(TicketGroupTicketV3 selectedTicket) {
            super(null);
            C1346t.f(selectedTicket, "selectedTicket");
            this.selectedTicket = selectedTicket;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketGroupTicketV3 getSelectedTicket() {
            return this.selectedTicket;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketSelected) && C1346t.a(this.selectedTicket, ((TicketSelected) other).selectedTicket);
        }

        public int hashCode() {
            return this.selectedTicket.hashCode();
        }

        public String toString() {
            return "TicketSelected(selectedTicket=" + this.selectedTicket + ")";
        }
    }

    /* JADX INFO: renamed from: A8.m$z, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/m$z;", "LA8/m;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "tickets", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketValidated extends AbstractC0278m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<TicketGroupTicketV3> tickets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketValidated(List<? extends TicketGroupTicketV3> tickets) {
            super(null);
            C1346t.f(tickets, "tickets");
            this.tickets = tickets;
        }

        public final List<TicketGroupTicketV3> a() {
            return this.tickets;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketValidated) && C1346t.a(this.tickets, ((TicketValidated) other).tickets);
        }

        public int hashCode() {
            return this.tickets.hashCode();
        }

        public String toString() {
            return "TicketValidated(tickets=" + this.tickets + ")";
        }
    }

    public /* synthetic */ AbstractC0278m(C1338k c1338k) {
        this();
    }

    private AbstractC0278m() {
    }
}
