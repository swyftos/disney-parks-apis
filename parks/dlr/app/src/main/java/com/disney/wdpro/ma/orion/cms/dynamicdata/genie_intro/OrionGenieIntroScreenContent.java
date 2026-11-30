package com.disney.wdpro.ma.orion.cms.dynamicdata.genie_intro;

import com.disney.wdpro.ma.orion.cms.dynamicdata.GenieIntroDocument;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003123BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003Ji\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent;", "", "contentVersion", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionHeroAsset;", "topParagraph", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "bottomParagraph", "bulletList", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionAssetAndParagraph;", "primaryCTA", "secondaryCTA", "secondaryCTADescription", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionHeroAsset;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getContentVersion", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionHeroAsset;", "getTopParagraph", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "getBottomParagraph", "getBulletList", "()Ljava/util/List;", "getPrimaryCTA", "getSecondaryCTA", "getSecondaryCTADescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionHeroAsset", "OrionAssetAndParagraph", "OrionParagraphWithHeaderAndLink", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieIntroScreenContent {

    @NotNull
    private final OrionParagraphWithHeaderAndLink bottomParagraph;

    @NotNull
    private final List<OrionAssetAndParagraph> bulletList;

    @NotNull
    private final String contentVersion;

    @NotNull
    private final OrionHeroAsset heroAsset;

    @NotNull
    private final TextWithAccessibility primaryCTA;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility secondaryCTA;

    @NotNull
    private final TextWithAccessibility secondaryCTADescription;

    @NotNull
    private final OrionParagraphWithHeaderAndLink topParagraph;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionAssetAndParagraph;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "paragraph", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getParagraph", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionAssetAndParagraph {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final OrionParagraphWithHeaderAndLink paragraph;

        public OrionAssetAndParagraph(@NotNull MAAssetType mAAssetType, @NotNull OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink) {
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(orionParagraphWithHeaderAndLink, "paragraph");
            this.asset = mAAssetType;
            this.paragraph = orionParagraphWithHeaderAndLink;
        }

        public static /* synthetic */ OrionAssetAndParagraph copy$default(OrionAssetAndParagraph orionAssetAndParagraph, MAAssetType mAAssetType, OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionAssetAndParagraph.asset;
            }
            if ((i & 2) != 0) {
                orionParagraphWithHeaderAndLink = orionAssetAndParagraph.paragraph;
            }
            return orionAssetAndParagraph.copy(mAAssetType, orionParagraphWithHeaderAndLink);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionParagraphWithHeaderAndLink getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final OrionAssetAndParagraph copy(@NotNull MAAssetType asset, @NotNull OrionParagraphWithHeaderAndLink paragraph) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(paragraph, "paragraph");
            return new OrionAssetAndParagraph(asset, paragraph);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionAssetAndParagraph)) {
                return false;
            }
            OrionAssetAndParagraph orionAssetAndParagraph = (OrionAssetAndParagraph) other;
            return Intrinsics.areEqual(this.asset, orionAssetAndParagraph.asset) && Intrinsics.areEqual(this.paragraph, orionAssetAndParagraph.paragraph);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final OrionParagraphWithHeaderAndLink getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            return (this.asset.hashCode() * 31) + this.paragraph.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionAssetAndParagraph(asset=" + this.asset + ", paragraph=" + this.paragraph + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionHeroAsset;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "accessibility", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAccessibility", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionHeroAsset {

        @NotNull
        private final String accessibility;

        @NotNull
        private final MAAssetType asset;

        public OrionHeroAsset(@NotNull MAAssetType mAAssetType, @NotNull String str) {
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(str, "accessibility");
            this.asset = mAAssetType;
            this.accessibility = str;
        }

        public static /* synthetic */ OrionHeroAsset copy$default(OrionHeroAsset orionHeroAsset, MAAssetType mAAssetType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionHeroAsset.asset;
            }
            if ((i & 2) != 0) {
                str = orionHeroAsset.accessibility;
            }
            return orionHeroAsset.copy(mAAssetType, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final OrionHeroAsset copy(@NotNull MAAssetType asset, @NotNull String accessibility) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            return new OrionHeroAsset(asset, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionHeroAsset)) {
                return false;
            }
            OrionHeroAsset orionHeroAsset = (OrionHeroAsset) other;
            return Intrinsics.areEqual(this.asset, orionHeroAsset.asset) && Intrinsics.areEqual(this.accessibility, orionHeroAsset.accessibility);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        public int hashCode() {
            return (this.asset.hashCode() * 31) + this.accessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionHeroAsset(asset=" + this.asset + ", accessibility=" + this.accessibility + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "body", "link", "linkTypeId", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$GenieIntroLinkTypeDocument;", "deeplinkId", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$GenieIntroLinkTypeDocument;Ljava/lang/String;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getBody", "getLink", "getLinkTypeId", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/GenieIntroDocument$GenieIntroLinkTypeDocument;", "getDeeplinkId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionParagraphWithHeaderAndLink {

        @NotNull
        private final TextWithAccessibility body;

        @NotNull
        private final String deeplinkId;

        @NotNull
        private final TextWithAccessibility header;

        @NotNull
        private final TextWithAccessibility link;

        @NotNull
        private final GenieIntroDocument.GenieIntroLinkTypeDocument linkTypeId;

        public OrionParagraphWithHeaderAndLink(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull GenieIntroDocument.GenieIntroLinkTypeDocument genieIntroLinkTypeDocument, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "body");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "link");
            Intrinsics.checkNotNullParameter(genieIntroLinkTypeDocument, "linkTypeId");
            Intrinsics.checkNotNullParameter(str, "deeplinkId");
            this.header = textWithAccessibility;
            this.body = textWithAccessibility2;
            this.link = textWithAccessibility3;
            this.linkTypeId = genieIntroLinkTypeDocument;
            this.deeplinkId = str;
        }

        public static /* synthetic */ OrionParagraphWithHeaderAndLink copy$default(OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, GenieIntroDocument.GenieIntroLinkTypeDocument genieIntroLinkTypeDocument, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionParagraphWithHeaderAndLink.header;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionParagraphWithHeaderAndLink.body;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = orionParagraphWithHeaderAndLink.link;
            }
            if ((i & 8) != 0) {
                genieIntroLinkTypeDocument = orionParagraphWithHeaderAndLink.linkTypeId;
            }
            if ((i & 16) != 0) {
                str = orionParagraphWithHeaderAndLink.deeplinkId;
            }
            String str2 = str;
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            return orionParagraphWithHeaderAndLink.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility4, genieIntroLinkTypeDocument, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getBody() {
            return this.body;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getLink() {
            return this.link;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final GenieIntroDocument.GenieIntroLinkTypeDocument getLinkTypeId() {
            return this.linkTypeId;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @NotNull
        public final OrionParagraphWithHeaderAndLink copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility body, @NotNull TextWithAccessibility link, @NotNull GenieIntroDocument.GenieIntroLinkTypeDocument linkTypeId, @NotNull String deeplinkId) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(linkTypeId, "linkTypeId");
            Intrinsics.checkNotNullParameter(deeplinkId, "deeplinkId");
            return new OrionParagraphWithHeaderAndLink(header, body, link, linkTypeId, deeplinkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionParagraphWithHeaderAndLink)) {
                return false;
            }
            OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink = (OrionParagraphWithHeaderAndLink) other;
            return Intrinsics.areEqual(this.header, orionParagraphWithHeaderAndLink.header) && Intrinsics.areEqual(this.body, orionParagraphWithHeaderAndLink.body) && Intrinsics.areEqual(this.link, orionParagraphWithHeaderAndLink.link) && this.linkTypeId == orionParagraphWithHeaderAndLink.linkTypeId && Intrinsics.areEqual(this.deeplinkId, orionParagraphWithHeaderAndLink.deeplinkId);
        }

        @NotNull
        public final TextWithAccessibility getBody() {
            return this.body;
        }

        @NotNull
        public final String getDeeplinkId() {
            return this.deeplinkId;
        }

        @NotNull
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        public final TextWithAccessibility getLink() {
            return this.link;
        }

        @NotNull
        public final GenieIntroDocument.GenieIntroLinkTypeDocument getLinkTypeId() {
            return this.linkTypeId;
        }

        public int hashCode() {
            return (((((((this.header.hashCode() * 31) + this.body.hashCode()) * 31) + this.link.hashCode()) * 31) + this.linkTypeId.hashCode()) * 31) + this.deeplinkId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionParagraphWithHeaderAndLink(header=" + this.header + ", body=" + this.body + ", link=" + this.link + ", linkTypeId=" + this.linkTypeId + ", deeplinkId=" + this.deeplinkId + ")";
        }
    }

    public OrionGenieIntroScreenContent(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionHeroAsset orionHeroAsset, @NotNull OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink, @NotNull OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink2, @NotNull List<OrionAssetAndParagraph> list, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4) {
        Intrinsics.checkNotNullParameter(str, "contentVersion");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(orionParagraphWithHeaderAndLink, "topParagraph");
        Intrinsics.checkNotNullParameter(orionParagraphWithHeaderAndLink2, "bottomParagraph");
        Intrinsics.checkNotNullParameter(list, "bulletList");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "primaryCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "secondaryCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "secondaryCTADescription");
        this.contentVersion = str;
        this.screenTitle = textWithAccessibility;
        this.heroAsset = orionHeroAsset;
        this.topParagraph = orionParagraphWithHeaderAndLink;
        this.bottomParagraph = orionParagraphWithHeaderAndLink2;
        this.bulletList = list;
        this.primaryCTA = textWithAccessibility2;
        this.secondaryCTA = textWithAccessibility3;
        this.secondaryCTADescription = textWithAccessibility4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGenieIntroScreenContent copy$default(OrionGenieIntroScreenContent orionGenieIntroScreenContent, String str, TextWithAccessibility textWithAccessibility, OrionHeroAsset orionHeroAsset, OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink, OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink2, List list, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieIntroScreenContent.contentVersion;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = orionGenieIntroScreenContent.screenTitle;
        }
        if ((i & 4) != 0) {
            orionHeroAsset = orionGenieIntroScreenContent.heroAsset;
        }
        if ((i & 8) != 0) {
            orionParagraphWithHeaderAndLink = orionGenieIntroScreenContent.topParagraph;
        }
        if ((i & 16) != 0) {
            orionParagraphWithHeaderAndLink2 = orionGenieIntroScreenContent.bottomParagraph;
        }
        if ((i & 32) != 0) {
            list = orionGenieIntroScreenContent.bulletList;
        }
        if ((i & 64) != 0) {
            textWithAccessibility2 = orionGenieIntroScreenContent.primaryCTA;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            textWithAccessibility3 = orionGenieIntroScreenContent.secondaryCTA;
        }
        if ((i & 256) != 0) {
            textWithAccessibility4 = orionGenieIntroScreenContent.secondaryCTADescription;
        }
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility3;
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility4;
        List list2 = list;
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility2;
        OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink3 = orionParagraphWithHeaderAndLink2;
        OrionHeroAsset orionHeroAsset2 = orionHeroAsset;
        return orionGenieIntroScreenContent.copy(str, textWithAccessibility, orionHeroAsset2, orionParagraphWithHeaderAndLink, orionParagraphWithHeaderAndLink3, list2, textWithAccessibility7, textWithAccessibility5, textWithAccessibility6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionParagraphWithHeaderAndLink getTopParagraph() {
        return this.topParagraph;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionParagraphWithHeaderAndLink getBottomParagraph() {
        return this.bottomParagraph;
    }

    @NotNull
    public final List<OrionAssetAndParagraph> component6() {
        return this.bulletList;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getSecondaryCTADescription() {
        return this.secondaryCTADescription;
    }

    @NotNull
    public final OrionGenieIntroScreenContent copy(@NotNull String contentVersion, @NotNull TextWithAccessibility screenTitle, @NotNull OrionHeroAsset heroAsset, @NotNull OrionParagraphWithHeaderAndLink topParagraph, @NotNull OrionParagraphWithHeaderAndLink bottomParagraph, @NotNull List<OrionAssetAndParagraph> bulletList, @NotNull TextWithAccessibility primaryCTA, @NotNull TextWithAccessibility secondaryCTA, @NotNull TextWithAccessibility secondaryCTADescription) {
        Intrinsics.checkNotNullParameter(contentVersion, "contentVersion");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(topParagraph, "topParagraph");
        Intrinsics.checkNotNullParameter(bottomParagraph, "bottomParagraph");
        Intrinsics.checkNotNullParameter(bulletList, "bulletList");
        Intrinsics.checkNotNullParameter(primaryCTA, "primaryCTA");
        Intrinsics.checkNotNullParameter(secondaryCTA, "secondaryCTA");
        Intrinsics.checkNotNullParameter(secondaryCTADescription, "secondaryCTADescription");
        return new OrionGenieIntroScreenContent(contentVersion, screenTitle, heroAsset, topParagraph, bottomParagraph, bulletList, primaryCTA, secondaryCTA, secondaryCTADescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieIntroScreenContent)) {
            return false;
        }
        OrionGenieIntroScreenContent orionGenieIntroScreenContent = (OrionGenieIntroScreenContent) other;
        return Intrinsics.areEqual(this.contentVersion, orionGenieIntroScreenContent.contentVersion) && Intrinsics.areEqual(this.screenTitle, orionGenieIntroScreenContent.screenTitle) && Intrinsics.areEqual(this.heroAsset, orionGenieIntroScreenContent.heroAsset) && Intrinsics.areEqual(this.topParagraph, orionGenieIntroScreenContent.topParagraph) && Intrinsics.areEqual(this.bottomParagraph, orionGenieIntroScreenContent.bottomParagraph) && Intrinsics.areEqual(this.bulletList, orionGenieIntroScreenContent.bulletList) && Intrinsics.areEqual(this.primaryCTA, orionGenieIntroScreenContent.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, orionGenieIntroScreenContent.secondaryCTA) && Intrinsics.areEqual(this.secondaryCTADescription, orionGenieIntroScreenContent.secondaryCTADescription);
    }

    @NotNull
    public final OrionParagraphWithHeaderAndLink getBottomParagraph() {
        return this.bottomParagraph;
    }

    @NotNull
    public final List<OrionAssetAndParagraph> getBulletList() {
        return this.bulletList;
    }

    @NotNull
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @NotNull
    public final OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final TextWithAccessibility getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    public final TextWithAccessibility getSecondaryCTADescription() {
        return this.secondaryCTADescription;
    }

    @NotNull
    public final OrionParagraphWithHeaderAndLink getTopParagraph() {
        return this.topParagraph;
    }

    public int hashCode() {
        return (((((((((((((((this.contentVersion.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.heroAsset.hashCode()) * 31) + this.topParagraph.hashCode()) * 31) + this.bottomParagraph.hashCode()) * 31) + this.bulletList.hashCode()) * 31) + this.primaryCTA.hashCode()) * 31) + this.secondaryCTA.hashCode()) * 31) + this.secondaryCTADescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieIntroScreenContent(contentVersion=" + this.contentVersion + ", screenTitle=" + this.screenTitle + ", heroAsset=" + this.heroAsset + ", topParagraph=" + this.topParagraph + ", bottomParagraph=" + this.bottomParagraph + ", bulletList=" + this.bulletList + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", secondaryCTADescription=" + this.secondaryCTADescription + ")";
    }
}
