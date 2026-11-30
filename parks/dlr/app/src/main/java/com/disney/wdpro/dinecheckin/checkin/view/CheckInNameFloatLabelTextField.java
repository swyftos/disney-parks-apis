package com.disney.wdpro.dinecheckin.checkin.view;

import android.R;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.util.u;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0014J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014J\b\u0010\u0010\u001a\u00020\rH\u0014J\b\u0010\u0011\u001a\u00020\rH\u0014J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0016\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$Listener;", "nameType", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "initialize", "", "initializeEditText", "Landroid/widget/EditText;", "attachListeners", "updateBackground", "showNotValid", "animationEnabled", "", "closeKeyboardAndNotify", "setup", "Listener", "NameType", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInNameFloatLabelTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInNameFloatLabelTextField.kt\ncom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
public final class CheckInNameFloatLabelTextField extends FloatLabelTextField {
    public static final int $stable = 8;

    @Nullable
    private Listener listener;

    @Nullable
    private NameType nameType;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$Listener;", "", "onTextEntered", "", "name", "", "nameType", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "onFocusGained", "onFocusLost", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onFocusGained(@NotNull NameType nameType);

        void onFocusLost(@NotNull NameType nameType);

        void onTextEntered(@Nullable String name, @NotNull NameType nameType);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$NameType;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST", "LAST", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum NameType {
        FIRST,
        LAST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<NameType> getEntries() {
            return $ENTRIES;
        }
    }

    public CheckInNameFloatLabelTextField(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attachListeners$lambda$0$0(CheckInNameFloatLabelTextField checkInNameFloatLabelTextField, View view, boolean z) {
        Listener listener;
        Listener listener2;
        if (z) {
            NameType nameType = checkInNameFloatLabelTextField.nameType;
            if (nameType == null || (listener = checkInNameFloatLabelTextField.listener) == null) {
                return;
            }
            listener.onFocusGained(nameType);
            return;
        }
        checkInNameFloatLabelTextField.closeKeyboardAndNotify();
        NameType nameType2 = checkInNameFloatLabelTextField.nameType;
        if (nameType2 == null || (listener2 = checkInNameFloatLabelTextField.listener) == null) {
            return;
        }
        listener2.onFocusLost(nameType2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean closeKeyboardAndNotify() {
        NameType nameType;
        Listener listener;
        u.c(((AbstractFloatLabelTextField) this).editText);
        if (((AbstractFloatLabelTextField) this).editText.getText() == null || (nameType = this.nameType) == null || (listener = this.listener) == null) {
            return true;
        }
        listener.onTextEntered(((AbstractFloatLabelTextField) this).editText.getText().toString(), nameType);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initialize$lambda$0$0(CheckInNameFloatLabelTextField checkInNameFloatLabelTextField, TextView textView, int i, KeyEvent keyEvent) {
        return checkInNameFloatLabelTextField.closeKeyboardAndNotify();
    }

    protected void attachListeners() {
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.attachListeners();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CheckInNameFloatLabelTextField.attachListeners$lambda$0$0(this.a, view, z);
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField$attachListeners$1$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                CheckInNameFloatLabelTextField checkInNameFloatLabelTextField;
                CheckInNameFloatLabelTextField.Listener listener;
                CheckInNameFloatLabelTextField.NameType nameType = this.this$0.nameType;
                if (nameType == null || (listener = (checkInNameFloatLabelTextField = this.this$0).listener) == null) {
                    return;
                }
                listener.onTextEntered(((AbstractFloatLabelTextField) checkInNameFloatLabelTextField).editText.getText().toString(), nameType);
            }
        });
    }

    protected void initialize() {
        super.initialize();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setInputType(96);
        editText.setMaxLines(1);
        editText.setImeOptions(6);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return CheckInNameFloatLabelTextField.initialize$lambda$0$0(this.a, textView, i, keyEvent);
            }
        });
        ((AbstractFloatLabelTextField) this).editTextLayout.setBackgroundResource(R.color.transparent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    protected EditText initializeEditText(@Nullable Context context) {
        return new DisneyEditText(getContext()) { // from class: com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.initializeEditText.1
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onKeyPreIme(int keyCode, KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return (event.getKeyCode() == 4 && event.getAction() == 1) ? CheckInNameFloatLabelTextField.this.closeKeyboardAndNotify() : super/*android.view.View*/.onKeyPreIme(keyCode, event);
            }
        };
    }

    public final void setup(@NotNull Listener listener, @NotNull NameType nameType) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nameType, "nameType");
        this.listener = listener;
        this.nameType = nameType;
    }

    public void showNotValid(boolean animationEnabled) {
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.showNotValid(animationEnabled);
        ((AbstractFloatLabelTextField) this).editTextLayout.setBackgroundResource(R.color.transparent);
    }

    protected void updateBackground() {
    }
}
