package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0005\u001a\u001b\u001c\u001d\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent;", "", "preArrivalCommonContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PreArrivalProductTitleData;", "premierCommonContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PremierCommonProductTitleData;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PreArrivalProductTitleData;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PremierCommonProductTitleData;)V", "getPreArrivalCommonContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PreArrivalProductTitleData;", "getPremierCommonContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PremierCommonProductTitleData;", "insertProductNameCopyText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productContent", MessageBundle.TITLE_ENTRY, "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PreArrivalProductTitleData", "PremierCommonProductTitleData", "HeadingContentData", "PamPurchasedPartyModalOption", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamPurchasedPartyModalScreenContent {

    @NotNull
    private static final String PARK_NAME = "{productName}";

    @NotNull
    private final PreArrivalProductTitleData preArrivalCommonContent;

    @NotNull
    private final PremierCommonProductTitleData premierCommonContent;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$HeadingContentData;", "", "backgroundColor", "", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getBackgroundColor", "()Ljava/lang/String;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HeadingContentData {

        @NotNull
        private final String backgroundColor;

        @NotNull
        private final TextWithAccessibility title;

        public HeadingContentData(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(str, "backgroundColor");
            Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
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
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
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

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PamPurchasedPartyModalOption;", "", "optionText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "deepLink", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getOptionText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDeepLink", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PamPurchasedPartyModalOption {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final String deepLink;

        @NotNull
        private final TextWithAccessibility optionText;

        public PamPurchasedPartyModalOption(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "optionText");
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(str, "deepLink");
            this.optionText = textWithAccessibility;
            this.asset = mAAssetType;
            this.deepLink = str;
        }

        public static /* synthetic */ PamPurchasedPartyModalOption copy$default(PamPurchasedPartyModalOption pamPurchasedPartyModalOption, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = pamPurchasedPartyModalOption.optionText;
            }
            if ((i & 2) != 0) {
                mAAssetType = pamPurchasedPartyModalOption.asset;
            }
            if ((i & 4) != 0) {
                str = pamPurchasedPartyModalOption.deepLink;
            }
            return pamPurchasedPartyModalOption.copy(textWithAccessibility, mAAssetType, str);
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
        public final PamPurchasedPartyModalOption copy(@NotNull TextWithAccessibility optionText, @NotNull MAAssetType asset, @NotNull String deepLink) {
            Intrinsics.checkNotNullParameter(optionText, "optionText");
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            return new PamPurchasedPartyModalOption(optionText, asset, deepLink);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PamPurchasedPartyModalOption)) {
                return false;
            }
            PamPurchasedPartyModalOption pamPurchasedPartyModalOption = (PamPurchasedPartyModalOption) other;
            return Intrinsics.areEqual(this.optionText, pamPurchasedPartyModalOption.optionText) && Intrinsics.areEqual(this.asset, pamPurchasedPartyModalOption.asset) && Intrinsics.areEqual(this.deepLink, pamPurchasedPartyModalOption.deepLink);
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
            return "PamPurchasedPartyModalOption(optionText=" + this.optionText + ", asset=" + this.asset + ", deepLink=" + this.deepLink + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PreArrivalProductTitleData;", "", "multiPass", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$HeadingContentData;", "singlePass", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$HeadingContentData;)V", "getMultiPass", "()Ljava/util/Map;", "getSinglePass", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$HeadingContentData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_show_party_modal/PamPurchasedPartyModalScreenContent$PremierCommonProductTitleData;", "", "animalKingdom", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "epcot", "hollywoodStudios", "magicKingdom", "multiPass", "singlePass", "lightningLane", "premier", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAnimalKingdom", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getEpcot", "getHollywoodStudios", "getMagicKingdom", "getMultiPass", "getSinglePass", "getLightningLane", "getPremier", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            if ((i & 128) != 0) {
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

    public PamPurchasedPartyModalScreenContent(@NotNull PreArrivalProductTitleData preArrivalProductTitleData, @NotNull PremierCommonProductTitleData premierCommonProductTitleData) {
        Intrinsics.checkNotNullParameter(preArrivalProductTitleData, "preArrivalCommonContent");
        Intrinsics.checkNotNullParameter(premierCommonProductTitleData, "premierCommonContent");
        this.preArrivalCommonContent = preArrivalProductTitleData;
        this.premierCommonContent = premierCommonProductTitleData;
    }

    public static /* synthetic */ PamPurchasedPartyModalScreenContent copy$default(PamPurchasedPartyModalScreenContent pamPurchasedPartyModalScreenContent, PreArrivalProductTitleData preArrivalProductTitleData, PremierCommonProductTitleData premierCommonProductTitleData, int i, Object obj) {
        if ((i & 1) != 0) {
            preArrivalProductTitleData = pamPurchasedPartyModalScreenContent.preArrivalCommonContent;
        }
        if ((i & 2) != 0) {
            premierCommonProductTitleData = pamPurchasedPartyModalScreenContent.premierCommonContent;
        }
        return pamPurchasedPartyModalScreenContent.copy(preArrivalProductTitleData, premierCommonProductTitleData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PreArrivalProductTitleData getPreArrivalCommonContent() {
        return this.preArrivalCommonContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PremierCommonProductTitleData getPremierCommonContent() {
        return this.premierCommonContent;
    }

    @NotNull
    public final PamPurchasedPartyModalScreenContent copy(@NotNull PreArrivalProductTitleData preArrivalCommonContent, @NotNull PremierCommonProductTitleData premierCommonContent) {
        Intrinsics.checkNotNullParameter(preArrivalCommonContent, "preArrivalCommonContent");
        Intrinsics.checkNotNullParameter(premierCommonContent, "premierCommonContent");
        return new PamPurchasedPartyModalScreenContent(preArrivalCommonContent, premierCommonContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamPurchasedPartyModalScreenContent)) {
            return false;
        }
        PamPurchasedPartyModalScreenContent pamPurchasedPartyModalScreenContent = (PamPurchasedPartyModalScreenContent) other;
        return Intrinsics.areEqual(this.preArrivalCommonContent, pamPurchasedPartyModalScreenContent.preArrivalCommonContent) && Intrinsics.areEqual(this.premierCommonContent, pamPurchasedPartyModalScreenContent.premierCommonContent);
    }

    @NotNull
    public final PreArrivalProductTitleData getPreArrivalCommonContent() {
        return this.preArrivalCommonContent;
    }

    @NotNull
    public final PremierCommonProductTitleData getPremierCommonContent() {
        return this.premierCommonContent;
    }

    public int hashCode() {
        return (this.preArrivalCommonContent.hashCode() * 31) + this.premierCommonContent.hashCode();
    }

    @NotNull
    public final TextWithAccessibility insertProductNameCopyText(@NotNull TextWithAccessibility productContent, @NotNull TextWithAccessibility title) {
        Intrinsics.checkNotNullParameter(productContent, "productContent");
        Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
        return new TextWithAccessibility(StringsKt.replace$default(title.getText(), PARK_NAME, productContent.getText(), false, 4, (Object) null), StringsKt.replace$default(title.getAccessibilityText(), PARK_NAME, productContent.getAccessibilityText(), false, 4, (Object) null));
    }

    @NotNull
    public String toString() {
        return "PamPurchasedPartyModalScreenContent(preArrivalCommonContent=" + this.preArrivalCommonContent + ", premierCommonContent=" + this.premierCommonContent + ")";
    }
}
