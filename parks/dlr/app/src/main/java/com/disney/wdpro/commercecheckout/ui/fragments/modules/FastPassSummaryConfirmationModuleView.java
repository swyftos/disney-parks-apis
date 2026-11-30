package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.adapters.PartyMixAdapter;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.FastPassTicketBrickUIModel;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.FastPassSummaryConfirmationModulePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.support.widget.ExpandableView;
import com.google.common.collect.d3;
import com.google.common.collect.x0;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class FastPassSummaryConfirmationModuleView implements ConfirmationBaseView<FastPassSummaryConfirmationModulePresenter> {
    private static final int HIDE_EXPANDABLE_VIEW_ICON = -1;
    private static final int START_POSITION = 0;
    private View attractionDivider;
    private LinearLayout bundleAttractions;
    private Context context;
    private View dateHeaderDivider;
    private View endPriceSummaryDivider;
    private View expandableContentView;
    private ExpandableView fastPassPartyExpandableView;
    private TextView importantDetailsCTA;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private TextView parkNameTextView;
    private PartyMixAdapter partyMixAdapter;
    private RecyclerView partyMixRecyclerView;
    private FastPassSummaryConfirmationModulePresenter presenter;
    private TextView productDetailsTextView;
    private TextView productIconTextView;
    private TextView productNameTextView;
    private TextView reservationDateHeaderTextView;
    private TextView reservationDateTextView;
    private View rootView;
    private TextView singleAttractionAppointmentTextView;

    public FastPassSummaryConfirmationModuleView(com.disney.wdpro.commons.n nVar) {
        this.parkAppConfiguration = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$0(View view) {
        this.presenter.navigateToImportantDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$populateGuestList$1(String str, String str2, CharSequence charSequence, ExpandableView expandableView, boolean z) {
        if (!z) {
            str = str2;
        }
        this.fastPassPartyExpandableView.setTitleContentDescription(((Object) charSequence) + str);
        FastPassSummaryConfirmationModulePresenter fastPassSummaryConfirmationModulePresenter = this.presenter;
        if (z) {
            fastPassSummaryConfirmationModulePresenter.guestListViewCollapsed();
        } else {
            fastPassSummaryConfirmationModulePresenter.guestListViewExpanded();
        }
    }

    public void hideProductDetailsText() {
        this.productDetailsTextView.setVisibility(8);
    }

    public void hideReservationDateHeader() {
        this.reservationDateHeaderTextView.setVisibility(8);
        this.dateHeaderDivider.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void inflate(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        this.context = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.module_fastpass_summary_brick, viewGroup, false);
        this.rootView = viewInflate;
        viewGroup.addView(viewInflate);
        this.productIconTextView = (TextView) this.rootView.findViewById(R.id.text_view_product_icon);
        this.productNameTextView = (TextView) this.rootView.findViewById(R.id.text_view_product_title);
        this.parkNameTextView = (TextView) this.rootView.findViewById(R.id.text_view_park_name);
        this.reservationDateTextView = (TextView) this.rootView.findViewById(R.id.text_view_reservation_date);
        this.productDetailsTextView = (TextView) this.rootView.findViewById(R.id.text_view_pricing_details);
        this.bundleAttractions = (LinearLayout) this.rootView.findViewById(R.id.view_bundle_attraction_list);
        this.singleAttractionAppointmentTextView = (TextView) this.rootView.findViewById(R.id.text_view_single_attraction_appointment);
        this.rootView.findViewById(R.id.text_view_product_subtotal).setVisibility(8);
        this.endPriceSummaryDivider = this.rootView.findViewById(R.id.view_divider_end_price_summary);
        this.attractionDivider = this.rootView.findViewById(R.id.view_divider_attraction_appointment);
        this.reservationDateHeaderTextView = (TextView) this.rootView.findViewById(R.id.text_view_fast_pass_date_header);
        this.dateHeaderDivider = this.rootView.findViewById(R.id.view_fast_pass_date_header_divider);
        this.importantDetailsCTA = (TextView) this.rootView.findViewById(R.id.text_view_fast_pass_summary_important_details);
        this.fastPassPartyExpandableView = this.rootView.findViewById(R.id.expandable_view_fast_pass_party);
        View viewInflate2 = LayoutInflater.from(this.context).inflate(R.layout.expandable_content_place_party, viewGroup, false);
        this.expandableContentView = viewInflate2;
        this.partyMixRecyclerView = viewInflate2.findViewById(R.id.recycler_view_party_mix);
        this.presenter.onViewInflated();
        this.importantDetailsCTA.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$inflate$0(view);
            }
        });
    }

    public void populateBundleAttractionsList(CharSequence charSequence, x0<CharSequence, CharSequence> x0Var) {
        this.endPriceSummaryDivider.setVisibility(0);
        this.bundleAttractions.setVisibility(0);
        d3 d3VarJ = x0Var.k().j();
        int i = 1;
        while (d3VarJ.hasNext()) {
            Map.Entry entry = (Map.Entry) d3VarJ.next();
            View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.item_bundle_attraction, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.text_view_bundle_attraction_name);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.text_view_bundle_attraction_arrive_time);
            textView.setText((CharSequence) entry.getKey());
            textView2.setText((CharSequence) entry.getValue());
            viewInflate.setImportantForAccessibility(1);
            String quantityString = this.context.getResources().getQuantityString("DLR".equals(this.parkAppConfiguration.h()) ? R.plurals.attractions : R.plurals.experiences, x0Var.size());
            StringBuilder sb = new StringBuilder();
            if (i == 1) {
                sb.append(quantityString);
                sb.append(StringUtils.IN_WITH_SPACE);
                sb.append(charSequence);
                sb.append(StringUtils.COMMA_SPACE_DELIMITER);
            }
            sb.append((CharSequence) entry.getKey());
            sb.append(StringUtils.COMMA_SPACE_DELIMITER);
            sb.append(((CharSequence) entry.getValue()).toString().replace(StringUtils.DASH_SYMBOL, AccessibilityUtils.TO));
            sb.append(StringUtils.COMMA_SPACE_DELIMITER);
            sb.append(String.valueOf(i));
            sb.append(StringUtils.OF_WITH_SPACE);
            sb.append(x0Var.size());
            sb.append(" ");
            sb.append(quantityString);
            viewInflate.setContentDescription(sb.toString());
            i++;
            this.bundleAttractions.addView(viewInflate);
        }
    }

    public void populateGuestList(x0<Pair<CharSequence, CharSequence>, CharSequence> x0Var, final CharSequence charSequence, final String str, final String str2) {
        this.partyMixRecyclerView.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        this.partyMixRecyclerView.setHasFixedSize(true);
        PartyMixAdapter partyMixAdapter = new PartyMixAdapter(this.context, x0Var, this.parkAppConfiguration, this.presenter);
        this.partyMixAdapter = partyMixAdapter;
        this.partyMixRecyclerView.setAdapter(partyMixAdapter);
        this.fastPassPartyExpandableView.n(-1, charSequence.toString(), R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, this.context.getResources().getColor(R.color.active_blue), this.expandableContentView, R.string.empty_string);
        this.fastPassPartyExpandableView.setTitleContentDescription(((Object) charSequence) + str);
        this.fastPassPartyExpandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.u
            public final void a(ExpandableView expandableView, boolean z) {
                this.a.lambda$populateGuestList$1(str, str2, charSequence, expandableView, z);
            }
        });
    }

    public void populateSingleAttractionList(FastPassTicketBrickUIModel fastPassTicketBrickUIModel) {
        this.attractionDivider.setVisibility(0);
        this.singleAttractionAppointmentTextView.setVisibility(0);
        d3 d3VarJ = fastPassTicketBrickUIModel.facilityAppointments.o().j();
        CharSequence charSequence = null;
        while (d3VarJ.hasNext()) {
            charSequence = (CharSequence) fastPassTicketBrickUIModel.facilityAppointments.get((CharSequence) d3VarJ.next());
        }
        this.singleAttractionAppointmentTextView.setText(charSequence);
        this.singleAttractionAppointmentTextView.setContentDescription(charSequence.toString().replace(StringUtils.DASH_SYMBOL, AccessibilityUtils.TO));
    }

    public void setImportantDetailsCTAAccessibility(String str) {
        this.importantDetailsCTA.setContentDescription(str);
    }

    public void setImportantDetailsCTAText(String str) {
        this.importantDetailsCTA.setText(str);
    }

    public void setParkNameText(CharSequence charSequence, String str) {
        this.parkNameTextView.setText(charSequence);
        this.parkNameTextView.setContentDescription(str);
    }

    public void setProductDetailsText(CharSequence charSequence) {
        this.productDetailsTextView.setText(charSequence);
    }

    public void setProductIconText(String str) {
        this.productIconTextView.setText(str);
        this.productIconTextView.setTypeface(l4.h.h(this.rootView.getContext(), R.font.peptasia), 0);
    }

    public void setProductNameText(CharSequence charSequence) {
        this.productNameTextView.setText(charSequence);
    }

    public void setReservationDateHeaderTextView(CharSequence charSequence, CharSequence charSequence2) {
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new StyleSpan(1), 0, charSequence.toString().indexOf(StringUtils.COMMA_SPACE_DELIMITER), 33);
        this.reservationDateHeaderTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
        this.reservationDateHeaderTextView.setContentDescription(charSequence2);
    }

    public void setReservationDateText(CharSequence charSequence) {
        this.reservationDateTextView.setText(charSequence);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationBaseView
    public void init(FastPassSummaryConfirmationModulePresenter fastPassSummaryConfirmationModulePresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = fastPassSummaryConfirmationModulePresenter;
    }
}
