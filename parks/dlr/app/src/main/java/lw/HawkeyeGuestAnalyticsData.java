package lw;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: lw.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Llw/a;", "", "", "numberOfGuests", "Llw/a$a;", "currentlySelectedGuest", "<init>", "(ILlw/a$a;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Llw/a$a;", "a", "()Llw/a$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeGuestAnalyticsData {
    public static final int $stable = 0;

    @NotNull
    private final CurrentGuest currentlySelectedGuest;
    private final int numberOfGuests;

    /* JADX INFO: renamed from: lw.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Llw/a$a;", "", "", "position", "", "isPrimary", "<init>", "(IZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "a", "Z", "b", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CurrentGuest {
        public static final int $stable = 0;
        private final boolean isPrimary;
        private final int position;

        public CurrentGuest(int i, boolean z) {
            this.position = i;
            this.isPrimary = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrentGuest)) {
                return false;
            }
            CurrentGuest currentGuest = (CurrentGuest) other;
            return this.position == currentGuest.position && this.isPrimary == currentGuest.isPrimary;
        }

        public int hashCode() {
            return (Integer.hashCode(this.position) * 31) + Boolean.hashCode(this.isPrimary);
        }

        @NotNull
        public String toString() {
            return "CurrentGuest(position=" + this.position + ", isPrimary=" + this.isPrimary + ")";
        }
    }

    public HawkeyeGuestAnalyticsData(int i, @NotNull CurrentGuest currentGuest) {
        Intrinsics.checkNotNullParameter(currentGuest, "currentlySelectedGuest");
        this.numberOfGuests = i;
        this.currentlySelectedGuest = currentGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CurrentGuest getCurrentlySelectedGuest() {
        return this.currentlySelectedGuest;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeGuestAnalyticsData)) {
            return false;
        }
        HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = (HawkeyeGuestAnalyticsData) other;
        return this.numberOfGuests == hawkeyeGuestAnalyticsData.numberOfGuests && Intrinsics.areEqual(this.currentlySelectedGuest, hawkeyeGuestAnalyticsData.currentlySelectedGuest);
    }

    public int hashCode() {
        return (Integer.hashCode(this.numberOfGuests) * 31) + this.currentlySelectedGuest.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeGuestAnalyticsData(numberOfGuests=" + this.numberOfGuests + ", currentlySelectedGuest=" + this.currentlySelectedGuest + ")";
    }
}
