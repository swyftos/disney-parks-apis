package com.disney.wdpro.ap_commerce_checkout.fragments;

import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import cn.f;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.ui.StringLegalCopyConfig;
import com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageController;
import com.disney.wdpro.base_sales_ui_lib.utils.ListTagHandler;
import com.disney.wdpro.base_sales_ui_lib.utils.URLSpanNoUnderline;
import com.disney.wdpro.support.permissions.p;
import com.disney.wdpro.support.permissions.r;
import com.disney.wdpro.support.permissions.z;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class StringLegalCopyFragment extends SalesLegalCopyBaseFragment {
    private static final boolean IS_NOT_TRANSACTIONAL = false;
    private static final String KEY_IS_SAVE_AND_SHARE_ENABLE = "key_save_and_share_enable";
    private static final String KEY_SCREEN_HEADER_SHOWN = "key_screen_header_shown";
    private static final String KEY_STRING_LEGAL_COPY = "key_string_legal_copy";
    private static final String KEY_TICKET_ORDER_FORM = "key_ticket_order_form";
    private static final String KEY_TITLE = "key_title";
    private String fileName;
    private String legalStringCopy;
    private boolean saveAndShareEnabled;
    private boolean screenHeaderShown;
    private TicketOrderForm ticketOrderForm;
    private String title;

    public static StringLegalCopyFragment newInstance(StringLegalCopyConfig stringLegalCopyConfig) {
        Bundle bundle = new Bundle();
        StringLegalCopyFragment stringLegalCopyFragment = new StringLegalCopyFragment();
        bundle.putString(KEY_TITLE, stringLegalCopyConfig.getTitle());
        bundle.putString(KEY_STRING_LEGAL_COPY, stringLegalCopyConfig.getLegalStringCopy());
        bundle.putSerializable(KEY_TICKET_ORDER_FORM, stringLegalCopyConfig.getTicketOrderForm());
        bundle.putBoolean(KEY_IS_SAVE_AND_SHARE_ENABLE, stringLegalCopyConfig.isSaveAndShareEnabled());
        bundle.putBoolean(KEY_SCREEN_HEADER_SHOWN, stringLegalCopyConfig.isScreenHeaderShown());
        stringLegalCopyFragment.setArguments(bundle);
        return stringLegalCopyFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showErrorMessage(String str, String str2, boolean z) {
        showAlert(str, str2, z, false, getString(R.string.retry_button), (String) null, (MessageController.MessageListener) null);
    }

    public String getAnalyticsPageName() {
        return StringLegalCopyFragment.class.getSimpleName();
    }

    protected CharSequence getTitle() {
        return this.title;
    }

    public void onCreate(Bundle bundle) {
        TicketOrderForm ticketOrderForm;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.title = arguments.getString(KEY_TITLE);
            this.legalStringCopy = arguments.getString(KEY_STRING_LEGAL_COPY);
            this.ticketOrderForm = arguments.getSerializable(KEY_TICKET_ORDER_FORM);
            this.saveAndShareEnabled = arguments.getBoolean(KEY_IS_SAVE_AND_SHARE_ENABLE);
            this.screenHeaderShown = arguments.getBoolean(KEY_SCREEN_HEADER_SHOWN);
        }
        if (this.title != null && this.legalStringCopy != null && (ticketOrderForm = this.ticketOrderForm) != null) {
            ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.initHelper(ticketOrderForm.getWebStoreId());
            this.fileName = getTitle().toString().trim().toLowerCase().replace(' ', '-') + ".pdf";
            return;
        }
        String simpleName = StringLegalCopyFragment.class.getSimpleName();
        throw new IllegalArgumentException(simpleName + " launched without arguments. Please use " + simpleName + ".newInstance() method.");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.ap_commerce_string_legal_copy_fragment_layout, viewGroup, false);
        final TextView textView = (TextView) viewInflate.findViewById(R.id.ap_commerce_legal_copy_text_view);
        Spannable spannableReplaceURLSpans = URLSpanNoUnderline.replaceURLSpans((Spannable) Html.fromHtml(this.legalStringCopy, 63, null, new ListTagHandler()));
        textView.setText(spannableReplaceURLSpans);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setContentDescription(spannableReplaceURLSpans.toString().replace(getString(R.string.ticket_sales_cd_hyphen), getString(R.string.ticket_sales_cd_through)));
        viewInflate.findViewById(R.id.save_and_share_view_divider).setVisibility(this.saveAndShareEnabled ? 0 : 8);
        SaveAndShareView saveAndShareView = (SaveAndShareView) viewInflate.findViewById(R.id.save_and_share_view);
        saveAndShareView.setVisibility(this.saveAndShareEnabled ? 0 : 8);
        saveAndShareView.setShareViewStatusListener(new SaveAndShareView.ShareViewStatusListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.StringLegalCopyFragment.1
            @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.ShareViewStatusListener
            public void onResult(int i) {
                if (i != -1) {
                    StringLegalCopyFragment stringLegalCopyFragment = StringLegalCopyFragment.this;
                    stringLegalCopyFragment.showErrorMessage(stringLegalCopyFragment.getString(R.string.ap_commerce_save_success_title), String.format(StringLegalCopyFragment.this.getString(R.string.ap_commerce_save_success_body), StringLegalCopyFragment.this.title), false);
                } else {
                    StringLegalCopyFragment stringLegalCopyFragment2 = StringLegalCopyFragment.this;
                    stringLegalCopyFragment2.showErrorMessage(stringLegalCopyFragment2.getString(R.string.ap_commerce_save_failure_title), String.format(StringLegalCopyFragment.this.getString(R.string.ap_commerce_save_failure_body), StringLegalCopyFragment.this.title), false);
                }
            }

            @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.ShareViewStatusListener
            public void onStart() {
                StringLegalCopyFragment.this.externalDocWritePermission();
            }
        });
        saveAndShareView.setSaveAndShareViewClient(new SaveAndShareView.SaveAndShareViewClient<TextView>() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.StringLegalCopyFragment.2
            @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.SaveAndShareViewClient
            public SaveAndShareView.MetaData getMetaData() {
                return new SaveAndShareView.MetaData.MetaDataBuilder().withOutputFileName(StringLegalCopyFragment.this.fileName).withOutputFileType(SaveAndShareView.MetaData.OutputFileType.PDF).build();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.disney.wdpro.ap_commerce_checkout.views.SaveAndShareView.SaveAndShareViewClient
            public TextView getDataToShare() {
                Map defaultContext = ((SalesBaseFragment) StringLegalCopyFragment.this).ticketSalesAnalyticsHelper.getDefaultContext();
                defaultContext.put(AnalyticsContextDataConstants.LINK_CATEGORY, StringLegalCopyFragment.this.ticketOrderForm.getProductCategoryType().getAnalyticsLinkCategory());
                ((SalesBaseFragment) StringLegalCopyFragment.this).ticketSalesAnalyticsHelper.trackAction("SaveAsPDF", defaultContext);
                return textView;
            }
        });
        viewInflate.findViewById(R.id.screen_header).setVisibility(this.screenHeaderShown ? 0 : 8);
        viewInflate.findViewById(R.id.screen_header_divider).setVisibility(this.screenHeaderShown ? 0 : 8);
        return viewInflate;
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 808) {
            r rVar = new r();
            rVar.a(f.STORAGE, new p((String) null, getString(R.string.permission_denied_storage_message)));
            z.m(this, strArr, iArr, rVar, ((com.disney.wdpro.commons.f) this).analyticsHelper, this);
        }
    }
}
