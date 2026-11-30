package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u00107\u001a\u000208H\u0016J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u001bHÆ\u0003J·\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020LHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106¨\u0006N"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "version", "", "name", "externalDeeplink", "", MmdpAnalyticsConstants.KEY_AFFILIATION, "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAffiliation;", "common", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;", "errorBanners", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanners;", "landingScreen", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen;", "enrollPartySelection", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection;", "modalCardSelection", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen;", "managePasses", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen;", "addPasses", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen;", "allSet", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen;", "learnMore", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLearnMoreScreen;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanners;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLearnMoreScreen;)V", "getVersion", "()Ljava/lang/String;", "getName", "getExternalDeeplink", "()Ljava/util/Map;", "getAffiliations", "()Ljava/util/List;", "getCommon", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentCommon;", "getErrorBanners", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentErrorBanners;", "getLandingScreen", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen;", "getEnrollPartySelection", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection;", "getModalCardSelection", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentModalCardSelectionScreen;", "getManagePasses", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen;", "getAddPasses", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen;", "getAllSet", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAllSetScreen;", "getLearnMore", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLearnMoreScreen;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpCMSDocument implements MmdpDocumentValidation {

    @Nullable
    private final MmdpDocumentAddPassesScreen addPasses;

    @Nullable
    private final List<MmdpDocumentAffiliation> affiliations;

    @Nullable
    private final MmdpDocumentAllSetScreen allSet;

    @Nullable
    private final MmdpDocumentCommon common;

    @Nullable
    private final MmdpDocumentEnrollPartySelection enrollPartySelection;

    @SerializedName("errorsBanner")
    @Nullable
    private final MmdpDocumentErrorBanners errorBanners;

    @Nullable
    private final Map<String, String> externalDeeplink;

    @Nullable
    private final MmdpDocumentLandingScreen landingScreen;

    @Nullable
    private final MmdpDocumentLearnMoreScreen learnMore;

    @Nullable
    private final MmdpDocumentManagePassesScreen managePasses;

    @Nullable
    private final MmdpDocumentModalCardSelectionScreen modalCardSelection;

    @Nullable
    private final String name;

    @Nullable
    private final String version;

    public MmdpCMSDocument(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map, @Nullable List<MmdpDocumentAffiliation> list, @Nullable MmdpDocumentCommon mmdpDocumentCommon, @Nullable MmdpDocumentErrorBanners mmdpDocumentErrorBanners, @Nullable MmdpDocumentLandingScreen mmdpDocumentLandingScreen, @Nullable MmdpDocumentEnrollPartySelection mmdpDocumentEnrollPartySelection, @Nullable MmdpDocumentModalCardSelectionScreen mmdpDocumentModalCardSelectionScreen, @Nullable MmdpDocumentManagePassesScreen mmdpDocumentManagePassesScreen, @Nullable MmdpDocumentAddPassesScreen mmdpDocumentAddPassesScreen, @Nullable MmdpDocumentAllSetScreen mmdpDocumentAllSetScreen, @Nullable MmdpDocumentLearnMoreScreen mmdpDocumentLearnMoreScreen) {
        this.version = str;
        this.name = str2;
        this.externalDeeplink = map;
        this.affiliations = list;
        this.common = mmdpDocumentCommon;
        this.errorBanners = mmdpDocumentErrorBanners;
        this.landingScreen = mmdpDocumentLandingScreen;
        this.enrollPartySelection = mmdpDocumentEnrollPartySelection;
        this.modalCardSelection = mmdpDocumentModalCardSelectionScreen;
        this.managePasses = mmdpDocumentManagePassesScreen;
        this.addPasses = mmdpDocumentAddPassesScreen;
        this.allSet = mmdpDocumentAllSetScreen;
        this.learnMore = mmdpDocumentLearnMoreScreen;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpCMSDocument copy$default(MmdpCMSDocument mmdpCMSDocument, String str, String str2, Map map, List list, MmdpDocumentCommon mmdpDocumentCommon, MmdpDocumentErrorBanners mmdpDocumentErrorBanners, MmdpDocumentLandingScreen mmdpDocumentLandingScreen, MmdpDocumentEnrollPartySelection mmdpDocumentEnrollPartySelection, MmdpDocumentModalCardSelectionScreen mmdpDocumentModalCardSelectionScreen, MmdpDocumentManagePassesScreen mmdpDocumentManagePassesScreen, MmdpDocumentAddPassesScreen mmdpDocumentAddPassesScreen, MmdpDocumentAllSetScreen mmdpDocumentAllSetScreen, MmdpDocumentLearnMoreScreen mmdpDocumentLearnMoreScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpCMSDocument.version;
        }
        return mmdpCMSDocument.copy(str, (i & 2) != 0 ? mmdpCMSDocument.name : str2, (i & 4) != 0 ? mmdpCMSDocument.externalDeeplink : map, (i & 8) != 0 ? mmdpCMSDocument.affiliations : list, (i & 16) != 0 ? mmdpCMSDocument.common : mmdpDocumentCommon, (i & 32) != 0 ? mmdpCMSDocument.errorBanners : mmdpDocumentErrorBanners, (i & 64) != 0 ? mmdpCMSDocument.landingScreen : mmdpDocumentLandingScreen, (i & 128) != 0 ? mmdpCMSDocument.enrollPartySelection : mmdpDocumentEnrollPartySelection, (i & 256) != 0 ? mmdpCMSDocument.modalCardSelection : mmdpDocumentModalCardSelectionScreen, (i & 512) != 0 ? mmdpCMSDocument.managePasses : mmdpDocumentManagePassesScreen, (i & 1024) != 0 ? mmdpCMSDocument.addPasses : mmdpDocumentAddPassesScreen, (i & 2048) != 0 ? mmdpCMSDocument.allSet : mmdpDocumentAllSetScreen, (i & 4096) != 0 ? mmdpCMSDocument.learnMore : mmdpDocumentLearnMoreScreen);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final MmdpDocumentManagePassesScreen getManagePasses() {
        return this.managePasses;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final MmdpDocumentAddPassesScreen getAddPasses() {
        return this.addPasses;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final MmdpDocumentAllSetScreen getAllSet() {
        return this.allSet;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final MmdpDocumentLearnMoreScreen getLearnMore() {
        return this.learnMore;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.externalDeeplink;
    }

    @Nullable
    public final List<MmdpDocumentAffiliation> component4() {
        return this.affiliations;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MmdpDocumentCommon getCommon() {
        return this.common;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MmdpDocumentErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MmdpDocumentLandingScreen getLandingScreen() {
        return this.landingScreen;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MmdpDocumentEnrollPartySelection getEnrollPartySelection() {
        return this.enrollPartySelection;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MmdpDocumentModalCardSelectionScreen getModalCardSelection() {
        return this.modalCardSelection;
    }

    @NotNull
    public final MmdpCMSDocument copy(@Nullable String version, @Nullable String name, @Nullable Map<String, String> externalDeeplink, @Nullable List<MmdpDocumentAffiliation> affiliations, @Nullable MmdpDocumentCommon common, @Nullable MmdpDocumentErrorBanners errorBanners, @Nullable MmdpDocumentLandingScreen landingScreen, @Nullable MmdpDocumentEnrollPartySelection enrollPartySelection, @Nullable MmdpDocumentModalCardSelectionScreen modalCardSelection, @Nullable MmdpDocumentManagePassesScreen managePasses, @Nullable MmdpDocumentAddPassesScreen addPasses, @Nullable MmdpDocumentAllSetScreen allSet, @Nullable MmdpDocumentLearnMoreScreen learnMore) {
        return new MmdpCMSDocument(version, name, externalDeeplink, affiliations, common, errorBanners, landingScreen, enrollPartySelection, modalCardSelection, managePasses, addPasses, allSet, learnMore);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpCMSDocument)) {
            return false;
        }
        MmdpCMSDocument mmdpCMSDocument = (MmdpCMSDocument) other;
        return Intrinsics.areEqual(this.version, mmdpCMSDocument.version) && Intrinsics.areEqual(this.name, mmdpCMSDocument.name) && Intrinsics.areEqual(this.externalDeeplink, mmdpCMSDocument.externalDeeplink) && Intrinsics.areEqual(this.affiliations, mmdpCMSDocument.affiliations) && Intrinsics.areEqual(this.common, mmdpCMSDocument.common) && Intrinsics.areEqual(this.errorBanners, mmdpCMSDocument.errorBanners) && Intrinsics.areEqual(this.landingScreen, mmdpCMSDocument.landingScreen) && Intrinsics.areEqual(this.enrollPartySelection, mmdpCMSDocument.enrollPartySelection) && Intrinsics.areEqual(this.modalCardSelection, mmdpCMSDocument.modalCardSelection) && Intrinsics.areEqual(this.managePasses, mmdpCMSDocument.managePasses) && Intrinsics.areEqual(this.addPasses, mmdpCMSDocument.addPasses) && Intrinsics.areEqual(this.allSet, mmdpCMSDocument.allSet) && Intrinsics.areEqual(this.learnMore, mmdpCMSDocument.learnMore);
    }

    @Nullable
    public final MmdpDocumentAddPassesScreen getAddPasses() {
        return this.addPasses;
    }

    @Nullable
    public final List<MmdpDocumentAffiliation> getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final MmdpDocumentAllSetScreen getAllSet() {
        return this.allSet;
    }

    @Nullable
    public final MmdpDocumentCommon getCommon() {
        return this.common;
    }

    @Nullable
    public final MmdpDocumentEnrollPartySelection getEnrollPartySelection() {
        return this.enrollPartySelection;
    }

    @Nullable
    public final MmdpDocumentErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final Map<String, String> getExternalDeeplink() {
        return this.externalDeeplink;
    }

    @Nullable
    public final MmdpDocumentLandingScreen getLandingScreen() {
        return this.landingScreen;
    }

    @Nullable
    public final MmdpDocumentLearnMoreScreen getLearnMore() {
        return this.learnMore;
    }

    @Nullable
    public final MmdpDocumentManagePassesScreen getManagePasses() {
        return this.managePasses;
    }

    @Nullable
    public final MmdpDocumentModalCardSelectionScreen getModalCardSelection() {
        return this.modalCardSelection;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.externalDeeplink;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        List<MmdpDocumentAffiliation> list = this.affiliations;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        MmdpDocumentCommon mmdpDocumentCommon = this.common;
        int iHashCode5 = (iHashCode4 + (mmdpDocumentCommon == null ? 0 : mmdpDocumentCommon.hashCode())) * 31;
        MmdpDocumentErrorBanners mmdpDocumentErrorBanners = this.errorBanners;
        int iHashCode6 = (iHashCode5 + (mmdpDocumentErrorBanners == null ? 0 : mmdpDocumentErrorBanners.hashCode())) * 31;
        MmdpDocumentLandingScreen mmdpDocumentLandingScreen = this.landingScreen;
        int iHashCode7 = (iHashCode6 + (mmdpDocumentLandingScreen == null ? 0 : mmdpDocumentLandingScreen.hashCode())) * 31;
        MmdpDocumentEnrollPartySelection mmdpDocumentEnrollPartySelection = this.enrollPartySelection;
        int iHashCode8 = (iHashCode7 + (mmdpDocumentEnrollPartySelection == null ? 0 : mmdpDocumentEnrollPartySelection.hashCode())) * 31;
        MmdpDocumentModalCardSelectionScreen mmdpDocumentModalCardSelectionScreen = this.modalCardSelection;
        int iHashCode9 = (iHashCode8 + (mmdpDocumentModalCardSelectionScreen == null ? 0 : mmdpDocumentModalCardSelectionScreen.hashCode())) * 31;
        MmdpDocumentManagePassesScreen mmdpDocumentManagePassesScreen = this.managePasses;
        int iHashCode10 = (iHashCode9 + (mmdpDocumentManagePassesScreen == null ? 0 : mmdpDocumentManagePassesScreen.hashCode())) * 31;
        MmdpDocumentAddPassesScreen mmdpDocumentAddPassesScreen = this.addPasses;
        int iHashCode11 = (iHashCode10 + (mmdpDocumentAddPassesScreen == null ? 0 : mmdpDocumentAddPassesScreen.hashCode())) * 31;
        MmdpDocumentAllSetScreen mmdpDocumentAllSetScreen = this.allSet;
        int iHashCode12 = (iHashCode11 + (mmdpDocumentAllSetScreen == null ? 0 : mmdpDocumentAllSetScreen.hashCode())) * 31;
        MmdpDocumentLearnMoreScreen mmdpDocumentLearnMoreScreen = this.learnMore;
        return iHashCode12 + (mmdpDocumentLearnMoreScreen != null ? mmdpDocumentLearnMoreScreen.hashCode() : 0);
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        MmdpDocumentValidation.ValidationResult failed;
        MmdpDocumentValidation.ValidationResult failed2;
        MmdpDocumentValidation.ValidationResult failed3;
        MmdpDocumentValidation.ValidationResult failed4;
        MmdpDocumentValidation.ValidationResult failed5;
        MmdpDocumentValidation.ValidationResult failed6;
        MmdpDocumentValidation.ValidationResult failed7;
        List<MmdpDocumentAffiliation> list = this.affiliations;
        MmdpDocumentValidation.ValidationResult failed8 = (list == null || list.isEmpty()) ? new MmdpDocumentValidation.ValidationResult.Failed(MmdpAnalyticsConstants.KEY_AFFILIATION) : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
        MmdpDocumentCommon mmdpDocumentCommon = this.common;
        if (mmdpDocumentCommon == null || (failed = mmdpDocumentCommon.isValid()) == null) {
            failed = new MmdpDocumentValidation.ValidationResult.Failed("common");
        }
        MmdpDocumentLandingScreen mmdpDocumentLandingScreen = this.landingScreen;
        if (mmdpDocumentLandingScreen == null || (failed2 = mmdpDocumentLandingScreen.isValid()) == null) {
            failed2 = new MmdpDocumentValidation.ValidationResult.Failed("landingScreen");
        }
        MmdpDocumentEnrollPartySelection mmdpDocumentEnrollPartySelection = this.enrollPartySelection;
        if (mmdpDocumentEnrollPartySelection == null || (failed3 = mmdpDocumentEnrollPartySelection.isValid()) == null) {
            failed3 = new MmdpDocumentValidation.ValidationResult.Failed("enrollPartySelection");
        }
        MmdpDocumentModalCardSelectionScreen mmdpDocumentModalCardSelectionScreen = this.modalCardSelection;
        if (mmdpDocumentModalCardSelectionScreen == null || (failed4 = mmdpDocumentModalCardSelectionScreen.isValid()) == null) {
            failed4 = new MmdpDocumentValidation.ValidationResult.Failed("modalCardSelection");
        }
        MmdpDocumentAddPassesScreen mmdpDocumentAddPassesScreen = this.addPasses;
        if (mmdpDocumentAddPassesScreen == null || (failed5 = mmdpDocumentAddPassesScreen.isValid()) == null) {
            failed5 = new MmdpDocumentValidation.ValidationResult.Failed("addPasses");
        }
        MmdpDocumentAllSetScreen mmdpDocumentAllSetScreen = this.allSet;
        if (mmdpDocumentAllSetScreen == null || (failed6 = mmdpDocumentAllSetScreen.isValid()) == null) {
            failed6 = new MmdpDocumentValidation.ValidationResult.Failed("allSet");
        }
        MmdpDocumentLearnMoreScreen mmdpDocumentLearnMoreScreen = this.learnMore;
        if (mmdpDocumentLearnMoreScreen == null || (failed7 = mmdpDocumentLearnMoreScreen.isValid()) == null) {
            failed7 = new MmdpDocumentValidation.ValidationResult.Failed("learnMore");
        }
        return failed8.plus(failed).plus(failed2).plus(failed3).plus(failed4).plus(failed5).plus(failed6).plus(failed7);
    }

    @NotNull
    public String toString() {
        return "MmdpCMSDocument(version=" + this.version + ", name=" + this.name + ", externalDeeplink=" + this.externalDeeplink + ", affiliations=" + this.affiliations + ", common=" + this.common + ", errorBanners=" + this.errorBanners + ", landingScreen=" + this.landingScreen + ", enrollPartySelection=" + this.enrollPartySelection + ", modalCardSelection=" + this.modalCardSelection + ", managePasses=" + this.managePasses + ", addPasses=" + this.addPasses + ", allSet=" + this.allSet + ", learnMore=" + this.learnMore + ")";
    }
}
