package T7;

import O7.EnumC0719l;
import O7.N;
import O7.u0;
import io.realm.C1508f0;
import io.realm.EnumC1610u;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.W;
import io.realm.Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.ETagFacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilitiesService;
import jp.tokyodisneyresort.portalapp.domain.apis.FacilityService;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitiesResponseV4;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityConditionResponseV7;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityFilterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilityScheduleResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShopConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.Station;
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;
import jp.tokyodisneyresort.portalapp.utils.z0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import ya.K0;
import za.G;

/* JADX INFO: compiled from: FacilityLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u0004\u0018\u00010#2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b+\u0010%J\u0017\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u0004\u0018\u00010*2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\b\u0012\u0004\u0012\u0002000\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b1\u0010%J\u0017\u00103\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u0012¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u0004\u0018\u0001002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u0004\u0018\u0001002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b7\u00104J\u001f\u00109\u001a\b\u0012\u0004\u0012\u0002080\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b9\u0010%J\u0017\u0010:\u001a\u0004\u0018\u0001082\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u0004\u0018\u0001082\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b?\u0010%J\u0017\u0010@\u001a\u0004\u0018\u00010>2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bE\u0010%J\u0013\u0010F\u001a\b\u0012\u0004\u0012\u00020>0\n¢\u0006\u0004\bF\u0010GJ\u0013\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\n¢\u0006\u0004\bI\u0010GJ\u0013\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\n¢\u0006\u0004\bK\u0010GJ\u001f\u0010M\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010L\u001a\u00020\u000b¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bO\u0010\u0015J\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0\n¢\u0006\u0004\bQ\u0010GJ\u0015\u0010U\u001a\u00020T2\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020T2\u0006\u0010S\u001a\u00020W¢\u0006\u0004\bX\u0010YJ\u0015\u0010\\\u001a\u00020T2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\u0015\u0010`\u001a\u00020T2\u0006\u0010_\u001a\u00020^¢\u0006\u0004\b`\u0010aJ\u0015\u0010d\u001a\u00020c2\u0006\u0010b\u001a\u00020\u0012¢\u0006\u0004\bd\u0010eJ!\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bf\u0010%J\u001b\u0010g\u001a\u0004\u0018\u00010>2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bg\u0010hJ!\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bi\u0010%J!\u0010j\u001a\b\u0012\u0004\u0012\u00020*0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bj\u0010%J!\u0010k\u001a\b\u0012\u0004\u0012\u0002000\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bk\u0010%J\u000f\u0010l\u001a\u00020TH\u0002¢\u0006\u0004\bl\u0010mR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y¨\u0006z"}, d2 = {"LT7/f;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "facilityService", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "facilitiesService", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "etagFacilityService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;)V", "", "LO7/l;", "types", "LO7/N;", "park", "LP7/a;", "p", "(Ljava/util/List;LO7/N;)Ljava/util/List;", "", "facilityCode", "v", "(Ljava/lang/String;)LP7/a;", "", "T", "()Z", "facilityCodes", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "k", "(Ljava/util/List;)Ljava/util/List;", "", "id", "h", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "i", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "n", "(LO7/N;)Ljava/util/List;", "l", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "m", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "z", "x", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "y", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "L", "locationCode", "K", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "I", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "J", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "D", "B", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "C", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "H", "F", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "M", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "Q", "E", "()Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "A", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "S", "facilityCategory", "s", "(Ljava/lang/String;LO7/l;)LP7/a;", "t", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "w", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;", "response", "Lza/G;", "V", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityConditionResponseV7;", "X", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityConditionResponseV7;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityFilterResponse;", "facilityFilterResponse", "b0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityFilterResponse;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityScheduleResponse;", "facilityScheduleResponse", "Z", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityScheduleResponse;)V", "date", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "U", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "j", "G", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "N", "O", "P", "f", "()V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "u", "()Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "r", "()Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "o", "()Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FacilityService facilityService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FacilitiesService facilitiesService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ETagFacilityService etagFacilityService;

    /* JADX INFO: compiled from: FacilityLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0719l.values().length];
            try {
                iArr[EnumC0719l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0719l.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0719l.RESTAURANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC0719l.GREETING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC0719l.SHOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC0719l.SERVICE_SPOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    @p042o7.a
    public f(FacilityService facilityService, FacilitiesService facilitiesService, ETagFacilityService eTagFacilityService) {
        t.f(facilityService, "facilityService");
        t.f(facilitiesService, "facilitiesService");
        t.f(eTagFacilityService, "etagFacilityService");
        this.facilityService = facilityService;
        this.facilitiesService = facilitiesService;
        this.etagFacilityService = eTagFacilityService;
    }

    private final ServiceSpot G(String facilityCode) {
        if (facilityCode == null) {
            return null;
        }
        M mC = z0.a.c();
        try {
            ServiceSpot serviceSpot = (ServiceSpot) mC.x1(ServiceSpot.class).t("facilityCode", facilityCode).x();
            ServiceSpot serviceSpot2 = serviceSpot != null ? (ServiceSpot) mC.U0(serviceSpot) : null;
            Ia.b.a(mC, (Throwable) null);
            return serviceSpot2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    private final List<AttractionV2> N(N park) {
        new ArrayList();
        M mC = z0.a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(AttractionV2.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List<AttractionV2> listW0 = mC.W0(realmQueryQ.w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    private final List<Greeting> O(N park) {
        new ArrayList();
        M mC = z0.a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(Greeting.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List<Greeting> listW0 = mC.W0(realmQueryQ.w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    private final List<Shop> P(N park) {
        new ArrayList();
        M mC = z0.a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(Shop.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List<Shop> listW0 = mC.W0(realmQueryQ.w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ List R(f fVar, N n, int i, Object obj) {
        if ((i & 1) != 0) {
            n = null;
        }
        return fVar.Q(n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x0187  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x024a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    public static final void W(M m, FacilitiesResponseV4 facilitiesResponseV4, M m2) {
        W<SnapPhoto> wGn;
        SnapPhotoConditionV5 snapPhotoConditionV5An;
        Object next;
        W<SnapPhoto> wGn2;
        W<ServiceSpot> wEn;
        W<Restaurant> wDn;
        RestaurantConditionV5 restaurantConditionV5Bn;
        Object next2;
        W<Restaurant> wDn2;
        W<Shop> wFn;
        ShopConditionV5 shopConditionV5Bn;
        Object next3;
        W<Shop> wFn2;
        W<Greeting> wBn;
        Greeting greeting;
        Object next4;
        W<Greeting> wBn2;
        W<Entertainment> wAn;
        Entertainment entertainment;
        Object next5;
        W<Entertainment> wAn2;
        W<AttractionV2> wZm;
        AttractionConditionV7 attractionConditionV7Cn;
        Object next6;
        W<AttractionV2> wZm2;
        FacilitiesResponseV4 facilitiesResponseV5 = (FacilitiesResponseV4) m.x1(FacilitiesResponseV4.class).x();
        List listC1 = (facilitiesResponseV5 == null || (wZm2 = facilitiesResponseV5.Zm()) == null) ? null : q.c1(wZm2);
        for (AttractionV2 attractionV2 : facilitiesResponseV4.Zm()) {
            long id = attractionV2.getId();
            if (listC1 != null) {
                Iterator it = listC1.iterator();
                do {
                    if (!it.hasNext()) {
                        next6 = null;
                        break;
                    }
                    next6 = it.next();
                } while (((AttractionV2) next6).getId() != id);
                AttractionV2 attractionV3 = (AttractionV2) next6;
                if (attractionV3 != null) {
                    attractionConditionV7Cn = attractionV3.cn();
                } else {
                    attractionConditionV7Cn = null;
                }
            } else {
                attractionConditionV7Cn = null;
            }
            attractionV2.on(attractionConditionV7Cn);
        }
        if (facilitiesResponseV5 != null && (wZm = facilitiesResponseV5.Zm()) != null) {
            wZm.n();
        }
        List listC2 = (facilitiesResponseV5 == null || (wAn2 = facilitiesResponseV5.an()) == null) ? null : q.c1(wAn2);
        for (Entertainment entertainment2 : facilitiesResponseV4.an()) {
            long id2 = entertainment2.getId();
            if (listC2 != null) {
                Iterator it2 = listC2.iterator();
                do {
                    if (!it2.hasNext()) {
                        next5 = null;
                        break;
                    }
                    next5 = it2.next();
                } while (((Entertainment) next5).getId() != id2);
                entertainment = (Entertainment) next5;
            } else {
                entertainment = null;
            }
            entertainment2.sn(entertainment != null ? entertainment.an() : null);
            entertainment2.tn(entertainment != null ? entertainment.nn() : null);
        }
        if (facilitiesResponseV5 != null && (wAn = facilitiesResponseV5.an()) != null) {
            wAn.n();
        }
        List listC3 = (facilitiesResponseV5 == null || (wBn2 = facilitiesResponseV5.bn()) == null) ? null : q.c1(wBn2);
        for (Greeting greeting2 : facilitiesResponseV4.bn()) {
            long id3 = greeting2.getId();
            if (listC3 != null) {
                Iterator it3 = listC3.iterator();
                do {
                    if (!it3.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it3.next();
                } while (((Greeting) next4).getId() != id3);
                greeting = (Greeting) next4;
            } else {
                greeting = null;
            }
            greeting2.ln(greeting != null ? greeting.bn() : null);
            greeting2.mn(greeting != null ? greeting.in() : null);
        }
        if (facilitiesResponseV5 != null && (wBn = facilitiesResponseV5.bn()) != null) {
            wBn.n();
        }
        List listC4 = (facilitiesResponseV5 == null || (wFn2 = facilitiesResponseV5.fn()) == null) ? null : q.c1(wFn2);
        for (Shop shop : facilitiesResponseV4.fn()) {
            long id4 = shop.getId();
            if (listC4 != null) {
                Iterator it4 = listC4.iterator();
                do {
                    if (!it4.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it4.next();
                } while (((Shop) next3).getId() != id4);
                Shop shop2 = (Shop) next3;
                if (shop2 != null) {
                    shopConditionV5Bn = shop2.bn();
                } else {
                    shopConditionV5Bn = null;
                }
            } else {
                shopConditionV5Bn = null;
            }
            shop.qn(shopConditionV5Bn);
        }
        if (facilitiesResponseV5 != null && (wFn = facilitiesResponseV5.fn()) != null) {
            wFn.n();
        }
        List listC5 = (facilitiesResponseV5 == null || (wDn2 = facilitiesResponseV5.dn()) == null) ? null : q.c1(wDn2);
        for (Restaurant restaurant : facilitiesResponseV4.dn()) {
            long id5 = restaurant.getId();
            if (listC5 != null) {
                Iterator it5 = listC5.iterator();
                do {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                } while (((Restaurant) next2).getId() != id5);
                Restaurant restaurant2 = (Restaurant) next2;
                if (restaurant2 != null) {
                    restaurantConditionV5Bn = restaurant2.bn();
                } else {
                    restaurantConditionV5Bn = null;
                }
            } else {
                restaurantConditionV5Bn = null;
            }
            restaurant.un(restaurantConditionV5Bn);
        }
        if (facilitiesResponseV5 != null && (wDn = facilitiesResponseV5.dn()) != null) {
            wDn.n();
        }
        if (facilitiesResponseV5 != null && (wEn = facilitiesResponseV5.en()) != null) {
            wEn.n();
        }
        List listC6 = (facilitiesResponseV5 == null || (wGn2 = facilitiesResponseV5.gn()) == null) ? null : q.c1(wGn2);
        for (SnapPhoto snapPhoto : facilitiesResponseV4.gn()) {
            long id6 = snapPhoto.getId();
            if (listC6 != null) {
                Iterator it6 = listC6.iterator();
                do {
                    if (!it6.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it6.next();
                } while (((SnapPhoto) next).getId() != id6);
                SnapPhoto snapPhoto2 = (SnapPhoto) next;
                if (snapPhoto2 != null) {
                    snapPhotoConditionV5An = snapPhoto2.an();
                } else {
                    snapPhotoConditionV5An = null;
                }
            } else {
                snapPhotoConditionV5An = null;
            }
            snapPhoto.jn(snapPhotoConditionV5An);
        }
        if (facilitiesResponseV5 != null && (wGn = facilitiesResponseV5.gn()) != null) {
            wGn.n();
        }
        if (facilitiesResponseV5 != null) {
            facilitiesResponseV5.Tm();
        }
        m.t1(facilitiesResponseV4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(M m, FacilityConditionResponseV7 facilityConditionResponseV7, M m2) {
        C1508f0 c1508f0W = m.x1(AttractionConditionV7.class).w();
        t.c(c1508f0W);
        Iterator<E> it = c1508f0W.iterator();
        while (it.hasNext()) {
            ((AttractionConditionV7) it.next()).en().n();
        }
        c1508f0W.a();
        C1508f0 c1508f0W2 = m.x1(EntertainmentConditionV7.class).w();
        t.c(c1508f0W2);
        Iterator<E> it2 = c1508f0W2.iterator();
        while (it2.hasNext()) {
            ((EntertainmentConditionV7) it2.next()).cn().n();
        }
        c1508f0W2.a();
        C1508f0 c1508f0W3 = m.x1(GreetingConditionV5.class).w();
        t.c(c1508f0W3);
        Iterator<E> it3 = c1508f0W3.iterator();
        while (it3.hasNext()) {
            ((GreetingConditionV5) it3.next()).fn().n();
        }
        c1508f0W3.a();
        C1508f0 c1508f0W4 = m.x1(ShopConditionV5.class).w();
        t.c(c1508f0W4);
        Iterator<E> it4 = c1508f0W4.iterator();
        while (it4.hasNext()) {
            ((ShopConditionV5) it4.next()).dn().n();
        }
        c1508f0W4.a();
        C1508f0 c1508f0W5 = m.x1(RestaurantConditionV5.class).w();
        t.c(c1508f0W5);
        Iterator<E> it5 = c1508f0W5.iterator();
        while (it5.hasNext()) {
            ((RestaurantConditionV5) it5.next()).dn().n();
        }
        c1508f0W5.a();
        C1508f0 c1508f0W6 = m.x1(SnapPhotoConditionV5.class).w();
        t.c(c1508f0W6);
        Iterator<E> it6 = c1508f0W6.iterator();
        while (it6.hasNext()) {
            ((SnapPhotoConditionV5) it6.next()).dn().n();
        }
        c1508f0W6.a();
        for (AttractionConditionV7 attractionConditionV7 : facilityConditionResponseV7.Zm()) {
            AttractionConditionV7 attractionConditionV8 = (AttractionConditionV7) m.b1(attractionConditionV7, new EnumC1610u[0]);
            AttractionV2 attractionV2 = (AttractionV2) m.x1(AttractionV2.class).t("facilityCode", attractionConditionV7.a4()).x();
            if (attractionV2 != null) {
                attractionV2.on(attractionConditionV8);
            }
        }
        for (EntertainmentConditionV7 entertainmentConditionV7 : facilityConditionResponseV7.an()) {
            EntertainmentConditionV7 entertainmentConditionV8 = (EntertainmentConditionV7) m.b1(entertainmentConditionV7, new EnumC1610u[0]);
            Entertainment entertainment = (Entertainment) m.x1(Entertainment.class).t("facilityCode", entertainmentConditionV7.a4()).x();
            if (entertainment != null) {
                entertainment.sn(entertainmentConditionV8);
            }
        }
        for (GreetingConditionV5 greetingConditionV5 : facilityConditionResponseV7.bn()) {
            GreetingConditionV5 greetingConditionV6 = (GreetingConditionV5) m.b1(greetingConditionV5, new EnumC1610u[0]);
            Greeting greeting = (Greeting) m.x1(Greeting.class).t("facilityCode", greetingConditionV5.a4()).x();
            if (greeting != null) {
                greeting.ln(greetingConditionV6);
            }
        }
        for (ShopConditionV5 shopConditionV5 : facilityConditionResponseV7.dn()) {
            ShopConditionV5 shopConditionV6 = (ShopConditionV5) m.b1(shopConditionV5, new EnumC1610u[0]);
            Shop shop = (Shop) m.x1(Shop.class).t("facilityCode", shopConditionV5.a4()).x();
            if (shop != null) {
                shop.qn(shopConditionV6);
            }
        }
        for (RestaurantConditionV5 restaurantConditionV5 : facilityConditionResponseV7.cn()) {
            RestaurantConditionV5 restaurantConditionV6 = (RestaurantConditionV5) m.b1(restaurantConditionV5, new EnumC1610u[0]);
            Restaurant restaurant = (Restaurant) m.x1(Restaurant.class).t("facilityCode", restaurantConditionV5.a4()).x();
            if (restaurant != null) {
                restaurant.un(restaurantConditionV6);
            }
        }
        for (SnapPhotoConditionV5 snapPhotoConditionV5 : facilityConditionResponseV7.en()) {
            SnapPhotoConditionV5 snapPhotoConditionV6 = (SnapPhotoConditionV5) m.b1(snapPhotoConditionV5, new EnumC1610u[0]);
            SnapPhoto snapPhoto = (SnapPhoto) m.x1(SnapPhoto.class).t("facilityCode", snapPhotoConditionV5.a4()).x();
            if (snapPhoto != null) {
                snapPhoto.jn(snapPhotoConditionV6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(M m, FacilityScheduleResponse facilityScheduleResponse, M m2) {
        C1508f0<FacilityScheduleResponse> c1508f0W = m.x1(FacilityScheduleResponse.class).w();
        t.c(c1508f0W);
        for (FacilityScheduleResponse facilityScheduleResponse2 : c1508f0W) {
            W<GreetingSchedule> wAn = facilityScheduleResponse2.an();
            for (GreetingSchedule greetingSchedule : wAn) {
                greetingSchedule.Zm().n();
                greetingSchedule.bn().n();
            }
            wAn.n();
            W<EntertainmentSchedule> wZm = facilityScheduleResponse2.Zm();
            for (EntertainmentSchedule entertainmentSchedule : wZm) {
                entertainmentSchedule.Zm().n();
                entertainmentSchedule.cn().n();
            }
            wZm.n();
        }
        c1508f0W.a();
        W<GreetingSchedule> wAn2 = facilityScheduleResponse.an();
        ArrayList arrayList = new ArrayList();
        for (GreetingSchedule greetingSchedule2 : wAn2) {
            if (greetingSchedule2.an() != null) {
                arrayList.add(greetingSchedule2);
            }
        }
        GreetingSchedule[] greetingScheduleArr = (GreetingSchedule[]) arrayList.toArray(new GreetingSchedule[0]);
        facilityScheduleResponse.cn(new W<>(Arrays.copyOf(greetingScheduleArr, greetingScheduleArr.length)));
        W<EntertainmentSchedule> wZm2 = facilityScheduleResponse.Zm();
        ArrayList arrayList2 = new ArrayList();
        for (EntertainmentSchedule entertainmentSchedule2 : wZm2) {
            if (entertainmentSchedule2.bn() != null) {
                arrayList2.add(entertainmentSchedule2);
            }
        }
        EntertainmentSchedule[] entertainmentScheduleArr = (EntertainmentSchedule[]) arrayList2.toArray(new EntertainmentSchedule[0]);
        facilityScheduleResponse.bn(new W<>(Arrays.copyOf(entertainmentScheduleArr, entertainmentScheduleArr.length)));
        m.t1(facilityScheduleResponse);
        C1508f0<GreetingSchedule> c1508f0W2 = m.x1(GreetingSchedule.class).w();
        t.e(c1508f0W2, "findAll(...)");
        for (GreetingSchedule greetingSchedule3 : c1508f0W2) {
            Greeting greeting = (Greeting) m.x1(Greeting.class).s("id", greetingSchedule3.an()).x();
            if (greeting != null) {
                greeting.mn(greetingSchedule3);
            }
        }
        C1508f0<EntertainmentSchedule> c1508f0W3 = m.x1(EntertainmentSchedule.class).w();
        t.e(c1508f0W3, "findAll(...)");
        for (EntertainmentSchedule entertainmentSchedule3 : c1508f0W3) {
            Entertainment entertainment = (Entertainment) m.x1(Entertainment.class).s("id", entertainmentSchedule3.bn()).x();
            if (entertainment != null) {
                entertainment.tn(entertainmentSchedule3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(M m, FacilityFilterResponse facilityFilterResponse, M m2) {
        m.x1(FacilityFilterGroup.class).w().a();
        C1508f0 c1508f0W = m.x1(FacilityFilter.class).w();
        t.c(c1508f0W);
        Iterator<E> it = c1508f0W.iterator();
        while (it.hasNext()) {
            ((FacilityFilter) it.next()).cn().n();
        }
        c1508f0W.a();
        m.s1(facilityFilterResponse.Zm());
    }

    private final void f() {
        final String str = "https://api-portal.tokyodisneyresort.jp/rest/v4/facilities";
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: T7.e
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.g(mC, str, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m, String str, M m2) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.Tm();
        }
    }

    private final List<AttractionV2> j(N park) {
        List<AttractionV2> listK;
        W<AttractionV2> wZm;
        M mC = z0.a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wZm = facilitiesResponseV4.Zm()) == null || (listK = K0.a(wZm, mC, park)) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ List q(f fVar, List list, N n, int i, Object obj) {
        if ((i & 2) != 0) {
            n = null;
        }
        return fVar.p(list, n);
    }

    public final List<HotelSpot> A() {
        q.k();
        M mC = z0.a.c();
        try {
            List<HotelSpot> listW0 = mC.W0(mC.x1(HotelSpot.class).w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Restaurant B(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            Restaurant restaurant = (Restaurant) mC.x1(Restaurant.class).s("id", Long.valueOf(id)).x();
            if (restaurant != null) {
                zU0 = mC.U0(restaurant);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Restaurant) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Restaurant C(String facilityCode) {
        if (facilityCode == null) {
            return null;
        }
        M mC = z0.a.c();
        try {
            Restaurant restaurant = (Restaurant) mC.x1(Restaurant.class).t("facilityCode", facilityCode).x();
            Restaurant restaurant2 = restaurant != null ? (Restaurant) mC.U0(restaurant) : null;
            Ia.b.a(mC, (Throwable) null);
            return restaurant2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Restaurant> D(N park) {
        List<Restaurant> listK;
        W<Restaurant> wDn;
        M mC = z0.a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wDn = facilitiesResponseV4.dn()) == null || (listK = K0.a(wDn, mC, park)) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<ServiceSpot> E() {
        q.k();
        M mC = z0.a.c();
        try {
            List listW0 = mC.W0(mC.x1(ServiceSpot.class).w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listW0) {
                ServiceSpotType serviceSpotTypeKn = ((ServiceSpot) obj).kn();
                if ((serviceSpotTypeKn != null ? serviceSpotTypeKn.an() : null) == u0.RESTROOM) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final ServiceSpot F(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            ServiceSpot serviceSpot = (ServiceSpot) mC.x1(ServiceSpot.class).s("id", Long.valueOf(id)).x();
            if (serviceSpot != null) {
                zU0 = mC.U0(serviceSpot);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (ServiceSpot) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<ServiceSpot> H(N park) {
        List<ServiceSpot> listK;
        W<ServiceSpot> wEn;
        M mC = z0.a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wEn = facilitiesResponseV4.en()) == null || (listK = K0.a(wEn, mC, park)) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Shop I(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            Shop shop = (Shop) mC.x1(Shop.class).s("id", Long.valueOf(id)).x();
            if (shop != null) {
                zU0 = mC.U0(shop);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Shop) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Shop J(String facilityCode) {
        Z zU0;
        M mC = z0.a.c();
        try {
            Shop shop = (Shop) mC.x1(Shop.class).t("facilityCode", facilityCode).x();
            if (shop != null) {
                zU0 = mC.U0(shop);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Shop) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Shop K(String locationCode) {
        Z zU0;
        t.f(locationCode, "locationCode");
        M mC = z0.a.c();
        try {
            Shop shop = (Shop) mC.x1(Shop.class).t("locationCode", locationCode).x();
            if (shop != null) {
                zU0 = mC.U0(shop);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Shop) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Shop> L(N park) {
        List<Shop> listK;
        W<Shop> wFn;
        M mC = z0.a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wFn = facilitiesResponseV4.fn()) == null || (listK = K0.a(wFn, mC, park)) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final SnapPhoto M(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            SnapPhoto snapPhoto = (SnapPhoto) mC.x1(SnapPhoto.class).s("id", Long.valueOf(id)).x();
            if (snapPhoto != null) {
                zU0 = mC.U0(snapPhoto);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (SnapPhoto) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<P7.a> Q(N park) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(N(park));
        arrayList.addAll(O(park));
        arrayList.addAll(P(park));
        M mC = z0.a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(SnapPhoto.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List listW0 = mC.W0(realmQueryQ.w());
            t.e(listW0, "copyFromRealm(...)");
            arrayList.addAll(listW0);
            Ia.b.a(mC, (Throwable) null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Station> S() {
        q.k();
        M mC = z0.a.c();
        try {
            List<Station> listW0 = mC.W0(mC.x1(Station.class).w());
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean T() {
        M mC = z0.a.c();
        try {
            boolean z = mC.x1(FacilitiesResponseV4.class).g() > 0;
            Ia.b.a(mC, (Throwable) null);
            return z;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final FacilitySuspensionResponse U(String date) throws ServerErrorException {
        t.f(date, "date");
        FacilitySuspensionResponse facilitySuspensionResponse = (FacilitySuspensionResponse) this.facilityService.requestFacilitySuspensions(date).execute().body();
        if (facilitySuspensionResponse != null) {
            return facilitySuspensionResponse;
        }
        throw new ServerErrorException();
    }

    public final void V(final FacilitiesResponseV4 response) throws Exception {
        t.f(response, "response");
        try {
            final M mC = z0.a.c();
            try {
                mC.k1(new M.a() { // from class: T7.b
                    @Override // io.realm.M.a
                    public final void a(M m) {
                        f.W(mC, response, m);
                    }
                });
                G g = G.a;
                Ia.b.a(mC, (Throwable) null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            f();
            throw e;
        }
    }

    public final void X(final FacilityConditionResponseV7 response) {
        t.f(response, "response");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: T7.c
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.Y(mC, response, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void Z(final FacilityScheduleResponse facilityScheduleResponse) {
        t.f(facilityScheduleResponse, "facilityScheduleResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: T7.d
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.a0(mC, facilityScheduleResponse, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void b0(final FacilityFilterResponse facilityFilterResponse) {
        t.f(facilityFilterResponse, "facilityFilterResponse");
        final M mC = z0.a.c();
        try {
            mC.k1(new M.a() { // from class: T7.a
                @Override // io.realm.M.a
                public final void a(M m) {
                    f.c0(mC, facilityFilterResponse, m);
                }
            });
            G g = G.a;
            Ia.b.a(mC, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final AttractionV2 h(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            AttractionV2 attractionV2 = (AttractionV2) mC.x1(AttractionV2.class).s("id", Long.valueOf(id)).x();
            if (attractionV2 != null) {
                zU0 = mC.U0(attractionV2);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (AttractionV2) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final AttractionV2 i(String facilityCode) {
        Z zU0;
        if (facilityCode == null) {
            return null;
        }
        M mC = z0.a.c();
        try {
            AttractionV2 attractionV2 = (AttractionV2) mC.x1(AttractionV2.class).t("facilityCode", facilityCode).x();
            if (attractionV2 != null) {
                zU0 = mC.U0(attractionV2);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (AttractionV2) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<AttractionV2> k(List<String> facilityCodes) {
        t.f(facilityCodes, "facilityCodes");
        if (facilityCodes.isEmpty()) {
            return q.k();
        }
        M mC = z0.a.c();
        try {
            List<AttractionV2> listW0 = mC.W0(mC.x1(AttractionV2.class).B("facilityCode", (String[]) facilityCodes.toArray(new String[0])).w());
            Ia.b.a(mC, (Throwable) null);
            t.c(listW0);
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Entertainment l(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            Entertainment entertainment = (Entertainment) mC.x1(Entertainment.class).s("id", Long.valueOf(id)).x();
            if (entertainment != null) {
                zU0 = mC.U0(entertainment);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Entertainment) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Entertainment m(String facilityCode) {
        Z zU0;
        if (facilityCode == null) {
            return null;
        }
        M mC = z0.a.c();
        try {
            Entertainment entertainment = (Entertainment) mC.x1(Entertainment.class).t("facilityCode", facilityCode).x();
            if (entertainment != null) {
                zU0 = mC.U0(entertainment);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Entertainment) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Entertainment> n(N park) {
        List<Entertainment> listK;
        W<Entertainment> wAn;
        M mC = z0.a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wAn = facilitiesResponseV4.an()) == null || (listK = K0.a(wAn, mC, park)) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final ETagFacilityService getEtagFacilityService() {
        return this.etagFacilityService;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<P7.a> p(List<? extends EnumC0719l> types, N park) throws NoWhenBranchMatchedException {
        t.f(types, "types");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            switch (a.a[((EnumC0719l) it.next()).ordinal()]) {
                case 1:
                    arrayList.addAll(j(park));
                    break;
                case 2:
                    arrayList.addAll(n(park));
                    break;
                case 3:
                    arrayList.addAll(D(park));
                    break;
                case 4:
                    arrayList.addAll(z(park));
                    break;
                case 5:
                    arrayList.addAll(L(park));
                    break;
                case 6:
                    arrayList.addAll(H(park));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final FacilitiesService getFacilitiesService() {
        return this.facilitiesService;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final P7.a s(String facilityCode, EnumC0719l facilityCategory) throws NoWhenBranchMatchedException {
        t.f(facilityCode, "facilityCode");
        t.f(facilityCategory, "facilityCategory");
        switch (a.a[facilityCategory.ordinal()]) {
            case 1:
                return i(facilityCode);
            case 2:
                return m(facilityCode);
            case 3:
                return C(facilityCode);
            case 4:
                return y(facilityCode);
            case 5:
                return J(facilityCode);
            case 6:
                return G(facilityCode);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final P7.a t(String facilityCode) {
        P7.a aVar;
        t.f(facilityCode, "facilityCode");
        List listN = q.n(new Class[]{AttractionV2.class, Entertainment.class, Greeting.class, Restaurant.class, Shop.class, ServiceSpot.class, SnapPhoto.class});
        M mC = z0.a.c();
        try {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                Object objX = mC.x1((Class) it.next()).t("facilityCode", facilityCode).x();
                if (objX != null) {
                    Z zU0 = mC.U0((Z) objX);
                    t.d(zU0, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.interfaces.FacilityBase");
                    aVar = (P7.a) zU0;
                    Ia.b.a(mC, (Throwable) null);
                    return aVar;
                }
            }
            aVar = null;
            Ia.b.a(mC, (Throwable) null);
            return aVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final FacilityService getFacilityService() {
        return this.facilityService;
    }

    public final P7.a v(String facilityCode) {
        AttractionV2 attractionV2I = i(facilityCode);
        return attractionV2I != null ? attractionV2I : y(facilityCode);
    }

    public final List<FacilityFilterGroup> w() {
        M mC = z0.a.c();
        try {
            List<FacilityFilterGroup> listW0 = mC.W0(mC.x1(FacilityFilterGroup.class).w());
            Ia.b.a(mC, (Throwable) null);
            t.e(listW0, "use(...)");
            return listW0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Greeting x(long id) {
        Z zU0;
        M mC = z0.a.c();
        try {
            Greeting greeting = (Greeting) mC.x1(Greeting.class).s("id", Long.valueOf(id)).x();
            if (greeting != null) {
                zU0 = mC.U0(greeting);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Greeting) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Greeting y(String facilityCode) {
        Z zU0;
        if (facilityCode == null) {
            return null;
        }
        M mC = z0.a.c();
        try {
            Greeting greeting = (Greeting) mC.x1(Greeting.class).t("facilityCode", facilityCode).x();
            if (greeting != null) {
                zU0 = mC.U0(greeting);
                G g = G.a;
            } else {
                zU0 = null;
            }
            Ia.b.a(mC, (Throwable) null);
            return (Greeting) zU0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Greeting> z(N park) {
        List<Greeting> listK;
        W<Greeting> wBn;
        M mC = z0.a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wBn = facilitiesResponseV4.bn()) == null || (listK = K0.a(wBn, mC, park)) == null) {
                listK = q.k();
            }
            Ia.b.a(mC, (Throwable) null);
            return listK;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }
}
