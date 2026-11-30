package com.disney.wdpro.support.input;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.DatePicker;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DatePickerTextField extends AbstractFloatLabelTextField {
    public static final String DEFAULT_FORMAT = "MMMM dd, yyyy";
    private static final Locale DEFAULT_LOCALE = Locale.US;
    private Context context;
    private Calendar currentDate;
    private DatePickerDialog datePickerDialog;
    private Calendar defaultDate;
    private String format;
    private Set<DatePickerDialog.OnDateSetListener> listeners;
    private Calendar maxDate;
    private Calendar minDate;
    private DatePicker.OnDateChangedListener onChangedListener;
    private DatePickerDialog.OnDateSetListener onSetListener;
    private DialogInterface.OnShowListener onShowListener;
    private boolean onlyPastDays;
    private SimpleDateFormat simpleDateFormat;
    private String title;

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void enableInnerElementsAccessibility(boolean enable) {
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    public DatePickerTextField(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.onlyPastDays = false;
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            this.format = DEFAULT_FORMAT;
            this.simpleDateFormat = new SimpleDateFormat(this.format, DEFAULT_LOCALE);
            this.listeners = new HashSet();
            enableDatePicker(context);
        }
        setEditTextImportantForAccessibility(2);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(ContentDescriptionBuilder builder) {
        super.appendAccessibilityTextBeforeRequired(builder);
        builder.appendWithSeparator(R.string.accessibility_picker_text_field);
    }

    private void enableDatePicker(final Context context) {
        this.context = context;
        this.onShowListener = new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.support.input.DatePickerTextField$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.m112xfbb11552(dialogInterface);
            }
        };
        this.onChangedListener = new DatePicker.OnDateChangedListener() { // from class: com.disney.wdpro.support.input.DatePickerTextField$$ExternalSyntheticLambda1
            @Override // android.widget.DatePicker.OnDateChangedListener
            public final void onDateChanged(DatePicker datePicker, int i, int i2, int i3) {
                this.f$0.m113x2989afb1(datePicker, i, i2, i3);
            }
        };
        this.onSetListener = new DatePickerDialog.OnDateSetListener() { // from class: com.disney.wdpro.support.input.DatePickerTextField$$ExternalSyntheticLambda2
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                this.f$0.m114x57624a10(datePicker, i, i2, i3);
            }
        };
        if (this.datePickerDialog == null) {
            createDatePickerDialog(context);
        }
        this.editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.input.DatePickerTextField$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m115x853ae46f(context, view, motionEvent);
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.input.DatePickerTextField$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.m116xb3137ece(view, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$enableDatePicker$0$com-disney-wdpro-support-input-DatePickerTextField, reason: not valid java name */
    /* synthetic */ void m112xfbb11552(DialogInterface dialogInterface) {
        DatePicker datePicker = this.datePickerDialog.getDatePicker();
        if (datePicker != null) {
            disablePositiveButton(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth());
        }
    }

    /* JADX INFO: renamed from: lambda$enableDatePicker$1$com-disney-wdpro-support-input-DatePickerTextField, reason: not valid java name */
    /* synthetic */ void m113x2989afb1(DatePicker datePicker, int i, int i2, int i3) {
        disablePositiveButton(i, i2, i3);
    }

    /* JADX INFO: renamed from: lambda$enableDatePicker$2$com-disney-wdpro-support-input-DatePickerTextField, reason: not valid java name */
    /* synthetic */ void m114x57624a10(DatePicker datePicker, int i, int i2, int i3) {
        if (datePicker.isShown()) {
            Calendar currentDate = getCurrentDate();
            currentDate.set(1, i);
            currentDate.set(2, i2);
            currentDate.set(5, i3);
            updateText();
            Set<DatePickerDialog.OnDateSetListener> set = this.listeners;
            if (set != null) {
                Iterator<DatePickerDialog.OnDateSetListener> it = set.iterator();
                while (it.hasNext()) {
                    it.next().onDateSet(datePicker, i, i2, i3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lambda$enableDatePicker$3$com-disney-wdpro-support-input-DatePickerTextField, reason: not valid java name */
    /* synthetic */ boolean m115x853ae46f(Context context, View view, MotionEvent motionEvent) {
        if (1 == motionEvent.getAction() && !this.datePickerDialog.isShowing()) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(this.editText.getWindowToken(), 0);
            updateDialogDate(this.currentDate);
            this.datePickerDialog.show();
            this.editText.requestFocus();
        }
        return false;
    }

    /* JADX INFO: renamed from: lambda$enableDatePicker$4$com-disney-wdpro-support-input-DatePickerTextField, reason: not valid java name */
    /* synthetic */ void m116xb3137ece(View view, boolean z) {
        updateBackground();
    }

    private void disablePositiveButton(int year, int monthOfYear, int dayOfMonth) {
        Button button = this.datePickerDialog.getButton(-1);
        if (button != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, year);
            calendar.set(2, monthOfYear);
            calendar.set(5, dayOfMonth);
            button.setEnabled(calendar.before(Calendar.getInstance()));
        }
    }

    private void createDatePickerDialog(Context context) {
        Calendar currentDate = getCurrentDate();
        DatePickerDialog datePickerDialog = new DatePickerDialog(context, this.onSetListener, currentDate.get(1), currentDate.get(2), currentDate.get(5));
        this.datePickerDialog = datePickerDialog;
        datePickerDialog.setButton(-2, context.getString(android.R.string.cancel), (DialogInterface.OnClickListener) null);
        if (this.onlyPastDays) {
            this.datePickerDialog.getDatePicker().init(currentDate.get(1), currentDate.get(2), currentDate.get(5), this.onChangedListener);
            this.datePickerDialog.setOnShowListener(this.onShowListener);
        }
        if (this.minDate != null) {
            this.datePickerDialog.getDatePicker().setMinDate(this.minDate.getTimeInMillis());
        }
        if (this.maxDate != null) {
            this.datePickerDialog.getDatePicker().setMaxDate(this.maxDate.getTimeInMillis());
        }
        Calendar calendar = this.defaultDate;
        if (calendar != null) {
            this.datePickerDialog.updateDate(calendar.get(1), this.defaultDate.get(2), this.defaultDate.get(5));
        }
        String str = this.title;
        if (str != null) {
            this.datePickerDialog.setTitle(str);
        }
        this.datePickerDialog.getDatePicker().setDescendantFocusability(393216);
    }

    public void setDatePickerTitle(String title) {
        this.title = title;
        createDatePickerDialog(this.context);
    }

    private void updateText() {
        this.editText.setText(this.simpleDateFormat.format(getCurrentDate().getTime()));
        createDatePickerDialog(this.context);
    }

    public void updateText(Calendar calendar) {
        this.currentDate = calendar;
        updateText();
    }

    public void setMinDate(Calendar minDate) {
        this.minDate = minDate;
        this.datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
    }

    public void setMaxDate(Calendar maxDate) {
        this.maxDate = maxDate;
        this.datePickerDialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());
    }

    public void setDefaultDate(Calendar defaultDate) {
        this.defaultDate = defaultDate;
        this.currentDate = defaultDate;
        updateDialogDate(defaultDate);
    }

    public void setOnlyPastDays(boolean onlyPastDays) {
        this.onlyPastDays = onlyPastDays;
        createDatePickerDialog(this.context);
    }

    public String getFormat() {
        return this.format;
    }

    public void setFormat(String format) {
        this.format = format;
        this.simpleDateFormat = new SimpleDateFormat(format, DEFAULT_LOCALE);
    }

    public DatePickerDialog getDatePickerDialog() {
        return this.datePickerDialog;
    }

    public void setDatePickerDialog(DatePickerDialog datePickerDialog) {
        this.datePickerDialog = datePickerDialog;
    }

    public void addOnSetListener(DatePickerDialog.OnDateSetListener listener) {
        if (listener != null) {
            this.listeners.add(listener);
        }
    }

    public void removeOnSetListener(DatePickerDialog.OnDateSetListener listener) {
        if (listener == null || !this.listeners.contains(listener)) {
            return;
        }
        this.listeners.remove(listener);
    }

    private void updateDialogDate(Calendar calendar) {
        if (calendar != null) {
            this.datePickerDialog.updateDate(calendar.get(1), calendar.get(2), calendar.get(5));
        }
    }

    private Calendar getCurrentDate() {
        if (this.currentDate == null) {
            this.currentDate = Calendar.getInstance(DEFAULT_LOCALE);
        }
        return this.currentDate;
    }
}
