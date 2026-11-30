package com.disney.wdpro.commercecheckout.ui.managers;

import android.accounts.AuthenticatorException;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.api.BookingApiClient;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.exception.ModelFactoryException;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commercecheckout.ui.PaymentWidgetConfigHelper;
import com.disney.wdpro.commercecheckout.ui.handlers.BookingErrorMessageHandler;
import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorType;
import com.disney.wdpro.commercecheckout.ui.model.ErrorMessage;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Affiliations;
import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.MissingResourceException;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class CommerceCheckoutDataManagerImpl implements CommerceCheckoutDataManager {
    protected AuthenticationManager authenticationManager;
    protected BookingApiClient bookingApiClient;
    private BookingErrorMessageHandler bookingErrorMessageHandler;
    private CheckoutBody checkoutBody;
    private o crashHelper;
    private String createOrderPathExtension;
    private String currentOrderId;
    private ExpressCheckoutModel expressCheckoutModel;
    private LambdaApiClient lambdaApiClient;
    private PaymentWidgetConfigHelper paymentWidgetConfigHelper;
    private ProcessedCards processedCards;
    private RemoteConfiguration remoteConfiguration;
    private Calendar sellableOnDate;
    private String sessionId;
    protected x time;
    protected UserApiClient userApiClient;
    private CreateOrderModel validationCreateOrderModel;

    @Inject
    public CommerceCheckoutDataManagerImpl(AuthenticationManager authenticationManager, x xVar, BookingApiClient bookingApiClient, UserApiClient userApiClient, o oVar, RemoteConfiguration remoteConfiguration, LambdaApiClient lambdaApiClient, BookingErrorMessageHandler bookingErrorMessageHandler) {
        this.authenticationManager = authenticationManager;
        this.time = xVar;
        this.bookingApiClient = bookingApiClient;
        this.userApiClient = userApiClient;
        this.crashHelper = oVar;
        this.remoteConfiguration = remoteConfiguration;
        this.lambdaApiClient = lambdaApiClient;
        this.bookingErrorMessageHandler = bookingErrorMessageHandler;
    }

    private ErrorMessage generateError(String str) {
        ErrorMessage message = this.bookingErrorMessageHandler.getMessage(BookingApiErrorType.SYSTEM_UNAVAILABLE);
        if (Affiliations.Affiliation.AffiliationType.FL_RESIDENT.name().equals(str)) {
            return getErrorMessage(BookingApiErrorType.BILLING_ADDRESS_NOT_FLORIDA);
        }
        if (Affiliations.Affiliation.AffiliationType.SOCAL_RESIDENT.name().equals(str)) {
            return getErrorMessage(BookingApiErrorType.BILLING_ADDRESS_NOT_SOUTHERN_CALIFORNIA);
        }
        if (Affiliations.Affiliation.AffiliationType.CAL_RESIDENT.name().equals(str)) {
            return getErrorMessage(BookingApiErrorType.BILLING_ADDRESS_NOT_CALIFORNIA);
        }
        return Affiliations.Affiliation.AffiliationType.CANADA_RESIDENT.name().equals(str) ? getErrorMessage(BookingApiErrorType.BILLING_ADDRESS_NOT_CANADA) : message;
    }

    private ErrorMessage getErrorMessage(BookingApiErrorType bookingApiErrorType) {
        return this.bookingErrorMessageHandler.getMessage(bookingApiErrorType);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ad A[Catch: IOException -> 0x003a, TRY_LEAVE, TryCatch #0 {IOException -> 0x003a, blocks: (B:3:0x0009, B:5:0x0021, B:7:0x002d, B:30:0x00a9, B:12:0x003d, B:14:0x0049, B:16:0x0055, B:18:0x0061, B:20:0x006d, B:22:0x0079, B:24:0x0085, B:26:0x0091, B:28:0x009d, B:31:0x00ad), top: B:41:0x0009 }] */
    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.CheckResidencyValidationLambdaEvent checkResidencyValidationLambda(List<BasicCardDetails> list, String str) {
        CommerceCheckoutDataManager.CheckResidencyValidationLambdaEvent checkResidencyValidationLambdaEvent = new CommerceCheckoutDataManager.CheckResidencyValidationLambdaEvent();
        checkResidencyValidationLambdaEvent.setAffiliationKey(str);
        try {
            LambdaApiClient.LambdaResponse lambdaResponseValidateResidency = this.lambdaApiClient.validateResidency(list.get(0).getBillingAddress().getPostalCode(), this.sessionId);
            if (lambdaResponseValidateResidency == null) {
                checkResidencyValidationLambdaEvent.setResult(false);
                checkResidencyValidationLambdaEvent.setException(new Throwable(generateError(str).getBody()));
            } else {
                if (!"Florida".equalsIgnoreCase(lambdaResponseValidateResidency.getResidence()) || !Affiliations.Affiliation.AffiliationType.FL_RESIDENT.name().equals(str)) {
                    if ((!"Southern California".equalsIgnoreCase(lambdaResponseValidateResidency.getResidence()) || (!Affiliations.Affiliation.AffiliationType.SOCAL_RESIDENT.name().equals(str) && !Affiliations.Affiliation.AffiliationType.CAL_RESIDENT.name().equals(str))) && ((!"California".equalsIgnoreCase(lambdaResponseValidateResidency.getResidence()) || !Affiliations.Affiliation.AffiliationType.CAL_RESIDENT.name().equals(str)) && ((!"Baja California".equalsIgnoreCase(lambdaResponseValidateResidency.getResidence()) || !Affiliations.Affiliation.AffiliationType.BAJA_RESIDENT.name().equals(str)) && (!"Canada".equalsIgnoreCase(lambdaResponseValidateResidency.getResidence()) || !Affiliations.Affiliation.AffiliationType.CANADA_RESIDENT.name().equals(str))))) {
                        checkResidencyValidationLambdaEvent.setResult(false);
                        checkResidencyValidationLambdaEvent.setException(new Throwable(generateError(str).getBody()));
                    }
                }
                checkResidencyValidationLambdaEvent.setResult(lambdaResponseValidateResidency);
            }
        } catch (IOException e) {
            checkResidencyValidationLambdaEvent.setResult(false);
            ErrorMessage message = this.bookingErrorMessageHandler.getMessage(BookingApiErrorType.SYSTEM_UNAVAILABLE);
            if ((e instanceof i0) && e.getStatusCode() == 400) {
                message = generateError(str);
            }
            checkResidencyValidationLambdaEvent.setException(new Throwable(message.getBody()));
        }
        this.crashHelper.trackTimedActionEnd(AdmissionOverviewConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "ResidencyValidation");
        return checkResidencyValidationLambdaEvent;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.CreateOrderResponseEvent createOrder() {
        CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent = new CommerceCheckoutDataManager.CreateOrderResponseEvent();
        CheckoutBody checkoutBody = this.checkoutBody;
        if (checkoutBody == null) {
            createOrderResponseEvent.setException(new MissingResourceException("Missing Data", "CheckoutBody", "The data necessary for create order call was not set"));
            return createOrderResponseEvent;
        }
        try {
            CreateOrderModel createOrderModelCreateOrder = this.bookingApiClient.createOrder(checkoutBody, this.createOrderPathExtension, this.sessionId, this.sellableOnDate, this.authenticationManager.getUserSwid(), this.paymentWidgetConfigHelper.isAppWidgetEnabled());
            createOrderResponseEvent.setResult(createOrderModelCreateOrder);
            this.currentOrderId = createOrderModelCreateOrder.getOrderId();
        } catch (IOException e) {
            createOrderResponseEvent.setException(e);
        } catch (ModelFactoryException e2) {
            createOrderResponseEvent.setException(e2);
        }
        this.crashHelper.trackTimedActionEnd(AdmissionOverviewConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "BookingServiceOrders");
        return createOrderResponseEvent;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.ExpressCheckoutResponseEvent expressCheckout(ExpressCheckoutRequest expressCheckoutRequest) {
        CommerceCheckoutDataManager.ExpressCheckoutResponseEvent expressCheckoutResponseEvent = new CommerceCheckoutDataManager.ExpressCheckoutResponseEvent();
        try {
            ExpressCheckoutModel expressCheckoutModelExpressCheckout = this.bookingApiClient.expressCheckout(expressCheckoutRequest, this.sessionId, this.currentOrderId, this.sellableOnDate);
            this.expressCheckoutModel = expressCheckoutModelExpressCheckout;
            expressCheckoutResponseEvent.setResult(expressCheckoutModelExpressCheckout);
        } catch (IOException e) {
            expressCheckoutResponseEvent.setException(e);
        } catch (ModelFactoryException e2) {
            expressCheckoutResponseEvent.setException(e2);
        }
        this.crashHelper.trackTimedActionEnd(AdmissionOverviewConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "BookingServiceUpdateAndSubmit");
        return expressCheckoutResponseEvent;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.ContractEvent fetchContract(ExpressCheckoutRequest expressCheckoutRequest) {
        CommerceCheckoutDataManager.ContractEvent contractEvent = new CommerceCheckoutDataManager.ContractEvent();
        contractEvent.setResult(false);
        try {
            contractEvent.setResult(this.bookingApiClient.fetchContract(expressCheckoutRequest, this.sessionId, this.currentOrderId, this.sellableOnDate));
        } catch (Exception e) {
            contractEvent.setException(e);
        }
        this.crashHelper.trackTimedActionEnd(AdmissionOverviewConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "ViewAndSignAgreementContactPreview");
        return contractEvent;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.AuthenticationTokenResponseEvent getAuthToken(String str, CreateOrderModel.PaymentSession paymentSession, Pricing pricing) {
        CommerceCheckoutDataManager.AuthenticationTokenResponseEvent authenticationTokenResponseEvent = new CommerceCheckoutDataManager.AuthenticationTokenResponseEvent();
        try {
            AuthenticationManager authenticationManager = this.authenticationManager;
            String authToken = authenticationManager.getAuthToken("com.disney.android.guest", authenticationManager.getUserSwid(), false);
            authenticationTokenResponseEvent.setResult(true);
            authenticationTokenResponseEvent.setToken(authToken);
            authenticationTokenResponseEvent.setPaymentSession(paymentSession);
            authenticationTokenResponseEvent.setPricing(pricing);
            return authenticationTokenResponseEvent;
        } catch (AuthenticatorException e) {
            e.printStackTrace();
            authenticationTokenResponseEvent.setResult(false);
            authenticationTokenResponseEvent.setException(e);
            return authenticationTokenResponseEvent;
        }
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public ExpressCheckoutModel getExpressCheckoutModel() {
        return this.expressCheckoutModel;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public ProcessedCards getProcessedCards() {
        return this.processedCards;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.UserAffiliationsResponseEvent getUserAffiliations() {
        CommerceCheckoutDataManager.UserAffiliationsResponseEvent userAffiliationsResponseEvent = new CommerceCheckoutDataManager.UserAffiliationsResponseEvent();
        try {
            userAffiliationsResponseEvent.setResult(this.userApiClient.getAffiliationsSummaryCompact(this.authenticationManager.getUserSwid()));
        } catch (Exception unused) {
        }
        return userAffiliationsResponseEvent;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CreateOrderModel getValidationCreateOrderModel() {
        return this.validationCreateOrderModel;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.CreateOrderResponseEvent handleAcceptNewPrice() {
        CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent = new CommerceCheckoutDataManager.CreateOrderResponseEvent();
        CreateOrderModel createOrderModel = this.validationCreateOrderModel;
        if (createOrderModel == null) {
            createOrderResponseEvent.setException(new MissingResourceException("Missing Data", "validationCreateOrderModel", "validationCreateOrderModel is null"));
            return createOrderResponseEvent;
        }
        createOrderResponseEvent.setResult(createOrderModel);
        this.crashHelper.trackTimedActionEnd(AdmissionOverviewConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, "BookingServiceOrders");
        return createOrderResponseEvent;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public boolean isAppWidgetEnabled() {
        return this.paymentWidgetConfigHelper.isAppWidgetEnabled();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public void setCheckoutBody(CheckoutBody checkoutBody) {
        this.checkoutBody = checkoutBody;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public void setCreateOrderPathExtension(String str) {
        this.createOrderPathExtension = str;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public void setPaymentWidgetConfigHelper(PaymentWidgetConfigHelper paymentWidgetConfigHelper) {
        this.paymentWidgetConfigHelper = paymentWidgetConfigHelper;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public void setProcessedCards(ProcessedCards processedCards) {
        this.processedCards = processedCards;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public void setSellableOnDate(Calendar calendar) {
        this.sellableOnDate = calendar;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public void setSessionId(String str) {
        this.sessionId = str;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public void setValidationCreateOrderModel(CreateOrderModel createOrderModel) {
        this.validationCreateOrderModel = createOrderModel;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager
    public CommerceCheckoutDataManager.PricingModalValidationResponseEvent validatePricing() {
        CommerceCheckoutDataManager.PricingModalValidationResponseEvent pricingModalValidationResponseEvent = new CommerceCheckoutDataManager.PricingModalValidationResponseEvent();
        try {
            pricingModalValidationResponseEvent.setResult(this.bookingApiClient.validatePricing(this.currentOrderId, this.sessionId));
            return pricingModalValidationResponseEvent;
        } catch (IOException e) {
            pricingModalValidationResponseEvent.setException(e);
            return pricingModalValidationResponseEvent;
        }
    }
}
