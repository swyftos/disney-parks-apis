package com.go.disney.disneycruise.util;

import android.annotation.SuppressLint;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: CurrencyTextWatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\"#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/util/CurrencyTextWatcher;", "Landroid/text/TextWatcher;", "Landroid/widget/EditText;", "editText", "<init>", "(Landroid/widget/EditText;)V", "", "amount", "", "start", "before", "count", "", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "Landroid/text/Editable;", "s", "afterTextChanged", "(Landroid/text/Editable;)V", "after", "beforeTextChanged", "Landroid/widget/EditText;", "", "lastAmount", "Ljava/lang/String;", "lastCursorPosition", "I", "Lcom/go/disney/disneycruise/util/CurrencyTextWatcher$UserInteractionListener;", "userInteractionListener", "Lcom/go/disney/disneycruise/util/CurrencyTextWatcher$UserInteractionListener;", "getUserInteractionListener", "()Lcom/go/disney/disneycruise/util/CurrencyTextWatcher$UserInteractionListener;", "setUserInteractionListener", "(Lcom/go/disney/disneycruise/util/CurrencyTextWatcher$UserInteractionListener;)V", "Companion", "UserInteractionListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SuppressLint({"ClickableViewAccessibility"})
public final class CurrencyTextWatcher implements TextWatcher {
    private final EditText editText;
    private String lastAmount;
    private int lastCursorPosition;
    private UserInteractionListener userInteractionListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CurrencyTextWatcher.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/util/CurrencyTextWatcher$UserInteractionListener;", "", "onInteracted", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface UserInteractionListener {
        void onInteracted();
    }

    public CurrencyTextWatcher(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.editText = editText;
        this.lastAmount = "";
        this.lastCursorPosition = -1;
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.go.disney.disneycruise.util.CurrencyTextWatcher$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CurrencyTextWatcher._init_$lambda$0(this.f$0, view, motionEvent);
            }
        });
    }

    public final void setUserInteractionListener(UserInteractionListener userInteractionListener) {
        this.userInteractionListener = userInteractionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(CurrencyTextWatcher currencyTextWatcher, View view, MotionEvent motionEvent) {
        currencyTextWatcher.editText.onTouchEvent(motionEvent);
        EditText editText = currencyTextWatcher.editText;
        editText.setSelection(editText.length());
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence amount, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        if (Intrinsics.areEqual(amount.toString(), this.lastAmount)) {
            return;
        }
        Companion companion = INSTANCE;
        try {
            String strTransformToCurrency = companion.transformToCurrency(companion.clearCurrencyToNumber(amount.toString()));
            this.editText.removeTextChangedListener(this);
            this.editText.setText(strTransformToCurrency);
            this.editText.setSelection(strTransformToCurrency.length());
            this.editText.addTextChangedListener(this);
            if (this.lastCursorPosition != this.lastAmount.length() && this.lastCursorPosition != -1) {
                this.editText.setSelection(RangesKt.coerceAtLeast(0, RangesKt.coerceAtMost(strTransformToCurrency.length(), this.lastCursorPosition + (strTransformToCurrency.length() - this.lastAmount.length()))));
            }
            Unit unit = Unit.INSTANCE;
        } catch (Exception e) {
            DLog.e(e, "Failed to format EditText value", new Object[0]);
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        Intrinsics.checkNotNullParameter(s, "s");
        UserInteractionListener userInteractionListener = this.userInteractionListener;
        if (userInteractionListener != null) {
            userInteractionListener.onInteracted();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        Intrinsics.checkNotNullParameter(s, "s");
        String string = s.toString();
        if (Intrinsics.areEqual(string, "")) {
            return;
        }
        Companion companion = INSTANCE;
        this.lastAmount = companion.transformToCurrency(companion.clearCurrencyToNumber(string));
        this.lastCursorPosition = this.editText.getSelectionStart();
    }

    /* JADX INFO: compiled from: CurrencyTextWatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/util/CurrencyTextWatcher$Companion;", "", "<init>", "()V", "CURRENCY_FORMAT", "", "clearCurrencyToNumber", "currencyValue", "transformToCurrency", "value", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String clearCurrencyToNumber(String currencyValue) {
            String strReplace;
            return (currencyValue == null || (strReplace = new Regex("[(a-z)|(A-Z)|($,. )]").replace(currencyValue, "")) == null) ? "" : strReplace;
        }

        public final String transformToCurrency(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            String str = new DecimalFormat("###,###,##0.00").format(Double.parseDouble(value) / ((double) 100));
            Intrinsics.checkNotNull(str);
            return '$' + new Regex("[^(0-9)(.,)]").replace(str, "");
        }
    }
}
