package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.support.dialog.ErrorBannerFragment;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface DisplayErrorView {
    void displayErrorBanner(String str, int i, boolean z, ErrorBannerFragment.d dVar, String str2);

    void displayErrorBanner(String str, boolean z, ErrorBannerFragment.d dVar, String str2);

    void hideErrorView();

    void showErrorView(String str, String str2);

    void showMissingFieldsError();
}
