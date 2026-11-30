package com.disney.wdpro.opp.dine.launcher;

import com.disney.wdpro.opp.dine.common.MvpPresenter;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.launcher.model.BuyFlowLauncherParams;
import com.disney.wdpro.opp.dine.mvvm.restaurant.domain.model.MobileOrderArrivalWindowTimeBrickModel;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface BuyFlowLauncherPresenter extends MvpPresenter<BuyFlowLauncherView> {
    MobileOrderCopyProvider getCopyProvider();

    void initializeFetchMenu();

    void onArrivalWindowSelected(MobileOrderArrivalWindowTimeBrickModel mobileOrderArrivalWindowTimeBrickModel);

    void onClickSelectAnotherLocation();

    void onLocationValidationResult(cq.b bVar, int i);

    void onReserveDiningCTAClicked();

    void onStartOrderClick();

    void refreshArrivalWindows();

    void startInitialization(String str, OppSession oppSession, x xVar, boolean z, boolean z2, String str2, Class cls, BuyFlowLauncherParams buyFlowLauncherParams);

    void trackActionMenuError(int i);
}
