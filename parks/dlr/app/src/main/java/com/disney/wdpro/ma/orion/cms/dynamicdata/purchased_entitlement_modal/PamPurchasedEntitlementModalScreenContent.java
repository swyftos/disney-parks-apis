package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000 ;2\u00020\u0001:\u0005789:;B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003Jw\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u000206HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006<"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent;", "", "modify", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;", "purchaseAnother", "audioTales", "photoPassLenses", "showParty", "showExperience", "changeDatePark", "redeem", "photoPassPhotos", "preArrivalCommonContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PreArrivalProductTitleData;", "premierCommonContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PremierCommonProductTitleData;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PreArrivalProductTitleData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PremierCommonProductTitleData;)V", "getModify", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;", "getPurchaseAnother", "getAudioTales", "getPhotoPassLenses", "getShowParty", "getShowExperience", "getChangeDatePark", "getRedeem", "getPhotoPassPhotos", "getPreArrivalCommonContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PreArrivalProductTitleData;", "getPremierCommonContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PremierCommonProductTitleData;", "insertProductNameCopyText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productContent", "title", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PreArrivalProductTitleData", "PremierCommonProductTitleData", "HeadingContentData", "PamPurchasedEntitlementModalOption", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamPurchasedEntitlementModalScreenContent {

    @NotNull
    private static final String PARK_NAME = "{productName}";

    @NotNull
    private final PamPurchasedEntitlementModalOption audioTales;

    @NotNull
    private final PamPurchasedEntitlementModalOption changeDatePark;

    @NotNull
    private final PamPurchasedEntitlementModalOption modify;

    @NotNull
    private final PamPurchasedEntitlementModalOption photoPassLenses;

    @NotNull
    private final PamPurchasedEntitlementModalOption photoPassPhotos;

    @NotNull
    private final PreArrivalProductTitleData preArrivalCommonContent;

    @NotNull
    private final PremierCommonProductTitleData premierCommonContent;

    @NotNull
    private final PamPurchasedEntitlementModalOption purchaseAnother;

    @NotNull
    private final PamPurchasedEntitlementModalOption redeem;

    @NotNull
    private final PamPurchasedEntitlementModalOption showExperience;

    @NotNull
    private final PamPurchasedEntitlementModalOption showParty;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$HeadingContentData;", "", "backgroundColor", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getBackgroundColor", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HeadingContentData {

        @NotNull
        private final String backgroundColor;

        @NotNull
        private final TextWithAccessibility title;

        public HeadingContentData(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(str, "backgroundColor");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            this.backgroundColor = str;
            this.title = textWithAccessibility;
        }

        public static /* synthetic */ HeadingContentData copy$default(HeadingContentData headingContentData, String str, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                str = headingContentData.backgroundColor;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = headingContentData.title;
            }
            return headingContentData.copy(str, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final HeadingContentData copy(@NotNull String backgroundColor, @NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
            Intrinsics.checkNotNullParameter(title, "title");
            return new HeadingContentData(backgroundColor, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeadingContentData)) {
                return false;
            }
            HeadingContentData headingContentData = (HeadingContentData) other;
            return Intrinsics.areEqual(this.backgroundColor, headingContentData.backgroundColor) && Intrinsics.areEqual(this.title, headingContentData.title);
        }

        @NotNull
        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.backgroundColor.hashCode() * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeadingContentData(backgroundColor=" + this.backgroundColor + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PamPurchasedEntitlementModalOption;", "", "optionText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "deepLink", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getOptionText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedEntitlementModalOption {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final String deepLink;

        @NotNull
        private final TextWithAccessibility optionText;

        public PamPurchasedEntitlementModalOption(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "optionText");
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(str, "deepLink");
            this.optionText = textWithAccessibility;
            this.asset = mAAssetType;
            this.deepLink = str;
        }

        public static /* synthetic */ PamPurchasedEntitlementModalOption copy$default(PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = pamPurchasedEntitlementModalOption.optionText;
            }
            if ((i & 2) != 0) {
                mAAssetType = pamPurchasedEntitlementModalOption.asset;
            }
            if ((i & 4) != 0) {
                str = pamPurchasedEntitlementModalOption.deepLink;
            }
            return pamPurchasedEntitlementModalOption.copy(textWithAccessibility, mAAssetType, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getOptionText() {
            return this.optionText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final PamPurchasedEntitlementModalOption copy(@NotNull TextWithAccessibility optionText, @NotNull MAAssetType asset, @NotNull String deepLink) {
            Intrinsics.checkNotNullParameter(optionText, "optionText");
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            return new PamPurchasedEntitlementModalOption(optionText, asset, deepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedEntitlementModalOption)) {
                return false;
            }
            PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption = (PamPurchasedEntitlementModalOption) other;
            return Intrinsics.areEqual(this.optionText, pamPurchasedEntitlementModalOption.optionText) && Intrinsics.areEqual(this.asset, pamPurchasedEntitlementModalOption.asset) && Intrinsics.areEqual(this.deepLink, pamPurchasedEntitlementModalOption.deepLink);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final String getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final TextWithAccessibility getOptionText() {
            return this.optionText;
        }

        public int hashCode() {
            return (((this.optionText.hashCode() * 31) + this.asset.hashCode()) * 31) + this.deepLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "PamPurchasedEntitlementModalOption(optionText=" + this.optionText + ", asset=" + this.asset + ", deepLink=" + this.deepLink + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PreArrivalProductTitleData;", "", "multiPass", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$HeadingContentData;", "singlePass", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$HeadingContentData;)V", "getMultiPass", "()Ljava/util/Map;", "getSinglePass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$HeadingContentData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PreArrivalProductTitleData {

        @NotNull
        private final Map<String, HeadingContentData> multiPass;

        @NotNull
        private final HeadingContentData singlePass;

        public PreArrivalProductTitleData(@NotNull Map<String, HeadingContentData> map, @NotNull HeadingContentData headingContentData) {
            Intrinsics.checkNotNullParameter(map, "multiPass");
            Intrinsics.checkNotNullParameter(headingContentData, "singlePass");
            this.multiPass = map;
            this.singlePass = headingContentData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PreArrivalProductTitleData copy$default(PreArrivalProductTitleData preArrivalProductTitleData, Map map, HeadingContentData headingContentData, int i, Object obj) {
            if ((i & 1) != 0) {
                map = preArrivalProductTitleData.multiPass;
            }
            if ((i & 2) != 0) {
                headingContentData = preArrivalProductTitleData.singlePass;
            }
            return preArrivalProductTitleData.copy(map, headingContentData);
        }

        @NotNull
        public final Map<String, HeadingContentData> component1() {
            return this.multiPass;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final HeadingContentData getSinglePass() {
            return this.singlePass;
        }

        @NotNull
        public final PreArrivalProductTitleData copy(@NotNull Map<String, HeadingContentData> multiPass, @NotNull HeadingContentData singlePass) {
            Intrinsics.checkNotNullParameter(multiPass, "multiPass");
            Intrinsics.checkNotNullParameter(singlePass, "singlePass");
            return new PreArrivalProductTitleData(multiPass, singlePass);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreArrivalProductTitleData)) {
                return false;
            }
            PreArrivalProductTitleData preArrivalProductTitleData = (PreArrivalProductTitleData) other;
            return Intrinsics.areEqual(this.multiPass, preArrivalProductTitleData.multiPass) && Intrinsics.areEqual(this.singlePass, preArrivalProductTitleData.singlePass);
        }

        @NotNull
        public final Map<String, HeadingContentData> getMultiPass() {
            return this.multiPass;
        }

        @NotNull
        public final HeadingContentData getSinglePass() {
            return this.singlePass;
        }

        public int hashCode() {
            return (this.multiPass.hashCode() * 31) + this.singlePass.hashCode();
        }

        @NotNull
        public String toString() {
            return "PreArrivalProductTitleData(multiPass=" + this.multiPass + ", singlePass=" + this.singlePass + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/PamPurchasedEntitlementModalScreenContent$PremierCommonProductTitleData;", "", "animalKingdom", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "epcot", "hollywoodStudios", "magicKingdom", "multiPass", "singlePass", "lightningLane", "premier", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAnimalKingdom", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getEpcot", "getHollywoodStudios", "getMagicKingdom", "getMultiPass", "getSinglePass", "getLightningLane", "getPremier", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PremierCommonProductTitleData {

        @NotNull
        private final TextWithAccessibility animalKingdom;

        @NotNull
        private final TextWithAccessibility epcot;

        @NotNull
        private final TextWithAccessibility hollywoodStudios;

        @NotNull
        private final TextWithAccessibility lightningLane;

        @NotNull
        private final TextWithAccessibility magicKingdom;

        @NotNull
        private final TextWithAccessibility multiPass;

        @NotNull
        private final TextWithAccessibility premier;

        @NotNull
        private final TextWithAccessibility singlePass;

        public PremierCommonProductTitleData(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "animalKingdom");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "epcot");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "hollywoodStudios");
            Intrinsics.checkNotNullParameter(textWithAccessibility4, "magicKingdom");
            Intrinsics.checkNotNullParameter(textWithAccessibility5, "multiPass");
            Intrinsics.checkNotNullParameter(textWithAccessibility6, "singlePass");
            Intrinsics.checkNotNullParameter(textWithAccessibility7, "lightningLane");
            Intrinsics.checkNotNullParameter(textWithAccessibility8, "premier");
            this.animalKingdom = textWithAccessibility;
            this.epcot = textWithAccessibility2;
            this.hollywoodStudios = textWithAccessibility3;
            this.magicKingdom = textWithAccessibility4;
            this.multiPass = textWithAccessibility5;
            this.singlePass = textWithAccessibility6;
            this.lightningLane = textWithAccessibility7;
            this.premier = textWithAccessibility8;
        }

        public static /* synthetic */ PremierCommonProductTitleData copy$default(PremierCommonProductTitleData premierCommonProductTitleData, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = premierCommonProductTitleData.animalKingdom;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = premierCommonProductTitleData.epcot;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = premierCommonProductTitleData.hollywoodStudios;
            }
            if ((i & 8) != 0) {
                textWithAccessibility4 = premierCommonProductTitleData.magicKingdom;
            }
            if ((i & 16) != 0) {
                textWithAccessibility5 = premierCommonProductTitleData.multiPass;
            }
            if ((i & 32) != 0) {
                textWithAccessibility6 = premierCommonProductTitleData.singlePass;
            }
            if ((i & 64) != 0) {
                textWithAccessibility7 = premierCommonProductTitleData.lightningLane;
            }
            if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                textWithAccessibility8 = premierCommonProductTitleData.premier;
            }
            TextWithAccessibility textWithAccessibility9 = textWithAccessibility7;
            TextWithAccessibility textWithAccessibility10 = textWithAccessibility8;
            TextWithAccessibility textWithAccessibility11 = textWithAccessibility5;
            TextWithAccessibility textWithAccessibility12 = textWithAccessibility6;
            return premierCommonProductTitleData.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility11, textWithAccessibility12, textWithAccessibility9, textWithAccessibility10);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getAnimalKingdom() {
            return this.animalKingdom;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getEpcot() {
            return this.epcot;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getHollywoodStudios() {
            return this.hollywoodStudios;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getMagicKingdom() {
            return this.magicKingdom;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getMultiPass() {
            return this.multiPass;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getSinglePass() {
            return this.singlePass;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final TextWithAccessibility getLightningLane() {
            return this.lightningLane;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final TextWithAccessibility getPremier() {
            return this.premier;
        }

        @NotNull
        public final PremierCommonProductTitleData copy(@NotNull TextWithAccessibility animalKingdom, @NotNull TextWithAccessibility epcot, @NotNull TextWithAccessibility hollywoodStudios, @NotNull TextWithAccessibility magicKingdom, @NotNull TextWithAccessibility multiPass, @NotNull TextWithAccessibility singlePass, @NotNull TextWithAccessibility lightningLane, @NotNull TextWithAccessibility premier) {
            Intrinsics.checkNotNullParameter(animalKingdom, "animalKingdom");
            Intrinsics.checkNotNullParameter(epcot, "epcot");
            Intrinsics.checkNotNullParameter(hollywoodStudios, "hollywoodStudios");
            Intrinsics.checkNotNullParameter(magicKingdom, "magicKingdom");
            Intrinsics.checkNotNullParameter(multiPass, "multiPass");
            Intrinsics.checkNotNullParameter(singlePass, "singlePass");
            Intrinsics.checkNotNullParameter(lightningLane, "lightningLane");
            Intrinsics.checkNotNullParameter(premier, "premier");
            return new PremierCommonProductTitleData(animalKingdom, epcot, hollywoodStudios, magicKingdom, multiPass, singlePass, lightningLane, premier);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierCommonProductTitleData)) {
                return false;
            }
            PremierCommonProductTitleData premierCommonProductTitleData = (PremierCommonProductTitleData) other;
            return Intrinsics.areEqual(this.animalKingdom, premierCommonProductTitleData.animalKingdom) && Intrinsics.areEqual(this.epcot, premierCommonProductTitleData.epcot) && Intrinsics.areEqual(this.hollywoodStudios, premierCommonProductTitleData.hollywoodStudios) && Intrinsics.areEqual(this.magicKingdom, premierCommonProductTitleData.magicKingdom) && Intrinsics.areEqual(this.multiPass, premierCommonProductTitleData.multiPass) && Intrinsics.areEqual(this.singlePass, premierCommonProductTitleData.singlePass) && Intrinsics.areEqual(this.lightningLane, premierCommonProductTitleData.lightningLane) && Intrinsics.areEqual(this.premier, premierCommonProductTitleData.premier);
        }

        @NotNull
        public final TextWithAccessibility getAnimalKingdom() {
            return this.animalKingdom;
        }

        @NotNull
        public final TextWithAccessibility getEpcot() {
            return this.epcot;
        }

        @NotNull
        public final TextWithAccessibility getHollywoodStudios() {
            return this.hollywoodStudios;
        }

        @NotNull
        public final TextWithAccessibility getLightningLane() {
            return this.lightningLane;
        }

        @NotNull
        public final TextWithAccessibility getMagicKingdom() {
            return this.magicKingdom;
        }

        @NotNull
        public final TextWithAccessibility getMultiPass() {
            return this.multiPass;
        }

        @NotNull
        public final TextWithAccessibility getPremier() {
            return this.premier;
        }

        @NotNull
        public final TextWithAccessibility getSinglePass() {
            return this.singlePass;
        }

        public int hashCode() {
            return (((((((((((((this.animalKingdom.hashCode() * 31) + this.epcot.hashCode()) * 31) + this.hollywoodStudios.hashCode()) * 31) + this.magicKingdom.hashCode()) * 31) + this.multiPass.hashCode()) * 31) + this.singlePass.hashCode()) * 31) + this.lightningLane.hashCode()) * 31) + this.premier.hashCode();
        }

        @NotNull
        public String toString() {
            return "PremierCommonProductTitleData(animalKingdom=" + this.animalKingdom + ", epcot=" + this.epcot + ", hollywoodStudios=" + this.hollywoodStudios + ", magicKingdom=" + this.magicKingdom + ", multiPass=" + this.multiPass + ", singlePass=" + this.singlePass + ", lightningLane=" + this.lightningLane + ", premier=" + this.premier + ")";
        }
    }

    public PamPurchasedEntitlementModalScreenContent(@NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption2, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption3, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption4, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption5, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption6, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption7, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption8, @NotNull PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption9, @NotNull PreArrivalProductTitleData preArrivalProductTitleData, @NotNull PremierCommonProductTitleData premierCommonProductTitleData) {
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption, "modify");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption2, "purchaseAnother");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption3, "audioTales");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption4, "photoPassLenses");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption5, "showParty");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption6, "showExperience");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption7, "changeDatePark");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption8, "redeem");
        Intrinsics.checkNotNullParameter(pamPurchasedEntitlementModalOption9, "photoPassPhotos");
        Intrinsics.checkNotNullParameter(preArrivalProductTitleData, "preArrivalCommonContent");
        Intrinsics.checkNotNullParameter(premierCommonProductTitleData, "premierCommonContent");
        this.modify = pamPurchasedEntitlementModalOption;
        this.purchaseAnother = pamPurchasedEntitlementModalOption2;
        this.audioTales = pamPurchasedEntitlementModalOption3;
        this.photoPassLenses = pamPurchasedEntitlementModalOption4;
        this.showParty = pamPurchasedEntitlementModalOption5;
        this.showExperience = pamPurchasedEntitlementModalOption6;
        this.changeDatePark = pamPurchasedEntitlementModalOption7;
        this.redeem = pamPurchasedEntitlementModalOption8;
        this.photoPassPhotos = pamPurchasedEntitlementModalOption9;
        this.preArrivalCommonContent = preArrivalProductTitleData;
        this.premierCommonContent = premierCommonProductTitleData;
    }

    public static /* synthetic */ PamPurchasedEntitlementModalScreenContent copy$default(PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption2, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption3, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption4, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption5, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption6, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption7, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption8, PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption9, PreArrivalProductTitleData preArrivalProductTitleData, PremierCommonProductTitleData premierCommonProductTitleData, int i, Object obj) {
        if ((i & 1) != 0) {
            pamPurchasedEntitlementModalOption = pamPurchasedEntitlementModalScreenContent.modify;
        }
        if ((i & 2) != 0) {
            pamPurchasedEntitlementModalOption2 = pamPurchasedEntitlementModalScreenContent.purchaseAnother;
        }
        if ((i & 4) != 0) {
            pamPurchasedEntitlementModalOption3 = pamPurchasedEntitlementModalScreenContent.audioTales;
        }
        if ((i & 8) != 0) {
            pamPurchasedEntitlementModalOption4 = pamPurchasedEntitlementModalScreenContent.photoPassLenses;
        }
        if ((i & 16) != 0) {
            pamPurchasedEntitlementModalOption5 = pamPurchasedEntitlementModalScreenContent.showParty;
        }
        if ((i & 32) != 0) {
            pamPurchasedEntitlementModalOption6 = pamPurchasedEntitlementModalScreenContent.showExperience;
        }
        if ((i & 64) != 0) {
            pamPurchasedEntitlementModalOption7 = pamPurchasedEntitlementModalScreenContent.changeDatePark;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            pamPurchasedEntitlementModalOption8 = pamPurchasedEntitlementModalScreenContent.redeem;
        }
        if ((i & 256) != 0) {
            pamPurchasedEntitlementModalOption9 = pamPurchasedEntitlementModalScreenContent.photoPassPhotos;
        }
        if ((i & 512) != 0) {
            preArrivalProductTitleData = pamPurchasedEntitlementModalScreenContent.preArrivalCommonContent;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            premierCommonProductTitleData = pamPurchasedEntitlementModalScreenContent.premierCommonContent;
        }
        PreArrivalProductTitleData preArrivalProductTitleData2 = preArrivalProductTitleData;
        PremierCommonProductTitleData premierCommonProductTitleData2 = premierCommonProductTitleData;
        PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption10 = pamPurchasedEntitlementModalOption8;
        PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption11 = pamPurchasedEntitlementModalOption9;
        PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption12 = pamPurchasedEntitlementModalOption6;
        PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption13 = pamPurchasedEntitlementModalOption7;
        PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption14 = pamPurchasedEntitlementModalOption5;
        PamPurchasedEntitlementModalOption pamPurchasedEntitlementModalOption15 = pamPurchasedEntitlementModalOption3;
        return pamPurchasedEntitlementModalScreenContent.copy(pamPurchasedEntitlementModalOption, pamPurchasedEntitlementModalOption2, pamPurchasedEntitlementModalOption15, pamPurchasedEntitlementModalOption4, pamPurchasedEntitlementModalOption14, pamPurchasedEntitlementModalOption12, pamPurchasedEntitlementModalOption13, pamPurchasedEntitlementModalOption10, pamPurchasedEntitlementModalOption11, preArrivalProductTitleData2, premierCommonProductTitleData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PamPurchasedEntitlementModalOption getModify() {
        return this.modify;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PreArrivalProductTitleData getPreArrivalCommonContent() {
        return this.preArrivalCommonContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PremierCommonProductTitleData getPremierCommonContent() {
        return this.premierCommonContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PamPurchasedEntitlementModalOption getPurchaseAnother() {
        return this.purchaseAnother;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PamPurchasedEntitlementModalOption getAudioTales() {
        return this.audioTales;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PamPurchasedEntitlementModalOption getPhotoPassLenses() {
        return this.photoPassLenses;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PamPurchasedEntitlementModalOption getShowParty() {
        return this.showParty;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PamPurchasedEntitlementModalOption getShowExperience() {
        return this.showExperience;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PamPurchasedEntitlementModalOption getChangeDatePark() {
        return this.changeDatePark;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PamPurchasedEntitlementModalOption getRedeem() {
        return this.redeem;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PamPurchasedEntitlementModalOption getPhotoPassPhotos() {
        return this.photoPassPhotos;
    }

    @NotNull
    public final PamPurchasedEntitlementModalScreenContent copy(@NotNull PamPurchasedEntitlementModalOption modify, @NotNull PamPurchasedEntitlementModalOption purchaseAnother, @NotNull PamPurchasedEntitlementModalOption audioTales, @NotNull PamPurchasedEntitlementModalOption photoPassLenses, @NotNull PamPurchasedEntitlementModalOption showParty, @NotNull PamPurchasedEntitlementModalOption showExperience, @NotNull PamPurchasedEntitlementModalOption changeDatePark, @NotNull PamPurchasedEntitlementModalOption redeem, @NotNull PamPurchasedEntitlementModalOption photoPassPhotos, @NotNull PreArrivalProductTitleData preArrivalCommonContent, @NotNull PremierCommonProductTitleData premierCommonContent) {
        Intrinsics.checkNotNullParameter(modify, "modify");
        Intrinsics.checkNotNullParameter(purchaseAnother, "purchaseAnother");
        Intrinsics.checkNotNullParameter(audioTales, "audioTales");
        Intrinsics.checkNotNullParameter(photoPassLenses, "photoPassLenses");
        Intrinsics.checkNotNullParameter(showParty, "showParty");
        Intrinsics.checkNotNullParameter(showExperience, "showExperience");
        Intrinsics.checkNotNullParameter(changeDatePark, "changeDatePark");
        Intrinsics.checkNotNullParameter(redeem, "redeem");
        Intrinsics.checkNotNullParameter(photoPassPhotos, "photoPassPhotos");
        Intrinsics.checkNotNullParameter(preArrivalCommonContent, "preArrivalCommonContent");
        Intrinsics.checkNotNullParameter(premierCommonContent, "premierCommonContent");
        return new PamPurchasedEntitlementModalScreenContent(modify, purchaseAnother, audioTales, photoPassLenses, showParty, showExperience, changeDatePark, redeem, photoPassPhotos, preArrivalCommonContent, premierCommonContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamPurchasedEntitlementModalScreenContent)) {
            return false;
        }
        PamPurchasedEntitlementModalScreenContent pamPurchasedEntitlementModalScreenContent = (PamPurchasedEntitlementModalScreenContent) other;
        return Intrinsics.areEqual(this.modify, pamPurchasedEntitlementModalScreenContent.modify) && Intrinsics.areEqual(this.purchaseAnother, pamPurchasedEntitlementModalScreenContent.purchaseAnother) && Intrinsics.areEqual(this.audioTales, pamPurchasedEntitlementModalScreenContent.audioTales) && Intrinsics.areEqual(this.photoPassLenses, pamPurchasedEntitlementModalScreenContent.photoPassLenses) && Intrinsics.areEqual(this.showParty, pamPurchasedEntitlementModalScreenContent.showParty) && Intrinsics.areEqual(this.showExperience, pamPurchasedEntitlementModalScreenContent.showExperience) && Intrinsics.areEqual(this.changeDatePark, pamPurchasedEntitlementModalScreenContent.changeDatePark) && Intrinsics.areEqual(this.redeem, pamPurchasedEntitlementModalScreenContent.redeem) && Intrinsics.areEqual(this.photoPassPhotos, pamPurchasedEntitlementModalScreenContent.photoPassPhotos) && Intrinsics.areEqual(this.preArrivalCommonContent, pamPurchasedEntitlementModalScreenContent.preArrivalCommonContent) && Intrinsics.areEqual(this.premierCommonContent, pamPurchasedEntitlementModalScreenContent.premierCommonContent);
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getAudioTales() {
        return this.audioTales;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getChangeDatePark() {
        return this.changeDatePark;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getModify() {
        return this.modify;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getPhotoPassLenses() {
        return this.photoPassLenses;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getPhotoPassPhotos() {
        return this.photoPassPhotos;
    }

    @NotNull
    public final PreArrivalProductTitleData getPreArrivalCommonContent() {
        return this.preArrivalCommonContent;
    }

    @NotNull
    public final PremierCommonProductTitleData getPremierCommonContent() {
        return this.premierCommonContent;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getPurchaseAnother() {
        return this.purchaseAnother;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getRedeem() {
        return this.redeem;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getShowExperience() {
        return this.showExperience;
    }

    @NotNull
    public final PamPurchasedEntitlementModalOption getShowParty() {
        return this.showParty;
    }

    public int hashCode() {
        return (((((((((((((((((((this.modify.hashCode() * 31) + this.purchaseAnother.hashCode()) * 31) + this.audioTales.hashCode()) * 31) + this.photoPassLenses.hashCode()) * 31) + this.showParty.hashCode()) * 31) + this.showExperience.hashCode()) * 31) + this.changeDatePark.hashCode()) * 31) + this.redeem.hashCode()) * 31) + this.photoPassPhotos.hashCode()) * 31) + this.preArrivalCommonContent.hashCode()) * 31) + this.premierCommonContent.hashCode();
    }

    @NotNull
    public final TextWithAccessibility insertProductNameCopyText(@NotNull TextWithAccessibility productContent, @NotNull TextWithAccessibility title) {
        Intrinsics.checkNotNullParameter(productContent, "productContent");
        Intrinsics.checkNotNullParameter(title, "title");
        return new TextWithAccessibility(StringsKt.replace$default(title.getText(), PARK_NAME, productContent.getText(), false, 4, (Object) null), StringsKt.replace$default(title.getAccessibilityText(), PARK_NAME, productContent.getAccessibilityText(), false, 4, (Object) null));
    }

    @NotNull
    public String toString() {
        return "PamPurchasedEntitlementModalScreenContent(modify=" + this.modify + ", purchaseAnother=" + this.purchaseAnother + ", audioTales=" + this.audioTales + ", photoPassLenses=" + this.photoPassLenses + ", showParty=" + this.showParty + ", showExperience=" + this.showExperience + ", changeDatePark=" + this.changeDatePark + ", redeem=" + this.redeem + ", photoPassPhotos=" + this.photoPassPhotos + ", preArrivalCommonContent=" + this.preArrivalCommonContent + ", premierCommonContent=" + this.premierCommonContent + ")";
    }
}
