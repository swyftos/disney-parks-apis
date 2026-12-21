package jp.tokyodisneyresort.portalapp.ui.common.map;

import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "", "<init>", "()V", "c", "d", "a", "b", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d$a;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d$b;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d$c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d$d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4185d {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.d$a, reason: from toString */
    /* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/d$a;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "operating", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CurtainTime extends AbstractC4185d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final EntertainmentOperatingV7 operating;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CurtainTime(EntertainmentOperatingV7 operating) {
            super(null);
            C4448t.f(operating, "operating");
            this.operating = operating;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntertainmentOperatingV7 getOperating() {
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

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.d$b */
    /* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/d$b;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC4185d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f43419a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.d$c */
    /* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/d$c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC4185d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f43420a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EntertainmentClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/d$d;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/d;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0360d extends AbstractC4185d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0360d f43421a = new C0360d();

        private C0360d() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC4185d(C4440k c4440k) {
        this();
    }

    private AbstractC4185d() {
    }
}
