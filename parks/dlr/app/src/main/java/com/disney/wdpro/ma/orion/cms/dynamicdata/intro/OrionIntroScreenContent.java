package com.disney.wdpro.ma.orion.cms.dynamicdata.intro;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002+,BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003JU\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent;", "", "contentVersion", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "bulletList", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "disclaimer", "helpLink", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHelpLink;", "ctaContinue", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHelpLink;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getContentVersion", "()Ljava/lang/String;", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "getBulletList", "()Ljava/util/List;", "getDisclaimer", "getHelpLink", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHelpLink;", "getCtaContinue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionHeroAsset", "OrionHelpLink", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionIntroScreenContent {

    @NotNull
    private final List<OrionTextWithIcon> bulletList;

    @NotNull
    private final String contentVersion;

    @NotNull
    private final TextWithAccessibility ctaContinue;

    @NotNull
    private final TextWithAccessibility disclaimer;

    @NotNull
    private final OrionHelpLink helpLink;

    @NotNull
    private final OrionHeroAsset heroAsset;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHelpLink;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "uri", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getUri", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionHelpLink {

        @NotNull
        private final TextWithAccessibility text;

        @NotNull
        private final String uri;

        public OrionHelpLink(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(str, "uri");
            this.text = textWithAccessibility;
            this.uri = str;
        }

        public static /* synthetic */ OrionHelpLink copy$default(OrionHelpLink orionHelpLink, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionHelpLink.text;
            }
            if ((i & 2) != 0) {
                str = orionHelpLink.uri;
            }
            return orionHelpLink.copy(textWithAccessibility, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        @NotNull
        public final OrionHelpLink copy(@NotNull TextWithAccessibility text, @NotNull String uri) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new OrionHelpLink(text, uri);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionHelpLink)) {
                return false;
            }
            OrionHelpLink orionHelpLink = (OrionHelpLink) other;
            return Intrinsics.areEqual(this.text, orionHelpLink.text) && Intrinsics.areEqual(this.uri, orionHelpLink.uri);
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.uri.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionHelpLink(text=" + this.text + ", uri=" + this.uri + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "accessibility", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAccessibility", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public OrionIntroScreenContent(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionHeroAsset orionHeroAsset, @NotNull List<OrionTextWithIcon> list, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull OrionHelpLink orionHelpLink, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(str, "contentVersion");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(list, "bulletList");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "disclaimer");
        Intrinsics.checkNotNullParameter(orionHelpLink, "helpLink");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "ctaContinue");
        this.contentVersion = str;
        this.screenTitle = textWithAccessibility;
        this.heroAsset = orionHeroAsset;
        this.bulletList = list;
        this.disclaimer = textWithAccessibility2;
        this.helpLink = orionHelpLink;
        this.ctaContinue = textWithAccessibility3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionIntroScreenContent copy$default(OrionIntroScreenContent orionIntroScreenContent, String str, TextWithAccessibility textWithAccessibility, OrionHeroAsset orionHeroAsset, List list, TextWithAccessibility textWithAccessibility2, OrionHelpLink orionHelpLink, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionIntroScreenContent.contentVersion;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = orionIntroScreenContent.screenTitle;
        }
        if ((i & 4) != 0) {
            orionHeroAsset = orionIntroScreenContent.heroAsset;
        }
        if ((i & 8) != 0) {
            list = orionIntroScreenContent.bulletList;
        }
        if ((i & 16) != 0) {
            textWithAccessibility2 = orionIntroScreenContent.disclaimer;
        }
        if ((i & 32) != 0) {
            orionHelpLink = orionIntroScreenContent.helpLink;
        }
        if ((i & 64) != 0) {
            textWithAccessibility3 = orionIntroScreenContent.ctaContinue;
        }
        OrionHelpLink orionHelpLink2 = orionHelpLink;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility2;
        OrionHeroAsset orionHeroAsset2 = orionHeroAsset;
        return orionIntroScreenContent.copy(str, textWithAccessibility, orionHeroAsset2, list, textWithAccessibility5, orionHelpLink2, textWithAccessibility4);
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
    public final List<OrionTextWithIcon> component4() {
        return this.bulletList;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionHelpLink getHelpLink() {
        return this.helpLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getCtaContinue() {
        return this.ctaContinue;
    }

    @NotNull
    public final OrionIntroScreenContent copy(@NotNull String contentVersion, @NotNull TextWithAccessibility screenTitle, @NotNull OrionHeroAsset heroAsset, @NotNull List<OrionTextWithIcon> bulletList, @NotNull TextWithAccessibility disclaimer, @NotNull OrionHelpLink helpLink, @NotNull TextWithAccessibility ctaContinue) {
        Intrinsics.checkNotNullParameter(contentVersion, "contentVersion");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(bulletList, "bulletList");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(helpLink, "helpLink");
        Intrinsics.checkNotNullParameter(ctaContinue, "ctaContinue");
        return new OrionIntroScreenContent(contentVersion, screenTitle, heroAsset, bulletList, disclaimer, helpLink, ctaContinue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionIntroScreenContent)) {
            return false;
        }
        OrionIntroScreenContent orionIntroScreenContent = (OrionIntroScreenContent) other;
        return Intrinsics.areEqual(this.contentVersion, orionIntroScreenContent.contentVersion) && Intrinsics.areEqual(this.screenTitle, orionIntroScreenContent.screenTitle) && Intrinsics.areEqual(this.heroAsset, orionIntroScreenContent.heroAsset) && Intrinsics.areEqual(this.bulletList, orionIntroScreenContent.bulletList) && Intrinsics.areEqual(this.disclaimer, orionIntroScreenContent.disclaimer) && Intrinsics.areEqual(this.helpLink, orionIntroScreenContent.helpLink) && Intrinsics.areEqual(this.ctaContinue, orionIntroScreenContent.ctaContinue);
    }

    @NotNull
    public final List<OrionTextWithIcon> getBulletList() {
        return this.bulletList;
    }

    @NotNull
    public final String getContentVersion() {
        return this.contentVersion;
    }

    @NotNull
    public final TextWithAccessibility getCtaContinue() {
        return this.ctaContinue;
    }

    @NotNull
    public final TextWithAccessibility getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final OrionHelpLink getHelpLink() {
        return this.helpLink;
    }

    @NotNull
    public final OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (((((((((((this.contentVersion.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.heroAsset.hashCode()) * 31) + this.bulletList.hashCode()) * 31) + this.disclaimer.hashCode()) * 31) + this.helpLink.hashCode()) * 31) + this.ctaContinue.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionIntroScreenContent(contentVersion=" + this.contentVersion + ", screenTitle=" + this.screenTitle + ", heroAsset=" + this.heroAsset + ", bulletList=" + this.bulletList + ", disclaimer=" + this.disclaimer + ", helpLink=" + this.helpLink + ", ctaContinue=" + this.ctaContinue + ")";
    }
}
