package com.disney.wdpro.support.input;

import android.R;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.DatePicker;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class DatePickerTextField extends AbstractFloatLabelTextField {
    public static final String DEFAULT_FORMAT = "MMMM dd, yyyy";
    private static final Locale DEFAULT_LOCALE = Locale.US;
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

    public DatePickerTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.onlyPastDays = false;
        if (!isInEditMode()) {
            this.editText.setInputType(0);
            this.format = "MMMM dd, yyyy";
            this.simpleDateFormat = new SimpleDateFormat(this.format, DEFAULT_LOCALE);
            this.listeners = new HashSet();
            o();
        }
        setEditTextImportantForAccessibility(2);
    }

    private Calendar getCurrentDate() {
        if (this.currentDate == null) {
            this.currentDate = Calendar.getInstance(DEFAULT_LOCALE);
        }
        return this.currentDate;
    }

    private void m(Context context) {
        Calendar currentDate = getCurrentDate();
        DatePickerDialog datePickerDialog = new DatePickerDialog(context, this.onSetListener, currentDate.get(1), currentDate.get(2), currentDate.get(5));
        this.datePickerDialog = datePickerDialog;
        datePickerDialog.setButton(-2, context.getString(R.string.cancel), (DialogInterface.OnClickListener) null);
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

    private void n(int i, int i2, int i3) {
        Button button = this.datePickerDialog.getButton(-1);
        if (button != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, i);
            calendar.set(2, i2);
            calendar.set(5, i3);
            button.setEnabled(calendar.before(Calendar.getInstance()));
        }
    }

    private void o() {
        this.onShowListener = new DialogInterface.OnShowListener() { // from class: com.disney.wdpro.support.input.g
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.p(dialogInterface);
            }
        };
        this.onChangedListener = new DatePicker.OnDateChangedListener() { // from class: com.disney.wdpro.support.input.h
            @Override // android.widget.DatePicker.OnDateChangedListener
            public final void onDateChanged(DatePicker datePicker, int i, int i2, int i3) {
                this.a.q(datePicker, i, i2, i3);
            }
        };
        this.onSetListener = new DatePickerDialog.OnDateSetListener() { // from class: com.disney.wdpro.support.input.i
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
                this.a.r(datePicker, i, i2, i3);
            }
        };
        if (this.datePickerDialog == null) {
            m(this.context);
        }
        this.editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.support.input.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.s(view, motionEvent);
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.input.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.a.t(view, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(DialogInterface dialogInterface) {
        DatePicker datePicker = this.datePickerDialog.getDatePicker();
        if (datePicker != null) {
            n(datePicker.getYear(), datePicker.getMonth(), datePicker.getDayOfMonth());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(DatePicker datePicker, int i, int i2, int i3) {
        n(i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(DatePicker datePicker, int i, int i2, int i3) {
        if (datePicker.isShown()) {
            Calendar currentDate = getCurrentDate();
            currentDate.set(1, i);
            currentDate.set(2, i2);
            currentDate.set(5, i3);
            v();
            Set<DatePickerDialog.OnDateSetListener> set = this.listeners;
            if (set != null) {
                Iterator<DatePickerDialog.OnDateSetListener> it = set.iterator();
                while (it.hasNext()) {
                    it.next().onDateSet(datePicker, i, i2, i3);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean s(View view, MotionEvent motionEvent) {
        if (1 == motionEvent.getAction() && !this.datePickerDialog.isShowing()) {
            ((InputMethodManager) this.context.getSystemService("input_method")).hideSoftInputFromWindow(this.editText.getWindowToken(), 0);
            u(this.currentDate);
            this.datePickerDialog.show();
            this.editText.requestFocus();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view, boolean z) {
        updateBackground();
    }

    private void u(Calendar calendar) {
        if (calendar != null) {
            this.datePickerDialog.updateDate(calendar.get(1), calendar.get(2), calendar.get(5));
        }
    }

    private void v() {
        this.editText.setText(this.simpleDateFormat.format(getCurrentDate().getTime()));
        m(this.context);
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void appendAccessibilityTextBeforeValue(com.disney.wdpro.support.accessibility.d dVar) {
        super.appendAccessibilityTextBeforeRequired(dVar);
        dVar.m(com.disney.wdpro.commons.utils.m.a(this.context.getString(h70.l.accessibility_picker_text_field)));
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected void enableInnerElementsAccessibility(boolean z) {
    }

    public DatePickerDialog getDatePickerDialog() {
        return this.datePickerDialog;
    }

    @Override // com.disney.wdpro.support.input.AbstractFloatLabelTextField
    protected int getEditTextImportantForAccessibilityOnFocus() {
        return 2;
    }

    public String getFormat() {
        return this.format;
    }

    public void l(DatePickerDialog.OnDateSetListener onDateSetListener) {
        if (onDateSetListener != null) {
            this.listeners.add(onDateSetListener);
        }
    }

    public void setDatePickerDialog(DatePickerDialog datePickerDialog) {
        this.datePickerDialog = datePickerDialog;
    }

    public void setDatePickerTitle(String str) {
        this.title = str;
        m(this.context);
    }

    public void setDefaultDate(Calendar calendar) {
        this.defaultDate = calendar;
        this.currentDate = calendar;
        u(calendar);
    }

    public void setFormat(String str) {
        this.format = str;
        this.simpleDateFormat = new SimpleDateFormat(str, DEFAULT_LOCALE);
    }

    public void setMaxDate(Calendar calendar) {
        this.maxDate = calendar;
        this.datePickerDialog.getDatePicker().setMaxDate(calendar.getTimeInMillis());
    }

    public void setMinDate(Calendar calendar) {
        this.minDate = calendar;
        this.datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
    }

    public void setOnlyPastDays(boolean z) {
        this.onlyPastDays = z;
        m(this.context);
    }

    public void w(Calendar calendar) {
        this.currentDate = calendar;
        v();
    }
}
