package com.disney.wdpro.ma.orion.payments.ui.one_click.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.databinding.LayoutOrionOneClickCheckoutBinding;
import com.disney.wdpro.ma.orion.payments.ui.one_click.CardOnFile;
import com.disney.wdpro.ma.orion.payments.ui.one_click.ContactInformation;
import com.disney.wdpro.ma.orion.payments.ui.one_click.DifferentPaymentMethodCta;
import com.disney.wdpro.ma.orion.payments.ui.one_click.Disclaimer;
import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel;
import com.disney.wdpro.ma.orion.payments.ui.one_click.PriceBreakDownSection;
import com.disney.wdpro.ma.orion.payments.ui.one_click.SupportedCardList;
import com.disney.wdpro.ma.orion.payments.ui.one_click.TextWithIcon;
import com.disney.wdpro.ma.orion.payments.ui.one_click.adapter.SupportedCardListAdapter;
import com.disney.wdpro.ma.orion.payments.ui.one_click.span.OrionPaymentNoUnderlineClickableSpan;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001(B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\"\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%J\u0016\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020!2\u0006\u0010\"\u001a\u00020#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "oneClickCheckoutView", "Lcom/disney/wdpro/ma/orion/payments/databinding/LayoutOrionOneClickCheckoutBinding;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "supportedCardListAdapter", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter;", "destination", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/databinding/LayoutOrionOneClickCheckoutBinding;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter;Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;)V", "processDestination", MAAnalyticsSList.EMPTY, "populateView", "configuration", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper$Configuration;", "configureCardOnFile", "cardSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "fillPriceBreakDown", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "configureSponsoredCardView", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "configureDisclaimer", "disclaimer", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;", "showPaymentError", "errorIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "errorMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "errorType", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", "showNoContentError", "fallbackErrorIcon", "Configuration", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOneClickCheckoutViewWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickCheckoutViewWrapper.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,228:1\n257#2,2:229\n257#2,2:231\n257#2,2:233\n257#2,2:235\n257#2,2:237\n257#2,2:239\n257#2,2:241\n257#2,2:243\n257#2,2:245\n257#2,2:247\n257#2,2:249\n257#2,2:251\n257#2,2:253\n257#2,2:255\n*S KotlinDebug\n*F\n+ 1 OrionOneClickCheckoutViewWrapper.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper\n*L\n97#1:229,2\n100#1:231,2\n196#1:233,2\n210#1:235,2\n211#1:237,2\n212#1:239,2\n213#1:241,2\n214#1:243,2\n215#1:245,2\n216#1:247,2\n221#1:249,2\n222#1:251,2\n223#1:253,2\n224#1:255,2\n*E\n"})
public final class OrionOneClickCheckoutViewWrapper implements MATextViewExtensions {

    @NotNull
    private final OrionDestination destination;

    @NotNull
    private final MADimensionToPixelTransformer dimensionTransformer;

    @NotNull
    private final LayoutOrionOneClickCheckoutBinding oneClickCheckoutView;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final SupportedCardListAdapter supportedCardListAdapter;

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000fHÆ\u0003JQ\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper$Configuration;", MAAnalyticsSList.EMPTY, "contactInformation", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "cardSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "disclaimer", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;)V", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/ContactInformation;", "getCardSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/CardOnFile;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", "getDisclaimer", "()Lcom/disney/wdpro/ma/orion/payments/ui/one_click/Disclaimer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Configuration {

        @NotNull
        private final CardOnFile cardSection;

        @NotNull
        private final ContactInformation contactInformation;

        @NotNull
        private final DifferentPaymentMethodCta differentPaymentMethodCta;

        @Nullable
        private final Disclaimer disclaimer;

        @NotNull
        private final PriceBreakDownSection priceBreakDownSection;

        @NotNull
        private final TextWithIcon sponsoredCard;

        @NotNull
        private final SupportedCardList supportedCards;

        public Configuration(@NotNull ContactInformation contactInformation, @NotNull CardOnFile cardOnFile, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon textWithIcon, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCardList, @Nullable Disclaimer disclaimer) {
            Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
            Intrinsics.checkNotNullParameter(cardOnFile, "cardSection");
            Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
            Intrinsics.checkNotNullParameter(textWithIcon, "sponsoredCard");
            Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
            Intrinsics.checkNotNullParameter(supportedCardList, "supportedCards");
            this.contactInformation = contactInformation;
            this.cardSection = cardOnFile;
            this.priceBreakDownSection = priceBreakDownSection;
            this.sponsoredCard = textWithIcon;
            this.differentPaymentMethodCta = differentPaymentMethodCta;
            this.supportedCards = supportedCardList;
            this.disclaimer = disclaimer;
        }

        public static /* synthetic */ Configuration copy$default(Configuration configuration, ContactInformation contactInformation, CardOnFile cardOnFile, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, Disclaimer disclaimer, int i, Object obj) {
            if ((i & 1) != 0) {
                contactInformation = configuration.contactInformation;
            }
            if ((i & 2) != 0) {
                cardOnFile = configuration.cardSection;
            }
            if ((i & 4) != 0) {
                priceBreakDownSection = configuration.priceBreakDownSection;
            }
            if ((i & 8) != 0) {
                textWithIcon = configuration.sponsoredCard;
            }
            if ((i & 16) != 0) {
                differentPaymentMethodCta = configuration.differentPaymentMethodCta;
            }
            if ((i & 32) != 0) {
                supportedCardList = configuration.supportedCards;
            }
            if ((i & 64) != 0) {
                disclaimer = configuration.disclaimer;
            }
            SupportedCardList supportedCardList2 = supportedCardList;
            Disclaimer disclaimer2 = disclaimer;
            DifferentPaymentMethodCta differentPaymentMethodCta2 = differentPaymentMethodCta;
            PriceBreakDownSection priceBreakDownSection2 = priceBreakDownSection;
            return configuration.copy(contactInformation, cardOnFile, priceBreakDownSection2, textWithIcon, differentPaymentMethodCta2, supportedCardList2, disclaimer2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ContactInformation getContactInformation() {
            return this.contactInformation;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CardOnFile getCardSection() {
            return this.cardSection;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PriceBreakDownSection getPriceBreakDownSection() {
            return this.priceBreakDownSection;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithIcon getSponsoredCard() {
            return this.sponsoredCard;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
            return this.differentPaymentMethodCta;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final SupportedCardList getSupportedCards() {
            return this.supportedCards;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Disclaimer getDisclaimer() {
            return this.disclaimer;
        }

        @NotNull
        public final Configuration copy(@NotNull ContactInformation contactInformation, @NotNull CardOnFile cardSection, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon sponsoredCard, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCards, @Nullable Disclaimer disclaimer) {
            Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
            Intrinsics.checkNotNullParameter(cardSection, "cardSection");
            Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
            Intrinsics.checkNotNullParameter(sponsoredCard, "sponsoredCard");
            Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
            Intrinsics.checkNotNullParameter(supportedCards, "supportedCards");
            return new Configuration(contactInformation, cardSection, priceBreakDownSection, sponsoredCard, differentPaymentMethodCta, supportedCards, disclaimer);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.areEqual(this.contactInformation, configuration.contactInformation) && Intrinsics.areEqual(this.cardSection, configuration.cardSection) && Intrinsics.areEqual(this.priceBreakDownSection, configuration.priceBreakDownSection) && Intrinsics.areEqual(this.sponsoredCard, configuration.sponsoredCard) && Intrinsics.areEqual(this.differentPaymentMethodCta, configuration.differentPaymentMethodCta) && Intrinsics.areEqual(this.supportedCards, configuration.supportedCards) && Intrinsics.areEqual(this.disclaimer, configuration.disclaimer);
        }

        @NotNull
        public final CardOnFile getCardSection() {
            return this.cardSection;
        }

        @NotNull
        public final ContactInformation getContactInformation() {
            return this.contactInformation;
        }

        @NotNull
        public final DifferentPaymentMethodCta getDifferentPaymentMethodCta() {
            return this.differentPaymentMethodCta;
        }

        @Nullable
        public final Disclaimer getDisclaimer() {
            return this.disclaimer;
        }

        @NotNull
        public final PriceBreakDownSection getPriceBreakDownSection() {
            return this.priceBreakDownSection;
        }

        @NotNull
        public final TextWithIcon getSponsoredCard() {
            return this.sponsoredCard;
        }

        @NotNull
        public final SupportedCardList getSupportedCards() {
            return this.supportedCards;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.contactInformation.hashCode() * 31) + this.cardSection.hashCode()) * 31) + this.priceBreakDownSection.hashCode()) * 31) + this.sponsoredCard.hashCode()) * 31) + this.differentPaymentMethodCta.hashCode()) * 31) + this.supportedCards.hashCode()) * 31;
            Disclaimer disclaimer = this.disclaimer;
            return iHashCode + (disclaimer == null ? 0 : disclaimer.hashCode());
        }

        @NotNull
        public String toString() {
            return "Configuration(contactInformation=" + this.contactInformation + ", cardSection=" + this.cardSection + ", priceBreakDownSection=" + this.priceBreakDownSection + ", sponsoredCard=" + this.sponsoredCard + ", differentPaymentMethodCta=" + this.differentPaymentMethodCta + ", supportedCards=" + this.supportedCards + ", disclaimer=" + this.disclaimer + ")";
        }
    }

    public OrionOneClickCheckoutViewWrapper(@NotNull LayoutOrionOneClickCheckoutBinding layoutOrionOneClickCheckoutBinding, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionToPixelTransformer mADimensionToPixelTransformer, @NotNull SupportedCardListAdapter supportedCardListAdapter, @NotNull OrionDestination orionDestination) {
        Intrinsics.checkNotNullParameter(layoutOrionOneClickCheckoutBinding, "oneClickCheckoutView");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mADimensionToPixelTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(supportedCardListAdapter, "supportedCardListAdapter");
        Intrinsics.checkNotNullParameter(orionDestination, "destination");
        this.oneClickCheckoutView = layoutOrionOneClickCheckoutBinding;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.dimensionTransformer = mADimensionToPixelTransformer;
        this.supportedCardListAdapter = supportedCardListAdapter;
        this.destination = orionDestination;
        layoutOrionOneClickCheckoutBinding.supportedCardList.setLayoutManager(new LinearLayoutManager(layoutOrionOneClickCheckoutBinding.layoutCheckoutView.getContext(), 0, false));
        layoutOrionOneClickCheckoutBinding.supportedCardList.setAdapter(supportedCardListAdapter);
        processDestination(orionDestination);
    }

    private final void configureCardOnFile(CardOnFile cardSection) {
        TextView textView = this.oneClickCheckoutView.cardOnFileTitleTv;
        Intrinsics.checkNotNullExpressionValue(textView, "cardOnFileTitleTv");
        setTextAndContentDescription(textView, cardSection.getCardOnFileTitle());
        this.oneClickCheckoutView.cardOnFileCompoundView.configure(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(cardSection.getCardOnFile().getText(), Integer.valueOf(R.style.OrionPaymentsCardNumber), new MATextStyleConfig.PaddingConfig(this.dimensionTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(8.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(this.rendererFactory, this.dimensionTransformer, new MASize(new MADimensionSpec.MADimensionInDp(32.0f), new MADimensionSpec.MADimensionInDp(20.0f)), cardSection.getCardOnFile().getIcon())));
    }

    private final void configureDisclaimer(final Disclaimer disclaimer) {
        Context context = this.oneClickCheckoutView.layoutCheckoutView.getContext();
        Resources resources = context.getResources();
        OrionPaymentNoUnderlineClickableSpan orionPaymentNoUnderlineClickableSpan = new OrionPaymentNoUnderlineClickableSpan() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickCheckoutViewWrapper$configureDisclaimer$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Function0<Unit> onLinkTappedAction = disclaimer.getOnLinkTappedAction();
                if (onLinkTappedAction != null) {
                    onLinkTappedAction.invoke();
                } else {
                    Toast.makeText(widget.getContext(), disclaimer.getLinkErrorFallback(), 1).show();
                }
            }
        };
        Spanned spannedFromHtml = Html.fromHtml(disclaimer.getNoLinkText().getText(), 63);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(resources.getColor(R.color.hyperion_cool_gray_700, context.getTheme())), 0, spannedFromHtml.length(), 17);
        spannableStringBuilder.append(disclaimer.getLinkText().getText(), orionPaymentNoUnderlineClickableSpan, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(resources.getColor(R.color.hyperion_aqua_600, context.getTheme())), spannedFromHtml.length(), spannedFromHtml.length() + disclaimer.getLinkText().getText().length(), 17);
        this.oneClickCheckoutView.legalTermsTv.setText(spannableStringBuilder);
        this.oneClickCheckoutView.legalTermsTv.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void configureSponsoredCardView(TextWithIcon sponsoredCard) {
        this.oneClickCheckoutView.sponsoredCardView.configure(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(sponsoredCard.getText(), Integer.valueOf(R.style.OrionPaymentsSponsoredCard), new MATextStyleConfig.PaddingConfig(this.dimensionTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(6.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(this.rendererFactory, this.dimensionTransformer, new MASize(new MADimensionSpec.MADimensionInDp(32.0f), new MADimensionSpec.MADimensionInDp(20.0f)), sponsoredCard.getIcon())));
    }

    private final void fillPriceBreakDown(PriceBreakDownSection priceBreakDownSection) {
        if (this.destination != OrionDestination.DLR) {
            this.oneClickCheckoutView.subTotalTv.setText(priceBreakDownSection.getSubTotal().getLabel());
            this.oneClickCheckoutView.subTotalValueTv.setText(priceBreakDownSection.getSubTotal().getValue());
            this.oneClickCheckoutView.subTotalContainer.setContentDescription(priceBreakDownSection.getSubTotal().getAccessibility());
            this.oneClickCheckoutView.taxLabelTv.setText(priceBreakDownSection.getTax().getLabel());
            this.oneClickCheckoutView.taxValueTv.setText(priceBreakDownSection.getTax().getValue());
            this.oneClickCheckoutView.taxContainer.setContentDescription(priceBreakDownSection.getTax().getAccessibility());
        }
        this.oneClickCheckoutView.totalLabelTv.setText(priceBreakDownSection.getTotal().getLabel());
        this.oneClickCheckoutView.totalValueTv.setText(priceBreakDownSection.getTotal().getValue());
        this.oneClickCheckoutView.totalContainer.setContentDescription(priceBreakDownSection.getTotal().getAccessibility());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateView$lambda$0(Configuration configuration, View view) {
        configuration.getDifferentPaymentMethodCta().getOnCtaTappedAction().invoke();
    }

    private final void processDestination(OrionDestination destination) {
        if (destination == OrionDestination.DLR) {
            this.oneClickCheckoutView.subTotalContainer.setVisibility(8);
            this.oneClickCheckoutView.taxContainer.setVisibility(8);
            LinearLayoutCompat linearLayoutCompat = this.oneClickCheckoutView.totalContainer;
            ViewGroup.LayoutParams layoutParams = linearLayoutCompat.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context = this.oneClickCheckoutView.totalContainer.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            marginLayoutParams.topMargin = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.margin_normal);
            linearLayoutCompat.setLayoutParams(marginLayoutParams);
        }
    }

    public static /* synthetic */ void showPaymentError$default(OrionOneClickCheckoutViewWrapper orionOneClickCheckoutViewWrapper, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, OrionOneClickViewModel.OneClickPaymentEvent.PaymentError.ErrorType errorType, int i, Object obj) {
        if ((i & 4) != 0) {
            errorType = null;
        }
        orionOneClickCheckoutViewWrapper.showPaymentError(mAAssetType, textWithAccessibility, errorType);
    }

    public final void populateView(@NotNull final Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        TextView textView = this.oneClickCheckoutView.contactInfoTitleTv;
        Intrinsics.checkNotNullExpressionValue(textView, "contactInfoTitleTv");
        setTextAndContentDescription(textView, configuration.getContactInformation().getTitle());
        TextView textView2 = this.oneClickCheckoutView.guestEmailTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "guestEmailTv");
        setTextAndContentDescription(textView2, configuration.getContactInformation().getEmail());
        configureCardOnFile(configuration.getCardSection());
        fillPriceBreakDown(configuration.getPriceBreakDownSection());
        configureSponsoredCardView(configuration.getSponsoredCard());
        this.oneClickCheckoutView.supportedCardList.setContentDescription(configuration.getSupportedCards().getAccessibility());
        TextView textView3 = this.oneClickCheckoutView.useDifferentPaymentMethodButton;
        Intrinsics.checkNotNullExpressionValue(textView3, "useDifferentPaymentMethodButton");
        setTextAndContentDescription(textView3, configuration.getDifferentPaymentMethodCta().getText());
        this.oneClickCheckoutView.useDifferentPaymentMethodButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ma.orion.payments.ui.one_click.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrionOneClickCheckoutViewWrapper.populateView$lambda$0(configuration, view);
            }
        });
        this.supportedCardListAdapter.submitList(configuration.getSupportedCards().getIcons());
        if (configuration.getDisclaimer() == null) {
            TextView textView4 = this.oneClickCheckoutView.legalTermsTv;
            Intrinsics.checkNotNullExpressionValue(textView4, "legalTermsTv");
            textView4.setVisibility(8);
        } else {
            TextView textView5 = this.oneClickCheckoutView.legalTermsTv;
            Intrinsics.checkNotNullExpressionValue(textView5, "legalTermsTv");
            textView5.setVisibility(0);
            configureDisclaimer(configuration.getDisclaimer());
        }
    }

    public /* bridge */ void setTextAndContentDescription(@NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility) {
        super.setTextAndContentDescription(textView, textWithAccessibility);
    }

    public final void showNoContentError(@NotNull MAAssetType fallbackErrorIcon, @NotNull TextWithAccessibility errorMessage) {
        Intrinsics.checkNotNullParameter(fallbackErrorIcon, "fallbackErrorIcon");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        LinearLayoutCompat linearLayoutCompat = this.oneClickCheckoutView.layoutCheckoutView;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "layoutCheckoutView");
        linearLayoutCompat.setVisibility(0);
        View view = this.oneClickCheckoutView.cardOnFileDivider;
        Intrinsics.checkNotNullExpressionValue(view, "cardOnFileDivider");
        view.setVisibility(8);
        View view2 = this.oneClickCheckoutView.contactInfoDivider;
        Intrinsics.checkNotNullExpressionValue(view2, "contactInfoDivider");
        view2.setVisibility(8);
        View view3 = this.oneClickCheckoutView.priceBreakDownDivider;
        Intrinsics.checkNotNullExpressionValue(view3, "priceBreakDownDivider");
        view3.setVisibility(8);
        showPaymentError$default(this, fallbackErrorIcon, errorMessage, null, 4, null);
    }

    public final void showPaymentError(@NotNull MAAssetType errorIcon, @NotNull TextWithAccessibility errorMessage, @Nullable OrionOneClickViewModel.OneClickPaymentEvent.PaymentError.ErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorIcon, "errorIcon");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        MAWarningView mAWarningView = this.oneClickCheckoutView.warningCompoundView;
        Intrinsics.checkNotNullExpressionValue(mAWarningView, "warningCompoundView");
        mAWarningView.setVisibility(0);
        this.oneClickCheckoutView.warningCompoundView.setConfig(new MAWarningView.Config(errorIcon, R.color.hyperion_orange_700, R.color.orion_one_click_warning_background_color, errorMessage, this.rendererFactory, (ViewMargins) null, false, R.style.OrionPaymentsPaymentError, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null));
        if (errorType == OrionOneClickViewModel.OneClickPaymentEvent.PaymentError.ErrorType.DECLINED) {
            View view = this.oneClickCheckoutView.cardOnFileDivider;
            Intrinsics.checkNotNullExpressionValue(view, "cardOnFileDivider");
            view.setVisibility(8);
            MAIconWithTextCompoundView mAIconWithTextCompoundView = this.oneClickCheckoutView.cardOnFileCompoundView;
            Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView, "cardOnFileCompoundView");
            mAIconWithTextCompoundView.setVisibility(8);
            TextView textView = this.oneClickCheckoutView.cardOnFileTitleTv;
            Intrinsics.checkNotNullExpressionValue(textView, "cardOnFileTitleTv");
            textView.setVisibility(8);
            Space space = this.oneClickCheckoutView.legalSpace;
            Intrinsics.checkNotNullExpressionValue(space, "legalSpace");
            space.setVisibility(8);
            TextView textView2 = this.oneClickCheckoutView.legalTermsTv;
            Intrinsics.checkNotNullExpressionValue(textView2, "legalTermsTv");
            textView2.setVisibility(8);
            MAIconWithTextCompoundView mAIconWithTextCompoundView2 = this.oneClickCheckoutView.sponsoredCardView;
            Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView2, "sponsoredCardView");
            mAIconWithTextCompoundView2.setVisibility(8);
            FrameLayout frameLayout = this.oneClickCheckoutView.oneClickPurchaseFragment;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "oneClickPurchaseFragment");
            frameLayout.setVisibility(8);
        }
    }
}
