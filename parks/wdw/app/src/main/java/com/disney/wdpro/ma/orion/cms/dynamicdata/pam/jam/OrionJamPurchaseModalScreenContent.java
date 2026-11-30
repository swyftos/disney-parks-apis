package com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003#$%B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "", "multiPassContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$ScreenContent;", "premiumContent", "singlePassContent", "loaderText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "errorBannerTitle", "", "errorBannerMessage", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$ScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$ScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$ScreenContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;)V", "getMultiPassContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$ScreenContent;", "getPremiumContent", "getSinglePassContent", "getLoaderText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getErrorBannerTitle", "()Ljava/lang/String;", "getErrorBannerMessage", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ScreenContent", "SubHeadingContent", "PluralTemplates", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionJamPurchaseModalScreenContent {

    @NotNull
    private final String errorBannerMessage;

    @NotNull
    private final String errorBannerTitle;

    @NotNull
    private final TextWithAccessibility loaderText;

    @NotNull
    private final ScreenContent multiPassContent;

    @NotNull
    private final ScreenContent premiumContent;

    @NotNull
    private final ScreenContent singlePassContent;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$PluralTemplates;", "", "guestTemplateSingular", "", "guestTemplatePlural", "pluralSuffixSingular", "pluralSuffixPlural", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGuestTemplateSingular", "()Ljava/lang/String;", "getGuestTemplatePlural", "getPluralSuffixSingular", "getPluralSuffixPlural", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PluralTemplates {

        @NotNull
        public static final String DEFAULT_GUEST_TEMPLATE_PLURAL = "these";

        @NotNull
        public static final String DEFAULT_GUEST_TEMPLATE_SINGULAR = "this";

        @NotNull
        public static final String DEFAULT_PLURAL_SUFFIX_PLURAL = "s";

        @NotNull
        public static final String DEFAULT_PLURAL_SUFFIX_SINGULAR = "";

        @NotNull
        private final String guestTemplatePlural;

        @NotNull
        private final String guestTemplateSingular;

        @NotNull
        private final String pluralSuffixPlural;

        @NotNull
        private final String pluralSuffixSingular;

        public PluralTemplates() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ PluralTemplates copy$default(PluralTemplates pluralTemplates, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pluralTemplates.guestTemplateSingular;
            }
            if ((i & 2) != 0) {
                str2 = pluralTemplates.guestTemplatePlural;
            }
            if ((i & 4) != 0) {
                str3 = pluralTemplates.pluralSuffixSingular;
            }
            if ((i & 8) != 0) {
                str4 = pluralTemplates.pluralSuffixPlural;
            }
            return pluralTemplates.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGuestTemplateSingular() {
            return this.guestTemplateSingular;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGuestTemplatePlural() {
            return this.guestTemplatePlural;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPluralSuffixSingular() {
            return this.pluralSuffixSingular;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPluralSuffixPlural() {
            return this.pluralSuffixPlural;
        }

        @NotNull
        public final PluralTemplates copy(@NotNull String guestTemplateSingular, @NotNull String guestTemplatePlural, @NotNull String pluralSuffixSingular, @NotNull String pluralSuffixPlural) {
            Intrinsics.checkNotNullParameter(guestTemplateSingular, "guestTemplateSingular");
            Intrinsics.checkNotNullParameter(guestTemplatePlural, "guestTemplatePlural");
            Intrinsics.checkNotNullParameter(pluralSuffixSingular, "pluralSuffixSingular");
            Intrinsics.checkNotNullParameter(pluralSuffixPlural, "pluralSuffixPlural");
            return new PluralTemplates(guestTemplateSingular, guestTemplatePlural, pluralSuffixSingular, pluralSuffixPlural);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PluralTemplates)) {
                return false;
            }
            PluralTemplates pluralTemplates = (PluralTemplates) other;
            return Intrinsics.areEqual(this.guestTemplateSingular, pluralTemplates.guestTemplateSingular) && Intrinsics.areEqual(this.guestTemplatePlural, pluralTemplates.guestTemplatePlural) && Intrinsics.areEqual(this.pluralSuffixSingular, pluralTemplates.pluralSuffixSingular) && Intrinsics.areEqual(this.pluralSuffixPlural, pluralTemplates.pluralSuffixPlural);
        }

        @NotNull
        public final String getGuestTemplatePlural() {
            return this.guestTemplatePlural;
        }

        @NotNull
        public final String getGuestTemplateSingular() {
            return this.guestTemplateSingular;
        }

        @NotNull
        public final String getPluralSuffixPlural() {
            return this.pluralSuffixPlural;
        }

        @NotNull
        public final String getPluralSuffixSingular() {
            return this.pluralSuffixSingular;
        }

        public int hashCode() {
            return (((((this.guestTemplateSingular.hashCode() * 31) + this.guestTemplatePlural.hashCode()) * 31) + this.pluralSuffixSingular.hashCode()) * 31) + this.pluralSuffixPlural.hashCode();
        }

        @NotNull
        public String toString() {
            return "PluralTemplates(guestTemplateSingular=" + this.guestTemplateSingular + ", guestTemplatePlural=" + this.guestTemplatePlural + ", pluralSuffixSingular=" + this.pluralSuffixSingular + ", pluralSuffixPlural=" + this.pluralSuffixPlural + ")";
        }

        public PluralTemplates(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "guestTemplateSingular");
            Intrinsics.checkNotNullParameter(str2, "guestTemplatePlural");
            Intrinsics.checkNotNullParameter(str3, "pluralSuffixSingular");
            Intrinsics.checkNotNullParameter(str4, "pluralSuffixPlural");
            this.guestTemplateSingular = str;
            this.guestTemplatePlural = str2;
            this.pluralSuffixSingular = str3;
            this.pluralSuffixPlural = str4;
        }

        public /* synthetic */ PluralTemplates(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? DEFAULT_GUEST_TEMPLATE_SINGULAR : str, (i & 2) != 0 ? DEFAULT_GUEST_TEMPLATE_PLURAL : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? DEFAULT_PLURAL_SUFFIX_PLURAL : str4);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$SubHeadingContent;", "", MessageBundle.TITLE_ENTRY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "subTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSubTitle", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SubHeadingContent {

        @NotNull
        private final TextWithAccessibility subTitle;

        @NotNull
        private final TextWithAccessibility title;

        public SubHeadingContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "subTitle");
            this.title = textWithAccessibility;
            this.subTitle = textWithAccessibility2;
        }

        public static /* synthetic */ SubHeadingContent copy$default(SubHeadingContent subHeadingContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = subHeadingContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = subHeadingContent.subTitle;
            }
            return subHeadingContent.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        public final SubHeadingContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility subTitle) {
            Intrinsics.checkNotNullParameter(title, MessageBundle.TITLE_ENTRY);
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            return new SubHeadingContent(title, subTitle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubHeadingContent)) {
                return false;
            }
            SubHeadingContent subHeadingContent = (SubHeadingContent) other;
            return Intrinsics.areEqual(this.title, subHeadingContent.title) && Intrinsics.areEqual(this.subTitle, subHeadingContent.subTitle);
        }

        @NotNull
        public final TextWithAccessibility getSubTitle() {
            return this.subTitle;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.subTitle.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubHeadingContent(title=" + this.title + ", subTitle=" + this.subTitle + ")";
        }
    }

    public OrionJamPurchaseModalScreenContent(@NotNull ScreenContent screenContent, @NotNull ScreenContent screenContent2, @NotNull ScreenContent screenContent3, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(screenContent, "multiPassContent");
        Intrinsics.checkNotNullParameter(screenContent2, "premiumContent");
        Intrinsics.checkNotNullParameter(screenContent3, "singlePassContent");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderText");
        Intrinsics.checkNotNullParameter(str, "errorBannerTitle");
        Intrinsics.checkNotNullParameter(str2, "errorBannerMessage");
        this.multiPassContent = screenContent;
        this.premiumContent = screenContent2;
        this.singlePassContent = screenContent3;
        this.loaderText = textWithAccessibility;
        this.errorBannerTitle = str;
        this.errorBannerMessage = str2;
    }

    public static /* synthetic */ OrionJamPurchaseModalScreenContent copy$default(OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent, ScreenContent screenContent, ScreenContent screenContent2, ScreenContent screenContent3, TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            screenContent = orionJamPurchaseModalScreenContent.multiPassContent;
        }
        if ((i & 2) != 0) {
            screenContent2 = orionJamPurchaseModalScreenContent.premiumContent;
        }
        if ((i & 4) != 0) {
            screenContent3 = orionJamPurchaseModalScreenContent.singlePassContent;
        }
        if ((i & 8) != 0) {
            textWithAccessibility = orionJamPurchaseModalScreenContent.loaderText;
        }
        if ((i & 16) != 0) {
            str = orionJamPurchaseModalScreenContent.errorBannerTitle;
        }
        if ((i & 32) != 0) {
            str2 = orionJamPurchaseModalScreenContent.errorBannerMessage;
        }
        String str3 = str;
        String str4 = str2;
        return orionJamPurchaseModalScreenContent.copy(screenContent, screenContent2, screenContent3, textWithAccessibility, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ScreenContent getMultiPassContent() {
        return this.multiPassContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ScreenContent getPremiumContent() {
        return this.premiumContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScreenContent getSinglePassContent() {
        return this.singlePassContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getErrorBannerTitle() {
        return this.errorBannerTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getErrorBannerMessage() {
        return this.errorBannerMessage;
    }

    @NotNull
    public final OrionJamPurchaseModalScreenContent copy(@NotNull ScreenContent multiPassContent, @NotNull ScreenContent premiumContent, @NotNull ScreenContent singlePassContent, @NotNull TextWithAccessibility loaderText, @NotNull String errorBannerTitle, @NotNull String errorBannerMessage) {
        Intrinsics.checkNotNullParameter(multiPassContent, "multiPassContent");
        Intrinsics.checkNotNullParameter(premiumContent, "premiumContent");
        Intrinsics.checkNotNullParameter(singlePassContent, "singlePassContent");
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        Intrinsics.checkNotNullParameter(errorBannerTitle, "errorBannerTitle");
        Intrinsics.checkNotNullParameter(errorBannerMessage, "errorBannerMessage");
        return new OrionJamPurchaseModalScreenContent(multiPassContent, premiumContent, singlePassContent, loaderText, errorBannerTitle, errorBannerMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionJamPurchaseModalScreenContent)) {
            return false;
        }
        OrionJamPurchaseModalScreenContent orionJamPurchaseModalScreenContent = (OrionJamPurchaseModalScreenContent) other;
        return Intrinsics.areEqual(this.multiPassContent, orionJamPurchaseModalScreenContent.multiPassContent) && Intrinsics.areEqual(this.premiumContent, orionJamPurchaseModalScreenContent.premiumContent) && Intrinsics.areEqual(this.singlePassContent, orionJamPurchaseModalScreenContent.singlePassContent) && Intrinsics.areEqual(this.loaderText, orionJamPurchaseModalScreenContent.loaderText) && Intrinsics.areEqual(this.errorBannerTitle, orionJamPurchaseModalScreenContent.errorBannerTitle) && Intrinsics.areEqual(this.errorBannerMessage, orionJamPurchaseModalScreenContent.errorBannerMessage);
    }

    @NotNull
    public final String getErrorBannerMessage() {
        return this.errorBannerMessage;
    }

    @NotNull
    public final String getErrorBannerTitle() {
        return this.errorBannerTitle;
    }

    @NotNull
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    public final ScreenContent getMultiPassContent() {
        return this.multiPassContent;
    }

    @NotNull
    public final ScreenContent getPremiumContent() {
        return this.premiumContent;
    }

    @NotNull
    public final ScreenContent getSinglePassContent() {
        return this.singlePassContent;
    }

    public int hashCode() {
        return (((((((((this.multiPassContent.hashCode() * 31) + this.premiumContent.hashCode()) * 31) + this.singlePassContent.hashCode()) * 31) + this.loaderText.hashCode()) * 31) + this.errorBannerTitle.hashCode()) * 31) + this.errorBannerMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionJamPurchaseModalScreenContent(multiPassContent=" + this.multiPassContent + ", premiumContent=" + this.premiumContent + ", singlePassContent=" + this.singlePassContent + ", loaderText=" + this.loaderText + ", errorBannerTitle=" + this.errorBannerTitle + ", errorBannerMessage=" + this.errorBannerMessage + ")";
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$ScreenContent;", "", "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "selectGuestButton", "subHeadingContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$SubHeadingContent;", "pluralTemplates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$PluralTemplates;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$SubHeadingContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$PluralTemplates;)V", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSelectGuestButton", "getSubHeadingContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$SubHeadingContent;", "getPluralTemplates", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent$PluralTemplates;", "insertGuestTemplateCopyText", "guestTemplate", "", "insertPluralCopyText", "plural", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ScreenContent {

        @NotNull
        private static final String GUEST_TEMPLATE = "{guestTemplate}";

        @NotNull
        private static final String PLURAL = "{plural}";

        @NotNull
        private final TextWithAccessibility heading;

        @NotNull
        private final PluralTemplates pluralTemplates;

        @NotNull
        private final TextWithAccessibility selectGuestButton;

        @NotNull
        private final SubHeadingContent subHeadingContent;

        public ScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull SubHeadingContent subHeadingContent, @NotNull PluralTemplates pluralTemplates) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "selectGuestButton");
            Intrinsics.checkNotNullParameter(subHeadingContent, "subHeadingContent");
            Intrinsics.checkNotNullParameter(pluralTemplates, "pluralTemplates");
            this.heading = textWithAccessibility;
            this.selectGuestButton = textWithAccessibility2;
            this.subHeadingContent = subHeadingContent;
            this.pluralTemplates = pluralTemplates;
        }

        public static /* synthetic */ ScreenContent copy$default(ScreenContent screenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, SubHeadingContent subHeadingContent, PluralTemplates pluralTemplates, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = screenContent.heading;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = screenContent.selectGuestButton;
            }
            if ((i & 4) != 0) {
                subHeadingContent = screenContent.subHeadingContent;
            }
            if ((i & 8) != 0) {
                pluralTemplates = screenContent.pluralTemplates;
            }
            return screenContent.copy(textWithAccessibility, textWithAccessibility2, subHeadingContent, pluralTemplates);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getSelectGuestButton() {
            return this.selectGuestButton;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final SubHeadingContent getSubHeadingContent() {
            return this.subHeadingContent;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PluralTemplates getPluralTemplates() {
            return this.pluralTemplates;
        }

        @NotNull
        public final ScreenContent copy(@NotNull TextWithAccessibility heading, @NotNull TextWithAccessibility selectGuestButton, @NotNull SubHeadingContent subHeadingContent, @NotNull PluralTemplates pluralTemplates) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(selectGuestButton, "selectGuestButton");
            Intrinsics.checkNotNullParameter(subHeadingContent, "subHeadingContent");
            Intrinsics.checkNotNullParameter(pluralTemplates, "pluralTemplates");
            return new ScreenContent(heading, selectGuestButton, subHeadingContent, pluralTemplates);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScreenContent)) {
                return false;
            }
            ScreenContent screenContent = (ScreenContent) other;
            return Intrinsics.areEqual(this.heading, screenContent.heading) && Intrinsics.areEqual(this.selectGuestButton, screenContent.selectGuestButton) && Intrinsics.areEqual(this.subHeadingContent, screenContent.subHeadingContent) && Intrinsics.areEqual(this.pluralTemplates, screenContent.pluralTemplates);
        }

        @NotNull
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @NotNull
        public final PluralTemplates getPluralTemplates() {
            return this.pluralTemplates;
        }

        @NotNull
        public final TextWithAccessibility getSelectGuestButton() {
            return this.selectGuestButton;
        }

        @NotNull
        public final SubHeadingContent getSubHeadingContent() {
            return this.subHeadingContent;
        }

        public int hashCode() {
            return (((((this.heading.hashCode() * 31) + this.selectGuestButton.hashCode()) * 31) + this.subHeadingContent.hashCode()) * 31) + this.pluralTemplates.hashCode();
        }

        @NotNull
        public final TextWithAccessibility insertGuestTemplateCopyText(@NotNull String guestTemplate, @NotNull TextWithAccessibility selectGuestButton) {
            Intrinsics.checkNotNullParameter(guestTemplate, "guestTemplate");
            Intrinsics.checkNotNullParameter(selectGuestButton, "selectGuestButton");
            return new TextWithAccessibility(StringsKt.replace$default(selectGuestButton.getText(), GUEST_TEMPLATE, guestTemplate, false, 4, (Object) null), StringsKt.replace$default(selectGuestButton.getAccessibilityText(), GUEST_TEMPLATE, guestTemplate, false, 4, (Object) null));
        }

        @NotNull
        public final TextWithAccessibility insertPluralCopyText(@NotNull String plural, @NotNull TextWithAccessibility selectGuestButton) {
            Intrinsics.checkNotNullParameter(plural, "plural");
            Intrinsics.checkNotNullParameter(selectGuestButton, "selectGuestButton");
            return new TextWithAccessibility(StringsKt.replace$default(selectGuestButton.getText(), PLURAL, plural, false, 4, (Object) null), StringsKt.replace$default(selectGuestButton.getAccessibilityText(), PLURAL, plural, false, 4, (Object) null));
        }

        @NotNull
        public String toString() {
            return "ScreenContent(heading=" + this.heading + ", selectGuestButton=" + this.selectGuestButton + ", subHeadingContent=" + this.subHeadingContent + ", pluralTemplates=" + this.pluralTemplates + ")";
        }

        public /* synthetic */ ScreenContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, SubHeadingContent subHeadingContent, PluralTemplates pluralTemplates, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 8) != 0) {
                pluralTemplates = new PluralTemplates(null, null, null, null, 15, null);
            }
            this(textWithAccessibility, textWithAccessibility2, subHeadingContent, pluralTemplates);
        }
    }

    public /* synthetic */ OrionJamPurchaseModalScreenContent(ScreenContent screenContent, ScreenContent screenContent2, ScreenContent screenContent3, TextWithAccessibility textWithAccessibility, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenContent, screenContent2, screenContent3, (i & 8) != 0 ? new TextWithAccessibility("Loading...", "Loading...") : textWithAccessibility, (i & 16) != 0 ? "Error" : str, (i & 32) != 0 ? "Something went wrong" : str2);
    }
}
