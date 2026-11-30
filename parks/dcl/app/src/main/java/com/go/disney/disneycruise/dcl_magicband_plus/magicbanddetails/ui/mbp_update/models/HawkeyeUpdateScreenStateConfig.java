package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig;", "", "<init>", "()V", "NotStarted", "Started", "Troubleshooting", "FindingBand", "Complete", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Complete;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$FindingBand;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$NotStarted;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Started;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Troubleshooting;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HawkeyeUpdateScreenStateConfig {
    public /* synthetic */ HawkeyeUpdateScreenStateConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HawkeyeUpdateScreenStateConfig() {
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$NotStarted;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig;", "", "displayId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/InitialProblemType;", "problemType", "Lkotlin/Function0;", "", "installCtaAction", "<init>", "(Ljava/lang/String;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/InitialProblemType;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayId", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/InitialProblemType;", "getProblemType", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/InitialProblemType;", "Lkotlin/jvm/functions/Function0;", "getInstallCtaAction", "()Lkotlin/jvm/functions/Function0;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NotStarted extends HawkeyeUpdateScreenStateConfig {
        private final String displayId;
        private final Function0<Unit> installCtaAction;
        private final InitialProblemType problemType;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotStarted)) {
                return false;
            }
            NotStarted notStarted = (NotStarted) other;
            return Intrinsics.areEqual(this.displayId, notStarted.displayId) && this.problemType == notStarted.problemType && Intrinsics.areEqual(this.installCtaAction, notStarted.installCtaAction);
        }

        public int hashCode() {
            int iHashCode = this.displayId.hashCode() * 31;
            InitialProblemType initialProblemType = this.problemType;
            return ((iHashCode + (initialProblemType == null ? 0 : initialProblemType.hashCode())) * 31) + this.installCtaAction.hashCode();
        }

        public String toString() {
            return "NotStarted(displayId=" + this.displayId + ", problemType=" + this.problemType + ", installCtaAction=" + this.installCtaAction + ")";
        }

        public final String getDisplayId() {
            return this.displayId;
        }

        public final InitialProblemType getProblemType() {
            return this.problemType;
        }

        public final Function0<Unit> getInstallCtaAction() {
            return this.installCtaAction;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotStarted(String displayId, InitialProblemType initialProblemType, Function0<Unit> installCtaAction) {
            super(null);
            Intrinsics.checkNotNullParameter(displayId, "displayId");
            Intrinsics.checkNotNullParameter(installCtaAction, "installCtaAction");
            this.displayId = displayId;
            this.problemType = initialProblemType;
            this.installCtaAction = installCtaAction;
        }
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Started;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig;", "", "displayId", "", "showTakingTooLong", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "loaderStep", "<init>", "(Ljava/lang/String;ZLcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayId", "Z", "getShowTakingTooLong", "()Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "getLoaderStep", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Started extends HawkeyeUpdateScreenStateConfig {
        private final String displayId;
        private final HawkeyeUpdateTypeWithLoaderStep loaderStep;
        private final boolean showTakingTooLong;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Started)) {
                return false;
            }
            Started started = (Started) other;
            return Intrinsics.areEqual(this.displayId, started.displayId) && this.showTakingTooLong == started.showTakingTooLong && Intrinsics.areEqual(this.loaderStep, started.loaderStep);
        }

        public int hashCode() {
            return (((this.displayId.hashCode() * 31) + Boolean.hashCode(this.showTakingTooLong)) * 31) + this.loaderStep.hashCode();
        }

        public String toString() {
            return "Started(displayId=" + this.displayId + ", showTakingTooLong=" + this.showTakingTooLong + ", loaderStep=" + this.loaderStep + ")";
        }

        public final String getDisplayId() {
            return this.displayId;
        }

        public final boolean getShowTakingTooLong() {
            return this.showTakingTooLong;
        }

        public final HawkeyeUpdateTypeWithLoaderStep getLoaderStep() {
            return this.loaderStep;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Started(String displayId, boolean z, HawkeyeUpdateTypeWithLoaderStep loaderStep) {
            super(null);
            Intrinsics.checkNotNullParameter(displayId, "displayId");
            Intrinsics.checkNotNullParameter(loaderStep, "loaderStep");
            this.displayId = displayId;
            this.showTakingTooLong = z;
            this.loaderStep = loaderStep;
        }
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Troubleshooting;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig;", "Lkotlin/Function0;", "", "troubleshootingGuideAction", "findBandAction", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function0;", "getTroubleshootingGuideAction", "()Lkotlin/jvm/functions/Function0;", "getFindBandAction", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Troubleshooting extends HawkeyeUpdateScreenStateConfig {
        private final Function0<Unit> findBandAction;
        private final Function0<Unit> troubleshootingGuideAction;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Troubleshooting)) {
                return false;
            }
            Troubleshooting troubleshooting = (Troubleshooting) other;
            return Intrinsics.areEqual(this.troubleshootingGuideAction, troubleshooting.troubleshootingGuideAction) && Intrinsics.areEqual(this.findBandAction, troubleshooting.findBandAction);
        }

        public int hashCode() {
            return (this.troubleshootingGuideAction.hashCode() * 31) + this.findBandAction.hashCode();
        }

        public String toString() {
            return "Troubleshooting(troubleshootingGuideAction=" + this.troubleshootingGuideAction + ", findBandAction=" + this.findBandAction + ")";
        }

        public final Function0<Unit> getFindBandAction() {
            return this.findBandAction;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Troubleshooting(Function0<Unit> troubleshootingGuideAction, Function0<Unit> findBandAction) {
            super(null);
            Intrinsics.checkNotNullParameter(troubleshootingGuideAction, "troubleshootingGuideAction");
            Intrinsics.checkNotNullParameter(findBandAction, "findBandAction");
            this.troubleshootingGuideAction = troubleshootingGuideAction;
            this.findBandAction = findBandAction;
        }
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$FindingBand;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FindingBand extends HawkeyeUpdateScreenStateConfig {
        public static final FindingBand INSTANCE = new FindingBand();

        private FindingBand() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeUpdateScreenStateConfig.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Complete;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "loaderUpdateType", "Lkotlin/Function0;", "", "closeAction", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "getLoaderUpdateType", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "Lkotlin/jvm/functions/Function0;", "getCloseAction", "()Lkotlin/jvm/functions/Function0;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Complete extends HawkeyeUpdateScreenStateConfig {
        private final Function0<Unit> closeAction;
        private final HawkeyeUpdateTypeWithLoaderStep loaderUpdateType;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            Complete complete = (Complete) other;
            return Intrinsics.areEqual(this.loaderUpdateType, complete.loaderUpdateType) && Intrinsics.areEqual(this.closeAction, complete.closeAction);
        }

        public int hashCode() {
            return (this.loaderUpdateType.hashCode() * 31) + this.closeAction.hashCode();
        }

        public String toString() {
            return "Complete(loaderUpdateType=" + this.loaderUpdateType + ", closeAction=" + this.closeAction + ")";
        }

        public final HawkeyeUpdateTypeWithLoaderStep getLoaderUpdateType() {
            return this.loaderUpdateType;
        }

        public final Function0<Unit> getCloseAction() {
            return this.closeAction;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(HawkeyeUpdateTypeWithLoaderStep loaderUpdateType, Function0<Unit> closeAction) {
            super(null);
            Intrinsics.checkNotNullParameter(loaderUpdateType, "loaderUpdateType");
            Intrinsics.checkNotNullParameter(closeAction, "closeAction");
            this.loaderUpdateType = loaderUpdateType;
            this.closeAction = closeAction;
        }
    }
}
