package com.disney.wdpro.secommerce.mvp.views;

import com.disney.wdpro.secommerce.ui.model.DscribeListItem;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface LearnMoreView extends BaseView {
    void clearViews();

    void displayErrorLoader();

    void displayLearnMoreDetails(DscribeListItem dscribeListItem);

    void removeErrorLoader();

    void setLearnMoreScreenTitle(String str);

    void showErrorBanner(Throwable th);
}
