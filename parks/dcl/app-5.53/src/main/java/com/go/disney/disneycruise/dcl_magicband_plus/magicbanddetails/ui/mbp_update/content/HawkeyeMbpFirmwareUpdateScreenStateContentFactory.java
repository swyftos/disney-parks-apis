package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.content;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.common.model.HawkeyeTextWithIcon;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeContentMbpBatteryLevel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContent;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateCtaState;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeSoftwareUpdateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeLoadingStage;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeMbpUpdateMainCta;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeMbpUpdateScreenState;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeUpdateScreenStateConfig;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.HawkeyeUpdateTypeWithLoaderStep;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.InitialProblemType;
import com.go.disney.disneycruise.onboard.data.magicband.model.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeMbpFirmwareUpdateScreenStateFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015J.\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011*\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J,\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011*\u00020\u00042\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011*\u00020\u00042\u0006\u0010#\u001a\u00020$H\u0002J\u0016\u0010%\u001a\u0004\u0018\u00010&*\u00020\u00042\u0006\u0010\u0014\u001a\u00020'H\u0002J\u001e\u0010(\u001a\u00020)*\u00020\u00042\u0006\u0010*\u001a\u00020\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002J$\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011*\u00020\u00042\u0006\u0010\u0012\u001a\u00020,H\u0002J\u001c\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011*\u00020\u0004H\u0002R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory;", "", "mbpUpdateScreenContent", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "configuration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;Lcom/disney/wdpro/analytics/CrashHelper;Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;)V", "screenContent", "getScreenContentFor", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "state", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig;", "updateType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;", "toUpdateAvailableState", "notStartedState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$NotStarted;", "isMainCtaEnabledForProblem", "", "problemType", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/InitialProblemType;", "getProblemMessage", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeMbpUpdateScreenState$UpdateAvailable$ProblemInformation;", "toUpdateInProgress", "startedState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Started;", "getSuccessState", "completeState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Complete;", "toLoadingStage", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeLoadingStage;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateTypeWithLoaderStep;", "getUpdateInformationContent", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "isBatteryLevelLow", "getTroubleShootingState", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/models/HawkeyeUpdateScreenStateConfig$Troubleshooting;", "getFindingBandState", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeMbpFirmwareUpdateScreenStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpFirmwareUpdateScreenStateFactory.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,254:1\n295#2,2:255\n295#2,2:257\n295#2,2:259\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpFirmwareUpdateScreenStateFactory.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/content/HawkeyeMbpFirmwareUpdateScreenStateContentFactory\n*L\n153#1:255,2\n161#1:257,2\n169#1:259,2\n*E\n"})
public final class HawkeyeMbpFirmwareUpdateScreenStateContentFactory {
    private final HawkeyeMbpUpdateContent screenContent;

    /* JADX INFO: compiled from: HawkeyeMbpFirmwareUpdateScreenStateFactory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[InitialProblemType.values().length];
            try {
                iArr[InitialProblemType.BATTERY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitialProblemType.CONNECTION_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitialProblemType.DOWNLOAD_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InitialProblemType.GENERAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[HawkeyeSoftwareUpdateType.values().length];
            try {
                iArr2[HawkeyeSoftwareUpdateType.FIRMWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[HawkeyeSoftwareUpdateType.ASSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public HawkeyeMbpFirmwareUpdateScreenStateContentFactory(HawkeyeContentRepository<HawkeyeMbpUpdateContent> hawkeyeContentRepository, CrashHelper crashHelper, Assets assets, MagicBandConfiguration magicBandConfiguration) {
        Intrinsics.checkNotNullParameter(hawkeyeContentRepository, "mbpUpdateScreenContent");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        this.screenContent = (HawkeyeMbpUpdateContent) ResultKt.getDataOrReportCrashAndNull(hawkeyeContentRepository.getContent(assets, magicBandConfiguration), crashHelper);
    }

    public static /* synthetic */ Result getScreenContentFor$default(HawkeyeMbpFirmwareUpdateScreenStateContentFactory hawkeyeMbpFirmwareUpdateScreenStateContentFactory, HawkeyeUpdateScreenStateConfig hawkeyeUpdateScreenStateConfig, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType, int i, Object obj) {
        if ((i & 2) != 0) {
            hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.FIRMWARE;
        }
        return hawkeyeMbpFirmwareUpdateScreenStateContentFactory.getScreenContentFor(hawkeyeUpdateScreenStateConfig, hawkeyeSoftwareUpdateType);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Result<HawkeyeMbpUpdateScreenState> getScreenContentFor(HawkeyeUpdateScreenStateConfig state, HawkeyeSoftwareUpdateType updateType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        Result<HawkeyeMbpUpdateScreenState> findingBandState = null;
        if (state instanceof HawkeyeUpdateScreenStateConfig.NotStarted) {
            HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent = this.screenContent;
            if (hawkeyeMbpUpdateContent != null) {
                findingBandState = toUpdateAvailableState(hawkeyeMbpUpdateContent, (HawkeyeUpdateScreenStateConfig.NotStarted) state, updateType);
            }
        } else if (state instanceof HawkeyeUpdateScreenStateConfig.Started) {
            HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent2 = this.screenContent;
            if (hawkeyeMbpUpdateContent2 != null) {
                findingBandState = toUpdateInProgress(hawkeyeMbpUpdateContent2, (HawkeyeUpdateScreenStateConfig.Started) state, updateType);
            }
        } else if (state instanceof HawkeyeUpdateScreenStateConfig.Complete) {
            HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent3 = this.screenContent;
            if (hawkeyeMbpUpdateContent3 != null) {
                findingBandState = getSuccessState(hawkeyeMbpUpdateContent3, (HawkeyeUpdateScreenStateConfig.Complete) state);
            }
        } else if (state instanceof HawkeyeUpdateScreenStateConfig.Troubleshooting) {
            HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent4 = this.screenContent;
            if (hawkeyeMbpUpdateContent4 != null) {
                findingBandState = getTroubleShootingState(hawkeyeMbpUpdateContent4, (HawkeyeUpdateScreenStateConfig.Troubleshooting) state);
            }
        } else {
            if (!Intrinsics.areEqual(state, HawkeyeUpdateScreenStateConfig.FindingBand.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent5 = this.screenContent;
            if (hawkeyeMbpUpdateContent5 != null) {
                findingBandState = getFindingBandState(hawkeyeMbpUpdateContent5);
            }
        }
        return findingBandState == null ? new Result.Failure(new HawkeyeNoContentFound()) : findingBandState;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<HawkeyeMbpUpdateScreenState> toUpdateAvailableState(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent, HawkeyeUpdateScreenStateConfig.NotStarted notStarted, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType) throws NoWhenBranchMatchedException {
        TextWithAccessibility textWithAccessibilityEmpty;
        boolean zIsMainCtaEnabledForProblem = isMainCtaEnabledForProblem(notStarted.getProblemType());
        TextWithAccessibility screenTitle = hawkeyeMbpUpdateContent.getScreenTitle();
        HawkeyeMbpUpdateScreenState.UpdateAvailable.ProblemInformation problemMessage = getProblemMessage(hawkeyeMbpUpdateContent, notStarted.getProblemType());
        TextWithAccessibility updateAvailableHeader = hawkeyeMbpUpdateContent.getUpdateAvailableHeader();
        TextWithAccessibility bandWithIdText = hawkeyeMbpUpdateContent.getBandWithIdText(notStarted.getDisplayId());
        TextWithAccessibility updateNotes = hawkeyeMbpUpdateContent.getUpdateNotes();
        MAAssetType.MALottieAsset inProgressAsset = notStarted.getProblemType() == null ? hawkeyeMbpUpdateContent.getMbpUpdateAssets().getInProgressAsset() : hawkeyeMbpUpdateContent.getMbpUpdateAssets().getUpdateErrorAsset();
        TextWithAccessibility updateInformationContent = getUpdateInformationContent(hawkeyeMbpUpdateContent, notStarted.getProblemType() == InitialProblemType.BATTERY_LOW, hawkeyeSoftwareUpdateType);
        HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig hawkeyeMainCtaConfig = hawkeyeMbpUpdateContent.getMainCtaStates().get(HawkeyeMbpUpdateCtaState.INSTALL);
        if (hawkeyeMainCtaConfig == null || (textWithAccessibilityEmpty = hawkeyeMainCtaConfig.getTextWithAccessibility(zIsMainCtaEnabledForProblem)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new HawkeyeMbpUpdateScreenState.UpdateAvailable(screenTitle, problemMessage, updateAvailableHeader, bandWithIdText, updateNotes, inProgressAsset, updateInformationContent, new HawkeyeMbpUpdateMainCta(textWithAccessibilityEmpty, zIsMainCtaEnabledForProblem, notStarted.getInstallCtaAction())));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean isMainCtaEnabledForProblem(InitialProblemType problemType) throws NoWhenBranchMatchedException {
        int i = problemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[problemType.ordinal()];
        if (i == -1) {
            return true;
        }
        if (i == 1 || i == 2) {
            return false;
        }
        if (i == 3 || i == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final HawkeyeMbpUpdateScreenState.UpdateAvailable.ProblemInformation getProblemMessage(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent, InitialProblemType initialProblemType) {
        int i = initialProblemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[initialProblemType.ordinal()];
        if (i == 1) {
            return new HawkeyeMbpUpdateScreenState.UpdateAvailable.ProblemInformation(false, hawkeyeMbpUpdateContent.getPossibleProblems().getLowBatteryWarning());
        }
        if (i == 2) {
            return new HawkeyeMbpUpdateScreenState.UpdateAvailable.ProblemInformation(true, hawkeyeMbpUpdateContent.getPossibleProblems().getDisconnectedError());
        }
        if (i == 3) {
            return new HawkeyeMbpUpdateScreenState.UpdateAvailable.ProblemInformation(true, hawkeyeMbpUpdateContent.getPossibleProblems().getDownloadFailedError());
        }
        if (i != 4) {
            return null;
        }
        return new HawkeyeMbpUpdateScreenState.UpdateAvailable.ProblemInformation(true, hawkeyeMbpUpdateContent.getPossibleProblems().getErrorWhileUpdating());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<HawkeyeMbpUpdateScreenState> toUpdateInProgress(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent, HawkeyeUpdateScreenStateConfig.Started started, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType) throws NoWhenBranchMatchedException {
        HawkeyeTextWithIcon takingLongerWarning;
        Function0 function0;
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility screenTitle = hawkeyeMbpUpdateContent.getScreenTitle();
        if (started.getShowTakingTooLong()) {
            takingLongerWarning = hawkeyeMbpUpdateContent.getPossibleProblems().getTakingLongerWarning();
            function0 = null;
        } else {
            takingLongerWarning = null;
            function0 = null;
        }
        TextWithAccessibility updateAvailableHeader = hawkeyeMbpUpdateContent.getUpdateAvailableHeader();
        TextWithAccessibility bandWithIdText = hawkeyeMbpUpdateContent.getBandWithIdText(started.getDisplayId());
        Function0 function1 = function0;
        TextWithAccessibility updateNotes = hawkeyeMbpUpdateContent.getUpdateNotes();
        MAAssetType updateErrorAsset = started.getShowTakingTooLong() ? hawkeyeMbpUpdateContent.getMbpUpdateAssets().getUpdateErrorAsset() : hawkeyeMbpUpdateContent.getMbpUpdateAssets().getInProgressAsset();
        HawkeyeLoadingStage loadingStage = toLoadingStage(hawkeyeMbpUpdateContent, started.getLoaderStep());
        if (loadingStage == null) {
            return new Result.Failure(new HawkeyeNoContentFound());
        }
        TextWithAccessibility updateInformationContent = getUpdateInformationContent(hawkeyeMbpUpdateContent, false, hawkeyeSoftwareUpdateType);
        HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig hawkeyeMainCtaConfig = hawkeyeMbpUpdateContent.getMainCtaStates().get(HawkeyeMbpUpdateCtaState.INSTALL);
        if (hawkeyeMainCtaConfig == null || (textWithAccessibilityEmpty = hawkeyeMainCtaConfig.getTextWithAccessibility(false)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new HawkeyeMbpUpdateScreenState.UpdateInProgress(screenTitle, takingLongerWarning, updateAvailableHeader, bandWithIdText, updateNotes, updateErrorAsset, loadingStage, updateInformationContent, new HawkeyeMbpUpdateMainCta(textWithAccessibilityEmpty, false, function1)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Result<HawkeyeMbpUpdateScreenState> getSuccessState(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent, HawkeyeUpdateScreenStateConfig.Complete complete) throws NoWhenBranchMatchedException {
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility screenTitle = hawkeyeMbpUpdateContent.getScreenTitle();
        TextWithAccessibility updateSucceeded = hawkeyeMbpUpdateContent.getUpdateSucceeded();
        MAAssetType.MALottieAsset updateFinishedAsset = hawkeyeMbpUpdateContent.getMbpUpdateAssets().getUpdateFinishedAsset();
        HawkeyeLoadingStage loadingStage = toLoadingStage(hawkeyeMbpUpdateContent, complete.getLoaderUpdateType());
        if (loadingStage == null) {
            return new Result.Failure(new HawkeyeNoContentFound());
        }
        HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig hawkeyeMainCtaConfig = hawkeyeMbpUpdateContent.getMainCtaStates().get(HawkeyeMbpUpdateCtaState.CLOSE);
        if (hawkeyeMainCtaConfig == null || (textWithAccessibilityEmpty = hawkeyeMainCtaConfig.getTextWithAccessibility(true)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new HawkeyeMbpUpdateScreenState.UpdateSucceeded(screenTitle, updateSucceeded, updateFinishedAsset, loadingStage, new HawkeyeMbpUpdateMainCta(textWithAccessibilityEmpty, true, complete.getCloseAction())));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final HawkeyeLoadingStage toLoadingStage(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent, HawkeyeUpdateTypeWithLoaderStep hawkeyeUpdateTypeWithLoaderStep) throws NoWhenBranchMatchedException {
        Object next;
        Pair pair;
        Object next2;
        Object next3;
        if (!(hawkeyeUpdateTypeWithLoaderStep instanceof HawkeyeUpdateTypeWithLoaderStep.FirmwareUpdate)) {
            if (!(hawkeyeUpdateTypeWithLoaderStep instanceof HawkeyeUpdateTypeWithLoaderStep.AssetUpdate)) {
                if (!(hawkeyeUpdateTypeWithLoaderStep instanceof HawkeyeUpdateTypeWithLoaderStep.AssetAndFirmwareUpdate)) {
                    throw new NoWhenBranchMatchedException();
                }
                Iterator<T> it = hawkeyeMbpUpdateContent.getUpdateTypeConfigs().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig) next).getUpdateType() != HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE);
                HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig = (HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig) next;
                if (hawkeyeMbpUpdateConfig == null) {
                    return null;
                }
                HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep progressStep = hawkeyeMbpUpdateConfig.getSteps().get(((HawkeyeUpdateTypeWithLoaderStep.AssetAndFirmwareUpdate) hawkeyeUpdateTypeWithLoaderStep).getLoaderStep().name());
                if (progressStep == null) {
                    return null;
                }
                pair = TuplesKt.to(hawkeyeMbpUpdateConfig, progressStep);
            } else {
                Iterator<T> it2 = hawkeyeMbpUpdateContent.getUpdateTypeConfigs().iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (((HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig) next2).getUpdateType() != HawkeyeSoftwareUpdateType.ASSET);
                HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig2 = (HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig) next2;
                if (hawkeyeMbpUpdateConfig2 == null) {
                    return null;
                }
                HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep progressStep2 = hawkeyeMbpUpdateConfig2.getSteps().get(((HawkeyeUpdateTypeWithLoaderStep.AssetUpdate) hawkeyeUpdateTypeWithLoaderStep).getLoaderStep().name());
                if (progressStep2 == null) {
                    return null;
                }
                pair = TuplesKt.to(hawkeyeMbpUpdateConfig2, progressStep2);
            }
        } else {
            Iterator<T> it3 = hawkeyeMbpUpdateContent.getUpdateTypeConfigs().iterator();
            do {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
            } while (((HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig) next3).getUpdateType() != HawkeyeSoftwareUpdateType.FIRMWARE);
            HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig3 = (HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig) next3;
            if (hawkeyeMbpUpdateConfig3 == null) {
                return null;
            }
            HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep progressStep3 = hawkeyeMbpUpdateConfig3.getSteps().get(((HawkeyeUpdateTypeWithLoaderStep.FirmwareUpdate) hawkeyeUpdateTypeWithLoaderStep).getLoaderStep().name());
            if (progressStep3 == null) {
                return null;
            }
            pair = TuplesKt.to(hawkeyeMbpUpdateConfig3, progressStep3);
        }
        HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig4 = (HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig) pair.component1();
        HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep progressStep4 = (HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep) pair.component2();
        return new HawkeyeLoadingStage(hawkeyeMbpUpdateConfig4.getAsset(), progressStep4.getAnimationProgress(), progressStep4.getTextWithAccessibility());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final TextWithAccessibility getUpdateInformationContent(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent, boolean z, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType) throws NoWhenBranchMatchedException {
        String strValueOf;
        TextWithAccessibility textWithAccessibility;
        if (z) {
            textWithAccessibility = hawkeyeMbpUpdateContent.getUpdateInformation().get(HawkeyeContentMbpBatteryLevel.LOW_BATTERY);
        } else {
            int i = WhenMappings.$EnumSwitchMapping$1[hawkeyeSoftwareUpdateType.ordinal()];
            if (i == 1) {
                strValueOf = String.valueOf(hawkeyeMbpUpdateContent.getConfigurations().getUpdateEstimatedTimes().get(HawkeyeSoftwareUpdateType.FIRMWARE));
            } else if (i == 2) {
                strValueOf = String.valueOf(hawkeyeMbpUpdateContent.getConfigurations().getUpdateEstimatedTimes().get(HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE));
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                strValueOf = String.valueOf(hawkeyeMbpUpdateContent.getConfigurations().getUpdateEstimatedTimes().get(HawkeyeSoftwareUpdateType.ASSET));
            }
            String str = strValueOf;
            TextWithAccessibility textWithAccessibility2 = hawkeyeMbpUpdateContent.getUpdateInformation().get(HawkeyeContentMbpBatteryLevel.NORMAL);
            textWithAccessibility = textWithAccessibility2 != null ? new TextWithAccessibility(StringsKt.replace$default(textWithAccessibility2.getText(), "{time}", str, false, 4, (Object) null), StringsKt.replace$default(textWithAccessibility2.getAccessibilityText(), "{time}", str, false, 4, (Object) null)) : null;
        }
        return textWithAccessibility == null ? TextWithAccessibility.Companion.empty() : textWithAccessibility;
    }

    private final Result<HawkeyeMbpUpdateScreenState> getTroubleShootingState(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent, HawkeyeUpdateScreenStateConfig.Troubleshooting troubleshooting) {
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility screenTitle = hawkeyeMbpUpdateContent.getScreenTitle();
        HawkeyeTextWithIcon unableToReconnectError = hawkeyeMbpUpdateContent.getPossibleProblems().getUnableToReconnectError();
        List<TextWithAccessibility> steps = hawkeyeMbpUpdateContent.getTroubleshootingGuide().getSteps();
        HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig hawkeyeMainCtaConfig = hawkeyeMbpUpdateContent.getMainCtaStates().get(HawkeyeMbpUpdateCtaState.FIND_BAND);
        if (hawkeyeMainCtaConfig == null || (textWithAccessibilityEmpty = hawkeyeMainCtaConfig.getTextWithAccessibility(true)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new HawkeyeMbpUpdateScreenState.Troubleshoot(screenTitle, unableToReconnectError, steps, new HawkeyeMbpUpdateMainCta(textWithAccessibilityEmpty, true, troubleshooting.getFindBandAction())));
    }

    private final Result<HawkeyeMbpUpdateScreenState> getFindingBandState(HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent) {
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility screenTitle = hawkeyeMbpUpdateContent.getScreenTitle();
        TextWithAccessibility findBandLoaderText = hawkeyeMbpUpdateContent.getFindBandLoaderText();
        HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig hawkeyeMainCtaConfig = hawkeyeMbpUpdateContent.getMainCtaStates().get(HawkeyeMbpUpdateCtaState.FIND_BAND);
        if (hawkeyeMainCtaConfig == null || (textWithAccessibilityEmpty = hawkeyeMainCtaConfig.getTextWithAccessibility(false)) == null) {
            textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
        }
        return new Result.Success(new HawkeyeMbpUpdateScreenState.FindingBand(screenTitle, findBandLoaderText, new HawkeyeMbpUpdateMainCta(textWithAccessibilityEmpty, false, null)));
    }
}
