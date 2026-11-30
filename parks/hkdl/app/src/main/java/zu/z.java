package zu;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lzu/z;", "", "<init>", "()V", "d", "b", "c", "e", "a", "Lzu/z$a;", "Lzu/z$b;", "Lzu/z$c;", "Lzu/z$d;", "Lzu/z$e;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class z {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lzu/z$a;", "Lzu/z;", "<init>", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends z {
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Lzu/z$b;", "Lzu/z;", "", "facilityId", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "offerId", "f", "", "distanceIconCode", "I", "b", "()I", "Lkotlin/Function1;", "", "distanceIconCtaAction", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "distanceText", "d", "ctaText", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends z {
        private final String ctaText;
        private final int distanceIconCode;
        private final Function1<String, Unit> distanceIconCtaAction;
        private final String distanceText;
        private final String facilityId;
        private final String offerId;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getDistanceIconCode() {
            return this.distanceIconCode;
        }

        public final Function1<String, Unit> c() {
            return this.distanceIconCtaAction;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDistanceText() {
            return this.distanceText;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getOfferId() {
            return this.offerId;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R/\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lzu/z$c;", "Lzu/z;", "", "facilityId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "", "Lkotlin/Pair;", "arrivalWindows", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "selectedOfferId", "c", "d", "(Ljava/lang/String;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends z {
        private final Map<String, Pair<String, String>> arrivalWindows;
        private final String facilityId;
        private String selectedOfferId;

        public final Map<String, Pair<String, String>> a() {
            return this.arrivalWindows;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSelectedOfferId() {
            return this.selectedOfferId;
        }

        public final void d(String str) {
            this.selectedOfferId = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lzu/z$d;", "Lzu/z;", "", "facilityId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "offerId", "c", "ctaText", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends z {
        public final String a() {
            throw null;
        }

        public final String b() {
            throw null;
        }

        public final String c() {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lzu/z$e;", "Lzu/z;", "", "iconCode", "I", "b", "()I", "", "errorText", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends z {
        public final String a() {
            throw null;
        }

        public final int b() {
            throw null;
        }
    }

    public /* synthetic */ z(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private z() {
    }
}
