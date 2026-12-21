package jp.tokyodisneyresort.portalapp.ui.common.map;

import jp.tokyodisneyresort.portalapp.domain.data.RestaurantOperatingV5;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "", "<init>", "()V", "a", "d", "e", "f", "b", "c", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h$a;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h$b;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h$c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h$d;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h$e;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h$f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4189h {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.h$a, reason: from toString */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/h$a;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "operating", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "()Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CurtainTime extends AbstractC4189h {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final RestaurantOperatingV5 operating;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CurtainTime(RestaurantOperatingV5 operating) {
            super(null);
            C4448t.f(operating, "operating");
            this.operating = operating;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RestaurantOperatingV5 getOperating() {
            return this.operating;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CurtainTime) && C4448t.a(this.operating, ((CurtainTime) other).operating);
        }

        public int hashCode() {
            return this.operating.hashCode();
        }

        public String toString() {
            return "CurtainTime(operating=" + this.operating + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.h$b */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/h$b;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC4189h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f43433a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.h$c */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/h$c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC4189h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f43434a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.h$d, reason: from toString */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/h$d;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "", "standbyTimeMin", "standbyTimeMax", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StandbyTime extends AbstractC4189h {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer standbyTimeMin;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final Integer standbyTimeMax;

        public StandbyTime(Integer num, Integer num2) {
            super(null);
            this.standbyTimeMin = num;
            this.standbyTimeMax = num2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getStandbyTimeMax() {
            return this.standbyTimeMax;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Integer getStandbyTimeMin() {
            return this.standbyTimeMin;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandbyTime)) {
                return false;
            }
            StandbyTime standbyTime = (StandbyTime) other;
            return C4448t.a(this.standbyTimeMin, standbyTime.standbyTimeMin) && C4448t.a(this.standbyTimeMax, standbyTime.standbyTimeMax);
        }

        public int hashCode() {
            Integer num = this.standbyTimeMin;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.standbyTimeMax;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "StandbyTime(standbyTimeMin=" + this.standbyTimeMin + ", standbyTimeMax=" + this.standbyTimeMax + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.h$e */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/h$e;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends AbstractC4189h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f43437a = new e();

        private e() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.h$f */
    /* JADX INFO: compiled from: RestaurantClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/h$f;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/h;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends AbstractC4189h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f43438a = new f();

        private f() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC4189h(C4440k c4440k) {
        this();
    }

    private AbstractC4189h() {
    }
}
