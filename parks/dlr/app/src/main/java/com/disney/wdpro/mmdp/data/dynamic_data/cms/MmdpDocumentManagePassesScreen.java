package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "mmdpCopy", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy;)V", "getMmdpCopy", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "MmdpCopy", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentManagePassesScreen implements MmdpDocumentValidation {

    @SerializedName(MmdpCMSDynamicDataKt.COPY_FIELD_NAME)
    @Nullable
    private final MmdpCopy mmdpCopy;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003@ABB\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010(\u001a\u00020)H\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0013HÆ\u0003J±\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006C"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "title", "", "titleAccessibility", "passesHeaderTitle", "passesHeaderTitleAccessibility", "learnMoreBanner", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawLearMoreCard;", "addPassesToolbarButtonAccessibility", "loadingTitle", "loadingTitleAccessibility", "noPassesTitle", "noPassesTitleAccessibility", "noPassesMessage", "noPassesMessageAccessibility", "viewGooglePassesCTA", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpViewGooglePassesCta;", "nfcDisabledDialog", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawNfcDisabledDialog;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawLearMoreCard;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpViewGooglePassesCta;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawNfcDisabledDialog;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getPassesHeaderTitle", "getPassesHeaderTitleAccessibility", "getLearnMoreBanner", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawLearMoreCard;", "getAddPassesToolbarButtonAccessibility", "getLoadingTitle", "getLoadingTitleAccessibility", "getNoPassesTitle", "getNoPassesTitleAccessibility", "getNoPassesMessage", "getNoPassesMessageAccessibility", "getViewGooglePassesCTA", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpViewGooglePassesCta;", "getNfcDisabledDialog", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawNfcDisabledDialog;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "MmdpViewGooglePassesCta", "MmdpRawNfcDisabledDialog", "MmdpRawLearMoreCard", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MmdpCopy implements MmdpDocumentValidation {

        @Nullable
        private final String addPassesToolbarButtonAccessibility;

        @Nullable
        private final MmdpRawLearMoreCard learnMoreBanner;

        @Nullable
        private final String loadingTitle;

        @Nullable
        private final String loadingTitleAccessibility;

        @Nullable
        private final MmdpRawNfcDisabledDialog nfcDisabledDialog;

        @Nullable
        private final String noPassesMessage;

        @Nullable
        private final String noPassesMessageAccessibility;

        @Nullable
        private final String noPassesTitle;

        @Nullable
        private final String noPassesTitleAccessibility;

        @Nullable
        private final String passesHeaderTitle;

        @Nullable
        private final String passesHeaderTitleAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        private final MmdpViewGooglePassesCta viewGooglePassesCTA;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawLearMoreCard;", "", "title", "", "message", "accessibility", "media", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentMediaAsset;", "deeplinkId", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentMediaAsset;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getAccessibility", "getMedia", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentMediaAsset;", "getDeeplinkId", "getCtaText", "component1", "component2", "component3", "component4", "component5", "component6", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MmdpRawLearMoreCard {

            @Nullable
            private final String accessibility;

            @Nullable
            private final String ctaText;

            @Nullable
            private final String deeplinkId;

            @Nullable
            private final MmdpDocumentMediaAsset media;

            @Nullable
            private final String message;

            @Nullable
            private final String title;

            public MmdpRawLearMoreCard(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable MmdpDocumentMediaAsset mmdpDocumentMediaAsset, @Nullable String str4, @Nullable String str5) {
                this.title = str;
                this.message = str2;
                this.accessibility = str3;
                this.media = mmdpDocumentMediaAsset;
                this.deeplinkId = str4;
                this.ctaText = str5;
            }

            public static /* synthetic */ MmdpRawLearMoreCard copy$default(MmdpRawLearMoreCard mmdpRawLearMoreCard, String str, String str2, String str3, MmdpDocumentMediaAsset mmdpDocumentMediaAsset, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mmdpRawLearMoreCard.title;
                }
                if ((i & 2) != 0) {
                    str2 = mmdpRawLearMoreCard.message;
                }
                if ((i & 4) != 0) {
                    str3 = mmdpRawLearMoreCard.accessibility;
                }
                if ((i & 8) != 0) {
                    mmdpDocumentMediaAsset = mmdpRawLearMoreCard.media;
                }
                if ((i & 16) != 0) {
                    str4 = mmdpRawLearMoreCard.deeplinkId;
                }
                if ((i & 32) != 0) {
                    str5 = mmdpRawLearMoreCard.ctaText;
                }
                String str6 = str4;
                String str7 = str5;
                return mmdpRawLearMoreCard.copy(str, str2, str3, mmdpDocumentMediaAsset, str6, str7);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAccessibility() {
                return this.accessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final MmdpDocumentMediaAsset getMedia() {
                return this.media;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getDeeplinkId() {
                return this.deeplinkId;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getCtaText() {
                return this.ctaText;
            }

            @NotNull
            public final MmdpRawLearMoreCard copy(@Nullable String title, @Nullable String message, @Nullable String accessibility, @Nullable MmdpDocumentMediaAsset media, @Nullable String deeplinkId, @Nullable String ctaText) {
                return new MmdpRawLearMoreCard(title, message, accessibility, media, deeplinkId, ctaText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MmdpRawLearMoreCard)) {
                    return false;
                }
                MmdpRawLearMoreCard mmdpRawLearMoreCard = (MmdpRawLearMoreCard) other;
                return Intrinsics.areEqual(this.title, mmdpRawLearMoreCard.title) && Intrinsics.areEqual(this.message, mmdpRawLearMoreCard.message) && Intrinsics.areEqual(this.accessibility, mmdpRawLearMoreCard.accessibility) && Intrinsics.areEqual(this.media, mmdpRawLearMoreCard.media) && Intrinsics.areEqual(this.deeplinkId, mmdpRawLearMoreCard.deeplinkId) && Intrinsics.areEqual(this.ctaText, mmdpRawLearMoreCard.ctaText);
            }

            @Nullable
            public final String getAccessibility() {
                return this.accessibility;
            }

            @Nullable
            public final String getCtaText() {
                return this.ctaText;
            }

            @Nullable
            public final String getDeeplinkId() {
                return this.deeplinkId;
            }

            @Nullable
            public final MmdpDocumentMediaAsset getMedia() {
                return this.media;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.message;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.accessibility;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                MmdpDocumentMediaAsset mmdpDocumentMediaAsset = this.media;
                int iHashCode4 = (iHashCode3 + (mmdpDocumentMediaAsset == null ? 0 : mmdpDocumentMediaAsset.hashCode())) * 31;
                String str4 = this.deeplinkId;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.ctaText;
                return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MmdpRawLearMoreCard(title=" + this.title + ", message=" + this.message + ", accessibility=" + this.accessibility + ", media=" + this.media + ", deeplinkId=" + this.deeplinkId + ", ctaText=" + this.ctaText + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpRawNfcDisabledDialog;", "", "title", "", "message", "settingsCta", "closeCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getSettingsCta", "getCloseCta", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MmdpRawNfcDisabledDialog {

            @Nullable
            private final String closeCta;

            @Nullable
            private final String message;

            @Nullable
            private final String settingsCta;

            @Nullable
            private final String title;

            public MmdpRawNfcDisabledDialog(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this.title = str;
                this.message = str2;
                this.settingsCta = str3;
                this.closeCta = str4;
            }

            public static /* synthetic */ MmdpRawNfcDisabledDialog copy$default(MmdpRawNfcDisabledDialog mmdpRawNfcDisabledDialog, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mmdpRawNfcDisabledDialog.title;
                }
                if ((i & 2) != 0) {
                    str2 = mmdpRawNfcDisabledDialog.message;
                }
                if ((i & 4) != 0) {
                    str3 = mmdpRawNfcDisabledDialog.settingsCta;
                }
                if ((i & 8) != 0) {
                    str4 = mmdpRawNfcDisabledDialog.closeCta;
                }
                return mmdpRawNfcDisabledDialog.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getSettingsCta() {
                return this.settingsCta;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCloseCta() {
                return this.closeCta;
            }

            @NotNull
            public final MmdpRawNfcDisabledDialog copy(@Nullable String title, @Nullable String message, @Nullable String settingsCta, @Nullable String closeCta) {
                return new MmdpRawNfcDisabledDialog(title, message, settingsCta, closeCta);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MmdpRawNfcDisabledDialog)) {
                    return false;
                }
                MmdpRawNfcDisabledDialog mmdpRawNfcDisabledDialog = (MmdpRawNfcDisabledDialog) other;
                return Intrinsics.areEqual(this.title, mmdpRawNfcDisabledDialog.title) && Intrinsics.areEqual(this.message, mmdpRawNfcDisabledDialog.message) && Intrinsics.areEqual(this.settingsCta, mmdpRawNfcDisabledDialog.settingsCta) && Intrinsics.areEqual(this.closeCta, mmdpRawNfcDisabledDialog.closeCta);
            }

            @Nullable
            public final String getCloseCta() {
                return this.closeCta;
            }

            @Nullable
            public final String getMessage() {
                return this.message;
            }

            @Nullable
            public final String getSettingsCta() {
                return this.settingsCta;
            }

            @Nullable
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.title;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.message;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.settingsCta;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.closeCta;
                return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MmdpRawNfcDisabledDialog(title=" + this.title + ", message=" + this.message + ", settingsCta=" + this.settingsCta + ", closeCta=" + this.closeCta + ")";
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentManagePassesScreen$MmdpCopy$MmdpViewGooglePassesCta;", "", "text", "", "accessibility", "linkUri", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAccessibility", "getLinkUri", "component1", "component2", "component3", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MmdpViewGooglePassesCta {

            @Nullable
            private final String accessibility;

            @Nullable
            private final String linkUri;

            @Nullable
            private final String text;

            public MmdpViewGooglePassesCta(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.text = str;
                this.accessibility = str2;
                this.linkUri = str3;
            }

            public static /* synthetic */ MmdpViewGooglePassesCta copy$default(MmdpViewGooglePassesCta mmdpViewGooglePassesCta, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = mmdpViewGooglePassesCta.text;
                }
                if ((i & 2) != 0) {
                    str2 = mmdpViewGooglePassesCta.accessibility;
                }
                if ((i & 4) != 0) {
                    str3 = mmdpViewGooglePassesCta.linkUri;
                }
                return mmdpViewGooglePassesCta.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAccessibility() {
                return this.accessibility;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLinkUri() {
                return this.linkUri;
            }

            @NotNull
            public final MmdpViewGooglePassesCta copy(@Nullable String text, @Nullable String accessibility, @Nullable String linkUri) {
                return new MmdpViewGooglePassesCta(text, accessibility, linkUri);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MmdpViewGooglePassesCta)) {
                    return false;
                }
                MmdpViewGooglePassesCta mmdpViewGooglePassesCta = (MmdpViewGooglePassesCta) other;
                return Intrinsics.areEqual(this.text, mmdpViewGooglePassesCta.text) && Intrinsics.areEqual(this.accessibility, mmdpViewGooglePassesCta.accessibility) && Intrinsics.areEqual(this.linkUri, mmdpViewGooglePassesCta.linkUri);
            }

            @Nullable
            public final String getAccessibility() {
                return this.accessibility;
            }

            @Nullable
            public final String getLinkUri() {
                return this.linkUri;
            }

            @Nullable
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                String str = this.text;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.accessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.linkUri;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "MmdpViewGooglePassesCta(text=" + this.text + ", accessibility=" + this.accessibility + ", linkUri=" + this.linkUri + ")";
            }
        }

        public MmdpCopy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable MmdpRawLearMoreCard mmdpRawLearMoreCard, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable MmdpViewGooglePassesCta mmdpViewGooglePassesCta, @Nullable MmdpRawNfcDisabledDialog mmdpRawNfcDisabledDialog) {
            this.title = str;
            this.titleAccessibility = str2;
            this.passesHeaderTitle = str3;
            this.passesHeaderTitleAccessibility = str4;
            this.learnMoreBanner = mmdpRawLearMoreCard;
            this.addPassesToolbarButtonAccessibility = str5;
            this.loadingTitle = str6;
            this.loadingTitleAccessibility = str7;
            this.noPassesTitle = str8;
            this.noPassesTitleAccessibility = str9;
            this.noPassesMessage = str10;
            this.noPassesMessageAccessibility = str11;
            this.viewGooglePassesCTA = mmdpViewGooglePassesCta;
            this.nfcDisabledDialog = mmdpRawNfcDisabledDialog;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getNoPassesTitleAccessibility() {
            return this.noPassesTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getNoPassesMessage() {
            return this.noPassesMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getNoPassesMessageAccessibility() {
            return this.noPassesMessageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final MmdpViewGooglePassesCta getViewGooglePassesCTA() {
            return this.viewGooglePassesCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final MmdpRawNfcDisabledDialog getNfcDisabledDialog() {
            return this.nfcDisabledDialog;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPassesHeaderTitle() {
            return this.passesHeaderTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPassesHeaderTitleAccessibility() {
            return this.passesHeaderTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MmdpRawLearMoreCard getLearnMoreBanner() {
            return this.learnMoreBanner;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAddPassesToolbarButtonAccessibility() {
            return this.addPassesToolbarButtonAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLoadingTitle() {
            return this.loadingTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getLoadingTitleAccessibility() {
            return this.loadingTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getNoPassesTitle() {
            return this.noPassesTitle;
        }

        @NotNull
        public final MmdpCopy copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String passesHeaderTitle, @Nullable String passesHeaderTitleAccessibility, @Nullable MmdpRawLearMoreCard learnMoreBanner, @Nullable String addPassesToolbarButtonAccessibility, @Nullable String loadingTitle, @Nullable String loadingTitleAccessibility, @Nullable String noPassesTitle, @Nullable String noPassesTitleAccessibility, @Nullable String noPassesMessage, @Nullable String noPassesMessageAccessibility, @Nullable MmdpViewGooglePassesCta viewGooglePassesCTA, @Nullable MmdpRawNfcDisabledDialog nfcDisabledDialog) {
            return new MmdpCopy(title, titleAccessibility, passesHeaderTitle, passesHeaderTitleAccessibility, learnMoreBanner, addPassesToolbarButtonAccessibility, loadingTitle, loadingTitleAccessibility, noPassesTitle, noPassesTitleAccessibility, noPassesMessage, noPassesMessageAccessibility, viewGooglePassesCTA, nfcDisabledDialog);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpCopy)) {
                return false;
            }
            MmdpCopy mmdpCopy = (MmdpCopy) other;
            return Intrinsics.areEqual(this.title, mmdpCopy.title) && Intrinsics.areEqual(this.titleAccessibility, mmdpCopy.titleAccessibility) && Intrinsics.areEqual(this.passesHeaderTitle, mmdpCopy.passesHeaderTitle) && Intrinsics.areEqual(this.passesHeaderTitleAccessibility, mmdpCopy.passesHeaderTitleAccessibility) && Intrinsics.areEqual(this.learnMoreBanner, mmdpCopy.learnMoreBanner) && Intrinsics.areEqual(this.addPassesToolbarButtonAccessibility, mmdpCopy.addPassesToolbarButtonAccessibility) && Intrinsics.areEqual(this.loadingTitle, mmdpCopy.loadingTitle) && Intrinsics.areEqual(this.loadingTitleAccessibility, mmdpCopy.loadingTitleAccessibility) && Intrinsics.areEqual(this.noPassesTitle, mmdpCopy.noPassesTitle) && Intrinsics.areEqual(this.noPassesTitleAccessibility, mmdpCopy.noPassesTitleAccessibility) && Intrinsics.areEqual(this.noPassesMessage, mmdpCopy.noPassesMessage) && Intrinsics.areEqual(this.noPassesMessageAccessibility, mmdpCopy.noPassesMessageAccessibility) && Intrinsics.areEqual(this.viewGooglePassesCTA, mmdpCopy.viewGooglePassesCTA) && Intrinsics.areEqual(this.nfcDisabledDialog, mmdpCopy.nfcDisabledDialog);
        }

        @Nullable
        public final String getAddPassesToolbarButtonAccessibility() {
            return this.addPassesToolbarButtonAccessibility;
        }

        @Nullable
        public final MmdpRawLearMoreCard getLearnMoreBanner() {
            return this.learnMoreBanner;
        }

        @Nullable
        public final String getLoadingTitle() {
            return this.loadingTitle;
        }

        @Nullable
        public final String getLoadingTitleAccessibility() {
            return this.loadingTitleAccessibility;
        }

        @Nullable
        public final MmdpRawNfcDisabledDialog getNfcDisabledDialog() {
            return this.nfcDisabledDialog;
        }

        @Nullable
        public final String getNoPassesMessage() {
            return this.noPassesMessage;
        }

        @Nullable
        public final String getNoPassesMessageAccessibility() {
            return this.noPassesMessageAccessibility;
        }

        @Nullable
        public final String getNoPassesTitle() {
            return this.noPassesTitle;
        }

        @Nullable
        public final String getNoPassesTitleAccessibility() {
            return this.noPassesTitleAccessibility;
        }

        @Nullable
        public final String getPassesHeaderTitle() {
            return this.passesHeaderTitle;
        }

        @Nullable
        public final String getPassesHeaderTitleAccessibility() {
            return this.passesHeaderTitleAccessibility;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        public final MmdpViewGooglePassesCta getViewGooglePassesCTA() {
            return this.viewGooglePassesCTA;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.passesHeaderTitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.passesHeaderTitleAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            MmdpRawLearMoreCard mmdpRawLearMoreCard = this.learnMoreBanner;
            int iHashCode5 = (iHashCode4 + (mmdpRawLearMoreCard == null ? 0 : mmdpRawLearMoreCard.hashCode())) * 31;
            String str5 = this.addPassesToolbarButtonAccessibility;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.loadingTitle;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.loadingTitleAccessibility;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.noPassesTitle;
            int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.noPassesTitleAccessibility;
            int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.noPassesMessage;
            int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.noPassesMessageAccessibility;
            int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
            MmdpViewGooglePassesCta mmdpViewGooglePassesCta = this.viewGooglePassesCTA;
            int iHashCode13 = (iHashCode12 + (mmdpViewGooglePassesCta == null ? 0 : mmdpViewGooglePassesCta.hashCode())) * 31;
            MmdpRawNfcDisabledDialog mmdpRawNfcDisabledDialog = this.nfcDisabledDialog;
            return iHashCode13 + (mmdpRawNfcDisabledDialog != null ? mmdpRawNfcDisabledDialog.hashCode() : 0);
        }

        @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
        @NotNull
        public MmdpDocumentValidation.ValidationResult isValid() {
            String str = this.noPassesTitle;
            if (str == null || str.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("noPassesTitle");
            }
            String str2 = this.noPassesMessage;
            return (str2 == null || str2.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("noPassesMessage") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "MmdpCopy(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", passesHeaderTitle=" + this.passesHeaderTitle + ", passesHeaderTitleAccessibility=" + this.passesHeaderTitleAccessibility + ", learnMoreBanner=" + this.learnMoreBanner + ", addPassesToolbarButtonAccessibility=" + this.addPassesToolbarButtonAccessibility + ", loadingTitle=" + this.loadingTitle + ", loadingTitleAccessibility=" + this.loadingTitleAccessibility + ", noPassesTitle=" + this.noPassesTitle + ", noPassesTitleAccessibility=" + this.noPassesTitleAccessibility + ", noPassesMessage=" + this.noPassesMessage + ", noPassesMessageAccessibility=" + this.noPassesMessageAccessibility + ", viewGooglePassesCTA=" + this.viewGooglePassesCTA + ", nfcDisabledDialog=" + this.nfcDisabledDialog + ")";
        }
    }

    public MmdpDocumentManagePassesScreen(@Nullable MmdpCopy mmdpCopy) {
        this.mmdpCopy = mmdpCopy;
    }

    public static /* synthetic */ MmdpDocumentManagePassesScreen copy$default(MmdpDocumentManagePassesScreen mmdpDocumentManagePassesScreen, MmdpCopy mmdpCopy, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpCopy = mmdpDocumentManagePassesScreen.mmdpCopy;
        }
        return mmdpDocumentManagePassesScreen.copy(mmdpCopy);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    @NotNull
    public final MmdpDocumentManagePassesScreen copy(@Nullable MmdpCopy mmdpCopy) {
        return new MmdpDocumentManagePassesScreen(mmdpCopy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MmdpDocumentManagePassesScreen) && Intrinsics.areEqual(this.mmdpCopy, ((MmdpDocumentManagePassesScreen) other).mmdpCopy);
    }

    @Nullable
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    public int hashCode() {
        MmdpCopy mmdpCopy = this.mmdpCopy;
        if (mmdpCopy == null) {
            return 0;
        }
        return mmdpCopy.hashCode();
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        MmdpDocumentValidation.ValidationResult validationResultIsValid;
        MmdpCopy mmdpCopy = this.mmdpCopy;
        return (mmdpCopy == null || (validationResultIsValid = mmdpCopy.isValid()) == null) ? new MmdpDocumentValidation.ValidationResult.Failed("mmdpCopy") : validationResultIsValid;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentManagePassesScreen(mmdpCopy=" + this.mmdpCopy + ")";
    }
}
