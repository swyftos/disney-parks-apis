package Q7;

import L7.EnumC1451l;
import L7.N;
import L7.u0;
import io.realm.C3483f0;
import io.realm.EnumC3590u;
import io.realm.M;
import io.realm.RealmQuery;
import io.realm.W;
import io.realm.Z;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.B0;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.M0;
import p337za.G;
import retrofit2.Response;

/* JADX INFO: compiled from: FacilityLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001cJ!\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u000e¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u0004\u0018\u00010!2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u0004\u0018\u00010*2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010*2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\b\u0012\u0004\u0012\u0002010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b2\u0010,J\u0017\u00103\u001a\u0004\u0018\u0001012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u0004\u0018\u0001012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b8\u0010,J\u0017\u0010:\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u00020\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u0004\u0018\u0001072\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u0004\u0018\u0001072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b>\u0010;J\u001f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b@\u0010,J\u0017\u0010A\u001a\u0004\u0018\u00010?2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u0004\u0018\u00010?2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bF\u0010,J\u0017\u0010G\u001a\u0004\u0018\u00010E2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\bL\u0010,J\u0013\u0010M\u001a\b\u0012\u0004\u0012\u00020E0\u000e¢\u0006\u0004\bM\u0010NJ\u0013\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u000e¢\u0006\u0004\bP\u0010NJ\u0013\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0\u000e¢\u0006\u0004\bR\u0010NJ\u001f\u0010T\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010S\u001a\u00020\u000f¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bV\u0010\u0019J\u0013\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u000e¢\u0006\u0004\bX\u0010NJ\u0015\u0010[\u001a\u00020\n2\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\u00020\n2\u0006\u0010Z\u001a\u00020]¢\u0006\u0004\b^\u0010_J\u0015\u0010b\u001a\u00020\n2\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ\u0015\u0010f\u001a\u00020\n2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\u0015\u0010j\u001a\u00020i2\u0006\u0010h\u001a\u00020\u0016¢\u0006\u0004\bj\u0010kJ!\u0010l\u001a\b\u0012\u0004\u0012\u00020!0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bl\u0010,J\u001b\u0010m\u001a\u0004\u0018\u00010E2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\bm\u0010nJ!\u0010o\u001a\b\u0012\u0004\u0012\u00020!0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bo\u0010,J!\u0010p\u001a\b\u0012\u0004\u0012\u0002010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bp\u0010,J!\u0010q\u001a\b\u0012\u0004\u0012\u0002070\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\bq\u0010,J\u000f\u0010r\u001a\u00020\nH\u0002¢\u0006\u0004\br\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~¨\u0006\u007f"}, d2 = {"LQ7/f;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "facilityService", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "facilitiesService", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "etagFacilityService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;)V", "Lza/G;", "h", "()V", "i", "", "LL7/l;", "types", "LL7/N;", "park", "LM7/a;", "r", "(Ljava/util/List;LL7/N;)Ljava/util/List;", "", "facilityCode", "x", "(Ljava/lang/String;)LM7/a;", "", "V", "()Z", "X", "Y", "W", "facilityCodes", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "m", "(Ljava/util/List;)Ljava/util/List;", "", "id", "j", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "k", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "p", "(LL7/N;)Ljava/util/List;", "n", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "o", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "B", "z", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "A", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "N", "locationCode", "M", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "K", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "L", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "F", "D", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "E", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "J", "H", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "O", "(J)Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhoto;", "S", "G", "()Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelSpot;", "C", "Ljp/tokyodisneyresort/portalapp/domain/data/Station;", "U", "facilityCategory", "u", "(Ljava/lang/String;LL7/l;)LM7/a;", "v", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "y", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;", "response", "a0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitiesResponseV4;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityConditionResponseV7;", "c0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityConditionResponseV7;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityFilterResponse;", "facilityFilterResponse", "g0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityFilterResponse;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityScheduleResponse;", "facilityScheduleResponse", "e0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilityScheduleResponse;)V", "date", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "Z", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "l", "I", "(Ljava/lang/String;)Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "P", "Q", "R", "f", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "w", "()Ljp/tokyodisneyresort/portalapp/domain/apis/FacilityService;", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "t", "()Ljp/tokyodisneyresort/portalapp/domain/apis/FacilitiesService;", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "q", "()Ljp/tokyodisneyresort/portalapp/domain/apis/ETagFacilityService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FacilityService facilityService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final FacilitiesService facilitiesService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ETagFacilityService etagFacilityService;

    /* JADX INFO: compiled from: FacilityLogic.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10137a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1451l.RESTAURANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1451l.GREETING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1451l.SHOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1451l.SERVICE_SPOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f10137a = iArr;
        }
    }

    @p139k7.a
    public f(FacilityService facilityService, FacilitiesService facilitiesService, ETagFacilityService etagFacilityService) {
        C4448t.f(facilityService, "facilityService");
        C4448t.f(facilitiesService, "facilitiesService");
        C4448t.f(etagFacilityService, "etagFacilityService");
        this.facilityService = facilityService;
        this.facilitiesService = facilitiesService;
        this.etagFacilityService = etagFacilityService;
    }

    private final ServiceSpot I(String facilityCode) throws IOException {
        if (facilityCode == null) {
            return null;
        }
        M mC = B0.f46809a.c();
        try {
            ServiceSpot serviceSpot = (ServiceSpot) mC.x1(ServiceSpot.class).t("facilityCode", facilityCode).x();
            ServiceSpot serviceSpot2 = serviceSpot != null ? (ServiceSpot) mC.N0(serviceSpot) : null;
            Ia.b.a(mC, null);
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

    private final List<AttractionV2> P(N park) throws IOException {
        new ArrayList();
        M mC = B0.f46809a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(AttractionV2.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List<AttractionV2> listW0 = mC.W0(realmQueryQ.w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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

    private final List<Greeting> Q(N park) throws IOException {
        new ArrayList();
        M mC = B0.f46809a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(Greeting.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List<Greeting> listW0 = mC.W0(realmQueryQ.w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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

    private final List<Shop> R(N park) throws IOException {
        new ArrayList();
        M mC = B0.f46809a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(Shop.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List<Shop> listW0 = mC.W0(realmQueryQ.w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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

    public static /* synthetic */ List T(f fVar, N n10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n10 = null;
        }
        return fVar.S(n10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x0187  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x024a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    public static final void b0(M m10, FacilitiesResponseV4 facilitiesResponseV4, M m11) {
        W<SnapPhoto> wMn;
        SnapPhotoConditionV5 snapPhotoConditionV5Gn;
        Object next;
        W<SnapPhoto> wMn2;
        W<ServiceSpot> wKn;
        W<Restaurant> wJn;
        RestaurantConditionV5 restaurantConditionV5Hn;
        Object next2;
        W<Restaurant> wJn2;
        W<Shop> wLn;
        ShopConditionV5 shopConditionV5Hn;
        Object next3;
        W<Shop> wLn2;
        W<Greeting> wHn;
        Greeting greeting;
        Object next4;
        W<Greeting> wHn2;
        W<Entertainment> wGn;
        Entertainment entertainment;
        Object next5;
        W<Entertainment> wGn2;
        W<AttractionV2> wFn;
        AttractionConditionV7 attractionConditionV7In;
        Object next6;
        W<AttractionV2> wFn2;
        FacilitiesResponseV4 facilitiesResponseV5 = (FacilitiesResponseV4) m10.x1(FacilitiesResponseV4.class).x();
        List listC1 = (facilitiesResponseV5 == null || (wFn2 = facilitiesResponseV5.Fn()) == null) ? null : C4423q.c1(wFn2);
        for (AttractionV2 attractionV2 : facilitiesResponseV4.Fn()) {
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
                    attractionConditionV7In = attractionV3.In();
                } else {
                    attractionConditionV7In = null;
                }
            } else {
                attractionConditionV7In = null;
            }
            attractionV2.Un(attractionConditionV7In);
        }
        if (facilitiesResponseV5 != null && (wFn = facilitiesResponseV5.Fn()) != null) {
            wFn.n();
        }
        List listC2 = (facilitiesResponseV5 == null || (wGn2 = facilitiesResponseV5.Gn()) == null) ? null : C4423q.c1(wGn2);
        for (Entertainment entertainment2 : facilitiesResponseV4.Gn()) {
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
            entertainment2.Yn(entertainment != null ? entertainment.Gn() : null);
            entertainment2.Zn(entertainment != null ? entertainment.Tn() : null);
        }
        if (facilitiesResponseV5 != null && (wGn = facilitiesResponseV5.Gn()) != null) {
            wGn.n();
        }
        List listC3 = (facilitiesResponseV5 == null || (wHn2 = facilitiesResponseV5.Hn()) == null) ? null : C4423q.c1(wHn2);
        for (Greeting greeting2 : facilitiesResponseV4.Hn()) {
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
            greeting2.Rn(greeting != null ? greeting.Hn() : null);
            greeting2.Sn(greeting != null ? greeting.On() : null);
        }
        if (facilitiesResponseV5 != null && (wHn = facilitiesResponseV5.Hn()) != null) {
            wHn.n();
        }
        List listC4 = (facilitiesResponseV5 == null || (wLn2 = facilitiesResponseV5.Ln()) == null) ? null : C4423q.c1(wLn2);
        for (Shop shop : facilitiesResponseV4.Ln()) {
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
                    shopConditionV5Hn = shop2.Hn();
                } else {
                    shopConditionV5Hn = null;
                }
            } else {
                shopConditionV5Hn = null;
            }
            shop.Wn(shopConditionV5Hn);
        }
        if (facilitiesResponseV5 != null && (wLn = facilitiesResponseV5.Ln()) != null) {
            wLn.n();
        }
        List listC5 = (facilitiesResponseV5 == null || (wJn2 = facilitiesResponseV5.Jn()) == null) ? null : C4423q.c1(wJn2);
        for (Restaurant restaurant : facilitiesResponseV4.Jn()) {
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
                    restaurantConditionV5Hn = restaurant2.Hn();
                } else {
                    restaurantConditionV5Hn = null;
                }
            } else {
                restaurantConditionV5Hn = null;
            }
            restaurant.ao(restaurantConditionV5Hn);
        }
        if (facilitiesResponseV5 != null && (wJn = facilitiesResponseV5.Jn()) != null) {
            wJn.n();
        }
        if (facilitiesResponseV5 != null && (wKn = facilitiesResponseV5.Kn()) != null) {
            wKn.n();
        }
        List listC6 = (facilitiesResponseV5 == null || (wMn2 = facilitiesResponseV5.Mn()) == null) ? null : C4423q.c1(wMn2);
        for (SnapPhoto snapPhoto : facilitiesResponseV4.Mn()) {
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
                    snapPhotoConditionV5Gn = snapPhoto2.Gn();
                } else {
                    snapPhotoConditionV5Gn = null;
                }
            } else {
                snapPhotoConditionV5Gn = null;
            }
            snapPhoto.Pn(snapPhotoConditionV5Gn);
        }
        if (facilitiesResponseV5 != null && (wMn = facilitiesResponseV5.Mn()) != null) {
            wMn.n();
        }
        if (facilitiesResponseV5 != null) {
            facilitiesResponseV5.zn();
        }
        m10.t1(facilitiesResponseV4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(M m10, FacilityConditionResponseV7 facilityConditionResponseV7, M m11) {
        C3483f0 c3483f0W = m10.x1(AttractionConditionV7.class).w();
        C4448t.c(c3483f0W);
        Iterator<E> it = c3483f0W.iterator();
        while (it.hasNext()) {
            ((AttractionConditionV7) it.next()).Kn().n();
        }
        c3483f0W.a();
        C3483f0 c3483f0W2 = m10.x1(EntertainmentConditionV7.class).w();
        C4448t.c(c3483f0W2);
        Iterator<E> it2 = c3483f0W2.iterator();
        while (it2.hasNext()) {
            ((EntertainmentConditionV7) it2.next()).In().n();
        }
        c3483f0W2.a();
        C3483f0 c3483f0W3 = m10.x1(GreetingConditionV5.class).w();
        C4448t.c(c3483f0W3);
        Iterator<E> it3 = c3483f0W3.iterator();
        while (it3.hasNext()) {
            ((GreetingConditionV5) it3.next()).Ln().n();
        }
        c3483f0W3.a();
        C3483f0 c3483f0W4 = m10.x1(ShopConditionV5.class).w();
        C4448t.c(c3483f0W4);
        Iterator<E> it4 = c3483f0W4.iterator();
        while (it4.hasNext()) {
            ((ShopConditionV5) it4.next()).Jn().n();
        }
        c3483f0W4.a();
        C3483f0 c3483f0W5 = m10.x1(RestaurantConditionV5.class).w();
        C4448t.c(c3483f0W5);
        Iterator<E> it5 = c3483f0W5.iterator();
        while (it5.hasNext()) {
            ((RestaurantConditionV5) it5.next()).Jn().n();
        }
        c3483f0W5.a();
        C3483f0 c3483f0W6 = m10.x1(SnapPhotoConditionV5.class).w();
        C4448t.c(c3483f0W6);
        Iterator<E> it6 = c3483f0W6.iterator();
        while (it6.hasNext()) {
            ((SnapPhotoConditionV5) it6.next()).Jn().n();
        }
        c3483f0W6.a();
        for (AttractionConditionV7 attractionConditionV7 : facilityConditionResponseV7.Fn()) {
            AttractionConditionV7 attractionConditionV8 = (AttractionConditionV7) m10.b1(attractionConditionV7, new EnumC3590u[0]);
            AttractionV2 attractionV2 = (AttractionV2) m10.x1(AttractionV2.class).t("facilityCode", attractionConditionV7.a4()).x();
            if (attractionV2 != null) {
                attractionV2.Un(attractionConditionV8);
            }
        }
        for (EntertainmentConditionV7 entertainmentConditionV7 : facilityConditionResponseV7.Gn()) {
            EntertainmentConditionV7 entertainmentConditionV8 = (EntertainmentConditionV7) m10.b1(entertainmentConditionV7, new EnumC3590u[0]);
            Entertainment entertainment = (Entertainment) m10.x1(Entertainment.class).t("facilityCode", entertainmentConditionV7.a4()).x();
            if (entertainment != null) {
                entertainment.Yn(entertainmentConditionV8);
            }
        }
        for (GreetingConditionV5 greetingConditionV5 : facilityConditionResponseV7.Hn()) {
            GreetingConditionV5 greetingConditionV6 = (GreetingConditionV5) m10.b1(greetingConditionV5, new EnumC3590u[0]);
            Greeting greeting = (Greeting) m10.x1(Greeting.class).t("facilityCode", greetingConditionV5.a4()).x();
            if (greeting != null) {
                greeting.Rn(greetingConditionV6);
            }
        }
        for (ShopConditionV5 shopConditionV5 : facilityConditionResponseV7.Jn()) {
            ShopConditionV5 shopConditionV6 = (ShopConditionV5) m10.b1(shopConditionV5, new EnumC3590u[0]);
            Shop shop = (Shop) m10.x1(Shop.class).t("facilityCode", shopConditionV5.a4()).x();
            if (shop != null) {
                shop.Wn(shopConditionV6);
            }
        }
        for (RestaurantConditionV5 restaurantConditionV5 : facilityConditionResponseV7.In()) {
            RestaurantConditionV5 restaurantConditionV6 = (RestaurantConditionV5) m10.b1(restaurantConditionV5, new EnumC3590u[0]);
            Restaurant restaurant = (Restaurant) m10.x1(Restaurant.class).t("facilityCode", restaurantConditionV5.a4()).x();
            if (restaurant != null) {
                restaurant.ao(restaurantConditionV6);
            }
        }
        for (SnapPhotoConditionV5 snapPhotoConditionV5 : facilityConditionResponseV7.Kn()) {
            SnapPhotoConditionV5 snapPhotoConditionV6 = (SnapPhotoConditionV5) m10.b1(snapPhotoConditionV5, new EnumC3590u[0]);
            SnapPhoto snapPhoto = (SnapPhoto) m10.x1(SnapPhoto.class).t("facilityCode", snapPhotoConditionV5.a4()).x();
            if (snapPhoto != null) {
                snapPhoto.Pn(snapPhotoConditionV6);
            }
        }
    }

    private final void f() throws IOException {
        final String str = "https://api-portal.tokyodisneyresort.jp/rest/v4/facilities";
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Q7.e
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.g(mC, str, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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
    public static final void f0(M m10, FacilityScheduleResponse facilityScheduleResponse, M m11) {
        C3483f0<FacilityScheduleResponse> c3483f0W = m10.x1(FacilityScheduleResponse.class).w();
        C4448t.c(c3483f0W);
        for (FacilityScheduleResponse facilityScheduleResponse2 : c3483f0W) {
            W<GreetingSchedule> wGn = facilityScheduleResponse2.Gn();
            for (GreetingSchedule greetingSchedule : wGn) {
                greetingSchedule.Fn().n();
                greetingSchedule.Hn().n();
            }
            wGn.n();
            W<EntertainmentSchedule> wFn = facilityScheduleResponse2.Fn();
            for (EntertainmentSchedule entertainmentSchedule : wFn) {
                entertainmentSchedule.Fn().n();
                entertainmentSchedule.In().n();
            }
            wFn.n();
        }
        c3483f0W.a();
        W<GreetingSchedule> wGn2 = facilityScheduleResponse.Gn();
        ArrayList arrayList = new ArrayList();
        for (GreetingSchedule greetingSchedule2 : wGn2) {
            if (greetingSchedule2.Gn() != null) {
                arrayList.add(greetingSchedule2);
            }
        }
        GreetingSchedule[] greetingScheduleArr = (GreetingSchedule[]) arrayList.toArray(new GreetingSchedule[0]);
        facilityScheduleResponse.In(new W<>(Arrays.copyOf(greetingScheduleArr, greetingScheduleArr.length)));
        W<EntertainmentSchedule> wFn2 = facilityScheduleResponse.Fn();
        ArrayList arrayList2 = new ArrayList();
        for (EntertainmentSchedule entertainmentSchedule2 : wFn2) {
            if (entertainmentSchedule2.Hn() != null) {
                arrayList2.add(entertainmentSchedule2);
            }
        }
        EntertainmentSchedule[] entertainmentScheduleArr = (EntertainmentSchedule[]) arrayList2.toArray(new EntertainmentSchedule[0]);
        facilityScheduleResponse.Hn(new W<>(Arrays.copyOf(entertainmentScheduleArr, entertainmentScheduleArr.length)));
        m10.t1(facilityScheduleResponse);
        C3483f0<GreetingSchedule> c3483f0W2 = m10.x1(GreetingSchedule.class).w();
        C4448t.e(c3483f0W2, "findAll(...)");
        for (GreetingSchedule greetingSchedule3 : c3483f0W2) {
            Greeting greeting = (Greeting) m10.x1(Greeting.class).s("id", greetingSchedule3.Gn()).x();
            if (greeting != null) {
                greeting.Sn(greetingSchedule3);
            }
        }
        C3483f0<EntertainmentSchedule> c3483f0W3 = m10.x1(EntertainmentSchedule.class).w();
        C4448t.e(c3483f0W3, "findAll(...)");
        for (EntertainmentSchedule entertainmentSchedule3 : c3483f0W3) {
            Entertainment entertainment = (Entertainment) m10.x1(Entertainment.class).s("id", entertainmentSchedule3.Hn()).x();
            if (entertainment != null) {
                entertainment.Zn(entertainmentSchedule3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(M m10, String str, M m11) {
        LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) m10.x1(LastModifiedRealmObject.class).t("url", str).x();
        if (lastModifiedRealmObject != null) {
            lastModifiedRealmObject.zn();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(M m10, FacilityFilterResponse facilityFilterResponse, M m11) {
        m10.x1(FacilityFilterGroup.class).w().a();
        C3483f0 c3483f0W = m10.x1(FacilityFilter.class).w();
        C4448t.c(c3483f0W);
        Iterator<E> it = c3483f0W.iterator();
        while (it.hasNext()) {
            ((FacilityFilter) it.next()).In().n();
        }
        c3483f0W.a();
        m10.s1(facilityFilterResponse.Fn());
    }

    private final List<AttractionV2> l(N park) throws IOException {
        List<AttractionV2> listK;
        W<AttractionV2> wFn;
        M mC = B0.f46809a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wFn = facilitiesResponseV4.Fn()) == null || (listK = M0.a(wFn, mC, park)) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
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

    public static /* synthetic */ List s(f fVar, List list, N n10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            n10 = null;
        }
        return fVar.r(list, n10);
    }

    public final Greeting A(String facilityCode) throws IOException {
        Z zN0;
        if (facilityCode == null) {
            return null;
        }
        M mC = B0.f46809a.c();
        try {
            Greeting greeting = (Greeting) mC.x1(Greeting.class).t("facilityCode", facilityCode).x();
            if (greeting != null) {
                zN0 = mC.N0(greeting);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Greeting) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Greeting> B(N park) throws IOException {
        List<Greeting> listK;
        W<Greeting> wHn;
        M mC = B0.f46809a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wHn = facilitiesResponseV4.Hn()) == null || (listK = M0.a(wHn, mC, park)) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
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

    public final List<HotelSpot> C() throws IOException {
        C4423q.k();
        M mC = B0.f46809a.c();
        try {
            List<HotelSpot> listW0 = mC.W0(mC.x1(HotelSpot.class).w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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

    public final Restaurant D(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            Restaurant restaurant = (Restaurant) mC.x1(Restaurant.class).s("id", Long.valueOf(id)).x();
            if (restaurant != null) {
                zN0 = mC.N0(restaurant);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Restaurant) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Restaurant E(String facilityCode) throws IOException {
        if (facilityCode == null) {
            return null;
        }
        M mC = B0.f46809a.c();
        try {
            Restaurant restaurant = (Restaurant) mC.x1(Restaurant.class).t("facilityCode", facilityCode).x();
            Restaurant restaurant2 = restaurant != null ? (Restaurant) mC.N0(restaurant) : null;
            Ia.b.a(mC, null);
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

    public final List<Restaurant> F(N park) throws IOException {
        List<Restaurant> listK;
        W<Restaurant> wJn;
        M mC = B0.f46809a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wJn = facilitiesResponseV4.Jn()) == null || (listK = M0.a(wJn, mC, park)) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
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

    public final List<ServiceSpot> G() throws IOException {
        C4423q.k();
        M mC = B0.f46809a.c();
        try {
            List listW0 = mC.W0(mC.x1(ServiceSpot.class).w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listW0) {
                ServiceSpotType serviceSpotTypeQn = ((ServiceSpot) obj).Qn();
                if ((serviceSpotTypeQn != null ? serviceSpotTypeQn.Gn() : null) == u0.RESTROOM) {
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

    public final ServiceSpot H(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            ServiceSpot serviceSpot = (ServiceSpot) mC.x1(ServiceSpot.class).s("id", Long.valueOf(id)).x();
            if (serviceSpot != null) {
                zN0 = mC.N0(serviceSpot);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (ServiceSpot) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<ServiceSpot> J(N park) throws IOException {
        List<ServiceSpot> listK;
        W<ServiceSpot> wKn;
        M mC = B0.f46809a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wKn = facilitiesResponseV4.Kn()) == null || (listK = M0.a(wKn, mC, park)) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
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

    public final Shop K(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            Shop shop = (Shop) mC.x1(Shop.class).s("id", Long.valueOf(id)).x();
            if (shop != null) {
                zN0 = mC.N0(shop);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Shop) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Shop L(String facilityCode) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            Shop shop = (Shop) mC.x1(Shop.class).t("facilityCode", facilityCode).x();
            if (shop != null) {
                zN0 = mC.N0(shop);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Shop) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Shop M(String locationCode) throws IOException {
        Z zN0;
        C4448t.f(locationCode, "locationCode");
        M mC = B0.f46809a.c();
        try {
            Shop shop = (Shop) mC.x1(Shop.class).t("locationCode", locationCode).x();
            if (shop != null) {
                zN0 = mC.N0(shop);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Shop) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Shop> N(N park) throws IOException {
        List<Shop> listK;
        W<Shop> wLn;
        M mC = B0.f46809a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wLn = facilitiesResponseV4.Ln()) == null || (listK = M0.a(wLn, mC, park)) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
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

    public final SnapPhoto O(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            SnapPhoto snapPhoto = (SnapPhoto) mC.x1(SnapPhoto.class).s("id", Long.valueOf(id)).x();
            if (snapPhoto != null) {
                zN0 = mC.N0(snapPhoto);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (SnapPhoto) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<M7.a> S(N park) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(P(park));
        arrayList.addAll(Q(park));
        arrayList.addAll(R(park));
        M mC = B0.f46809a.c();
        try {
            RealmQuery realmQueryQ = mC.x1(SnapPhoto.class).q("photoMapFlg", Boolean.TRUE);
            if (park != null) {
                realmQueryQ = realmQueryQ.t("parkTypeValue", park.getValue());
            }
            List listW0 = mC.W0(realmQueryQ.w());
            C4448t.e(listW0, "copyFromRealm(...)");
            arrayList.addAll(listW0);
            Ia.b.a(mC, null);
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

    public final List<Station> U() throws IOException {
        C4423q.k();
        M mC = B0.f46809a.c();
        try {
            List<Station> listW0 = mC.W0(mC.x1(Station.class).w());
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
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

    public final boolean V() throws IOException {
        M mC = B0.f46809a.c();
        try {
            boolean z10 = mC.x1(FacilitiesResponseV4.class).g() > 0;
            Ia.b.a(mC, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean W() throws IOException {
        M mC = B0.f46809a.c();
        try {
            boolean z10 = mC.x1(AttractionConditionV7.class).g() > 0 || mC.x1(EntertainmentConditionV7.class).g() > 0 || mC.x1(GreetingConditionV5.class).g() > 0 || mC.x1(ShopConditionV5.class).g() > 0 || mC.x1(RestaurantConditionV5.class).g() > 0 || mC.x1(SnapPhotoConditionV5.class).g() > 0;
            Ia.b.a(mC, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean X() throws IOException {
        M mC = B0.f46809a.c();
        try {
            boolean z10 = mC.x1(FacilityFilterGroup.class).g() > 0;
            Ia.b.a(mC, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final boolean Y() throws IOException {
        M mC = B0.f46809a.c();
        try {
            boolean z10 = mC.x1(FacilityScheduleResponse.class).g() > 0;
            Ia.b.a(mC, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final FacilitySuspensionResponse Z(String date) throws ServerErrorException {
        C4448t.f(date, "date");
        FacilitySuspensionResponse facilitySuspensionResponseBody = this.facilityService.requestFacilitySuspensions(date).execute().body();
        if (facilitySuspensionResponseBody != null) {
            return facilitySuspensionResponseBody;
        }
        throw new ServerErrorException(null, null, 3, null);
    }

    public final void a0(final FacilitiesResponseV4 response) throws Exception {
        C4448t.f(response, "response");
        try {
            final M mC = B0.f46809a.c();
            try {
                mC.k1(new M.a() { // from class: Q7.b
                    @Override // io.realm.M.a
                    public final void a(M m10) {
                        f.b0(mC, response, m10);
                    }
                });
                G g10 = G.f62060a;
                Ia.b.a(mC, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Ia.b.a(mC, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f();
            throw e10;
        }
    }

    public final void c0(final FacilityConditionResponseV7 response) throws IOException {
        C4448t.f(response, "response");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Q7.c
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.d0(mC, response, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void e0(final FacilityScheduleResponse facilityScheduleResponse) throws IOException {
        C4448t.f(facilityScheduleResponse, "facilityScheduleResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Q7.d
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.f0(mC, facilityScheduleResponse, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void g0(final FacilityFilterResponse facilityFilterResponse) throws IOException {
        C4448t.f(facilityFilterResponse, "facilityFilterResponse");
        final M mC = B0.f46809a.c();
        try {
            mC.k1(new M.a() { // from class: Q7.a
                @Override // io.realm.M.a
                public final void a(M m10) {
                    f.h0(mC, facilityFilterResponse, m10);
                }
            });
            G g10 = G.f62060a;
            Ia.b.a(mC, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final void h() throws Exception {
        Response<FacilitiesResponseV4> responseExecute = this.facilitiesService.get().execute();
        if (responseExecute.code() == 304) {
            if (V()) {
                return;
            }
            f();
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
        if (responseExecute.code() != 200) {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
        FacilitiesResponseV4 facilitiesResponseV4Body = responseExecute.body();
        if (facilitiesResponseV4Body != null) {
            a0(facilitiesResponseV4Body);
        } else {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
    }

    public final void i() throws ServerErrorException, IOException {
        Response<FacilityFilterResponse> responseExecute = this.facilityService.requestFacilityFilters().execute();
        if (responseExecute.code() != 200) {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
        FacilityFilterResponse facilityFilterResponseBody = responseExecute.body();
        if (facilityFilterResponseBody != null) {
            g0(facilityFilterResponseBody);
        } else {
            C4448t.c(responseExecute);
            throw p334z7.a.b(responseExecute, null, 1, null);
        }
    }

    public final AttractionV2 j(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            AttractionV2 attractionV2 = (AttractionV2) mC.x1(AttractionV2.class).s("id", Long.valueOf(id)).x();
            if (attractionV2 != null) {
                zN0 = mC.N0(attractionV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (AttractionV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final AttractionV2 k(String facilityCode) throws IOException {
        Z zN0;
        if (facilityCode == null) {
            return null;
        }
        M mC = B0.f46809a.c();
        try {
            AttractionV2 attractionV2 = (AttractionV2) mC.x1(AttractionV2.class).t("facilityCode", facilityCode).x();
            if (attractionV2 != null) {
                zN0 = mC.N0(attractionV2);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (AttractionV2) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<AttractionV2> m(List<String> facilityCodes) throws IOException {
        C4448t.f(facilityCodes, "facilityCodes");
        if (facilityCodes.isEmpty()) {
            return C4423q.k();
        }
        M mC = B0.f46809a.c();
        try {
            List<AttractionV2> listW0 = mC.W0(mC.x1(AttractionV2.class).B("facilityCode", (String[]) facilityCodes.toArray(new String[0])).w());
            Ia.b.a(mC, null);
            C4448t.c(listW0);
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

    public final Entertainment n(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            Entertainment entertainment = (Entertainment) mC.x1(Entertainment.class).s("id", Long.valueOf(id)).x();
            if (entertainment != null) {
                zN0 = mC.N0(entertainment);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Entertainment) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final Entertainment o(String facilityCode) throws IOException {
        Z zN0;
        if (facilityCode == null) {
            return null;
        }
        M mC = B0.f46809a.c();
        try {
            Entertainment entertainment = (Entertainment) mC.x1(Entertainment.class).t("facilityCode", facilityCode).x();
            if (entertainment != null) {
                zN0 = mC.N0(entertainment);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Entertainment) zN0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public final List<Entertainment> p(N park) throws IOException {
        List<Entertainment> listK;
        W<Entertainment> wGn;
        M mC = B0.f46809a.c();
        try {
            FacilitiesResponseV4 facilitiesResponseV4 = (FacilitiesResponseV4) mC.x1(FacilitiesResponseV4.class).x();
            if (facilitiesResponseV4 == null || (wGn = facilitiesResponseV4.Gn()) == null || (listK = M0.a(wGn, mC, park)) == null) {
                listK = C4423q.k();
            }
            Ia.b.a(mC, null);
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

    /* JADX INFO: renamed from: q, reason: from getter */
    public final ETagFacilityService getEtagFacilityService() {
        return this.etagFacilityService;
    }

    public final List<M7.a> r(List<? extends EnumC1451l> types, N park) {
        C4448t.f(types, "types");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            switch (a.f10137a[((EnumC1451l) it.next()).ordinal()]) {
                case 1:
                    arrayList.addAll(l(park));
                    break;
                case 2:
                    arrayList.addAll(p(park));
                    break;
                case 3:
                    arrayList.addAll(F(park));
                    break;
                case 4:
                    arrayList.addAll(B(park));
                    break;
                case 5:
                    arrayList.addAll(N(park));
                    break;
                case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    arrayList.addAll(J(park));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final FacilitiesService getFacilitiesService() {
        return this.facilitiesService;
    }

    public final M7.a u(String facilityCode, EnumC1451l facilityCategory) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(facilityCategory, "facilityCategory");
        switch (a.f10137a[facilityCategory.ordinal()]) {
            case 1:
                return k(facilityCode);
            case 2:
                return o(facilityCode);
            case 3:
                return E(facilityCode);
            case 4:
                return A(facilityCode);
            case 5:
                return L(facilityCode);
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                return I(facilityCode);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final M7.a v(String facilityCode) throws IOException {
        M7.a aVar;
        C4448t.f(facilityCode, "facilityCode");
        List listN = C4423q.n(AttractionV2.class, Entertainment.class, Greeting.class, Restaurant.class, Shop.class, ServiceSpot.class, SnapPhoto.class);
        M mC = B0.f46809a.c();
        try {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                Object objX = mC.x1((Class) it.next()).t("facilityCode", facilityCode).x();
                if (objX != null) {
                    Z zN0 = mC.N0((Z) objX);
                    C4448t.d(zN0, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.interfaces.FacilityBase");
                    aVar = (M7.a) zN0;
                    Ia.b.a(mC, null);
                    return aVar;
                }
            }
            aVar = null;
            Ia.b.a(mC, null);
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

    /* JADX INFO: renamed from: w, reason: from getter */
    public final FacilityService getFacilityService() {
        return this.facilityService;
    }

    public final M7.a x(String facilityCode) throws IOException {
        AttractionV2 attractionV2K = k(facilityCode);
        return attractionV2K != null ? attractionV2K : A(facilityCode);
    }

    public final List<FacilityFilterGroup> y() throws IOException {
        M mC = B0.f46809a.c();
        try {
            List<FacilityFilterGroup> listW0 = mC.W0(mC.x1(FacilityFilterGroup.class).w());
            Ia.b.a(mC, null);
            C4448t.e(listW0, "use(...)");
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

    public final Greeting z(long id) throws IOException {
        Z zN0;
        M mC = B0.f46809a.c();
        try {
            Greeting greeting = (Greeting) mC.x1(Greeting.class).s("id", Long.valueOf(id)).x();
            if (greeting != null) {
                zN0 = mC.N0(greeting);
                G g10 = G.f62060a;
            } else {
                zN0 = null;
            }
            Ia.b.a(mC, null);
            return (Greeting) zN0;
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
