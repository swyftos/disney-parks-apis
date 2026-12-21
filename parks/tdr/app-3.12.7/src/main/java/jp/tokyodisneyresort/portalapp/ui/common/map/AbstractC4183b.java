package jp.tokyodisneyresort.portalapp.ui.common.map;

import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "", "<init>", "()V", "a", "d", "e", "f", "b", "c", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b$c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b$d;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b$e;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b$f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4183b {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.b$a, reason: from toString */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/b$a;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "operating", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CurtainTime extends AbstractC4183b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final AttractionConditionOperatingV5 operating;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CurtainTime(AttractionConditionOperatingV5 operating) {
            super(null);
            C4448t.f(operating, "operating");
            this.operating = operating;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AttractionConditionOperatingV5 getOperating() {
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

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/b$b;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0359b extends AbstractC4183b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0359b f43412a = new C0359b();

        private C0359b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.b$c */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/b$c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC4183b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f43413a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.b$d, reason: from toString */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/b$d;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "", "validStandbyTime", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StandbyTime extends AbstractC4183b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int validStandbyTime;

        public StandbyTime(int i10) {
            super(null);
            this.validStandbyTime = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getValidStandbyTime() {
            return this.validStandbyTime;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StandbyTime) && this.validStandbyTime == ((StandbyTime) other).validStandbyTime;
        }

        public int hashCode() {
            return Integer.hashCode(this.validStandbyTime);
        }

        public String toString() {
            return "StandbyTime(validStandbyTime=" + this.validStandbyTime + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.b$e */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/b$e;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends AbstractC4183b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f43415a = new e();

        private e() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.b$f */
    /* JADX INFO: compiled from: AttractionClusterItemIcon.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/b$f;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/b;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends AbstractC4183b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f43416a = new f();

        private f() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC4183b(C4440k c4440k) {
        this();
    }

    private AbstractC4183b() {
    }
}
