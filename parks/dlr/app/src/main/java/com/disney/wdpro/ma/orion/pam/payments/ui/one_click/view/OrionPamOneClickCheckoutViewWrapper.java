package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.common.banner.BannerState;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.domain.util.FormatterKt;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.CardOnFile;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.ContactInformation;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.DifferentPaymentMethodCta;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.Disclaimer;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.PriceBreakDownSection;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.SupportedCardList;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.TextWithIcon;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.adapter.SupportedCardListAdapter;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.span.OrionPamPaymentNoUnderlineClickableSpan;
import com.disney.wdpro.ma.orion.payments.pam.R;
import com.disney.wdpro.ma.orion.payments.pam.databinding.LayoutOrionPamOneClickCheckoutBinding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u00011B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u0011J\"\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%J\u000e\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020\u0011J\u000e\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,J\u0016\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0006\u0010/\u001a\u00020\u0011J\u0006\u00100\u001a\u00020\u0011R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "parentScrollView", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/CustomNestedScrollView;", "oneClickCheckoutView", "Lcom/disney/wdpro/ma/orion/payments/pam/databinding/LayoutOrionPamOneClickCheckoutBinding;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "supportedCardListAdapter", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/adapter/SupportedCardListAdapter;", "destination", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/CustomNestedScrollView;Lcom/disney/wdpro/ma/orion/payments/pam/databinding/LayoutOrionPamOneClickCheckoutBinding;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/adapter/SupportedCardListAdapter;Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;)V", "processDestination", "", "populateView", "configuration", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper$Configuration;", "fillPriceBreakDown", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "configureSponsoredCardView", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "configureDisclaimer", "disclaimer", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Disclaimer;", "hidePaymentError", "showPaymentError", "errorIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "errorMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "errorType", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamOneClickViewModel$OneClickPaymentEvent$PaymentError$ErrorType;", "showSessionLoadError", "bannerState", "Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", "hideSessionLoadError", "smoothScrollToBottom", "isScrollEnabled", "", "showNoContentError", "fallbackErrorIcon", "showMADPayView", "showExpandedDPayView", "Configuration", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickCheckoutViewWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickCheckoutViewWrapper.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,317:1\n257#2,2:318\n257#2,2:320\n257#2,2:322\n257#2,2:324\n257#2,2:326\n257#2,2:328\n257#2,2:330\n257#2,2:332\n257#2,2:334\n257#2,2:336\n257#2,2:338\n257#2,2:340\n257#2,2:342\n257#2,2:344\n257#2,2:346\n257#2,2:348\n257#2,2:350\n257#2,2:352\n257#2,2:354\n257#2,2:356\n257#2,2:358\n257#2,2:360\n257#2,2:362\n257#2,2:364\n257#2,2:366\n257#2,2:368\n257#2,2:370\n257#2,2:372\n257#2,2:374\n257#2,2:376\n257#2,2:378\n257#2,2:380\n257#2,2:382\n257#2,2:384\n257#2,2:386\n257#2,2:388\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickCheckoutViewWrapper.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper\n*L\n114#1:318,2\n117#1:320,2\n207#1:322,2\n212#1:324,2\n213#1:326,2\n214#1:328,2\n229#1:330,2\n230#1:332,2\n231#1:334,2\n277#1:336,2\n278#1:338,2\n279#1:340,2\n286#1:342,2\n287#1:344,2\n288#1:346,2\n289#1:348,2\n290#1:350,2\n291#1:352,2\n292#1:354,2\n293#1:356,2\n294#1:358,2\n295#1:360,2\n296#1:362,2\n297#1:364,2\n303#1:366,2\n304#1:368,2\n305#1:370,2\n306#1:372,2\n307#1:374,2\n308#1:376,2\n309#1:378,2\n310#1:380,2\n311#1:382,2\n312#1:384,2\n313#1:386,2\n314#1:388,2\n*E\n"})
public final class OrionPamOneClickCheckoutViewWrapper implements MATextViewExtensions {
    public static final int $stable = 8;

    @NotNull
    private final OrionDestination destination;

    @NotNull
    private final MADimensionToPixelTransformer dimensionTransformer;

    @NotNull
    private final LayoutOrionPamOneClickCheckoutBinding oneClickCheckoutView;

    @Nullable
    private final CustomNestedScrollView parentScrollView;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @NotNull
    private final SupportedCardListAdapter supportedCardListAdapter;

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003Jq\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/view/OrionPamOneClickCheckoutViewWrapper$Configuration;", "", "contactInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "cardSection", "", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/CardOnFile;", "priceBreakDownSection", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "sponsoredCard", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "differentPaymentMethodCta", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "supportedCards", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "disclaimer", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Disclaimer;", "purchaseButtonText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "onPurchaseButtonTappedAction", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;Ljava/util/List;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Disclaimer;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/ContactInformation;", "getCardSection", "()Ljava/util/List;", "getPriceBreakDownSection", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/PriceBreakDownSection;", "getSponsoredCard", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/TextWithIcon;", "getDifferentPaymentMethodCta", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/DifferentPaymentMethodCta;", "getSupportedCards", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/SupportedCardList;", "getDisclaimer", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Disclaimer;", "getPurchaseButtonText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getOnPurchaseButtonTappedAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Configuration {
        public static final int $stable = 8;

        @NotNull
        private final List<CardOnFile> cardSection;

        @NotNull
        private final ContactInformation contactInformation;

        @NotNull
        private final DifferentPaymentMethodCta differentPaymentMethodCta;

        @Nullable
        private final Disclaimer disclaimer;

        @NotNull
        private final Function0<Unit> onPurchaseButtonTappedAction;

        @NotNull
        private final PriceBreakDownSection priceBreakDownSection;

        @NotNull
        private final TextWithAccessibility purchaseButtonText;

        @NotNull
        private final TextWithIcon sponsoredCard;

        @NotNull
        private final SupportedCardList supportedCards;

        public Configuration(@NotNull ContactInformation contactInformation, @NotNull List<CardOnFile> list, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon textWithIcon, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCardList, @Nullable Disclaimer disclaimer, @NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
            Intrinsics.checkNotNullParameter(list, "cardSection");
            Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
            Intrinsics.checkNotNullParameter(textWithIcon, "sponsoredCard");
            Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
            Intrinsics.checkNotNullParameter(supportedCardList, "supportedCards");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "purchaseButtonText");
            Intrinsics.checkNotNullParameter(function0, "onPurchaseButtonTappedAction");
            this.contactInformation = contactInformation;
            this.cardSection = list;
            this.priceBreakDownSection = priceBreakDownSection;
            this.sponsoredCard = textWithIcon;
            this.differentPaymentMethodCta = differentPaymentMethodCta;
            this.supportedCards = supportedCardList;
            this.disclaimer = disclaimer;
            this.purchaseButtonText = textWithAccessibility;
            this.onPurchaseButtonTappedAction = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Configuration copy$default(Configuration configuration, ContactInformation contactInformation, List list, PriceBreakDownSection priceBreakDownSection, TextWithIcon textWithIcon, DifferentPaymentMethodCta differentPaymentMethodCta, SupportedCardList supportedCardList, Disclaimer disclaimer, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                contactInformation = configuration.contactInformation;
            }
            if ((i & 2) != 0) {
                list = configuration.cardSection;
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
            if ((i & 128) != 0) {
                textWithAccessibility = configuration.purchaseButtonText;
            }
            if ((i & 256) != 0) {
                function0 = configuration.onPurchaseButtonTappedAction;
            }
            TextWithAccessibility textWithAccessibility2 = textWithAccessibility;
            Function0 function1 = function0;
            SupportedCardList supportedCardList2 = supportedCardList;
            Disclaimer disclaimer2 = disclaimer;
            DifferentPaymentMethodCta differentPaymentMethodCta2 = differentPaymentMethodCta;
            PriceBreakDownSection priceBreakDownSection2 = priceBreakDownSection;
            return configuration.copy(contactInformation, list, priceBreakDownSection2, textWithIcon, differentPaymentMethodCta2, supportedCardList2, disclaimer2, textWithAccessibility2, function1);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ContactInformation getContactInformation() {
            return this.contactInformation;
        }

        @NotNull
        public final List<CardOnFile> component2() {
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
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final TextWithAccessibility getPurchaseButtonText() {
            return this.purchaseButtonText;
        }

        @NotNull
        public final Function0<Unit> component9() {
            return this.onPurchaseButtonTappedAction;
        }

        @NotNull
        public final Configuration copy(@NotNull ContactInformation contactInformation, @NotNull List<CardOnFile> cardSection, @NotNull PriceBreakDownSection priceBreakDownSection, @NotNull TextWithIcon sponsoredCard, @NotNull DifferentPaymentMethodCta differentPaymentMethodCta, @NotNull SupportedCardList supportedCards, @Nullable Disclaimer disclaimer, @NotNull TextWithAccessibility purchaseButtonText, @NotNull Function0<Unit> onPurchaseButtonTappedAction) {
            Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
            Intrinsics.checkNotNullParameter(cardSection, "cardSection");
            Intrinsics.checkNotNullParameter(priceBreakDownSection, "priceBreakDownSection");
            Intrinsics.checkNotNullParameter(sponsoredCard, "sponsoredCard");
            Intrinsics.checkNotNullParameter(differentPaymentMethodCta, "differentPaymentMethodCta");
            Intrinsics.checkNotNullParameter(supportedCards, "supportedCards");
            Intrinsics.checkNotNullParameter(purchaseButtonText, "purchaseButtonText");
            Intrinsics.checkNotNullParameter(onPurchaseButtonTappedAction, "onPurchaseButtonTappedAction");
            return new Configuration(contactInformation, cardSection, priceBreakDownSection, sponsoredCard, differentPaymentMethodCta, supportedCards, disclaimer, purchaseButtonText, onPurchaseButtonTappedAction);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics.areEqual(this.contactInformation, configuration.contactInformation) && Intrinsics.areEqual(this.cardSection, configuration.cardSection) && Intrinsics.areEqual(this.priceBreakDownSection, configuration.priceBreakDownSection) && Intrinsics.areEqual(this.sponsoredCard, configuration.sponsoredCard) && Intrinsics.areEqual(this.differentPaymentMethodCta, configuration.differentPaymentMethodCta) && Intrinsics.areEqual(this.supportedCards, configuration.supportedCards) && Intrinsics.areEqual(this.disclaimer, configuration.disclaimer) && Intrinsics.areEqual(this.purchaseButtonText, configuration.purchaseButtonText) && Intrinsics.areEqual(this.onPurchaseButtonTappedAction, configuration.onPurchaseButtonTappedAction);
        }

        @NotNull
        public final List<CardOnFile> getCardSection() {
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
        public final Function0<Unit> getOnPurchaseButtonTappedAction() {
            return this.onPurchaseButtonTappedAction;
        }

        @NotNull
        public final PriceBreakDownSection getPriceBreakDownSection() {
            return this.priceBreakDownSection;
        }

        @NotNull
        public final TextWithAccessibility getPurchaseButtonText() {
            return this.purchaseButtonText;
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
            return ((((iHashCode + (disclaimer == null ? 0 : disclaimer.hashCode())) * 31) + this.purchaseButtonText.hashCode()) * 31) + this.onPurchaseButtonTappedAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Configuration(contactInformation=" + this.contactInformation + ", cardSection=" + this.cardSection + ", priceBreakDownSection=" + this.priceBreakDownSection + ", sponsoredCard=" + this.sponsoredCard + ", differentPaymentMethodCta=" + this.differentPaymentMethodCta + ", supportedCards=" + this.supportedCards + ", disclaimer=" + this.disclaimer + ", purchaseButtonText=" + this.purchaseButtonText + ", onPurchaseButtonTappedAction=" + this.onPurchaseButtonTappedAction + ")";
        }
    }

    public OrionPamOneClickCheckoutViewWrapper(@Nullable CustomNestedScrollView customNestedScrollView, @NotNull LayoutOrionPamOneClickCheckoutBinding layoutOrionPamOneClickCheckoutBinding, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionToPixelTransformer mADimensionToPixelTransformer, @NotNull SupportedCardListAdapter supportedCardListAdapter, @NotNull OrionDestination orionDestination) {
        Intrinsics.checkNotNullParameter(layoutOrionPamOneClickCheckoutBinding, "oneClickCheckoutView");
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(mADimensionToPixelTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(supportedCardListAdapter, "supportedCardListAdapter");
        Intrinsics.checkNotNullParameter(orionDestination, "destination");
        this.parentScrollView = customNestedScrollView;
        this.oneClickCheckoutView = layoutOrionPamOneClickCheckoutBinding;
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.dimensionTransformer = mADimensionToPixelTransformer;
        this.supportedCardListAdapter = supportedCardListAdapter;
        this.destination = orionDestination;
        layoutOrionPamOneClickCheckoutBinding.supportedCardList.setLayoutManager(new LinearLayoutManager(layoutOrionPamOneClickCheckoutBinding.layoutCheckoutView.getContext(), 0, false));
        layoutOrionPamOneClickCheckoutBinding.supportedCardList.setAdapter(supportedCardListAdapter);
        processDestination(orionDestination);
    }

    private final void configureDisclaimer(final Disclaimer disclaimer) {
        Context context = this.oneClickCheckoutView.layoutCheckoutView.getContext();
        Resources resources = context.getResources();
        OrionPamPaymentNoUnderlineClickableSpan orionPamPaymentNoUnderlineClickableSpan = new OrionPamPaymentNoUnderlineClickableSpan() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickCheckoutViewWrapper$configureDisclaimer$clickableSpan$1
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
        spannableStringBuilder.append((CharSequence) EADetailsManagerImpl.NAME_SPACER);
        spannableStringBuilder.append(disclaimer.getLinkText().getText(), orionPamPaymentNoUnderlineClickableSpan, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(resources.getColor(R.color.hyperion_blue_700, context.getTheme())), spannedFromHtml.length(), spannedFromHtml.length() + disclaimer.getLinkText().getText().length(), 17);
        spannableStringBuilder.setSpan(new StyleSpan(1), spannedFromHtml.length(), spannedFromHtml.length() + disclaimer.getLinkText().getText().length(), 17);
        this.oneClickCheckoutView.legalTermsTv.setText(spannableStringBuilder);
        this.oneClickCheckoutView.legalTermsTv.setMovementMethod(LinkMovementMethod.getInstance());
        r0.i(this.oneClickCheckoutView.legalTermsTv);
    }

    private final void configureSponsoredCardView(TextWithIcon sponsoredCard) {
        this.oneClickCheckoutView.sponsoredCardView.configure(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(sponsoredCard.getText(), Integer.valueOf(R.style.OrionPaymentsSponsoredCard), new MATextStyleConfig.PaddingConfig(this.dimensionTransformer, new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(6.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null))), new MAAssetTypeConfig(this.rendererFactory, this.dimensionTransformer, new MASize(new MADimensionSpec.MADimensionInDp(32.0f), new MADimensionSpec.MADimensionInDp(20.0f)), sponsoredCard.getIcon())));
    }

    private final void fillPriceBreakDown(PriceBreakDownSection priceBreakDownSection) {
        this.oneClickCheckoutView.subTotalTv.setText(priceBreakDownSection.getSubTotal().getLabel());
        String str = FormatterKt.formattedPrice$default(priceBreakDownSection.getSubTotal().getValue(), false, null, 3, null);
        this.oneClickCheckoutView.subTotalValueTv.setText(str);
        this.oneClickCheckoutView.subTotalContainer.setContentDescription(ArraysKt.joinToString$default(new String[]{priceBreakDownSection.getSubTotal().getAccessibility(), str}, EADetailsManagerImpl.NAME_SPACER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        if (this.destination != OrionDestination.DLR) {
            this.oneClickCheckoutView.taxLabelTv.setText(priceBreakDownSection.getTax().getLabel());
            String str2 = FormatterKt.formattedPrice$default(priceBreakDownSection.getTax().getValue(), false, null, 3, null);
            this.oneClickCheckoutView.taxValueTv.setText(str2);
            this.oneClickCheckoutView.taxContainer.setContentDescription(ArraysKt.joinToString$default(new String[]{priceBreakDownSection.getTax().getAccessibility(), str2}, EADetailsManagerImpl.NAME_SPACER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        this.oneClickCheckoutView.totalLabelTv.setText(priceBreakDownSection.getTotal().getLabel());
        String str3 = FormatterKt.formattedPrice(priceBreakDownSection.getTotal().getValue(), true, priceBreakDownSection.getCurrencyCode());
        this.oneClickCheckoutView.totalValueTv.setText(str3);
        this.oneClickCheckoutView.totalContainer.setContentDescription(ArraysKt.joinToString$default(new String[]{priceBreakDownSection.getTotal().getAccessibility(), str3}, EADetailsManagerImpl.NAME_SPACER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit populateView$lambda$0(Configuration configuration) {
        configuration.getOnPurchaseButtonTappedAction().invoke();
        return Unit.INSTANCE;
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
            marginLayoutParams.topMargin = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.margin_small);
            linearLayoutCompat.setLayoutParams(marginLayoutParams);
        }
    }

    public static /* synthetic */ void showPaymentError$default(OrionPamOneClickCheckoutViewWrapper orionPamOneClickCheckoutViewWrapper, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, OrionPamOneClickViewModel.OneClickPaymentEvent.PaymentError.ErrorType errorType, int i, Object obj) {
        if ((i & 4) != 0) {
            errorType = null;
        }
        orionPamOneClickCheckoutViewWrapper.showPaymentError(mAAssetType, textWithAccessibility, errorType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSessionLoadError$lambda$0$0(BannerState bannerState, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1449467625, i, -1, "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.OrionPamOneClickCheckoutViewWrapper.showSessionLoadError.<anonymous>.<anonymous> (OrionPamOneClickCheckoutViewWrapper.kt:240)");
            }
            BannerComposableKt.OrionBannerComposable(bannerState, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void smoothScrollToBottom$lambda$0$0(CustomNestedScrollView customNestedScrollView, boolean z, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        customNestedScrollView.scrollTo(0, ((Integer) animatedValue).intValue());
        customNestedScrollView.setScrollEnabled(z);
    }

    public final void hidePaymentError() {
        MAWarningView mAWarningView = this.oneClickCheckoutView.warningCompoundView;
        Intrinsics.checkNotNullExpressionValue(mAWarningView, "warningCompoundView");
        mAWarningView.setVisibility(8);
    }

    public final void hideSessionLoadError() {
        ComposeView composeView = this.oneClickCheckoutView.errorComposedView;
        composeView.setVisibility(8);
        composeView.setViewCompositionStrategy(f3.d.b);
        showExpandedDPayView();
    }

    public final void populateView(@NotNull final Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        TextView textView = this.oneClickCheckoutView.contactInfoTitleTv;
        Intrinsics.checkNotNullExpressionValue(textView, "contactInfoTitleTv");
        setTextAndContentDescription(textView, configuration.getContactInformation().getTitle());
        TextView textView2 = this.oneClickCheckoutView.guestEmailTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "guestEmailTv");
        setTextAndContentDescription(textView2, configuration.getContactInformation().getEmail());
        fillPriceBreakDown(configuration.getPriceBreakDownSection());
        configureSponsoredCardView(configuration.getSponsoredCard());
        this.oneClickCheckoutView.supportedCardList.setContentDescription(configuration.getSupportedCards().getAccessibility());
        MAHyperionButton mAHyperionButton = this.oneClickCheckoutView.purchaseButton;
        Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "purchaseButton");
        ViewExtensionsKt.setOnDebouncedClickListener$default(mAHyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.d
            public final Object invoke() {
                return OrionPamOneClickCheckoutViewWrapper.populateView$lambda$0(configuration);
            }
        }, 1, (Object) null);
        this.supportedCardListAdapter.submitList(configuration.getSupportedCards().getIcons());
        if (configuration.getDisclaimer() != null) {
            TextView textView3 = this.oneClickCheckoutView.legalTermsTv;
            Intrinsics.checkNotNullExpressionValue(textView3, "legalTermsTv");
            textView3.setVisibility(0);
            configureDisclaimer(configuration.getDisclaimer());
        } else {
            TextView textView4 = this.oneClickCheckoutView.legalTermsTv;
            Intrinsics.checkNotNullExpressionValue(textView4, "legalTermsTv");
            textView4.setVisibility(8);
        }
        this.oneClickCheckoutView.purchaseButton.configure(new MAHyperionButton.Config(MAHyperionButton.Style.TRANSACTIONAL, new MATextStyleConfig(configuration.getPurchaseButtonText(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null), (MAHyperionButton.Config.IconConfig) null, 4, (DefaultConstructorMarker) null));
    }

    public /* bridge */ void setTextAndContentDescription(@NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility) {
        super.setTextAndContentDescription(textView, textWithAccessibility);
    }

    public final void showExpandedDPayView() {
        LinearLayoutCompat linearLayoutCompat = this.oneClickCheckoutView.subTotalContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "subTotalContainer");
        linearLayoutCompat.setVisibility(8);
        View view = this.oneClickCheckoutView.legalDivider;
        Intrinsics.checkNotNullExpressionValue(view, "legalDivider");
        view.setVisibility(8);
        TextView textView = this.oneClickCheckoutView.legalTermsTv;
        Intrinsics.checkNotNullExpressionValue(textView, "legalTermsTv");
        textView.setVisibility(8);
        LinearLayoutCompat linearLayoutCompat2 = this.oneClickCheckoutView.totalContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "totalContainer");
        linearLayoutCompat2.setVisibility(8);
        LinearLayoutCompat linearLayoutCompat3 = this.oneClickCheckoutView.taxContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat3, "taxContainer");
        linearLayoutCompat3.setVisibility(8);
        RecyclerView recyclerView = this.oneClickCheckoutView.supportedCardList;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "supportedCardList");
        recyclerView.setVisibility(8);
        MAHyperionButton mAHyperionButton = this.oneClickCheckoutView.purchaseButton;
        Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "purchaseButton");
        mAHyperionButton.setVisibility(8);
        View view2 = this.oneClickCheckoutView.priceBreakDownDivider;
        Intrinsics.checkNotNullExpressionValue(view2, "priceBreakDownDivider");
        view2.setVisibility(8);
        TextView textView2 = this.oneClickCheckoutView.contactInfoTitleTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "contactInfoTitleTv");
        textView2.setVisibility(8);
        TextView textView3 = this.oneClickCheckoutView.guestEmailTv;
        Intrinsics.checkNotNullExpressionValue(textView3, "guestEmailTv");
        textView3.setVisibility(8);
        View view3 = this.oneClickCheckoutView.contactInfoDivider;
        Intrinsics.checkNotNullExpressionValue(view3, "contactInfoDivider");
        view3.setVisibility(8);
        MAIconWithTextCompoundView mAIconWithTextCompoundView = this.oneClickCheckoutView.sponsoredCardView;
        Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView, "sponsoredCardView");
        mAIconWithTextCompoundView.setVisibility(8);
    }

    public final void showMADPayView() {
        LinearLayoutCompat linearLayoutCompat = this.oneClickCheckoutView.subTotalContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "subTotalContainer");
        linearLayoutCompat.setVisibility(0);
        View view = this.oneClickCheckoutView.legalDivider;
        Intrinsics.checkNotNullExpressionValue(view, "legalDivider");
        view.setVisibility(0);
        TextView textView = this.oneClickCheckoutView.legalTermsTv;
        Intrinsics.checkNotNullExpressionValue(textView, "legalTermsTv");
        textView.setVisibility(0);
        LinearLayoutCompat linearLayoutCompat2 = this.oneClickCheckoutView.totalContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat2, "totalContainer");
        linearLayoutCompat2.setVisibility(0);
        LinearLayoutCompat linearLayoutCompat3 = this.oneClickCheckoutView.taxContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat3, "taxContainer");
        linearLayoutCompat3.setVisibility(0);
        RecyclerView recyclerView = this.oneClickCheckoutView.supportedCardList;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "supportedCardList");
        recyclerView.setVisibility(0);
        MAHyperionButton mAHyperionButton = this.oneClickCheckoutView.purchaseButton;
        Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "purchaseButton");
        mAHyperionButton.setVisibility(0);
        View view2 = this.oneClickCheckoutView.priceBreakDownDivider;
        Intrinsics.checkNotNullExpressionValue(view2, "priceBreakDownDivider");
        view2.setVisibility(0);
        TextView textView2 = this.oneClickCheckoutView.contactInfoTitleTv;
        Intrinsics.checkNotNullExpressionValue(textView2, "contactInfoTitleTv");
        textView2.setVisibility(0);
        TextView textView3 = this.oneClickCheckoutView.guestEmailTv;
        Intrinsics.checkNotNullExpressionValue(textView3, "guestEmailTv");
        textView3.setVisibility(0);
        View view3 = this.oneClickCheckoutView.contactInfoDivider;
        Intrinsics.checkNotNullExpressionValue(view3, "contactInfoDivider");
        view3.setVisibility(0);
        MAIconWithTextCompoundView mAIconWithTextCompoundView = this.oneClickCheckoutView.sponsoredCardView;
        Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView, "sponsoredCardView");
        mAIconWithTextCompoundView.setVisibility(0);
        smoothScrollToBottom(true);
    }

    public final void showNoContentError(@NotNull MAAssetType fallbackErrorIcon, @NotNull TextWithAccessibility errorMessage) {
        Intrinsics.checkNotNullParameter(fallbackErrorIcon, "fallbackErrorIcon");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        ConstraintLayout constraintLayout = this.oneClickCheckoutView.layoutCheckoutView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutCheckoutView");
        constraintLayout.setVisibility(0);
        View view = this.oneClickCheckoutView.priceBreakDownDivider;
        Intrinsics.checkNotNullExpressionValue(view, "priceBreakDownDivider");
        view.setVisibility(8);
        MAHyperionButton mAHyperionButton = this.oneClickCheckoutView.purchaseButton;
        Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "purchaseButton");
        mAHyperionButton.setVisibility(8);
        Objects.toString(errorMessage);
        showPaymentError$default(this, fallbackErrorIcon, errorMessage, null, 4, null);
    }

    public final void showPaymentError(@NotNull MAAssetType errorIcon, @NotNull TextWithAccessibility errorMessage, @Nullable OrionPamOneClickViewModel.OneClickPaymentEvent.PaymentError.ErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorIcon, "errorIcon");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Objects.toString(errorMessage);
        Objects.toString(errorType);
        ConstraintLayout constraintLayout = this.oneClickCheckoutView.layoutCheckoutView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "layoutCheckoutView");
        constraintLayout.setVisibility(0);
        MAWarningView mAWarningView = this.oneClickCheckoutView.warningCompoundView;
        Intrinsics.checkNotNullExpressionValue(mAWarningView, "warningCompoundView");
        mAWarningView.setVisibility(0);
        FrameLayout frameLayout = this.oneClickCheckoutView.oneClickPurchaseFragment;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "oneClickPurchaseFragment");
        frameLayout.setVisibility(0);
        smoothScrollToBottom(true);
        this.oneClickCheckoutView.warningCompoundView.setConfig(new MAWarningView.Config(errorIcon, R.color.hyperion_orange_700, R.color.orion_pam_one_click_warning_background_color, errorMessage, this.rendererFactory, (ViewMargins) null, false, R.style.OrionPaymentsPaymentError, true, (MAWarningView.RetryAction) null, 544, (DefaultConstructorMarker) null));
        if (errorType == OrionPamOneClickViewModel.OneClickPaymentEvent.PaymentError.ErrorType.DECLINED) {
            TextView textView = this.oneClickCheckoutView.legalTermsTv;
            Intrinsics.checkNotNullExpressionValue(textView, "legalTermsTv");
            textView.setVisibility(8);
            MAIconWithTextCompoundView mAIconWithTextCompoundView = this.oneClickCheckoutView.sponsoredCardView;
            Intrinsics.checkNotNullExpressionValue(mAIconWithTextCompoundView, "sponsoredCardView");
            mAIconWithTextCompoundView.setVisibility(8);
            MAHyperionButton mAHyperionButton = this.oneClickCheckoutView.purchaseButton;
            Intrinsics.checkNotNullExpressionValue(mAHyperionButton, "purchaseButton");
            mAHyperionButton.setVisibility(8);
        }
    }

    public final void showSessionLoadError(@NotNull final BannerState bannerState) {
        Intrinsics.checkNotNullParameter(bannerState, "bannerState");
        Objects.toString(bannerState);
        ComposeView composeView = this.oneClickCheckoutView.errorComposedView;
        composeView.setVisibility(0);
        composeView.setViewCompositionStrategy(f3.d.b);
        composeView.setContent(v.c(-1449467625, true, new Function2() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.b
            public final Object invoke(Object obj, Object obj2) {
                return OrionPamOneClickCheckoutViewWrapper.showSessionLoadError$lambda$0$0(bannerState, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        showExpandedDPayView();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.CustomNestedScrollView] */
    public final void smoothScrollToBottom(final boolean isScrollEnabled) {
        View childAt;
        final ?? r2 = this.parentScrollView;
        if (r2 == 0 || (childAt = r2.getChildAt(0)) == null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(r2.getScrollY(), childAt.getBottom());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.view.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                OrionPamOneClickCheckoutViewWrapper.smoothScrollToBottom$lambda$0$0(r2, isScrollEnabled, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(1000L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.start();
    }
}
