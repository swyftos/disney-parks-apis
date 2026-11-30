package com.disney.wdpro.opp.dine.activity;

import android.os.Bundle;
import com.disney.wdpro.opp.dine.common.MvpView;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface OppDineActivityView extends MvpView {
    void disableConfirmPanel();

    void dismissFlow();

    void displayArrivalWindowThawWarning(String str);

    void enableConfirmPanel();

    boolean isConfirmPanelEnabled();

    void navigateOneStepBack();

    void performNavigationToFacilitiesScreenAndCloseCurrent();

    void preventBackPress(boolean z);

    void showArrivalWindowTimesUpScreenFromNavigation(String str, String str2);

    void showConfirmPanelForNavigationToFacilitiesScreen();

    void startModuleFlow(Bundle bundle);
}
