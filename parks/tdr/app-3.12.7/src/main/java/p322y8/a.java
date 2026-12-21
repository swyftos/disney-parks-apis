package p322y8;

import P8.ContentTimeAvailableEntry;
import P8.ContentTimeRangeEntry;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ContentTimeSelectScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Ly8/a;", "Lv8/a;", "<init>", "()V", "a", "c", "d", "b", "Ly8/a$a;", "Ly8/a$b;", "Ly8/a$c;", "Ly8/a$d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements p283v8.a {

    /* JADX INFO: renamed from: y8.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: ContentTimeSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ly8/a$a;", "Ly8/a;", "LP8/c;", "timeRange", "<init>", "(LP8/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP8/c;", "()LP8/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ContentOfferSelected extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final ContentTimeRangeEntry timeRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentOfferSelected(ContentTimeRangeEntry timeRange) {
            super(null);
            C4448t.f(timeRange, "timeRange");
            this.timeRange = timeRange;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ContentTimeRangeEntry getTimeRange() {
            return this.timeRange;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentOfferSelected) && C4448t.a(this.timeRange, ((ContentOfferSelected) other).timeRange);
        }

        public int hashCode() {
            return this.timeRange.hashCode();
        }

        public String toString() {
            return "ContentOfferSelected(timeRange=" + this.timeRange + ")";
        }
    }

    /* JADX INFO: compiled from: ContentTimeSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly8/a$b;", "Ly8/a;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f60958a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: y8.a$c, reason: from toString */
    /* JADX INFO: compiled from: ContentTimeSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ly8/a$c;", "Ly8/a;", "LP8/a;", "timeEntry", "<init>", "(LP8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP8/a;", "()LP8/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ContentTimeAvailableEntryRequestInProcess extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final ContentTimeAvailableEntry timeEntry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentTimeAvailableEntryRequestInProcess(ContentTimeAvailableEntry timeEntry) {
            super(null);
            C4448t.f(timeEntry, "timeEntry");
            this.timeEntry = timeEntry;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ContentTimeAvailableEntry getTimeEntry() {
            return this.timeEntry;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentTimeAvailableEntryRequestInProcess) && C4448t.a(this.timeEntry, ((ContentTimeAvailableEntryRequestInProcess) other).timeEntry);
        }

        public int hashCode() {
            return this.timeEntry.hashCode();
        }

        public String toString() {
            return "ContentTimeAvailableEntryRequestInProcess(timeEntry=" + this.timeEntry + ")";
        }
    }

    /* JADX INFO: compiled from: ContentTimeSelectScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly8/a$d;", "Ly8/a;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f60960a = new d();

        private d() {
            super(null);
        }
    }

    public /* synthetic */ a(C4440k c4440k) {
        this();
    }

    private a() {
    }
}
