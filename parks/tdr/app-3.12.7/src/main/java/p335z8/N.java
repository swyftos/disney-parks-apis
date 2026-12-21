package p335z8;

import B9.OnlineCheckInUiState;
import D7.OnlineCheckinKeyResponseV4;
import D7.OnlineCheckinResponseV4;
import L7.OnlineCheckinDevice;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;
import p296w8.SmartKeyVideo;

/* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lz8/N;", "Lv8/a;", "<init>", "()V", "k", "a", "b", "e", "d", "c", "h", "g", "m", "l", "i", "j", "f", "Lz8/N$a;", "Lz8/N$b;", "Lz8/N$c;", "Lz8/N$d;", "Lz8/N$e;", "Lz8/N$f;", "Lz8/N$g;", "Lz8/N$h;", "Lz8/N$i;", "Lz8/N$j;", "Lz8/N$k;", "Lz8/N$l;", "Lz8/N$m;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class N implements a {

    /* JADX INFO: renamed from: z8.N$a, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/N$a;", "Lz8/N;", "", "LL7/B;", "checkInDevices", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CheckInDevicesRequested extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<OnlineCheckinDevice> checkInDevices;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInDevicesRequested(List<OnlineCheckinDevice> checkInDevices) {
            super(null);
            C4448t.f(checkInDevices, "checkInDevices");
            this.checkInDevices = checkInDevices;
        }

        public final List<OnlineCheckinDevice> a() {
            return this.checkInDevices;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckInDevicesRequested) && C4448t.a(this.checkInDevices, ((CheckInDevicesRequested) other).checkInDevices);
        }

        public int hashCode() {
            return this.checkInDevices.hashCode();
        }

        public String toString() {
            return "CheckInDevicesRequested(checkInDevices=" + this.checkInDevices + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$b, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$b;", "Lz8/N;", "LD7/n;", "onlineCheckInResponseV4", "<init>", "(LD7/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LD7/n;", "()LD7/n;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CheckInPosted extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckinResponseV4 onlineCheckInResponseV4;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckInPosted(OnlineCheckinResponseV4 onlineCheckInResponseV4) {
            super(null);
            C4448t.f(onlineCheckInResponseV4, "onlineCheckInResponseV4");
            this.onlineCheckInResponseV4 = onlineCheckInResponseV4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckinResponseV4 getOnlineCheckInResponseV4() {
            return this.onlineCheckInResponseV4;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckInPosted) && C4448t.a(this.onlineCheckInResponseV4, ((CheckInPosted) other).onlineCheckInResponseV4);
        }

        public int hashCode() {
            return this.onlineCheckInResponseV4.hashCode();
        }

        public String toString() {
            return "CheckInPosted(onlineCheckInResponseV4=" + this.onlineCheckInResponseV4 + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$c, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$c;", "Lz8/N;", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "guide", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "()Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GuideGot extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckinGuide guide;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GuideGot(OnlineCheckinGuide guide) {
            super(null);
            C4448t.f(guide, "guide");
            this.guide = guide;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckinGuide getGuide() {
            return this.guide;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GuideGot) && C4448t.a(this.guide, ((GuideGot) other).guide);
        }

        public int hashCode() {
            return this.guide.hashCode();
        }

        public String toString() {
            return "GuideGot(guide=" + this.guide + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$d, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/N$d;", "Lz8/N;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "guides", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GuidesGot extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<OnlineCheckinGuide> guides;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GuidesGot(List<? extends OnlineCheckinGuide> guides) {
            super(null);
            C4448t.f(guides, "guides");
            this.guides = guides;
        }

        public final List<OnlineCheckinGuide> a() {
            return this.guides;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GuidesGot) && C4448t.a(this.guides, ((GuidesGot) other).guides);
        }

        public int hashCode() {
            return this.guides.hashCode();
        }

        public String toString() {
            return "GuidesGot(guides=" + this.guides + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$e, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$e;", "Lz8/N;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "hotelRoomGuideRoute", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "()Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRoute;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HotelRoomGuideRouteGot extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final HotelRoomGuideRoute hotelRoomGuideRoute;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HotelRoomGuideRouteGot(HotelRoomGuideRoute hotelRoomGuideRoute) {
            super(null);
            C4448t.f(hotelRoomGuideRoute, "hotelRoomGuideRoute");
            this.hotelRoomGuideRoute = hotelRoomGuideRoute;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final HotelRoomGuideRoute getHotelRoomGuideRoute() {
            return this.hotelRoomGuideRoute;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HotelRoomGuideRouteGot) && C4448t.a(this.hotelRoomGuideRoute, ((HotelRoomGuideRouteGot) other).hotelRoomGuideRoute);
        }

        public int hashCode() {
            return this.hotelRoomGuideRoute.hashCode();
        }

        public String toString() {
            return "HotelRoomGuideRouteGot(hotelRoomGuideRoute=" + this.hotelRoomGuideRoute + ")";
        }
    }

    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/N$f;", "Lz8/N;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f61449a = new f();

        private f() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.N$g, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$g;", "Lz8/N;", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "notice", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoticeGot extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckInNoticeInfo notice;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoticeGot(OnlineCheckInNoticeInfo notice) {
            super(null);
            C4448t.f(notice, "notice");
            this.notice = notice;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckInNoticeInfo getNotice() {
            return this.notice;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoticeGot) && C4448t.a(this.notice, ((NoticeGot) other).notice);
        }

        public int hashCode() {
            return this.notice.hashCode();
        }

        public String toString() {
            return "NoticeGot(notice=" + this.notice + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$h, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lz8/N$h;", "Lz8/N;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/OnlineCheckInNoticeInfo;", "a", "Ljava/util/List;", "()Ljava/util/List;", "notices", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NoticesGot extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<OnlineCheckInNoticeInfo> notices;

        public final List<OnlineCheckInNoticeInfo> a() {
            return this.notices;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NoticesGot) && C4448t.a(this.notices, ((NoticesGot) other).notices);
        }

        public int hashCode() {
            return this.notices.hashCode();
        }

        public String toString() {
            return "NoticesGot(notices=" + this.notices + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$i, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$i;", "Lz8/N;", "LB9/t;", "onlineCheckInUiState", "<init>", "(LB9/t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LB9/t;", "()LB9/t;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnlineCheckInUiStateGot extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckInUiState onlineCheckInUiState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnlineCheckInUiStateGot(OnlineCheckInUiState onlineCheckInUiState) {
            super(null);
            C4448t.f(onlineCheckInUiState, "onlineCheckInUiState");
            this.onlineCheckInUiState = onlineCheckInUiState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckInUiState getOnlineCheckInUiState() {
            return this.onlineCheckInUiState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnlineCheckInUiStateGot) && C4448t.a(this.onlineCheckInUiState, ((OnlineCheckInUiStateGot) other).onlineCheckInUiState);
        }

        public int hashCode() {
            return this.onlineCheckInUiState.hashCode();
        }

        public String toString() {
            return "OnlineCheckInUiStateGot(onlineCheckInUiState=" + this.onlineCheckInUiState + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$j, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$j;", "Lz8/N;", "LB9/t;", "onlineCheckInUiState", "<init>", "(LB9/t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LB9/t;", "()LB9/t;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OnlineCheckInUiStateRequested extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckInUiState onlineCheckInUiState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnlineCheckInUiStateRequested(OnlineCheckInUiState onlineCheckInUiState) {
            super(null);
            C4448t.f(onlineCheckInUiState, "onlineCheckInUiState");
            this.onlineCheckInUiState = onlineCheckInUiState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckInUiState getOnlineCheckInUiState() {
            return this.onlineCheckInUiState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnlineCheckInUiStateRequested) && C4448t.a(this.onlineCheckInUiState, ((OnlineCheckInUiStateRequested) other).onlineCheckInUiState);
        }

        public int hashCode() {
            return this.onlineCheckInUiState.hashCode();
        }

        public String toString() {
            return "OnlineCheckInUiStateRequested(onlineCheckInUiState=" + this.onlineCheckInUiState + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$k, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$k;", "Lz8/N;", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "smartKeyActivity", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "()Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyActivityGot extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SmartKeyRealmObject smartKeyActivity;

        public SmartKeyActivityGot(SmartKeyRealmObject smartKeyRealmObject) {
            super(null);
            this.smartKeyActivity = smartKeyRealmObject;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SmartKeyRealmObject getSmartKeyActivity() {
            return this.smartKeyActivity;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyActivityGot) && C4448t.a(this.smartKeyActivity, ((SmartKeyActivityGot) other).smartKeyActivity);
        }

        public int hashCode() {
            SmartKeyRealmObject smartKeyRealmObject = this.smartKeyActivity;
            if (smartKeyRealmObject == null) {
                return 0;
            }
            return smartKeyRealmObject.hashCode();
        }

        public String toString() {
            return "SmartKeyActivityGot(smartKeyActivity=" + this.smartKeyActivity + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$l, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$l;", "Lz8/N;", "Lw8/a4;", "downloadedSmartKeyVideo", "<init>", "(Lw8/a4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/a4;", "()Lw8/a4;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyAnimDownloadCompleted extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final SmartKeyVideo downloadedSmartKeyVideo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartKeyAnimDownloadCompleted(SmartKeyVideo downloadedSmartKeyVideo) {
            super(null);
            C4448t.f(downloadedSmartKeyVideo, "downloadedSmartKeyVideo");
            this.downloadedSmartKeyVideo = downloadedSmartKeyVideo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SmartKeyVideo getDownloadedSmartKeyVideo() {
            return this.downloadedSmartKeyVideo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyAnimDownloadCompleted) && C4448t.a(this.downloadedSmartKeyVideo, ((SmartKeyAnimDownloadCompleted) other).downloadedSmartKeyVideo);
        }

        public int hashCode() {
            return this.downloadedSmartKeyVideo.hashCode();
        }

        public String toString() {
            return "SmartKeyAnimDownloadCompleted(downloadedSmartKeyVideo=" + this.downloadedSmartKeyVideo + ")";
        }
    }

    /* JADX INFO: renamed from: z8.N$m, reason: from toString */
    /* JADX INFO: compiled from: OnlineCheckInScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/N$m;", "Lz8/N;", "LD7/l;", "onlineCheckInKeyResponseV4", "<init>", "(LD7/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LD7/l;", "()LD7/l;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SmartKeyDataRequested extends N {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final OnlineCheckinKeyResponseV4 onlineCheckInKeyResponseV4;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartKeyDataRequested(OnlineCheckinKeyResponseV4 onlineCheckInKeyResponseV4) {
            super(null);
            C4448t.f(onlineCheckInKeyResponseV4, "onlineCheckInKeyResponseV4");
            this.onlineCheckInKeyResponseV4 = onlineCheckInKeyResponseV4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OnlineCheckinKeyResponseV4 getOnlineCheckInKeyResponseV4() {
            return this.onlineCheckInKeyResponseV4;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SmartKeyDataRequested) && C4448t.a(this.onlineCheckInKeyResponseV4, ((SmartKeyDataRequested) other).onlineCheckInKeyResponseV4);
        }

        public int hashCode() {
            return this.onlineCheckInKeyResponseV4.hashCode();
        }

        public String toString() {
            return "SmartKeyDataRequested(onlineCheckInKeyResponseV4=" + this.onlineCheckInKeyResponseV4 + ")";
        }
    }

    public /* synthetic */ N(C4440k c4440k) {
        this();
    }

    private N() {
    }
}
