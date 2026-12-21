package com.go.disney.disneycruise.athome.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclWebViewActivity;
import com.go.disney.disneycruise.athome.data.PaymentSummaryModel;
import com.go.disney.disneycruise.athome.manager.AlertDialogListener;
import com.go.disney.disneycruise.athome.manager.ProgressDialogListener;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.DownloadAtolPDFFile;
import com.go.disney.disneycruise.athome.utils.PaymentSummaryUtils;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeFolioViewModel;
import com.go.disney.disneycruise.athome.views.CloseHeaderView;
import java.io.File;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PaymentSummaryFragment extends AtHomeBaseFragment implements ResponseListener<String>, ProgressDialogListener {
    private String atolDownloadUrl;
    private TextView atolLabel;
    private LinearLayout balanceCondensed;
    private TextView balanceCurrency;
    private TextView balanceDue;
    private LinearLayout copyDetailsTA;
    private LinearLayout directReservation;
    private TextView grandTotalValue;
    private CloseHeaderView headerView;
    private LinearLayout makePayment;
    private Button makePaymentButton;
    private PaymentSummaryModel paymentSummaryModel;
    private RelativeLayout penality;
    private TextView penalityValue;
    private TextView previousPaidValue;
    private List<ResProfile> profiles;
    private TextView remainingBalance;
    private TextView remainingBalanceValue;
    private TextView reservationNumber;
    private TextView resortTotal;
    private LinearLayout resortTotalTA;
    private TextView resortTotalValue;
    private ScrollView scrollView;
    private Item selectedItem;
    private TextView stateRoomDeck;
    private TextView stateRoomLocation;
    private TextView stateRoomName;
    private TextView stateRoomNumber;
    private TextView stateRoomTotal;
    private LinearLayout stateRoomTotalDetails;
    private View stateRoomTotalTopDivider;
    private TextView stateRoomTotalValue;
    private TextView stateroomCategory;
    private RelativeLayout taxesAndFees;
    private TextView taxesFeesExpenses;
    private TextView taxesFeesExpensesValue;
    private TaxesFeesListener taxesFeesListener;
    private LinearLayout taxesTA;

    public interface TaxesFeesListener {
        void taxesFeesClicked();
    }

    public static /* synthetic */ void $r8$lambda$ctLeyfIo9IdDN2my2nEfBNqdmjg() {
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected boolean autoUpdate() {
        return true;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static Fragment newInstance(Item item, List<ResProfile> profiles) {
        PaymentSummaryFragment paymentSummaryFragment = new PaymentSummaryFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(Constants.SELECTED_ITEM, item);
        bundle.putSerializable(Constants.USER_PROFILE, new ArrayList(profiles));
        paymentSummaryFragment.setArguments(bundle);
        return paymentSummaryFragment;
    }

    public void setListener(TaxesFeesListener taxesFeesListener) {
        this.taxesFeesListener = taxesFeesListener;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        this.atHomeAnalytics.createSingleReservationAnalytics().trackState(AnalyticsConstants.PAYMENT_SUMMARY_STATE);
    }

    @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
    public void onSuccess(String s) {
        this.atolLabel.setClickable(true);
        if (requireContext().getExternalFilesDir(null).exists()) {
            File file = new File(requireContext().getExternalFilesDir(null), "atol.pdf");
            if (file.exists()) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(67108864);
                intent.setFlags(268435456);
                intent.setDataAndType(FileProvider.getUriForFile(requireContext(), requireContext().getApplicationContext().getPackageName() + AtHomeFolioViewModel.PDF_AUTHORITY, file), "application/pdf");
                intent.addFlags(1);
                intent.addFlags(1073741824);
                requireContext().startActivity(Intent.createChooser(intent, "Open Download Folder"));
            }
        }
    }

    @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
    public void onError(String msg) {
        this.atolLabel.setClickable(true);
        showErrorBanner(getView(), getString(R.string.error_title_reservation_list), getString(R.string.error_body_reservation_list));
    }

    @Override // com.go.disney.disneycruise.athome.manager.ProgressDialogListener
    public void showProgressDialog(int backgroundColor, int spinnerColor) {
        showContentLoadingDialog(backgroundColor, spinnerColor);
    }

    @Override // com.go.disney.disneycruise.athome.manager.ProgressDialogListener
    public void hideProgressDialog() {
        hideContentLoadingDialog();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_payment_summary, container, false);
        init(viewInflate);
        return viewInflate;
    }

    private void init(View view) {
        this.taxesTA = (LinearLayout) view.findViewById(R.id.summary_hide_taxes_ta);
        this.taxesAndFees = (RelativeLayout) view.findViewById(R.id.layout_taxes_fees);
        this.balanceCondensed = (LinearLayout) view.findViewById(R.id.payment_summary_condensed);
        this.resortTotalTA = (LinearLayout) view.findViewById(R.id.payment_summary_hide_resort_ta);
        this.stateRoomTotalDetails = (LinearLayout) view.findViewById(R.id.layout_summary_state_room_total);
        this.penality = (RelativeLayout) view.findViewById(R.id.layout_penality);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.resort_ticket_total);
        this.directReservation = (LinearLayout) view.findViewById(R.id.summary_direct);
        this.copyDetailsTA = (LinearLayout) view.findViewById(R.id.summary_ta_statement_details);
        this.makePayment = (LinearLayout) view.findViewById(R.id.layout_summary_make_payment);
        this.reservationNumber = (TextView) view.findViewById(R.id.summary_reservation_number);
        this.stateRoomNumber = (TextView) view.findViewById(R.id.summary_state_room_number);
        this.stateRoomName = (TextView) view.findViewById(R.id.summary_state_room_name);
        this.stateroomCategory = (TextView) view.findViewById(R.id.summary_category);
        this.stateRoomDeck = (TextView) view.findViewById(R.id.summary_deck);
        this.stateRoomLocation = (TextView) view.findViewById(R.id.summary_location);
        this.taxesFeesExpenses = (TextView) view.findViewById(R.id.summary_taxes_fees);
        this.taxesFeesExpensesValue = (TextView) view.findViewById(R.id.summary_taxes_fees_value);
        this.stateRoomTotal = (TextView) this.stateRoomTotalDetails.findViewById(R.id.summary_state_room_total);
        this.stateRoomTotalValue = (TextView) this.stateRoomTotalDetails.findViewById(R.id.summary_state_room_total_value);
        this.resortTotal = (TextView) linearLayout.findViewById(R.id.summary_state_room_total);
        this.resortTotalValue = (TextView) linearLayout.findViewById(R.id.summary_state_room_total_value);
        this.penalityValue = (TextView) view.findViewById(R.id.summary_penality_value);
        this.grandTotalValue = (TextView) view.findViewById(R.id.summary_grand_total_value);
        this.previousPaidValue = (TextView) view.findViewById(R.id.summary_previous_paid_value);
        this.remainingBalance = (TextView) view.findViewById(R.id.summary_remaining_balance);
        this.remainingBalanceValue = (TextView) view.findViewById(R.id.summary_remaining_balance_value);
        this.balanceCurrency = (TextView) view.findViewById(R.id.summary_currency);
        this.balanceDue = (TextView) view.findViewById(R.id.summary_due);
        this.makePaymentButton = (Button) view.findViewById(R.id.summary_make_payment);
        this.scrollView = (ScrollView) view.findViewById(R.id.payment_summary_scroll_view);
        this.atolLabel = (TextView) view.findViewById(R.id.atol_label);
        this.stateRoomTotalTopDivider = view.findViewById(R.id.summary_stateroom_total_top_divider);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CloseHeaderView closeHeaderView = (CloseHeaderView) view.findViewById(R.id.toolbar);
        this.headerView = closeHeaderView;
        closeHeaderView.findViewById(R.id.header_left_icon).setVisibility(8);
        setPaymentSummaryHeader(R.string.payment_summary_header);
        getArgumentData();
        setData(view);
        this.atolDownloadUrl = getString(R.string.atol_pdf_url, new Object[]{this.athomeConfigPreference.getBaseDisneyCruiseUrl(), this.authenticationManager.getUserSwid(), this.selectedItem.getConfirmationNumber()});
        this.taxesFeesExpenses.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
        this.makePaymentButton.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$1(view2);
            }
        });
        this.atolLabel.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$2(view2);
            }
        });
        getReservationViewModel().getCurrentReservationData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$3((Pair) obj);
            }
        });
        getReservationViewModel().getForceBackNavigation().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                this.f$0.lambda$onViewCreated$4((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        TaxesFeesListener taxesFeesListener = this.taxesFeesListener;
        if (taxesFeesListener != null) {
            taxesFeesListener.taxesFeesClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(View view) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(this.atHomeAnalytics.createServiceActionContext(AnalyticsConstants.PAYMENT_SUMMARY, null, AnalyticsConstants.MAKE_PAYMENT, AnalyticsConstants.SELF_SERVICE_INITIATED, Integer.toString(1))).trackAction(AnalyticsConstants.MAKE_PAYMENT_ACTION);
        this.childNavigator.to(DclWebViewActivity.INSTANCE.createIntent(requireContext(), this.selectedItem, WebConstants.ENTRY_POINT_ID_MAKE_PAYMENT)).withRequestCode(WebConstants.WEB_REQUEST).navigate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(View view) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PRINT_YOUR_ATOL_CERTIFICATE).trackAction(AnalyticsConstants.PRINT_YOUR_CERTIFICATE);
        this.atolLabel.setClickable(false);
        downloadAtol();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$3(Pair pair) {
        if (pair != null) {
            this.selectedItem = (Item) pair.getFirst();
            this.profiles = (List) pair.getSecond();
            refreshUi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$4(Boolean bool) {
        if (bool.booleanValue()) {
            requireActivity().onBackPressed();
            getReservationViewModel().onPaymentBackNavigation();
        }
    }

    private void downloadAtol() {
        hideErrorBanner();
        new DownloadAtolPDFFile(requireActivity(), this.atolDownloadUrl, this.authenticationManager, this, this, this.atHomeAnalytics);
    }

    private void setPaymentSummaryHeader(int stringId) {
        this.headerView.setHeaderTitle(getString(stringId));
        this.headerView.sendAccessibilityEvent(8);
    }

    private void getArgumentData() {
        if (getArguments() != null) {
            this.selectedItem = (Item) getArguments().getSerializable(Constants.SELECTED_ITEM);
            this.profiles = (ArrayList) getArguments().getSerializable(Constants.USER_PROFILE);
        }
    }

    private void setPaymentSummaryData(View view) {
        this.reservationNumber.setText(getString(R.string.summary_reservation_number, new Object[]{this.selectedItem.getConfirmationNumber()}));
        this.reservationNumber.setContentDescription(getString(R.string.summary_reservation_number, new Object[]{this.selectedItem.getConfirmationNumber().replace("", " ")}));
        this.stateRoomNumber.setText(getString(R.string.summary_stateroom_number, new Object[]{this.selectedItem.getItemStateroom().getNumber()}));
        this.stateRoomName.setText(this.selectedItem.getItemStateroom().getName());
        this.stateroomCategory.setText(getString(R.string.summary_category, new Object[]{this.selectedItem.getItemStateroom().getCabinCategory()}));
        if (this.paymentSummaryModel.isDeckNotEmpty()) {
            this.stateRoomDeck.setText(getString(R.string.summary_deck, new Object[]{this.paymentSummaryModel.getStateroomDeck()}));
        } else {
            this.stateRoomDeck.setText(getString(R.string.summary_deck, new Object[]{getString(R.string.to_be_assigned)}));
        }
        if (this.paymentSummaryModel.isLocationNotEmpty()) {
            this.stateRoomLocation.setText(getString(R.string.summary_location, new Object[]{this.paymentSummaryModel.getStateroomLocation()}));
        } else {
            this.stateRoomLocation.setText(getString(R.string.summary_location, new Object[]{getString(R.string.to_be_assigned)}));
        }
        setGuestDetails(view);
        setCardDetails(view);
        setGratuityDetails(view);
        setAdditionalItems(view);
    }

    private void setGuestDetails(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_summary_guest_names);
        clearViews(linearLayout);
        for (int i = 0; i < this.profiles.size(); i++) {
            String[] guestProfileArray = this.paymentSummaryModel.getGuestProfileArray(i);
            View guestRow = getGuestRow(guestProfileArray[0], guestProfileArray[1], Utils.dpToPx(getResources(), R$dimen.margin4));
            guestRow.findViewById(R.id.payment_summary_title).setId(R.id.payment_summary_guest_name);
            guestRow.findViewById(R.id.payment_summary_value).setId(R.id.payment_summary_guest_amount);
            linearLayout.addView(guestRow);
        }
    }

    private void setCardDetails(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_summary_plan_data);
        clearViews(linearLayout);
        if (this.paymentSummaryModel.hasInsurance()) {
            linearLayout.addView(getPlanDetails(getString(R.string.vacation_protection_plan), this.paymentSummaryModel.getVppData(getContext())));
        }
        if (this.paymentSummaryModel.hasGroundTransfer()) {
            linearLayout.addView(getPlanDetails(getString(R.string.ground_transfer), this.paymentSummaryModel.getGroundTransferData(getContext())));
        }
        if (this.paymentSummaryModel.hasAirFare()) {
            if (this.selectedItem.getLinks().getAtolCertificate().getHref() != null) {
                this.atolLabel.setVisibility(0);
                this.atolLabel.setContentDescription(getString(R.string.summary_atol_label) + getString(R.string.btn_double_tap_to_activate));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new androidx.core.util.Pair<>(getString(this.paymentSummaryModel.airTravelTitle(), new Object[]{Integer.valueOf(this.paymentSummaryModel.getAirFareBookedGuests())}), this.paymentSummaryModel.getAirFareAmount()));
            arrayList.add(new androidx.core.util.Pair<>(getString(R.string.air_travel_taxes), this.paymentSummaryModel.getAirFareTaxes()));
            linearLayout.addView(getPlanDetails(getString(R.string.air_travel), arrayList));
        }
    }

    private void setGratuityDetails(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_prepaid_gratuity);
        clearViews(linearLayout);
        if (this.paymentSummaryModel.hasPrepaidGratuity()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new androidx.core.util.Pair<>(getString(this.paymentSummaryModel.gratuityTitle(), new Object[]{Integer.valueOf(this.paymentSummaryModel.getPrepaidGratuityGuestCount())}), this.paymentSummaryModel.getPrepaidGratuityAmount()));
            linearLayout.addView(getPlanDetails(getString(R.string.prepaid_gratuity), arrayList));
        }
    }

    private void setAdditionalItems(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.layout_additional_items_details);
        clearViews(linearLayout);
        List<androidx.core.util.Pair<String, String>> listRemoveEmptyValues = PaymentSummaryUtils.INSTANCE.removeEmptyValues(this.paymentSummaryModel.getAdditionalItems(getContext()));
        if (listRemoveEmptyValues.size() == 0) {
            this.balanceCondensed.setVisibility(8);
        }
        for (androidx.core.util.Pair<String, String> pair : listRemoveEmptyValues) {
            linearLayout.addView(getGuestRow((String) pair.first, (String) pair.second, Utils.dpToPx(getResources(), R$dimen.margin16)));
        }
    }

    private void directReservationData() {
        this.taxesTA.setVisibility(this.paymentSummaryModel.getInvoiceStateRoomVisibility());
        this.taxesFeesExpensesValue.setText(this.paymentSummaryModel.getStateRoomTaxesAndFees());
        this.taxesAndFees.setContentDescription(String.format("%s%s %s", getString(R.string.payment_summary_taxes_fees), this.taxesFeesExpensesValue.getText(), getString(R.string.double_tap_to_activate)));
        this.stateRoomTotal.setText(getString(R.string.summary_stateroom_total, new Object[]{this.selectedItem.getItemStateroom().getNumber()}));
        this.stateRoomTotalValue.setText(this.paymentSummaryModel.getInvoiceStateRoomTotal());
        this.resortTotal.setText(R.string.summary_ticket_total);
        this.resortTotalValue.setText(this.paymentSummaryModel.getAdditionalItemsAmount());
        this.resortTotalValue.setVisibility(this.paymentSummaryModel.getResortTotalValueVisibility());
        this.penalityValue.setText(this.paymentSummaryModel.getPenalityAmount());
        this.penality.setVisibility(this.paymentSummaryModel.getPenalityVisibility());
        this.grandTotalValue.setText(this.paymentSummaryModel.getBalanceTotal());
        this.previousPaidValue.setText(getString(R.string.summary_previous_paid_value, new Object[]{this.paymentSummaryModel.getBalancePaid()}));
        this.remainingBalance.setText(this.paymentSummaryModel.getBalanceType());
        this.remainingBalanceValue.setText(this.paymentSummaryModel.getBalanceDue());
        this.balanceCurrency.setText(getString(R.string.payment_summary_currency, new Object[]{this.paymentSummaryModel.getBalanceCurrency()}));
        try {
            String completeDate = AtHomeDateUtils.getCompleteDate(this.selectedItem.getInvoice().getBalance().getDueDate());
            if (!completeDate.isEmpty()) {
                this.balanceDue.setText(getString(R.string.payment_summary_due, new Object[]{completeDate}));
            } else {
                this.balanceDue.setVisibility(8);
            }
        } catch (ParseException e) {
            this.atHomeAnalytics.recordHandledException(e);
        }
        this.makePayment.setVisibility(this.paymentSummaryModel.getBalanceModifiableVisibility());
    }

    private View getGuestRow(String title, String value, int marginTop) {
        View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.payment_summary_guest_row, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.payment_summary_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.payment_summary_value);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(Utils.dpToPx(getResources(), R$dimen.margin0), marginTop, Utils.dpToPx(getResources(), R$dimen.margin0), Utils.dpToPx(getResources(), R$dimen.margin0));
        viewInflate.setLayoutParams(layoutParams);
        textView.setText(title);
        textView2.setText(value);
        textView2.setVisibility(this.paymentSummaryModel.getPaymentSummaryValueVisibility(value));
        return viewInflate;
    }

    private View getPlanDetails(String planName, List<androidx.core.util.Pair<String, String>> rows) {
        View viewInflate = requireActivity().getLayoutInflater().inflate(R.layout.payment_summary_plan_details, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.summary_plan_name);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(Utils.dpToPx(getResources(), R$dimen.margin0), Utils.dpToPx(getResources(), R$dimen.margin24), Utils.dpToPx(getResources(), R$dimen.margin0), Utils.dpToPx(getResources(), R$dimen.margin0));
        viewInflate.setLayoutParams(layoutParams);
        textView.setText(planName);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layout_plan_details);
        for (androidx.core.util.Pair<String, String> pair : rows) {
            linearLayout.addView(getGuestRow((String) pair.first, (String) pair.second, Utils.dpToPx(getResources(), R$dimen.margin4)));
        }
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void refreshUIData() {
        getReservationViewModel().loadReservationData(this.selectedItem.getId());
    }

    private void refreshUi() {
        setData(getView());
        if (getArguments() != null) {
            getArguments().putSerializable(Constants.SELECTED_ITEM, this.selectedItem);
            getArguments().putSerializable(Constants.USER_PROFILE, new ArrayList(this.profiles));
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void restoreViewsState() {
        this.scrollView.fullScroll(33);
    }

    private void setData(View view) {
        PaymentSummaryModel paymentSummaryModel = new PaymentSummaryModel(this.selectedItem, this.profiles);
        this.paymentSummaryModel = paymentSummaryModel;
        this.copyDetailsTA.setVisibility(paymentSummaryModel.directReservationVisibility());
        this.taxesTA.setVisibility(this.paymentSummaryModel.taReservationVisibilityForPPG());
        this.resortTotalTA.setVisibility(this.paymentSummaryModel.taReservationVisibility());
        this.directReservation.setVisibility(this.paymentSummaryModel.taReservationVisibility());
        this.makePayment.setVisibility(this.paymentSummaryModel.taReservationVisibility());
        if (this.paymentSummaryModel.isDirectReservation()) {
            setPaymentSummaryData(view);
            directReservationData();
        } else {
            setPaymentSummaryData(view);
            setInDirectReservationDataVisibility();
        }
    }

    private void setInDirectReservationDataVisibility() {
        this.taxesAndFees.setVisibility(8);
        this.stateRoomTotalDetails.setVisibility(8);
        this.stateRoomTotalTopDivider.setVisibility(8);
    }

    private void clearViews(LinearLayout layout) {
        if (layout.getChildCount() > 0) {
            layout.removeAllViews();
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    protected void onErrorWithRetry(String title, String message) {
        if (getView() != null) {
            showErrorBannerWithRetry(getView(), message, title);
        }
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerRetry() {
        super.onErrorBannerRetry();
        makeReservationsApiCall();
    }

    private void showSettingsPermissionDialog() {
        Utils.getAlertDialog(requireContext(), R.string.device_settings_storage_permission, new int[]{com.disney.wdpro.R.string.dialog_button_ok, R.string.empty_string}, new AlertDialogListener() { // from class: com.go.disney.disneycruise.athome.fragment.PaymentSummaryFragment$$ExternalSyntheticLambda0
            @Override // com.go.disney.disneycruise.athome.manager.AlertDialogListener
            public final void onPositiveButtonClick() {
                PaymentSummaryFragment.$r8$lambda$ctLeyfIo9IdDN2my2nEfBNqdmjg();
            }
        }).show();
    }
}
