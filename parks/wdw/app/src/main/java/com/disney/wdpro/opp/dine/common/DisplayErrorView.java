package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.support.dialog.p;

/* JADX INFO: loaded from: classes14.dex */
public interface DisplayErrorView {
    void displayErrorBanner(String str, int i, boolean z, p.d dVar, String str2);

    void displayErrorBanner(String str, boolean z, p.d dVar, String str2);

    void hideErrorView();

    void showErrorView(String str, String str2);

    void showMissingFieldsError();
}
