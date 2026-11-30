package com.disney.wdpro.ma.orion.pam.payments.data.content;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\bRSTUVWXYB\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\t\u0010@\u001a\u00020\tHÆ\u0003J\t\u0010A\u001a\u00020\u000bHÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0010HÆ\u0003J\t\u0010E\u001a\u00020\u0012HÆ\u0003J\t\u0010F\u001a\u00020\u0014HÆ\u0003J\t\u0010G\u001a\u00020\u0016HÆ\u0003J\t\u0010H\u001a\u00020\u0018HÆ\u0003J\t\u0010I\u001a\u00020\u001aHÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u001dHÆ\u0003J©\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001J\u0013\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010P\u001a\u00020\u0016HÖ\u0001J\t\u0010Q\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010!R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010!R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "", "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "contactInfoTitle", "cardOnFileSection", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection;", "priceBreakdownSection", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PriceBreakDownSection;", "disclaimer", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$Disclaimer;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPaymentTextWithIcon;", "otherPaymentMethodCta", "supportedPaymentMethods", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$SupportedCards;", "errors", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PaymentErrors;", "fullScreenLoaders", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$FullScreenLoaders;", "secondsBeforeExpiryToShowWarning", "", "orderReviewDialogs", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialogs;", "oneClickGeniePlusExpiry", "", "purchaseCta", "closeCtaAccessibility", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$Disclaimer;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPaymentTextWithIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$SupportedCards;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PaymentErrors;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$FullScreenLoaders;ILcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialogs;JLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "getContactInfoTitle", "getCardOnFileSection", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection;", "getPriceBreakdownSection", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PriceBreakDownSection;", "getDisclaimer", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$Disclaimer;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPaymentTextWithIcon;", "getOtherPaymentMethodCta", "getSupportedPaymentMethods", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$SupportedCards;", "getErrors", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PaymentErrors;", "getFullScreenLoaders", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$FullScreenLoaders;", "getSecondsBeforeExpiryToShowWarning", "()I", "getOrderReviewDialogs", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialogs;", "getOneClickGeniePlusExpiry", "()J", "getPurchaseCta", "getCloseCtaAccessibility", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "", "other", "hashCode", "toString", "CardOnFileSection", "PriceBreakDownSection", "Disclaimer", "SupportedCards", "PaymentErrors", "FullScreenLoaders", "OrderReviewDialogs", "OrderReviewDialog", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamOneClickPaymentScreenContent {
    public static final int $stable = 8;

    @NotNull
    private final CardOnFileSection cardOnFileSection;

    @NotNull
    private final String closeCtaAccessibility;

    @NotNull
    private final TextWithAccessibility contactInfoTitle;

    @NotNull
    private final Disclaimer disclaimer;

    @NotNull
    private final PaymentErrors errors;

    @NotNull
    private final FullScreenLoaders fullScreenLoaders;

    @NotNull
    private final TextWithAccessibility loaderText;
    private final long oneClickGeniePlusExpiry;

    @NotNull
    private final OrderReviewDialogs orderReviewDialogs;

    @NotNull
    private final TextWithAccessibility otherPaymentMethodCta;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final PriceBreakDownSection priceBreakdownSection;

    @NotNull
    private final TextWithAccessibility purchaseCta;
    private final int secondsBeforeExpiryToShowWarning;

    @NotNull
    private final OrionPaymentTextWithIcon sponsoredCard;

    @NotNull
    private final SupportedCards supportedPaymentMethods;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$Disclaimer;", "", "nonClickableText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "clickableText", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getNonClickableText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getClickableText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disclaimer {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility clickableText;

        @NotNull
        private final TextWithAccessibility nonClickableText;

        public Disclaimer(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "nonClickableText");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "clickableText");
            this.nonClickableText = textWithAccessibility;
            this.clickableText = textWithAccessibility2;
        }

        public static /* synthetic */ Disclaimer copy$default(Disclaimer disclaimer, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = disclaimer.nonClickableText;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = disclaimer.clickableText;
            }
            return disclaimer.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getNonClickableText() {
            return this.nonClickableText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getClickableText() {
            return this.clickableText;
        }

        @NotNull
        public final Disclaimer copy(@NotNull TextWithAccessibility nonClickableText, @NotNull TextWithAccessibility clickableText) {
            Intrinsics.checkNotNullParameter(nonClickableText, "nonClickableText");
            Intrinsics.checkNotNullParameter(clickableText, "clickableText");
            return new Disclaimer(nonClickableText, clickableText);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.areEqual(this.nonClickableText, disclaimer.nonClickableText) && Intrinsics.areEqual(this.clickableText, disclaimer.clickableText);
        }

        @NotNull
        public final TextWithAccessibility getClickableText() {
            return this.clickableText;
        }

        @NotNull
        public final TextWithAccessibility getNonClickableText() {
            return this.nonClickableText;
        }

        public int hashCode() {
            return (this.nonClickableText.hashCode() * 31) + this.clickableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(nonClickableText=" + this.nonClickableText + ", clickableText=" + this.clickableText + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$FullScreenLoaders;", "", "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "assets", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAssets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FullScreenLoaders {
        public static final int $stable = 8;

        @NotNull
        private final List<MAAssetType.MALottieAsset> assets;

        @NotNull
        private final TextWithAccessibility text;

        public FullScreenLoaders(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MAAssetType.MALottieAsset> list) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
            Intrinsics.checkNotNullParameter(list, "assets");
            this.text = textWithAccessibility;
            this.assets = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FullScreenLoaders copy$default(FullScreenLoaders fullScreenLoaders, TextWithAccessibility textWithAccessibility, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = fullScreenLoaders.text;
            }
            if ((i & 2) != 0) {
                list = fullScreenLoaders.assets;
            }
            return fullScreenLoaders.copy(textWithAccessibility, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final List<MAAssetType.MALottieAsset> component2() {
            return this.assets;
        }

        @NotNull
        public final FullScreenLoaders copy(@NotNull TextWithAccessibility text, @NotNull List<? extends MAAssetType.MALottieAsset> assets) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(assets, "assets");
            return new FullScreenLoaders(text, assets);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FullScreenLoaders)) {
                return false;
            }
            FullScreenLoaders fullScreenLoaders = (FullScreenLoaders) other;
            return Intrinsics.areEqual(this.text, fullScreenLoaders.text) && Intrinsics.areEqual(this.assets, fullScreenLoaders.assets);
        }

        @NotNull
        public final List<MAAssetType.MALottieAsset> getAssets() {
            return this.assets;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.assets.hashCode();
        }

        @NotNull
        public String toString() {
            return "FullScreenLoaders(text=" + this.text + ", assets=" + this.assets + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;", "", ItineraryHybridActivity.TITlE_PARAM, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "description", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getCta", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderReviewDialog {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility cta;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility title;

        public OrderReviewDialog(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ItineraryHybridActivity.TITlE_PARAM);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "description");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "cta");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.cta = textWithAccessibility3;
        }

        public static /* synthetic */ OrderReviewDialog copy$default(OrderReviewDialog orderReviewDialog, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orderReviewDialog.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orderReviewDialog.description;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = orderReviewDialog.cta;
            }
            return orderReviewDialog.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        public final OrderReviewDialog copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility cta) {
            Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(cta, "cta");
            return new OrderReviewDialog(title, description, cta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderReviewDialog)) {
                return false;
            }
            OrderReviewDialog orderReviewDialog = (OrderReviewDialog) other;
            return Intrinsics.areEqual(this.title, orderReviewDialog.title) && Intrinsics.areEqual(this.description, orderReviewDialog.description) && Intrinsics.areEqual(this.cta, orderReviewDialog.cta);
        }

        @NotNull
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.cta.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderReviewDialog(title=" + this.title + ", description=" + this.description + ", cta=" + this.cta + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialogs;", "", "warning", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;", "expired", "bookingFailure", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;)V", "getWarning", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$OrderReviewDialog;", "getExpired", "getBookingFailure", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderReviewDialogs {
        public static final int $stable = 8;

        @NotNull
        private final OrderReviewDialog bookingFailure;

        @NotNull
        private final OrderReviewDialog expired;

        @NotNull
        private final OrderReviewDialog warning;

        public OrderReviewDialogs(@NotNull OrderReviewDialog orderReviewDialog, @NotNull OrderReviewDialog orderReviewDialog2, @NotNull OrderReviewDialog orderReviewDialog3) {
            Intrinsics.checkNotNullParameter(orderReviewDialog, "warning");
            Intrinsics.checkNotNullParameter(orderReviewDialog2, "expired");
            Intrinsics.checkNotNullParameter(orderReviewDialog3, "bookingFailure");
            this.warning = orderReviewDialog;
            this.expired = orderReviewDialog2;
            this.bookingFailure = orderReviewDialog3;
        }

        public static /* synthetic */ OrderReviewDialogs copy$default(OrderReviewDialogs orderReviewDialogs, OrderReviewDialog orderReviewDialog, OrderReviewDialog orderReviewDialog2, OrderReviewDialog orderReviewDialog3, int i, Object obj) {
            if ((i & 1) != 0) {
                orderReviewDialog = orderReviewDialogs.warning;
            }
            if ((i & 2) != 0) {
                orderReviewDialog2 = orderReviewDialogs.expired;
            }
            if ((i & 4) != 0) {
                orderReviewDialog3 = orderReviewDialogs.bookingFailure;
            }
            return orderReviewDialogs.copy(orderReviewDialog, orderReviewDialog2, orderReviewDialog3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrderReviewDialog getWarning() {
            return this.warning;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrderReviewDialog getExpired() {
            return this.expired;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrderReviewDialog getBookingFailure() {
            return this.bookingFailure;
        }

        @NotNull
        public final OrderReviewDialogs copy(@NotNull OrderReviewDialog warning, @NotNull OrderReviewDialog expired, @NotNull OrderReviewDialog bookingFailure) {
            Intrinsics.checkNotNullParameter(warning, "warning");
            Intrinsics.checkNotNullParameter(expired, "expired");
            Intrinsics.checkNotNullParameter(bookingFailure, "bookingFailure");
            return new OrderReviewDialogs(warning, expired, bookingFailure);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderReviewDialogs)) {
                return false;
            }
            OrderReviewDialogs orderReviewDialogs = (OrderReviewDialogs) other;
            return Intrinsics.areEqual(this.warning, orderReviewDialogs.warning) && Intrinsics.areEqual(this.expired, orderReviewDialogs.expired) && Intrinsics.areEqual(this.bookingFailure, orderReviewDialogs.bookingFailure);
        }

        @NotNull
        public final OrderReviewDialog getBookingFailure() {
            return this.bookingFailure;
        }

        @NotNull
        public final OrderReviewDialog getExpired() {
            return this.expired;
        }

        @NotNull
        public final OrderReviewDialog getWarning() {
            return this.warning;
        }

        public int hashCode() {
            return (((this.warning.hashCode() * 31) + this.expired.hashCode()) * 31) + this.bookingFailure.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderReviewDialogs(warning=" + this.warning + ", expired=" + this.expired + ", bookingFailure=" + this.bookingFailure + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PaymentErrors;", "", "cardPaymentError", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPaymentTextWithIcon;", "generalPaymentError", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPaymentTextWithIcon;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPaymentTextWithIcon;)V", "getCardPaymentError", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPaymentTextWithIcon;", "getGeneralPaymentError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentErrors {
        public static final int $stable = 8;

        @NotNull
        private final OrionPaymentTextWithIcon cardPaymentError;

        @NotNull
        private final OrionPaymentTextWithIcon generalPaymentError;

        public PaymentErrors(@NotNull OrionPaymentTextWithIcon orionPaymentTextWithIcon, @NotNull OrionPaymentTextWithIcon orionPaymentTextWithIcon2) {
            Intrinsics.checkNotNullParameter(orionPaymentTextWithIcon, "cardPaymentError");
            Intrinsics.checkNotNullParameter(orionPaymentTextWithIcon2, "generalPaymentError");
            this.cardPaymentError = orionPaymentTextWithIcon;
            this.generalPaymentError = orionPaymentTextWithIcon2;
        }

        public static /* synthetic */ PaymentErrors copy$default(PaymentErrors paymentErrors, OrionPaymentTextWithIcon orionPaymentTextWithIcon, OrionPaymentTextWithIcon orionPaymentTextWithIcon2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionPaymentTextWithIcon = paymentErrors.cardPaymentError;
            }
            if ((i & 2) != 0) {
                orionPaymentTextWithIcon2 = paymentErrors.generalPaymentError;
            }
            return paymentErrors.copy(orionPaymentTextWithIcon, orionPaymentTextWithIcon2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionPaymentTextWithIcon getCardPaymentError() {
            return this.cardPaymentError;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionPaymentTextWithIcon getGeneralPaymentError() {
            return this.generalPaymentError;
        }

        @NotNull
        public final PaymentErrors copy(@NotNull OrionPaymentTextWithIcon cardPaymentError, @NotNull OrionPaymentTextWithIcon generalPaymentError) {
            Intrinsics.checkNotNullParameter(cardPaymentError, "cardPaymentError");
            Intrinsics.checkNotNullParameter(generalPaymentError, "generalPaymentError");
            return new PaymentErrors(cardPaymentError, generalPaymentError);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentErrors)) {
                return false;
            }
            PaymentErrors paymentErrors = (PaymentErrors) other;
            return Intrinsics.areEqual(this.cardPaymentError, paymentErrors.cardPaymentError) && Intrinsics.areEqual(this.generalPaymentError, paymentErrors.generalPaymentError);
        }

        @NotNull
        public final OrionPaymentTextWithIcon getCardPaymentError() {
            return this.cardPaymentError;
        }

        @NotNull
        public final OrionPaymentTextWithIcon getGeneralPaymentError() {
            return this.generalPaymentError;
        }

        public int hashCode() {
            return (this.cardPaymentError.hashCode() * 31) + this.generalPaymentError.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentErrors(cardPaymentError=" + this.cardPaymentError + ", generalPaymentError=" + this.generalPaymentError + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PriceBreakDownSection;", "", "subTotalLabel", "", "subTotalAccessibility", "salesTaxLabel", "salesTaxAccessibility", "totalLabel", "totalAccessibility", "currency", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubTotalLabel", "()Ljava/lang/String;", "getSalesTaxLabel", "getTotalLabel", "getCurrency", "getSubTotalAccessibility", "amount", "getSalesTaxAccessibility", "formatTotalAmount", "getTotalAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PriceBreakDownSection {
        public static final int $stable = 0;

        @NotNull
        private static final String AMOUNT_PLACEHOLDER = "{amount}";

        @Nullable
        private final String currency;

        @NotNull
        private final String salesTaxAccessibility;

        @NotNull
        private final String salesTaxLabel;

        @NotNull
        private final String subTotalAccessibility;

        @NotNull
        private final String subTotalLabel;

        @NotNull
        private final String totalAccessibility;

        @NotNull
        private final String totalLabel;

        public PriceBreakDownSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @Nullable String str7) {
            Intrinsics.checkNotNullParameter(str, "subTotalLabel");
            Intrinsics.checkNotNullParameter(str2, "subTotalAccessibility");
            Intrinsics.checkNotNullParameter(str3, "salesTaxLabel");
            Intrinsics.checkNotNullParameter(str4, "salesTaxAccessibility");
            Intrinsics.checkNotNullParameter(str5, "totalLabel");
            Intrinsics.checkNotNullParameter(str6, "totalAccessibility");
            this.subTotalLabel = str;
            this.subTotalAccessibility = str2;
            this.salesTaxLabel = str3;
            this.salesTaxAccessibility = str4;
            this.totalLabel = str5;
            this.totalAccessibility = str6;
            this.currency = str7;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        private final String getSubTotalAccessibility() {
            return this.subTotalAccessibility;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        private final String getSalesTaxAccessibility() {
            return this.salesTaxAccessibility;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        private final String getTotalAccessibility() {
            return this.totalAccessibility;
        }

        public static /* synthetic */ PriceBreakDownSection copy$default(PriceBreakDownSection priceBreakDownSection, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = priceBreakDownSection.subTotalLabel;
            }
            if ((i & 2) != 0) {
                str2 = priceBreakDownSection.subTotalAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = priceBreakDownSection.salesTaxLabel;
            }
            if ((i & 8) != 0) {
                str4 = priceBreakDownSection.salesTaxAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = priceBreakDownSection.totalLabel;
            }
            if ((i & 32) != 0) {
                str6 = priceBreakDownSection.totalAccessibility;
            }
            if ((i & 64) != 0) {
                str7 = priceBreakDownSection.currency;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return priceBreakDownSection.copy(str, str2, str11, str4, str10, str8, str9);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSubTotalLabel() {
            return this.subTotalLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSalesTaxLabel() {
            return this.salesTaxLabel;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTotalLabel() {
            return this.totalLabel;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        @NotNull
        public final PriceBreakDownSection copy(@NotNull String subTotalLabel, @NotNull String subTotalAccessibility, @NotNull String salesTaxLabel, @NotNull String salesTaxAccessibility, @NotNull String totalLabel, @NotNull String totalAccessibility, @Nullable String currency) {
            Intrinsics.checkNotNullParameter(subTotalLabel, "subTotalLabel");
            Intrinsics.checkNotNullParameter(subTotalAccessibility, "subTotalAccessibility");
            Intrinsics.checkNotNullParameter(salesTaxLabel, "salesTaxLabel");
            Intrinsics.checkNotNullParameter(salesTaxAccessibility, "salesTaxAccessibility");
            Intrinsics.checkNotNullParameter(totalLabel, "totalLabel");
            Intrinsics.checkNotNullParameter(totalAccessibility, "totalAccessibility");
            return new PriceBreakDownSection(subTotalLabel, subTotalAccessibility, salesTaxLabel, salesTaxAccessibility, totalLabel, totalAccessibility, currency);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceBreakDownSection)) {
                return false;
            }
            PriceBreakDownSection priceBreakDownSection = (PriceBreakDownSection) other;
            return Intrinsics.areEqual(this.subTotalLabel, priceBreakDownSection.subTotalLabel) && Intrinsics.areEqual(this.subTotalAccessibility, priceBreakDownSection.subTotalAccessibility) && Intrinsics.areEqual(this.salesTaxLabel, priceBreakDownSection.salesTaxLabel) && Intrinsics.areEqual(this.salesTaxAccessibility, priceBreakDownSection.salesTaxAccessibility) && Intrinsics.areEqual(this.totalLabel, priceBreakDownSection.totalLabel) && Intrinsics.areEqual(this.totalAccessibility, priceBreakDownSection.totalAccessibility) && Intrinsics.areEqual(this.currency, priceBreakDownSection.currency);
        }

        @NotNull
        public final String formatTotalAmount(@NotNull String amount) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            String str = this.currency;
            if (str == null || str.length() == 0) {
                return amount;
            }
            return amount + EADetailsManagerImpl.NAME_SPACER + this.currency;
        }

        @Nullable
        public final String getCurrency() {
            return this.currency;
        }

        @NotNull
        public final String getSalesTaxAccessibility(@NotNull String amount) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            return StringsKt.replace$default(this.salesTaxAccessibility, AMOUNT_PLACEHOLDER, amount, false, 4, (Object) null);
        }

        @NotNull
        public final String getSalesTaxLabel() {
            return this.salesTaxLabel;
        }

        @NotNull
        public final String getSubTotalAccessibility(@NotNull String amount) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            return StringsKt.replace$default(this.subTotalAccessibility, AMOUNT_PLACEHOLDER, amount, false, 4, (Object) null);
        }

        @NotNull
        public final String getSubTotalLabel() {
            return this.subTotalLabel;
        }

        @NotNull
        public final String getTotalAccessibility(@NotNull String amount) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            return StringsKt.replace$default(this.totalAccessibility, AMOUNT_PLACEHOLDER, amount, false, 4, (Object) null);
        }

        @NotNull
        public final String getTotalLabel() {
            return this.totalLabel;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.subTotalLabel.hashCode() * 31) + this.subTotalAccessibility.hashCode()) * 31) + this.salesTaxLabel.hashCode()) * 31) + this.salesTaxAccessibility.hashCode()) * 31) + this.totalLabel.hashCode()) * 31) + this.totalAccessibility.hashCode()) * 31;
            String str = this.currency;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "PriceBreakDownSection(subTotalLabel=" + this.subTotalLabel + ", subTotalAccessibility=" + this.subTotalAccessibility + ", salesTaxLabel=" + this.salesTaxLabel + ", salesTaxAccessibility=" + this.salesTaxAccessibility + ", totalLabel=" + this.totalLabel + ", totalAccessibility=" + this.totalAccessibility + ", currency=" + this.currency + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$SupportedCards;", "", "accessibility", "", "cardAssets", "", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAccessibility", "()Ljava/lang/String;", "getCardAssets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SupportedCards {
        public static final int $stable = 8;

        @NotNull
        private final String accessibility;

        @NotNull
        private final List<MAAssetType> cardAssets;

        public SupportedCards(@NotNull String str, @NotNull List<? extends MAAssetType> list) {
            Intrinsics.checkNotNullParameter(str, "accessibility");
            Intrinsics.checkNotNullParameter(list, "cardAssets");
            this.accessibility = str;
            this.cardAssets = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SupportedCards copy$default(SupportedCards supportedCards, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = supportedCards.accessibility;
            }
            if ((i & 2) != 0) {
                list = supportedCards.cardAssets;
            }
            return supportedCards.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final List<MAAssetType> component2() {
            return this.cardAssets;
        }

        @NotNull
        public final SupportedCards copy(@NotNull String accessibility, @NotNull List<? extends MAAssetType> cardAssets) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(cardAssets, "cardAssets");
            return new SupportedCards(accessibility, cardAssets);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SupportedCards)) {
                return false;
            }
            SupportedCards supportedCards = (SupportedCards) other;
            return Intrinsics.areEqual(this.accessibility, supportedCards.accessibility) && Intrinsics.areEqual(this.cardAssets, supportedCards.cardAssets);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final List<MAAssetType> getCardAssets() {
            return this.cardAssets;
        }

        public int hashCode() {
            return (this.accessibility.hashCode() * 31) + this.cardAssets.hashCode();
        }

        @NotNull
        public String toString() {
            return "SupportedCards(accessibility=" + this.accessibility + ", cardAssets=" + this.cardAssets + ")";
        }
    }

    public OrionPamOneClickPaymentScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull CardOnFileSection cardOnFileSection, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull Disclaimer disclaimer, @NotNull OrionPaymentTextWithIcon orionPaymentTextWithIcon, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull SupportedCards supportedCards, @NotNull PaymentErrors paymentErrors, @NotNull FullScreenLoaders fullScreenLoaders, int i, @NotNull OrderReviewDialogs orderReviewDialogs, long j, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "contactInfoTitle");
        Intrinsics.checkNotNullParameter(cardOnFileSection, "cardOnFileSection");
        Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakdownSection");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(orionPaymentTextWithIcon, "sponsoredCard");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "otherPaymentMethodCta");
        Intrinsics.checkNotNullParameter(supportedCards, "supportedPaymentMethods");
        Intrinsics.checkNotNullParameter(paymentErrors, "errors");
        Intrinsics.checkNotNullParameter(fullScreenLoaders, "fullScreenLoaders");
        Intrinsics.checkNotNullParameter(orderReviewDialogs, "orderReviewDialogs");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "purchaseCta");
        Intrinsics.checkNotNullParameter(str, "closeCtaAccessibility");
        this.pageTitle = textWithAccessibility;
        this.loaderText = textWithAccessibility2;
        this.contactInfoTitle = textWithAccessibility3;
        this.cardOnFileSection = cardOnFileSection;
        this.priceBreakdownSection = priceBreakDownSection;
        this.disclaimer = disclaimer;
        this.sponsoredCard = orionPaymentTextWithIcon;
        this.otherPaymentMethodCta = textWithAccessibility4;
        this.supportedPaymentMethods = supportedCards;
        this.errors = paymentErrors;
        this.fullScreenLoaders = fullScreenLoaders;
        this.secondsBeforeExpiryToShowWarning = i;
        this.orderReviewDialogs = orderReviewDialogs;
        this.oneClickGeniePlusExpiry = j;
        this.purchaseCta = textWithAccessibility5;
        this.closeCtaAccessibility = str;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final PaymentErrors getErrors() {
        return this.errors;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final FullScreenLoaders getFullScreenLoaders() {
        return this.fullScreenLoaders;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getSecondsBeforeExpiryToShowWarning() {
        return this.secondsBeforeExpiryToShowWarning;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrderReviewDialogs getOrderReviewDialogs() {
        return this.orderReviewDialogs;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getOneClickGeniePlusExpiry() {
        return this.oneClickGeniePlusExpiry;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TextWithAccessibility getPurchaseCta() {
        return this.purchaseCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getCloseCtaAccessibility() {
        return this.closeCtaAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getContactInfoTitle() {
        return this.contactInfoTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CardOnFileSection getCardOnFileSection() {
        return this.cardOnFileSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PriceBreakDownSection getPriceBreakdownSection() {
        return this.priceBreakdownSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionPaymentTextWithIcon getSponsoredCard() {
        return this.sponsoredCard;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getOtherPaymentMethodCta() {
        return this.otherPaymentMethodCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final SupportedCards getSupportedPaymentMethods() {
        return this.supportedPaymentMethods;
    }

    @NotNull
    public final OrionPamOneClickPaymentScreenContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull TextWithAccessibility loaderText, @NotNull TextWithAccessibility contactInfoTitle, @NotNull CardOnFileSection cardOnFileSection, @NotNull PriceBreakDownSection priceBreakdownSection, @NotNull Disclaimer disclaimer, @NotNull OrionPaymentTextWithIcon sponsoredCard, @NotNull TextWithAccessibility otherPaymentMethodCta, @NotNull SupportedCards supportedPaymentMethods, @NotNull PaymentErrors errors, @NotNull FullScreenLoaders fullScreenLoaders, int secondsBeforeExpiryToShowWarning, @NotNull OrderReviewDialogs orderReviewDialogs, long oneClickGeniePlusExpiry, @NotNull TextWithAccessibility purchaseCta, @NotNull String closeCtaAccessibility) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        Intrinsics.checkNotNullParameter(contactInfoTitle, "contactInfoTitle");
        Intrinsics.checkNotNullParameter(cardOnFileSection, "cardOnFileSection");
        Intrinsics.checkNotNullParameter(priceBreakdownSection, "priceBreakdownSection");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(sponsoredCard, "sponsoredCard");
        Intrinsics.checkNotNullParameter(otherPaymentMethodCta, "otherPaymentMethodCta");
        Intrinsics.checkNotNullParameter(supportedPaymentMethods, "supportedPaymentMethods");
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(fullScreenLoaders, "fullScreenLoaders");
        Intrinsics.checkNotNullParameter(orderReviewDialogs, "orderReviewDialogs");
        Intrinsics.checkNotNullParameter(purchaseCta, "purchaseCta");
        Intrinsics.checkNotNullParameter(closeCtaAccessibility, "closeCtaAccessibility");
        return new OrionPamOneClickPaymentScreenContent(pageTitle, loaderText, contactInfoTitle, cardOnFileSection, priceBreakdownSection, disclaimer, sponsoredCard, otherPaymentMethodCta, supportedPaymentMethods, errors, fullScreenLoaders, secondsBeforeExpiryToShowWarning, orderReviewDialogs, oneClickGeniePlusExpiry, purchaseCta, closeCtaAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamOneClickPaymentScreenContent)) {
            return false;
        }
        OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent = (OrionPamOneClickPaymentScreenContent) other;
        return Intrinsics.areEqual(this.pageTitle, orionPamOneClickPaymentScreenContent.pageTitle) && Intrinsics.areEqual(this.loaderText, orionPamOneClickPaymentScreenContent.loaderText) && Intrinsics.areEqual(this.contactInfoTitle, orionPamOneClickPaymentScreenContent.contactInfoTitle) && Intrinsics.areEqual(this.cardOnFileSection, orionPamOneClickPaymentScreenContent.cardOnFileSection) && Intrinsics.areEqual(this.priceBreakdownSection, orionPamOneClickPaymentScreenContent.priceBreakdownSection) && Intrinsics.areEqual(this.disclaimer, orionPamOneClickPaymentScreenContent.disclaimer) && Intrinsics.areEqual(this.sponsoredCard, orionPamOneClickPaymentScreenContent.sponsoredCard) && Intrinsics.areEqual(this.otherPaymentMethodCta, orionPamOneClickPaymentScreenContent.otherPaymentMethodCta) && Intrinsics.areEqual(this.supportedPaymentMethods, orionPamOneClickPaymentScreenContent.supportedPaymentMethods) && Intrinsics.areEqual(this.errors, orionPamOneClickPaymentScreenContent.errors) && Intrinsics.areEqual(this.fullScreenLoaders, orionPamOneClickPaymentScreenContent.fullScreenLoaders) && this.secondsBeforeExpiryToShowWarning == orionPamOneClickPaymentScreenContent.secondsBeforeExpiryToShowWarning && Intrinsics.areEqual(this.orderReviewDialogs, orionPamOneClickPaymentScreenContent.orderReviewDialogs) && this.oneClickGeniePlusExpiry == orionPamOneClickPaymentScreenContent.oneClickGeniePlusExpiry && Intrinsics.areEqual(this.purchaseCta, orionPamOneClickPaymentScreenContent.purchaseCta) && Intrinsics.areEqual(this.closeCtaAccessibility, orionPamOneClickPaymentScreenContent.closeCtaAccessibility);
    }

    @NotNull
    public final CardOnFileSection getCardOnFileSection() {
        return this.cardOnFileSection;
    }

    @NotNull
    public final String getCloseCtaAccessibility() {
        return this.closeCtaAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getContactInfoTitle() {
        return this.contactInfoTitle;
    }

    @NotNull
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final PaymentErrors getErrors() {
        return this.errors;
    }

    @NotNull
    public final FullScreenLoaders getFullScreenLoaders() {
        return this.fullScreenLoaders;
    }

    @NotNull
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    public final long getOneClickGeniePlusExpiry() {
        return this.oneClickGeniePlusExpiry;
    }

    @NotNull
    public final OrderReviewDialogs getOrderReviewDialogs() {
        return this.orderReviewDialogs;
    }

    @NotNull
    public final TextWithAccessibility getOtherPaymentMethodCta() {
        return this.otherPaymentMethodCta;
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final PriceBreakDownSection getPriceBreakdownSection() {
        return this.priceBreakdownSection;
    }

    @NotNull
    public final TextWithAccessibility getPurchaseCta() {
        return this.purchaseCta;
    }

    public final int getSecondsBeforeExpiryToShowWarning() {
        return this.secondsBeforeExpiryToShowWarning;
    }

    @NotNull
    public final OrionPaymentTextWithIcon getSponsoredCard() {
        return this.sponsoredCard;
    }

    @NotNull
    public final SupportedCards getSupportedPaymentMethods() {
        return this.supportedPaymentMethods;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.pageTitle.hashCode() * 31) + this.loaderText.hashCode()) * 31) + this.contactInfoTitle.hashCode()) * 31) + this.cardOnFileSection.hashCode()) * 31) + this.priceBreakdownSection.hashCode()) * 31) + this.disclaimer.hashCode()) * 31) + this.sponsoredCard.hashCode()) * 31) + this.otherPaymentMethodCta.hashCode()) * 31) + this.supportedPaymentMethods.hashCode()) * 31) + this.errors.hashCode()) * 31) + this.fullScreenLoaders.hashCode()) * 31) + Integer.hashCode(this.secondsBeforeExpiryToShowWarning)) * 31) + this.orderReviewDialogs.hashCode()) * 31) + Long.hashCode(this.oneClickGeniePlusExpiry)) * 31) + this.purchaseCta.hashCode()) * 31) + this.closeCtaAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPamOneClickPaymentScreenContent(pageTitle=" + this.pageTitle + ", loaderText=" + this.loaderText + ", contactInfoTitle=" + this.contactInfoTitle + ", cardOnFileSection=" + this.cardOnFileSection + ", priceBreakdownSection=" + this.priceBreakdownSection + ", disclaimer=" + this.disclaimer + ", sponsoredCard=" + this.sponsoredCard + ", otherPaymentMethodCta=" + this.otherPaymentMethodCta + ", supportedPaymentMethods=" + this.supportedPaymentMethods + ", errors=" + this.errors + ", fullScreenLoaders=" + this.fullScreenLoaders + ", secondsBeforeExpiryToShowWarning=" + this.secondsBeforeExpiryToShowWarning + ", orderReviewDialogs=" + this.orderReviewDialogs + ", oneClickGeniePlusExpiry=" + this.oneClickGeniePlusExpiry + ", purchaseCta=" + this.purchaseCta + ", closeCtaAccessibility=" + this.closeCtaAccessibility + ")";
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002 !B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÂ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÂ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection;", "", "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cardTypes", "", "", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection$CardType;", "cardOnFileAccessibility", "unknownCardFallback", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCardTypes", "()Ljava/util/Map;", "getCardOnFileAccessibility", "cardNumber", "issuerName", "maskedCardNumber", "getCardNumber", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "CardType", "Companion", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CardOnFileSection {

        @NotNull
        private static final String CARD_NUMBER_PLACEHOLDER = "{cardNumber}";

        @NotNull
        private static final String CARD_TYPE_PLACEHOLDER = "{cardTypeAccessibility}";

        @NotNull
        private final String cardOnFileAccessibility;

        @NotNull
        private final Map<String, CardType> cardTypes;

        @NotNull
        private final TextWithAccessibility heading;

        @NotNull
        private final String unknownCardFallback;
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection$CardType;", "", "accessibility", "", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getAccessibility", "()Ljava/lang/String;", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CardType {
            public static final int $stable = 8;

            @NotNull
            private final String accessibility;

            @NotNull
            private final MAAssetType icon;

            public CardType(@NotNull String str, @NotNull MAAssetType mAAssetType) {
                Intrinsics.checkNotNullParameter(str, "accessibility");
                Intrinsics.checkNotNullParameter(mAAssetType, "icon");
                this.accessibility = str;
                this.icon = mAAssetType;
            }

            public static /* synthetic */ CardType copy$default(CardType cardType, String str, MAAssetType mAAssetType, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cardType.accessibility;
                }
                if ((i & 2) != 0) {
                    mAAssetType = cardType.icon;
                }
                return cardType.copy(str, mAAssetType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessibility() {
                return this.accessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            @NotNull
            public final CardType copy(@NotNull String accessibility, @NotNull MAAssetType icon) {
                Intrinsics.checkNotNullParameter(accessibility, "accessibility");
                Intrinsics.checkNotNullParameter(icon, "icon");
                return new CardType(accessibility, icon);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CardType)) {
                    return false;
                }
                CardType cardType = (CardType) other;
                return Intrinsics.areEqual(this.accessibility, cardType.accessibility) && Intrinsics.areEqual(this.icon, cardType.icon);
            }

            @NotNull
            public final String getAccessibility() {
                return this.accessibility;
            }

            @NotNull
            public final MAAssetType getIcon() {
                return this.icon;
            }

            public int hashCode() {
                return (this.accessibility.hashCode() * 31) + this.icon.hashCode();
            }

            @NotNull
            public String toString() {
                return "CardType(accessibility=" + this.accessibility + ", icon=" + this.icon + ")";
            }
        }

        public CardOnFileSection(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, CardType> map, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "heading");
            Intrinsics.checkNotNullParameter(map, "cardTypes");
            Intrinsics.checkNotNullParameter(str, "cardOnFileAccessibility");
            Intrinsics.checkNotNullParameter(str2, "unknownCardFallback");
            this.heading = textWithAccessibility;
            this.cardTypes = map;
            this.cardOnFileAccessibility = str;
            this.unknownCardFallback = str2;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        private final String getCardOnFileAccessibility() {
            return this.cardOnFileAccessibility;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        private final String getUnknownCardFallback() {
            return this.unknownCardFallback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CardOnFileSection copy$default(CardOnFileSection cardOnFileSection, TextWithAccessibility textWithAccessibility, Map map, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = cardOnFileSection.heading;
            }
            if ((i & 2) != 0) {
                map = cardOnFileSection.cardTypes;
            }
            if ((i & 4) != 0) {
                str = cardOnFileSection.cardOnFileAccessibility;
            }
            if ((i & 8) != 0) {
                str2 = cardOnFileSection.unknownCardFallback;
            }
            return cardOnFileSection.copy(textWithAccessibility, map, str, str2);
        }

        private final String getCardNumber(String maskedCardNumber) {
            return maskedCardNumber.length() == 0 ? this.unknownCardFallback : maskedCardNumber;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @NotNull
        public final Map<String, CardType> component2() {
            return this.cardTypes;
        }

        @NotNull
        public final CardOnFileSection copy(@NotNull TextWithAccessibility heading, @NotNull Map<String, CardType> cardTypes, @NotNull String cardOnFileAccessibility, @NotNull String unknownCardFallback) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(cardTypes, "cardTypes");
            Intrinsics.checkNotNullParameter(cardOnFileAccessibility, "cardOnFileAccessibility");
            Intrinsics.checkNotNullParameter(unknownCardFallback, "unknownCardFallback");
            return new CardOnFileSection(heading, cardTypes, cardOnFileAccessibility, unknownCardFallback);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardOnFileSection)) {
                return false;
            }
            CardOnFileSection cardOnFileSection = (CardOnFileSection) other;
            return Intrinsics.areEqual(this.heading, cardOnFileSection.heading) && Intrinsics.areEqual(this.cardTypes, cardOnFileSection.cardTypes) && Intrinsics.areEqual(this.cardOnFileAccessibility, cardOnFileSection.cardOnFileAccessibility) && Intrinsics.areEqual(this.unknownCardFallback, cardOnFileSection.unknownCardFallback);
        }

        @NotNull
        public final String getCardOnFileAccessibility(@NotNull String cardNumber, @NotNull String issuerName, @NotNull String maskedCardNumber) {
            String accessibility;
            String strReplace$default;
            Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
            Intrinsics.checkNotNullParameter(issuerName, "issuerName");
            Intrinsics.checkNotNullParameter(maskedCardNumber, "maskedCardNumber");
            CardType cardType = this.cardTypes.get(issuerName);
            return (cardType == null || (accessibility = cardType.getAccessibility()) == null || (strReplace$default = StringsKt.replace$default(StringsKt.replace$default(this.cardOnFileAccessibility, CARD_TYPE_PLACEHOLDER, accessibility, false, 4, (Object) null), CARD_NUMBER_PLACEHOLDER, cardNumber, false, 4, (Object) null)) == null) ? getCardNumber(maskedCardNumber) : strReplace$default;
        }

        @NotNull
        public final Map<String, CardType> getCardTypes() {
            return this.cardTypes;
        }

        @NotNull
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        public int hashCode() {
            return (((((this.heading.hashCode() * 31) + this.cardTypes.hashCode()) * 31) + this.cardOnFileAccessibility.hashCode()) * 31) + this.unknownCardFallback.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardOnFileSection(heading=" + this.heading + ", cardTypes=" + this.cardTypes + ", cardOnFileAccessibility=" + this.cardOnFileAccessibility + ", unknownCardFallback=" + this.unknownCardFallback + ")";
        }

        public /* synthetic */ CardOnFileSection(TextWithAccessibility textWithAccessibility, Map map, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, map, str, (i & 8) != 0 ? "Unknown credit card" : str2);
        }
    }

    public /* synthetic */ OrionPamOneClickPaymentScreenContent(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, CardOnFileSection cardOnFileSection, PriceBreakDownSection priceBreakDownSection, Disclaimer disclaimer, OrionPaymentTextWithIcon orionPaymentTextWithIcon, TextWithAccessibility textWithAccessibility4, SupportedCards supportedCards, PaymentErrors paymentErrors, FullScreenLoaders fullScreenLoaders, int i, OrderReviewDialogs orderReviewDialogs, long j, TextWithAccessibility textWithAccessibility5, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, cardOnFileSection, priceBreakDownSection, disclaimer, orionPaymentTextWithIcon, textWithAccessibility4, supportedCards, paymentErrors, fullScreenLoaders, i, orderReviewDialogs, j, textWithAccessibility5, (i2 & 32768) != 0 ? "Close, Button" : str);
    }
}
