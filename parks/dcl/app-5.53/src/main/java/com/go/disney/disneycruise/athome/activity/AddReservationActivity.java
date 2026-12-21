package com.go.disney.disneycruise.athome.activity;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.fragment.compose.AndroidFragmentKt;
import androidx.fragment.compose.FragmentState;
import androidx.fragment.compose.FragmentStateKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.fragment.AddReservationFragment;
import com.go.disney.disneycruise.athome.fragment.ImportantDetailsFragment;
import com.go.disney.disneycruise.athome.manager.ReservationInterface;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.viewmodel.AddReservationViewModel;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.go.disney.disneycruise.widget.composables.DclAnimatedStackKt;
import com.go.disney.disneycruise.widget.composables.HeaderViewKt;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: AddReservationActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u000f\b\u0007\u0018\u0000 42\u00020\u00012\u00020\u00022\u00020\u0003:\u00014B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0007¢\u0006\u0002\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0007¢\u0006\u0002\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0012H\u0007¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u0012H\u0002J\f\u0010!\u001a\u00020\"*\u00020#H\u0002J\b\u0010$\u001a\u00020\u0012H\u0014J8\u0010%\u001a\u00020\u00122\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020\"2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010+\u001a\u00020\u0012H\u0016J\u0010\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020.H\u0007J\u0012\u0010/\u001a\u00020\u00122\b\u00100\u001a\u0004\u0018\u00010'H\u0002J\u0012\u00101\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u00010'H\u0002J\u0010\u00102\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\"H\u0002J\b\u00103\u001a\u00020\u0012H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u00065²\u0006\n\u00106\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u00020#X\u008a\u0084\u0002"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/AddReservationActivity;", "Lcom/go/disney/disneycruise/athome/activity/AtHomeStackBaseActivity;", "Lcom/go/disney/disneycruise/athome/fragment/AddReservationFragment$AddReservationOnInteractionListener;", "Lcom/go/disney/disneycruise/widget/ErrorBanner$OnInteractionListener;", "<init>", "()V", "reservationInterface", "Lcom/go/disney/disneycruise/athome/manager/ReservationInterface;", "loaderDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "addButton", "Landroid/widget/Button;", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/AddReservationViewModel;", "backPressedCallback", "com/go/disney/disneycruise/athome/activity/AddReservationActivity$backPressedCallback$1", "Lcom/go/disney/disneycruise/athome/activity/AddReservationActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "ActivityContent", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "AddReservationFragment", "innerPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)V", "ImportantDetailsFragment", "ActivityContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "closeFragment", "toPositiveOrNegative", "", "", "applyCloseTransition", "addReservationButtonClick", "dateOfBirth", "", "confirmationNumber", "lastName", "loaderPosition", "onErrorBannerDismiss", "addReservationResponse", "reservationEvent", "Lcom/go/disney/disneycruise/athome/manager/ReservationInterface$ReservationEvent;", "showError", AnalyticsConstants.WEB_FLOW_ERROR, "getErrorCode", "showLoader", "onImportantDetailsClick", "Companion", "dcl-athome_release", "shouldBeVisible", "showImportantDetails"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAddReservationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddReservationActivity.kt\ncom/go/disney/disneycruise/athome/activity/AddReservationActivity\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 AndroidFragment.kt\nandroidx/fragment/compose/AndroidFragmentKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,306:1\n28#2:307\n557#3:308\n554#3,6:309\n1247#4,3:315\n1250#4,3:319\n1247#4,6:322\n1247#4,6:328\n1247#4,6:334\n555#5:318\n56#6,5:340\n55#6,6:345\n85#7:351\n85#7:352\n*S KotlinDebug\n*F\n+ 1 AddReservationActivity.kt\ncom/go/disney/disneycruise/athome/activity/AddReservationActivity\n*L\n85#1:307\n101#1:308\n101#1:309,6\n101#1:315,3\n101#1:319,3\n103#1:322,6\n122#1:328,6\n123#1:334,6\n101#1:318\n165#1:340,5\n178#1:345,6\n99#1:351\n100#1:352\n*E\n"})
public final class AddReservationActivity extends AtHomeStackBaseActivity implements AddReservationFragment.AddReservationOnInteractionListener, ErrorBanner.OnInteractionListener {
    public static final String ADD_RESERVATION_FRAGMENT_TITLE = "Add Reservation";
    private static final long ANIMATION_DELAY_MILLIS = 350;
    public static final String IS_FROM_RESERVATION_LIST = "is_from_reservation_list";
    private static final int TRUNCATED_ANIMATION_DURATION = 400;
    private Button addButton;
    private final AddReservationActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$backPressedCallback$1
        {
            super(true);
        }

        public void handleOnBackPressed() {
            AddReservationViewModel addReservationViewModel = this.this$0.viewModel;
            AddReservationViewModel addReservationViewModel2 = null;
            if (addReservationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                addReservationViewModel = null;
            }
            if (((Boolean) addReservationViewModel.getShowImportantDetails().getValue()).booleanValue()) {
                this.this$0.getAtHomeAnalytics().createBasicAnalytics().addContextData(AnalyticsConstants.IMPORTANT_DETAILS_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.BACK_ACTION);
                AddReservationViewModel addReservationViewModel3 = this.this$0.viewModel;
                if (addReservationViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    addReservationViewModel2 = addReservationViewModel3;
                }
                addReservationViewModel2.setShowImportantDetails(false);
                return;
            }
            this.this$0.getAtHomeAnalytics().createBasicAnalytics().addContextData(AnalyticsConstants.ADD_RESERVATION_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.BACK_ACTION);
            this.this$0.closeFragment();
        }
    };
    private ContentLoadingDialog loaderDialog;
    private ReservationInterface reservationInterface;
    private AddReservationViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityContent$lambda$7(AddReservationActivity addReservationActivity, Modifier modifier, int i, int i2, Composer composer, int i3) {
        addReservationActivity.ActivityContent(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityContentPreview$lambda$10(AddReservationActivity addReservationActivity, int i, Composer composer, int i2) {
        addReservationActivity.ActivityContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddReservationFragment$lambda$8(AddReservationActivity addReservationActivity, PaddingValues paddingValues, int i, Composer composer, int i2) {
        addReservationActivity.AddReservationFragment(paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImportantDetailsFragment$lambda$9(AddReservationActivity addReservationActivity, PaddingValues paddingValues, int i, Composer composer, int i2) {
        addReservationActivity.ImportantDetailsFragment(paddingValues, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int toPositiveOrNegative(boolean z) {
        return z ? 1 : -1;
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ActivityContent$lambda$0(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ActivityContent$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        super.onCreate(savedInstanceState);
        applyTopSystemBarInsetOnly();
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        this.reservationInterface = ((AtHomeComponentProvider) application).getAtHomeComponent().getReservationInterface();
        this.viewModel = (AddReservationViewModel) new ViewModelProvider(this).get(AddReservationViewModel.class);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        setStatusBarColor(R.color.transparent);
        ComponentActivityKt.setContent$default(this, (CompositionContext) null, ComposableLambdaKt.composableLambdaInstance(-668710277, true, new Function2<Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity.onCreate.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-668710277, i, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.onCreate.<anonymous> (AddReservationActivity.kt:92)");
                }
                AddReservationActivity.this.ActivityContent(null, composer, 0, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 1, (Object) null);
    }

    public final void ActivityContent(Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1162129640);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1162129640, i3, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContent (AddReservationActivity.kt:97)");
            }
            AddReservationViewModel addReservationViewModel = this.viewModel;
            if (addReservationViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                addReservationViewModel = null;
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(addReservationViewModel.getFragmentVisibility(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            AddReservationViewModel addReservationViewModel2 = this.viewModel;
            if (addReservationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                addReservationViewModel2 = null;
            }
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(addReservationViewModel2.getShowImportantDetails(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Boolean boolValueOf = Boolean.valueOf(ActivityContent$lambda$0(stateCollectAsState));
            composerStartRestartGroup.startReplaceGroup(644654139);
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new AddReservationActivity$ActivityContent$1$1(coroutineScope, this, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            Modifier modifier5 = BackgroundKt.background-bw27NRU$default(modifier4, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
            modifier3 = modifier4;
            boolean zActivityContent$lambda$0 = ActivityContent$lambda$0(stateCollectAsState);
            composerStartRestartGroup.startReplaceGroup(644675142);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return AddReservationActivity.ActivityContent$lambda$4$lambda$3(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function0 function0 = (Function0) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(644676999);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return AddReservationActivity.ActivityContent$lambda$6$lambda$5(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            DclAnimatedStackKt.DclAnimatedStack(modifier5, zActivityContent$lambda$0, function0, (Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1573145474, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContent.4
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((AnimatedVisibilityScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer2, int i5) {
                    Intrinsics.checkNotNullParameter(animatedVisibilityScope, "$this$DclAnimatedStack");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1573145474, i5, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContent.<anonymous> (AddReservationActivity.kt:124)");
                    }
                    ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(715448890, true, new AnonymousClass1(modifier3, this, stateCollectAsState2), composer2, 54), (Function2) null, (Function2) null, (Function2) null, 0, Color.Companion.getWhite-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1627350961, true, new AnonymousClass2(this, stateCollectAsState2), composer2, 54), composer2, 806879280, 445);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.AddReservationActivity$ActivityContent$4$1, reason: invalid class name */
                /* JADX INFO: compiled from: AddReservationActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
                @SourceDebugExtension({"SMAP\nAddReservationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddReservationActivity.kt\ncom/go/disney/disneycruise/athome/activity/AddReservationActivity$ActivityContent$4$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,306:1\n1247#2,6:307\n*S KotlinDebug\n*F\n+ 1 AddReservationActivity.kt\ncom/go/disney/disneycruise/athome/activity/AddReservationActivity$ActivityContent$4$1\n*L\n131#1:307,6\n*E\n"})
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ Modifier $modifier;
                    final /* synthetic */ State<Boolean> $showImportantDetails$delegate;
                    final /* synthetic */ AddReservationActivity this$0;

                    AnonymousClass1(Modifier modifier, AddReservationActivity addReservationActivity, State<Boolean> state) {
                        this.$modifier = modifier;
                        this.this$0 = addReservationActivity;
                        this.$showImportantDetails$delegate = state;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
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
                    public final void invoke(Composer composer, int i) {
                        if ((i & 3) != 2 || !composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(715448890, i, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContent.<anonymous>.<anonymous> (AddReservationActivity.kt:127)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(this.$modifier, 0.0f, 1, (Object) null);
                            String string = AddReservationActivity.ActivityContent$lambda$1(this.$showImportantDetails$delegate) ? this.this$0.getString(com.go.disney.disneycruise.athome.R.string.add_reservation_important_details) : AddReservationActivity.ADD_RESERVATION_FRAGMENT_TITLE;
                            Intrinsics.checkNotNull(string);
                            composer.startReplaceGroup(1992123124);
                            boolean zChanged = composer.changed(this.$showImportantDetails$delegate) | composer.changedInstance(this.this$0);
                            final AddReservationActivity addReservationActivity = this.this$0;
                            final State<Boolean> state = this.$showImportantDetails$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$ActivityContent$4$1$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return AddReservationActivity.AnonymousClass4.AnonymousClass1.invoke$lambda$1$lambda$0(addReservationActivity, state);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            HeaderViewKt.HeaderView(modifierFillMaxWidth$default, string, (Function0) objRememberedValue, !AddReservationActivity.ActivityContent$lambda$1(this.$showImportantDetails$delegate), composer, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(AddReservationActivity addReservationActivity, State state) {
                        if (AddReservationActivity.ActivityContent$lambda$1(state)) {
                            AddReservationViewModel addReservationViewModel = addReservationActivity.viewModel;
                            if (addReservationViewModel == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                addReservationViewModel = null;
                            }
                            addReservationViewModel.setShowImportantDetails(false);
                        } else {
                            addReservationActivity.closeFragment();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.AddReservationActivity$ActivityContent$4$2, reason: invalid class name */
                /* JADX INFO: compiled from: AddReservationActivity.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
                @SourceDebugExtension({"SMAP\nAddReservationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddReservationActivity.kt\ncom/go/disney/disneycruise/athome/activity/AddReservationActivity$ActivityContent$4$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,306:1\n1247#2,6:307\n*S KotlinDebug\n*F\n+ 1 AddReservationActivity.kt\ncom/go/disney/disneycruise/athome/activity/AddReservationActivity$ActivityContent$4$2\n*L\n144#1:307,6\n*E\n"})
                static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
                    final /* synthetic */ State<Boolean> $showImportantDetails$delegate;
                    final /* synthetic */ AddReservationActivity this$0;

                    AnonymousClass2(AddReservationActivity addReservationActivity, State<Boolean> state) {
                        this.this$0 = addReservationActivity;
                        this.$showImportantDetails$delegate = state;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(final PaddingValues paddingValues, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(paddingValues, "innerPadding");
                        if ((i & 6) == 0) {
                            i |= composer.changed(paddingValues) ? 4 : 2;
                        }
                        if ((i & 19) != 18 || !composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1627350961, i, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContent.<anonymous>.<anonymous> (AddReservationActivity.kt:141)");
                            }
                            Boolean boolValueOf = Boolean.valueOf(AddReservationActivity.ActivityContent$lambda$1(this.$showImportantDetails$delegate));
                            composer.startReplaceGroup(1992135943);
                            boolean zChangedInstance = composer.changedInstance(this.this$0) | composer.changed(this.$showImportantDetails$delegate);
                            final AddReservationActivity addReservationActivity = this.this$0;
                            final State<Boolean> state = this.$showImportantDetails$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$ActivityContent$4$2$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return AddReservationActivity.AnonymousClass4.AnonymousClass2.invoke$lambda$3$lambda$2(addReservationActivity, state, (AnimatedContentTransitionScope) obj);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final AddReservationActivity addReservationActivity2 = this.this$0;
                            AnimatedContentKt.AnimatedContent(boolValueOf, (Modifier) null, (Function1) objRememberedValue, (Alignment) null, "AddReservationActivity Content", (Function1) null, ComposableLambdaKt.rememberComposableLambda(1643937298, true, new Function4<AnimatedContentScope, Boolean, Composer, Integer, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContent.4.2.2
                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws NoWhenBranchMatchedException {
                                    invoke((AnimatedContentScope) obj, ((Boolean) obj2).booleanValue(), (Composer) obj3, ((Number) obj4).intValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                                public final void invoke(AnimatedContentScope animatedContentScope, boolean z, Composer composer2, int i2) throws NoWhenBranchMatchedException {
                                    Intrinsics.checkNotNullParameter(animatedContentScope, "$this$AnimatedContent");
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1643937298, i2, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContent.<anonymous>.<anonymous>.<anonymous> (AddReservationActivity.kt:148)");
                                    }
                                    if (z) {
                                        composer2.startReplaceGroup(-114789521);
                                        addReservationActivity2.ImportantDetailsFragment(paddingValues, composer2, 0);
                                        composer2.endReplaceGroup();
                                    } else {
                                        if (z) {
                                            composer2.startReplaceGroup(-114790796);
                                            composer2.endReplaceGroup();
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        composer2.startReplaceGroup(-114787059);
                                        addReservationActivity2.AddReservationFragment(paddingValues, composer2, 0);
                                        composer2.endReplaceGroup();
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 1597440, 42);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer.skipToGroupEnd();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final ContentTransform invoke$lambda$3$lambda$2(final AddReservationActivity addReservationActivity, final State state, AnimatedContentTransitionScope animatedContentTransitionScope) {
                        Intrinsics.checkNotNullParameter(animatedContentTransitionScope, "$this$AnimatedContent");
                        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally$default((FiniteAnimationSpec) null, new Function1() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$ActivityContent$4$2$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(AddReservationActivity.AnonymousClass4.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$0(addReservationActivity, state, ((Integer) obj).intValue()));
                            }
                        }, 1, (Object) null), EnterExitTransitionKt.slideOutHorizontally$default((FiniteAnimationSpec) null, new Function1() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$ActivityContent$4$2$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(AddReservationActivity.AnonymousClass4.AnonymousClass2.invoke$lambda$3$lambda$2$lambda$1(addReservationActivity, state, ((Integer) obj).intValue()));
                            }
                        }, 1, (Object) null));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final int invoke$lambda$3$lambda$2$lambda$0(AddReservationActivity addReservationActivity, State state, int i) {
                        return i * addReservationActivity.toPositiveOrNegative(AddReservationActivity.ActivityContent$lambda$1(state));
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final int invoke$lambda$3$lambda$2$lambda$1(AddReservationActivity addReservationActivity, State state, int i) {
                        return (-i) * addReservationActivity.toPositiveOrNegative(AddReservationActivity.ActivityContent$lambda$1(state));
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 24576, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return AddReservationActivity.ActivityContent$lambda$7(this.f$0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityContent$lambda$4$lambda$3(AddReservationActivity addReservationActivity) {
        AddReservationViewModel addReservationViewModel = addReservationActivity.viewModel;
        if (addReservationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addReservationViewModel = null;
        }
        addReservationViewModel.setFragmentVisibility(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivityContent$lambda$6$lambda$5(AddReservationActivity addReservationActivity) {
        AddReservationViewModel addReservationViewModel = addReservationActivity.viewModel;
        if (addReservationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addReservationViewModel = null;
        }
        addReservationViewModel.setFragmentVisibility(false);
        return Unit.INSTANCE;
    }

    public final void AddReservationFragment(final PaddingValues paddingValues, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(paddingValues, "innerPadding");
        Composer composerStartRestartGroup = composer.startRestartGroup(1126504969);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(paddingValues) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1126504969, i2, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.AddReservationFragment (AddReservationActivity.kt:161)");
            }
            FragmentState fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
            Modifier modifier = BackgroundKt.background-bw27NRU$default(WindowInsetsPaddingKt.consumeWindowInsets(PaddingKt.padding(Modifier.Companion, paddingValues), paddingValues), Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
            composerStartRestartGroup.startReplaceableGroup(1765406104);
            AndroidFragmentKt.AndroidFragment(AddReservationFragment.class, modifier, fragmentStateRememberFragmentState, Bundle.EMPTY, new Function1<AddReservationFragment, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$AddReservationFragment$$inlined$AndroidFragment$1
                public final void invoke(AddReservationFragment addReservationFragment) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AddReservationFragment) obj);
                    return Unit.INSTANCE;
                }
            }, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return AddReservationActivity.AddReservationFragment$lambda$8(this.f$0, paddingValues, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void ImportantDetailsFragment(final PaddingValues paddingValues, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(paddingValues, "innerPadding");
        Composer composerStartRestartGroup = composer.startRestartGroup(1472652830);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(paddingValues) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1472652830, i2, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.ImportantDetailsFragment (AddReservationActivity.kt:176)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(BackgroundKt.background-bw27NRU$default(WindowInsetsPaddingKt.consumeWindowInsets(PaddingKt.padding(Modifier.Companion, paddingValues), paddingValues), Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), 0.0f, 1, (Object) null);
            composerStartRestartGroup.startReplaceableGroup(1765406104);
            AndroidFragmentKt.AndroidFragment(ImportantDetailsFragment.class, modifierFillMaxSize$default, FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0), Bundle.EMPTY, new Function1<ImportantDetailsFragment, Unit>() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$ImportantDetailsFragment$$inlined$AndroidFragment$1
                public final void invoke(ImportantDetailsFragment importantDetailsFragment) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ImportantDetailsFragment) obj);
                    return Unit.INSTANCE;
                }
            }, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return AddReservationActivity.ImportantDetailsFragment$lambda$9(this.f$0, paddingValues, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void ActivityContentPreview(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-44263439);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-44263439, i2, -1, "com.go.disney.disneycruise.athome.activity.AddReservationActivity.ActivityContentPreview (AddReservationActivity.kt:188)");
            }
            ActivityContent(null, composerStartRestartGroup, (i2 << 3) & 112, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.athome.activity.AddReservationActivity$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return AddReservationActivity.ActivityContentPreview$lambda$10(this.f$0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.activity.AddReservationActivity$closeFragment$1, reason: invalid class name */
    /* JADX INFO: compiled from: AddReservationActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.activity.AddReservationActivity$closeFragment$1", f = "AddReservationActivity.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddReservationActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AddReservationViewModel addReservationViewModel = AddReservationActivity.this.viewModel;
                if (addReservationViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    addReservationViewModel = null;
                }
                addReservationViewModel.setFragmentVisibility(false);
                AddReservationActivity.this.getBannerHelper().hideCurrentErrorBanner();
                this.label = 1;
                if (DelayKt.delay(AddReservationActivity.ANIMATION_DELAY_MILLIS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AddReservationActivity.this.finish();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void closeFragment() {
        Utils.hideSoftKeyboard(this);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity
    protected void applyCloseTransition() {
        int i = R.anim.do_nothing;
        overrideActivityTransition(1, i, i);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AddReservationFragment.AddReservationOnInteractionListener
    public void addReservationButtonClick(String dateOfBirth, String confirmationNumber, String lastName, int loaderPosition, Button addButton) {
        this.addButton = addButton;
        showLoader(loaderPosition);
        ReservationInterface reservationInterface = this.reservationInterface;
        Intrinsics.checkNotNull(reservationInterface);
        reservationInterface.addReservation(getAuthenticationManager().getUserSwid(), dateOfBirth, confirmationNumber, lastName);
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
        Button button = this.addButton;
        Intrinsics.checkNotNull(button);
        button.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void addReservationResponse(ReservationInterface.ReservationEvent reservationEvent) {
        Intrinsics.checkNotNullParameter(reservationEvent, "reservationEvent");
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        Intrinsics.checkNotNull(contentLoadingDialog);
        contentLoadingDialog.dismiss();
        if (reservationEvent.isSuccess()) {
            setResult(-1);
            getAtHomeAnalytics().createBasicAnalytics().addContextData(getAtHomeAnalytics().createServiceActionContext("addreservation", null, "addreservation", AnalyticsConstants.SELF_SERVICE_COMPLETED, "1")).trackAction("addreservation");
            finish();
            return;
        }
        showError(reservationEvent.getThrowable().getMessage());
    }

    private final void showError(String error) {
        int errorCode = getErrorCode(error);
        if (errorCode == 40) {
            showErrorBanner(getAtHomeConfigPreference().getAddreservation40xErrorCopy(), "");
        } else {
            if (errorCode != 50) {
                return;
            }
            showErrorBanner(getAtHomeConfigPreference().getAddreservation50xErrorCopy(), "");
        }
    }

    private final int getErrorCode(String error) {
        if (StringsKt.equals(Constants.TIMEOUT, error, true)) {
            return 50;
        }
        if (error == null || error.length() <= 3) {
            return 0;
        }
        String strSubstring = error.substring(1, 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (!new Regex(Constants.REGEX_HAS_NUMBERS).matches(strSubstring)) {
            return 0;
        }
        String strSubstring2 = error.substring(1, 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return Integer.parseInt(strSubstring2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showLoader(int loaderPosition) {
        if (this.loaderDialog == null) {
            this.loaderDialog = new ContentLoadingDialogBuilder(this).setMessage(com.go.disney.disneycruise.athome.R.string.add_reservation_progress_dialog_message).setMarginBottom(loaderPosition).setSpinnerColor(com.go.disney.disneycruise.athome.R.color.lux_lite_blue).create();
        }
        ContentLoadingDialog contentLoadingDialog = this.loaderDialog;
        Intrinsics.checkNotNull(contentLoadingDialog);
        contentLoadingDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.fragment.AddReservationFragment.AddReservationOnInteractionListener
    public void onImportantDetailsClick() {
        Utils.hideSoftKeyboard(this);
        hideErrorBanner();
        getAtHomeAnalytics().createBasicAnalytics().addContextData(AnalyticsConstants.ADD_RESERVATION_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.IMPORTANT_DETAILS_ACTION);
        AddReservationViewModel addReservationViewModel = this.viewModel;
        if (addReservationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            addReservationViewModel = null;
        }
        addReservationViewModel.setShowImportantDetails(true);
    }

    /* JADX INFO: compiled from: AddReservationActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/AddReservationActivity$Companion;", "", "<init>", "()V", "ANIMATION_DELAY_MILLIS", "", "TRUNCATED_ANIMATION_DURATION", "", "ADD_RESERVATION_FRAGMENT_TITLE", "", "IS_FROM_RESERVATION_LIST", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "context", "Landroid/content/Context;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NavigationEntry<?> getNavigationEntry(Context context) {
            Intent intent = new Intent(context, (Class<?>) AddReservationActivity.class);
            intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
            intent.putExtra(AddReservationActivity.IS_FROM_RESERVATION_LIST, true);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.Builder(intent).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }
    }
}
