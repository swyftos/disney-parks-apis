package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ConfirmationPlainImportantDetailsPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationPlainImportantDetailsModuleView implements ConfirmationBaseView<ConfirmationPlainImportantDetailsPresenter> {
    private LinearLayout policiesContainer;
    private ConfirmationPlainImportantDetailsPresenter presenter;
    private View view;

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(ViewGroup viewGroup) {
        View viewFindViewById = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.confirmation_plain_important_details_view, viewGroup, true).findViewById(R.id.important_details_layout);
        this.view = viewFindViewById;
        this.policiesContainer = (LinearLayout) viewFindViewById.findViewById(R.id.policies_layout_container);
        this.presenter.onViewInflated();
    }

    public void setUsabilityHeaderAndDescription(ImportantDetails importantDetails) {
        View viewInflate = LayoutInflater.from(this.policiesContainer.getContext()).inflate(R.layout.usability_info_item, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.usability_info_header)).setText(importantDetails.getTitle());
        Spanned spannedJ = com.disney.wdpro.support.util.e0.j(importantDetails.getDescription());
        SpannableString spannableString = new SpannableString(spannedJ);
        Linkify.addLinks(spannableString, 15);
        if (importantDetails.getDescriptionLinkContentList() != null) {
            for (final GeneralDynamicDescription.DescriptionLinkContent descriptionLinkContent : importantDetails.getDescriptionLinkContentList()) {
                if (!com.google.common.base.y.b(descriptionLinkContent.getLink())) {
                    spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.ConfirmationPlainImportantDetailsModuleView.1
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View view) {
                            if (ConfirmationPlainImportantDetailsModuleView.this.presenter != null) {
                                ConfirmationPlainImportantDetailsModuleView.this.presenter.onLinkClicked(descriptionLinkContent.getLink());
                            }
                        }
                    }, descriptionLinkContent.getStartPosition(), descriptionLinkContent.getEndPosition(), 33);
                }
            }
        }
        for (URLSpan uRLSpan : (URLSpan[]) spannedJ.getSpans(0, spannedJ.length(), URLSpan.class)) {
            spannableString.setSpan(uRLSpan, spannedJ.getSpanStart(uRLSpan), spannedJ.getSpanEnd(uRLSpan), 0);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.usability_description);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
        this.policiesContainer.addView(viewInflate);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(ConfirmationPlainImportantDetailsPresenter confirmationPlainImportantDetailsPresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = confirmationPlainImportantDetailsPresenter;
    }
}
