package com.disney.wdpro.commercecheckout.ui.mvp.presenters;

import com.disney.wdpro.bookingservices.checkout.models.ContractResponse;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.handlers.ApsContractHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.net.SocketTimeoutException;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class ViewAndSignAgreementPresenter extends BasePresenter<ViewAndSignAgreementView> {
    private static final int UNSUCCESS_STATUS = 500;
    private ApsContractHandler apsContractHandler;
    private CommerceCheckoutDataManager commerceCheckoutDataManager;
    private CheckoutNavigationHandler navigationHandler;
    private ReviewAndPurchaseConfiguration reviewAndPurchaseConfiguration;
    private boolean salesChatActive;
    private boolean savePdfClicked;
    private boolean sectionKeyPressed;
    private boolean shouldReset;

    @Inject
    protected ViewAndSignAgreementPresenter(Bus bus, CommerceCheckoutDataManager commerceCheckoutDataManager, ApsContractHandler apsContractHandler) {
        super(bus);
        this.commerceCheckoutDataManager = commerceCheckoutDataManager;
        this.apsContractHandler = apsContractHandler;
    }

    private void checkUnSuccessStatusException(i0 i0Var, CommerceCheckoutDataManager.ContractEvent contractEvent) {
        try {
            if (i0Var.getStatusCode() == UNSUCCESS_STATUS) {
                ((ViewAndSignAgreementView) this.view).showFetchContractTimeOutAlert();
                contractEvent.getThrowable();
                i0Var.getStatusMessage();
            } else {
                h0.a aVar = (h0.a) ((h0) i0Var.getServiceError()).getErrors().get(0);
                if (aVar.getSystemErrorCode() == null || !aVar.getSystemErrorCode().equals("074443")) {
                    ((ViewAndSignAgreementView) this.view).showServiceFailureAlert();
                } else {
                    ((ViewAndSignAgreementView) this.view).showNonFloridaResidentAlertMessage();
                }
            }
        } catch (Exception unused) {
            ((ViewAndSignAgreementView) this.view).showServiceFailureAlert();
            contractEvent.getThrowable();
        }
    }

    private void handleContractErrors(CommerceCheckoutDataManager.ContractEvent contractEvent) {
        Throwable throwable = contractEvent.getThrowable();
        if (throwable instanceof i0) {
            checkUnSuccessStatusException((i0) throwable, contractEvent);
            return;
        }
        if (!(throwable instanceof SocketTimeoutException)) {
            ((ViewAndSignAgreementView) this.view).showServiceFailureAlert();
            contractEvent.getThrowable();
        } else {
            ((ViewAndSignAgreementView) this.view).showFetchContractTimeOutAlert();
            contractEvent.getThrowable();
            ((SocketTimeoutException) throwable).getMessage();
        }
    }

    private boolean shouldReset() {
        return (!this.shouldReset || !this.reviewAndPurchaseConfiguration.isResetFlowEnabled() || this.salesChatActive || this.savePdfClicked || this.sectionKeyPressed) ? false : true;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void detachView() {
        super.detachView();
        this.shouldReset = true;
    }

    public void fetchContract(ExpressCheckoutRequest expressCheckoutRequest) {
        this.commerceCheckoutDataManager.fetchContract(expressCheckoutRequest);
    }

    public ContractResponse getContractResponse() {
        return this.apsContractHandler.getContractResponse();
    }

    public void init(CheckoutConfig checkoutConfig, CheckoutNavigationHandler checkoutNavigationHandler) {
        this.reviewAndPurchaseConfiguration = checkoutConfig.getReviewAndPurchaseConfiguration();
        this.navigationHandler = checkoutNavigationHandler;
    }

    public boolean isMonthlyContractSigned() {
        return this.apsContractHandler.isContractSigned();
    }

    public void onAgreementSigned() {
        this.apsContractHandler.setContractSigned(true);
    }

    @Subscribe
    public void onFetchContractResponse(CommerceCheckoutDataManager.ContractEvent contractEvent) {
        if (!contractEvent.isSuccess()) {
            handleContractErrors(contractEvent);
            return;
        }
        ContractResponse payload = contractEvent.getPayload();
        this.apsContractHandler.setContractResponse(payload);
        if (payload != null) {
            ((ViewAndSignAgreementView) this.view).showContract(payload);
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void reloadData() {
        if (!shouldReset()) {
            setSalesChatActive(false);
            setSavePdfClicked(false);
            setSectionKeyPressed(false);
        } else {
            this.navigationHandler.finishCheckoutFlowFailure();
            setSalesChatActive(false);
            setSavePdfClicked(false);
            setSectionKeyPressed(false);
        }
    }

    public void setSalesChatActive(boolean z) {
        this.salesChatActive = z;
    }

    public void setSavePdfClicked(boolean z) {
        this.savePdfClicked = z;
    }

    public void setSectionKeyPressed(boolean z) {
        this.sectionKeyPressed = z;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.BasePresenter
    public void attachView(ViewAndSignAgreementView viewAndSignAgreementView) {
        super.attachView(viewAndSignAgreementView);
        reloadData();
    }
}
