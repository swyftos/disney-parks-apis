package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.common.model.HawkeyeTextWithIcon;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.deeplink.DeepLinkDestination;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0007DEFGHICB\u008d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b,\u0010+R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b-\u0010+R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010)R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b.\u0010+R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u00104R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b;\u0010+R#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r8\u0006¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\b<\u00107R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010@\u001a\u0004\bA\u0010B¨\u0006J"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "updateAvailableHeader", "updateSucceeded", "bandIdPlaceHolder", "updateNotes", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMagicBandPlusUpdateAssets;", "mbpUpdateAssets", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfig;", "updateTypeConfigs", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeContentMbpBatteryLevel;", "updateInformation", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide;", "troubleshootingGuide", "findBandLoaderText", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateCtaState;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMainCtaConfig;", "mainCtaStates", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateProblems;", "possibleProblems", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfigurations;", "configurations", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMagicBandPlusUpdateAssets;Ljava/util/List;Ljava/util/Map;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateProblems;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfigurations;)V", "", "bandId", "getBandWithIdText", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getUpdateAvailableHeader", "getUpdateSucceeded", "getUpdateNotes", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMagicBandPlusUpdateAssets;", "getMbpUpdateAssets", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMagicBandPlusUpdateAssets;", "Ljava/util/List;", "getUpdateTypeConfigs", "()Ljava/util/List;", "Ljava/util/Map;", "getUpdateInformation", "()Ljava/util/Map;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide;", "getTroubleshootingGuide", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide;", "getFindBandLoaderText", "getMainCtaStates", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateProblems;", "getPossibleProblems", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateProblems;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfigurations;", "getConfigurations", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfigurations;", "Companion", "HawkeyeMagicBandPlusUpdateAssets", "HawkeyeTroubleshootingGuide", "HawkeyeMbpUpdateProblems", "HawkeyeMbpUpdateConfigurations", "HawkeyeMbpUpdateConfig", "HawkeyeMainCtaConfig", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class HawkeyeMbpUpdateContent {
    private final TextWithAccessibility bandIdPlaceHolder;
    private final HawkeyeMbpUpdateConfigurations configurations;
    private final TextWithAccessibility findBandLoaderText;
    private final Map<HawkeyeMbpUpdateCtaState, HawkeyeMainCtaConfig> mainCtaStates;
    private final HawkeyeMagicBandPlusUpdateAssets mbpUpdateAssets;
    private final HawkeyeMbpUpdateProblems possibleProblems;
    private final TextWithAccessibility screenTitle;
    private final HawkeyeTroubleshootingGuide troubleshootingGuide;
    private final TextWithAccessibility updateAvailableHeader;
    private final Map<HawkeyeContentMbpBatteryLevel, TextWithAccessibility> updateInformation;
    private final TextWithAccessibility updateNotes;
    private final TextWithAccessibility updateSucceeded;
    private final List<HawkeyeMbpUpdateConfig> updateTypeConfigs;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpUpdateContent)) {
            return false;
        }
        HawkeyeMbpUpdateContent hawkeyeMbpUpdateContent = (HawkeyeMbpUpdateContent) other;
        return Intrinsics.areEqual(this.screenTitle, hawkeyeMbpUpdateContent.screenTitle) && Intrinsics.areEqual(this.updateAvailableHeader, hawkeyeMbpUpdateContent.updateAvailableHeader) && Intrinsics.areEqual(this.updateSucceeded, hawkeyeMbpUpdateContent.updateSucceeded) && Intrinsics.areEqual(this.bandIdPlaceHolder, hawkeyeMbpUpdateContent.bandIdPlaceHolder) && Intrinsics.areEqual(this.updateNotes, hawkeyeMbpUpdateContent.updateNotes) && Intrinsics.areEqual(this.mbpUpdateAssets, hawkeyeMbpUpdateContent.mbpUpdateAssets) && Intrinsics.areEqual(this.updateTypeConfigs, hawkeyeMbpUpdateContent.updateTypeConfigs) && Intrinsics.areEqual(this.updateInformation, hawkeyeMbpUpdateContent.updateInformation) && Intrinsics.areEqual(this.troubleshootingGuide, hawkeyeMbpUpdateContent.troubleshootingGuide) && Intrinsics.areEqual(this.findBandLoaderText, hawkeyeMbpUpdateContent.findBandLoaderText) && Intrinsics.areEqual(this.mainCtaStates, hawkeyeMbpUpdateContent.mainCtaStates) && Intrinsics.areEqual(this.possibleProblems, hawkeyeMbpUpdateContent.possibleProblems) && Intrinsics.areEqual(this.configurations, hawkeyeMbpUpdateContent.configurations);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.updateAvailableHeader.hashCode()) * 31) + this.updateSucceeded.hashCode()) * 31) + this.bandIdPlaceHolder.hashCode()) * 31) + this.updateNotes.hashCode()) * 31) + this.mbpUpdateAssets.hashCode()) * 31) + this.updateTypeConfigs.hashCode()) * 31) + this.updateInformation.hashCode()) * 31) + this.troubleshootingGuide.hashCode()) * 31) + this.findBandLoaderText.hashCode()) * 31) + this.mainCtaStates.hashCode()) * 31) + this.possibleProblems.hashCode()) * 31) + this.configurations.hashCode();
    }

    public String toString() {
        return "HawkeyeMbpUpdateContent(screenTitle=" + this.screenTitle + ", updateAvailableHeader=" + this.updateAvailableHeader + ", updateSucceeded=" + this.updateSucceeded + ", bandIdPlaceHolder=" + this.bandIdPlaceHolder + ", updateNotes=" + this.updateNotes + ", mbpUpdateAssets=" + this.mbpUpdateAssets + ", updateTypeConfigs=" + this.updateTypeConfigs + ", updateInformation=" + this.updateInformation + ", troubleshootingGuide=" + this.troubleshootingGuide + ", findBandLoaderText=" + this.findBandLoaderText + ", mainCtaStates=" + this.mainCtaStates + ", possibleProblems=" + this.possibleProblems + ", configurations=" + this.configurations + ")";
    }

    public HawkeyeMbpUpdateContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, HawkeyeMagicBandPlusUpdateAssets hawkeyeMagicBandPlusUpdateAssets, List<HawkeyeMbpUpdateConfig> list, Map<HawkeyeContentMbpBatteryLevel, TextWithAccessibility> map, HawkeyeTroubleshootingGuide hawkeyeTroubleshootingGuide, TextWithAccessibility textWithAccessibility6, Map<HawkeyeMbpUpdateCtaState, HawkeyeMainCtaConfig> map2, HawkeyeMbpUpdateProblems hawkeyeMbpUpdateProblems, HawkeyeMbpUpdateConfigurations hawkeyeMbpUpdateConfigurations) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "updateAvailableHeader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "updateSucceeded");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "bandIdPlaceHolder");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "updateNotes");
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusUpdateAssets, "mbpUpdateAssets");
        Intrinsics.checkNotNullParameter(list, "updateTypeConfigs");
        Intrinsics.checkNotNullParameter(map, "updateInformation");
        Intrinsics.checkNotNullParameter(hawkeyeTroubleshootingGuide, "troubleshootingGuide");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "findBandLoaderText");
        Intrinsics.checkNotNullParameter(map2, "mainCtaStates");
        Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateProblems, "possibleProblems");
        Intrinsics.checkNotNullParameter(hawkeyeMbpUpdateConfigurations, "configurations");
        this.screenTitle = textWithAccessibility;
        this.updateAvailableHeader = textWithAccessibility2;
        this.updateSucceeded = textWithAccessibility3;
        this.bandIdPlaceHolder = textWithAccessibility4;
        this.updateNotes = textWithAccessibility5;
        this.mbpUpdateAssets = hawkeyeMagicBandPlusUpdateAssets;
        this.updateTypeConfigs = list;
        this.updateInformation = map;
        this.troubleshootingGuide = hawkeyeTroubleshootingGuide;
        this.findBandLoaderText = textWithAccessibility6;
        this.mainCtaStates = map2;
        this.possibleProblems = hawkeyeMbpUpdateProblems;
        this.configurations = hawkeyeMbpUpdateConfigurations;
    }

    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public final TextWithAccessibility getUpdateAvailableHeader() {
        return this.updateAvailableHeader;
    }

    public final TextWithAccessibility getUpdateSucceeded() {
        return this.updateSucceeded;
    }

    public final TextWithAccessibility getUpdateNotes() {
        return this.updateNotes;
    }

    public final HawkeyeMagicBandPlusUpdateAssets getMbpUpdateAssets() {
        return this.mbpUpdateAssets;
    }

    public final List<HawkeyeMbpUpdateConfig> getUpdateTypeConfigs() {
        return this.updateTypeConfigs;
    }

    public final Map<HawkeyeContentMbpBatteryLevel, TextWithAccessibility> getUpdateInformation() {
        return this.updateInformation;
    }

    public final HawkeyeTroubleshootingGuide getTroubleshootingGuide() {
        return this.troubleshootingGuide;
    }

    public final TextWithAccessibility getFindBandLoaderText() {
        return this.findBandLoaderText;
    }

    public final Map<HawkeyeMbpUpdateCtaState, HawkeyeMainCtaConfig> getMainCtaStates() {
        return this.mainCtaStates;
    }

    public final HawkeyeMbpUpdateProblems getPossibleProblems() {
        return this.possibleProblems;
    }

    public final HawkeyeMbpUpdateConfigurations getConfigurations() {
        return this.configurations;
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMagicBandPlusUpdateAssets;", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "inProgressAsset", "updateFinishedAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "updateErrorAsset", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "getInProgressAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "getUpdateFinishedAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getUpdateErrorAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMagicBandPlusUpdateAssets {
        private final MAAssetType.MALottieAsset inProgressAsset;
        private final MAAssetType updateErrorAsset;
        private final MAAssetType.MALottieAsset updateFinishedAsset;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMagicBandPlusUpdateAssets)) {
                return false;
            }
            HawkeyeMagicBandPlusUpdateAssets hawkeyeMagicBandPlusUpdateAssets = (HawkeyeMagicBandPlusUpdateAssets) other;
            return Intrinsics.areEqual(this.inProgressAsset, hawkeyeMagicBandPlusUpdateAssets.inProgressAsset) && Intrinsics.areEqual(this.updateFinishedAsset, hawkeyeMagicBandPlusUpdateAssets.updateFinishedAsset) && Intrinsics.areEqual(this.updateErrorAsset, hawkeyeMagicBandPlusUpdateAssets.updateErrorAsset);
        }

        public int hashCode() {
            return (((this.inProgressAsset.hashCode() * 31) + this.updateFinishedAsset.hashCode()) * 31) + this.updateErrorAsset.hashCode();
        }

        public String toString() {
            return "HawkeyeMagicBandPlusUpdateAssets(inProgressAsset=" + this.inProgressAsset + ", updateFinishedAsset=" + this.updateFinishedAsset + ", updateErrorAsset=" + this.updateErrorAsset + ")";
        }

        public HawkeyeMagicBandPlusUpdateAssets(MAAssetType.MALottieAsset mALottieAsset, MAAssetType.MALottieAsset mALottieAsset2, MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mALottieAsset, "inProgressAsset");
            Intrinsics.checkNotNullParameter(mALottieAsset2, "updateFinishedAsset");
            Intrinsics.checkNotNullParameter(mAAssetType, "updateErrorAsset");
            this.inProgressAsset = mALottieAsset;
            this.updateFinishedAsset = mALottieAsset2;
            this.updateErrorAsset = mAAssetType;
        }

        public final MAAssetType.MALottieAsset getInProgressAsset() {
            return this.inProgressAsset;
        }

        public final MAAssetType.MALottieAsset getUpdateFinishedAsset() {
            return this.updateFinishedAsset;
        }

        public final MAAssetType getUpdateErrorAsset() {
            return this.updateErrorAsset;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide;", "", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "steps", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide$LinkToHelp;", "linkToHelp", "<init>", "(Ljava/util/List;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide$LinkToHelp;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSteps", "()Ljava/util/List;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide$LinkToHelp;", "getLinkToHelp", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide$LinkToHelp;", "LinkToHelp", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeTroubleshootingGuide {
        private final LinkToHelp linkToHelp;
        private final List<TextWithAccessibility> steps;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeTroubleshootingGuide)) {
                return false;
            }
            HawkeyeTroubleshootingGuide hawkeyeTroubleshootingGuide = (HawkeyeTroubleshootingGuide) other;
            return Intrinsics.areEqual(this.steps, hawkeyeTroubleshootingGuide.steps) && Intrinsics.areEqual(this.linkToHelp, hawkeyeTroubleshootingGuide.linkToHelp);
        }

        public int hashCode() {
            return (this.steps.hashCode() * 31) + this.linkToHelp.hashCode();
        }

        public String toString() {
            return "HawkeyeTroubleshootingGuide(steps=" + this.steps + ", linkToHelp=" + this.linkToHelp + ")";
        }

        public HawkeyeTroubleshootingGuide(List<TextWithAccessibility> list, LinkToHelp linkToHelp) {
            Intrinsics.checkNotNullParameter(list, "steps");
            Intrinsics.checkNotNullParameter(linkToHelp, "linkToHelp");
            this.steps = list;
            this.linkToHelp = linkToHelp;
        }

        public final List<TextWithAccessibility> getSteps() {
            return this.steps;
        }

        /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeTroubleshootingGuide$LinkToHelp;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/deeplink/DeepLinkDestination;", "deepLinkDestination", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/deeplink/DeepLinkDestination;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class LinkToHelp {
            private final TextWithAccessibility text;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LinkToHelp) && Intrinsics.areEqual(this.text, ((LinkToHelp) other).text) && Intrinsics.areEqual((Object) null, (Object) null);
            }

            public int hashCode() {
                return this.text.hashCode() * 31;
            }

            public String toString() {
                return "LinkToHelp(text=" + this.text + ", deepLinkDestination=" + ((Object) null) + ")";
            }

            public LinkToHelp(TextWithAccessibility textWithAccessibility, DeepLinkDestination deepLinkDestination) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                this.text = textWithAccessibility;
            }
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateProblems;", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "lowBatteryWarning", "takingLongerWarning", "disconnectedError", "downloadFailedError", "errorWhileUpdating", "unableToReconnectError", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "getLowBatteryWarning", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/common/model/HawkeyeTextWithIcon;", "getTakingLongerWarning", "getDisconnectedError", "getDownloadFailedError", "getErrorWhileUpdating", "getUnableToReconnectError", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMbpUpdateProblems {
        private final HawkeyeTextWithIcon disconnectedError;
        private final HawkeyeTextWithIcon downloadFailedError;
        private final HawkeyeTextWithIcon errorWhileUpdating;
        private final HawkeyeTextWithIcon lowBatteryWarning;
        private final HawkeyeTextWithIcon takingLongerWarning;
        private final HawkeyeTextWithIcon unableToReconnectError;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpUpdateProblems)) {
                return false;
            }
            HawkeyeMbpUpdateProblems hawkeyeMbpUpdateProblems = (HawkeyeMbpUpdateProblems) other;
            return Intrinsics.areEqual(this.lowBatteryWarning, hawkeyeMbpUpdateProblems.lowBatteryWarning) && Intrinsics.areEqual(this.takingLongerWarning, hawkeyeMbpUpdateProblems.takingLongerWarning) && Intrinsics.areEqual(this.disconnectedError, hawkeyeMbpUpdateProblems.disconnectedError) && Intrinsics.areEqual(this.downloadFailedError, hawkeyeMbpUpdateProblems.downloadFailedError) && Intrinsics.areEqual(this.errorWhileUpdating, hawkeyeMbpUpdateProblems.errorWhileUpdating) && Intrinsics.areEqual(this.unableToReconnectError, hawkeyeMbpUpdateProblems.unableToReconnectError);
        }

        public int hashCode() {
            return (((((((((this.lowBatteryWarning.hashCode() * 31) + this.takingLongerWarning.hashCode()) * 31) + this.disconnectedError.hashCode()) * 31) + this.downloadFailedError.hashCode()) * 31) + this.errorWhileUpdating.hashCode()) * 31) + this.unableToReconnectError.hashCode();
        }

        public String toString() {
            return "HawkeyeMbpUpdateProblems(lowBatteryWarning=" + this.lowBatteryWarning + ", takingLongerWarning=" + this.takingLongerWarning + ", disconnectedError=" + this.disconnectedError + ", downloadFailedError=" + this.downloadFailedError + ", errorWhileUpdating=" + this.errorWhileUpdating + ", unableToReconnectError=" + this.unableToReconnectError + ")";
        }

        public HawkeyeMbpUpdateProblems(HawkeyeTextWithIcon hawkeyeTextWithIcon, HawkeyeTextWithIcon hawkeyeTextWithIcon2, HawkeyeTextWithIcon hawkeyeTextWithIcon3, HawkeyeTextWithIcon hawkeyeTextWithIcon4, HawkeyeTextWithIcon hawkeyeTextWithIcon5, HawkeyeTextWithIcon hawkeyeTextWithIcon6) {
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "lowBatteryWarning");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon2, "takingLongerWarning");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon3, "disconnectedError");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon4, "downloadFailedError");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon5, "errorWhileUpdating");
            Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon6, "unableToReconnectError");
            this.lowBatteryWarning = hawkeyeTextWithIcon;
            this.takingLongerWarning = hawkeyeTextWithIcon2;
            this.disconnectedError = hawkeyeTextWithIcon3;
            this.downloadFailedError = hawkeyeTextWithIcon4;
            this.errorWhileUpdating = hawkeyeTextWithIcon5;
            this.unableToReconnectError = hawkeyeTextWithIcon6;
        }

        public final HawkeyeTextWithIcon getLowBatteryWarning() {
            return this.lowBatteryWarning;
        }

        public final HawkeyeTextWithIcon getTakingLongerWarning() {
            return this.takingLongerWarning;
        }

        public final HawkeyeTextWithIcon getDisconnectedError() {
            return this.disconnectedError;
        }

        public final HawkeyeTextWithIcon getDownloadFailedError() {
            return this.downloadFailedError;
        }

        public final HawkeyeTextWithIcon getErrorWhileUpdating() {
            return this.errorWhileUpdating;
        }

        public final HawkeyeTextWithIcon getUnableToReconnectError() {
            return this.unableToReconnectError;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfigurations;", "", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;", "", "updateEstimatedTimes", "", "takingLongerWarningTimeInSeconds", "wholeProcessTimeoutSeconds", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getUpdateEstimatedTimes", "()Ljava/util/Map;", "getTakingLongerWarningTimeInSeconds", "getWholeProcessTimeoutSeconds", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMbpUpdateConfigurations {
        private final Map<HawkeyeSoftwareUpdateType, Integer> takingLongerWarningTimeInSeconds;
        private final Map<HawkeyeSoftwareUpdateType, String> updateEstimatedTimes;
        private final Map<HawkeyeSoftwareUpdateType, Integer> wholeProcessTimeoutSeconds;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpUpdateConfigurations)) {
                return false;
            }
            HawkeyeMbpUpdateConfigurations hawkeyeMbpUpdateConfigurations = (HawkeyeMbpUpdateConfigurations) other;
            return Intrinsics.areEqual(this.updateEstimatedTimes, hawkeyeMbpUpdateConfigurations.updateEstimatedTimes) && Intrinsics.areEqual(this.takingLongerWarningTimeInSeconds, hawkeyeMbpUpdateConfigurations.takingLongerWarningTimeInSeconds) && Intrinsics.areEqual(this.wholeProcessTimeoutSeconds, hawkeyeMbpUpdateConfigurations.wholeProcessTimeoutSeconds);
        }

        public int hashCode() {
            return (((this.updateEstimatedTimes.hashCode() * 31) + this.takingLongerWarningTimeInSeconds.hashCode()) * 31) + this.wholeProcessTimeoutSeconds.hashCode();
        }

        public String toString() {
            return "HawkeyeMbpUpdateConfigurations(updateEstimatedTimes=" + this.updateEstimatedTimes + ", takingLongerWarningTimeInSeconds=" + this.takingLongerWarningTimeInSeconds + ", wholeProcessTimeoutSeconds=" + this.wholeProcessTimeoutSeconds + ")";
        }

        public HawkeyeMbpUpdateConfigurations(Map<HawkeyeSoftwareUpdateType, String> map, Map<HawkeyeSoftwareUpdateType, Integer> map2, Map<HawkeyeSoftwareUpdateType, Integer> map3) {
            Intrinsics.checkNotNullParameter(map, "updateEstimatedTimes");
            Intrinsics.checkNotNullParameter(map2, "takingLongerWarningTimeInSeconds");
            Intrinsics.checkNotNullParameter(map3, "wholeProcessTimeoutSeconds");
            this.updateEstimatedTimes = map;
            this.takingLongerWarningTimeInSeconds = map2;
            this.wholeProcessTimeoutSeconds = map3;
        }

        public final Map<HawkeyeSoftwareUpdateType, String> getUpdateEstimatedTimes() {
            return this.updateEstimatedTimes;
        }

        public final Map<HawkeyeSoftwareUpdateType, Integer> getTakingLongerWarningTimeInSeconds() {
            return this.takingLongerWarningTimeInSeconds;
        }

        public final Map<HawkeyeSoftwareUpdateType, Integer> getWholeProcessTimeoutSeconds() {
            return this.wholeProcessTimeoutSeconds;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfig;", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;", "updateType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "asset", "", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfig$ProgressStep;", "steps", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;", "getUpdateType", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Ljava/util/Map;", "getSteps", "()Ljava/util/Map;", "ProgressStep", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMbpUpdateConfig {
        private final MAAssetType.MALottieAsset asset;
        private final Map<String, ProgressStep> steps;
        private final HawkeyeSoftwareUpdateType updateType;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpUpdateConfig)) {
                return false;
            }
            HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig = (HawkeyeMbpUpdateConfig) other;
            return this.updateType == hawkeyeMbpUpdateConfig.updateType && Intrinsics.areEqual(this.asset, hawkeyeMbpUpdateConfig.asset) && Intrinsics.areEqual(this.steps, hawkeyeMbpUpdateConfig.steps);
        }

        public int hashCode() {
            return (((this.updateType.hashCode() * 31) + this.asset.hashCode()) * 31) + this.steps.hashCode();
        }

        public String toString() {
            return "HawkeyeMbpUpdateConfig(updateType=" + this.updateType + ", asset=" + this.asset + ", steps=" + this.steps + ")";
        }

        public HawkeyeMbpUpdateConfig(HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType, MAAssetType.MALottieAsset mALottieAsset, Map<String, ProgressStep> map) {
            Intrinsics.checkNotNullParameter(hawkeyeSoftwareUpdateType, "updateType");
            Intrinsics.checkNotNullParameter(mALottieAsset, "asset");
            Intrinsics.checkNotNullParameter(map, "steps");
            this.updateType = hawkeyeSoftwareUpdateType;
            this.asset = mALottieAsset;
            this.steps = map;
        }

        public final HawkeyeSoftwareUpdateType getUpdateType() {
            return this.updateType;
        }

        public final MAAssetType.MALottieAsset getAsset() {
            return this.asset;
        }

        public final Map<String, ProgressStep> getSteps() {
            return this.steps;
        }

        /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfig$ProgressStep;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "", "animationProgress", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "F", "getAnimationProgress", "()F", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final /* data */ class ProgressStep {
            private final float animationProgress;
            private final TextWithAccessibility textWithAccessibility;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProgressStep)) {
                    return false;
                }
                ProgressStep progressStep = (ProgressStep) other;
                return Intrinsics.areEqual(this.textWithAccessibility, progressStep.textWithAccessibility) && Float.compare(this.animationProgress, progressStep.animationProgress) == 0;
            }

            public int hashCode() {
                return (this.textWithAccessibility.hashCode() * 31) + Float.hashCode(this.animationProgress);
            }

            public String toString() {
                return "ProgressStep(textWithAccessibility=" + this.textWithAccessibility + ", animationProgress=" + this.animationProgress + ")";
            }

            public ProgressStep(TextWithAccessibility textWithAccessibility, float f) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
                this.textWithAccessibility = textWithAccessibility;
                this.animationProgress = f;
            }

            public final TextWithAccessibility getTextWithAccessibility() {
                return this.textWithAccessibility;
            }

            public final float getAnimationProgress() {
                return this.animationProgress;
            }
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpUpdateContent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMainCtaConfig;", "", "", "text", "enabledAccessibility", "disabledAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "isEnabled", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTextWithAccessibility", "(Z)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMainCtaConfig {
        private final String disabledAccessibility;
        private final String enabledAccessibility;
        private final String text;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMainCtaConfig)) {
                return false;
            }
            HawkeyeMainCtaConfig hawkeyeMainCtaConfig = (HawkeyeMainCtaConfig) other;
            return Intrinsics.areEqual(this.text, hawkeyeMainCtaConfig.text) && Intrinsics.areEqual(this.enabledAccessibility, hawkeyeMainCtaConfig.enabledAccessibility) && Intrinsics.areEqual(this.disabledAccessibility, hawkeyeMainCtaConfig.disabledAccessibility);
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.enabledAccessibility.hashCode()) * 31) + this.disabledAccessibility.hashCode();
        }

        public String toString() {
            return "HawkeyeMainCtaConfig(text=" + this.text + ", enabledAccessibility=" + this.enabledAccessibility + ", disabledAccessibility=" + this.disabledAccessibility + ")";
        }

        public HawkeyeMainCtaConfig(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "text");
            Intrinsics.checkNotNullParameter(str2, "enabledAccessibility");
            Intrinsics.checkNotNullParameter(str3, "disabledAccessibility");
            this.text = str;
            this.enabledAccessibility = str2;
            this.disabledAccessibility = str3;
        }

        public final TextWithAccessibility getTextWithAccessibility(boolean isEnabled) {
            return TextWithAccessibility.Companion.toAccessibilityText(this.text, isEnabled ? this.enabledAccessibility : this.disabledAccessibility);
        }
    }

    public final TextWithAccessibility getBandWithIdText(String bandId) {
        Intrinsics.checkNotNullParameter(bandId, "bandId");
        return new TextWithAccessibility(StringsKt.replace$default(this.bandIdPlaceHolder.getText(), "{bandID}", bandId, false, 4, (Object) null), StringsKt.replace$default(this.bandIdPlaceHolder.getAccessibilityText(), "{bandID}", bandId, false, 4, (Object) null));
    }
}
