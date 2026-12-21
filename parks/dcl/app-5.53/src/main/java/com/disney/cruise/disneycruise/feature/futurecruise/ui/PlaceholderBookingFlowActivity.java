package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.model.BookingFlowUiModel;
import com.disney.cruise.disneycruise.onboard.authentication.di.InjectorKt;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModelFactory;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.ErrorBanner;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaceholderBookingFlowActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001&B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\n\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0006\u0010\"\u001a\u00020#J\b\u0010$\u001a\u00020\u0011H\u0016J\b\u0010%\u001a\u00020\u0011H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006'"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/PlaceholderBookingFlowActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/RoomsSelectionFragment$OnRoomSelectionListener;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/EmailScreenFragment$OnEmailScreenListener;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/TravelAgentFragment$OnTravelAgentListener;", "Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/HowDoesItWorkFragment$OnHowDoesItWorkListener;", "<init>", "()V", "bookingFlowViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel;", "loaderDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "getLoaderDialog", "()Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "loaderDialog$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "handleError", "value", "Lcom/disney/cruise/disneycruise/model/BookingFlowUiModel$ShowError;", "handleLoaderAction", "show", "", "finishRoomSelection", "onWhatIsLinkClicked", "onCtaClicked", "onCancelButtonClicked", "onConfirmButtonClicked", "onBookingOrderCreated", "getCurrentFragment", "Landroidx/fragment/app/Fragment;", "getBookingFlowViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModelFactory;", "onDismissButtonPressed", "onBookingFlowCompleted", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PlaceholderBookingFlowActivity extends DclActivity implements RoomsSelectionFragment.OnRoomSelectionListener, EmailScreenFragment.OnEmailScreenListener, TravelAgentFragment.OnTravelAgentListener, HowDoesItWorkFragment.OnHowDoesItWorkListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BookingFlowViewModel bookingFlowViewModel;

    /* JADX INFO: renamed from: loaderDialog$delegate, reason: from kotlin metadata */
    private final Lazy loaderDialog = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.PlaceholderBookingFlowActivity$$ExternalSyntheticLambda1
        public final Object invoke() {
            return PlaceholderBookingFlowActivity.loaderDialog_delegate$lambda$1(this.f$0);
        }
    });

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.HowDoesItWorkFragment.OnHowDoesItWorkListener
    public void onBookingFlowCompleted() {
    }

    private final ContentLoadingDialog getLoaderDialog() {
        return (ContentLoadingDialog) this.loaderDialog.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ContentLoadingDialog loaderDialog_delegate$lambda$1(PlaceholderBookingFlowActivity placeholderBookingFlowActivity) {
        ContentLoadingDialog contentLoadingDialog = new ContentLoadingDialog(placeholderBookingFlowActivity);
        contentLoadingDialog.setMessage(R$string.loading);
        contentLoadingDialog.setCancelable(false);
        contentLoadingDialog.setPosition(ContentLoadingDialog.Position.CENTER);
        contentLoadingDialog.setCancelable(false);
        return contentLoadingDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        BookingFlowViewModel bookingFlowViewModel = (BookingFlowViewModel) ViewModelProviders.of(this, getBookingFlowViewModelFactory()).get(BookingFlowViewModel.class);
        this.bookingFlowViewModel = bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.getBookingFlowActions().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.PlaceholderBookingFlowActivity$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                PlaceholderBookingFlowActivity.onCreate$lambda$2(this.f$0, (BookingFlowUiModel) obj);
            }
        });
        if (getCurrentFragment() == null) {
            addFragment(RoomsSelectionFragment.INSTANCE.newInstance(getIntent().getExtras()));
        }
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.PlaceholderBookingFlowActivity.onCreate.2
            {
                super(true);
            }

            public void handleOnBackPressed() {
                BookingFlowViewModel bookingFlowViewModel2 = PlaceholderBookingFlowActivity.this.bookingFlowViewModel;
                if (bookingFlowViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
                    bookingFlowViewModel2 = null;
                }
                bookingFlowViewModel2.trackBackAction();
                PlaceholderBookingFlowActivity.this.getBannerHelper().hideServiceErrorBanner();
                if (!(PlaceholderBookingFlowActivity.this.getCurrentFragment() instanceof RoomsSelectionFragment)) {
                    PlaceholderBookingFlowActivity.this.getHeaderView().getTitleTextView().sendAccessibilityEvent(8);
                }
                setEnabled(false);
                PlaceholderBookingFlowActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(PlaceholderBookingFlowActivity placeholderBookingFlowActivity, BookingFlowUiModel bookingFlowUiModel) {
        if (bookingFlowUiModel instanceof BookingFlowUiModel.Loader) {
            placeholderBookingFlowActivity.handleLoaderAction(((BookingFlowUiModel.Loader) bookingFlowUiModel).getShow());
        } else if (bookingFlowUiModel instanceof BookingFlowUiModel.ShowError) {
            placeholderBookingFlowActivity.handleError((BookingFlowUiModel.ShowError) bookingFlowUiModel);
        } else {
            if (!(bookingFlowUiModel instanceof BookingFlowUiModel.BookingOrderCreated)) {
                throw new NoWhenBranchMatchedException();
            }
            placeholderBookingFlowActivity.onBookingOrderCreated();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleError(BookingFlowUiModel.ShowError value) {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        String string = getString(value.getError());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        bookingFlowViewModel.trackUserAlert(string);
        BannerHelper.showServiceErrorBanner$default(getBannerHelper(), this, Integer.valueOf(value.getError()), Integer.valueOf(value.getTitle()), (Boolean) null, (Boolean) null, (ErrorBanner.OnInteractionListener) null, Boolean.TRUE, (Map) null, (Exception) null, (Fragment) null, false, 1944, (Object) null);
    }

    private final void handleLoaderAction(boolean show) {
        if (show) {
            getBannerHelper().hideServiceErrorBanner();
            getLoaderDialog().show();
        } else {
            getLoaderDialog().instantDismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.RoomsSelectionFragment.OnRoomSelectionListener
    public void finishRoomSelection() {
        stepToTheRight(EmailScreenFragment.INSTANCE.newInstance(getIntent().getExtras()));
        getHeaderView().getTitleTextView().sendAccessibilityEvent(8);
    }

    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.RoomsSelectionFragment.OnRoomSelectionListener
    public void onWhatIsLinkClicked() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("ARG_SHOW_BOOKING_FLOW_CTA", false);
        stepToTheRight(HowDoesItWorkFragment.newInstance(bundle));
        getHeaderView().getTitleTextView().sendAccessibilityEvent(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.EmailScreenFragment.OnEmailScreenListener
    public void onCtaClicked() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        if (bookingFlowViewModel.getBookingTravelAgent() != null) {
            stepToTheRight(TravelAgentFragment.INSTANCE.newInstance(getIntent().getExtras()));
        } else {
            stepToTheRight(DepositPaymentFragment.INSTANCE.newInstance(getIntent().getExtras()));
        }
        getHeaderView().postDelayed(new Runnable() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.PlaceholderBookingFlowActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PlaceholderBookingFlowActivity.onCtaClicked$lambda$3(this.f$0);
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCtaClicked$lambda$3(PlaceholderBookingFlowActivity placeholderBookingFlowActivity) {
        placeholderBookingFlowActivity.getHeaderView().getTitleTextView().sendAccessibilityEvent(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.TravelAgentFragment.OnTravelAgentListener
    public void onCancelButtonClicked() {
        stepToTheRight(DepositPaymentFragment.INSTANCE.newInstance(getIntent().getExtras()));
        getHeaderView().getTitleTextView().sendAccessibilityEvent(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.cruise.disneycruise.feature.futurecruise.ui.TravelAgentFragment.OnTravelAgentListener
    public void onConfirmButtonClicked() {
        stepToTheRight(DepositPaymentFragment.INSTANCE.newInstance(getIntent().getExtras()));
        getHeaderView().getTitleTextView().sendAccessibilityEvent(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onBookingOrderCreated() {
        getLoaderDialog().dismiss();
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R.id.fragment_container);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BookingFlowViewModelFactory getBookingFlowViewModelFactory() {
        VacationPlanningAnalytics vacationPlanningAnalytics = new VacationPlanningAnalytics(InjectorKt.getCommonsComponent((AppCompatActivity) this).provideDclOnBoardAnalyticsHelper());
        DclOnBoardContentComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider");
        FutureCruiseBookingUseCasesImpl futureCruiseBookingUseCasesImplProvideBookingUseCases = application.getDclOnBoardContentComponent().provideBookingUseCases();
        Intrinsics.checkNotNullExpressionValue(futureCruiseBookingUseCasesImplProvideBookingUseCases, "provideBookingUseCases(...)");
        NetworkConnectionHelper networkConnectionHelperProvideNetworkConnectionHelper = InjectorKt.getCommonsComponent((AppCompatActivity) this).provideNetworkConnectionHelper();
        Intrinsics.checkNotNullExpressionValue(networkConnectionHelperProvideNetworkConnectionHelper, "provideNetworkConnectionHelper(...)");
        OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper = InjectorKt.getCommonsComponent((AppCompatActivity) this).provideOnBoardMetricsAnalyticsHelper();
        Intrinsics.checkNotNullExpressionValue(onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper, "provideOnBoardMetricsAnalyticsHelper(...)");
        return new BookingFlowViewModelFactory(futureCruiseBookingUseCasesImplProvideBookingUseCases, vacationPlanningAnalytics, networkConnectionHelperProvideNetworkConnectionHelper, onBoardMetricsAnalyticsHelperProvideOnBoardMetricsAnalyticsHelper);
    }

    public void onDismissButtonPressed() {
        BookingFlowViewModel bookingFlowViewModel = this.bookingFlowViewModel;
        if (bookingFlowViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
            bookingFlowViewModel = null;
        }
        bookingFlowViewModel.trackDismissBookingFlow();
        super.onDismissButtonPressed();
    }

    /* JADX INFO: compiled from: PlaceholderBookingFlowActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/PlaceholderBookingFlowActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "REQUEST_ACCESSIBILITY_FOCUS_DELAY_MILLIS", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PlaceholderBookingFlowActivity.class);
            intent.putExtras(new Bundle());
            return intent;
        }
    }
}
