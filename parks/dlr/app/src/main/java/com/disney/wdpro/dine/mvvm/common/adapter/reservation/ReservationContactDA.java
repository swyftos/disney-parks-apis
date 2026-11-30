package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import android.content.Context;
import android.content.res.Resources;
import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.model.OtherExtsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationContactRecyclerItemBinding;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DinePhoneNumberValidatorFactory;
import com.disney.wdpro.dine.view.HyperionFloatLabelTextField;
import com.disney.wdpro.dine.view.HyperionInternationalPhoneNumberPicker;
import com.disney.wdpro.dine.view.HyperionInternationalPhoneNumbersView;
import com.disney.wdpro.profile_ui.utils.PhoneUtils;
import com.disney.wdpro.support.international_phone_numbers.e;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0016B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;", "inputDataChangeListener", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;", "getInputDataChangeListener", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;", "Companion", "ViewHolder", "InputDataChangeListener", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationContactDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReservationContactRecyclerModel> {
    public static final int VIEW_TYPE = 103;

    @NotNull
    private final InputDataChangeListener inputDataChangeListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$InputDataChangeListener;", "", "onPhoneNumberDataChanged", "", "phoneNumber", "", "internationalPrefix", "countryCode", "isValid", "", "onEmailTextChanged", "email", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface InputDataChangeListener {
        void onEmailTextChanged(@NotNull String email, boolean isValid);

        void onPhoneNumberDataChanged(@Nullable String phoneNumber, @Nullable String internationalPrefix, @Nullable String countryCode, boolean isValid);
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J.\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J$\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0002J*\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\n2\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00150'H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\nH\u0002J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\nH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006*"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationContactRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA;Landroid/view/ViewGroup;)V", "numberPicker", "Lcom/disney/wdpro/dine/view/HyperionInternationalPhoneNumberPicker;", "numberField", "Lcom/disney/wdpro/dine/view/HyperionFloatLabelTextField;", "primaryContactName", "Landroid/widget/TextView;", "getPrimaryContactName$dine_ui_release", "()Landroid/widget/TextView;", "formEmail", "getFormEmail$dine_ui_release", "()Lcom/disney/wdpro/dine/view/HyperionFloatLabelTextField;", "primaryContactText", "getPrimaryContactText$dine_ui_release", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactRecyclerModel;", "bind$dine_ui_release", "onPhoneInputDataChanged", CBDineDetailConstants.NUMBER, "", "internationalPrefix", "countryCode", "isValid", "", "setPhoneNumbersValidators", "context", "Landroid/content/Context;", "field", "setTextInputChangeListener", "textField", "action", "Lkotlin/Function2;", "setValidateOnDoneAction", "validateTextField", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationContactDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationContactDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,192:1\n20#2:193\n*S KotlinDebug\n*F\n+ 1 ReservationContactDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationContactDA$ViewHolder\n*L\n48#1:193\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiReservationContactRecyclerItemBinding> {

        @NotNull
        private final HyperionFloatLabelTextField formEmail;

        @NotNull
        private final HyperionFloatLabelTextField numberField;

        @NotNull
        private final HyperionInternationalPhoneNumberPicker numberPicker;

        @NotNull
        private final TextView primaryContactName;

        @NotNull
        private final TextView primaryContactText;
        final /* synthetic */ ReservationContactDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull final ReservationContactDA reservationContactDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = reservationContactDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiReservationContactRecyclerItemBinding dineUiReservationContactRecyclerItemBindingInflate = DineUiReservationContactRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiReservationContactRecyclerItemBindingInflate, "create(...)");
            super(dineUiReservationContactRecyclerItemBindingInflate);
            HyperionInternationalPhoneNumberPicker mobileNumberPicker = getBinding().flDineFormInternationalPhoneNumber.getMobileNumberPicker();
            this.numberPicker = mobileNumberPicker;
            HyperionFloatLabelTextField mobileNumberField = getBinding().flDineFormInternationalPhoneNumber.getMobileNumberField();
            this.numberField = mobileNumberField;
            TextView textView = getBinding().tvDinePrimaryContactName;
            Intrinsics.checkNotNullExpressionValue(textView, "tvDinePrimaryContactName");
            this.primaryContactName = textView;
            HyperionFloatLabelTextField hyperionFloatLabelTextField = getBinding().flDineFormEmail;
            Intrinsics.checkNotNullExpressionValue(hyperionFloatLabelTextField, "flDineFormEmail");
            this.formEmail = hyperionFloatLabelTextField;
            TextView textView2 = getBinding().tvPrimaryContact;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvPrimaryContact");
            this.primaryContactText = textView2;
            final Context context = getBinding().getRoot().getContext();
            HyperionInternationalPhoneNumbersView hyperionInternationalPhoneNumbersView = getBinding().flDineFormInternationalPhoneNumber;
            hyperionInternationalPhoneNumbersView.showHomeNumber(false);
            hyperionInternationalPhoneNumbersView.showTitle(false);
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            hyperionInternationalPhoneNumbersView.setMobileNumbersList(PhoneUtils.getCountriesWithDialCodes(resources), context.getString(R.string.country_code));
            hyperionFloatLabelTextField.getEditText().setInputType(32);
            hyperionFloatLabelTextField.setIsNotValidShownOnFocus(false);
            hyperionFloatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.b());
            hyperionFloatLabelTextField.addValidator(new com.disney.wdpro.support.input.validation.d(Patterns.EMAIL_ADDRESS.pattern()));
            mobileNumberField.setLabel(context.getString(R.string.dine_telephone));
            mobileNumberField.setEmptyAllowed(false);
            mobileNumberField.setIsNotValidShownOnFocus(false);
            EditText editText = mobileNumberField.getEditText();
            editText.setInputType(3);
            editText.setTag(context.getString(R.string.dine_telephone));
            getBinding().flDineFormInternationalPhoneNumber.clearDefaultMobileNumberFormatWatcher();
            mobileNumberField.addOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.reservation.b
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    ReservationContactDA.ViewHolder._init_$lambda$4(this.a, view, z);
                }
            });
            mobileNumberPicker.addOnEntryChangeListener(new HyperionInternationalPhoneNumberPicker.OnSelectionChangeListener<Object>() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA.ViewHolder.7
                @Override // com.disney.wdpro.dine.view.HyperionInternationalPhoneNumberPicker.OnSelectionChangeListener
                public void onSelectionChanged(Object entry) {
                    Intrinsics.checkNotNullParameter(entry, "entry");
                    ViewHolder viewHolder = ViewHolder.this;
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2);
                    HyperionFloatLabelTextField hyperionFloatLabelTextField2 = ViewHolder.this.numberField;
                    e mSelectedCountry = ViewHolder.this.numberPicker.getMSelectedCountry();
                    viewHolder.setPhoneNumbersValidators(context2, hyperionFloatLabelTextField2, mSelectedCountry != null ? mSelectedCountry.a() : null);
                    ViewHolder viewHolder2 = ViewHolder.this;
                    String strStripSeparators = PhoneNumberUtils.stripSeparators(viewHolder2.numberField.getText());
                    e mSelectedCountry2 = ViewHolder.this.numberPicker.getMSelectedCountry();
                    String strB = mSelectedCountry2 != null ? mSelectedCountry2.b() : null;
                    e mSelectedCountry3 = ViewHolder.this.numberPicker.getMSelectedCountry();
                    viewHolder2.onPhoneInputDataChanged(strStripSeparators, strB, mSelectedCountry3 != null ? mSelectedCountry3.a() : null, ViewHolder.this.numberField.validate());
                    ViewHolder.this.validateTextField(ViewHolder.this.numberField);
                }
            });
            setTextInputChangeListener(hyperionFloatLabelTextField, new Function2() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.reservation.c
                public final Object invoke(Object obj, Object obj2) {
                    return ReservationContactDA.ViewHolder._init_$lambda$5(reservationContactDA, (String) obj, ((Boolean) obj2).booleanValue());
                }
            });
            setTextInputChangeListener(mobileNumberField, new Function2() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.reservation.d
                public final Object invoke(Object obj, Object obj2) {
                    return ReservationContactDA.ViewHolder.e(this.a, (String) obj, ((Boolean) obj2).booleanValue());
                }
            });
            setValidateOnDoneAction(mobileNumberField);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$4(ViewHolder viewHolder, View view, boolean z) {
            if (z) {
                return;
            }
            OtherExtsKt.formatMobileNumber(viewHolder.numberField.getEditText());
            OtherExtsKt.validateWithErrorMessage(viewHolder.numberField);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$5(ReservationContactDA reservationContactDA, String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "text");
            reservationContactDA.getInputDataChangeListener().onEmailTextChanged(str, z);
            return Unit.INSTANCE;
        }

        public static Unit e(ViewHolder viewHolder, String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "text");
            String strStripSeparators = PhoneNumberUtils.stripSeparators(str);
            e mSelectedCountry = viewHolder.numberPicker.getMSelectedCountry();
            String strB = mSelectedCountry != null ? mSelectedCountry.b() : null;
            e mSelectedCountry2 = viewHolder.numberPicker.getMSelectedCountry();
            viewHolder.onPhoneInputDataChanged(strStripSeparators, strB, mSelectedCountry2 != null ? mSelectedCountry2.a() : null, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onPhoneInputDataChanged(String number, String internationalPrefix, String countryCode, boolean isValid) {
            this.this$0.getInputDataChangeListener().onPhoneNumberDataChanged(number, internationalPrefix, countryCode, isValid);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setPhoneNumbersValidators(Context context, HyperionFloatLabelTextField field, String countryCode) {
            if (countryCode == null || field == null) {
                return;
            }
            field.clearValidators();
            field.addValidator(DinePhoneNumberValidatorFactory.INSTANCE.getValidator(context, countryCode));
            field.setErrorMessage(context.getString((StringsKt.equals(DineConstants.DEFAULT_COUNTRY_CODE, countryCode, true) || StringsKt.equals(DineConstants.CANADA_COUNTRY_CODE, countryCode, true)) ? R.string.dine_telephone_invalid : R.string.dine_telephone_international));
            this.numberField.showLabelWithAnimationOff();
        }

        private final void setTextInputChangeListener(final HyperionFloatLabelTextField textField, final Function2<? super String, ? super Boolean, Unit> action) {
            textField.getEditText().addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationContactDA$ViewHolder$setTextInputChangeListener$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable text) {
                    action.invoke(String.valueOf(text), Boolean.valueOf(textField.validate()));
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }
            });
        }

        private final void setValidateOnDoneAction(final HyperionFloatLabelTextField textField) {
            textField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.dine.mvvm.common.adapter.reservation.a
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return ReservationContactDA.ViewHolder.setValidateOnDoneAction$lambda$0(this.a, textField, textView, i, keyEvent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean setValidateOnDoneAction$lambda$0(ViewHolder viewHolder, HyperionFloatLabelTextField hyperionFloatLabelTextField, TextView textView, int i, KeyEvent keyEvent) {
            if (6 != i) {
                return false;
            }
            viewHolder.validateTextField(hyperionFloatLabelTextField);
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void validateTextField(HyperionFloatLabelTextField textField) {
            if (textField.validate()) {
                return;
            }
            textField.showNotValid(true);
            textField.requestFocus();
        }

        public final void bind$dine_ui_release(@NotNull ReservationContactRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.primaryContactName.setText(item.getName());
            this.formEmail.setText(item.getEmail());
            String countryCode = item.getCountryCode();
            if (countryCode == null || countryCode.length() == 0) {
                this.numberPicker.setSelectedCountryByCountryCode(DineConstants.DEFAULT_COUNTRY_CODE);
            } else {
                this.numberPicker.setSelectedCountryByDialCode(item.getCountryCode());
            }
            Context context = getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HyperionFloatLabelTextField hyperionFloatLabelTextField = this.numberField;
            e mSelectedCountry = this.numberPicker.getMSelectedCountry();
            setPhoneNumbersValidators(context, hyperionFloatLabelTextField, mSelectedCountry != null ? mSelectedCountry.a() : null);
            this.numberField.setText(PhoneNumberUtils.stripSeparators(item.getPhoneNumber()));
            OtherExtsKt.formatMobileNumber(this.numberField.getEditText());
            OtherExtsKt.validateWithErrorMessage(this.numberField);
            OtherExtsKt.validateWithErrorMessage(this.formEmail);
        }

        @NotNull
        /* JADX INFO: renamed from: getFormEmail$dine_ui_release, reason: from getter */
        public final HyperionFloatLabelTextField getFormEmail() {
            return this.formEmail;
        }

        @NotNull
        /* JADX INFO: renamed from: getPrimaryContactName$dine_ui_release, reason: from getter */
        public final TextView getPrimaryContactName() {
            return this.primaryContactName;
        }

        @NotNull
        /* JADX INFO: renamed from: getPrimaryContactText$dine_ui_release, reason: from getter */
        public final TextView getPrimaryContactText() {
            return this.primaryContactText;
        }
    }

    @Inject
    public ReservationContactDA(@NotNull InputDataChangeListener inputDataChangeListener) {
        Intrinsics.checkNotNullParameter(inputDataChangeListener, "inputDataChangeListener");
        this.inputDataChangeListener = inputDataChangeListener;
    }

    @NotNull
    public final InputDataChangeListener getInputDataChangeListener() {
        return this.inputDataChangeListener;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReservationContactRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
