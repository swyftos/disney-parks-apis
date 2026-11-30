package com.disney.wdpro.commercecheckout.ui.fragments;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.bookingservices.checkout.models.contract.Contract;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.utils.contract.CellFactory;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class KeySectionFragment extends SalesLegalCopyBaseFragment {
    private static final String BODY_CONTENT = "BODY_CONTENT";
    private static final String TITLE_FRAGMENT = "TITLE_FRAGMENT";
    private Contract contractContent;
    private LinearLayout contractHolder;
    private String title;

    public static KeySectionFragment newInstance(String str, Contract contract) {
        KeySectionFragment keySectionFragment = new KeySectionFragment();
        Bundle bundle = new Bundle();
        bundle.putString(TITLE_FRAGMENT, str);
        bundle.putSerializable(BODY_CONTENT, contract);
        keySectionFragment.setArguments(bundle);
        return keySectionFragment;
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
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    public String getScreenTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            this.title = bundle.getString(TITLE_FRAGMENT);
            this.contractContent = bundle.getSerializable(BODY_CONTENT);
        } else if (arguments != null) {
            this.title = arguments.getString(TITLE_FRAGMENT);
            this.contractContent = arguments.getSerializable(BODY_CONTENT);
        }
        if (this.title == null || this.contractContent == null) {
            String simpleName = KeySectionFragment.class.getSimpleName();
            throw new IllegalArgumentException(simpleName + " launched without arguments. Please use " + simpleName + ".newInstance() method.");
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_fragment_key_section, viewGroup, false);
        this.contractHolder = (LinearLayout) viewInflate.findViewById(R.id.key_section_holder);
        List listAsList = Arrays.asList(this.contractContent.getAttributes().getDetailCellsKey());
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
            new CellFactory().getCell(contract.getCellType()).create(this, contract, linearLayout);
            this.contractHolder.addView(linearLayout);
        }
        return viewInflate;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment, com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        setScreenTitle();
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(TITLE_FRAGMENT, this.title);
        bundle.putSerializable(BODY_CONTENT, this.contractContent);
    }
}
