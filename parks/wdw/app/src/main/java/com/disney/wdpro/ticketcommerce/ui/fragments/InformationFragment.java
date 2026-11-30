package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.presenters.InformationPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.InformationView;
import h80.l;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class InformationFragment extends TicketCommerceBaseFragment implements InformationView {
    private static final String DYNAMIC_DESCRIPTION = "DYNAMIC_DESCRIPTION";
    private static final String HTML_BREAK = "<br>";
    public static final String LINK_CATEGORY = "LINK_CATEGORY";
    private static final String NEWLINE = "\n";
    public static final String STRONG_TAG_END = "</strong>";
    private static final String TEL_CONST = "tel:";
    private TextView descriptionView;

    @Inject
    protected InformationPresenter informationPresenter;
    private String linkCategory;
    private String screenTitle;

    private void buildLinkFromContentLink(Spannable spannable, final GeneralDynamicDescription.DescriptionLinkContent descriptionLinkContent) {
        spannable.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.ticketcommerce.ui.fragments.InformationFragment.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                InformationFragment.this.informationPresenter.onLinkClicked(descriptionLinkContent);
            }
        }, descriptionLinkContent.getStartPosition(), descriptionLinkContent.getEndPosition(), 33);
    }

    public static InformationFragment newInstance(GeneralDynamicDescription generalDynamicDescription, String str) {
        InformationFragment informationFragment = new InformationFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(DYNAMIC_DESCRIPTION, generalDynamicDescription);
        bundle.putString("LINK_CATEGORY", str);
        informationFragment.setArguments(bundle);
        return informationFragment;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.InformationView
    public void doPhoneCall(String str) {
        if (getActivity() == null || getActivity().getPackageManager() == null || !getActivity().getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            if (getContext() != null) {
                Toast.makeText(getContext(), getContext().getString(l.common_not_supported), 1).show();
                return;
            }
            return;
        }
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:" + str));
        try {
            startActivity(intent);
        } catch (Exception unused) {
            Toast.makeText(getContext(), getString(l.common_not_supported), 1).show();
        }
    }

    public String getAnalyticsLinkCategory() {
        return this.linkCategory;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    public String getLinkCategory() {
        return getAnalyticsLinkCategory();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.screenTitle;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.InformationView
    public void navigateToUrl(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
        }
    }

    public void onActivityCreated(Bundle bundle) {
        GeneralDynamicDescription generalDynamicDescription;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        if (getArguments() != null) {
            generalDynamicDescription = (GeneralDynamicDescription) getArguments().getSerializable(DYNAMIC_DESCRIPTION);
            this.linkCategory = getArguments().getString("LINK_CATEGORY");
        } else {
            generalDynamicDescription = null;
        }
        this.screenTitle = generalDynamicDescription.getLinkTitle();
        this.informationPresenter.attachView(this);
        this.informationPresenter.init(generalDynamicDescription, this.ticketCommerceConfiguration.getThemePark());
        showHeader();
        setScreenTitle();
    }

    public void onAttach(Context context) {
        if (getActivity() != null && getActivity().getApplication() != null && ((TicketCommerceComponentProvider) getActivity().getApplication()) != null) {
            ((TicketCommerceComponentProvider) getActivity().getApplication()).getTicketCommerceComponent().inject(this);
        }
        super.onAttach(context);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_information, viewGroup, false);
        this.descriptionView = (TextView) viewInflate.findViewById(R.id.text_view_description);
        return viewInflate;
    }

    public void onPause() {
        this.informationPresenter.detachView();
        super.onPause();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        this.informationPresenter.attachView(this);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.InformationView
    public void setInformation(String str, List<GeneralDynamicDescription.DescriptionLinkContent> list) {
        SpannableString spannableString = new SpannableString(Html.fromHtml(str.replace("\n", HTML_BREAK).replace("</strong>", "</strong><br>"), 0));
        if (list != null) {
            Iterator<GeneralDynamicDescription.DescriptionLinkContent> it = list.iterator();
            while (it.hasNext()) {
                buildLinkFromContentLink(spannableString, it.next());
            }
        }
        this.descriptionView.setMovementMethod(LinkMovementMethod.getInstance());
        this.descriptionView.setText(spannableString);
    }
}
