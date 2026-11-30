package iw;

import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Liw/c;", "", "<init>", "()V", "c", "b", "a", "d", "Liw/c$a;", "Liw/c$b;", "Liw/c$c;", "Liw/c$d;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: iw.c$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Liw/c$a;", "Liw/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "vid", "Ljava/lang/String;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GeneralErrorEvent extends c {
        public static final int $stable = 8;

        @NotNull
        private final LocalDateTime emittedTimeStamp;

        @NotNull
        private final String vid;

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GeneralErrorEvent)) {
                return false;
            }
            GeneralErrorEvent generalErrorEvent = (GeneralErrorEvent) other;
            return Intrinsics.areEqual(this.emittedTimeStamp, generalErrorEvent.emittedTimeStamp) && Intrinsics.areEqual(this.vid, generalErrorEvent.vid);
        }

        public int hashCode() {
            return (this.emittedTimeStamp.hashCode() * 31) + this.vid.hashCode();
        }

        @NotNull
        public String toString() {
            return "GeneralErrorEvent(emittedTimeStamp=" + this.emittedTimeStamp + ", vid=" + this.vid + ")";
        }
    }

    /* JADX INFO: renamed from: iw.c$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Liw/c$b;", "Liw/c;", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "<init>", "(Ljava/time/LocalDateTime;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Reconnect extends c {
        public static final int $stable = 8;

        @NotNull
        private final LocalDateTime emittedTimeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Reconnect(@NotNull LocalDateTime localDateTime) {
            super(null);
            Intrinsics.checkNotNullParameter(localDateTime, "emittedTimeStamp");
            this.emittedTimeStamp = localDateTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reconnect) && Intrinsics.areEqual(this.emittedTimeStamp, ((Reconnect) other).emittedTimeStamp);
        }

        public int hashCode() {
            return this.emittedTimeStamp.hashCode();
        }

        @NotNull
        public String toString() {
            return "Reconnect(emittedTimeStamp=" + this.emittedTimeStamp + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Reconnect(LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                localDateTime = LocalDateTime.now();
                Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
            }
            this(localDateTime);
        }
    }

    /* JADX INFO: renamed from: iw.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Liw/c$c;", "Liw/c;", "<init>", "()V", "b", "c", "a", "Liw/c$c$a;", "Liw/c$c$b;", "Liw/c$c$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AbstractC0127c extends c {
        public static final int $stable = 0;

        public /* synthetic */ AbstractC0127c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private AbstractC0127c() {
            super(null);
        }

        /* JADX INFO: renamed from: iw.c$c$a, reason: from toString */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Liw/c$c$a;", "Liw/c$c;", "", "vid", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class FailedToChange extends AbstractC0127c {
            public static final int $stable = 8;

            @NotNull
            private final LocalDateTime emittedTimeStamp;

            @NotNull
            private final String vid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FailedToChange(@NotNull String str, @NotNull LocalDateTime localDateTime) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "vid");
                Intrinsics.checkNotNullParameter(localDateTime, "emittedTimeStamp");
                this.vid = str;
                this.emittedTimeStamp = localDateTime;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getVid() {
                return this.vid;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FailedToChange)) {
                    return false;
                }
                FailedToChange failedToChange = (FailedToChange) other;
                return Intrinsics.areEqual(this.vid, failedToChange.vid) && Intrinsics.areEqual(this.emittedTimeStamp, failedToChange.emittedTimeStamp);
            }

            public int hashCode() {
                return (this.vid.hashCode() * 31) + this.emittedTimeStamp.hashCode();
            }

            @NotNull
            public String toString() {
                return "FailedToChange(vid=" + this.vid + ", emittedTimeStamp=" + this.emittedTimeStamp + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ FailedToChange(String str, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    localDateTime = LocalDateTime.now();
                    Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
                }
                this(str, localDateTime);
            }
        }

        /* JADX INFO: renamed from: iw.c$c$b, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Liw/c$c$b;", "Liw/c$c;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "newProduct", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;Ljava/time/LocalDateTime;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "a", "()Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class StatusChanged extends AbstractC0127c {
            public static final int $stable = 8;

            @NotNull
            private final LocalDateTime emittedTimeStamp;

            @NotNull
            private final HawkeyeProduct newProduct;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StatusChanged(@NotNull HawkeyeProduct hawkeyeProduct, @NotNull LocalDateTime localDateTime) {
                super(null);
                Intrinsics.checkNotNullParameter(hawkeyeProduct, "newProduct");
                Intrinsics.checkNotNullParameter(localDateTime, "emittedTimeStamp");
                this.newProduct = hawkeyeProduct;
                this.emittedTimeStamp = localDateTime;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeProduct getNewProduct() {
                return this.newProduct;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StatusChanged)) {
                    return false;
                }
                StatusChanged statusChanged = (StatusChanged) other;
                return Intrinsics.areEqual(this.newProduct, statusChanged.newProduct) && Intrinsics.areEqual(this.emittedTimeStamp, statusChanged.emittedTimeStamp);
            }

            public int hashCode() {
                return (this.newProduct.hashCode() * 31) + this.emittedTimeStamp.hashCode();
            }

            @NotNull
            public String toString() {
                return "StatusChanged(newProduct=" + this.newProduct + ", emittedTimeStamp=" + this.emittedTimeStamp + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ StatusChanged(HawkeyeProduct hawkeyeProduct, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    localDateTime = LocalDateTime.now();
                    Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
                }
                this(hawkeyeProduct, localDateTime);
            }
        }

        /* JADX INFO: renamed from: iw.c$c$c, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Liw/c$c$c;", "Liw/c$c;", "Lis/a;", "action", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "<init>", "(Lis/a;Ljava/time/LocalDateTime;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lis/a;", "a", "()Lis/a;", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class StatusUpdateInProgress extends AbstractC0127c {
            public static final int $stable = 8;

            @NotNull
            private final is.a action;

            @NotNull
            private final LocalDateTime emittedTimeStamp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public StatusUpdateInProgress(@NotNull is.a aVar, @NotNull LocalDateTime localDateTime) {
                super(null);
                Intrinsics.checkNotNullParameter(aVar, "action");
                Intrinsics.checkNotNullParameter(localDateTime, "emittedTimeStamp");
                this.action = aVar;
                this.emittedTimeStamp = localDateTime;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final is.a getAction() {
                return this.action;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StatusUpdateInProgress)) {
                    return false;
                }
                StatusUpdateInProgress statusUpdateInProgress = (StatusUpdateInProgress) other;
                return this.action == statusUpdateInProgress.action && Intrinsics.areEqual(this.emittedTimeStamp, statusUpdateInProgress.emittedTimeStamp);
            }

            public int hashCode() {
                return (this.action.hashCode() * 31) + this.emittedTimeStamp.hashCode();
            }

            @NotNull
            public String toString() {
                return "StatusUpdateInProgress(action=" + this.action + ", emittedTimeStamp=" + this.emittedTimeStamp + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ StatusUpdateInProgress(is.a aVar, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    localDateTime = LocalDateTime.now();
                    Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
                }
                this(aVar, localDateTime);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Liw/c$d;", "Liw/c;", "<init>", "()V", "c", "b", "a", "Liw/c$d$a;", "Liw/c$d$b;", "Liw/c$d$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class d extends c {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: iw.c$d$b, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Liw/c$d$b;", "Liw/c$d;", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "<init>", "(Ljava/time/LocalDateTime;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnlinkInProgress extends d {
            public static final int $stable = 8;

            @NotNull
            private final LocalDateTime emittedTimeStamp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnlinkInProgress(@NotNull LocalDateTime localDateTime) {
                super(null);
                Intrinsics.checkNotNullParameter(localDateTime, "emittedTimeStamp");
                this.emittedTimeStamp = localDateTime;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnlinkInProgress) && Intrinsics.areEqual(this.emittedTimeStamp, ((UnlinkInProgress) other).emittedTimeStamp);
            }

            public int hashCode() {
                return this.emittedTimeStamp.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnlinkInProgress(emittedTimeStamp=" + this.emittedTimeStamp + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ UnlinkInProgress(LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    localDateTime = LocalDateTime.now();
                    Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
                }
                this(localDateTime);
            }
        }

        /* JADX INFO: renamed from: iw.c$d$c, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Liw/c$d$c;", "Liw/c$d;", "", "vid", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Unlinked extends d {
            public static final int $stable = 8;

            @NotNull
            private final LocalDateTime emittedTimeStamp;

            @NotNull
            private final String vid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unlinked(@NotNull String str, @NotNull LocalDateTime localDateTime) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "vid");
                Intrinsics.checkNotNullParameter(localDateTime, "emittedTimeStamp");
                this.vid = str;
                this.emittedTimeStamp = localDateTime;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getVid() {
                return this.vid;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Unlinked)) {
                    return false;
                }
                Unlinked unlinked = (Unlinked) other;
                return Intrinsics.areEqual(this.vid, unlinked.vid) && Intrinsics.areEqual(this.emittedTimeStamp, unlinked.emittedTimeStamp);
            }

            public int hashCode() {
                return (this.vid.hashCode() * 31) + this.emittedTimeStamp.hashCode();
            }

            @NotNull
            public String toString() {
                return "Unlinked(vid=" + this.vid + ", emittedTimeStamp=" + this.emittedTimeStamp + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Unlinked(String str, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    localDateTime = LocalDateTime.now();
                    Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
                }
                this(str, localDateTime);
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
            super(null);
        }

        /* JADX INFO: renamed from: iw.c$d$a, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Liw/c$d$a;", "Liw/c$d;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "Ljava/time/LocalDateTime;", "emittedTimeStamp", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;Ljava/time/LocalDateTime;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "Ljava/time/LocalDateTime;", "getEmittedTimeStamp", "()Ljava/time/LocalDateTime;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnlinkFailed extends d {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            @NotNull
            private final LocalDateTime emittedTimeStamp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnlinkFailed(@NotNull MABannerConfig mABannerConfig, @NotNull LocalDateTime localDateTime) {
                super(null);
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                Intrinsics.checkNotNullParameter(localDateTime, "emittedTimeStamp");
                this.bannerConfig = mABannerConfig;
                this.emittedTimeStamp = localDateTime;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UnlinkFailed)) {
                    return false;
                }
                UnlinkFailed unlinkFailed = (UnlinkFailed) other;
                return Intrinsics.areEqual(this.bannerConfig, unlinkFailed.bannerConfig) && Intrinsics.areEqual(this.emittedTimeStamp, unlinkFailed.emittedTimeStamp);
            }

            public int hashCode() {
                return (this.bannerConfig.hashCode() * 31) + this.emittedTimeStamp.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnlinkFailed(bannerConfig=" + this.bannerConfig + ", emittedTimeStamp=" + this.emittedTimeStamp + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ UnlinkFailed(MABannerConfig mABannerConfig, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 2) != 0) {
                    localDateTime = LocalDateTime.now();
                    Intrinsics.checkNotNullExpressionValue(localDateTime, "now(...)");
                }
                this(mABannerConfig, localDateTime);
            }
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private c() {
    }
}
