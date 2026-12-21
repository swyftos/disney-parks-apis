package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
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
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DpayButtonExtensionsKt;
import com.disney.wdpro.paymentsui.utils.EditTextExtensionsKt;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AddEditSVCardCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b!\u0010\"J7\u0010)\u001a\u00020\b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0#2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020\u0002H\u0004¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b-\u0010.R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010@R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010\u0005R.\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060D8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "", "displaySecCode", "<init>", "(Ljava/lang/Boolean;)V", "", "pan", "", "svCardTextWatcher", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "Landroid/view/View;", "view", "switchToDisplayMode", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Landroid/view/View;)V", "resetViewAfterDelete", "(Landroid/view/View;)V", "displaySVSecCode", "setdisplaySVSecCode", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "cards", "imageSrc", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;", "tileViewListener", "hideAmountInput", "loadStoredValueData", "(Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$StoredValueTileViewListener;Z)V", "Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyContentAwareTextField;", "input", "clearFloatingLabel", "(Lcom/disney/wdpro/paymentsui/view/input/ShopDisneyContentAwareTextField;Landroid/view/View;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "keyDel", "Z", "removingSpace", "Ljava/lang/Boolean;", "getDisplaySecCode", "()Ljava/lang/Boolean;", "setDisplaySecCode", "", "analyticsContextMap", "Ljava/util/Map;", "getAnalyticsContextMap", "()Ljava/util/Map;", "setAnalyticsContextMap", "(Ljava/util/Map;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class AddEditSVCardCompactFragment extends BaseFragment {
    private Boolean displaySecCode;
    private boolean keyDel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private boolean removingSpace;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Boolean displaySVSecCode = Boolean.FALSE;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public AddEditSVCardCompactFragment(Boolean bool) {
        this.displaySecCode = bool;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModelFactory getPayViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final ViewModelProvider.Factory getViewModelFactory() throws UninitializedPropertyAccessException {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    protected final Boolean getDisplaySecCode() {
        return this.displaySecCode;
    }

    protected final Map<String, String> getAnalyticsContextMap() {
        return this.analyticsContextMap;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = inflater.inflate(R.layout.fragment_add_edit_sv_compact_card, container, false);
        setdisplaySVSecCode(this.displaySecCode);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).addFilter(new InputFilter.LengthFilter(19));
        Boolean bool = this.displaySVSecCode;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.displaySVSecCode != null && !zBooleanValue) {
                ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setVisibility(8);
            }
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return AddEditSVCardCompactFragment.onCreateView$lambda$1(this.f$0, view2, motionEvent);
            }
        });
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$1(AddEditSVCardCompactFragment this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 0) {
            return true;
        }
        Rect rect = new Rect();
        ((ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.svCardNumberField)).getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        ((ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.svCardNumberField)).clearFocus();
        ((ShopDisneyContentAwareTextField) this$0._$_findCachedViewById(R.id.svSecurityCodeField)).clearFocus();
        Object systemService = this$0.requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        return true;
    }

    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment$$ExternalSyntheticLambda1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AddEditSVCardCompactFragment.onViewCreated$lambda$2(view, textView, i, keyEvent);
            }
        });
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return AddEditSVCardCompactFragment.onViewCreated$lambda$3(view, textView, i, keyEvent);
            }
        });
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText().setOnKeyListener(new View.OnKeyListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return AddEditSVCardCompactFragment.onViewCreated$lambda$4(this.f$0, view2, i, keyEvent);
            }
        });
        EditText editText = ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "view.svCardNumberField.editText");
        EditTextExtensionsKt.afterTextChanged(editText, new Function1<String, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment.onViewCreated.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String pan) {
                Intrinsics.checkNotNullParameter(pan, "pan");
                AddEditSVCardCompactFragment.this.svCardTextWatcher(pan);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$2(View view, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "$view");
        if (i != 5 && i != 6) {
            return false;
        }
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$3(View view, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(view, "$view");
        if (i != 5 && i != 6) {
            return false;
        }
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).clearFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$4(AddEditSVCardCompactFragment this$0, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.keyDel = i == 67;
        this$0.removingSpace = false;
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static /* synthetic */ void loadStoredValueData$default(AddEditSVCardCompactFragment addEditSVCardCompactFragment, List list, String str, StoredValueTileView.StoredValueTileViewListener storedValueTileViewListener, boolean z, int i, Object obj) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadStoredValueData");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        addEditSVCardCompactFragment.loadStoredValueData(list, str, storedValueTileViewListener, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    protected final void loadStoredValueData(List<DisplayCard> cards, String imageSrc, StoredValueTileView.StoredValueTileViewListener tileViewListener, boolean hideAmountInput) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        Intrinsics.checkNotNullParameter(tileViewListener, "tileViewListener");
        View view = getView();
        if (view != null) {
            ((LinearLayout) view.findViewById(R.id.svCardDisplayLayout)).removeAllViews();
            if (cards.isEmpty()) {
                resetViewAfterDelete(view);
                return;
            }
            DisplayCard displayCard = null;
            boolean z = false;
            displayCard = null;
            for (DisplayCard displayCard2 : cards) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                StoredValueTileView storedValueTileView = new StoredValueTileView(contextRequireContext, null, hideAmountInput);
                storedValueTileView.setTileViewListener(tileViewListener);
                storedValueTileView.updateView(displayCard2, imageSrc);
                ((LinearLayout) view.findViewById(R.id.svCardDisplayLayout)).addView(storedValueTileView);
                z = true;
            }
            if (!z) {
                resetViewAfterDelete(view);
                return;
            }
            if (displayCard2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstInList");
            } else {
                displayCard = displayCard2;
            }
            switchToDisplayMode(displayCard, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void svCardTextWatcher(String pan) {
        if (!this.keyDel) {
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 4 || pan.length() == 9 || pan.length() == 14)) {
                String str = pan + ' ';
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(str);
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(str.length());
                return;
            }
            if (!StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) && (pan.length() == 5 || pan.length() == 10 || pan.length() == 15)) {
                StringBuilder sb = new StringBuilder();
                String strSubstring = pan.substring(0, pan.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append(' ');
                String strSubstring2 = pan.substring(pan.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring2);
                String string = sb.toString();
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(string);
                ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(string.length());
                return;
            }
            if (pan.length() != 16 || StringsKt.contains$default(pan, " ", false, 2, (Object) null)) {
                return;
            }
            String strAddSpacesToNumber = CardValidator.INSTANCE.addSpacesToNumber(pan);
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(strAddSpacesToNumber);
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(strAddSpacesToNumber.length());
            return;
        }
        if (this.removingSpace) {
            return;
        }
        this.removingSpace = true;
        this.keyDel = false;
        if (StringsKt.endsWith$default(pan, " ", false, 2, (Object) null) || pan.length() == 5 || pan.length() == 10 || pan.length() == 15) {
            String strSubstring3 = pan.substring(0, pan.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setText(strSubstring3);
            ((ShopDisneyContentAwareTextField) _$_findCachedViewById(R.id.svCardNumberField)).getEditText().setSelection(strSubstring3.length());
        }
    }

    private final void switchToDisplayMode(DisplayCard card, View view) {
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = (ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField);
        if (shopDisneyContentAwareTextField != null) {
            shopDisneyContentAwareTextField.setVisibility(8);
        }
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = (ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField);
        if (shopDisneyContentAwareTextField2 != null) {
            shopDisneyContentAwareTextField2.setVisibility(8);
        }
        ((LinearLayout) view.findViewById(R.id.svCardInputLayout)).setVisibility(8);
        if (card.getIssuer() == IssuerNameEnum.GC && card.getIsLocked()) {
            ((Button) view.findViewById(R.id.svSavePaymentCard)).setEnabled(false);
        }
    }

    protected final void clearFloatingLabel(ShopDisneyContentAwareTextField input, View view) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zIsEmptyAllowed = input.isEmptyAllowed();
        input.setEmptyAllowed(true);
        input.clearWithoutAnnouncingAccessibilityError();
        input.displayValidationStatus();
        input.setEmptyAllowed(zIsEmptyAllowed);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void resetViewAfterDelete(View view) throws NoWhenBranchMatchedException {
        Button button = (Button) _$_findCachedViewById(R.id.svSavePaymentCard);
        if (button != null) {
            DpayButtonExtensionsKt.setEnablePaymentButton(button, false);
        }
        ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svCardNumberField)).setVisibility(0);
        ((LinearLayout) view.findViewById(R.id.svCardInputLayout)).setVisibility(0);
        Boolean bool = this.displaySVSecCode;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.displaySVSecCode == null || zBooleanValue) {
                return;
            }
            ((ShopDisneyContentAwareTextField) view.findViewById(R.id.svSecurityCodeField)).setVisibility(8);
        }
    }

    private final void setdisplaySVSecCode(Boolean displaySVSecCode) {
        this.displaySVSecCode = displaySVSecCode;
    }
}
