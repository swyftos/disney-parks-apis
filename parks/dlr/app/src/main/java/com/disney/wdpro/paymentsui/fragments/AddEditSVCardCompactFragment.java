package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DpayButtonExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.input.FloatLabelTextField;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001:\u0001cB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0010J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\"\u0010#J7\u0010*\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0$2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\u0002H\u0004¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020\bH\u0000¢\u0006\u0004\b,\u0010\u0010J\u0017\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b0\u00101J\u0019\u00107\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000103H\u0000¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000208H\u0004¢\u0006\u0004\b:\u0010;J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u00020<H\u0004¢\u0006\u0004\b:\u0010=J\u001f\u0010?\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010>\u001a\u00020\u0006¢\u0006\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010T\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010SR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010UR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010\u0005R.\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060Y8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0016\u0010b\u001a\u0004\u0018\u00010A8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "Lcom/disney/wdpro/commons/f;", "", "displaySecCode", "<init>", "(Ljava/lang/Boolean;)V", "", "pan", "", "svCardTextWatcher", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "switchToDisplayMode", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "resetViewAfterDelete", "()V", "displaySVSecCode", "setdisplaySVSecCode", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "cards", "imageSrc", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "tileViewListener", "hideAmountInput", "loadStoredValueData", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;Z)V", "hideAppliedTotalLabel$dpay_ui_release", "hideAppliedTotalLabel", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "iss", "showAppliedTotalLabel$dpay_ui_release", "(Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;)V", "showAppliedTotalLabel", "", "value", "showRemainingBalanceLabel$dpay_ui_release", "(Ljava/lang/Double;)V", "showRemainingBalanceLabel", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/support/input/FloatLabelTextField;)V", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyContentAwareTextField;", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyContentAwareTextField;)V", "prevText", "focusOnCardNumberField", "(Landroid/view/View;Ljava/lang/String;)V", "Lrm/j;", "_binding", "Lrm/j;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "keyDel", "Z", "removingSpace", "Ljava/lang/Boolean;", "getDisplaySecCode", "()Ljava/lang/Boolean;", "setDisplaySecCode", "", "analyticsContextMap", "Ljava/util/Map;", "getAnalyticsContextMap", "()Ljava/util/Map;", "setAnalyticsContextMap", "(Ljava/util/Map;)V", "getBinding$dpay_ui_release", "()Lrm/j;", "binding", "Flow", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddEditSVCardCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditSVCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1869#2,2:290\n1#3:292\n*S KotlinDebug\n*F\n+ 1 AddEditSVCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment\n*L\n146#1:290,2\n*E\n"})
public abstract class AddEditSVCardCompactFragment extends com.disney.wdpro.commons.f {

    @Nullable
    private rm.j _binding;

    @Nullable
    private Boolean displaySecCode;
    private boolean keyDel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private boolean removingSpace;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Nullable
    private Boolean displaySVSecCode = Boolean.FALSE;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment$Flow;", "", "<init>", "(Ljava/lang/String;I)V", "EDIT_FROM_WALLET", "EDIT_FROM_PAYMENT_DETAILS", "ADD_NEW_CARD_TO_ORDER", "ADD_SAVED_CARD_TO_ORDER", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Flow {
        EDIT_FROM_WALLET,
        EDIT_FROM_PAYMENT_DETAILS,
        ADD_NEW_CARD_TO_ORDER,
        ADD_SAVED_CARD_TO_ORDER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Flow> getEntries() {
            return $ENTRIES;
        }
    }

    public AddEditSVCardCompactFragment(@Nullable Boolean bool) {
        this.displaySecCode = bool;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void loadStoredValueData$default(AddEditSVCardCompactFragment addEditSVCardCompactFragment, List list, String str, StoredValueTileView.StoredValueTileViewListener storedValueTileViewListener, boolean z, int i, Object obj) throws NoWhenBranchMatchedException, IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadStoredValueData");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        addEditSVCardCompactFragment.loadStoredValueData(list, str, storedValueTileViewListener, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$1(AddEditSVCardCompactFragment addEditSVCardCompactFragment, View view, MotionEvent motionEvent) {
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField3;
        if (motionEvent.getAction() != 0) {
            return true;
        }
        Rect rect = new Rect();
        rm.j jVar = addEditSVCardCompactFragment.get_binding();
        if (jVar != null && (shopDisneyContentAwareTextField3 = jVar.svCardNumberField) != null) {
            shopDisneyContentAwareTextField3.getGlobalVisibleRect(rect);
        }
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        rm.j jVar2 = addEditSVCardCompactFragment.get_binding();
        if (jVar2 != null && (shopDisneyContentAwareTextField2 = jVar2.svCardNumberField) != null) {
            shopDisneyContentAwareTextField2.clearFocus();
        }
        rm.j jVar3 = addEditSVCardCompactFragment.get_binding();
        if (jVar3 != null && (shopDisneyContentAwareTextField = jVar3.svSecurityCodeField) != null) {
            shopDisneyContentAwareTextField.clearFocus();
        }
        Object systemService = addEditSVCardCompactFragment.requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0$0(rm.j jVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        jVar.svCardNumberField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0$1(rm.j jVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        jVar.svSecurityCodeField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0$2(AddEditSVCardCompactFragment addEditSVCardCompactFragment, View view, int i, KeyEvent keyEvent) {
        addEditSVCardCompactFragment.keyDel = i == 67;
        addEditSVCardCompactFragment.removingSpace = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$3(AddEditSVCardCompactFragment addEditSVCardCompactFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "pan");
        addEditSVCardCompactFragment.svCardTextWatcher(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void resetViewAfterDelete() throws NoWhenBranchMatchedException {
        rm.j jVar = get_binding();
        if (jVar != null) {
            Button button = jVar.svSavePaymentCard;
            if (button != null) {
                DpayButtonExtensionsKt.setEnablePaymentButton(button, false);
            }
            jVar.svCardNumberField.setVisibility(0);
            jVar.svCardInputLayout.setVisibility(0);
            Boolean bool = this.displaySVSecCode;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                if (this.displaySVSecCode == null || zBooleanValue) {
                    return;
                }
                jVar.svSecurityCodeField.setVisibility(8);
            }
        }
    }

    private final void setdisplaySVSecCode(Boolean displaySVSecCode) {
        this.displaySVSecCode = displaySVSecCode;
    }

    private final void svCardTextWatcher(String pan) {
        rm.j jVar = get_binding();
        if (jVar != null) {
            if (this.keyDel) {
                if (this.removingSpace) {
                    return;
                }
                this.removingSpace = true;
                this.keyDel = false;
                if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
                    String strSubstring = pan.substring(0, pan.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    jVar.svCardNumberField.getEditText().setText(strSubstring);
                    jVar.svCardNumberField.getEditText().setSelection(strSubstring.length());
                    return;
                }
                return;
            }
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + " ";
                jVar.svCardNumberField.getEditText().setText(str);
                jVar.svCardNumberField.getEditText().setSelection(str.length());
                return;
            }
            if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || !(pan.length() == 5 || pan.length() == 10 || pan.length() == 15)) {
                if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                    return;
                }
                String strAddSpacesToNumber = CardValidator.INSTANCE.addSpacesToNumber(pan);
                jVar.svCardNumberField.getEditText().setText(strAddSpacesToNumber);
                jVar.svCardNumberField.getEditText().setSelection(strAddSpacesToNumber.length());
                return;
            }
            String strSubstring2 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = pan.substring(pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String str2 = strSubstring2 + " " + strSubstring3;
            jVar.svCardNumberField.getEditText().setText(str2);
            jVar.svCardNumberField.getEditText().setSelection(str2.length());
        }
    }

    private final void switchToDisplayMode(DisplayCard card) {
        rm.j jVar = get_binding();
        if (jVar != null) {
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            if (shopDisneyContentAwareTextField != null) {
                shopDisneyContentAwareTextField.setVisibility(8);
            }
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = jVar.svSecurityCodeField;
            if (shopDisneyContentAwareTextField2 != null) {
                shopDisneyContentAwareTextField2.setVisibility(8);
            }
            jVar.svCardInputLayout.setVisibility(8);
            if (card.getIssuer() == IssuerNameEnum.GC && card.isLocked()) {
                jVar.svSavePaymentCard.setEnabled(false);
            }
        }
    }

    protected final void clearFloatingLabel(@NotNull FloatLabelTextField input) {
        Intrinsics.checkNotNullParameter(input, "input");
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
    }

    public final void focusOnCardNumberField(@Nullable View view, @NotNull String prevText) {
        Intrinsics.checkNotNullParameter(prevText, "prevText");
        rm.j jVar = get_binding();
        if (jVar != null) {
            jVar.svCardNumberField.requestFocus();
            if (prevText.length() < 19) {
                jVar.svCardNumberField.getEditText().setText(prevText);
                jVar.svCardNumberField.getEditText().setSelection(prevText.length());
            }
        }
    }

    @NotNull
    protected final Map<String, String> getAnalyticsContextMap() {
        return this.analyticsContextMap;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Nullable
    /* JADX INFO: renamed from: getBinding$dpay_ui_release, reason: from getter */
    public final rm.j get_binding() {
        return this._binding;
    }

    @Nullable
    protected final Boolean getDisplaySecCode() {
        return this.displaySecCode;
    }

    @NotNull
    public final PaymentViewModelFactory getPayViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void hideAppliedTotalLabel$dpay_ui_release() {
        TextView textView;
        rm.j jVar = get_binding();
        if (jVar == null || (textView = jVar.appliedBalanceStatusLabel) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected final void loadStoredValueData(@NotNull List<DisplayCard> cards, @NotNull String imageSrc, @NotNull StoredValueTileView.StoredValueTileViewListener tileViewListener, boolean hideAmountInput) throws NoWhenBranchMatchedException, IOException {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        Intrinsics.checkNotNullParameter(tileViewListener, "tileViewListener");
        rm.j jVar = get_binding();
        if (jVar != null) {
            jVar.svCardDisplayLayout.removeAllViews();
            if (cards.isEmpty()) {
                resetViewAfterDelete();
                return;
            }
            DisplayCard displayCard = null;
            boolean z = false;
            displayCard = null;
            for (DisplayCard displayCard2 : cards) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                StoredValueTileView storedValueTileView = new StoredValueTileView(contextRequireContext, null, hideAmountInput);
                storedValueTileView.setTileViewListener(tileViewListener);
                storedValueTileView.updateView(displayCard2, imageSrc);
                jVar.svCardDisplayLayout.addView(storedValueTileView);
                z = true;
            }
            if (!z) {
                resetViewAfterDelete();
                return;
            }
            if (displayCard2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstInList");
            } else {
                displayCard = displayCard2;
            }
            switchToDisplayMode(displayCard);
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField3;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField4;
        TextView textView;
        TextView textView2;
        Button button;
        TextView textView3;
        CheckBox checkBox;
        rm.j jVar;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField5;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField6;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.j.c(inflater, container, false);
        rm.j jVar2 = get_binding();
        LinearLayout linearLayoutB = jVar2 != null ? jVar2.b() : null;
        setdisplaySVSecCode(this.displaySecCode);
        rm.j jVar3 = get_binding();
        if (jVar3 != null && (shopDisneyContentAwareTextField6 = jVar3.svCardNumberField) != null) {
            shopDisneyContentAwareTextField6.addFilter(new InputFilter.LengthFilter(19));
        }
        Boolean bool = this.displaySVSecCode;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.displaySVSecCode != null && !zBooleanValue && (jVar = get_binding()) != null && (shopDisneyContentAwareTextField5 = jVar.svSecurityCodeField) != null) {
                shopDisneyContentAwareTextField5.setVisibility(8);
            }
        }
        rm.j jVar4 = get_binding();
        if (jVar4 != null && (checkBox = jVar4.storedValueCardSaveToProfile) != null) {
            checkBox.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_to_profile_compact"));
        }
        rm.j jVar5 = get_binding();
        if (jVar5 != null && (textView3 = jVar5.creditSaveCardToProfileHint) != null) {
            textView3.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_save_card_info"));
        }
        rm.j jVar6 = get_binding();
        if (jVar6 != null && (button = jVar6.svSavePaymentCard) != null) {
            button.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_continue_button"));
        }
        rm.j jVar7 = get_binding();
        if (jVar7 != null && (textView2 = jVar7.removeCardButton) != null) {
            textView2.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_card_label"));
        }
        rm.j jVar8 = get_binding();
        if (jVar8 != null && (textView = jVar8.appliedBalanceStatusButton) != null) {
            textView.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_remove_credit_card_label"));
        }
        rm.j jVar9 = get_binding();
        if (jVar9 != null && (shopDisneyContentAwareTextField4 = jVar9.svCardNumberField) != null) {
            shopDisneyContentAwareTextField4.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_num_label"));
        }
        rm.j jVar10 = get_binding();
        if (jVar10 != null && (shopDisneyContentAwareTextField3 = jVar10.svCardNumberField) != null) {
            shopDisneyContentAwareTextField3.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_card_num_error"));
        }
        rm.j jVar11 = get_binding();
        if (jVar11 != null && (shopDisneyContentAwareTextField2 = jVar11.svSecurityCodeField) != null) {
            shopDisneyContentAwareTextField2.setLabel(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cvv_label"));
        }
        rm.j jVar12 = get_binding();
        if (jVar12 != null && (shopDisneyContentAwareTextField = jVar12.svSecurityCodeField) != null) {
            shopDisneyContentAwareTextField.setErrorMessage(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_cvv_error"));
        }
        if (linearLayoutB != null) {
            linearLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.fragments.n5
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return AddEditSVCardCompactFragment.onCreateView$lambda$1(this.a, view, motionEvent);
                }
            });
        }
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        final rm.j jVar = get_binding();
        if (jVar != null) {
            jVar.svCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.o5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return AddEditSVCardCompactFragment.onViewCreated$lambda$0$0(jVar, textView, i, keyEvent);
                }
            });
            jVar.svSecurityCodeField.getEditText().setImeOptions(6);
            jVar.svSecurityCodeField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.p5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return AddEditSVCardCompactFragment.onViewCreated$lambda$0$1(jVar, textView, i, keyEvent);
                }
            });
            jVar.svCardNumberField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.q5
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return AddEditSVCardCompactFragment.onViewCreated$lambda$0$2(this.a, view2, i, keyEvent);
                }
            });
            EditText editText = jVar.svCardNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            EditTextExtensionsKt.afterTextChanged(editText, new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.r5
                public final Object invoke(Object obj) {
                    return AddEditSVCardCompactFragment.onViewCreated$lambda$0$3(this.a, (String) obj);
                }
            });
        }
    }

    protected final void setAnalyticsContextMap(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.analyticsContextMap = map;
    }

    protected final void setDisplaySecCode(@Nullable Boolean bool) {
        this.displaySecCode = bool;
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void showAppliedTotalLabel$dpay_ui_release(@NotNull IssuerNameEnum iss) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(iss, "iss");
        rm.j jVar = get_binding();
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(8);
        }
        rm.j jVar2 = get_binding();
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        String strPaymentCopy = null;
        if (iss == IssuerNameEnum.GC) {
            Context context = textView.getContext();
            if (context != null) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy(context, "payment_full_value_applied_gc");
            }
        } else if (iss == IssuerNameEnum.SV) {
            Context context2 = textView.getContext();
            if (context2 != null) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy(context2, "payment_full_value_applied_sv");
            }
        } else {
            Context context3 = textView.getContext();
            if (context3 != null) {
                strPaymentCopy = PaymentCopyTextKt.paymentCopy(context3, "payment_full_value_applied_gc");
            }
        }
        textView.setText(strPaymentCopy);
        textView.setTextColor(textView.getResources().getColor(com.disney.wdpro.b.payment_dark_label));
        textView.setVisibility(0);
    }

    public final void showRemainingBalanceLabel$dpay_ui_release(@Nullable Double value) {
        TextView textView;
        TextView textView2;
        rm.j jVar = get_binding();
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(8);
        }
        rm.j jVar2 = get_binding();
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        Context context = textView.getContext();
        String strPaymentCopy = context != null ? PaymentCopyTextKt.paymentCopy(context, "payment_partial_value_applied_prefix") : null;
        Context context2 = textView.getContext();
        textView.setText(strPaymentCopy + value + " " + (context2 != null ? PaymentCopyTextKt.paymentCopy(context2, "payment_partial_value_applied_suffix") : null));
        textView.setTextColor(textView.getResources().getColor(com.disney.wdpro.b.payment_dark_label));
        textView.setVisibility(0);
    }

    protected final void clearFloatingLabel(@NotNull ShopDisneyContentAwareTextField input) {
        Intrinsics.checkNotNullParameter(input, "input");
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
    }
}
