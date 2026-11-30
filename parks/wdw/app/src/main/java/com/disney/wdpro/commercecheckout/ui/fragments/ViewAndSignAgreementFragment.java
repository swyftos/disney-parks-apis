package com.disney.wdpro.commercecheckout.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.r;
import com.disney.wdpro.bookingservices.checkout.BookingApiErrorMessageInterface;
import com.disney.wdpro.bookingservices.checkout.models.ContractResponse;
import com.disney.wdpro.bookingservices.checkout.models.contract.Contract;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.analytics.TrackStates;
import com.disney.wdpro.commercecheckout.analytics.managers.SignContractAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.dto.SignContractDTO;
import com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ViewAndSignAgreementPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView;
import com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView;
import com.disney.wdpro.commercecheckout.ui.utils.contract.Cell;
import com.disney.wdpro.commercecheckout.ui.utils.contract.CellFactory;
import com.disney.wdpro.commercecheckout.ui.utils.contract.LinkCell;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commercecheckout.util.SpUtil;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class ViewAndSignAgreementFragment extends SalesLegalCopyBaseFragment implements ViewAndSignAgreementView, CustomBackPressHandler, LinkCell.OnSectionKeyPressedCallback {
    private static final String ANALYTICS_PRODUCT_STRING = "ANALYTICS_PRODUCT_STRING";
    private static final String CONTRACT_ERROR_BANNER_TITLE = "contract";
    private static final String CONTRACT_JS_TOGGLE = "javascript:toggleSignedContractState(%d)";
    private static final String CONTRACT_RESPONSE = "CONTRACT_RESPONSE";
    private static final String EXPRESS_CHECKOUT_REQUEST = "EXPRESS_CHECKOUT_REQUEST";
    private static final boolean IS_RETRY = true;
    private static final int PADDING_WEB_VIEW = 1000;
    private static final String PDF_NAME = "annual-pass-monthly-payment-contract.pdf";
    private static final int SCALE_FACTOR = 8;
    public static final String TAG = "ViewAndSignAgreementFragment";
    public static final String TEXT_HTML = "text/html";
    private static final String TICKET_ORDER_FORM = "TICKET_ORDER_FORM";
    public static final String UTF_8 = "UTF-8";
    private AnalyticsConfiguration analyticsConfiguration;
    private SignContractAnalyticsManager analyticsManager;
    private String analyticsProductString;
    private CheckoutConfig checkoutConfig;
    private Button closeButton;
    private ContractActionListener contractActionListener;
    private WebView contractForSave;
    private LinearLayout contractHolder;
    private ContractResponse contractResponse;
    private float contractSaveWebViewScaling;
    private DisneyCheckBox disneyCheckBox;
    private ExpressCheckoutRequest expressCheckoutRequest;

    @Inject
    ViewAndSignAgreementPresenter presenter;
    private SaveAndShareView saveButton;
    private Button signButton;
    private Button signButtonOverlay;
    private SignContractDTO signContractDTO;
    private TextView signInstruction;
    private View vistaLoaderContainer;
    private VistaRadialLoader vistaRadialLoader;
    private int version = Build.VERSION.SDK_INT;
    com.disney.wdpro.support.dialog.p.d messageListener = new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.1
        public void onErrorBannerDismiss(String str) {
            ViewAndSignAgreementFragment.this.getActivity().getSupportFragmentManager().i1();
        }

        public void onErrorBannerRetry(String str) {
            ViewAndSignAgreementFragment viewAndSignAgreementFragment = ViewAndSignAgreementFragment.this;
            viewAndSignAgreementFragment.presenter.fetchContract(viewAndSignAgreementFragment.expressCheckoutRequest);
        }
    };
    private WebViewClient contractForSaveWebViewClient = new WebViewClient() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.2
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            String str2 = String.format(ViewAndSignAgreementFragment.CONTRACT_JS_TOGGLE, Integer.valueOf(ViewAndSignAgreementFragment.this.presenter.isMonthlyContractSigned() ? 1 : 0));
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl(str2);
            ViewAndSignAgreementFragment.this.stopVistaRadialLoader();
            ViewAndSignAgreementFragment.this.vistaLoaderContainer.setVisibility(8);
            int i = ViewAndSignAgreementFragment.this.presenter.isMonthlyContractSigned() ? 8 : 0;
            ViewAndSignAgreementFragment.this.disneyCheckBox.setVisibility(i);
            ViewAndSignAgreementFragment.this.signInstruction.setVisibility(i);
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl("javascript:(function(){document.body.style.paddingBottom = '1000px'})();");
            ViewAndSignAgreementFragment.this.saveButton.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f, float f2) {
            ViewAndSignAgreementFragment.this.contractSaveWebViewScaling = f2;
        }
    };
    private SaveAndShareView.ShareViewStatusListener shareViewStatusListener = new SaveAndShareView.ShareViewStatusListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.3
        @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.ShareViewStatusListener
        public void onResult(int i) {
            ViewAndSignAgreementFragment.this.handleResultFromCreatePDFFile(i);
        }

        @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.ShareViewStatusListener
        public void onStart() {
            ViewAndSignAgreementFragment.this.presenter.setSavePdfClicked(true);
            ViewAndSignAgreementFragment.this.openDocumentTree();
        }
    };

    public interface ContractActionListener {
        void onKeySectionClicked(String str, Contract contract);
    }

    private CheckoutNavigationHandler getNavigationHandler(r rVar) {
        if (rVar instanceof CheckoutNavigationHandler) {
            return getActivity();
        }
        throw new ClassCastException("The activity must implement " + CheckoutNavigationHandler.class.getSimpleName());
    }

    private String getPageStem() {
        String linkCategory = this.analyticsConfiguration.getLinkCategory();
        linkCategory.getClass();
        switch (linkCategory) {
            case "APRenewal":
            case "APSales":
            case "APUpgrade":
                return this.analyticsConfiguration.getTrackStateStem() + TrackStates.AP_COMMERCE_CHECKOUT_AGREEMENT_STEM;
            default:
                return this.analyticsConfiguration.getTrackStateStem() + TrackStates.COMMERCE_CHECKOUT_AGREEMENT_STEM;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResultFromCreatePDFFile(int i) {
        stopVistaRadialLoader();
        this.vistaLoaderContainer.setVisibility(8);
        if (i == -1) {
            showErrorMessage(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_FAIL_TITLE), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_FAIL_MESSAGE).replace("[fileName]", CONTRACT_ERROR_BANNER_TITLE), false);
        } else if (i != 0) {
            showNonErrorMessage(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_SUCCESS_TITLE), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_SUCCESS_MESSAGE).replace("[title]", CONTRACT_ERROR_BANNER_TITLE));
        } else {
            showErrorMessage(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVING_MESSAGE), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVING_AS_PDF_MESSAGE), false, false);
        }
    }

    private void initializeContract(ContractResponse contractResponse) {
        List listAsList = Arrays.asList(contractResponse.getContract());
        for (int i = 0; i < listAsList.size(); i++) {
            Contract contract = (Contract) listAsList.get(i);
            LinearLayout linearLayout = new LinearLayout(getActivity());
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            if (contract.getAttributes().getBorderStyleKey() != null) {
                int thicknessKey = contract.getAttributes().getBorderStyleKey().getThicknessKey();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setStroke(thicknessKey, getActivity().getResources().getColor(R.color.black));
                linearLayout.setBackground(gradientDrawable);
                int dimension = (int) getContext().getResources().getDimension(R.dimen.commerce_checkout_contract_break_padding);
                int dimension2 = (int) getContext().getResources().getDimension(R.dimen.commerce_checkout_contract_padding);
                if (thicknessKey == 0) {
                    linearLayout.setPadding(0, dimension, 0, dimension);
                } else {
                    linearLayout.setPadding(dimension2, dimension, dimension2, dimension);
                }
            }
            Cell cell = new CellFactory().getCell(contract.getCellType());
            cell.setMonthlyContractSigned(this.presenter.isMonthlyContractSigned());
            cell.create(this, contract, linearLayout);
            this.contractHolder.addView(linearLayout);
        }
        String contractForWeb = contractResponse.getContractForWeb();
        try {
            contractForWeb = URLDecoder.decode(contractForWeb, UTF_8);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
        }
        this.contractForSave.loadDataWithBaseURL(null, contractForWeb, TEXT_HTML, UTF_8, null);
        this.contractForSave.setWebViewClient(this.contractForSaveWebViewClient);
    }

    private void makeDoc(Uri uri) {
        updateVistaRadialLaoderLabel(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVING_MESSAGE));
        startVistaRadialLoader();
        this.vistaLoaderContainer.setVisibility(0);
        l5.a aVarE = l5.a.e(getActivity(), uri);
        if (aVarE == null || !aVarE.c()) {
            releasePermissions(uri);
            Toast.makeText((Context) getActivity(), (CharSequence) "Folder deleted, please choose another!", 0).show();
            openDocumentTree();
        } else {
            try {
                this.saveButton.savePDF(aVarE);
            } catch (Exception e) {
                e.printStackTrace();
                handleResultFromCreatePDFFile(-1);
            }
        }
    }

    public static ViewAndSignAgreementFragment newInstance(SignContractDTO signContractDTO, String str, ExpressCheckoutRequest expressCheckoutRequest, CheckoutConfig checkoutConfig) {
        ViewAndSignAgreementFragment viewAndSignAgreementFragment = new ViewAndSignAgreementFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(TICKET_ORDER_FORM, signContractDTO);
        bundle.putString(ANALYTICS_PRODUCT_STRING, str);
        bundle.putSerializable(CheckoutActivity.CHECKOUT_CONFIG, checkoutConfig);
        bundle.putSerializable(EXPRESS_CHECKOUT_REQUEST, expressCheckoutRequest);
        viewAndSignAgreementFragment.setArguments(bundle);
        return viewAndSignAgreementFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openDocumentTree() {
        String string = SpUtil.getString(getContext(), SpUtil.FOLDER_URI, "");
        if (string.equals("")) {
            askPermission();
        } else if (arePermissionsGranted(string)) {
            makeDoc(Uri.parse(string));
        } else {
            askPermission();
        }
    }

    private void populateContract() {
        if (this.contractResponse == null) {
            this.contractResponse = this.presenter.getContractResponse();
        }
        if (this.contractResponse == null) {
            this.presenter.fetchContract(this.expressCheckoutRequest);
            return;
        }
        stopVistaRadialLoader();
        this.vistaLoaderContainer.setVisibility(8);
        this.saveButton.setVisibility(0);
        initializeContract(this.contractResponse);
    }

    private void showErrorMessage(String str, String str2, boolean z) {
        showErrorMessage(AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), str, getContext()), str2, z, false, this.messageListener);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler
    public boolean customBackHandling() {
        return false;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsLinkCategory() {
        return this.analyticsConfiguration.getLinkCategory();
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsPageDetailName() {
        return com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData.PAGE_DETAIL_VIEW_AND_SIGN_AGREEMENT;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    public String getScreenTitle() {
        return this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_TITLE);
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        SignContractAnalyticsManager signContractAnalyticsManager = new SignContractAnalyticsManager(this.analyticsHelper, getClass().getSimpleName(), this.analyticsConfiguration, this.checkoutConfig.getCheckoutBody(), getPageStem(), this.crashHelper);
        this.analyticsManager = signContractAnalyticsManager;
        signContractAnalyticsManager.trackState(this.analyticsProductString, this.signContractDTO.getTicketCount());
        setScreenTitle();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || i != 808) {
            stopVistaRadialLoader();
            this.vistaLoaderContainer.setVisibility(8);
        } else {
            if (intent == null || (data = intent.getData()) == null) {
                return;
            }
            data.toString();
            if (Uri.decode(data.toString()).endsWith(com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData.COLON_SYMBOL)) {
                Toast.makeText((Context) getActivity(), (CharSequence) "Cannot use root folder!", 0).show();
                return;
            }
            getActivity().getContentResolver().takePersistableUriPermission(data, 3);
            SpUtil.storeString(getActivity(), SpUtil.FOLDER_URI, data.toString());
            makeDoc(data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.contractActionListener = (ContractActionListener) context;
            Bundle arguments = getArguments();
            if (arguments == null || !arguments.containsKey(CheckoutActivity.CHECKOUT_CONFIG)) {
                return;
            }
            CheckoutConfig checkoutConfig = (CheckoutConfig) arguments.getSerializable(CheckoutActivity.CHECKOUT_CONFIG);
            this.checkoutConfig = checkoutConfig;
            this.analyticsConfiguration = checkoutConfig.getAnalyticsConfiguration();
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement ContractActionListener");
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.expressCheckoutRequest = arguments.getSerializable(EXPRESS_CHECKOUT_REQUEST);
        if (bundle != null) {
            this.signContractDTO = (SignContractDTO) bundle.getSerializable(TICKET_ORDER_FORM);
            this.contractResponse = bundle.getSerializable(CONTRACT_RESPONSE);
            this.analyticsProductString = bundle.getString(ANALYTICS_PRODUCT_STRING);
        } else {
            this.signContractDTO = (SignContractDTO) arguments.getSerializable(TICKET_ORDER_FORM);
            this.analyticsProductString = arguments.getString(ANALYTICS_PRODUCT_STRING);
        }
        if (this.signContractDTO == null || this.analyticsProductString == null) {
            String simpleName = ViewAndSignAgreementFragment.class.getSimpleName();
            throw new IllegalArgumentException(simpleName + " launched without arguments. Please use " + simpleName + ".newInstance() method.");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.contract_commerce_fragment_view_and_sign_layout, viewGroup, false);
        this.vistaLoaderContainer = viewInflate.findViewById(R.id.fragment_contract_vista_container);
        VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) viewInflate.findViewById(R.id.contract_radial_vista_loader);
        this.vistaRadialLoader = vistaRadialLoader;
        setupRadialLoader(vistaRadialLoader, "LoadingView", getClass().getSimpleName());
        this.vistaLoaderContainer.setVisibility(0);
        startVistaRadialLoader();
        this.disneyCheckBox = viewInflate.findViewById(R.id.checkbox_select);
        TextView textView = (TextView) viewInflate.findViewById(R.id.sign_instruction);
        this.signInstruction = textView;
        textView.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_DISCLAIMER));
        Button button = (Button) viewInflate.findViewById(R.id.button_sign);
        this.signButton = button;
        button.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_AGREE_AND_SIGN_BUTTON));
        Button button2 = (Button) viewInflate.findViewById(R.id.button_sign_overlay);
        this.signButtonOverlay = button2;
        button2.setContentDescription(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_AGREE_AND_SIGN_BUTTON) + " " + this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.BUTTON_DISABLED_ACCESSIBILITY));
        this.signButtonOverlay.setVisibility(0);
        this.contractHolder = (LinearLayout) viewInflate.findViewById(R.id.contract_holder);
        this.contractForSave = (WebView) viewInflate.findViewById(R.id.contract_for_save);
        ((TextView) viewInflate.findViewById(R.id.contract_intro)).setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_REVIEW_TERMS));
        if (this.version >= 21) {
            WebView.enableSlowWholeDocumentDraw();
        }
        this.contractForSave.getSettings().setJavaScriptEnabled(true);
        this.contractForSave.setSaveEnabled(true);
        this.contractForSave.getSettings().setBuiltInZoomControls(true);
        Display defaultDisplay = getActivity().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        this.contractForSave.setInitialScale((int) (point.x / 8.0f));
        this.closeButton = (Button) viewInflate.findViewById(R.id.button_close);
        SaveAndShareView saveAndShareView = (SaveAndShareView) viewInflate.findViewById(R.id.save_and_share_view_contract);
        this.saveButton = saveAndShareView;
        if (saveAndShareView.findViewById(R.id.save_as_pdf) != null) {
            ((TextView) this.saveButton.findViewById(R.id.save_as_pdf)).setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_SAVE_PDF));
        }
        this.saveButton.setShareViewStatusListener(this.shareViewStatusListener);
        this.presenter.init(this.checkoutConfig, getNavigationHandler(getActivity()));
        if (this.presenter.isMonthlyContractSigned()) {
            this.signButton.setVisibility(8);
            this.signButtonOverlay.setVisibility(8);
            this.closeButton.setVisibility(0);
        } else {
            this.closeButton.setVisibility(8);
        }
        this.disneyCheckBox.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_CONFIRM_AGE));
        this.disneyCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (ViewAndSignAgreementFragment.this.vistaLoaderContainer.getVisibility() == 0) {
                    ViewAndSignAgreementFragment.this.signButtonOverlay.setEnabled(true);
                    ViewAndSignAgreementFragment.this.signButton.setEnabled(false);
                } else {
                    ViewAndSignAgreementFragment.this.signButtonOverlay.setVisibility(z ? 8 : 0);
                    ViewAndSignAgreementFragment.this.signButton.setEnabled(z);
                }
            }
        });
        this.signButtonOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewAndSignAgreementFragment viewAndSignAgreementFragment = ViewAndSignAgreementFragment.this;
                viewAndSignAgreementFragment.showErrorMessage("", viewAndSignAgreementFragment.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_CONFIRM_AGE_ERROR_MESSAGE), false, false);
            }
        });
        this.signButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewAndSignAgreementFragment.this.presenter.onAgreementSigned();
                ViewAndSignAgreementFragment.this.analyticsManager.trackSignButtonAction();
                ViewAndSignAgreementFragment.this.getActivity().getSupportFragmentManager().i1();
            }
        });
        this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewAndSignAgreementFragment.this.getActivity().getSupportFragmentManager().i1();
            }
        });
        this.saveButton.setSaveAndShareViewClient(new SaveAndShareView.SaveAndShareViewClient<WebView>() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment.8
            @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.SaveAndShareViewClient
            public SaveAndShareView.MetaData getMetaData() {
                return new SaveAndShareView.MetaData.MetaDataBuilder().withOutputFileName(ViewAndSignAgreementFragment.PDF_NAME).withOutputFileType(SaveAndShareView.MetaData.OutputFileType.PDF).addExtra(SaveAndShareView.MetaData.Extra.VERTICAL_PADDING, Integer.valueOf(ViewAndSignAgreementFragment.PADDING_WEB_VIEW)).addExtra(SaveAndShareView.MetaData.Extra.VERTICAL_SCALING, Float.valueOf(ViewAndSignAgreementFragment.this.contractSaveWebViewScaling)).build();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.SaveAndShareViewClient
            public WebView getDataToShare() {
                ViewAndSignAgreementFragment.this.analyticsManager.trackActionSaveAsPdf();
                return ViewAndSignAgreementFragment.this.contractForSave;
            }
        });
        return viewInflate;
    }

    public void onNavigateToSalesChatScreen() {
        this.presenter.setSalesChatActive(true);
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        this.presenter.detachView();
        super.onPause();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        this.presenter.attachView((ViewAndSignAgreementView) this);
        populateContract();
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(CONTRACT_RESPONSE, this.contractResponse);
        bundle.putSerializable(TICKET_ORDER_FORM, this.signContractDTO);
        bundle.putString(ANALYTICS_PRODUCT_STRING, this.analyticsProductString);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.utils.contract.LinkCell.OnSectionKeyPressedCallback
    public void onSectionKeyPressed(String str, Contract contract) {
        this.presenter.setSectionKeyPressed(true);
        this.analyticsManager.trackActionSectionKeyPressed(str.replaceAll(getString(R.string.ap_commerce_whitespace_regex), getString(R.string.ticket_sales_cd_hyphen)));
        this.contractActionListener.onKeySectionClicked(str, contract);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView
    public void showContract(ContractResponse contractResponse) {
        this.contractResponse = contractResponse;
        populateContract();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView
    public void showFetchContractTimeOutAlert() {
        showErrorMessage(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_TIMEOUT_ERROR_MESSAGE), true);
    }

    public void showNonErrorMessage(String str, String str2) {
        showErrorMessage(str, str2, false, false, null);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView
    public void showNonFloridaResidentAlertMessage() {
        showErrorMessage("", this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_FLORIDA_ERROR_MESSAGE), false, true);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView
    public void showNonRetriableAlertMessage(BookingApiErrorMessageInterface.ErrorMessage errorMessage) {
        showErrorMessage(errorMessage.getTitle(), errorMessage.getBody(), false);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView
    public void showServiceFailureAlert() {
        showErrorMessage(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getAnnualPasses("commonErrorMessage").replace("[number]", this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.HELP_DESK_NUMBER)), true);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ViewAndSignAgreementView
    public void showNonRetriableAlertMessage(BookingApiErrorMessageInterface.ErrorMessage errorMessage, boolean z) {
        showErrorMessage(errorMessage.getTitle(), errorMessage.getBody(), false, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorMessage(String str, String str2, boolean z, boolean z2) {
        showErrorMessage(AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), str, getContext()), str2, z, z2, this.messageListener);
    }

    private void showErrorMessage(String str, String str2, boolean z, boolean z2, com.disney.wdpro.support.dialog.p.d dVar) {
        Banner.b bVarC = Banner.from(str2, getActivity()).C(str);
        if (z) {
            bVarC.B();
        }
        if (z2) {
            bVarC.z();
        }
        if (dVar != null) {
            bVarC.c(dVar);
        }
        bVarC.f().show(getChildFragmentManager(), TAG);
    }
}
