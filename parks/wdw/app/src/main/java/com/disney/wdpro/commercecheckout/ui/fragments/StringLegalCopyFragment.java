package com.disney.wdpro.commercecheckout.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.utils.ListTagHandler;
import com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView;
import com.disney.wdpro.commercecheckout.ui.utils.contract.StringLegalCopyConfig;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commercecheckout.util.SpUtil;
import com.disney.wdpro.profile_ui.ui.style.URLSpanNoUnderline;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;

/* JADX INFO: loaded from: classes35.dex */
public class StringLegalCopyFragment extends SalesLegalCopyBaseFragment {
    private static final String KEY_IS_SAVE_AND_SHARE_ENABLE = "key_save_and_share_enable";
    private static final String KEY_SCREEN_HEADER_SHOWN = "key_screen_header_shown";
    private static final String KEY_STRING_LEGAL_COPY = "key_string_legal_copy";
    private static final String KEY_TITLE = "key_title";
    private static final String TAG = "StringLegalCopyFragment";
    private static final int WRITE_PERMISSION_REQUEST_CODE = 808;
    private String fileName;
    private String legalStringCopy;
    private SaveAndShareView saveAndShareButton;
    private boolean saveAndShareEnabled;
    private boolean screenHeaderShown;
    private String title;
    private View vistaLoaderContainer;
    private VistaRadialLoader vistaRadialLoader;

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResultFromCreatePDFFile(int i) {
        stopVistaRadialLoader();
        this.vistaLoaderContainer.setVisibility(8);
        if (i == -1) {
            showErrorMessage(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_FAIL_TITLE), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_FAIL_MESSAGE).replace("[fileName]", this.fileName), false);
        } else if (i != 0) {
            showErrorMessage(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_SUCCESS_TITLE), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.CONTRACT_SAVE_SUCCESS_MESSAGE).replace("[title]", this.title), false);
        }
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
                this.saveAndShareButton.savePDF(aVarE);
            } catch (Exception e) {
                e.printStackTrace();
                handleResultFromCreatePDFFile(-1);
            }
        }
    }

    public static StringLegalCopyFragment newInstance(StringLegalCopyConfig stringLegalCopyConfig) {
        Bundle bundle = new Bundle();
        StringLegalCopyFragment stringLegalCopyFragment = new StringLegalCopyFragment();
        bundle.putString(KEY_TITLE, stringLegalCopyConfig.getTitle());
        bundle.putString(KEY_STRING_LEGAL_COPY, stringLegalCopyConfig.getLegalStringCopy());
        bundle.putBoolean(KEY_IS_SAVE_AND_SHARE_ENABLE, stringLegalCopyConfig.isSaveAndShareEnabled());
        bundle.putBoolean(KEY_SCREEN_HEADER_SHOWN, stringLegalCopyConfig.isScreenHeaderShown());
        stringLegalCopyFragment.setArguments(bundle);
        return stringLegalCopyFragment;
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

    public static Spannable replaceURLSpans(Spannable spannable) {
        if (spannable != null) {
            for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
                spannable.setSpan(new URLSpanNoUnderline(uRLSpan.getURL()), spannable.getSpanStart(uRLSpan), spannable.getSpanEnd(uRLSpan), 0);
                spannable.removeSpan(uRLSpan);
            }
        }
        return spannable;
    }

    private void showErrorMessage(String str, String str2, boolean z) {
        Banner.b bVarC = Banner.from(str2, getActivity()).C(AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), str, getContext()));
        if (z) {
            bVarC.B();
        }
        bVarC.f().show(getChildFragmentManager(), TAG);
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsLinkCategory() {
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsPageDetailName() {
        return null;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return StringLegalCopyFragment.class.getSimpleName();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    public String getScreenTitle() {
        return this.title;
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setScreenTitle();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || i != WRITE_PERMISSION_REQUEST_CODE) {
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

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.title = arguments.getString(KEY_TITLE);
            this.legalStringCopy = arguments.getString(KEY_STRING_LEGAL_COPY);
            this.saveAndShareEnabled = arguments.getBoolean(KEY_IS_SAVE_AND_SHARE_ENABLE);
            this.screenHeaderShown = arguments.getBoolean(KEY_SCREEN_HEADER_SHOWN);
        }
        if (this.title != null && this.legalStringCopy != null) {
            this.fileName = getScreenTitle().trim().toLowerCase().replace(' ', '-') + ".pdf";
            return;
        }
        String simpleName = StringLegalCopyFragment.class.getSimpleName();
        throw new IllegalArgumentException(simpleName + " launched without arguments. Please use " + simpleName + ".newInstance() method.");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_string_legal_copy_fragment_layout, viewGroup, false);
        this.vistaLoaderContainer = viewInflate.findViewById(R.id.fragment_legal_vista_container);
        VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) viewInflate.findViewById(R.id.legal_radial_vista_loader);
        this.vistaRadialLoader = vistaRadialLoader;
        setupRadialLoader(vistaRadialLoader, "LoadingView", getClass().getSimpleName());
        this.vistaLoaderContainer.setVisibility(0);
        startVistaRadialLoader();
        final TextView textView = (TextView) viewInflate.findViewById(R.id.ap_commerce_legal_copy_text_view);
        Spannable spannableReplaceURLSpans = replaceURLSpans((Spannable) Html.fromHtml(this.legalStringCopy, 63, null, new ListTagHandler()));
        textView.setText(spannableReplaceURLSpans);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setContentDescription(spannableReplaceURLSpans.toString());
        viewInflate.findViewById(R.id.save_and_share_view_divider).setVisibility(this.saveAndShareEnabled ? 0 : 8);
        SaveAndShareView saveAndShareView = (SaveAndShareView) viewInflate.findViewById(R.id.save_and_share_view);
        this.saveAndShareButton = saveAndShareView;
        if (saveAndShareView.findViewById(R.id.save_as_pdf) != null) {
            ((TextView) this.saveAndShareButton.findViewById(R.id.save_as_pdf)).setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_PAYMENT_AGREEMENT_SAVE_PDF));
        }
        this.saveAndShareButton.setVisibility(this.saveAndShareEnabled ? 0 : 8);
        this.saveAndShareButton.setShareViewStatusListener(new SaveAndShareView.ShareViewStatusListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.StringLegalCopyFragment.1
            @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.ShareViewStatusListener
            public void onResult(int i) {
                StringLegalCopyFragment.this.handleResultFromCreatePDFFile(i);
            }

            @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.ShareViewStatusListener
            public void onStart() {
                StringLegalCopyFragment.this.openDocumentTree();
            }
        });
        this.saveAndShareButton.setSaveAndShareViewClient(new SaveAndShareView.SaveAndShareViewClient<TextView>() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.StringLegalCopyFragment.2
            @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.SaveAndShareViewClient
            public SaveAndShareView.MetaData getMetaData() {
                return new SaveAndShareView.MetaData.MetaDataBuilder().withOutputFileName(StringLegalCopyFragment.this.fileName).withOutputFileType(SaveAndShareView.MetaData.OutputFileType.PDF).build();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.commercecheckout.ui.utils.SaveAndShareView.SaveAndShareViewClient
            public TextView getDataToShare() {
                return textView;
            }
        });
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.screen_header);
        textView2.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ELECTRONIC_CONSENT_REVIEW_TERMS));
        textView2.setVisibility(this.screenHeaderShown ? 0 : 8);
        viewInflate.findViewById(R.id.screen_header_divider).setVisibility(this.screenHeaderShown ? 0 : 8);
        return viewInflate;
    }
}
