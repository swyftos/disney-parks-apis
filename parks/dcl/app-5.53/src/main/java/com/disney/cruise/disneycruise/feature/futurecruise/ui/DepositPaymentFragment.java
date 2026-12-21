package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.fragments.RefreshableFragment;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.onboard.content.data.model.DepositPayment;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseSection;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetActivity;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentAlertSectionItem;
import com.go.disney.disneycruise.widget.adapter.delegate.model.DepositPaymentHeaderSectionItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: DepositPaymentFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\"\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0012\u0010%\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\b\u0010&\u001a\u00020\u000eH\u0014J\b\u0010'\u001a\u00020\u000eH\u0016J\u0010\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020$H\u0016J\b\u0010*\u001a\u00020\u000eH\u0016J\b\u0010+\u001a\u00020\u000eH\u0016J\u0012\u0010,\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020!H\u0016J\u0010\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020$H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentFragment;", "Lcom/disney/cruise/disneycruise/fragments/RefreshableFragment;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter$OnInteractionListener;", "<init>", "()V", "adapter", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter;", "getAdapter", "()Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "bookingFlowViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroyView", "onAttach", "context", "Landroid/content/Context;", "onDepositPaymentDataChanged", "Landroidx/lifecycle/Observer;", "Lcom/go/disney/disneycruise/onboard/content/data/model/DepositPayment;", "onDepositPaymentCtaChanged", "", "showConfirmationDialog", Constants.BRAZE_WEBVIEW_URL_EXTRA, "", "requestTermsOnBrowser", "trackState", "onDepositPaymentCtaClicked", "onDepositPaymentPinFieldChange", "pin", "onDepositPaymentPinLinkClicked", "onDepositPaymentMethodLinkClicked", "onTermsLinkChecked", "onTermsCheckChanged", "checked", "onDepositPaymentZipChanged", "zip", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDepositPaymentFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepositPaymentFragment.kt\ncom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n295#2,2:159\n295#2,2:161\n*S KotlinDebug\n*F\n+ 1 DepositPaymentFragment.kt\ncom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentFragment\n*L\n75#1:159,2\n81#1:161,2\n*E\n"})
public final class DepositPaymentFragment extends RefreshableFragment implements DepositPaymentAdapter.OnInteractionListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BookingFlowViewModel bookingFlowViewModel;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentFragment$$ExternalSyntheticLambda2
        public final Object invoke() {
            return DepositPaymentFragment.adapter_delegate$lambda$0(this.f$0);
        }
    });
    private final Observer<DepositPayment> onDepositPaymentDataChanged = new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentFragment$$ExternalSyntheticLambda3
        public final void onChanged(Object obj) {
            DepositPaymentFragment.onDepositPaymentDataChanged$lambda$3(this.f$0, (DepositPayment) obj);
        }
    };
    private final Observer<Boolean> onDepositPaymentCtaChanged = new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentFragment$$ExternalSyntheticLambda4
        public final void onChanged(Object obj) {
            DepositPaymentFragment.onDepositPaymentCtaChanged$lambda$4(this.f$0, ((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final DepositPaymentAdapter adapter_delegate$lambda$0(DepositPaymentFragment depositPaymentFragment) {
        return new DepositPaymentAdapter(depositPaymentFragment);
    }

    private final DepositPaymentAdapter getAdapter() {
        return (DepositPaymentAdapter) this.adapter.getValue();
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PlaceholderBookingFlowActivity placeholderBookingFlowActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(placeholderBookingFlowActivityRequireActivity, "null cannot be cast to non-null type com.disney.cruise.disneycruise.feature.futurecruise.ui.PlaceholderBookingFlowActivity");
        this.bookingFlowViewModel = (BookingFlowViewModel) ViewModelProviders.of(requireActivity(), placeholderBookingFlowActivityRequireActivity.getBookingFlowViewModelFactory()).get(BookingFlowViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LifecycleRegistry lifecycle = getLifecycle();
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        return inflater.inflate(R$layout.fragment_deposit_payment_screen, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleRegistry lifecycle = getLifecycle();
        BookingFlowViewModel bookingFlowViewModel = null;
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
        super/*com.go.disney.disneycruise.app.DclFragment*/.onViewCreated(view, savedInstanceState);
        DclStackActivityType dclStackActivityType = ((DclFragment) this).stackListener;
        String string = getString(R$string.new_future_cruise_next_cruise);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dclStackActivityType.updateTitle(string);
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.deposit_payment_rv);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(getAdapter());
        BookingFlowViewModel bookingFlowViewModel2 = this.bookingFlowViewModel;
        if (bookingFlowViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel2 = null;
        }
        bookingFlowViewModel2.getDepositPaymentInfo().observe(this, this.onDepositPaymentDataChanged);
        BookingFlowViewModel bookingFlowViewModel3 = this.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel = bookingFlowViewModel3;
        }
        bookingFlowViewModel.getDepositPaymentCtaEnabled().observe(this, this.onDepositPaymentCtaChanged);
    }

    public void onDestroyView() {
        super/*com.go.disney.disneycruise.app.DclFragment*/.onDestroyView();
        LifecycleRegistry lifecycle = getLifecycle();
        LifecycleRegistry lifecycleRegistry = lifecycle instanceof LifecycleRegistry ? lifecycle : null;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*com.go.disney.disneycruise.app.DclFragment*/.onAttach(context);
        if (context instanceof DclStackActivityType) {
            return;
        }
        throw new RuntimeException(context + " Stack fragments need to implement DclStackActivityType");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    public static final void onDepositPaymentDataChanged$lambda$3(DepositPaymentFragment depositPaymentFragment, DepositPayment depositPayment) {
        Object value;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(depositPayment, "depositPayment");
        List sections = depositPayment.getSections();
        Object value2 = null;
        if (sections != null) {
            Iterator it = sections.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!Intrinsics.areEqual(((FutureCruiseSection) next2).getCode(), "0000009"));
            FutureCruiseSection futureCruiseSection = (FutureCruiseSection) next2;
            if (futureCruiseSection != null) {
                value = futureCruiseSection.getValue();
            } else {
                value = null;
            }
        } else {
            value = null;
        }
        DepositPaymentAlertSectionItem depositPaymentAlertSectionItem = (DepositPaymentAlertSectionItem) value;
        if (depositPaymentAlertSectionItem != null) {
            BookingFlowViewModel bookingFlowViewModel = depositPaymentFragment.bookingFlowViewModel;
            if (bookingFlowViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
                bookingFlowViewModel = null;
            }
            depositPaymentAlertSectionItem.setShowTitle(!bookingFlowViewModel.getIsSameTravelAgent());
        }
        List sections2 = depositPayment.getSections();
        if (sections2 != null) {
            Iterator it2 = sections2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((FutureCruiseSection) next).getCode(), "0000020"));
            FutureCruiseSection futureCruiseSection2 = (FutureCruiseSection) next;
            if (futureCruiseSection2 != null) {
                value2 = futureCruiseSection2.getValue();
            }
        }
        DepositPaymentHeaderSectionItem depositPaymentHeaderSectionItem = (DepositPaymentHeaderSectionItem) value2;
        if (depositPaymentHeaderSectionItem != null) {
            DclStackActivityType dclStackActivityType = ((DclFragment) depositPaymentFragment).stackListener;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s, %s", Arrays.copyOf(new Object[]{depositPaymentFragment.getString(R$string.new_future_cruise_next_cruise), depositPaymentHeaderSectionItem.getCurrentStep()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dclStackActivityType.setTitleAccessibility(str);
        }
        DepositPaymentAdapter adapter = depositPaymentFragment.getAdapter();
        List<FutureCruiseSection> sections3 = depositPayment.getSections();
        if (sections3 == null) {
            sections3 = new ArrayList<>();
        }
        adapter.setDepositPaymentInfo(sections3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDepositPaymentCtaChanged$lambda$4(DepositPaymentFragment depositPaymentFragment, boolean z) {
        depositPaymentFragment.getAdapter().updateCtaState(z);
    }

    private final void showConfirmationDialog(final String url) {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackTermsAndConditions();
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        builder.setTitle(getString(R$string.deposit_payment_terms_dialog_title));
        builder.setPositiveButton(R$string.deposit_payment_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.requestTermsOnBrowser(url);
            }
        });
        builder.setNegativeButton(R$string.deposit_payment_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DepositPaymentFragment.showConfirmationDialog$lambda$7$lambda$6(this.f$0, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmationDialog$lambda$7$lambda$6(DepositPaymentFragment depositPaymentFragment, DialogInterface dialogInterface, int i) {
        BookingFlowViewModel bookingFlowViewModel = depositPaymentFragment.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackCancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestTermsOnBrowser(String url) {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackOkTerms();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        if (intent.resolveActivity(requireActivity().getPackageManager()) != null) {
            startActivity(intent);
        }
    }

    protected void trackState() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackDepositPaymentState();
    }

    /* JADX INFO: compiled from: DepositPaymentFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/DepositPaymentFragment;", "bundle", "Landroid/os/Bundle;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DepositPaymentFragment newInstance(Bundle bundle) {
            DepositPaymentFragment depositPaymentFragment = new DepositPaymentFragment();
            depositPaymentFragment.setArguments(bundle);
            return depositPaymentFragment;
        }
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentAdapter.OnInteractionListener
    public void onDepositPaymentCtaClicked() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        BookingFlowViewModel bookingFlowViewModel2 = null;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackDepositPaymentClicked();
        BookingFlowViewModel bookingFlowViewModel3 = this.bookingFlowViewModel;
        if (bookingFlowViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel3 = null;
        }
        BookingFlowViewModel bookingFlowViewModel4 = this.bookingFlowViewModel;
        if (bookingFlowViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel4 = null;
        }
        String pinValue = bookingFlowViewModel4.getPinValue();
        BookingFlowViewModel bookingFlowViewModel5 = this.bookingFlowViewModel;
        if (bookingFlowViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
        } else {
            bookingFlowViewModel2 = bookingFlowViewModel5;
        }
        boolean termsCheck = bookingFlowViewModel2.getTermsCheck();
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        bookingFlowViewModel3.createBookingOrder(pinValue, termsCheck, application);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentAdapter.OnInteractionListener
    public void onDepositPaymentPinFieldChange(String pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.onPinValueChanged(pin);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentAdapter.OnInteractionListener
    public void onDepositPaymentPinLinkClicked() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackResetAccountPIN();
        Intent intent = new Intent((Context) getActivity(), (Class<?>) PinResetActivity.class);
        intent.putExtra("level2Flag", true);
        startSecondLevelActivity(intent);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentAdapter.OnInteractionListener
    public void onDepositPaymentMethodLinkClicked() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackAnotherCard();
        UserAnotherCardActivity.Companion companion = UserAnotherCardActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        Intent intent = new Intent(companion.createIntent(fragmentActivityRequireActivity));
        intent.putExtra("level2Flag", true);
        startSecondLevelActivity(intent);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentAdapter.OnInteractionListener
    public void onTermsLinkChecked(String url) {
        showConfirmationDialog(url);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentAdapter.OnInteractionListener
    public void onTermsCheckChanged(boolean checked) {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.onCheckTermsChanged(checked);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.DepositPaymentAdapter.OnInteractionListener
    public void onDepositPaymentZipChanged(String zip) {
        Intrinsics.checkNotNullParameter(zip, "zip");
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.onZipValueChanged(zip);
    }
}
