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
import androidx.lifecycle.u1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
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
import r30.DisplayCard;
import t30.f0;
import t30.w;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0001YB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J7\u0010(\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\"2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\u0002H\u0004¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0000¢\u0006\u0004\b*\u0010\u0010J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0000¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0004¢\u0006\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010A\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010DR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\u0005R.\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060H8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0016\u0010Q\u001a\u0004\u0018\u0001078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/i;", "Lcom/disney/wdpro/commons/f;", "", "displaySecCode", "<init>", "(Ljava/lang/Boolean;)V", "", "pan", "", "K2", "(Ljava/lang/String;)V", "Lr30/b;", "card", "L2", "(Lr30/b;)V", "G2", "()V", "displaySVSecCode", "H2", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "cards", "imageSrc", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;", "tileViewListener", "hideAmountInput", "A2", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;Z)V", "z2", "Lg30/b;", "iss", "I2", "(Lg30/b;)V", "", "value", "J2", "(Ljava/lang/Double;)V", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyContentAwareTextField;", "input", "u2", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyContentAwareTextField;)V", "Lnp/j;", "_binding", "Lnp/j;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "keyDel", "Z", "removingSpace", "Ljava/lang/Boolean;", "x2", "()Ljava/lang/Boolean;", "setDisplaySecCode", "", "analyticsContextMap", "Ljava/util/Map;", "v2", "()Ljava/util/Map;", "setAnalyticsContextMap", "(Ljava/util/Map;)V", "w2", "()Lnp/j;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "y2", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddEditSVCardCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditSVCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1869#2,2:290\n1#3:292\n*S KotlinDebug\n*F\n+ 1 AddEditSVCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment\n*L\n146#1:290,2\n*E\n"})
public abstract class i extends com.disney.wdpro.commons.f {
    private np.j _binding;
    private Boolean displaySecCode;
    private boolean keyDel;
    private boolean removingSpace;

    @Inject
    public u1.c viewModelFactory;
    private Boolean displaySVSecCode = Boolean.FALSE;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/i$a;", "", "<init>", "(Ljava/lang/String;I)V", "EDIT_FROM_WALLET", "EDIT_FROM_PAYMENT_DETAILS", "ADD_NEW_CARD_TO_ORDER", "ADD_SAVED_CARD_TO_ORDER", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public enum a {
        EDIT_FROM_WALLET,
        EDIT_FROM_PAYMENT_DETAILS,
        ADD_NEW_CARD_TO_ORDER,
        ADD_SAVED_CARD_TO_ORDER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    public i(Boolean bool) {
        this.displaySecCode = bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B2(i iVar, View view, MotionEvent motionEvent) {
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField3;
        if (motionEvent.getAction() != 0) {
            return true;
        }
        Rect rect = new Rect();
        np.j jVar = iVar.get_binding();
        if (jVar != null && (shopDisneyContentAwareTextField3 = jVar.svCardNumberField) != null) {
            shopDisneyContentAwareTextField3.getGlobalVisibleRect(rect);
        }
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        np.j jVar2 = iVar.get_binding();
        if (jVar2 != null && (shopDisneyContentAwareTextField2 = jVar2.svCardNumberField) != null) {
            shopDisneyContentAwareTextField2.clearFocus();
        }
        np.j jVar3 = iVar.get_binding();
        if (jVar3 != null && (shopDisneyContentAwareTextField = jVar3.svSecurityCodeField) != null) {
            shopDisneyContentAwareTextField.clearFocus();
        }
        Object systemService = iVar.requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C2(np.j jVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        jVar.svCardNumberField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D2(np.j jVar, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 5 && i != 6) {
            return false;
        }
        jVar.svSecurityCodeField.clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E2(i iVar, View view, int i, KeyEvent keyEvent) {
        iVar.keyDel = i == 67;
        iVar.removingSpace = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F2(i iVar, String str) {
        Intrinsics.checkNotNullParameter(str, "pan");
        iVar.K2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void G2() throws NoWhenBranchMatchedException {
        np.j jVar = get_binding();
        if (jVar != null) {
            Button button = jVar.svSavePaymentCard;
            if (button != null) {
                t30.q.a(button, false);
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

    private final void H2(Boolean displaySVSecCode) {
        this.displaySVSecCode = displaySVSecCode;
    }

    private final void K2(String pan) {
        np.j jVar = get_binding();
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
                String strD = t30.e.INSTANCE.d(pan);
                jVar.svCardNumberField.getEditText().setText(strD);
                jVar.svCardNumberField.getEditText().setSelection(strD.length());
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

    private final void L2(DisplayCard card) {
        np.j jVar = get_binding();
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
            if (card.getIssuer() == g30.b.GC && card.getIsLocked()) {
                jVar.svSavePaymentCard.setEnabled(false);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected final void A2(List<DisplayCard> cards, String imageSrc, StoredValueTileView.a tileViewListener, boolean hideAmountInput) throws NoWhenBranchMatchedException, IOException {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        Intrinsics.checkNotNullParameter(tileViewListener, "tileViewListener");
        np.j jVar = get_binding();
        if (jVar != null) {
            jVar.svCardDisplayLayout.removeAllViews();
            if (cards.isEmpty()) {
                G2();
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
                storedValueTileView.e(displayCard2, imageSrc);
                jVar.svCardDisplayLayout.addView(storedValueTileView);
                z = true;
            }
            if (!z) {
                G2();
                return;
            }
            if (displayCard2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstInList");
            } else {
                displayCard = displayCard2;
            }
            L2(displayCard);
        }
    }

    public final void I2(g30.b iss) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(iss, "iss");
        np.j jVar = get_binding();
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(8);
        }
        np.j jVar2 = get_binding();
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        String strD = null;
        if (iss == g30.b.GC) {
            Context context = textView.getContext();
            if (context != null) {
                strD = f0.d(context, "payment_full_value_applied_gc");
            }
        } else if (iss == g30.b.SV) {
            Context context2 = textView.getContext();
            if (context2 != null) {
                strD = f0.d(context2, "payment_full_value_applied_sv");
            }
        } else {
            Context context3 = textView.getContext();
            if (context3 != null) {
                strD = f0.d(context3, "payment_full_value_applied_gc");
            }
        }
        textView.setText(strD);
        textView.setTextColor(textView.getResources().getColor(pm.b.payment_dark_label));
        textView.setVisibility(0);
    }

    public final void J2(Double value) {
        TextView textView;
        TextView textView2;
        np.j jVar = get_binding();
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(8);
        }
        np.j jVar2 = get_binding();
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        Context context = textView.getContext();
        String strD = context != null ? f0.d(context, "payment_partial_value_applied_prefix") : null;
        Context context2 = textView.getContext();
        textView.setText(strD + value + " " + (context2 != null ? f0.d(context2, "payment_partial_value_applied_suffix") : null));
        textView.setTextColor(textView.getResources().getColor(pm.b.payment_dark_label));
        textView.setVisibility(0);
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField3;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField4;
        TextView textView;
        TextView textView2;
        Button button;
        TextView textView3;
        CheckBox checkBox;
        np.j jVar;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField5;
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField6;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.j.c(inflater, container, false);
        np.j jVar2 = get_binding();
        LinearLayout linearLayoutB = jVar2 != null ? jVar2.b() : null;
        H2(this.displaySecCode);
        np.j jVar3 = get_binding();
        if (jVar3 != null && (shopDisneyContentAwareTextField6 = jVar3.svCardNumberField) != null) {
            shopDisneyContentAwareTextField6.h(new InputFilter.LengthFilter(19));
        }
        Boolean bool = this.displaySVSecCode;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.displaySVSecCode != null && !zBooleanValue && (jVar = get_binding()) != null && (shopDisneyContentAwareTextField5 = jVar.svSecurityCodeField) != null) {
                shopDisneyContentAwareTextField5.setVisibility(8);
            }
        }
        np.j jVar4 = get_binding();
        if (jVar4 != null && (checkBox = jVar4.storedValueCardSaveToProfile) != null) {
            checkBox.setText(f0.f(this, "payment_save_to_profile_compact"));
        }
        np.j jVar5 = get_binding();
        if (jVar5 != null && (textView3 = jVar5.creditSaveCardToProfileHint) != null) {
            textView3.setText(f0.f(this, "payment_save_card_info"));
        }
        np.j jVar6 = get_binding();
        if (jVar6 != null && (button = jVar6.svSavePaymentCard) != null) {
            button.setText(f0.f(this, "payment_continue_button"));
        }
        np.j jVar7 = get_binding();
        if (jVar7 != null && (textView2 = jVar7.removeCardButton) != null) {
            textView2.setText(f0.f(this, "payment_remove_card_label"));
        }
        np.j jVar8 = get_binding();
        if (jVar8 != null && (textView = jVar8.appliedBalanceStatusButton) != null) {
            textView.setText(f0.f(this, "payment_remove_credit_card_label"));
        }
        np.j jVar9 = get_binding();
        if (jVar9 != null && (shopDisneyContentAwareTextField4 = jVar9.svCardNumberField) != null) {
            shopDisneyContentAwareTextField4.setLabel(f0.f(this, "payment_card_num_label"));
        }
        np.j jVar10 = get_binding();
        if (jVar10 != null && (shopDisneyContentAwareTextField3 = jVar10.svCardNumberField) != null) {
            shopDisneyContentAwareTextField3.setErrorMessage(f0.f(this, "payment_card_num_error"));
        }
        np.j jVar11 = get_binding();
        if (jVar11 != null && (shopDisneyContentAwareTextField2 = jVar11.svSecurityCodeField) != null) {
            shopDisneyContentAwareTextField2.setLabel(f0.f(this, "payment_cvv_label"));
        }
        np.j jVar12 = get_binding();
        if (jVar12 != null && (shopDisneyContentAwareTextField = jVar12.svSecurityCodeField) != null) {
            shopDisneyContentAwareTextField.setErrorMessage(f0.f(this, "payment_cvv_error"));
        }
        if (linearLayoutB != null) {
            linearLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: p30.n5
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return com.disney.wdpro.paymentsui.fragments.i.B2(this.a, view, motionEvent);
                }
            });
        }
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        final np.j jVar = get_binding();
        if (jVar != null) {
            jVar.svCardNumberField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.o5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.i.C2(jVar, textView, i, keyEvent);
                }
            });
            jVar.svSecurityCodeField.getEditText().setImeOptions(6);
            jVar.svSecurityCodeField.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p30.p5
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.i.D2(jVar, textView, i, keyEvent);
                }
            });
            jVar.svCardNumberField.getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: p30.q5
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return com.disney.wdpro.paymentsui.fragments.i.E2(this.a, view2, i, keyEvent);
                }
            });
            EditText editText = jVar.svCardNumberField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            w.a(editText, new Function1() { // from class: p30.r5
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.i.F2(this.a, (String) obj);
                }
            });
        }
    }

    protected final void u2(ShopDisneyContentAwareTextField input) {
        Intrinsics.checkNotNullParameter(input, "input");
        boolean zB = input.B();
        input.setEmptyAllowed(true);
        input.r();
        input.u();
        input.setEmptyAllowed(zB);
    }

    protected final Map<String, String> v2() {
        return this.analyticsContextMap;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public final np.j get_binding() {
        return this._binding;
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    protected final Boolean getDisplaySecCode() {
        return this.displaySecCode;
    }

    public final v30.d y2() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public final void z2() {
        TextView textView;
        np.j jVar = get_binding();
        if (jVar == null || (textView = jVar.appliedBalanceStatusLabel) == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
