package com.disney.wdpro.mmdp.data.repositories.content.landing;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;", "", "title", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "subtitle", "listItems", "", "disclaimer", "ctaButton", "noNfcDialogContent", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent$MmdpNoNfcDialogContent;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent$MmdpNoNfcDialogContent;)V", "getTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getSubtitle", "getListItems", "()Ljava/util/List;", "getDisclaimer", "getCtaButton", "getNoNfcDialogContent", "()Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent$MmdpNoNfcDialogContent;", "component1", "component2", "component3", "component4", "component5", "component6", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "", "MmdpNoNfcDialogContent", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpLandingScreenContent {

    @NotNull
    private final MmdpAccessibilityText ctaButton;

    @NotNull
    private final MmdpAccessibilityText disclaimer;

    @NotNull
    private final List<MmdpAccessibilityText> listItems;

    @NotNull
    private final MmdpNoNfcDialogContent noNfcDialogContent;

    @NotNull
    private final MmdpAccessibilityText subtitle;

    @NotNull
    private final MmdpAccessibilityText title;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent$MmdpNoNfcDialogContent;", "", "message", "", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getCtaText", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MmdpNoNfcDialogContent {

        @NotNull
        private final String ctaText;

        @NotNull
        private final String message;

        public MmdpNoNfcDialogContent(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(str2, "ctaText");
            this.message = str;
            this.ctaText = str2;
        }

        public static /* synthetic */ MmdpNoNfcDialogContent copy$default(MmdpNoNfcDialogContent mmdpNoNfcDialogContent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mmdpNoNfcDialogContent.message;
            }
            if ((i & 2) != 0) {
                str2 = mmdpNoNfcDialogContent.ctaText;
            }
            return mmdpNoNfcDialogContent.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final MmdpNoNfcDialogContent copy(@NotNull String message, @NotNull String ctaText) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(ctaText, "ctaText");
            return new MmdpNoNfcDialogContent(message, ctaText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpNoNfcDialogContent)) {
                return false;
            }
            MmdpNoNfcDialogContent mmdpNoNfcDialogContent = (MmdpNoNfcDialogContent) other;
            return Intrinsics.areEqual(this.message, mmdpNoNfcDialogContent.message) && Intrinsics.areEqual(this.ctaText, mmdpNoNfcDialogContent.ctaText);
        }

        @NotNull
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.ctaText.hashCode();
        }

        @NotNull
        public String toString() {
            return "MmdpNoNfcDialogContent(message=" + this.message + ", ctaText=" + this.ctaText + ")";
        }
    }

    public MmdpLandingScreenContent(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull List<MmdpAccessibilityText> list, @NotNull MmdpAccessibilityText mmdpAccessibilityText3, @NotNull MmdpAccessibilityText mmdpAccessibilityText4, @NotNull MmdpNoNfcDialogContent mmdpNoNfcDialogContent) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "title");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "subtitle");
        Intrinsics.checkNotNullParameter(list, "listItems");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText3, "disclaimer");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText4, "ctaButton");
        Intrinsics.checkNotNullParameter(mmdpNoNfcDialogContent, "noNfcDialogContent");
        this.title = mmdpAccessibilityText;
        this.subtitle = mmdpAccessibilityText2;
        this.listItems = list;
        this.disclaimer = mmdpAccessibilityText3;
        this.ctaButton = mmdpAccessibilityText4;
        this.noNfcDialogContent = mmdpNoNfcDialogContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpLandingScreenContent copy$default(MmdpLandingScreenContent mmdpLandingScreenContent, MmdpAccessibilityText mmdpAccessibilityText, MmdpAccessibilityText mmdpAccessibilityText2, List list, MmdpAccessibilityText mmdpAccessibilityText3, MmdpAccessibilityText mmdpAccessibilityText4, MmdpNoNfcDialogContent mmdpNoNfcDialogContent, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpLandingScreenContent.title;
        }
        if ((i & 2) != 0) {
            mmdpAccessibilityText2 = mmdpLandingScreenContent.subtitle;
        }
        if ((i & 4) != 0) {
            list = mmdpLandingScreenContent.listItems;
        }
        if ((i & 8) != 0) {
            mmdpAccessibilityText3 = mmdpLandingScreenContent.disclaimer;
        }
        if ((i & 16) != 0) {
            mmdpAccessibilityText4 = mmdpLandingScreenContent.ctaButton;
        }
        if ((i & 32) != 0) {
            mmdpNoNfcDialogContent = mmdpLandingScreenContent.noNfcDialogContent;
        }
        MmdpAccessibilityText mmdpAccessibilityText5 = mmdpAccessibilityText4;
        MmdpNoNfcDialogContent mmdpNoNfcDialogContent2 = mmdpNoNfcDialogContent;
        return mmdpLandingScreenContent.copy(mmdpAccessibilityText, mmdpAccessibilityText2, list, mmdpAccessibilityText3, mmdpAccessibilityText5, mmdpNoNfcDialogContent2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpAccessibilityText getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final List<MmdpAccessibilityText> component3() {
        return this.listItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MmdpAccessibilityText getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MmdpAccessibilityText getCtaButton() {
        return this.ctaButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MmdpNoNfcDialogContent getNoNfcDialogContent() {
        return this.noNfcDialogContent;
    }

    @NotNull
    public final MmdpLandingScreenContent copy(@NotNull MmdpAccessibilityText title, @NotNull MmdpAccessibilityText subtitle, @NotNull List<MmdpAccessibilityText> listItems, @NotNull MmdpAccessibilityText disclaimer, @NotNull MmdpAccessibilityText ctaButton, @NotNull MmdpNoNfcDialogContent noNfcDialogContent) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        Intrinsics.checkNotNullParameter(noNfcDialogContent, "noNfcDialogContent");
        return new MmdpLandingScreenContent(title, subtitle, listItems, disclaimer, ctaButton, noNfcDialogContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpLandingScreenContent)) {
            return false;
        }
        MmdpLandingScreenContent mmdpLandingScreenContent = (MmdpLandingScreenContent) other;
        return Intrinsics.areEqual(this.title, mmdpLandingScreenContent.title) && Intrinsics.areEqual(this.subtitle, mmdpLandingScreenContent.subtitle) && Intrinsics.areEqual(this.listItems, mmdpLandingScreenContent.listItems) && Intrinsics.areEqual(this.disclaimer, mmdpLandingScreenContent.disclaimer) && Intrinsics.areEqual(this.ctaButton, mmdpLandingScreenContent.ctaButton) && Intrinsics.areEqual(this.noNfcDialogContent, mmdpLandingScreenContent.noNfcDialogContent);
    }

    @NotNull
    public final MmdpAccessibilityText getCtaButton() {
        return this.ctaButton;
    }

    @NotNull
    public final MmdpAccessibilityText getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final List<MmdpAccessibilityText> getListItems() {
        return this.listItems;
    }

    @NotNull
    public final MmdpNoNfcDialogContent getNoNfcDialogContent() {
        return this.noNfcDialogContent;
    }

    @NotNull
    public final MmdpAccessibilityText getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final MmdpAccessibilityText getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.listItems.hashCode()) * 31) + this.disclaimer.hashCode()) * 31) + this.ctaButton.hashCode()) * 31) + this.noNfcDialogContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpLandingScreenContent(title=" + this.title + ", subtitle=" + this.subtitle + ", listItems=" + this.listItems + ", disclaimer=" + this.disclaimer + ", ctaButton=" + this.ctaButton + ", noNfcDialogContent=" + this.noNfcDialogContent + ")";
    }
}
