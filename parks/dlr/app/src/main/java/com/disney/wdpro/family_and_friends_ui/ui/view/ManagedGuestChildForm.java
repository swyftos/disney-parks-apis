package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.input.DatePickerTextField;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0014¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestChildForm;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/ManagedGuestForm;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "init", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManagedGuestChildForm extends ManagedGuestForm {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ManagedGuestChildForm(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.view.ManagedGuestForm
    protected void init() {
        super.init();
        getTitlePicker().setVisibility(8);
        getMiddleInitial().setVisibility(8);
        getSuffixPicker().setVisibility(8);
        getFieldsToValidate().remove(getTitlePicker());
        getFieldsToValidate().remove(getMiddleInitial());
        getFieldsToValidate().remove(getSuffixPicker());
        getAgePicker().setStringEntries(R.array.child_age_picker_array);
        getAgePicker().updateContent();
        DatePickerTextField birthdayPicker = getBirthdayPicker();
        Calendar calendar = Calendar.getInstance(Locale.US);
        calendar.add(1, -13);
        calendar.add(6, 1);
        birthdayPicker.setMinDate(calendar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ManagedGuestChildForm(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ManagedGuestChildForm(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ManagedGuestChildForm(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
