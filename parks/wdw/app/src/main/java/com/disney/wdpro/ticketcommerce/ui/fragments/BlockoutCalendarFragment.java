package com.disney.wdpro.ticketcommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.di.TicketCommerceComponentProvider;
import com.disney.wdpro.ticketcommerce.mvp.presenters.BlockoutCalendarPresenter;
import com.disney.wdpro.ticketcommerce.mvp.views.BlockoutCalendarView;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class BlockoutCalendarFragment extends TicketCommerceBaseFragment implements BlockoutCalendarView {
    protected static final String DYNAMIC_DESCRIPTION = "DYNAMIC_DESCRIPTION";
    public static final String LINK_CATEGORY = "LINK_CATEGORY";
    public static final String SHOW_HEADER = "SHOW_HEADER";

    @Inject
    protected BlockoutCalendarPresenter blockoutCalendarPresenter;
    private TextView descriptionView;
    private GeneralDynamicDescription generalDynamicDescription;
    private String linkCategory;
    private String screenTitle;

    public static BlockoutCalendarFragment newInstance(GeneralDynamicDescription generalDynamicDescription, String str) {
        BlockoutCalendarFragment blockoutCalendarFragment = new BlockoutCalendarFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(DYNAMIC_DESCRIPTION, generalDynamicDescription);
        bundle.putString("LINK_CATEGORY", str);
        bundle.putBoolean(SHOW_HEADER, true);
        blockoutCalendarFragment.setArguments(bundle);
        return blockoutCalendarFragment;
    }

    public String getAnalyticsLinkCategory() {
        return this.linkCategory;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BaseView
    public String getLinkCategory() {
        return this.linkCategory;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.TicketCommerceBaseFragment, com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public String getScreenTitle() {
        return this.screenTitle;
    }

    public void onActivityCreated(Bundle bundle) {
        boolean zContainsKey;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        this.generalDynamicDescription = null;
        if (getArguments() != null) {
            this.generalDynamicDescription = getArguments().getSerializable(DYNAMIC_DESCRIPTION);
            this.linkCategory = getArguments().getString("LINK_CATEGORY");
            zContainsKey = getArguments().containsKey(SHOW_HEADER);
        } else {
            zContainsKey = false;
        }
        this.screenTitle = this.generalDynamicDescription.getLinkTitle();
        if (zContainsKey) {
            showHeader();
            setScreenTitle();
        }
        this.blockoutCalendarPresenter.init(this.ticketCommerceConfiguration.getThemePark());
    }

    public void onAttach(Context context) {
        ((TicketCommerceComponentProvider) context.getApplicationContext()).getTicketCommerceComponent().inject(this);
        super.onAttach(context);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_blockout_calendar_argo, viewGroup, false);
        this.descriptionView = (TextView) viewInflate.findViewById(R.id.text_view_description);
        return viewInflate;
    }

    public void onPause() {
        this.blockoutCalendarPresenter.detachView();
        super.onPause();
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.fragments.SalesFragment
    public void onResume() {
        super.onResume();
        this.blockoutCalendarPresenter.attachView(this);
        this.blockoutCalendarPresenter.setTitleAndDescription(this.generalDynamicDescription);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BlockoutCalendarView
    public void setInformation(String str, List<GeneralDynamicDescription.DescriptionLinkContent> list) {
        this.descriptionView.setMovementMethod(LinkMovementMethod.getInstance());
        this.descriptionView.setText(str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.views.BlockoutCalendarView
    public void setScreenTitle(String str) {
        setScreenTitle();
    }
}
