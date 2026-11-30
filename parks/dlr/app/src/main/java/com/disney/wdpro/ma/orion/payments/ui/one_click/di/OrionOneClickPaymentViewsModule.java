package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import android.view.View;
import android.widget.TextSwitcher;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.payments.databinding.LayoutOrionOneClickCheckoutBinding;
import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickPaymentFragment;
import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickTransitionStateMachine;
import com.disney.wdpro.ma.orion.payments.ui.one_click.adapter.SupportedCardListAdapter;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickCheckoutViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.OrionOneClickInlineLoaderViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.OrionOneClickLegalTermsViewWrapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.view.legal.adapter.OrionOneClickTermsAndConditionsAdapter;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0001¢\u0006\u0002\b\u0016J-\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eJ\r\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!J\u0015\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/di/OrionOneClickPaymentViewsModule;", MAAnalyticsSList.EMPTY, "parentScrollView", "Landroidx/core/widget/NestedScrollView;", "checkoutView", "Lcom/disney/wdpro/ma/orion/payments/databinding/LayoutOrionOneClickCheckoutBinding;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "termsAndConditionsRv", "Landroidx/recyclerview/widget/RecyclerView;", "paymentSheetTitle", "Landroid/widget/TextSwitcher;", "paymentSheetTitleDivider", "Landroid/view/View;", "childFragmentManager", "Landroidx/fragment/app/FragmentManager;", "<init>", "(Landroidx/core/widget/NestedScrollView;Lcom/disney/wdpro/ma/orion/payments/databinding/LayoutOrionOneClickCheckoutBinding;Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/TextSwitcher;Landroid/view/View;Landroidx/fragment/app/FragmentManager;)V", "provideSupportedCardListAdapter", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "provideSupportedCardListAdapter$orion_payments_release", "provideCheckoutViewWrapper", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickCheckoutViewWrapper;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionToPixelTransformer;", "supportedCardListAdapter", "destination", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "provideCheckoutViewWrapper$orion_payments_release", "provideInlineLoaderViewWrapper", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/OrionOneClickInlineLoaderViewWrapper;", "provideInlineLoaderViewWrapper$orion_payments_release", "provideLegalTermsViewWrapper", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/OrionOneClickLegalTermsViewWrapper;", "termsAndConditionsAdapter", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/view/legal/adapter/OrionOneClickTermsAndConditionsAdapter;", "provideLegalTermsViewWrapper$orion_payments_release", "provideTransitionStateMachine", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionOneClickTransitionStateMachine;", "crossFadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "provideTransitionStateMachine$orion_payments_release", "Companion", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOneClickPaymentViewsModule {

    @NotNull
    public static final String INLINE_LOADER_TAG = "OrionOneClickPaymentInlineLoader";

    @NotNull
    private final LayoutOrionOneClickCheckoutBinding checkoutView;

    @NotNull
    private final FragmentManager childFragmentManager;

    @NotNull
    private final VistaRadialLoader inlineLoader;

    @NotNull
    private final NestedScrollView parentScrollView;

    @NotNull
    private final TextSwitcher paymentSheetTitle;

    @NotNull
    private final View paymentSheetTitleDivider;

    @NotNull
    private final RecyclerView termsAndConditionsRv;

    public OrionOneClickPaymentViewsModule(@NotNull NestedScrollView nestedScrollView, @NotNull LayoutOrionOneClickCheckoutBinding layoutOrionOneClickCheckoutBinding, @NotNull VistaRadialLoader vistaRadialLoader, @NotNull RecyclerView recyclerView, @NotNull TextSwitcher textSwitcher, @NotNull View view, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "parentScrollView");
        Intrinsics.checkNotNullParameter(layoutOrionOneClickCheckoutBinding, "checkoutView");
        Intrinsics.checkNotNullParameter(vistaRadialLoader, "inlineLoader");
        Intrinsics.checkNotNullParameter(recyclerView, "termsAndConditionsRv");
        Intrinsics.checkNotNullParameter(textSwitcher, "paymentSheetTitle");
        Intrinsics.checkNotNullParameter(view, "paymentSheetTitleDivider");
        Intrinsics.checkNotNullParameter(fragmentManager, "childFragmentManager");
        this.parentScrollView = nestedScrollView;
        this.checkoutView = layoutOrionOneClickCheckoutBinding;
        this.inlineLoader = vistaRadialLoader;
        this.termsAndConditionsRv = recyclerView;
        this.paymentSheetTitle = textSwitcher;
        this.paymentSheetTitleDivider = view;
        this.childFragmentManager = fragmentManager;
    }

    @NotNull
    public final OrionOneClickCheckoutViewWrapper provideCheckoutViewWrapper$orion_payments_release(@NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull MADimensionToPixelTransformer dimensionTransformer, @NotNull SupportedCardListAdapter supportedCardListAdapter, @NotNull OrionDestination destination) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(supportedCardListAdapter, "supportedCardListAdapter");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new OrionOneClickCheckoutViewWrapper(this.checkoutView, rendererFactory, dimensionTransformer, supportedCardListAdapter, destination);
    }

    @NotNull
    public final OrionOneClickInlineLoaderViewWrapper provideInlineLoaderViewWrapper$orion_payments_release() {
        return new OrionOneClickInlineLoaderViewWrapper(this.inlineLoader, INLINE_LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionOneClickPaymentFragment.class).getSimpleName());
    }

    @NotNull
    public final OrionOneClickLegalTermsViewWrapper provideLegalTermsViewWrapper$orion_payments_release(@NotNull OrionOneClickTermsAndConditionsAdapter termsAndConditionsAdapter) {
        Intrinsics.checkNotNullParameter(termsAndConditionsAdapter, "termsAndConditionsAdapter");
        return new OrionOneClickLegalTermsViewWrapper(this.termsAndConditionsRv, termsAndConditionsAdapter);
    }

    @NotNull
    public final SupportedCardListAdapter provideSupportedCardListAdapter$orion_payments_release(@NotNull MAAssetTypeRendererFactory rendererFactory) {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        return new SupportedCardListAdapter(rendererFactory);
    }

    @NotNull
    public final OrionOneClickTransitionStateMachine provideTransitionStateMachine$orion_payments_release(@NotNull MACrossFadeAnimator crossFadeAnimator) {
        Intrinsics.checkNotNullParameter(crossFadeAnimator, "crossFadeAnimator");
        NestedScrollView nestedScrollView = this.parentScrollView;
        LinearLayoutCompat linearLayoutCompat = this.checkoutView.layoutCheckoutView;
        Intrinsics.checkNotNullExpressionValue(linearLayoutCompat, "layoutCheckoutView");
        return new OrionOneClickTransitionStateMachine(nestedScrollView, linearLayoutCompat, this.inlineLoader, this.paymentSheetTitle, this.paymentSheetTitleDivider, this.termsAndConditionsRv, crossFadeAnimator, this.childFragmentManager);
    }
}
