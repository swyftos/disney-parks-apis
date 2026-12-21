package com.disney.cruise.disneycruise.adapters;

import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.adapters.delegates.AuthenticationHeaderDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate;
import com.go.disney.disneycruise.data.model.AtHomeToOnboardLoginData;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationAdapter extends MultiViewTypeAdapter {
    private final AtHomeToOnboardLoginData atHomeToOnboardLoginData;
    private boolean completedForm;
    private String firstName;
    private String lastName;
    private OnFormStateChangeListener listener;
    private long permissionPin;
    private final RemoteConfig remoteConfig;
    private long stateroom;
    private FormType formType = FormType.NONE;
    private Calendar birthDate = DclApplication.getInstance().getAuthenticationBirthDate();

    public enum FormType {
        NONE,
        UNDER_THIRTEEN,
        THIRTEEN_PLUS
    }

    public interface OnFormStateChangeListener {
        void onFormFieldSelected();

        void onFormStateChanged(boolean completed);

        void onHandledException(Exception e);
    }

    public AuthenticationAdapter(RemoteConfig remoteConfig, AtHomeToOnboardLoginData atHomeToOnboardLoginData) {
        this.remoteConfig = remoteConfig;
        this.atHomeToOnboardLoginData = atHomeToOnboardLoginData;
        putDelegate(ViewType.AUTH_HEADER.ordinal(), new AuthenticationHeaderDelegate(getMaxValidMinorDate(), getDefaultDate(), new AuthenticationHeaderDelegate.OnInteractionListener() { // from class: com.disney.cruise.disneycruise.adapters.AuthenticationAdapter.1
            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationHeaderDelegate.OnInteractionListener
            public void onBirthDateFieldClicked() {
                if (AuthenticationAdapter.this.listener != null) {
                    AuthenticationAdapter.this.listener.onFormFieldSelected();
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationHeaderDelegate.OnInteractionListener
            public void onBirthDateSet(Calendar birthDate) {
                AuthenticationAdapter.this.birthDate = birthDate;
                if (AuthenticationAdapter.this.isCoppaRestricted(birthDate)) {
                    DclApplication.getInstance().setAuthenticationBirthDate(birthDate);
                    AuthenticationAdapter.this.showUnderThirteenComponents();
                    if (AuthenticationAdapter.this.listener != null) {
                        AuthenticationAdapter.this.listener.onFormStateChanged(AuthenticationAdapter.this.completedForm);
                        return;
                    }
                    return;
                }
                AuthenticationAdapter.this.showThirteenPlusComponents();
            }
        }));
        putDelegate(ViewType.UNDER_THIRTEEN.ordinal(), new AuthenticationUnderThirteenDelegate(new AuthenticationUnderThirteenDelegate.OnInteractionListener() { // from class: com.disney.cruise.disneycruise.adapters.AuthenticationAdapter.2
            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate.OnInteractionListener
            public void onFormFieldSelected() {
                if (AuthenticationAdapter.this.listener != null) {
                    AuthenticationAdapter.this.listener.onFormFieldSelected();
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate.OnInteractionListener
            public void onFormStateChanged(long permissionPin, boolean completed) {
                AuthenticationAdapter.this.permissionPin = permissionPin;
                AuthenticationAdapter.this.completedForm = completed;
                if (AuthenticationAdapter.this.listener != null) {
                    AuthenticationAdapter.this.listener.onFormStateChanged(completed);
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationUnderThirteenDelegate.OnInteractionListener
            public void onHandledException(Exception e) {
                AuthenticationAdapter.this.listener.onHandledException(e);
            }
        }, remoteConfig.getChatPinLength()));
        putDelegate(ViewType.THIRTEEN_PLUS.ordinal(), new AuthenticationThirteenPlusDelegate(new AuthenticationThirteenPlusDelegate.OnInteractionListener() { // from class: com.disney.cruise.disneycruise.adapters.AuthenticationAdapter.3
            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate.OnInteractionListener
            public void onFormFieldSelected() {
                if (AuthenticationAdapter.this.listener != null) {
                    AuthenticationAdapter.this.listener.onFormFieldSelected();
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate.OnInteractionListener
            public void onFormStateChanged(String firstName, String lastName, long stateroom, boolean completed) {
                AuthenticationAdapter.this.firstName = firstName;
                AuthenticationAdapter.this.lastName = lastName;
                AuthenticationAdapter.this.stateroom = stateroom;
                AuthenticationAdapter.this.completedForm = completed;
                if (AuthenticationAdapter.this.listener != null) {
                    AuthenticationAdapter.this.listener.onFormStateChanged(completed);
                }
            }

            @Override // com.disney.cruise.disneycruise.adapters.delegates.AuthenticationThirteenPlusDelegate.OnInteractionListener
            public void onHandledException(Exception e) {
                AuthenticationAdapter.this.listener.onHandledException(e);
            }
        }));
        showMandatoryComponents();
    }

    public void prepopulateData() {
        this.formType = FormType.THIRTEEN_PLUS;
        this.birthDate = OnBoardDateUtils.createCalendar(this.atHomeToOnboardLoginData.getDateOfBirth());
        showMandatoryComponents();
        addItem(ViewType.THIRTEEN_PLUS.ordinal(), this.atHomeToOnboardLoginData);
    }

    private void showMandatoryComponents() {
        clearItemList();
        addItem(ViewType.AUTH_HEADER.ordinal(), this.birthDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUnderThirteenComponents() {
        this.formType = FormType.UNDER_THIRTEEN;
        showMandatoryComponents();
        addItem(ViewType.UNDER_THIRTEEN.ordinal(), (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showThirteenPlusComponents() {
        this.formType = FormType.THIRTEEN_PLUS;
        showMandatoryComponents();
        addItem(ViewType.THIRTEEN_PLUS.ordinal(), (Object) null);
    }

    public FormType getFormType() {
        return this.formType;
    }

    public Calendar getBirthDate() {
        return this.birthDate;
    }

    public long getPermissionPin() {
        return this.permissionPin;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public long getStateroom() {
        return this.stateroom;
    }

    public void setOnFormStateChangeListener(OnFormStateChangeListener listener) {
        this.listener = listener;
    }

    private Calendar getMaxValidMinorDate() {
        Calendar currentCalendarNoTime = OnBoardDateUtils.getCurrentCalendarNoTime();
        currentCalendarNoTime.add(1, (int) (-this.remoteConfig.getChatMinorMaxAge()));
        return currentCalendarNoTime;
    }

    private Calendar getDefaultDate() {
        Calendar currentCalendarNoTime = OnBoardDateUtils.getCurrentCalendarNoTime();
        currentCalendarNoTime.add(1, (int) (-this.remoteConfig.getChatBirthdayDefaultYearsAgo()));
        return currentCalendarNoTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCoppaRestricted(Calendar birthDate) {
        return OnBoardDateUtils.removeCalendarTime(birthDate).after(getMaxValidMinorDate());
    }
}
