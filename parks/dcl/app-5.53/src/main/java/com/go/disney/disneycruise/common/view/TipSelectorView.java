package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.common.adapter.FixedTipAreaViewDA;
import com.go.disney.disneycruise.common.adapter.FixedTipAreaViewRM;
import com.go.disney.disneycruise.common.ext.ViewUtils;
import com.go.disney.disneycruise.common.model.ConfirmedCustomTipData;
import com.go.disney.disneycruise.common.model.CustomAmountSelectionState;
import com.go.disney.disneycruise.common.model.EmptyTip;
import com.go.disney.disneycruise.common.model.FixedAmountIndex;
import com.go.disney.disneycruise.common.model.FixedAmountSelectionState;
import com.go.disney.disneycruise.common.model.FixedTipActionData;
import com.go.disney.disneycruise.common.model.NoAmountSelectionState;
import com.go.disney.disneycruise.common.model.TipSelectorActionModel;
import com.go.disney.disneycruise.common.model.TipSelectorViewState;
import com.go.disney.disneycruise.common.model.TipValue;
import com.go.disney.disneycruise.common.model.UnconfirmedCustomTip;
import com.go.disney.disneycruise.common.model.ValidTip;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import com.go.disney.disneycruise.util.CurrencyTextWatcher;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TipSelectorView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ^2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001^B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0016J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u0016J;\u0010*\u001a.\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030(0'j\u0016\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030(`)H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010\u0016J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u0016R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u0016\u0010A\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0016\u0010B\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010?R\u0016\u0010C\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010?R\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u0004\u0018\u00010G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR.\u0010M\u001a\u0004\u0018\u00010\"2\b\u0010L\u001a\u0004\u0018\u00010\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010$\"\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\\\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lcom/go/disney/disneycruise/common/view/TipSelectorView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewDA$FixedTipAreaClickListener;", "Lcom/go/disney/disneycruise/util/CurrencyTextWatcher$UserInteractionListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "state", "", "render", "(Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;)V", "", "position", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;", "fixedTipAreaViewRM", "onFixedTipItemClick", "(ILcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;)V", "onInteracted", "()V", "clearCustomAmount", "Lcom/go/disney/disneycruise/common/model/CustomAmountSelectionState;", "fillCustomAmount", "(Lcom/go/disney/disneycruise/common/model/CustomAmountSelectionState;)V", "setCustomAmountFocused", "clearCustomAmountFocus", "adjustCustomAmountPadding", "setCustomAmountHintColor", "", "isOtherAmountFocused", "()Z", "", "getCustomAmountText", "()Ljava/lang/String;", "confirmOtherGratuity", "setFixedTipValues", "Ljava/util/HashMap;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lkotlin/collections/HashMap;", "getFixedAreaAdapterData", "()Ljava/util/HashMap;", "Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "actionData", "triggerTipSelectorListenerForRefresh", "(Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;)V", "hideSoftKeyboard", "setAccessibilityFocusToOtherAmountEditText", "", "tipSelectorListener", "Ljava/lang/Object;", "getTipSelectorListener", "()Ljava/lang/Object;", "setTipSelectorListener", "(Ljava/lang/Object;)V", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "tipSelectorFixedAreaAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "paddingForCentering", "Ljava/lang/Integer;", "isUserInteractedWithOther", "Z", "isUserInteractedWithFixedTip", "isUserInteractedWithKeyboardDone", "isUserInteractedWithFixedTipAfterRefresh", "isExternalFocusChangeRefresh", "Lcom/go/disney/disneycruise/util/CurrencyTextWatcher;", "currencyTextWatcher", "Lcom/go/disney/disneycruise/util/CurrencyTextWatcher;", "Landroid/view/inputmethod/InputMethodManager;", "inputMethodManager", "Landroid/view/inputmethod/InputMethodManager;", "tipSelectionState", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "value", "otherAmountContentDescription", "Ljava/lang/String;", "getOtherAmountContentDescription", "setOtherAmountContentDescription", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/view/TipSelectorOtherAmountEditText;", "tip_other_amount", "Lcom/go/disney/disneycruise/common/view/TipSelectorOtherAmountEditText;", "Landroid/view/View;", "other_amount_indicator", "Landroid/view/View;", "Lcom/google/android/material/textfield/TextInputLayout;", "textInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "Landroidx/recyclerview/widget/RecyclerView;", "rv_fixed_tip_area", "Landroidx/recyclerview/widget/RecyclerView;", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTipSelectorView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TipSelectorView.kt\ncom/go/disney/disneycruise/common/view/TipSelectorView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n1#2:329\n*E\n"})
public final class TipSelectorView extends ConstraintLayout implements FixedTipAreaViewDA.FixedTipAreaClickListener, CurrencyTextWatcher.UserInteractionListener {
    private CurrencyTextWatcher currencyTextWatcher;
    private final InputMethodManager inputMethodManager;
    private boolean isExternalFocusChangeRefresh;
    private boolean isUserInteractedWithFixedTip;
    private boolean isUserInteractedWithFixedTipAfterRefresh;
    private boolean isUserInteractedWithKeyboardDone;
    private boolean isUserInteractedWithOther;
    private String otherAmountContentDescription;
    private final View other_amount_indicator;
    private Integer paddingForCentering;
    private final RecyclerView rv_fixed_tip_area;
    private final TextInputLayout textInputLayout;
    private TipSelectorViewState tipSelectionState;
    private DclBaseAdapter tipSelectorFixedAreaAdapter;
    private Object tipSelectorListener;
    private final TipSelectorOtherAmountEditText tip_other_amount;
    public static final int $stable = 8;

    public final Object getTipSelectorListener() {
        return this.tipSelectorListener;
    }

    public final void setTipSelectorListener(Object obj) {
        this.tipSelectorListener = obj;
    }

    public final String getOtherAmountContentDescription() {
        return this.otherAmountContentDescription;
    }

    public final void setOtherAmountContentDescription(String str) {
        this.otherAmountContentDescription = str;
        ViewUtils.setContentDescriptionInNodeInfo(this.tip_other_amount, str);
    }

    public final void render(TipSelectorViewState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.tipSelectionState = state;
        if (state instanceof NoAmountSelectionState) {
            clearCustomAmount();
        } else if (state instanceof CustomAmountSelectionState) {
            fillCustomAmount((CustomAmountSelectionState) state);
        } else {
            if (!(state instanceof FixedAmountSelectionState)) {
                throw new NoWhenBranchMatchedException();
            }
            clearCustomAmount();
        }
        setFixedTipValues();
        adjustCustomAmountPadding();
        setCustomAmountHintColor();
        this.isUserInteractedWithKeyboardDone = false;
        this.currencyTextWatcher.setUserInteractionListener(this);
    }

    private final void clearCustomAmount() {
        this.tip_other_amount.setText("");
        clearCustomAmountFocus();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void fillCustomAmount(CustomAmountSelectionState state) {
        this.tip_other_amount.setText(state.getOtherAmountText());
        TextInputEditText textInputEditText = this.tip_other_amount;
        textInputEditText.setSelection(textInputEditText.length());
        if (state.getIsOtherAmountFocused()) {
            setCustomAmountFocused();
        } else {
            clearCustomAmountFocus();
        }
    }

    private final void setCustomAmountFocused() {
        this.tip_other_amount.post(new Runnable() { // from class: com.go.disney.disneycruise.common.view.TipSelectorView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                TipSelectorView.setCustomAmountFocused$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCustomAmountFocused$lambda$0(TipSelectorView tipSelectorView) {
        tipSelectorView.other_amount_indicator.setVisibility(0);
        tipSelectorView.tip_other_amount.requestFocus();
        InputMethodManager inputMethodManager = tipSelectorView.inputMethodManager;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(tipSelectorView.tip_other_amount, 1);
        }
    }

    private final void clearCustomAmountFocus() {
        this.tip_other_amount.post(new Runnable() { // from class: com.go.disney.disneycruise.common.view.TipSelectorView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TipSelectorView.clearCustomAmountFocus$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearCustomAmountFocus$lambda$1(TipSelectorView tipSelectorView) {
        tipSelectorView.other_amount_indicator.setVisibility(8);
        tipSelectorView.tip_other_amount.clearFocus();
        tipSelectorView.hideSoftKeyboard();
    }

    private final void adjustCustomAmountPadding() {
        this.tip_other_amount.post(new Runnable() { // from class: com.go.disney.disneycruise.common.view.TipSelectorView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TipSelectorView.adjustCustomAmountPadding$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void adjustCustomAmountPadding$lambda$4(TipSelectorView tipSelectorView) {
        String customAmountText;
        if (tipSelectorView.isOtherAmountFocused() || ((customAmountText = tipSelectorView.getCustomAmountText()) != null && customAmountText.length() != 0)) {
            tipSelectorView.tip_other_amount.setPadding(0, tipSelectorView.getResources().getDimensionPixelSize(R.dimen.margin_small), 0, 0);
            return;
        }
        if (tipSelectorView.paddingForCentering == null) {
            tipSelectorView.paddingForCentering = Integer.valueOf(tipSelectorView.textInputLayout.getHeight() - tipSelectorView.tip_other_amount.getHeight());
        }
        Integer num = tipSelectorView.paddingForCentering;
        if (num != null) {
            tipSelectorView.tip_other_amount.setPadding(0, 0, 0, num.intValue());
        }
    }

    private final void setCustomAmountHintColor() {
        this.textInputLayout.post(new Runnable() { // from class: com.go.disney.disneycruise.common.view.TipSelectorView$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                TipSelectorView.setCustomAmountHintColor$lambda$5(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setCustomAmountHintColor$lambda$5(TipSelectorView tipSelectorView) {
        String customAmountText;
        if (tipSelectorView.isOtherAmountFocused() || ((customAmountText = tipSelectorView.getCustomAmountText()) != null && customAmountText.length() != 0)) {
            tipSelectorView.textInputLayout.setDefaultHintTextColor(tipSelectorView.getContext().getColorStateList(R$color.tip_selector_other_field_color));
        } else {
            tipSelectorView.textInputLayout.setDefaultHintTextColor(tipSelectorView.getContext().getColorStateList(R$color.tip_selector_other_field_empty_state_color));
        }
    }

    private final boolean isOtherAmountFocused() {
        TipSelectorViewState tipSelectorViewState = this.tipSelectionState;
        if (!(tipSelectorViewState instanceof CustomAmountSelectionState)) {
            return false;
        }
        Intrinsics.checkNotNull(tipSelectorViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.CustomAmountSelectionState");
        return ((CustomAmountSelectionState) tipSelectorViewState).getIsOtherAmountFocused();
    }

    private final String getCustomAmountText() {
        TipSelectorViewState tipSelectorViewState = this.tipSelectionState;
        if (!(tipSelectorViewState instanceof CustomAmountSelectionState)) {
            return null;
        }
        Intrinsics.checkNotNull(tipSelectorViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.CustomAmountSelectionState");
        return ((CustomAmountSelectionState) tipSelectorViewState).getOtherAmountText();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.view.View, android.widget.EditText, android.widget.TextView, com.go.disney.disneycruise.common.view.TipSelectorOtherAmountEditText] */
    public TipSelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        this.tipSelectionState = NoAmountSelectionState.INSTANCE;
        LayoutInflater.from(getContext()).inflate(R$layout.view_tip_selector, (ViewGroup) this, true);
        ?? r5 = (TipSelectorOtherAmountEditText) findViewById(R$id.tip_other_amount);
        this.tip_other_amount = r5;
        this.other_amount_indicator = findViewById(R$id.other_amount_indicator);
        this.textInputLayout = findViewById(R$id.textInputLayout);
        RecyclerView recyclerViewFindViewById = findViewById(R$id.rv_fixed_tip_area);
        this.rv_fixed_tip_area = recyclerViewFindViewById;
        this.currencyTextWatcher = new CurrencyTextWatcher(r5);
        HashMap<Integer, DelegateAdapter<?, ?>> fixedAreaAdapterData = getFixedAreaAdapterData();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.tipSelectorFixedAreaAdapter = new DclBaseAdapter(fixedAreaAdapterData, context2);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerViewFindViewById.setAdapter(this.tipSelectorFixedAreaAdapter);
        r5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.go.disney.disneycruise.common.view.TipSelectorView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                TipSelectorView._init_$lambda$8(this.f$0, view, z);
            }
        });
        r5.setOnKeyListener(new View.OnKeyListener() { // from class: com.go.disney.disneycruise.common.view.TipSelectorView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return TipSelectorView._init_$lambda$9(this.f$0, view, i, keyEvent);
            }
        });
        r5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.go.disney.disneycruise.common.view.TipSelectorView$$ExternalSyntheticLambda5
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return TipSelectorView._init_$lambda$10(this.f$0, textView, i, keyEvent);
            }
        });
        r5.addTextChangedListener(this.currencyTextWatcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$8(TipSelectorView tipSelectorView, View view, boolean z) {
        String otherAmountText;
        boolean isOtherAmountConfirmed;
        boolean isOtherAmountFocused;
        boolean z2;
        TipSelectorViewState tipSelectorViewState = tipSelectorView.tipSelectionState;
        if (tipSelectorViewState instanceof CustomAmountSelectionState) {
            Intrinsics.checkNotNull(tipSelectorViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.CustomAmountSelectionState");
            CustomAmountSelectionState customAmountSelectionState = (CustomAmountSelectionState) tipSelectorViewState;
            isOtherAmountConfirmed = customAmountSelectionState.getIsOtherAmountConfirmed();
            isOtherAmountFocused = customAmountSelectionState.getIsOtherAmountFocused();
            otherAmountText = customAmountSelectionState.getOtherAmountText();
        } else {
            otherAmountText = null;
            isOtherAmountConfirmed = false;
            isOtherAmountFocused = false;
        }
        String strValueOf = String.valueOf(tipSelectorView.tip_other_amount.getText());
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(strValueOf, "$", "", false, 4, (Object) null), AnalyticsConstants.ANALYTICS_DELIMITER, "", false, 4, (Object) null);
        TipValue validTip = (strReplace$default.length() != 0 && isOtherAmountConfirmed) ? new ValidTip(Double.parseDouble(strReplace$default)) : EmptyTip.INSTANCE;
        if (z) {
            if (otherAmountText == null || isOtherAmountConfirmed || tipSelectorView.isExternalFocusChangeRefresh) {
                tipSelectorView.isExternalFocusChangeRefresh = false;
                UnconfirmedCustomTip unconfirmedCustomTip = UnconfirmedCustomTip.INSTANCE;
                unconfirmedCustomTip.setTip(validTip);
                unconfirmedCustomTip.setOtherAmountText(strValueOf);
                unconfirmedCustomTip.setOtherAmountFocused(true);
                tipSelectorView.triggerTipSelectorListenerForRefresh(unconfirmedCustomTip);
                return;
            }
            return;
        }
        if (!isOtherAmountFocused || (z2 = tipSelectorView.isUserInteractedWithFixedTipAfterRefresh) || tipSelectorView.isUserInteractedWithKeyboardDone) {
            return;
        }
        tipSelectorView.isExternalFocusChangeRefresh = true;
        if (!z2) {
            tipSelectorView.isUserInteractedWithOther = false;
        }
        ConfirmedCustomTipData confirmedCustomTipData = ConfirmedCustomTipData.INSTANCE;
        confirmedCustomTipData.setTip(validTip);
        confirmedCustomTipData.setOtherAmountText(strValueOf);
        confirmedCustomTipData.setOtherAmountFocused(false);
        tipSelectorView.triggerTipSelectorListenerForRefresh(confirmedCustomTipData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$9(TipSelectorView tipSelectorView, View view, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        tipSelectorView.hideSoftKeyboard();
        tipSelectorView.confirmOtherGratuity();
        tipSelectorView.setAccessibilityFocusToOtherAmountEditText();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$10(TipSelectorView tipSelectorView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        tipSelectorView.hideSoftKeyboard();
        tipSelectorView.confirmOtherGratuity();
        tipSelectorView.setAccessibilityFocusToOtherAmountEditText();
        return true;
    }

    private final void confirmOtherGratuity() {
        String strValueOf = String.valueOf(this.tip_other_amount.getText());
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(strValueOf, "$", "", false, 4, (Object) null), AnalyticsConstants.ANALYTICS_DELIMITER, "", false, 4, (Object) null);
        TipValue validTip = EmptyTip.INSTANCE;
        this.isUserInteractedWithKeyboardDone = true;
        if (!this.isUserInteractedWithOther) {
            this.isUserInteractedWithOther = strReplace$default.length() > 0;
        }
        if (strReplace$default.length() > 0) {
            validTip = new ValidTip(Double.parseDouble(strReplace$default));
        }
        ConfirmedCustomTipData confirmedCustomTipData = ConfirmedCustomTipData.INSTANCE;
        confirmedCustomTipData.setTip(validTip);
        if (strReplace$default.length() <= 0) {
            strValueOf = null;
        }
        confirmedCustomTipData.setOtherAmountText(strValueOf);
        confirmedCustomTipData.setOtherAmountFocused(false);
        triggerTipSelectorListenerForRefresh(confirmedCustomTipData);
    }

    private final void setFixedTipValues() {
        this.tipSelectorFixedAreaAdapter.setItems(this.tipSelectionState.getFixedTipAreaRMs());
        this.isUserInteractedWithFixedTipAfterRefresh = false;
    }

    private final HashMap<Integer, DelegateAdapter<?, ?>> getFixedAreaAdapterData() {
        HashMap<Integer, DelegateAdapter<?, ?>> map = new HashMap<>();
        map.put(144, new FixedTipAreaViewDA(this));
        return map;
    }

    @Override // com.go.disney.disneycruise.common.adapter.FixedTipAreaViewDA.FixedTipAreaClickListener
    public void onFixedTipItemClick(int position, FixedTipAreaViewRM fixedTipAreaViewRM) {
        this.isUserInteractedWithFixedTip = true;
        this.isUserInteractedWithFixedTipAfterRefresh = true;
        if ((fixedTipAreaViewRM != null ? fixedTipAreaViewRM.getFixedTipViewState() : null) != null) {
            FixedTipActionData fixedTipActionData = new FixedTipActionData(new FixedAmountIndex(position));
            fixedTipActionData.setTip(new ValidTip(fixedTipAreaViewRM.getFixedTipViewState().getFixedTipValue()));
            fixedTipActionData.setFixedTipText(fixedTipAreaViewRM.getFixedTipViewState().getFixedTipText());
            triggerTipSelectorListenerForRefresh(fixedTipActionData);
        }
    }

    private final void triggerTipSelectorListenerForRefresh(TipSelectorActionModel actionData) {
        this.currencyTextWatcher.setUserInteractionListener(null);
        if (actionData instanceof FixedTipActionData) {
            this.tip_other_amount.setText("");
            InputMethodManager inputMethodManager = this.inputMethodManager;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(this.tip_other_amount.getWindowToken(), 2);
            }
        }
        Object obj = this.tipSelectorListener;
        if (obj == null || !(obj instanceof HalfStackListener)) {
            return;
        }
        actionData.setUserInteracted(this.isUserInteractedWithOther || this.isUserInteractedWithFixedTip);
        ((HalfStackListener) obj).onItemClicked(actionData);
    }

    private final void hideSoftKeyboard() {
        InputMethodManager inputMethodManager = this.inputMethodManager;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.tip_other_amount.getWindowToken(), 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setAccessibilityFocusToOtherAmountEditText() {
        if (AccessibilityUtil.getInstance(getContext()).isScreenReaderEnabled()) {
            AccessibilityUtils.INSTANCE.setAccessibilityFocus(this.tip_other_amount, 500L, true);
        }
    }

    @Override // com.go.disney.disneycruise.util.CurrencyTextWatcher.UserInteractionListener
    public void onInteracted() {
        this.isUserInteractedWithOther = true;
    }
}
