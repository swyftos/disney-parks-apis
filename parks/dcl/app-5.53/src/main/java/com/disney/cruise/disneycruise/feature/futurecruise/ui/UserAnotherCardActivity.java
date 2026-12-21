package com.disney.cruise.disneycruise.feature.futurecruise.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProviders;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.onboard.authentication.di.InjectorKt;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModel;
import com.disney.cruise.disneycruise.viewmodels.BookingFlowViewModelFactory;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.VacationPlanningAnalytics;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.domain.FutureCruiseBookingUseCasesImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAnotherCardActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0016J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/UserAnotherCardActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "bookingFlowViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDismissButtonPressed", "getBookingFlowViewModelFactory", "Lcom/disney/cruise/disneycruise/viewmodels/BookingFlowViewModelFactory;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UserAnotherCardActivity extends DclActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BookingFlowViewModel bookingFlowViewModel;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.bookingFlowViewModel = (BookingFlowViewModel) ViewModelProviders.of(this, getBookingFlowViewModelFactory()).get(BookingFlowViewModel.class);
        Bundle extras = getIntent().getExtras();
        setupHeader(getString(R$string.use_another_card_label));
        UseAnotherCardFragment useAnotherCardFragmentNewInstance = UseAnotherCardFragment.newInstance(extras);
        Intrinsics.checkNotNullExpressionValue(useAnotherCardFragmentNewInstance, "newInstance(...)");
        addFragment(useAnotherCardFragmentNewInstance);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.feature.futurecruise.ui.UserAnotherCardActivity.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                BookingFlowViewModel bookingFlowViewModel = UserAnotherCardActivity.this.bookingFlowViewModel;
                if (bookingFlowViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bookingFlowViewModel");
                    bookingFlowViewModel = null;
                }
                bookingFlowViewModel.trackBackAction();
                setEnabled(false);
                UserAnotherCardActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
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

    /* JADX INFO: compiled from: UserAnotherCardActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/futurecruise/ui/UserAnotherCardActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) UserAnotherCardActivity.class);
        }
    }
}
