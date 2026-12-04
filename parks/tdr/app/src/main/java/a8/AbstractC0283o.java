package A8;

import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterByCategory;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"LA8/o;", "Lw8/a;", "<init>", "()V", "a", "b", "d", "f", "h", "g", "i", "j", "e", "c", "LA8/o$a;", "LA8/o$b;", "LA8/o$c;", "LA8/o$d;", "LA8/o$e;", "LA8/o$f;", "LA8/o$g;", "LA8/o$h;", "LA8/o$i;", "LA8/o$j;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0283o implements p066w8.a {

    /* JADX INFO: renamed from: A8.o$a, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/o$a;", "LA8/o;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AttractionGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final AttractionV2 attraction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttractionGot(AttractionV2 attraction) {
            super(null);
            C1346t.f(attraction, "attraction");
            this.attraction = attraction;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AttractionV2 getAttraction() {
            return this.attraction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttractionGot) && C1346t.a(this.attraction, ((AttractionGot) other).attraction);
        }

        public int hashCode() {
            return this.attraction.hashCode();
        }

        public String toString() {
            return "AttractionGot(attraction=" + this.attraction + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$b, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/o$b;", "LA8/o;", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class EntertainmentGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Entertainment entertainment;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntertainmentGot(Entertainment entertainment) {
            super(null);
            C1346t.f(entertainment, "entertainment");
            this.entertainment = entertainment;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Entertainment getEntertainment() {
            return this.entertainment;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EntertainmentGot) && C1346t.a(this.entertainment, ((EntertainmentGot) other).entertainment);
        }

        public int hashCode() {
            return this.entertainment.hashCode();
        }

        public String toString() {
            return "EntertainmentGot(entertainment=" + this.entertainment + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$c, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/o$c;", "LA8/o;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "entryRequestMaster", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class EntryRequestMasterGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final EntryRequestMasterV2 entryRequestMaster;

        public EntryRequestMasterGot(EntryRequestMasterV2 entryRequestMasterV2) {
            super(null);
            this.entryRequestMaster = entryRequestMasterV2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestMasterV2 getEntryRequestMaster() {
            return this.entryRequestMaster;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EntryRequestMasterGot) && C1346t.a(this.entryRequestMaster, ((EntryRequestMasterGot) other).entryRequestMaster);
        }

        public int hashCode() {
            EntryRequestMasterV2 entryRequestMasterV2 = this.entryRequestMaster;
            if (entryRequestMasterV2 == null) {
                return 0;
            }
            return entryRequestMasterV2.hashCode();
        }

        public String toString() {
            return "EntryRequestMasterGot(entryRequestMaster=" + this.entryRequestMaster + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$d, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LA8/o$d;", "LA8/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greeting", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class GreetingGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Greeting greeting;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Greeting getGreeting() {
            return this.greeting;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GreetingGot) && C1346t.a(this.greeting, ((GreetingGot) other).greeting);
        }

        public int hashCode() {
            return this.greeting.hashCode();
        }

        public String toString() {
            return "GreetingGot(greeting=" + this.greeting + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$e, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/o$e;", "LA8/o;", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "priorityPassCategory", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterByCategory;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PriorityPassCategoryGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PriorityPassMasterByCategory priorityPassCategory;

        public PriorityPassCategoryGot(PriorityPassMasterByCategory priorityPassMasterByCategory) {
            super(null);
            this.priorityPassCategory = priorityPassMasterByCategory;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PriorityPassMasterByCategory getPriorityPassCategory() {
            return this.priorityPassCategory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriorityPassCategoryGot) && C1346t.a(this.priorityPassCategory, ((PriorityPassCategoryGot) other).priorityPassCategory);
        }

        public int hashCode() {
            PriorityPassMasterByCategory priorityPassMasterByCategory = this.priorityPassCategory;
            if (priorityPassMasterByCategory == null) {
                return 0;
            }
            return priorityPassMasterByCategory.hashCode();
        }

        public String toString() {
            return "PriorityPassCategoryGot(priorityPassCategory=" + this.priorityPassCategory + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$f, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LA8/o$f;", "LA8/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RestaurantGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Restaurant restaurant;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Restaurant getRestaurant() {
            return this.restaurant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestaurantGot) && C1346t.a(this.restaurant, ((RestaurantGot) other).restaurant);
        }

        public int hashCode() {
            return this.restaurant.hashCode();
        }

        public String toString() {
            return "RestaurantGot(restaurant=" + this.restaurant + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$g, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LA8/o$g;", "LA8/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "serviceSpot", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ServiceSpotGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final ServiceSpot serviceSpot;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ServiceSpot getServiceSpot() {
            return this.serviceSpot;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ServiceSpotGot) && C1346t.a(this.serviceSpot, ((ServiceSpotGot) other).serviceSpot);
        }

        public int hashCode() {
            return this.serviceSpot.hashCode();
        }

        public String toString() {
            return "ServiceSpotGot(serviceSpot=" + this.serviceSpot + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$h, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LA8/o$h;", "LA8/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "shop", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ShopGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Shop shop;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Shop getShop() {
            return this.shop;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShopGot) && C1346t.a(this.shop, ((ShopGot) other).shop);
        }

        public int hashCode() {
            return this.shop.hashCode();
        }

        public String toString() {
            return "ShopGot(shop=" + this.shop + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$i, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LA8/o$i;", "LA8/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "()Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "snapPhoto", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SnapPhotoGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final SnapPhoto snapPhoto;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SnapPhoto getSnapPhoto() {
            return this.snapPhoto;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SnapPhotoGot) && C1346t.a(this.snapPhoto, ((SnapPhotoGot) other).snapPhoto);
        }

        public int hashCode() {
            return this.snapPhoto.hashCode();
        }

        public String toString() {
            return "SnapPhotoGot(snapPhoto=" + this.snapPhoto + ")";
        }
    }

    /* JADX INFO: renamed from: A8.o$j, reason: from toString */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LA8/o$j;", "LA8/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "standbyPassCategory", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class StandbyPassCategoryGot extends AbstractC0283o {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final StandbyPassCategory standbyPassCategory;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final StandbyPassCategory getStandbyPassCategory() {
            return this.standbyPassCategory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StandbyPassCategoryGot) && C1346t.a(this.standbyPassCategory, ((StandbyPassCategoryGot) other).standbyPassCategory);
        }

        public int hashCode() {
            StandbyPassCategory standbyPassCategory = this.standbyPassCategory;
            if (standbyPassCategory == null) {
                return 0;
            }
            return standbyPassCategory.hashCode();
        }

        public String toString() {
            return "StandbyPassCategoryGot(standbyPassCategory=" + this.standbyPassCategory + ")";
        }
    }

    public /* synthetic */ AbstractC0283o(C1338k c1338k) {
        this();
    }

    private AbstractC0283o() {
    }
}
