package yv;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lyv/h;", "", "<init>", "()V", "c", "d", "e", "b", "a", "Lyv/h$a;", "Lyv/h$b;", "Lyv/h$c;", "Lyv/h$d;", "Lyv/h$e;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class h {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: yv.h$a, reason: from toString */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lyv/h$a;", "Lyv/h;", "", "isLinkingFlow", "Lyv/i;", "loaderUpdateType", "Lkotlin/Function0;", "", "closeAction", "<init>", "(ZLyv/i;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "Lyv/i;", "b", "()Lyv/i;", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Complete extends h {
        public static final int $stable = 0;

        @NotNull
        private final Function0<Unit> closeAction;
        private final boolean isLinkingFlow;

        @NotNull
        private final i loaderUpdateType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(boolean z, @NotNull i iVar, @NotNull Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(iVar, "loaderUpdateType");
            Intrinsics.checkNotNullParameter(function0, "closeAction");
            this.isLinkingFlow = z;
            this.loaderUpdateType = iVar;
            this.closeAction = function0;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.closeAction;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final i getLoaderUpdateType() {
            return this.loaderUpdateType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public boolean getIsLinkingFlow() {
            return this.isLinkingFlow;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            Complete complete = (Complete) other;
            return this.isLinkingFlow == complete.isLinkingFlow && Intrinsics.areEqual(this.loaderUpdateType, complete.loaderUpdateType) && Intrinsics.areEqual(this.closeAction, complete.closeAction);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isLinkingFlow) * 31) + this.loaderUpdateType.hashCode()) * 31) + this.closeAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Complete(isLinkingFlow=" + this.isLinkingFlow + ", loaderUpdateType=" + this.loaderUpdateType + ", closeAction=" + this.closeAction + ")";
        }
    }

    /* JADX INFO: renamed from: yv.h$b, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lyv/h$b;", "Lyv/h;", "", "isLinkingFlow", "Lkotlin/Function0;", "", "skipAction", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "b", "()Z", "Lkotlin/jvm/functions/Function0;", "a", "()Lkotlin/jvm/functions/Function0;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FindingBand extends h {
        public static final int $stable = 0;
        private final boolean isLinkingFlow;

        @NotNull
        private final Function0<Unit> skipAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindingBand(boolean z, @NotNull Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "skipAction");
            this.isLinkingFlow = z;
            this.skipAction = function0;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.skipAction;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public boolean getIsLinkingFlow() {
            return this.isLinkingFlow;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FindingBand)) {
                return false;
            }
            FindingBand findingBand = (FindingBand) other;
            return this.isLinkingFlow == findingBand.isLinkingFlow && Intrinsics.areEqual(this.skipAction, findingBand.skipAction);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isLinkingFlow) * 31) + this.skipAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "FindingBand(isLinkingFlow=" + this.isLinkingFlow + ", skipAction=" + this.skipAction + ")";
        }
    }

    /* JADX INFO: renamed from: yv.h$c, reason: from toString */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b\"\u0010!¨\u0006#"}, d2 = {"Lyv/h$c;", "Lyv/h;", "", "displayId", "Lyv/j;", "problemType", "", "isLinkingFlow", "Lkotlin/Function0;", "", "installCtaAction", "skipAction", "<init>", "(Ljava/lang/String;Lyv/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Lyv/j;", "c", "()Lyv/j;", "Z", "e", "()Z", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "d", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotStarted extends h {
        public static final int $stable = 0;

        @NotNull
        private final String displayId;

        @NotNull
        private final Function0<Unit> installCtaAction;
        private final boolean isLinkingFlow;

        @Nullable
        private final j problemType;

        @NotNull
        private final Function0<Unit> skipAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotStarted(@NotNull String str, @Nullable j jVar, boolean z, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "displayId");
            Intrinsics.checkNotNullParameter(function0, "installCtaAction");
            Intrinsics.checkNotNullParameter(function1, "skipAction");
            this.displayId = str;
            this.problemType = jVar;
            this.isLinkingFlow = z;
            this.installCtaAction = function0;
            this.skipAction = function1;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDisplayId() {
            return this.displayId;
        }

        @NotNull
        public final Function0<Unit> b() {
            return this.installCtaAction;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final j getProblemType() {
            return this.problemType;
        }

        @NotNull
        public final Function0<Unit> d() {
            return this.skipAction;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public boolean getIsLinkingFlow() {
            return this.isLinkingFlow;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotStarted)) {
                return false;
            }
            NotStarted notStarted = (NotStarted) other;
            return Intrinsics.areEqual(this.displayId, notStarted.displayId) && this.problemType == notStarted.problemType && this.isLinkingFlow == notStarted.isLinkingFlow && Intrinsics.areEqual(this.installCtaAction, notStarted.installCtaAction) && Intrinsics.areEqual(this.skipAction, notStarted.skipAction);
        }

        public int hashCode() {
            int iHashCode = this.displayId.hashCode() * 31;
            j jVar = this.problemType;
            return ((((((iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31) + Boolean.hashCode(this.isLinkingFlow)) * 31) + this.installCtaAction.hashCode()) * 31) + this.skipAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotStarted(displayId=" + this.displayId + ", problemType=" + this.problemType + ", isLinkingFlow=" + this.isLinkingFlow + ", installCtaAction=" + this.installCtaAction + ", skipAction=" + this.skipAction + ")";
        }
    }

    /* JADX INFO: renamed from: yv.h$d, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lyv/h$d;", "Lyv/h;", "", "displayId", "", "showTakingTooLong", "isLinkingFlow", "Lyv/i;", "loaderStep", "<init>", "(Ljava/lang/String;ZZLyv/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Z", "c", "()Z", "d", "Lyv/i;", "b", "()Lyv/i;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Started extends h {
        public static final int $stable = 0;

        @NotNull
        private final String displayId;
        private final boolean isLinkingFlow;

        @NotNull
        private final i loaderStep;
        private final boolean showTakingTooLong;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Started(@NotNull String str, boolean z, boolean z2, @NotNull i iVar) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "displayId");
            Intrinsics.checkNotNullParameter(iVar, "loaderStep");
            this.displayId = str;
            this.showTakingTooLong = z;
            this.isLinkingFlow = z2;
            this.loaderStep = iVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDisplayId() {
            return this.displayId;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final i getLoaderStep() {
            return this.loaderStep;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getShowTakingTooLong() {
            return this.showTakingTooLong;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsLinkingFlow() {
            return this.isLinkingFlow;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Started)) {
                return false;
            }
            Started started = (Started) other;
            return Intrinsics.areEqual(this.displayId, started.displayId) && this.showTakingTooLong == started.showTakingTooLong && this.isLinkingFlow == started.isLinkingFlow && Intrinsics.areEqual(this.loaderStep, started.loaderStep);
        }

        public int hashCode() {
            return (((((this.displayId.hashCode() * 31) + Boolean.hashCode(this.showTakingTooLong)) * 31) + Boolean.hashCode(this.isLinkingFlow)) * 31) + this.loaderStep.hashCode();
        }

        @NotNull
        public String toString() {
            return "Started(displayId=" + this.displayId + ", showTakingTooLong=" + this.showTakingTooLong + ", isLinkingFlow=" + this.isLinkingFlow + ", loaderStep=" + this.loaderStep + ")";
        }
    }

    /* JADX INFO: renamed from: yv.h$e, reason: from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lyv/h$e;", "Lyv/h;", "", "isLinkingFlow", "Lkotlin/Function0;", "", "troubleshootingGuideAction", "findBandAction", "skipAction", "<init>", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "c", "()Z", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "a", "getSkipAction", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Troubleshooting extends h {
        public static final int $stable = 0;

        @NotNull
        private final Function0<Unit> findBandAction;
        private final boolean isLinkingFlow;

        @NotNull
        private final Function0<Unit> skipAction;

        @NotNull
        private final Function0<Unit> troubleshootingGuideAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Troubleshooting(boolean z, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2) {
            super(null);
            Intrinsics.checkNotNullParameter(function0, "troubleshootingGuideAction");
            Intrinsics.checkNotNullParameter(function1, "findBandAction");
            Intrinsics.checkNotNullParameter(function2, "skipAction");
            this.isLinkingFlow = z;
            this.troubleshootingGuideAction = function0;
            this.findBandAction = function1;
            this.skipAction = function2;
        }

        @NotNull
        public final Function0<Unit> a() {
            return this.findBandAction;
        }

        @NotNull
        public final Function0<Unit> b() {
            return this.troubleshootingGuideAction;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public boolean getIsLinkingFlow() {
            return this.isLinkingFlow;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Troubleshooting)) {
                return false;
            }
            Troubleshooting troubleshooting = (Troubleshooting) other;
            return this.isLinkingFlow == troubleshooting.isLinkingFlow && Intrinsics.areEqual(this.troubleshootingGuideAction, troubleshooting.troubleshootingGuideAction) && Intrinsics.areEqual(this.findBandAction, troubleshooting.findBandAction) && Intrinsics.areEqual(this.skipAction, troubleshooting.skipAction);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.isLinkingFlow) * 31) + this.troubleshootingGuideAction.hashCode()) * 31) + this.findBandAction.hashCode()) * 31) + this.skipAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Troubleshooting(isLinkingFlow=" + this.isLinkingFlow + ", troubleshootingGuideAction=" + this.troubleshootingGuideAction + ", findBandAction=" + this.findBandAction + ", skipAction=" + this.skipAction + ")";
        }
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private h() {
    }
}
