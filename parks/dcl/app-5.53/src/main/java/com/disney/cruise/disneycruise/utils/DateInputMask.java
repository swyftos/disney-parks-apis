package com.disney.cruise.disneycruise.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.google.android.material.textfield.TextInputLayout;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DateInputMask.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0016J-\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/DateInputMask;", "", "textInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "callback", "Lkotlin/Function2;", "Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates;", "Ljava/util/Calendar;", "", "<init>", "(Lcom/google/android/material/textfield/TextInputLayout;Lkotlin/jvm/functions/Function2;)V", "getTextInputLayout", "()Lcom/google/android/material/textfield/TextInputLayout;", "getCallback", "()Lkotlin/jvm/functions/Function2;", "dividerCharacter", "", "addDivider", "working", "addDivider$disney_dcl_release", "checkDuplicateDividerCount", "", "checkDuplicateDividerCount$disney_dcl_release", "manageDateDivider", "position", "", "start", "before", "manageDateDivider$disney_dcl_release", "getEditText", "getEditText$disney_dcl_release", "DateStates", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDateInputMask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInputMask.kt\ncom/disney/cruise/disneycruise/utils/DateInputMask\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,171:1\n975#2:172\n1046#2,3:173\n*S KotlinDebug\n*F\n+ 1 DateInputMask.kt\ncom/disney/cruise/disneycruise/utils/DateInputMask\n*L\n126#1:172\n126#1:173,3\n*E\n"})
public final class DateInputMask {
    private final Function2<DateStates, Calendar, Unit> callback;
    private final String dividerCharacter;
    private final TextInputLayout textInputLayout;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.disney.cruise.disneycruise.utils.DateInputMask$dateEntryWatcher$1] */
    public DateInputMask(TextInputLayout textInputLayout, Function2<? super DateStates, ? super Calendar, Unit> function2) {
        Intrinsics.checkNotNullParameter(textInputLayout, "textInputLayout");
        Intrinsics.checkNotNullParameter(function2, "callback");
        this.textInputLayout = textInputLayout;
        this.callback = function2;
        this.dividerCharacter = "/";
        final ?? r3 = new TextWatcher() { // from class: com.disney.cruise.disneycruise.utils.DateInputMask$dateEntryWatcher$1
            private int prevCount;

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Editable text;
                Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                String strAddDivider$disney_dcl_release = this.this$0.addDivider$disney_dcl_release(this.this$0.manageDateDivider$disney_dcl_release(this.this$0.manageDateDivider$disney_dcl_release(this.this$0.getEditText$disney_dcl_release(), 4, start, before), 7, start, before));
                if (this.prevCount <= count) {
                    this.prevCount = count;
                    EditText editText = this.this$0.getTextInputLayout().getEditText();
                    if (editText != null) {
                        editText.removeTextChangedListener(this);
                    }
                    if (this.this$0.getTextInputLayout().hasFocus()) {
                        EditText editText2 = this.this$0.getTextInputLayout().getEditText();
                        if (editText2 != null) {
                            editText2.setText(strAddDivider$disney_dcl_release);
                        }
                        EditText editText3 = this.this$0.getTextInputLayout().getEditText();
                        if (editText3 != null) {
                            EditText editText4 = this.this$0.getTextInputLayout().getEditText();
                            editText3.setSelection((editText4 == null || (text = editText4.getText()) == null) ? 0 : text.length());
                        }
                    }
                    EditText editText5 = this.this$0.getTextInputLayout().getEditText();
                    if (editText5 != null) {
                        editText5.addTextChangedListener(this);
                        return;
                    }
                    return;
                }
                this.prevCount = count;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, Constants.BRAZE_PUSH_SUMMARY_TEXT_KEY);
                int length = s.length();
                if (10 <= length && length < 12) {
                    try {
                        String string = s.toString();
                        if (string.length() > 10) {
                            string = string.substring(0, 10);
                            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                        }
                        LocalDate localDate = LocalDate.parse(string, new DateTimeFormatterBuilder().appendPattern("uuuu/MM/dd").parseDefaulting(ChronoField.HOUR_OF_DAY, 0L).parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0L).parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0L).toFormatter().withResolverStyle(ResolverStyle.STRICT));
                        if (localDate.compareTo((ChronoLocalDate) LocalDate.now()) > 0) {
                            this.this$0.getCallback().invoke(DateInputMask.DateStates.DateFormatError.INSTANCE, (Object) null);
                            return;
                        } else {
                            this.this$0.getCallback().invoke(DateInputMask.DateStates.DateValidated.INSTANCE, OnBoardDateUtils.createCalendar(localDate.getYear(), localDate.getMonthValue() - 1, localDate.getDayOfMonth()));
                            return;
                        }
                    } catch (Exception unused) {
                        this.this$0.getCallback().invoke(DateInputMask.DateStates.DateFormatError.INSTANCE, (Object) null);
                        return;
                    }
                }
                this.this$0.getCallback().invoke(DateInputMask.DateStates.DateLengthError.INSTANCE, (Object) null);
            }
        };
        final EditText editText = textInputLayout.getEditText();
        if (editText != null) {
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.cruise.disneycruise.utils.DateInputMask$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    DateInputMask.m927$r8$lambda$LRIIPyPJOngO3JcdMoGCDiYhcA(editText, r3, editText, this, view, z);
                }
            });
        }
    }

    public final TextInputLayout getTextInputLayout() {
        return this.textInputLayout;
    }

    public final Function2<DateStates, Calendar, Unit> getCallback() {
        return this.callback;
    }

    /* JADX INFO: renamed from: $r8$lambda$LRIIPyP-JOngO3JcdMoGCDiYhcA, reason: not valid java name */
    public static void m927$r8$lambda$LRIIPyPJOngO3JcdMoGCDiYhcA(EditText editText, DateInputMask$dateEntryWatcher$1 dateInputMask$dateEntryWatcher$1, EditText editText2, DateInputMask dateInputMask, View view, boolean z) {
        if (z) {
            editText.addTextChangedListener(dateInputMask$dateEntryWatcher$1);
            return;
        }
        editText.removeTextChangedListener(dateInputMask$dateEntryWatcher$1);
        if (editText2.getText().length() < 10) {
            dateInputMask.callback.invoke(DateStates.DateFormatError.INSTANCE, (Object) null);
        }
    }

    public final String addDivider$disney_dcl_release(String working) {
        Intrinsics.checkNotNullParameter(working, "working");
        if (working.length() == 5 && !StringsKt.contains$default(working, this.dividerCharacter, false, 2, (Object) null)) {
            String strSubstring = working.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = working.substring(4);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring + this.dividerCharacter + strSubstring2;
        }
        if (working.length() != 8 || !StringsKt.contains$default(working, this.dividerCharacter, false, 2, (Object) null)) {
            return working;
        }
        if (StringsKt.indexOf$default(working, this.dividerCharacter, 0, false, 6, (Object) null) != 4 || !checkDuplicateDividerCount$disney_dcl_release(working)) {
            return working;
        }
        String strSubstring3 = working.substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = working.substring(7);
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring3 + this.dividerCharacter + strSubstring4;
    }

    public final String manageDateDivider$disney_dcl_release(String working, int position, int start, int before) {
        Intrinsics.checkNotNullParameter(working, "working");
        if (working.length() != position) {
            return working;
        }
        if (before <= position && start < position) {
            return working + this.dividerCharacter;
        }
        return StringsKt.dropLast(working, 1);
    }

    public final String getEditText$disney_dcl_release() {
        Editable text;
        EditText editText = this.textInputLayout.getEditText();
        if (((editText == null || (text = editText.getText()) == null) ? 0 : text.length()) >= 10) {
            EditText editText2 = this.textInputLayout.getEditText();
            String strSubstring = String.valueOf(editText2 != null ? editText2.getText() : null).substring(0, 10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        EditText editText3 = this.textInputLayout.getEditText();
        return String.valueOf(editText3 != null ? editText3.getText() : null);
    }

    /* JADX INFO: compiled from: DateInputMask.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates;", "", "<init>", "()V", "DateFormatError", "DateLengthError", "DateValidated", "Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates$DateFormatError;", "Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates$DateLengthError;", "Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates$DateValidated;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static abstract class DateStates {
        public /* synthetic */ DateStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: DateInputMask.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates$DateFormatError;", "Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class DateFormatError extends DateStates {
            public static final DateFormatError INSTANCE = new DateFormatError();

            private DateFormatError() {
                super(null);
            }
        }

        private DateStates() {
        }

        /* JADX INFO: compiled from: DateInputMask.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates$DateLengthError;", "Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class DateLengthError extends DateStates {
            public static final DateLengthError INSTANCE = new DateLengthError();

            private DateLengthError() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: DateInputMask.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates$DateValidated;", "Lcom/disney/cruise/disneycruise/utils/DateInputMask$DateStates;", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class DateValidated extends DateStates {
            public static final DateValidated INSTANCE = new DateValidated();

            private DateValidated() {
                super(null);
            }
        }
    }

    public final boolean checkDuplicateDividerCount$disney_dcl_release(String working) {
        Intrinsics.checkNotNullParameter(working, "working");
        ArrayList arrayList = new ArrayList(working.length());
        int i = 0;
        for (int i2 = 0; i2 < working.length(); i2++) {
            if (working.charAt(i2) == this.dividerCharacter.charAt(0)) {
                i++;
            }
            arrayList.add(Unit.INSTANCE);
        }
        return i == 1;
    }
}
