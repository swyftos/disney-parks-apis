package com.go.disney.disneycruise.athome.fragment;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DatePickerTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.validation.EmptyValidator;
import com.disney.wdpro.support.input.validation.NumericValidator;
import com.disney.wdpro.support.input.validation.RegExpValidator;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.manager.CloseHeaderListener;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAccessibilityUtils;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.MinMaxLengthValidator;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import java.text.ParseException;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: AddReservationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 32\u00020\u0001:\u000223B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J&\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001a\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\nH\u0002J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0005H\u0002J\b\u0010-\u001a\u00020\u001aH\u0002J\u0010\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\fH\u0002J\b\u00100\u001a\u00020\u001aH\u0002J\b\u00101\u001a\u00020\u001aH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00064"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AddReservationFragment;", "Lcom/go/disney/disneycruise/athome/fragment/AtHomeBaseFragment;", "<init>", "()V", "confirmationField", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "lastNameField", "addReservationButton", "Landroid/widget/Button;", "birthdayField", "Lcom/disney/wdpro/support/input/DatePickerTextField;", "floatTextFieldValidated", "", "closeHeaderListener", "Lcom/go/disney/disneycruise/athome/manager/CloseHeaderListener;", "importantDetails", "Landroid/widget/LinearLayout;", "addReservationOnInteractionListener", "Lcom/go/disney/disneycruise/athome/fragment/AddReservationFragment$AddReservationOnInteractionListener;", AddReservationFragment.DOB_KEY, "", AddReservationFragment.CONFIRMATION_KEY, AddReservationFragment.LAST_NAME_KEY, "textWatcher", "Landroid/text/TextWatcher;", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setupFieldAccessibilityBehavior", "field", "loaderPosition", "", "getLoaderPosition", "()I", "configDatePickerBounds", "onFormStateChanged", "completed", "saveState", "trackState", "AddReservationOnInteractionListener", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AddReservationFragment extends AtHomeBaseFragment {
    private static final String CONFIRMATION_KEY = "confirmationId";
    private static final int CONFIRMATION_MAX_LENGTH = 25;
    private static final String DOB_KEY = "dateOfBirth";
    private static final String LAST_NAME_KEY = "lastName";
    private static final int LAST_NAME_MAX_LENGTH = 60;
    private static final int LAST_NAME_MIN_LENGTH = 1;
    private static final String LAST_NAME_VALIDATOR_REGEX = "^[A-Za-z'-]{1,}([ ]?[A-Za-z'-])*$";
    private Button addReservationButton;
    private AddReservationOnInteractionListener addReservationOnInteractionListener;
    private DatePickerTextField birthdayField;
    private CloseHeaderListener closeHeaderListener;
    private FloatLabelTextField confirmationField;
    private String confirmationId;
    private String dateOfBirth;
    private boolean floatTextFieldValidated;
    private LinearLayout importantDetails;
    private String lastName;
    private FloatLabelTextField lastNameField;
    private final TextWatcher textWatcher = new TextWatcher() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment$textWatcher$1
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            Intrinsics.checkNotNullParameter(s, "s");
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0031  */
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            boolean z;
            Intrinsics.checkNotNullParameter(s, "s");
            AddReservationFragment addReservationFragment = this.this$0;
            AbstractFloatLabelTextField abstractFloatLabelTextField = addReservationFragment.confirmationField;
            AbstractFloatLabelTextField abstractFloatLabelTextField2 = null;
            if (abstractFloatLabelTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
                abstractFloatLabelTextField = null;
            }
            if (abstractFloatLabelTextField.validate()) {
                AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.this$0.lastNameField;
                if (abstractFloatLabelTextField3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
                } else {
                    abstractFloatLabelTextField2 = abstractFloatLabelTextField3;
                }
                if (abstractFloatLabelTextField2.validate()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            addReservationFragment.floatTextFieldValidated = z;
            AddReservationFragment addReservationFragment2 = this.this$0;
            addReservationFragment2.onFormStateChanged(addReservationFragment2.floatTextFieldValidated);
        }
    };

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AddReservationFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AddReservationFragment$AddReservationOnInteractionListener;", "", "addReservationButtonClick", "", AddReservationFragment.DOB_KEY, "", "confirmationNumber", AddReservationFragment.LAST_NAME_KEY, "loaderPosition", "", "addButton", "Landroid/widget/Button;", "onImportantDetailsClick", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface AddReservationOnInteractionListener {
        void addReservationButtonClick(String dateOfBirth, String confirmationNumber, String lastName, int loaderPosition, Button addButton);

        void onImportantDetailsClick();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof AddReservationOnInteractionListener) {
            this.addReservationOnInteractionListener = (AddReservationOnInteractionListener) context;
        }
        if (context instanceof CloseHeaderListener) {
            this.closeHeaderListener = (CloseHeaderListener) context;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_add_reservation, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.importantDetails = (LinearLayout) view.findViewById(R.id.important_details_layout);
        view.findViewById(R.id.add_reservation_layout).setOnTouchListener(new View.OnTouchListener() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return AddReservationFragment.onViewCreated$lambda$0(this.f$0, view2, motionEvent);
            }
        });
        this.confirmationField = view.findViewById(R.id.add_reservation_confirmation_field);
        this.addReservationButton = (Button) view.findViewById(R.id.add_reservation_button);
        this.birthdayField = view.findViewById(R.id.add_reservation_birthday_field);
        this.lastNameField = view.findViewById(R.id.add_reservation_last_name_field);
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.birthdayField;
        View view2 = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            abstractFloatLabelTextField = null;
        }
        abstractFloatLabelTextField.addValidator(new EmptyValidator());
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.birthdayField;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            abstractFloatLabelTextField2 = null;
        }
        abstractFloatLabelTextField2.setClearButtonEnable(false);
        DatePickerTextField datePickerTextField = this.birthdayField;
        if (datePickerTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            datePickerTextField = null;
        }
        datePickerTextField.addOnSetListener(new DatePickerDialog.OnDateSetListener() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment$$ExternalSyntheticLambda1
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                AddReservationFragment.onViewCreated$lambda$1(this.f$0, datePicker, i, i2, i3);
            }
        });
        configDatePickerBounds();
        DatePickerTextField datePickerTextField2 = this.birthdayField;
        if (datePickerTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            datePickerTextField2 = null;
        }
        setupFieldAccessibilityBehavior(datePickerTextField2);
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.confirmationField;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField3 = null;
        }
        abstractFloatLabelTextField3.setClearButtonEnable(true);
        AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.confirmationField;
        if (abstractFloatLabelTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField4 = null;
        }
        abstractFloatLabelTextField4.addValidator(new EmptyValidator());
        AbstractFloatLabelTextField abstractFloatLabelTextField5 = this.confirmationField;
        if (abstractFloatLabelTextField5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField5 = null;
        }
        abstractFloatLabelTextField5.addValidator(new NumericValidator());
        AbstractFloatLabelTextField abstractFloatLabelTextField6 = this.confirmationField;
        if (abstractFloatLabelTextField6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField6 = null;
        }
        abstractFloatLabelTextField6.addValidator(new MinMaxLengthValidator(4, 25));
        AbstractFloatLabelTextField abstractFloatLabelTextField7 = this.confirmationField;
        if (abstractFloatLabelTextField7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField7 = null;
        }
        AtHomeConfigPreference atHomeConfigPreference = this.athomeConfigPreference;
        Intrinsics.checkNotNull(atHomeConfigPreference);
        abstractFloatLabelTextField7.setErrorMessage(atHomeConfigPreference.getAddreservationConfirmationInlineError());
        AbstractFloatLabelTextField abstractFloatLabelTextField8 = this.confirmationField;
        if (abstractFloatLabelTextField8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField8 = null;
        }
        abstractFloatLabelTextField8.setEnableAnnounceForAccessibilityOnError(true);
        AbstractFloatLabelTextField abstractFloatLabelTextField9 = this.confirmationField;
        if (abstractFloatLabelTextField9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField9 = null;
        }
        abstractFloatLabelTextField9.getEditText().setInputType(2);
        AbstractFloatLabelTextField abstractFloatLabelTextField10 = this.confirmationField;
        if (abstractFloatLabelTextField10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField10 = null;
        }
        abstractFloatLabelTextField10.getEditText().setImeOptions(6);
        AbstractFloatLabelTextField abstractFloatLabelTextField11 = this.confirmationField;
        if (abstractFloatLabelTextField11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField11 = null;
        }
        abstractFloatLabelTextField11.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(25)});
        AbstractFloatLabelTextField abstractFloatLabelTextField12 = this.confirmationField;
        if (abstractFloatLabelTextField12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField12 = null;
        }
        abstractFloatLabelTextField12.getEditText().addTextChangedListener(this.textWatcher);
        AbstractFloatLabelTextField abstractFloatLabelTextField13 = this.confirmationField;
        if (abstractFloatLabelTextField13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField13 = null;
        }
        abstractFloatLabelTextField13.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AddReservationFragment.onViewCreated$lambda$2(this.f$0, textView, i, keyEvent);
            }
        });
        FloatLabelTextField floatLabelTextField = this.confirmationField;
        if (floatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            floatLabelTextField = null;
        }
        setupFieldAccessibilityBehavior(floatLabelTextField);
        AbstractFloatLabelTextField abstractFloatLabelTextField14 = this.lastNameField;
        if (abstractFloatLabelTextField14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField14 = null;
        }
        abstractFloatLabelTextField14.setClearButtonEnable(true);
        AbstractFloatLabelTextField abstractFloatLabelTextField15 = this.lastNameField;
        if (abstractFloatLabelTextField15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField15 = null;
        }
        abstractFloatLabelTextField15.addValidator(new EmptyValidator());
        AbstractFloatLabelTextField abstractFloatLabelTextField16 = this.lastNameField;
        if (abstractFloatLabelTextField16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField16 = null;
        }
        abstractFloatLabelTextField16.addValidator(new RegExpValidator(LAST_NAME_VALIDATOR_REGEX));
        AbstractFloatLabelTextField abstractFloatLabelTextField17 = this.lastNameField;
        if (abstractFloatLabelTextField17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField17 = null;
        }
        AtHomeConfigPreference atHomeConfigPreference2 = this.athomeConfigPreference;
        Intrinsics.checkNotNull(atHomeConfigPreference2);
        abstractFloatLabelTextField17.setErrorMessage(atHomeConfigPreference2.getAddReservationLastNameInlineError());
        AbstractFloatLabelTextField abstractFloatLabelTextField18 = this.lastNameField;
        if (abstractFloatLabelTextField18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField18 = null;
        }
        abstractFloatLabelTextField18.setEnableAnnounceForAccessibilityOnError(true);
        AbstractFloatLabelTextField abstractFloatLabelTextField19 = this.lastNameField;
        if (abstractFloatLabelTextField19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField19 = null;
        }
        abstractFloatLabelTextField19.getEditText().setImeOptions(6);
        AbstractFloatLabelTextField abstractFloatLabelTextField20 = this.lastNameField;
        if (abstractFloatLabelTextField20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField20 = null;
        }
        abstractFloatLabelTextField20.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(LAST_NAME_MAX_LENGTH)});
        AbstractFloatLabelTextField abstractFloatLabelTextField21 = this.lastNameField;
        if (abstractFloatLabelTextField21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField21 = null;
        }
        abstractFloatLabelTextField21.addValidator(new MinMaxLengthValidator(1, LAST_NAME_MAX_LENGTH));
        AbstractFloatLabelTextField abstractFloatLabelTextField22 = this.lastNameField;
        if (abstractFloatLabelTextField22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField22 = null;
        }
        abstractFloatLabelTextField22.getEditText().addTextChangedListener(this.textWatcher);
        AbstractFloatLabelTextField abstractFloatLabelTextField23 = this.lastNameField;
        if (abstractFloatLabelTextField23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField23 = null;
        }
        abstractFloatLabelTextField23.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment$$ExternalSyntheticLambda3
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AddReservationFragment.onViewCreated$lambda$3(this.f$0, textView, i, keyEvent);
            }
        });
        FloatLabelTextField floatLabelTextField2 = this.lastNameField;
        if (floatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            floatLabelTextField2 = null;
        }
        setupFieldAccessibilityBehavior(floatLabelTextField2);
        Button button = this.addReservationButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                AddReservationFragment.onViewCreated$lambda$4(this.f$0, view3);
            }
        });
        LinearLayout linearLayout = this.importantDetails;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importantDetails");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                AddReservationFragment.onViewCreated$lambda$5(this.f$0, view3);
            }
        });
        if (getArguments() != null) {
            Bundle bundleRequireArguments = requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "requireArguments(...)");
            String string = bundleRequireArguments.getString(DOB_KEY);
            String string2 = bundleRequireArguments.getString(CONFIRMATION_KEY);
            String string3 = bundleRequireArguments.getString(LAST_NAME_KEY);
            if (string != null) {
                AbstractFloatLabelTextField abstractFloatLabelTextField24 = this.birthdayField;
                if (abstractFloatLabelTextField24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
                    abstractFloatLabelTextField24 = null;
                }
                abstractFloatLabelTextField24.getEditText().setText(string);
            }
            if (string2 != null && string2.length() != 0) {
                AbstractFloatLabelTextField abstractFloatLabelTextField25 = this.confirmationField;
                if (abstractFloatLabelTextField25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
                    abstractFloatLabelTextField25 = null;
                }
                abstractFloatLabelTextField25.getEditText().setText(string2);
                View view3 = this.confirmationField;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
                    view3 = null;
                }
                view3.requestFocus();
            }
            if (string3 != null) {
                AbstractFloatLabelTextField abstractFloatLabelTextField26 = this.lastNameField;
                if (abstractFloatLabelTextField26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
                    abstractFloatLabelTextField26 = null;
                }
                abstractFloatLabelTextField26.getEditText().setText(string3);
                View view4 = this.lastNameField;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
                } else {
                    view2 = view4;
                }
                view2.requestFocus();
            }
        }
        CloseHeaderListener closeHeaderListener = this.closeHeaderListener;
        if (closeHeaderListener != null) {
            Intrinsics.checkNotNull(closeHeaderListener);
            closeHeaderListener.setTitleContentDescription(getResources().getString(R.string.accessibility_reservation_header_header));
            CloseHeaderListener closeHeaderListener2 = this.closeHeaderListener;
            Intrinsics.checkNotNull(closeHeaderListener2);
            closeHeaderListener2.setIconContentDescription(getResources().getString(R.string.accessibility_reservation_close_button));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0(AddReservationFragment addReservationFragment, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "rootView");
        AbstractFloatLabelTextField abstractFloatLabelTextField = addReservationFragment.confirmationField;
        View view2 = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField = null;
        }
        if (abstractFloatLabelTextField.getEditText().isCursorVisible()) {
            View view3 = addReservationFragment.confirmationField;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
                view3 = null;
            }
            view3.clearFocus();
        }
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = addReservationFragment.lastNameField;
        if (abstractFloatLabelTextField2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            abstractFloatLabelTextField2 = null;
        }
        if (abstractFloatLabelTextField2.getEditText().isCursorVisible()) {
            View view4 = addReservationFragment.lastNameField;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            } else {
                view2 = view4;
            }
            view2.clearFocus();
        }
        Utils.hideSoftKeyboard(addReservationFragment.getActivity());
        view.performClick();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(AddReservationFragment addReservationFragment, DatePicker datePicker, int i, int i2, int i3) {
        View view = addReservationFragment.confirmationField;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            view = null;
        }
        view.requestFocus();
        View view3 = addReservationFragment.confirmationField;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
        } else {
            view2 = view3;
        }
        view2.sendAccessibilityEvent(8);
        if (addReservationFragment.floatTextFieldValidated) {
            addReservationFragment.onFormStateChanged(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$2(AddReservationFragment addReservationFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            Utils.hideSoftKeyboard(addReservationFragment.getActivity());
            LinearLayout linearLayout = addReservationFragment.importantDetails;
            View view = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("importantDetails");
                linearLayout = null;
            }
            linearLayout.requestFocus();
            LinearLayout linearLayout2 = addReservationFragment.importantDetails;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("importantDetails");
                linearLayout2 = null;
            }
            linearLayout2.sendAccessibilityEvent(8);
            View view2 = addReservationFragment.confirmationField;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            } else {
                view = view2;
            }
            view.setSelected(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$3(AddReservationFragment addReservationFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i == 6) {
            Utils.hideSoftKeyboard(addReservationFragment.getActivity());
            View view = addReservationFragment.birthdayField;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
                view = null;
            }
            view.requestFocus();
            View view3 = addReservationFragment.birthdayField;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
                view3 = null;
            }
            view3.sendAccessibilityEvent(8);
            View view4 = addReservationFragment.lastNameField;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
            } else {
                view2 = view4;
            }
            view2.setSelected(false);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(AddReservationFragment addReservationFragment, View view) {
        Button button;
        if (addReservationFragment.addReservationOnInteractionListener != null) {
            try {
                AbstractFloatLabelTextField abstractFloatLabelTextField = addReservationFragment.birthdayField;
                if (abstractFloatLabelTextField == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
                    abstractFloatLabelTextField = null;
                }
                addReservationFragment.dateOfBirth = AtHomeDateUtils.setFormattedDate(abstractFloatLabelTextField.getEditText().getText().toString());
            } catch (ParseException e) {
                AtHomeAnalytics atHomeAnalytics = addReservationFragment.atHomeAnalytics;
                Intrinsics.checkNotNull(atHomeAnalytics);
                atHomeAnalytics.recordHandledException(e);
            }
            AbstractFloatLabelTextField abstractFloatLabelTextField2 = addReservationFragment.confirmationField;
            if (abstractFloatLabelTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
                abstractFloatLabelTextField2 = null;
            }
            addReservationFragment.confirmationId = abstractFloatLabelTextField2.getEditText().getText().toString();
            AbstractFloatLabelTextField abstractFloatLabelTextField3 = addReservationFragment.lastNameField;
            if (abstractFloatLabelTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
                abstractFloatLabelTextField3 = null;
            }
            addReservationFragment.lastName = abstractFloatLabelTextField3.getEditText().getText().toString();
            Button button2 = addReservationFragment.addReservationButton;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
                button2 = null;
            }
            button2.setVisibility(8);
            AddReservationOnInteractionListener addReservationOnInteractionListener = addReservationFragment.addReservationOnInteractionListener;
            Intrinsics.checkNotNull(addReservationOnInteractionListener);
            String str = addReservationFragment.dateOfBirth;
            String str2 = addReservationFragment.confirmationId;
            String str3 = addReservationFragment.lastName;
            int loaderPosition = addReservationFragment.getLoaderPosition();
            Button button3 = addReservationFragment.addReservationButton;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
                button = null;
            } else {
                button = button3;
            }
            addReservationOnInteractionListener.addReservationButtonClick(str, str2, str3, loaderPosition, button);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5(AddReservationFragment addReservationFragment, View view) {
        addReservationFragment.saveState();
        AddReservationOnInteractionListener addReservationOnInteractionListener = addReservationFragment.addReservationOnInteractionListener;
        if (addReservationOnInteractionListener != null) {
            Intrinsics.checkNotNull(addReservationOnInteractionListener);
            addReservationOnInteractionListener.onImportantDetailsClick();
        }
    }

    private final void setupFieldAccessibilityBehavior(final DatePickerTextField field) {
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.birthdayField;
        View view = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            abstractFloatLabelTextField = null;
        }
        abstractFloatLabelTextField.getEditText().setImportantForAccessibility(2);
        View view2 = this.birthdayField;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
        } else {
            view = view2;
        }
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment.setupFieldAccessibilityBehavior.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(view3, info);
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (action == 64) {
                    Context context = field.getContext();
                    DatePickerTextField datePickerTextField = field;
                    int i = R.string.reservation_birthday_field_label;
                    int i2 = R.string.reservation_accessibility_editbox_required;
                    int i3 = R.string.reservation_accessibility_editbox_required_with_value;
                    AbstractFloatLabelTextField abstractFloatLabelTextField2 = this.birthdayField;
                    if (abstractFloatLabelTextField2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
                        abstractFloatLabelTextField2 = null;
                    }
                    AtHomeAccessibilityUtils.setViewContentDescription(context, (View) datePickerTextField, i, i2, i3, abstractFloatLabelTextField2.getEditText().getText().toString());
                }
                return super.performAccessibilityAction(host, action, args);
            }
        });
    }

    private final void setupFieldAccessibilityBehavior(final FloatLabelTextField field) {
        field.getEditText().setImportantForAccessibility(2);
        field.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.go.disney.disneycruise.athome.fragment.AddReservationFragment.setupFieldAccessibilityBehavior.2
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(view, info);
                info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View host, int action, Bundle args) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (action == 64) {
                    AtHomeAccessibilityUtils.setViewContentDescription(field.getContext(), (View) field, field.getEditText().getHint().toString(), R.string.accessibility_confirmation_editbox_required, R.string.accessibility_editbox_required_with_value, field.getEditText().getText().toString());
                }
                return super.performAccessibilityAction(host, action, args);
            }
        });
    }

    private final int getLoaderPosition() {
        int[] iArr = new int[2];
        LinearLayout linearLayout = this.importantDetails;
        Button button = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importantDetails");
            linearLayout = null;
        }
        linearLayout.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        Button button2 = this.addReservationButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
        } else {
            button = button2;
        }
        button.getLocationOnScreen(iArr2);
        return (iArr2[1] - iArr[1]) / 2;
    }

    private final void configDatePickerBounds() {
        DatePickerTextField datePickerTextField = this.birthdayField;
        DatePickerTextField datePickerTextField2 = null;
        if (datePickerTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            datePickerTextField = null;
        }
        datePickerTextField.setMaxDate(Calendar.getInstance());
        DatePickerTextField datePickerTextField3 = this.birthdayField;
        if (datePickerTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
        } else {
            datePickerTextField2 = datePickerTextField3;
        }
        datePickerTextField2.setDefaultDate(Utils.getBirthdateDefaultValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFormStateChanged(boolean completed) {
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.birthdayField;
        Button button = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            abstractFloatLabelTextField = null;
        }
        if (new Regex("").matches(abstractFloatLabelTextField.getEditText().getText().toString())) {
            return;
        }
        Button button2 = this.addReservationButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addReservationButton");
        } else {
            button = button2;
        }
        button.setEnabled(completed);
    }

    private final void saveState() {
        Bundle bundle = new Bundle(getArguments());
        AbstractFloatLabelTextField abstractFloatLabelTextField = this.birthdayField;
        AbstractFloatLabelTextField abstractFloatLabelTextField2 = null;
        if (abstractFloatLabelTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("birthdayField");
            abstractFloatLabelTextField = null;
        }
        this.dateOfBirth = abstractFloatLabelTextField.getEditText().getText().toString();
        AbstractFloatLabelTextField abstractFloatLabelTextField3 = this.confirmationField;
        if (abstractFloatLabelTextField3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationField");
            abstractFloatLabelTextField3 = null;
        }
        this.confirmationId = abstractFloatLabelTextField3.getEditText().getText().toString();
        AbstractFloatLabelTextField abstractFloatLabelTextField4 = this.lastNameField;
        if (abstractFloatLabelTextField4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastNameField");
        } else {
            abstractFloatLabelTextField2 = abstractFloatLabelTextField4;
        }
        this.lastName = abstractFloatLabelTextField2.getEditText().getText().toString();
        bundle.putString(DOB_KEY, this.dateOfBirth);
        bundle.putString(CONFIRMATION_KEY, this.confirmationId);
        bundle.putString(LAST_NAME_KEY, this.lastName);
        setArguments(bundle);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        AtHomeAnalytics atHomeAnalytics = this.atHomeAnalytics;
        Intrinsics.checkNotNull(atHomeAnalytics);
        atHomeAnalytics.createBasicAnalytics().trackState(AnalyticsConstants.ADD_RESERVATION_STATE);
    }

    /* JADX INFO: compiled from: AddReservationFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/AddReservationFragment$Companion;", "", "<init>", "()V", "CONFIRMATION_MAX_LENGTH", "", "LAST_NAME_MIN_LENGTH", "LAST_NAME_MAX_LENGTH", "LAST_NAME_VALIDATOR_REGEX", "", "DOB_KEY", "CONFIRMATION_KEY", "LAST_NAME_KEY", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/AddReservationFragment;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AddReservationFragment newInstance() {
            return new AddReservationFragment();
        }
    }
}
