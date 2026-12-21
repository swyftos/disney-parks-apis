package O7;

import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: EntryRequestConflict.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"LO7/a;", "", "<init>", "()V", "c", "a", "b", "LO7/a$a;", "LO7/a$b;", "LO7/a$c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: O7.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: EntryRequestConflict.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LO7/a$a;", "LO7/a;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areas", "<init>", "(Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "()Lio/realm/W;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EntryRequestMultipleSeatingAreas extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final W<EntryRequestAreaInfo> areas;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntryRequestMultipleSeatingAreas(W<EntryRequestAreaInfo> areas) {
            super(null);
            C4448t.f(areas, "areas");
            this.areas = areas;
        }

        public final W<EntryRequestAreaInfo> a() {
            return this.areas;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EntryRequestMultipleSeatingAreas) && C4448t.a(this.areas, ((EntryRequestMultipleSeatingAreas) other).areas);
        }

        public int hashCode() {
            return this.areas.hashCode();
        }

        public String toString() {
            return "EntryRequestMultipleSeatingAreas(areas=" + this.areas + ")";
        }
    }

    /* JADX INFO: renamed from: O7.a$b, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestConflict.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LO7/a$b;", "LO7/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "area", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EntryRequestOneSeatingArea extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final EntryRequestAreaInfo area;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EntryRequestOneSeatingArea(EntryRequestAreaInfo area) {
            super(null);
            C4448t.f(area, "area");
            this.area = area;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestAreaInfo getArea() {
            return this.area;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EntryRequestOneSeatingArea) && C4448t.a(this.area, ((EntryRequestOneSeatingArea) other).area);
        }

        public int hashCode() {
            return this.area.hashCode();
        }

        public String toString() {
            return "EntryRequestOneSeatingArea(area=" + this.area + ")";
        }
    }

    /* JADX INFO: compiled from: EntryRequestConflict.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LO7/a$c;", "LO7/a;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9513a = new c();

        private c() {
            super(null);
        }
    }

    public /* synthetic */ a(C4440k c4440k) {
        this();
    }

    private a() {
    }
}
