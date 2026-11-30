package com.disney.wdpro.opp.dine.dine_plan_options;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.core.content.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryCouponUserSelection;
import com.disney.wdpro.opp.dine.dine_plan_options.adapter.DinePlanOptionsAdapter;
import com.disney.wdpro.opp.dine.dine_plan_options.adapter.DinePlanOptionsViewDA;
import com.disney.wdpro.opp.dine.dine_plan_options.adapter.SlideInOutItemAnimator;
import com.disney.wdpro.opp.dine.dine_plan_options.di.DinePlanOptionsSubComponent;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.CouponPair;
import com.disney.wdpro.opp.dine.ui.model.DinePlanOptionsEntitlementRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanOptionsViewModel;
import com.disney.wdpro.support.anim.e;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.widget.Loader;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class DinePlanOptionsFragment extends BuyFlowBaseFragment<DinePlanOptionsPresenter> implements DinePlanOptionsView, DinePlanOptionsViewDA.ActionsListener {
    private static final String BANNER_TAG = "DinePlanOptionsErrorBannerTag";
    private static final String CART_ENTRY_PARAM = "CART_ENTRY_PARAM";
    private static final String DINE_PLAN_MAP_PARAM = "DINE_PLAN_MAP_PARAM";
    private SlideInOutItemAnimator.AnimationListener animationListener = new SlideInOutItemAnimator.AnimationListener() { // from class: com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment.1
        @Override // com.disney.wdpro.opp.dine.dine_plan_options.adapter.SlideInOutItemAnimator.AnimationListener
        public void onAddAnimationEnd() {
            DinePlanOptionsFragment.this.recyclerView.setBackgroundColor(a.getColor(DinePlanOptionsFragment.this.getContext(), R.color.sb_line_gray));
        }

        @Override // com.disney.wdpro.opp.dine.dine_plan_options.adapter.SlideInOutItemAnimator.AnimationListener
        public void onAddAnimationStart() {
            DinePlanOptionsFragment.this.recyclerView.setBackgroundColor(a.getColor(DinePlanOptionsFragment.this.getContext(), R.color.white));
        }

        @Override // com.disney.wdpro.opp.dine.dine_plan_options.adapter.SlideInOutItemAnimator.AnimationListener
        public void onRemoveAnimationEnd() {
            DinePlanOptionsFragment.this.recyclerView.setBackgroundColor(a.getColor(DinePlanOptionsFragment.this.getContext(), R.color.white));
        }

        @Override // com.disney.wdpro.opp.dine.dine_plan_options.adapter.SlideInOutItemAnimator.AnimationListener
        public void onRemoveAnimationStart() {
            DinePlanOptionsFragment.this.recyclerView.setBackgroundColor(a.getColor(DinePlanOptionsFragment.this.getContext(), R.color.white));
        }
    };
    private DinePlanOptionsAdapter dinePlanOptionsAdapter;
    private Listener listener;
    private Loader loader;
    private View loaderContainer;
    private RecyclerView recyclerView;
    private Button saveButton;

    public interface Listener {
        DinePlanOptionsSubComponent getDinePlanOptionsSubComponent();

        void navigateOneStepBack();
    }

    public static FragmentNavigationEntry createFragmentNavigationEntry(CartEntry cartEntry, HashMap<String, CouponPair> map) {
        return new FragmentNavigationEntry.b(newInstance(cartEntry, map)).withAnimations(new e()).k();
    }

    public static DinePlanOptionsFragment newInstance(CartEntry cartEntry, HashMap<String, CouponPair> map) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(CART_ENTRY_PARAM, cartEntry);
        bundle.putSerializable(DINE_PLAN_MAP_PARAM, map);
        DinePlanOptionsFragment dinePlanOptionsFragment = new DinePlanOptionsFragment();
        dinePlanOptionsFragment.setArguments(bundle);
        return dinePlanOptionsFragment;
    }

    private void setSaveEnabledAndContentDescription(boolean z) {
        this.saveButton.setEnabled(z);
        this.saveButton.setContentDescription(getString(z ? R.string.opp_dine_accessibility_options_save_button_enabled : R.string.opp_dine_accessibility_options_save_button_disabled));
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void displayDinePlanOptions(DinePlanOptionsViewModel dinePlanOptionsViewModel) {
        this.activityActions.setHeaderTitle(dinePlanOptionsViewModel.getHeader());
        this.saveButton.setText(dinePlanOptionsViewModel.getSaveCta());
        this.loader.setMessage(dinePlanOptionsViewModel.getLoaderMessage());
        this.dinePlanOptionsAdapter.setDinePlanOptionsDetails(dinePlanOptionsViewModel);
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void enableHeader() {
        this.activityActions.enableHeader();
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    protected int getContentViewResId() {
        return R.layout.opp_dine_plan_options_fragment;
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void hideFooterMessageAndDisableSaveButton() {
        this.dinePlanOptionsAdapter.hideDisclaimerMessage();
        this.recyclerView.setBackgroundResource(R.color.white);
        setSaveEnabledAndContentDescription(false);
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void hideLoader() {
        this.activityActions.enableHeader();
        this.loaderContainer.setVisibility(8);
        setSaveEnabledAndContentDescription(true);
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void navigateToCart() {
        this.listener.navigateOneStepBack();
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.activityActions.removeAllHeaderRightViews();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(CART_ENTRY_PARAM)) {
            throw new IllegalStateException("DinePlanOptionsFragment must receive a CartEntry in the arguments Bundle");
        }
        ((DinePlanOptionsPresenter) getPresenter()).displayDinePlanOptionsForCartItem(this.buyFlowActions.getSession(), (CartEntry) arguments.getSerializable(CART_ENTRY_PARAM), (HashMap) arguments.getSerializable(DINE_PLAN_MAP_PARAM));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.buy_flow.BuyFlowBaseFragment, com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement DinePlanOptionsFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.dinePlanOptionsAdapter = new DinePlanOptionsAdapter(this);
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.adapter.DinePlanOptionsViewDA.ActionsListener
    public void onOptionSelected(int i, CartEntryCouponUserSelection cartEntryCouponUserSelection, DinePlanOptionsEntitlementRecyclerModel dinePlanOptionsEntitlementRecyclerModel) {
        ((DinePlanOptionsPresenter) getPresenter()).onDinePlanOptionSelected(cartEntryCouponUserSelection);
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.saveButton = (Button) view.findViewById(R.id.opp_dine_plan_options_save_btn);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.opp_dine_plan_recycler_view);
        this.recyclerView = recyclerViewFindViewById;
        recyclerViewFindViewById.setAdapter(this.dinePlanOptionsAdapter);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setItemAnimator(new SlideInOutItemAnimator(getContext(), this.animationListener));
        this.saveButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ((DinePlanOptionsPresenter) DinePlanOptionsFragment.this.getPresenter()).onSaveSelectionClick();
            }
        });
        View viewFindViewById = view.findViewById(R.id.opp_dine_plan_options_loader_container);
        this.loaderContainer = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
            }
        });
        this.loader = view.findViewById(R.id.opp_dine_plan_options_loader);
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void showErrorBanner(String str) {
        this.activityActions.showErrorBanner(str, null, BANNER_TAG, c.c.SERVICE_ERROR_RETRY, true, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsFragment.4
            public void onErrorBannerDismiss(String str2) {
            }

            public void onErrorBannerRetry(String str2) {
                ((DinePlanOptionsPresenter) DinePlanOptionsFragment.this.getPresenter()).onSaveSelectionClick();
            }
        });
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void showFooterMessageAndEnableSaveButton(String str) {
        this.dinePlanOptionsAdapter.showDisclaimerMessage();
        setSaveEnabledAndContentDescription(true);
        this.recyclerView.smoothScrollToPosition(this.dinePlanOptionsAdapter.getItemCount() - 1);
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void showLoader() {
        this.activityActions.disableHeader();
        setSaveEnabledAndContentDescription(false);
        this.loaderContainer.setVisibility(0);
    }

    @Override // com.disney.wdpro.opp.dine.dine_plan_options.DinePlanOptionsView
    public void updateCartItemFooter(CartItemFooterRecyclerModel cartItemFooterRecyclerModel) {
        this.dinePlanOptionsAdapter.updateCartItemFooterView(cartItemFooterRecyclerModel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.opp.dine.common.OPPBaseFragment
    public DinePlanOptionsPresenter createPresenter() {
        return this.listener.getDinePlanOptionsSubComponent().getDinePlanOptionsPresenter();
    }
}
