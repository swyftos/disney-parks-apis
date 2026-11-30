package com.disney.cruise.disneycruise.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.activities.SplashScreenActivity;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponent;
import com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.ConfirmationScreenViewModel;
import com.disney.cruise.disneycruise.viewmodels.viewstate.ConfirmationScreenViewState;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ConfirmationScreenFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J!\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b<\u0010\u0003\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ConfirmationScreenFragment;", "Lcom/disney/cruise/disneycruise/fragments/RefreshableFragment;", "<init>", "()V", "", "launchAboutThisAppActivityIntent", "observeConfirmationScreenViewState", "showInVoyageScreen", "showPreVoyageScreen", "", "title", "desc", "updateTitleDescriptionField", "(Ljava/lang/String;Ljava/lang/String;)V", "updateRefreshView", "updateErrorView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDataRefreshStarted", "onDataRefresh", "onDataRefreshFailure", "trackState", "onNetworkConnectivityLost", "Lcom/disney/cruise/disneycruise/viewmodels/ConfirmationScreenViewModel;", "confirmationScreenViewModel", "Lcom/disney/cruise/disneycruise/viewmodels/ConfirmationScreenViewModel;", "Landroidx/appcompat/widget/AppCompatTextView;", "confirmationHeaderTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "confirmationDescriptionTextView", "", "refreshFinished", "Z", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "getAtHomeConfigPreference", "()Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "setAtHomeConfigPreference", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;)V", "Landroid/content/SharedPreferences;", "sharedPrefs", "Landroid/content/SharedPreferences;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", "setSharedPrefs", "(Landroid/content/SharedPreferences;)V", "getSharedPrefs$annotations", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmationScreenFragment extends RefreshableFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public AtHomeConfigPreference atHomeConfigPreference;
    private AppCompatTextView confirmationDescriptionTextView;
    private AppCompatTextView confirmationHeaderTextView;
    private ConfirmationScreenViewModel confirmationScreenViewModel;
    private boolean refreshFinished;

    @Inject
    public SharedPreferences sharedPrefs;

    @Named("CarryOverPrefs")
    public static /* synthetic */ void getSharedPrefs$annotations() {
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
    }

    public final AtHomeConfigPreference getAtHomeConfigPreference() {
        AtHomeConfigPreference atHomeConfigPreference = this.atHomeConfigPreference;
        if (atHomeConfigPreference != null) {
            return atHomeConfigPreference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("atHomeConfigPreference");
        return null;
    }

    public final SharedPreferences getSharedPrefs() {
        SharedPreferences sharedPreferences = this.sharedPrefs;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPrefs");
        return null;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.onboard.authentication.di.DclOnBoardAuthenticationComponentProvider");
        DclOnBoardAuthenticationComponent dclOnBoardAuthenticationComponent = ((DclOnBoardAuthenticationComponentProvider) application).getDclOnBoardAuthenticationComponent();
        dclOnBoardAuthenticationComponent.inject(this);
        this.confirmationScreenViewModel = (ConfirmationScreenViewModel) ViewModelProviders.of(this, dclOnBoardAuthenticationComponent.provideViewModelFactory()).get(ConfirmationScreenViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_confirmation_screen, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.confirmationHeaderTextView = (AppCompatTextView) view.findViewById(R$id.tvTitle);
        this.confirmationDescriptionTextView = (AppCompatTextView) view.findViewById(R$id.tvCopy);
        ((TextView) view.findViewById(R$id.app_info_cta)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConfirmationScreenFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        ((LottieAnimationView) view.findViewById(R$id.cl_image)).setContentDescription(getString(R$string.confirmation_screen_lottie_description));
        observeConfirmationScreenViewState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ConfirmationScreenFragment confirmationScreenFragment, View view) {
        confirmationScreenFragment.launchAboutThisAppActivityIntent();
        ConfirmationScreenViewModel confirmationScreenViewModel = confirmationScreenFragment.confirmationScreenViewModel;
        if (confirmationScreenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationScreenViewModel");
            confirmationScreenViewModel = null;
        }
        confirmationScreenViewModel.trackAppInfoCtaAction();
    }

    private final void launchAboutThisAppActivityIntent() {
        Intent intent = new Intent(getActivity(), (Class<?>) AboutAppActivity.class);
        intent.putExtra("appstate", "Pre-Voyage");
        startSecondLevelActivity(intent);
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment, com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ConfirmationScreenViewModel confirmationScreenViewModel = this.confirmationScreenViewModel;
        if (confirmationScreenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationScreenViewModel");
            confirmationScreenViewModel = null;
        }
        confirmationScreenViewModel.checkVoyageStatus();
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment$observeConfirmationScreenViewState$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfirmationScreenFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment$observeConfirmationScreenViewState$1", f = "ConfirmationScreenFragment.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConfirmationScreenFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment$observeConfirmationScreenViewState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ConfirmationScreenFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/cruise/disneycruise/viewmodels/viewstate/ConfirmationScreenViewState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment$observeConfirmationScreenViewState$1$1", f = "ConfirmationScreenFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01261 extends SuspendLambda implements Function2<ConfirmationScreenViewState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ConfirmationScreenFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01261(ConfirmationScreenFragment confirmationScreenFragment, Continuation<? super C01261> continuation) {
                super(2, continuation);
                this.this$0 = confirmationScreenFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01261 c01261 = new C01261(this.this$0, continuation);
                c01261.L$0 = obj;
                return c01261;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ConfirmationScreenViewState confirmationScreenViewState, Continuation<? super Unit> continuation) {
                return ((C01261) create(confirmationScreenViewState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ConfirmationScreenViewState confirmationScreenViewState = (ConfirmationScreenViewState) this.L$0;
                if (Intrinsics.areEqual(confirmationScreenViewState, ConfirmationScreenViewState.PreVoyageState.INSTANCE)) {
                    this.this$0.showPreVoyageScreen();
                } else if (Intrinsics.areEqual(confirmationScreenViewState, ConfirmationScreenViewState.InVoyageState.INSTANCE)) {
                    LiveData<Boolean> liveDataIsFetchingVoyageStatus = ((DclFragment) this.this$0).shipNetworkViewModel.isFetchingVoyageStatus();
                    LifecycleOwner viewLifecycleOwner = this.this$0.getViewLifecycleOwner();
                    final ConfirmationScreenFragment confirmationScreenFragment = this.this$0;
                    liveDataIsFetchingVoyageStatus.observe(viewLifecycleOwner, new ConfirmationScreenFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment$observeConfirmationScreenViewState$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ConfirmationScreenFragment.AnonymousClass1.C01261.invokeSuspend$lambda$0(confirmationScreenFragment, (Boolean) obj2);
                        }
                    }));
                } else if (Intrinsics.areEqual(confirmationScreenViewState, ConfirmationScreenViewState.ThanksForConnectingVoyageUnrolledState.INSTANCE)) {
                    ConfirmationScreenFragment confirmationScreenFragment2 = this.this$0;
                    String string = confirmationScreenFragment2.getString(R.string.rollover_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    confirmationScreenFragment2.updateTitleDescriptionField(string, this.this$0.getString(R.string.rollover_description));
                } else if (Intrinsics.areEqual(confirmationScreenViewState, ConfirmationScreenViewState.ThanksForConnectingState.INSTANCE)) {
                    ConfirmationScreenFragment confirmationScreenFragment3 = this.this$0;
                    String string2 = confirmationScreenFragment3.getString(R.string.rollover_title);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    confirmationScreenFragment3.updateTitleDescriptionField(string2, null);
                } else if (Intrinsics.areEqual(confirmationScreenViewState, ConfirmationScreenViewState.LoadingState.INSTANCE)) {
                    this.this$0.updateRefreshView();
                } else if (Intrinsics.areEqual(confirmationScreenViewState, ConfirmationScreenViewState.ThanksForConnectingErrorState.INSTANCE)) {
                    this.this$0.updateErrorView();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(ConfirmationScreenFragment confirmationScreenFragment, Boolean bool) {
                if (!bool.booleanValue()) {
                    confirmationScreenFragment.showInVoyageScreen();
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConfirmationScreenViewModel confirmationScreenViewModel = ConfirmationScreenFragment.this.confirmationScreenViewModel;
                if (confirmationScreenViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("confirmationScreenViewModel");
                    confirmationScreenViewModel = null;
                }
                Flow<ConfirmationScreenViewState> voyageState = confirmationScreenViewModel.getVoyageState();
                C01261 c01261 = new C01261(ConfirmationScreenFragment.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(voyageState, c01261, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void observeConfirmationScreenViewState() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new AnonymousClass1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showInVoyageScreen() {
        startActivity(new Intent(requireContext(), (Class<?>) DclFoundationParentActivity.class));
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPreVoyageScreen() {
        startActivity(new Intent(requireActivity(), (Class<?>) SplashScreenActivity.class));
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTitleDescriptionField(String title, String desc) {
        int i;
        AppCompatTextView appCompatTextView = this.confirmationHeaderTextView;
        AppCompatTextView appCompatTextView2 = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationHeaderTextView");
            appCompatTextView = null;
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView3 = this.confirmationDescriptionTextView;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationDescriptionTextView");
            appCompatTextView3 = null;
        }
        if (desc != null) {
            AppCompatTextView appCompatTextView4 = this.confirmationDescriptionTextView;
            if (appCompatTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("confirmationDescriptionTextView");
            } else {
                appCompatTextView2 = appCompatTextView4;
            }
            appCompatTextView2.setText(desc);
            i = 0;
        } else {
            i = 8;
        }
        appCompatTextView3.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateRefreshView() {
        if (getAtHomeConfigPreference().featureShipSpecificNetwork() && getSharedPrefs().contains("selectedShipName")) {
            String string = getSharedPrefs().getString("selectedShipName", "");
            if (string != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = getString(R$string.connected_screen_connecting_to_ship_header);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                updateTitleDescriptionField(str, null);
                return;
            }
            return;
        }
        String string3 = getString(R$string.connected_screen_connecting_header);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        updateTitleDescriptionField(string3, null);
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment, com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefreshStarted() {
        hideCurrentErrorBanner();
        updateRefreshView();
        this.refreshFinished = false;
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment, com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefresh() {
        if (this.refreshFinished) {
            return;
        }
        ConfirmationScreenViewModel confirmationScreenViewModel = this.confirmationScreenViewModel;
        if (confirmationScreenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationScreenViewModel");
            confirmationScreenViewModel = null;
        }
        confirmationScreenViewModel.checkVoyageRolledStatus();
        this.refreshFinished = true;
    }

    @Override // com.disney.cruise.disneycruise.fragments.RefreshableFragment, com.go.disney.disneycruise.app.DclFragment
    protected void onDataRefreshFailure() {
        ConfirmationScreenViewModel confirmationScreenViewModel = this.confirmationScreenViewModel;
        if (confirmationScreenViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("confirmationScreenViewModel");
            confirmationScreenViewModel = null;
        }
        confirmationScreenViewModel.updateErrorStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateErrorView() {
        String string = getString(com.go.disney.disneycruise.onboard.pin.R.string.confirmation_screen_svc_error_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        updateTitleDescriptionField(string, getString(com.go.disney.disneycruise.onboard.pin.R.string.confirmation_screen_svc_error_description));
        showServiceErrorBanner(getString(R$string.confirmation_screen_service_error_desc), getString(R$string.confirmation_screen_service_error_title));
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
        showNetworkErrorBannerIfNecessary();
    }

    /* JADX INFO: compiled from: ConfirmationScreenFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/ConfirmationScreenFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/ConfirmationScreenFragment;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ConfirmationScreenFragment newInstance() {
            return new ConfirmationScreenFragment();
        }
    }
}
