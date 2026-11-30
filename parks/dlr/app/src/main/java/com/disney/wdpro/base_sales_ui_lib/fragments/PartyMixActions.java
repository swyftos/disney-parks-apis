package com.disney.wdpro.base_sales_ui_lib.fragments;

import android.text.TextWatcher;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface PartyMixActions {
    Parties getParties();

    View getView();

    void setTextChangeListener(TextWatcher textWatcher);

    void updatePickers();
}
