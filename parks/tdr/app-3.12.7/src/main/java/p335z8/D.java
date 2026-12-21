package p335z8;

import K8.p0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SpotlightResponse;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassCategory;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b;
import jp.tokyodisneyresort.portalapp.ui.main.c;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p219q9.IgnoredLoadingError;
import p283v8.a;

/* JADX INFO: compiled from: MainScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0015\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0015\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-¨\u0006."}, d2 = {"Lz8/D;", "Lv8/a;", "<init>", "()V", "t", "a", "q", "u", "d", "m", "j", "s", "r", "c", "b", "l", "e", "g", "p", "k", "f", "o", "n", "i", "h", "Lz8/D$a;", "Lz8/D$b;", "Lz8/D$c;", "Lz8/D$d;", "Lz8/D$e;", "Lz8/D$f;", "Lz8/D$g;", "Lz8/D$h;", "Lz8/D$i;", "Lz8/D$j;", "Lz8/D$k;", "Lz8/D$l;", "Lz8/D$m;", "Lz8/D$n;", "Lz8/D$o;", "Lz8/D$p;", "Lz8/D$q;", "Lz8/D$r;", "Lz8/D$s;", "Lz8/D$t;", "Lz8/D$u;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class D implements a {

    /* JADX INFO: renamed from: z8.D$a, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$a;", "Lz8/D;", "", "startTime", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AppStartTimeUpdated extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final long startTime;

        public AppStartTimeUpdated(long j10) {
            super(null);
            this.startTime = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppStartTimeUpdated) && this.startTime == ((AppStartTimeUpdated) other).startTime;
        }

        public int hashCode() {
            return Long.hashCode(this.startTime);
        }

        public String toString() {
            return "AppStartTimeUpdated(startTime=" + this.startTime + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$b, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$b;", "Lz8/D;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "attraction", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeepLinkAttractionFound extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final AttractionV2 attraction;

        public DeepLinkAttractionFound(AttractionV2 attractionV2) {
            super(null);
            this.attraction = attractionV2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AttractionV2 getAttraction() {
            return this.attraction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeepLinkAttractionFound) && C4448t.a(this.attraction, ((DeepLinkAttractionFound) other).attraction);
        }

        public int hashCode() {
            AttractionV2 attractionV2 = this.attraction;
            if (attractionV2 == null) {
                return 0;
            }
            return attractionV2.hashCode();
        }

        public String toString() {
            return "DeepLinkAttractionFound(attraction=" + this.attraction + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$c, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$c;", "Lz8/D;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurant", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "()Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeepLinkRestaurantFound extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Restaurant restaurant;

        public DeepLinkRestaurantFound(Restaurant restaurant) {
            super(null);
            this.restaurant = restaurant;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Restaurant getRestaurant() {
            return this.restaurant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeepLinkRestaurantFound) && C4448t.a(this.restaurant, ((DeepLinkRestaurantFound) other).restaurant);
        }

        public int hashCode() {
            Restaurant restaurant = this.restaurant;
            if (restaurant == null) {
                return 0;
            }
            return restaurant.hashCode();
        }

        public String toString() {
            return "DeepLinkRestaurantFound(restaurant=" + this.restaurant + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$d, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/D$d;", "Lz8/D;", "", "Lq9/a;", "errors", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ErrorsSaved extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<IgnoredLoadingError> errors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorsSaved(List<IgnoredLoadingError> errors) {
            super(null);
            C4448t.f(errors, "errors");
            this.errors = errors;
        }

        public final List<IgnoredLoadingError> a() {
            return this.errors;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorsSaved) && C4448t.a(this.errors, ((ErrorsSaved) other).errors);
        }

        public int hashCode() {
            return this.errors.hashCode();
        }

        public String toString() {
            return "ErrorsSaved(errors=" + this.errors + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$e, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$e;", "Lz8/D;", "LM7/a;", "facility", "<init>", "(LM7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LM7/a;", "()LM7/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FacilityGot extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final M7.a facility;

        public FacilityGot(M7.a aVar) {
            super(null);
            this.facility = aVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final M7.a getFacility() {
            return this.facility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FacilityGot) && C4448t.a(this.facility, ((FacilityGot) other).facility);
        }

        public int hashCode() {
            M7.a aVar = this.facility;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        public String toString() {
            return "FacilityGot(facility=" + this.facility + ")";
        }
    }

    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/D$f;", "Lz8/D;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f61356a = new f();

        private f() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.D$g, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz8/D$g;", "Lz8/D;", "", "existed", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HasAllRequiredApiCaches extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean existed;

        public HasAllRequiredApiCaches(boolean z10) {
            super(null);
            this.existed = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getExisted() {
            return this.existed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HasAllRequiredApiCaches) && this.existed == ((HasAllRequiredApiCaches) other).existed;
        }

        public int hashCode() {
            return Boolean.hashCode(this.existed);
        }

        public String toString() {
            return "HasAllRequiredApiCaches(existed=" + this.existed + ")";
        }
    }

    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/D$h;", "Lz8/D;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f61358a = new h();

        private h() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.D$i, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lz8/D$i;", "Lz8/D;", "", "swId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InitializeBrazeSwIdGot extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String swId;

        public InitializeBrazeSwIdGot(String str) {
            super(null);
            this.swId = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getSwId() {
            return this.swId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InitializeBrazeSwIdGot) && C4448t.a(this.swId, ((InitializeBrazeSwIdGot) other).swId);
        }

        public int hashCode() {
            String str = this.swId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "InitializeBrazeSwIdGot(swId=" + this.swId + ")";
        }
    }

    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/D$j;", "Lz8/D;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f61360a = new j();

        private j() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/D$k;", "Lz8/D;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f61361a = new k();

        private k() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.D$l, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lz8/D$l;", "Lz8/D;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccessMaster", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PremierAccessNotesDialogDataGot extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PremierAccessMasterV3 premierAccessMaster;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final b categoryType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessNotesDialogDataGot(PremierAccessMasterV3 premierAccessMaster, b categoryType) {
            super(null);
            C4448t.f(premierAccessMaster, "premierAccessMaster");
            C4448t.f(categoryType, "categoryType");
            this.premierAccessMaster = premierAccessMaster;
            this.categoryType = categoryType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getCategoryType() {
            return this.categoryType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PremierAccessMasterV3 getPremierAccessMaster() {
            return this.premierAccessMaster;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierAccessNotesDialogDataGot)) {
                return false;
            }
            PremierAccessNotesDialogDataGot premierAccessNotesDialogDataGot = (PremierAccessNotesDialogDataGot) other;
            return C4448t.a(this.premierAccessMaster, premierAccessNotesDialogDataGot.premierAccessMaster) && this.categoryType == premierAccessNotesDialogDataGot.categoryType;
        }

        public int hashCode() {
            return (this.premierAccessMaster.hashCode() * 31) + this.categoryType.hashCode();
        }

        public String toString() {
            return "PremierAccessNotesDialogDataGot(premierAccessMaster=" + this.premierAccessMaster + ", categoryType=" + this.categoryType + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$m, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$m;", "Lz8/D;", "Lq9/a;", "error", "<init>", "(Lq9/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lq9/a;", "()Lq9/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RequestUrlErrorSaved extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final IgnoredLoadingError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestUrlErrorSaved(IgnoredLoadingError error) {
            super(null);
            C4448t.f(error, "error");
            this.error = error;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final IgnoredLoadingError getError() {
            return this.error;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestUrlErrorSaved) && C4448t.a(this.error, ((RequestUrlErrorSaved) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "RequestUrlErrorSaved(error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/D$n;", "Lz8/D;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class n extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f61365a = new n();

        private n() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/D$o;", "Lz8/D;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class o extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f61366a = new o();

        private o() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.D$p, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$p;", "Lz8/D;", "LK8/p0;", "takeOverType", "<init>", "(LK8/p0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LK8/p0;", "()LK8/p0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowTakeOverTypeGot extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final p0 takeOverType;

        public ShowTakeOverTypeGot(p0 p0Var) {
            super(null);
            this.takeOverType = p0Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final p0 getTakeOverType() {
            return this.takeOverType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowTakeOverTypeGot) && this.takeOverType == ((ShowTakeOverTypeGot) other).takeOverType;
        }

        public int hashCode() {
            p0 p0Var = this.takeOverType;
            if (p0Var == null) {
                return 0;
            }
            return p0Var.hashCode();
        }

        public String toString() {
            return "ShowTakeOverTypeGot(takeOverType=" + this.takeOverType + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$q, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$q;", "Lz8/D;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeyData", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyDataGot extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SmartKeyRealmObject smartKeyData;

        public SmartKeyDataGot(SmartKeyRealmObject smartKeyRealmObject) {
            super(null);
            this.smartKeyData = smartKeyRealmObject;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SmartKeyRealmObject getSmartKeyData() {
            return this.smartKeyData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyDataGot) && C4448t.a(this.smartKeyData, ((SmartKeyDataGot) other).smartKeyData);
        }

        public int hashCode() {
            SmartKeyRealmObject smartKeyRealmObject = this.smartKeyData;
            if (smartKeyRealmObject == null) {
                return 0;
            }
            return smartKeyRealmObject.hashCode();
        }

        public String toString() {
            return "SmartKeyDataGot(smartKeyData=" + this.smartKeyData + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$r, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$r;", "Lz8/D;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "spotlightResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SpotlightResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SpotlightResponseGot extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SpotlightResponse spotlightResponse;

        public SpotlightResponseGot(SpotlightResponse spotlightResponse) {
            super(null);
            this.spotlightResponse = spotlightResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SpotlightResponse getSpotlightResponse() {
            return this.spotlightResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SpotlightResponseGot) && C4448t.a(this.spotlightResponse, ((SpotlightResponseGot) other).spotlightResponse);
        }

        public int hashCode() {
            SpotlightResponse spotlightResponse = this.spotlightResponse;
            if (spotlightResponse == null) {
                return 0;
            }
            return spotlightResponse.hashCode();
        }

        public String toString() {
            return "SpotlightResponseGot(spotlightResponse=" + this.spotlightResponse + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$s, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lz8/D$s;", "Lz8/D;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "standbyPassCategory", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassCategory;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StandbyPassDialogShowed extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final StandbyPassCategory standbyPassCategory;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final b categoryType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StandbyPassDialogShowed(StandbyPassCategory standbyPassCategory, b categoryType) {
            super(null);
            C4448t.f(categoryType, "categoryType");
            this.standbyPassCategory = standbyPassCategory;
            this.categoryType = categoryType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getCategoryType() {
            return this.categoryType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final StandbyPassCategory getStandbyPassCategory() {
            return this.standbyPassCategory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandbyPassDialogShowed)) {
                return false;
            }
            StandbyPassDialogShowed standbyPassDialogShowed = (StandbyPassDialogShowed) other;
            return C4448t.a(this.standbyPassCategory, standbyPassDialogShowed.standbyPassCategory) && this.categoryType == standbyPassDialogShowed.categoryType;
        }

        public int hashCode() {
            StandbyPassCategory standbyPassCategory = this.standbyPassCategory;
            return ((standbyPassCategory == null ? 0 : standbyPassCategory.hashCode()) * 31) + this.categoryType.hashCode();
        }

        public String toString() {
            return "StandbyPassDialogShowed(standbyPassCategory=" + this.standbyPassCategory + ", categoryType=" + this.categoryType + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$t, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/D$t;", "Lz8/D;", "Ljp/tokyodisneyresort/portalapp/ui/main/c;", "state", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/main/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/main/c;", "()Ljp/tokyodisneyresort/portalapp/ui/main/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StateUpdated extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final c state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StateUpdated(c state) {
            super(null);
            C4448t.f(state, "state");
            this.state = state;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getState() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StateUpdated) && C4448t.a(this.state, ((StateUpdated) other).state);
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "StateUpdated(state=" + this.state + ")";
        }
    }

    /* JADX INFO: renamed from: z8.D$u, reason: from toString */
    /* JADX INFO: compiled from: MainScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lz8/D$u;", "Lz8/D;", "", "isLatest", "", "error", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UpdateVersionGot extends D {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Boolean isLatest;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Throwable error;

        public UpdateVersionGot(Boolean bool, Throwable th) {
            super(null);
            this.isLatest = bool;
            this.error = th;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Boolean getIsLatest() {
            return this.isLatest;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateVersionGot)) {
                return false;
            }
            UpdateVersionGot updateVersionGot = (UpdateVersionGot) other;
            return C4448t.a(this.isLatest, updateVersionGot.isLatest) && C4448t.a(this.error, updateVersionGot.error);
        }

        public int hashCode() {
            Boolean bool = this.isLatest;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Throwable th = this.error;
            return iHashCode + (th != null ? th.hashCode() : 0);
        }

        public String toString() {
            return "UpdateVersionGot(isLatest=" + this.isLatest + ", error=" + this.error + ")";
        }
    }

    public /* synthetic */ D(C4440k c4440k) {
        this();
    }

    private D() {
    }
}
