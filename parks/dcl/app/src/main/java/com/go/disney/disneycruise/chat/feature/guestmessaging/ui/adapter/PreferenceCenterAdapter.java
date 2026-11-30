package com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter;

import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PreferenceCenterAdapter extends MultiViewTypeAdapter {
    private final PromoPreferenceOptionDelegate preferenceOptionDelegate;

    public PreferenceCenterAdapter() {
        PromoPreferenceOptionDelegate promoPreferenceOptionDelegate = new PromoPreferenceOptionDelegate();
        this.preferenceOptionDelegate = promoPreferenceOptionDelegate;
        putDelegate(0, promoPreferenceOptionDelegate);
    }

    public void setItems(List<PromoPreferenceOption> items) {
        clearItemList();
        addItems(0, items);
    }

    public void clearItems() {
        clearItemList();
    }

    public void setPromoSelectedListener(PromoPreferenceOptionDelegate.OnInteractionListener onInteractionListener) {
        this.preferenceOptionDelegate.setOnInteractionListener(onInteractionListener);
    }

    public void setPreferenceOptionsEnabled(boolean enabled) {
        for (int i = 0; i < getItemCount(); i++) {
            if (getItemViewType(i) == 0) {
                ((PromoPreferenceOption) getItem(i)).setEnabled(enabled);
            }
        }
        notifyDataSetChanged();
    }
}
