package com.disney.wdpro.paymentsui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R$id;
import com.disney.wdpro.R$layout;
import com.disney.wdpro.R$string;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.text.NumberFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaveDvicFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\u00020\u0001:\u0002/0B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,R\u0016\u0010.\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,¨\u00061"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "", "isEdit", "<init>", "(Z)V", "", "inject", "()V", "removeDvicFromOrder", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "removeDvicFromWallet", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "saveDvic", "displayDvic", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "saveDvicListener", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "isEditMode", "Z", "fromLanding", "fromDetails", "Companion", "SaveDvicListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SaveDvicFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private boolean fromDetails;
    private boolean fromLanding;
    private boolean isEditMode;
    private PaymentViewModel paymentViewModel;
    private SaveDvicListener saveDvicListener;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    /* JADX INFO: compiled from: SaveDvicFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$SaveDvicListener;", "", "", "title", "", "updatePaymentHeader", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onSaveCreditCompact", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "navigateToWalletFragmentAndCleanStack", "()V", "navigateBack", "", "compact", "isViewCompact", "(Z)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface SaveDvicListener {
        void isViewCompact(boolean compact);

        void navigateBack();

        void navigateToWalletFragmentAndCleanStack();

        void onSaveCreditCompact(DisplayCard card);

        void updatePaymentHeader(String title);
    }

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

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public SaveDvicFragment(boolean z) {
        this.isEditMode = z;
    }

    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: compiled from: SaveDvicFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ+\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$Companion;", "", "<init>", "()V", "", "isEdit", "isFromLanding", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "newInstance", "(ZZ)Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "isFromDetails", "(ZZZ)Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SaveDvicFragment newInstance(boolean isEdit, boolean isFromLanding) {
            SaveDvicFragment saveDvicFragment = new SaveDvicFragment(isEdit);
            saveDvicFragment.fromLanding = isFromLanding;
            return saveDvicFragment;
        }

        public final SaveDvicFragment newInstance(boolean isEdit, boolean isFromLanding, boolean isFromDetails) {
            SaveDvicFragment saveDvicFragment = new SaveDvicFragment(isEdit);
            saveDvicFragment.fromLanding = isFromLanding;
            saveDvicFragment.fromDetails = isFromDetails;
            return saveDvicFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return getLayoutInflater().inflate(R$layout.fragment_save_dvic, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        inject();
        Object parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof SaveDvicListener)) {
                throw new RuntimeException("Parent fragment must implement " + SaveDvicListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof SaveDvicListener) {
            Object objRequireActivity = requireActivity();
            if (objRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener");
            }
            parentFragment = (SaveDvicListener) objRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + SaveDvicListener.class.getSimpleName());
        }
        SaveDvicListener saveDvicListener = (SaveDvicListener) parentFragment;
        this.saveDvicListener = saveDvicListener;
        String string = getString(R$string.payment_save_dvic_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payment_save_dvic_header)");
        saveDvicListener.updatePaymentHeader(string);
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        SaveDvicListener saveDvicListener2 = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        paymentViewModel.getOnRemoveWalletCardProcessed().observe(getViewLifecycleOwner(), new EventObserver(new Function1<Unit, Unit>() { // from class: com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.onActivityCreated.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                invoke2(unit);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Unit it) {
                Intrinsics.checkNotNullParameter(it, "it");
                SaveDvicListener saveDvicListener3 = null;
                if (SaveDvicFragment.this.fromLanding) {
                    SaveDvicListener saveDvicListener4 = SaveDvicFragment.this.saveDvicListener;
                    if (saveDvicListener4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                    } else {
                        saveDvicListener3 = saveDvicListener4;
                    }
                    saveDvicListener3.navigateToWalletFragmentAndCleanStack();
                    return;
                }
                SaveDvicListener saveDvicListener5 = SaveDvicFragment.this.saveDvicListener;
                if (saveDvicListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                } else {
                    saveDvicListener3 = saveDvicListener5;
                }
                saveDvicListener3.navigateBack();
            }
        }));
        final View view = getView();
        if (view != null) {
            PaymentViewModel paymentViewModel2 = this.paymentViewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.getDvicCard().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.SaveDvicFragment$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    SaveDvicFragment.onActivityCreated$lambda$3$lambda$0(this.f$0, (DisplayCard) obj);
                }
            });
            ((CheckBox) view.findViewById(R$id.dvicSaveCardToProfile)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.SaveDvicFragment$$ExternalSyntheticLambda1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    SaveDvicFragment.onActivityCreated$lambda$3$lambda$1(view, this, compoundButton, z);
                }
            });
            ((Button) view.findViewById(R$id.dvicSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.SaveDvicFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SaveDvicFragment.onActivityCreated$lambda$3$lambda$2(this.f$0, view2);
                }
            });
        }
        SaveDvicListener saveDvicListener3 = this.saveDvicListener;
        if (saveDvicListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
        } else {
            saveDvicListener2 = saveDvicListener3;
        }
        saveDvicListener2.isViewCompact(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$3$lambda$0(SaveDvicFragment this$0, DisplayCard it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        this$0.displayDvic(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$3$lambda$1(View this_view, SaveDvicFragment this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_view, "$this_view");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (((CheckBox) this_view.findViewById(R$id.dvicSaveCardToProfile)).getVisibility() == 0) {
            PaymentViewModel paymentViewModel = this$0.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            DisplayCard value = paymentViewModel.getDvicCard().getValue();
            CardDetails details = value != null ? value.getDetails() : null;
            if (details == null) {
                return;
            }
            details.setSaveToProfile(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$3$lambda$2(SaveDvicFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveDvic();
    }

    private final void inject() {
        FragmentUtilsKt.getPaymentsComponent(this).inject(this);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(PaymentViewModel.class);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    private final void removeDvicFromOrder() {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        SaveDvicListener saveDvicListener = null;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        paymentViewModel.removeCreditCards();
        SaveDvicListener saveDvicListener2 = this.saveDvicListener;
        if (saveDvicListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
        } else {
            saveDvicListener = saveDvicListener2;
        }
        saveDvicListener.navigateBack();
    }

    private final void removeDvicFromWallet(DisplayCard card) {
        PaymentViewModel paymentViewModel = this.paymentViewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel = null;
        }
        String cardToken = card.getDetails().getCardToken();
        Intrinsics.checkNotNullExpressionValue(cardToken, "card.details.cardToken");
        paymentViewModel.processRemoveWalletCard(cardToken);
    }

    private final void saveDvic() {
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2 = this.paymentViewModel;
        SaveDvicListener saveDvicListener = null;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            paymentViewModel2 = null;
        }
        DisplayCard value = paymentViewModel2.getDvicCard().getValue();
        if (value != null) {
            CardHelperKt.applyFlagsForProcessing(value);
            if (this.isEditMode && !this.fromLanding) {
                if (value.getDetails().isSaveToProfile()) {
                    PaymentViewModel paymentViewModel3 = this.paymentViewModel;
                    if (paymentViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        paymentViewModel3 = null;
                    }
                    paymentViewModel3.addWalletCreditCard(value);
                }
                PaymentViewModel paymentViewModel4 = this.paymentViewModel;
                if (paymentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel = null;
                } else {
                    paymentViewModel = paymentViewModel4;
                }
                PaymentViewModel.addCreditCard$default(paymentViewModel, value, false, false, 6, null);
                SaveDvicListener saveDvicListener2 = this.saveDvicListener;
                if (saveDvicListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                } else {
                    saveDvicListener = saveDvicListener2;
                }
                saveDvicListener.navigateBack();
                return;
            }
            if (value.getDetails().isSaveToProfile()) {
                PaymentViewModel paymentViewModel5 = this.paymentViewModel;
                if (paymentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    paymentViewModel5 = null;
                }
                paymentViewModel5.addWalletCreditCard(value);
                SaveDvicListener saveDvicListener3 = this.saveDvicListener;
                if (saveDvicListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                } else {
                    saveDvicListener = saveDvicListener3;
                }
                saveDvicListener.navigateToWalletFragmentAndCleanStack();
                return;
            }
            PaymentViewModel paymentViewModel6 = this.paymentViewModel;
            if (paymentViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel6 = null;
            }
            paymentViewModel6.removeCreditCards();
            SaveDvicListener saveDvicListener4 = this.saveDvicListener;
            if (saveDvicListener4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                saveDvicListener4 = null;
            }
            saveDvicListener4.onSaveCreditCompact(null);
        }
    }

    private final void displayDvic(final DisplayCard card) {
        Unit unit;
        View view = getView();
        if (view != null) {
            TextView textView = (TextView) _$_findCachedViewById(R$id.dvicApprovalText);
            textView.setText(((Object) textView.getText()) + SafeJsonPrimitive.NULL_CHAR + NumberFormat.getCurrencyInstance(Locale.US).format(card.getCreditLimit()));
            ((TextView) _$_findCachedViewById(R$id.dvicTokenTxtView)).setText(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(view, card));
            ((TextView) _$_findCachedViewById(R$id.dvicTokenTxtView)).setContentDescription(CardHelperKt.getCreditCardTokenizedNumberWithExpirationDateContentDescription(view, card));
            ((TextView) _$_findCachedViewById(R$id.dvicCardHolderNmTxtView)).setText(card.getDetails().getCardholderName());
            String cardArtName = card.getCardArtName();
            if (cardArtName != null) {
                AppCompatImageView dvicCardImageHolder = (AppCompatImageView) _$_findCachedViewById(R$id.dvicCardImageHolder);
                Intrinsics.checkNotNullExpressionValue(dvicCardImageHolder, "dvicCardImageHolder");
                String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                if (creditCardImageUrlForDvicCard == null) {
                    creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                }
                ImageDownloaderUtilKt.getIcon(dvicCardImageHolder, creditCardImageUrlForDvicCard);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                AppCompatImageView dvicCardImageHolder2 = (AppCompatImageView) _$_findCachedViewById(R$id.dvicCardImageHolder);
                Intrinsics.checkNotNullExpressionValue(dvicCardImageHolder2, "dvicCardImageHolder");
                ImageDownloaderUtilKt.getIcon(dvicCardImageHolder2, CardHelperKt.getCreditCardImageUrlForSavedCard(card));
            }
            ((AppCompatImageView) _$_findCachedViewById(R$id.dvicCardImageHolder)).setContentDescription(getResources().getString(R$string.payment_save_dvic_header_content));
            if (this.isEditMode) {
                if (!this.fromLanding) {
                    if ((card.getDetails().isSaveToProfile() || card.getIsCardOnFile()) && !this.fromDetails) {
                        TextView textView2 = (TextView) _$_findCachedViewById(R$id.removeDvicButton);
                        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.SaveDvicFragment$$ExternalSyntheticLambda3
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                SaveDvicFragment.displayDvic$lambda$12$lambda$9$lambda$8(this.f$0, card, view2);
                            }
                        });
                        textView2.setText(textView2.getResources().getString(R$string.payment_remove_card_from_wallet_label));
                    } else {
                        TextView textView3 = (TextView) _$_findCachedViewById(R$id.removeDvicButton);
                        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.SaveDvicFragment$$ExternalSyntheticLambda4
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                SaveDvicFragment.displayDvic$lambda$12$lambda$11$lambda$10(this.f$0, view2);
                            }
                        });
                        textView3.setText(textView3.getResources().getString(R$string.payment_remove_card_label));
                    }
                    ((TextView) _$_findCachedViewById(R$id.removeDvicButton)).setVisibility(0);
                }
                ((CheckBox) _$_findCachedViewById(R$id.dvicSaveCardToProfile)).setVisibility(8);
                return;
            }
            ((CheckBox) _$_findCachedViewById(R$id.dvicSaveCardToProfile)).setVisibility(0);
            ((TextView) _$_findCachedViewById(R$id.removeDvicButton)).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayDvic$lambda$12$lambda$9$lambda$8(SaveDvicFragment this$0, DisplayCard card, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(card, "$card");
        this$0.removeDvicFromWallet(card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayDvic$lambda$12$lambda$11$lambda$10(SaveDvicFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.removeDvicFromOrder();
    }
}
