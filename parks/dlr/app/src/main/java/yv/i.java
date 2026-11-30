package yv;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lyv/i;", "", "<init>", "()V", "b", "c", "a", "Lyv/i$a;", "Lyv/i$b;", "Lyv/i$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class i {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: yv.i$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lyv/i$a;", "Lyv/i;", "Lyv/b;", "loaderStep", "<init>", "(Lyv/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyv/b;", "a", "()Lyv/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AssetAndFirmwareUpdate extends i {
        public static final int $stable = 0;

        @NotNull
        private final b loaderStep;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssetAndFirmwareUpdate(@NotNull b bVar) {
            super(null);
            Intrinsics.checkNotNullParameter(bVar, "loaderStep");
            this.loaderStep = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getLoaderStep() {
            return this.loaderStep;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetAndFirmwareUpdate) && this.loaderStep == ((AssetAndFirmwareUpdate) other).loaderStep;
        }

        public int hashCode() {
            return this.loaderStep.hashCode();
        }

        @NotNull
        public String toString() {
            return "AssetAndFirmwareUpdate(loaderStep=" + this.loaderStep + ")";
        }
    }

    /* JADX INFO: renamed from: yv.i$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lyv/i$b;", "Lyv/i;", "Lyv/g;", "loaderStep", "<init>", "(Lyv/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyv/g;", "a", "()Lyv/g;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AssetUpdate extends i {
        public static final int $stable = 0;

        @NotNull
        private final g loaderStep;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssetUpdate(@NotNull g gVar) {
            super(null);
            Intrinsics.checkNotNullParameter(gVar, "loaderStep");
            this.loaderStep = gVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final g getLoaderStep() {
            return this.loaderStep;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AssetUpdate) && this.loaderStep == ((AssetUpdate) other).loaderStep;
        }

        public int hashCode() {
            return this.loaderStep.hashCode();
        }

        @NotNull
        public String toString() {
            return "AssetUpdate(loaderStep=" + this.loaderStep + ")";
        }
    }

    /* JADX INFO: renamed from: yv.i$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lyv/i$c;", "Lyv/i;", "Lyv/b;", "loaderStep", "<init>", "(Lyv/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyv/b;", "a", "()Lyv/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FirmwareUpdate extends i {
        public static final int $stable = 0;

        @NotNull
        private final b loaderStep;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirmwareUpdate(@NotNull b bVar) {
            super(null);
            Intrinsics.checkNotNullParameter(bVar, "loaderStep");
            this.loaderStep = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getLoaderStep() {
            return this.loaderStep;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FirmwareUpdate) && this.loaderStep == ((FirmwareUpdate) other).loaderStep;
        }

        public int hashCode() {
            return this.loaderStep.hashCode();
        }

        @NotNull
        public String toString() {
            return "FirmwareUpdate(loaderStep=" + this.loaderStep + ")";
        }
    }

    public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private i() {
    }
}
