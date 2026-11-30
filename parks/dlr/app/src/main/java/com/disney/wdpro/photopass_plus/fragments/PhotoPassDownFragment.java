package com.disney.wdpro.photopass_plus.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSalesDownFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PhotoPassDownFragment extends BaseSalesDownFragment {

    @Inject
    com.disney.wdpro.commons.repository.b glueTextProvider;

    @Inject
    l glueTextUtil;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayDownUI$0(View view) {
        ((BaseSalesDownFragment) this).actionListener.goToBrowser(Uri.parse(((BaseSalesDownFragment) this).actionListener.getMobileWebTicketsUrl()));
        sendButtonAnalyticsAction("BuyOnWeb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayUpgradeUI$1(View view) {
        ((BaseSalesDownFragment) this).actionListener.goToMarket();
        sendButtonAnalyticsAction("UpdateMyApp");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$displayUpgradeUI$2(View view) {
        ((BaseSalesDownFragment) this).actionListener.goToBrowser(Uri.parse(((BaseSalesDownFragment) this).actionListener.getMobileWebTicketsUrl()));
        sendButtonAnalyticsAction("BuyOnWeb");
    }

    public static final PhotoPassDownFragment newInstance(SalesBaseFragment.DownScreenReasons downScreenReasons, WebStoreId webStoreId, ProductCategoryDetails productCategoryDetails) {
        PhotoPassDownFragment photoPassDownFragment = new PhotoPassDownFragment();
        Bundle bundle = new Bundle();
        bundle.putString("DOWN_SCREEN_REASONS_KEY", downScreenReasons.name());
        bundle.putSerializable("key_product_category_details", productCategoryDetails);
        bundle.putSerializable("key_web_store_id", webStoreId);
        photoPassDownFragment.setArguments(bundle);
        return photoPassDownFragment;
    }

    private String resolveGlueTextFromRes(int i) {
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(i));
    }

    protected void displayDownUI() {
        ((BaseSalesDownFragment) this).goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopass_plus.fragments.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayDownUI$0(view);
            }
        });
        ((BaseSalesDownFragment) this).downMessage.setText(resolveGlueTextFromRes(R.string.photo_pass_plus_down_message));
        String string = getString(((BaseSalesDownFragment) this).actionListener.getButtonTextResourceIdForMobileWebUrl());
        ((BaseSalesDownFragment) this).buttonText.setText(this.glueTextUtil.f(getString(R.string.photo_pass_plus_down_buy_tickets), this.glueTextProvider.f(), new Object[]{string}));
        ((BaseSalesDownFragment) this).analyticsPageName = "commerce/photopass/nopurchase";
    }

    protected void displayUpgradeUI() {
        ((BaseSalesDownFragment) this).goToUrlButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopass_plus.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayUpgradeUI$1(view);
            }
        });
        ((BaseSalesDownFragment) this).downMessage.setText(resolveGlueTextFromRes(R.string.photo_pass_plus_down_upgrade_message));
        ((BaseSalesDownFragment) this).buttonText.setText(getString(R.string.ticket_sales_down_update_my_app));
        String string = getString(((BaseSalesDownFragment) this).actionListener.getButtonTextResourceIdForMobileWebUrl());
        ((BaseSalesDownFragment) this).buyTicketsMessage.setText(this.glueTextUtil.f(getString(R.string.photo_pass_plus_down_buy_tickets), this.glueTextProvider.f(), new Object[]{string}));
        ((BaseSalesDownFragment) this).buyTicketsMessage.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopass_plus.fragments.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$displayUpgradeUI$2(view);
            }
        });
        ((BaseSalesDownFragment) this).buyTicketsMessage.setVisibility(0);
        ((BaseSalesDownFragment) this).analyticsPageName = "commerce/photopass/upgradeapp";
    }

    public String getAnalyticsPageName() {
        return ((BaseSalesDownFragment) this).analyticsPageName;
    }

    protected CharSequence getTitle() {
        return resolveGlueTextFromRes(R.string.photo_pass_plus_down_title);
    }

    public void onAttach(Context context) {
        dagger.android.support.a.b(this);
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
    }
}
