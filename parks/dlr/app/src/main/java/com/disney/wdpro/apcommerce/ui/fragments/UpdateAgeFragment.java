package com.disney.wdpro.apcommerce.ui.fragments;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.UpdateAgeAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.managers.accessors.ChangeAgeDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.support.input.DatePickerTextField;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.y;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class UpdateAgeFragment extends APCommerceBaseFragment {
    private static final String TAG = "UpdateAgeFragment";
    private ImageView avatar;
    private ChangeAgeDataAccessor changeAgeDataAccessor;
    private DatePickerTextField changeAgeDatePicker;
    private Button continueButton;
    private SimpleDateFormat dateFormatToShow;
    private TextView dateOfBirthTitle;
    private Guest guest;
    private TextView guestNameTextView;
    private OnUpdateAgeChangeListener onUpdateAgeChangeListener;
    private UpdateAgeAnalyticsManager updateAgeAnalyticsManager;
    private SimpleDateFormat dateFormatForGuest = new SimpleDateFormat("yyyy-MM-dd");
    private Calendar cal = Calendar.getInstance();

    public interface OnUpdateAgeChangeListener {
        void onUpdateAgeContinueButtonPressed();
    }

    private void configureAvatar() {
        if (this.apCommerceConfiguration.getThemePark() != DisneyThemePark.WDW) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.guestNameTextView.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, 0);
            this.guestNameTextView.setLayoutParams(layoutParams);
            this.avatar.setVisibility(8);
        }
    }

    private String getContinueButtonAccessibility(String str) {
        String updateAge = this.passesResourceManager.getUpdateAge(PassesResourceConstants.UpdateAgeConstant.UPDATE_AGE_BUTTON_ACCESSIBILITY);
        if (y.b(updateAge)) {
            return this.continueButton.getText().toString();
        }
        if (str == null) {
            str = "";
        }
        return updateAge.replace("[name]", str);
    }

    private String getHeaderTitle() {
        return this.passesResourceManager.getUpdateAge("navigationTitle");
    }

    private String getHeaderTitleAccessibility() {
        String updateAge = this.passesResourceManager.getUpdateAge(PassesResourceConstants.UpdateAgeConstant.NAVIGATION_TITLE_ACCESSIBILITY);
        return y.b(updateAge) ? getHeaderTitle() : updateAge;
    }

    public static UpdateAgeFragment newInstance() {
        return new UpdateAgeFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCalendarDate(String str, SimpleDateFormat simpleDateFormat) {
        try {
            this.cal.setTime(simpleDateFormat.parse(str));
        } catch (ParseException e) {
            e.getMessage();
        }
    }

    private void setGuestBirthdate() {
        if (y.b(this.guest.getBirthdate())) {
            this.continueButton.setEnabled(false);
            return;
        }
        setCalendarDate(this.guest.getBirthdate(), this.dateFormatForGuest);
        this.changeAgeDatePicker.setDefaultDate(this.cal);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.changeAgeDatePicker.getFormat());
        this.dateFormatToShow = simpleDateFormat;
        this.changeAgeDatePicker.setText(simpleDateFormat.format(this.cal.getTime()));
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getAnalyticsPageDetailName() {
        return "UpdateAge";
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getScreenContentDescription() {
        return getHeaderTitleAccessibility();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            getActivity().showHeaderTitle();
            getActivity().setScreenTitleContentDescription(getHeaderTitleAccessibility());
            getActivity().getStackComponent().hideDismissNavigation();
        }
        try {
            this.onUpdateAgeChangeListener = getActivity();
            try {
                ChangeAgeDataAccessor changeAgeDataAccessor = (ChangeAgeDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
                this.changeAgeDataAccessor = changeAgeDataAccessor;
                Guest guestForChangeAge = changeAgeDataAccessor.getGuestForChangeAge();
                this.guest = guestForChangeAge;
                this.guestNameTextView.setText(guestForChangeAge.getFullName());
                this.continueButton.setContentDescription(getContinueButtonAccessibility(this.guest.getFullName()));
                setGuestBirthdate();
            } catch (ClassCastException e) {
                e.getCause();
                throw new UnsupportedOperationException("The activity must implement " + ChangeAgeDataAccessor.class.getSimpleName(), e.getCause());
            }
        } catch (ClassCastException e2) {
            e2.getCause();
            throw new UnsupportedOperationException("The activity must implement " + OnUpdateAgeChangeListener.class.getSimpleName(), e2.getCause());
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        UpdateAgeAnalyticsManager updateAgeAnalyticsManager = new UpdateAgeAnalyticsManager(this.analyticsHelper, TrackStates.CHANGE_AGE_STEM, TAG, AnalyticsContextDataConstants.LINK_CATEGORY_AP_SALES_UPDATE_AGE);
        this.updateAgeAnalyticsManager = updateAgeAnalyticsManager;
        updateAgeAnalyticsManager.trackState();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_change_age, viewGroup, false);
        Button button = (Button) viewInflate.findViewById(R.id.btn_continue);
        this.continueButton = button;
        button.setText(this.passesResourceManager.getUpdateAge(PassesResourceConstants.UpdateAgeConstant.UPDATE_AGE_BUTTON));
        this.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.UpdateAgeFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UpdateAgeFragment.this.changeAgeDataAccessor.setNewBirthDate(UpdateAgeFragment.this.guest, UpdateAgeFragment.this.dateFormatForGuest.format(UpdateAgeFragment.this.cal.getTime()));
                UpdateAgeFragment.this.updateAgeAnalyticsManager.trackActionContinue();
                if (UpdateAgeFragment.this.apCommerceConfiguration.getThemePark() == DisneyThemePark.WDW) {
                    UpdateAgeFragment.this.changeAgeDataAccessor.updateFriendsAndFamily(UpdateAgeFragment.this.guest);
                }
                UpdateAgeFragment.this.onUpdateAgeChangeListener.onUpdateAgeContinueButtonPressed();
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R.id.change_age_title);
        this.dateOfBirthTitle = textView;
        textView.setText(this.passesResourceManager.getUpdateAge(PassesResourceConstants.UpdateAgeConstant.DATE_OF_BIRTH_TITLE));
        DatePickerTextField datePickerTextFieldFindViewById = viewInflate.findViewById(R.id.change_age_edit_text);
        this.changeAgeDatePicker = datePickerTextFieldFindViewById;
        datePickerTextFieldFindViewById.setMaxDate(this.cal);
        this.changeAgeDatePicker.l(new DatePickerDialog.OnDateSetListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.UpdateAgeFragment.2
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                UpdateAgeFragment.this.setCalendarDate(i + APCommerceConstants.DATE_SEPARATOR + (i2 + 1) + APCommerceConstants.DATE_SEPARATOR + i3, UpdateAgeFragment.this.dateFormatForGuest);
                UpdateAgeFragment.this.continueButton.setEnabled(true);
            }
        });
        this.changeAgeDatePicker.setClearButtonEnable(false);
        this.avatar = (ImageView) viewInflate.findViewById(R.id.image_avatar);
        this.guestNameTextView = (TextView) viewInflate.findViewById(R.id.guest_name);
        configureAvatar();
        this.changeAgeDatePicker.setLabel("");
        return viewInflate;
    }
}
