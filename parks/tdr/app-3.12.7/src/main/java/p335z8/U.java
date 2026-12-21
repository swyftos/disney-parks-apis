package p335z8;

import L7.N;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: compiled from: PlayTabScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lz8/U;", "Lv8/a;", "<init>", "()V", "b", "a", "Lz8/U$a;", "Lz8/U$b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class U implements a {

    /* JADX INFO: renamed from: z8.U$a, reason: from toString */
    /* JADX INFO: compiled from: PlayTabScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/U$a;", "Lz8/U;", "LL7/N;", "selectedParkType", "<init>", "(LL7/N;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/N;", "()LL7/N;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SelectedParkTypeUpdated extends U {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final N selectedParkType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectedParkTypeUpdated(N selectedParkType) {
            super(null);
            C4448t.f(selectedParkType, "selectedParkType");
            this.selectedParkType = selectedParkType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final N getSelectedParkType() {
            return this.selectedParkType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedParkTypeUpdated) && this.selectedParkType == ((SelectedParkTypeUpdated) other).selectedParkType;
        }

        public int hashCode() {
            return this.selectedParkType.hashCode();
        }

        public String toString() {
            return "SelectedParkTypeUpdated(selectedParkType=" + this.selectedParkType + ")";
        }
    }

    /* JADX INFO: renamed from: z8.U$b, reason: from toString */
    /* JADX INFO: compiled from: PlayTabScreenAction.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lz8/U$b;", "Lz8/U;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainments", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "greetings", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SortedFacilitiesLoaded extends U {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Entertainment> entertainments;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Greeting> greetings;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SortedFacilitiesLoaded(List<? extends Entertainment> entertainments, List<? extends Greeting> greetings) {
            super(null);
            C4448t.f(entertainments, "entertainments");
            C4448t.f(greetings, "greetings");
            this.entertainments = entertainments;
            this.greetings = greetings;
        }

        public final List<Entertainment> a() {
            return this.entertainments;
        }

        public final List<Greeting> b() {
            return this.greetings;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SortedFacilitiesLoaded)) {
                return false;
            }
            SortedFacilitiesLoaded sortedFacilitiesLoaded = (SortedFacilitiesLoaded) other;
            return C4448t.a(this.entertainments, sortedFacilitiesLoaded.entertainments) && C4448t.a(this.greetings, sortedFacilitiesLoaded.greetings);
        }

        public int hashCode() {
            return (this.entertainments.hashCode() * 31) + this.greetings.hashCode();
        }

        public String toString() {
            return "SortedFacilitiesLoaded(entertainments=" + this.entertainments + ", greetings=" + this.greetings + ")";
        }
    }

    public /* synthetic */ U(C4440k c4440k) {
        this();
    }

    private U() {
    }
}
