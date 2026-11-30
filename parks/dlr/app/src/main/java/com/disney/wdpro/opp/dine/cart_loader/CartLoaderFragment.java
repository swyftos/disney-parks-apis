package com.disney.wdpro.opp.dine.cart_loader;

import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.cart_loader.di.CartLoaderSubComponent;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import com.disney.wdpro.support.anim.a;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class CartLoaderFragment extends BuyFlowBaseFragment<CartLoaderPresenter> implements CartLoaderView {
    public static final String TAG = "CartLoaderFragment";
    private TextAppearanceSpan headerTitleCartSizeSpan;
    private String headerTitleText;
    private Listener listener;
    private Loader loader;
    private View lottieAnimation;
    private LottieAnimationView lottieAnimationView;

    public interface Listener {
        CartLoaderSubComponent getCartLoaderSubComponent();

        void goToCart();

        void goToCartScreenFromCartLoader(boolean z);

        void navigateOneStepBack();
    }

    public static FragmentNavigationEntry newInstance() {
        return new FragmentNavigationEntry.b(new CartLoaderFragment()).withAnimations(new e()).p(TAG).k();
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderView
    public void displayCartSize(int i, boolean z) {
        Context context = getContext();
        this.activityActions.setHeaderTitle(OppDineUtils.getHeaderStringBuilder(context, i, this.headerTitleCartSizeSpan, this.headerTitleText), z ? getString(R.string.opp_dine_cart_interstitial_screen_title_content_description) : OppDineUtils.getMyOrdersHeaderContentDescription(context, i));
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    protected int getContentViewResId() {
        return R.layout.opp_dine_cart_loader_fragment;
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public RecyclerView getRecyclerView() {
        return null;
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderView
    public void goToCartScreen() {
        this.listener.goToCart();
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderView
    public void goToCartScreenFadeOutAnimation(final boolean z) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), android.R.anim.fade_out);
        animationLoadAnimation.setDuration(getResources().getInteger(android.R.integer.config_longAnimTime));
        animationLoadAnimation.setAnimationListener(new a() { // from class: com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment.2
            public void onAnimationEnd(Animation animation) {
                super.onAnimationEnd(animation);
                if (CartLoaderFragment.this.getView() == null) {
                    return;
                }
                ViewExtensionKt.setAsGone(CartLoaderFragment.this.lottieAnimation);
                CartLoaderFragment.this.listener.goToCartScreenFromCartLoader(z);
            }
        });
        this.lottieAnimation.startAnimation(animationLoadAnimation);
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderView
    public void navigateOneStepBack() {
        this.listener.navigateOneStepBack();
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.activityActions.removeAllHeaderRightViews();
        this.activityActions.setHeaderTitle(getString(R.string.opp_dine_cart_fragment_header_my_cart_text));
        ((CartLoaderPresenter) getPresenter()).checkAndShowLoader(this.buyFlowActions.getSession());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment, com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement CartLoaderFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    public void onDestroyView() {
        LottieAnimationView lottieAnimationView = this.lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.v();
            this.lottieAnimationView = null;
        }
        ViewExtensionKt.setAsGone(this.loader);
        ViewExtensionKt.setAsGone(this.lottieAnimation);
        this.loader = null;
        this.lottieAnimation = null;
        super.onDestroyView();
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onStart() {
        super.onStart();
        if (this.lottieAnimationView == null || !ViewExtensionKt.isVisible(this.lottieAnimation)) {
            return;
        }
        this.lottieAnimationView.x();
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onStop() {
        super.onStop();
        if (this.lottieAnimationView == null || !ViewExtensionKt.isVisible(this.lottieAnimation)) {
            return;
        }
        this.lottieAnimationView.t();
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.loader = view.findViewById(R.id.opp_loader);
        this.lottieAnimation = view.findViewById(R.id.opp_dine_interstitial);
        this.headerTitleCartSizeSpan = new TextAppearanceSpan(getContext(), R.style.sb_S3N);
        this.headerTitleText = getString(R.string.opp_dine_cart_fragment_header_my_cart_text);
        LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(R.id.cart_interstitial_animation);
        this.lottieAnimationView = lottieAnimationViewFindViewById;
        lottieAnimationViewFindViewById.i(new com.disney.wdpro.facilityui.activities.a() { // from class: com.disney.wdpro.opp.dine.cart_loader.CartLoaderFragment.1
            public void onAnimationRepeat(Animator animator) {
                ((CartLoaderPresenter) CartLoaderFragment.this.getPresenter()).setAnimationCycleComplete();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void onAnimationStart(Animator animator, boolean z) {
                super/*android.animation.Animator.AnimatorListener*/.onAnimationStart(animator, z);
                ((CartLoaderPresenter) CartLoaderFragment.this.getPresenter()).setDDPInterstitialAnimationStarted();
            }
        });
        OppDineViewUtils.scaleLottieAnimationView(this.lottieAnimationView);
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderView
    public void showInterstitial() {
        ViewExtensionKt.setAsVisible(this.lottieAnimation);
    }

    @Override // com.disney.wdpro.opp.dine.cart_loader.CartLoaderView
    public void showLoader() {
        ViewExtensionKt.setAsVisible(this.loader);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public CartLoaderPresenter createPresenter() {
        return this.listener.getCartLoaderSubComponent().getCartLoaderPresenter();
    }
}
