package com.disney.wdpro.opp.dine.launcher.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import com.disney.wdpro.opp.dine.ui.adapter.EmptyViewDA;
import com.disney.wdpro.opp.dine.ui.adapter.OppGatingDA;
import com.disney.wdpro.opp.dine.ui.adapter.SimpleMessageDA;
import com.disney.wdpro.opp.dine.ui.adapter.time_slots.ArrivalWindowTimeBrickViewHolder;
import com.disney.wdpro.opp.dine.ui.arrival_window.adapter.ArrivalWindowErrorStateDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartFacilityDetailsAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.model.ArrivalWindowsViewRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.EmptyViewRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.FacilityDetailRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OpenGatingRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.SimpleMessageRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class BuyFlowLauncherAdapter extends e<g> {
    private ArrivalWindowsViewRecyclerModel arrivalWindowsViewRecyclerModel;

    public BuyFlowLauncherAdapter(MenuErrorMessageDA.MenuErrorMessageActions menuErrorMessageActions, TutorialInterstitialDA.TutorialActions tutorialActions, OppGatingDA.Actions actions, ArrivalWindowTimeBrickViewHolder.ArrivalWindowViewHolderActions arrivalWindowViewHolderActions) {
        m1 m1Var = new m1();
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(MenuErrorMessageDA.VIEW_TYPE, MenuErrorMessageAccessibilityDA.createDecorator(menuErrorMessageActions));
        ((e) this).delegateAdapters.k(TutorialInterstitialDA.VIEW_TYPE, new TutorialInterstitialDA(tutorialActions));
        ((e) this).delegateAdapters.k(6100, new OppGatingDA(actions));
        ((e) this).delegateAdapters.k(2008, CartFacilityDetailsAccessibilityDA.createDecorator());
        ((e) this).delegateAdapters.k(10001, new MenuArrivalTimeWindowsDA(arrivalWindowViewHolderActions));
        ((e) this).delegateAdapters.k(10002, new ArrivalWindowErrorStateDA());
        ((e) this).delegateAdapters.k(800, new SimpleMessageDA());
        ((e) this).delegateAdapters.k(801, new EmptyViewDA());
    }

    public void displayError(MenuErrorRecyclerModel menuErrorRecyclerModel) {
        ((e) this).items.clear();
        ((e) this).items.add(menuErrorRecyclerModel);
        notifyDataSetChanged();
    }

    public void displayOppGatingView(OpenGatingRecyclerModel openGatingRecyclerModel) {
        ((e) this).items.clear();
        ((e) this).items.add(openGatingRecyclerModel);
        notifyDataSetChanged();
    }

    public void displayTutorial(TutorialInterstitialRecyclerModel tutorialInterstitialRecyclerModel) {
        ((e) this).items.clear();
        ((e) this).items.add(tutorialInterstitialRecyclerModel);
        notifyDataSetChanged();
    }

    public void setSelectedArrivalWindow(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel) {
        int iIndexOf = ((e) this).items.indexOf(this.arrivalWindowsViewRecyclerModel);
        if (iIndexOf == -1) {
            return;
        }
        this.arrivalWindowsViewRecyclerModel.setSelectedTimeBrick(mobileOrderArrivalWindowTimeBrickModel);
        notifyItemChanged(iIndexOf);
    }

    public void showArrivalTimeWindowView(FacilityDetailRecyclerModel facilityDetailRecyclerModel, ArrivalWindowsViewRecyclerModel arrivalWindowsViewRecyclerModel, SimpleMessageRecyclerModel simpleMessageRecyclerModel) {
        if (facilityDetailRecyclerModel == null || arrivalWindowsViewRecyclerModel == null) {
            return;
        }
        this.arrivalWindowsViewRecyclerModel = arrivalWindowsViewRecyclerModel;
        ((e) this).items.clear();
        ((e) this).items.add(facilityDetailRecyclerModel);
        ((e) this).items.add(arrivalWindowsViewRecyclerModel);
        if (simpleMessageRecyclerModel != null) {
            ((e) this).items.add(new EmptyViewRecyclerModel(OppDineViewUtils.dpToPx(30)));
            ((e) this).items.add(simpleMessageRecyclerModel);
        }
        notifyDataSetChanged();
    }

    public void showErrorMessage(ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel arrivalWindowErrorStateModel) {
        ((e) this).items.clear();
        ((e) this).items.add(arrivalWindowErrorStateModel);
        notifyDataSetChanged();
    }
}
