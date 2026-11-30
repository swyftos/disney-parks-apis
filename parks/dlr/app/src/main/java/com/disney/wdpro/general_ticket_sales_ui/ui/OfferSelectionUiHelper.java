package com.disney.wdpro.general_ticket_sales_ui.ui;

import android.content.Context;
import android.widget.LinearLayout;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.model.Offer;
import com.disney.wdpro.base_sales_ui_lib.views.RadioButtonDetailSelection;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class OfferSelectionUiHelper implements RadioButtonDetailSelection.RadioButtonDetailSelectionListener {
    private static final int MINIMAL_OFFER_LIST_SIZE = 1;
    private OfferSelectionListener listener;
    private LinearLayout offerSelectionLayout;
    private LinearLayout offerSelectionLayoutList;
    private ResidentOfferManager residentOfferManager;
    private HashMap<String, Offer> residentOfferMap = q1.t();

    private static final class OfferSelectionAccessibilityHelper {
        private OfferSelectionAccessibilityHelper() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String getOfferOptionContentDescription(Context context, String str, int i, int i2) {
            return context.getString(R.string.ap_commerce_offer_position, str, String.valueOf(i), String.valueOf(i2));
        }
    }

    public interface OfferSelectionListener {
        void onOfferRadioButtonsUpdate(String str);

        void onViewDetailClicked(String str);
    }

    public OfferSelectionUiHelper(ResidentOfferManager residentOfferManager, LinearLayout linearLayout, OfferSelectionListener offerSelectionListener) {
        this.residentOfferManager = residentOfferManager;
        this.offerSelectionLayout = linearLayout;
        this.offerSelectionLayoutList = (LinearLayout) linearLayout.findViewById(com.disney.wdpro.general_ticket_sales_ui.R.id.ts_offer_selection_list_layout);
        this.listener = offerSelectionListener;
    }

    private void updateRadioButtonList(String str) {
        for (int i = 0; i < this.offerSelectionLayoutList.getChildCount(); i++) {
            RadioButtonDetailSelection childAt = this.offerSelectionLayoutList.getChildAt(i);
            if (!childAt.getOfferId().equalsIgnoreCase(str)) {
                childAt.setSelected(false);
            }
        }
    }

    public void clearResidentOffersRadioButtons() {
        this.offerSelectionLayoutList.removeAllViews();
    }

    public void createResidentOffersRadioButtons() {
        List<Offer> residentOfferListFromAffiliations = this.residentOfferManager.getResidentOfferListFromAffiliations();
        if (residentOfferListFromAffiliations.size() <= 1 || this.offerSelectionLayoutList.getChildCount() != 0) {
            return;
        }
        int i = 0;
        this.offerSelectionLayout.setVisibility(0);
        int size = residentOfferListFromAffiliations.size();
        for (Offer offer : residentOfferListFromAffiliations) {
            String offerId = offer.getOfferId();
            this.residentOfferMap.put(offerId, offer);
            i++;
            OfferSelectionUiHelper offerSelectionUiHelper = this;
            offerSelectionUiHelper.offerSelectionLayoutList.addView(new RadioButtonDetailSelection(this.offerSelectionLayout.getContext(), offerSelectionUiHelper, offer.getDisplayName(), offerId, !y.b(offer.getOfferDetails()), OfferSelectionAccessibilityHelper.getOfferOptionContentDescription(this.offerSelectionLayout.getContext(), offer.getDisplayName(), i, size)));
            this = offerSelectionUiHelper;
        }
        this.initialize();
    }

    public void initialize() {
        if (this.offerSelectionLayoutList.getChildCount() > 1) {
            Offer initialOfferSelected = this.residentOfferManager.getInitialOfferSelected();
            for (int i = 0; i < this.offerSelectionLayoutList.getChildCount(); i++) {
                RadioButtonDetailSelection childAt = this.offerSelectionLayoutList.getChildAt(i);
                if (childAt.getOfferId().equals(initialOfferSelected.getOfferId())) {
                    childAt.setSelected(true);
                    onRadioButtonsSelected(childAt.getOfferId());
                }
            }
        }
    }

    public void onRadioButtonsSelected(String str) {
        this.residentOfferManager.setSelectedOffer(str);
        updateRadioButtonList(str);
        this.listener.onOfferRadioButtonsUpdate(str);
    }

    public void onViewDetailsSelected(String str) {
        this.listener.onViewDetailClicked(str);
    }
}
