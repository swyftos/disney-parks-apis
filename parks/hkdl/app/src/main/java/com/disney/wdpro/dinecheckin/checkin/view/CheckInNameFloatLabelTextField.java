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
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DisneyEditText;
import com.disney.wdpro.support.input.FloatLabelTextField;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import v80.s;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "o", "()Z", "", "initialize", "()V", "Landroid/widget/EditText;", "initializeEditText", "(Landroid/content/Context;)Landroid/widget/EditText;", "attachListeners", "updateBackground", "animationEnabled", "showNotValid", "(Z)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$a;", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "nameType", "q", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$a;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$a;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "a", "b", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInNameFloatLabelTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInNameFloatLabelTextField.kt\ncom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
public final class CheckInNameFloatLabelTextField extends FloatLabelTextField {
    private a listener;
    private b nameType;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$a;", "", "", "name", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "nameType", "", "c", "(Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)V", "g", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;)V", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void c(String name, b nameType);

        void g(b nameType);

        void v(b nameType);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$b;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST", "LAST", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        FIRST,
        LAST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$c", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            CheckInNameFloatLabelTextField checkInNameFloatLabelTextField;
            a aVar;
            b bVar = CheckInNameFloatLabelTextField.this.nameType;
            if (bVar == null || (aVar = (checkInNameFloatLabelTextField = CheckInNameFloatLabelTextField.this).listener) == null) {
                return;
            }
            aVar.c(((AbstractFloatLabelTextField) checkInNameFloatLabelTextField).editText.getText().toString(), bVar);
        }
    }

    public CheckInNameFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(CheckInNameFloatLabelTextField checkInNameFloatLabelTextField, View view, boolean z) {
        a aVar;
        a aVar2;
        if (z) {
            b bVar = checkInNameFloatLabelTextField.nameType;
            if (bVar == null || (aVar = checkInNameFloatLabelTextField.listener) == null) {
                return;
            }
            aVar.g(bVar);
            return;
        }
        checkInNameFloatLabelTextField.o();
        b bVar2 = checkInNameFloatLabelTextField.nameType;
        if (bVar2 == null || (aVar2 = checkInNameFloatLabelTextField.listener) == null) {
            return;
        }
        aVar2.v(bVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o() {
        b bVar;
        a aVar;
        s.c(((AbstractFloatLabelTextField) this).editText);
        if (((AbstractFloatLabelTextField) this).editText.getText() == null || (bVar = this.nameType) == null || (aVar = this.listener) == null) {
            return true;
        }
        aVar.c(((AbstractFloatLabelTextField) this).editText.getText().toString(), bVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(CheckInNameFloatLabelTextField checkInNameFloatLabelTextField, TextView textView, int i, KeyEvent keyEvent) {
        return checkInNameFloatLabelTextField.o();
    }

    protected void attachListeners() {
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.attachListeners();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: tp.f
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                CheckInNameFloatLabelTextField.n(this.a, view, z);
            }
        });
        editText.addTextChangedListener(new c());
    }

    protected void initialize() {
        super.initialize();
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        editText.setInputType(96);
        editText.setMaxLines(1);
        editText.setImeOptions(6);
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: tp.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return CheckInNameFloatLabelTextField.p(this.a, textView, i, keyEvent);
            }
        });
        ((AbstractFloatLabelTextField) this).editTextLayout.setBackgroundResource(R.color.transparent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected EditText initializeEditText(Context context) {
        return new DisneyEditText(getContext()) { // from class: com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField.initializeEditText.1
            /* JADX WARN: Multi-variable type inference failed */
            public boolean onKeyPreIme(int keyCode, KeyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return (event.getKeyCode() == 4 && event.getAction() == 1) ? CheckInNameFloatLabelTextField.this.o() : super/*android.view.View*/.onKeyPreIme(keyCode, event);
            }
        };
    }

    public final void q(a listener, b nameType) {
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
