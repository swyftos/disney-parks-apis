package P8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: P8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContentTimeItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"LP8/b;", "", "<init>", "()V", "a", "b", "LP8/b$a;", "LP8/b$b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1680b {

    /* JADX INFO: renamed from: P8.b$a, reason: from toString */
    /* JADX INFO: compiled from: ContentTimeItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"LP8/b$a;", "LP8/b;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LN8/c;", "contentFacilityInfo", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LN8/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "b", "LN8/c;", "()LN8/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Header extends AbstractC1680b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final N8.c contentFacilityInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, N8.c cVar) {
            super(null);
            C4448t.f(categoryType, "categoryType");
            this.categoryType = categoryType;
            this.contentFacilityInfo = cVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
            return this.categoryType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final N8.c getContentFacilityInfo() {
            return this.contentFacilityInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return this.categoryType == header.categoryType && C4448t.a(this.contentFacilityInfo, header.contentFacilityInfo);
        }

        public int hashCode() {
            int iHashCode = this.categoryType.hashCode() * 31;
            N8.c cVar = this.contentFacilityInfo;
            return iHashCode + (cVar == null ? 0 : cVar.hashCode());
        }

        public String toString() {
            return "Header(categoryType=" + this.categoryType + ", contentFacilityInfo=" + this.contentFacilityInfo + ")";
        }
    }

    /* JADX INFO: renamed from: P8.b$b, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: ContentTimeItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LP8/b$b;", "LP8/b;", "LP8/a;", "contentTimeAvailableEntry", "<init>", "(LP8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP8/a;", "()LP8/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TimeRow extends AbstractC1680b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final ContentTimeAvailableEntry contentTimeAvailableEntry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeRow(ContentTimeAvailableEntry contentTimeAvailableEntry) {
            super(null);
            C4448t.f(contentTimeAvailableEntry, "contentTimeAvailableEntry");
            this.contentTimeAvailableEntry = contentTimeAvailableEntry;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ContentTimeAvailableEntry getContentTimeAvailableEntry() {
            return this.contentTimeAvailableEntry;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimeRow) && C4448t.a(this.contentTimeAvailableEntry, ((TimeRow) other).contentTimeAvailableEntry);
        }

        public int hashCode() {
            return this.contentTimeAvailableEntry.hashCode();
        }

        public String toString() {
            return "TimeRow(contentTimeAvailableEntry=" + this.contentTimeAvailableEntry + ")";
        }
    }

    public /* synthetic */ AbstractC1680b(C4440k c4440k) {
        this();
    }

    private AbstractC1680b() {
    }
}
