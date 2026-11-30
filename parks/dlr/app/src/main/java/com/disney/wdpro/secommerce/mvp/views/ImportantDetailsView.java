package com.disney.wdpro.secommerce.mvp.views;

import com.disney.wdpro.secommerce.ui.model.ImportantDetailsItem;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface ImportantDetailsView extends BaseView {
    void addDividingLine();

    void addImportantDetails(ImportantDetailsItem importantDetailsItem);

    void clearViews();

    void displayErrorLoader();

    void removeErrorLoader();

    void setImportantDetailsScreenTitle(String str);

    void showErrorBanner(Throwable th);
}
