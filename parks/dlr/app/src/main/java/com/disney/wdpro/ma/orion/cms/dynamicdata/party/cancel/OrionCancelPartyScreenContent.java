package com.disney.wdpro.ma.orion.cms.dynamicdata.party.cancel;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBanner;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001;Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\"\u001a\u00020\nH\u0016J\b\u0010#\u001a\u00020\nH\u0016J\b\u0010$\u001a\u00020\u0003H\u0016J\b\u0010%\u001a\u00020\u0003H\u0016J\b\u0010&\u001a\u00020\u0003H\u0016J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006<"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartyAccessibilityScreenContent;", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loader", "productCancellationCallOut", "selectAllCta", "selectedPartySectionTitle", "unSelectedPartySectionTitle", "selectGuestActionAccessibility", "", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "continueCTA", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent$ErrorBanners;", "genieProductText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent$ErrorBanners;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoader", "getProductCancellationCallOut", "getSelectAllCta", "getSelectedPartySectionTitle", "getUnSelectedPartySectionTitle", "getSelectGuestActionAccessibility", "()Ljava/lang/String;", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getContinueCTA", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent$ErrorBanners;", "getGenieProductText", "getGuestAddedAnnouncement", "getGuestRemovedAnnouncement", "getSelectPartyTitle", "getUnSelectedPartyTitle", "getNoGuestsSelectedTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ErrorBanners", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCancelPartyScreenContent implements OrionPartyAccessibilityScreenContent {

    @NotNull
    private final TextWithAccessibility continueCTA;

    @NotNull
    private final ErrorBanners errorBanners;

    @NotNull
    private final TextWithAccessibility genieProductText;

    @NotNull
    private final String guestAddedAccessibilityAnnouncement;

    @NotNull
    private final String guestRemovedAccessibilityAnnouncement;

    @NotNull
    private final TextWithAccessibility loader;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final TextWithAccessibility productCancellationCallOut;

    @NotNull
    private final TextWithAccessibility selectAllCta;

    @NotNull
    private final String selectGuestActionAccessibility;

    @NotNull
    private final TextWithAccessibility selectedPartySectionTitle;

    @NotNull
    private final TextWithAccessibility unSelectedPartySectionTitle;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/cancel/OrionCancelPartyScreenContent$ErrorBanners;", "", "cancelFailure", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;)V", "getCancelFailure", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @NotNull
        private final OrionErrorBanner cancelFailure;

        public ErrorBanners(@NotNull OrionErrorBanner orionErrorBanner) {
            Intrinsics.checkNotNullParameter(orionErrorBanner, "cancelFailure");
            this.cancelFailure = orionErrorBanner;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, OrionErrorBanner orionErrorBanner, int i, Object obj) {
            if ((i & 1) != 0) {
                orionErrorBanner = errorBanners.cancelFailure;
            }
            return errorBanners.copy(orionErrorBanner);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionErrorBanner getCancelFailure() {
            return this.cancelFailure;
        }

        @NotNull
        public final ErrorBanners copy(@NotNull OrionErrorBanner cancelFailure) {
            Intrinsics.checkNotNullParameter(cancelFailure, "cancelFailure");
            return new ErrorBanners(cancelFailure);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorBanners) && Intrinsics.areEqual(this.cancelFailure, ((ErrorBanners) other).cancelFailure);
        }

        @NotNull
        public final OrionErrorBanner getCancelFailure() {
            return this.cancelFailure;
        }

        public int hashCode() {
            return this.cancelFailure.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(cancelFailure=" + this.cancelFailure + ")";
        }
    }

    public OrionCancelPartyScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull ErrorBanners errorBanners, @NotNull TextWithAccessibility textWithAccessibility8) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loader");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "productCancellationCallOut");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "selectAllCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "unSelectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(str, "selectGuestActionAccessibility");
        Intrinsics.checkNotNullParameter(str2, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(str3, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "continueCTA");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "genieProductText");
        this.pageTitle = textWithAccessibility;
        this.loader = textWithAccessibility2;
        this.productCancellationCallOut = textWithAccessibility3;
        this.selectAllCta = textWithAccessibility4;
        this.selectedPartySectionTitle = textWithAccessibility5;
        this.unSelectedPartySectionTitle = textWithAccessibility6;
        this.selectGuestActionAccessibility = str;
        this.guestAddedAccessibilityAnnouncement = str2;
        this.guestRemovedAccessibilityAnnouncement = str3;
        this.continueCTA = textWithAccessibility7;
        this.errorBanners = errorBanners;
        this.genieProductText = textWithAccessibility8;
    }

    public static /* synthetic */ OrionCancelPartyScreenContent copy$default(OrionCancelPartyScreenContent orionCancelPartyScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, String str, String str2, String str3, TextWithAccessibility textWithAccessibility7, ErrorBanners errorBanners, TextWithAccessibility textWithAccessibility8, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionCancelPartyScreenContent.pageTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionCancelPartyScreenContent.loader;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionCancelPartyScreenContent.productCancellationCallOut;
        }
        if ((i & 8) != 0) {
            textWithAccessibility4 = orionCancelPartyScreenContent.selectAllCta;
        }
        if ((i & 16) != 0) {
            textWithAccessibility5 = orionCancelPartyScreenContent.selectedPartySectionTitle;
        }
        if ((i & 32) != 0) {
            textWithAccessibility6 = orionCancelPartyScreenContent.unSelectedPartySectionTitle;
        }
        if ((i & 64) != 0) {
            str = orionCancelPartyScreenContent.selectGuestActionAccessibility;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str2 = orionCancelPartyScreenContent.guestAddedAccessibilityAnnouncement;
        }
        if ((i & 256) != 0) {
            str3 = orionCancelPartyScreenContent.guestRemovedAccessibilityAnnouncement;
        }
        if ((i & 512) != 0) {
            textWithAccessibility7 = orionCancelPartyScreenContent.continueCTA;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            errorBanners = orionCancelPartyScreenContent.errorBanners;
        }
        if ((i & 2048) != 0) {
            textWithAccessibility8 = orionCancelPartyScreenContent.genieProductText;
        }
        ErrorBanners errorBanners2 = errorBanners;
        TextWithAccessibility textWithAccessibility9 = textWithAccessibility8;
        String str4 = str3;
        TextWithAccessibility textWithAccessibility10 = textWithAccessibility7;
        String str5 = str;
        String str6 = str2;
        TextWithAccessibility textWithAccessibility11 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility12 = textWithAccessibility6;
        return orionCancelPartyScreenContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility11, textWithAccessibility12, str5, str6, str4, textWithAccessibility10, errorBanners2, textWithAccessibility9);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getGenieProductText() {
        return this.genieProductText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getProductCancellationCallOut() {
        return this.productCancellationCallOut;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getSelectedPartySectionTitle() {
        return this.selectedPartySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getUnSelectedPartySectionTitle() {
        return this.unSelectedPartySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSelectGuestActionAccessibility() {
        return this.selectGuestActionAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final OrionCancelPartyScreenContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull TextWithAccessibility loader, @NotNull TextWithAccessibility productCancellationCallOut, @NotNull TextWithAccessibility selectAllCta, @NotNull TextWithAccessibility selectedPartySectionTitle, @NotNull TextWithAccessibility unSelectedPartySectionTitle, @NotNull String selectGuestActionAccessibility, @NotNull String guestAddedAccessibilityAnnouncement, @NotNull String guestRemovedAccessibilityAnnouncement, @NotNull TextWithAccessibility continueCTA, @NotNull ErrorBanners errorBanners, @NotNull TextWithAccessibility genieProductText) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(productCancellationCallOut, "productCancellationCallOut");
        Intrinsics.checkNotNullParameter(selectAllCta, "selectAllCta");
        Intrinsics.checkNotNullParameter(selectedPartySectionTitle, "selectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(unSelectedPartySectionTitle, "unSelectedPartySectionTitle");
        Intrinsics.checkNotNullParameter(selectGuestActionAccessibility, "selectGuestActionAccessibility");
        Intrinsics.checkNotNullParameter(guestAddedAccessibilityAnnouncement, "guestAddedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(guestRemovedAccessibilityAnnouncement, "guestRemovedAccessibilityAnnouncement");
        Intrinsics.checkNotNullParameter(continueCTA, "continueCTA");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(genieProductText, "genieProductText");
        return new OrionCancelPartyScreenContent(pageTitle, loader, productCancellationCallOut, selectAllCta, selectedPartySectionTitle, unSelectedPartySectionTitle, selectGuestActionAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, continueCTA, errorBanners, genieProductText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCancelPartyScreenContent)) {
            return false;
        }
        OrionCancelPartyScreenContent orionCancelPartyScreenContent = (OrionCancelPartyScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionCancelPartyScreenContent.pageTitle) && Intrinsics.areEqual(this.loader, orionCancelPartyScreenContent.loader) && Intrinsics.areEqual(this.productCancellationCallOut, orionCancelPartyScreenContent.productCancellationCallOut) && Intrinsics.areEqual(this.selectAllCta, orionCancelPartyScreenContent.selectAllCta) && Intrinsics.areEqual(this.selectedPartySectionTitle, orionCancelPartyScreenContent.selectedPartySectionTitle) && Intrinsics.areEqual(this.unSelectedPartySectionTitle, orionCancelPartyScreenContent.unSelectedPartySectionTitle) && Intrinsics.areEqual(this.selectGuestActionAccessibility, orionCancelPartyScreenContent.selectGuestActionAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, orionCancelPartyScreenContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, orionCancelPartyScreenContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.continueCTA, orionCancelPartyScreenContent.continueCTA) && Intrinsics.areEqual(this.errorBanners, orionCancelPartyScreenContent.errorBanners) && Intrinsics.areEqual(this.genieProductText, orionCancelPartyScreenContent.genieProductText);
    }

    @NotNull
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final TextWithAccessibility getGenieProductText() {
        return this.genieProductText;
    }

    @NotNull
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public String getGuestAddedAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @NotNull
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public String getGuestRemovedAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final TextWithAccessibility getLoader() {
        return this.loader;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getNoGuestsSelectedTitle() {
        return new TextWithAccessibility("Friends and Family", (String) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final TextWithAccessibility getProductCancellationCallOut() {
        return this.productCancellationCallOut;
    }

    @NotNull
    public final TextWithAccessibility getSelectAllCta() {
        return this.selectAllCta;
    }

    @NotNull
    public final String getSelectGuestActionAccessibility() {
        return this.selectGuestActionAccessibility;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getSelectPartyTitle() {
        return this.selectedPartySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartySectionTitle() {
        return this.selectedPartySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getUnSelectedPartySectionTitle() {
        return this.unSelectedPartySectionTitle;
    }

    @Override // com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartyAccessibilityScreenContent
    @NotNull
    public TextWithAccessibility getUnSelectedPartyTitle() {
        return this.unSelectedPartySectionTitle;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.pageTitle.hashCode() * 31) + this.loader.hashCode()) * 31) + this.productCancellationCallOut.hashCode()) * 31) + this.selectAllCta.hashCode()) * 31) + this.selectedPartySectionTitle.hashCode()) * 31) + this.unSelectedPartySectionTitle.hashCode()) * 31) + this.selectGuestActionAccessibility.hashCode()) * 31) + this.guestAddedAccessibilityAnnouncement.hashCode()) * 31) + this.guestRemovedAccessibilityAnnouncement.hashCode()) * 31) + this.continueCTA.hashCode()) * 31) + this.errorBanners.hashCode()) * 31) + this.genieProductText.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCancelPartyScreenContent(pageTitle=" + this.pageTitle + ", loader=" + this.loader + ", productCancellationCallOut=" + this.productCancellationCallOut + ", selectAllCta=" + this.selectAllCta + ", selectedPartySectionTitle=" + this.selectedPartySectionTitle + ", unSelectedPartySectionTitle=" + this.unSelectedPartySectionTitle + ", selectGuestActionAccessibility=" + this.selectGuestActionAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", continueCTA=" + this.continueCTA + ", errorBanners=" + this.errorBanners + ", genieProductText=" + this.genieProductText + ")";
    }
}
