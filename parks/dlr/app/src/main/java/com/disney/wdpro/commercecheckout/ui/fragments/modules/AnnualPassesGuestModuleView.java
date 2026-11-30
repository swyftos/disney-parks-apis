package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.utils.DateUtils;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.AnnualPassesGuestPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;
import com.disney.wdpro.commercecheckout.ui.utils.PassHolderViewUtils;
import com.disney.wdpro.commercecheckout.ui.views.NorgieView;
import com.disney.wdpro.commercecheckout.ui.views.PassHolderViewItem;
import com.disney.wdpro.commercecheckout.util.ModalConstantsKt;
import com.disney.wdpro.commercecheckout.util.SerializablePair;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class AnnualPassesGuestModuleView implements ReviewAndPurchaseBaseView<AnnualPassesGuestPresenter> {
    private CheckoutResourceManager checkoutResourceManager;
    private LinearLayout layoutApsGuests;
    private com.disney.wdpro.commons.n parkAppConfiguration;
    private TextView passholdersErrorView;
    private AnnualPassesGuestPresenter presenter;
    private View view;
    private final View.OnClickListener showAddGuestDemographicInfoScreen = new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.AnnualPassesGuestModuleView.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDataContainer userDataContainer = (UserDataContainer) view.getTag();
            AnnualPassesGuestModuleView.this.presenter.trackAddPassholderDetails();
            AnnualPassesGuestModuleView.this.presenter.showDemographicInfoScreen(userDataContainer);
        }
    };
    private final View.OnClickListener showEditGuestDemographicInfoScreen = new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.AnnualPassesGuestModuleView.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDataContainer userDataContainer = (UserDataContainer) view.getTag();
            AnnualPassesGuestModuleView.this.presenter.trackEditPassholderDetails();
            AnnualPassesGuestModuleView.this.presenter.showDemographicInfoScreen(userDataContainer);
        }
    };
    private View.OnClickListener detailsClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.AnnualPassesGuestModuleView.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.google.common.base.s.e(view instanceof NorgieView, "details click listener can only be applied to Norgie View");
            NorgieView norgieView = (NorgieView) view;
            if (!norgieView.isDetailsOpen()) {
                norgieView.setFocusable(false);
                norgieView.setTitle(AnnualPassesGuestModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_VIEW));
                norgieView.setTitleContentDescription(AnnualPassesGuestModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_VIEW));
                com.disney.wdpro.support.util.b.g(norgieView, AnnualPassesGuestModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_VIEW));
                return;
            }
            norgieView.setFocusable(true);
            norgieView.setTitle(AnnualPassesGuestModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_HIDE));
            norgieView.setTitleContentDescription(AnnualPassesGuestModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_HIDE));
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(AnnualPassesGuestModuleView.this.view.getContext());
            dVar.f(norgieView.getTitle().toString());
            dVar.m(norgieView.getDetails1().toString());
            dVar.m(norgieView.getDetails2().toString());
            norgieView.setContentDescription(dVar.toString().substring(AnnualPassesGuestModuleView.this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_HIDE).length() + 1, dVar.toString().length()));
            AnnualPassesGuestModuleView.this.presenter.trackViewPassholderDetailsAction();
        }
    };

    public void clear() {
        this.layoutApsGuests.removeAllViews();
    }

    public PassHolderViewItem createPassHolderViewItem(SerializablePair<UserDataContainer, com.google.common.base.p<String>> serializablePair, String str, com.disney.wdpro.commons.n nVar) {
        Context context = this.view.getContext();
        this.parkAppConfiguration = nVar;
        PassHolderViewItem passHolderViewItem = new PassHolderViewItem(context);
        String string = context.getString(R.string.commerce_key_holder_name, PassHolderViewUtils.buildStringName(serializablePair.first.getPersonName()), serializablePair.first.isMe() ? "".concat("").concat(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ME_LABEL)) : "");
        CharSequence charSequence = (CharSequence) serializablePair.second.g("");
        passHolderViewItem.setPassholderName(string);
        passHolderViewItem.setAnnualPassName(charSequence);
        passHolderViewItem.setGuestInformationContentDescription(string, charSequence, this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.THROUGH_ACCESSIBILITY), this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.FLORIDA_RESIDENT_ACCESSIBILITY));
        String annualPasses = this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_VIEW);
        boolean z = false;
        Address address = !serializablePair.first.getAddresses().isEmpty() ? (Address) serializablePair.first.getAddresses().get(0) : null;
        Phone phone = serializablePair.first.getPhones().isEmpty() ? null : (Phone) serializablePair.first.getPhones().get(0);
        StringBuilder sb = new StringBuilder();
        sb.append(com.google.common.base.y.e(PassHolderViewUtils.buildStringBirthDate(serializablePair.first.getBirthDate())));
        sb.append(address != null ? context.getString(R.string.two_empty_lines) : "");
        sb.append(com.google.common.base.y.e(PassHolderViewUtils.buildStringAddress(address)));
        sb.append(phone != null ? context.getString(R.string.two_empty_lines) : "");
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(com.google.common.base.y.e(PassHolderViewUtils.buildStringBirthDate(serializablePair.first.getBirthDate())));
        dVar.m(com.google.common.base.y.e(com.google.common.base.y.e(PassHolderViewUtils.buildStringAddressContentDescription(address, context.getString(R.string.commerce_non_breaking_space)))));
        if (serializablePair.first.getBirthDate().d() && serializablePair.first.getBirthDate().c() != null && DateUtils.isRequiredAge((Calendar) serializablePair.first.getBirthDate().c(), 18)) {
            z = true;
        }
        if (AgeGroup.CHILD != serializablePair.first.getAgeGroup() && z) {
            sb.append(com.google.common.base.y.e(PassHolderViewUtils.buildStringPhone(phone, context, this.presenter.getProfile())));
            sb.append(com.google.common.base.y.b(serializablePair.first.getEmail()) ? "" : context.getString(R.string.two_empty_lines));
            sb.append(com.google.common.base.y.e(serializablePair.first.getEmail()));
            dVar.m(com.google.common.base.y.e(PassHolderViewUtils.buildStringPhone(phone, context, this.presenter.getProfile())));
            dVar.m(com.google.common.base.y.e(serializablePair.first.getEmail()));
        }
        passHolderViewItem.setPassholderDetails(annualPasses, sb, str);
        passHolderViewItem.setPassholderDetailsContentDescription(annualPasses, dVar.toString(), str);
        passHolderViewItem.getAddGuestInfoButton().setTag(serializablePair.first);
        passHolderViewItem.getAddGuestInfoButton().setOnClickListener(this.showAddGuestDemographicInfoScreen);
        passHolderViewItem.setPassholderNameAppearance(R.style.TWDCFont_Heavy_B1_D);
        passHolderViewItem.setAnnualPassNameAppearance(R.style.TWDCFont_Light_B2_D);
        passHolderViewItem.getPassholderDetails().setOnClickListener(this.detailsClickListener);
        this.layoutApsGuests.addView(passHolderViewItem);
        return passHolderViewItem;
    }

    public PassHolderViewItem createPassHolderViewItemWithCustomDetails(SerializablePair<UserDataContainer, com.google.common.base.p<String>> serializablePair, String str, String str2, com.disney.wdpro.commons.n nVar) {
        PassHolderViewItem passHolderViewItemCreatePassHolderViewItem = createPassHolderViewItem(serializablePair, str.replace("[number]", com.google.common.base.y.e(PassHolderViewUtils.buildStringPhone(new Phone((String) null, str2, (String) null, Boolean.FALSE), this.view.getContext(), this.presenter.getProfile()))), nVar);
        passHolderViewItemCreatePassHolderViewItem.setAvatar(serializablePair.first.getAvatar().getImageAvatar(), R.drawable.default_avatar);
        return passHolderViewItemCreatePassHolderViewItem;
    }

    public String getApTitleString(String str, String str2) {
        return str + StringUtils.NEW_LINE + this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.EXPIRES).replace(ModalConstantsKt.DATE_VARIABLE, str2);
    }

    public View getEditGuestInfoTextView(UserDataContainer userDataContainer) {
        View viewInflate = View.inflate(this.view.getContext(), R.layout.commerce_edit_passholder_details, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.editPassholderDetailTextView);
        textView.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_EDIT));
        com.disney.wdpro.support.util.b.g(textView, this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_EDIT));
        textView.setTag(userDataContainer);
        textView.setOnClickListener(this.showEditGuestDemographicInfoScreen);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void hide() {
        this.view.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void inflate(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.annual_passes_guest_view, viewGroup, true);
        this.view = viewInflate.findViewById(R.id.layoutGuests);
        ((TextView) viewInflate.findViewById(R.id.passholders_title)).setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_TITLE));
        this.layoutApsGuests = (LinearLayout) viewInflate.findViewById(R.id.passholders_view_group);
        TextView textView = (TextView) viewInflate.findViewById(R.id.passholders_txt_error);
        this.passholdersErrorView = textView;
        textView.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_WARNING_LABEL));
        this.presenter.onViewInflated();
        hide();
    }

    public void setAddPassholderViewItemText(PassHolderViewItem passHolderViewItem) {
        passHolderViewItem.setAddPassHolderViewText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.PASS_HOLDER_DETAILS_ADD));
    }

    public void setupAddPassholderView(PassHolderViewItem passHolderViewItem) {
        passHolderViewItem.showAddPassHolderView();
        setAddPassholderViewItemText(passHolderViewItem);
    }

    public void setupPassholderDetailsView(PassHolderViewItem passHolderViewItem, UserDataContainer userDataContainer) {
        passHolderViewItem.getPassholderDetails().attachCustomView(getEditGuestInfoTextView(userDataContainer));
        setAddPassholderViewItemText(passHolderViewItem);
        passHolderViewItem.showPassHolderDetailsView();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void show() {
        this.view.setVisibility(0);
    }

    public void showError(boolean z) {
        this.passholdersErrorView.setVisibility(z ? 0 : 8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void init(AnnualPassesGuestPresenter annualPassesGuestPresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = annualPassesGuestPresenter;
        this.checkoutResourceManager = checkoutResourceManager;
    }
}
