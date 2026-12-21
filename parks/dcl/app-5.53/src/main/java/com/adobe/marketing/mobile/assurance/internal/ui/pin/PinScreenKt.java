package com.adobe.marketing.mobile.assurance.internal.ui.pin;

import android.app.Activity;
import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.assurance.internal.ui.ContextExtKt;
import com.adobe.marketing.mobile.assurance.internal.ui.common.ConnectionState;
import com.adobe.marketing.mobile.assurance.internal.ui.pin.dialpad.DialPadViewKt;
import com.adobe.marketing.mobile.assurance.internal.ui.pin.error.PinErrorViewKt;
import com.adobe.marketing.mobile.assurance.internal.ui.pin.loading.PinConnectingViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PinScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"PinScreen", "", AssuranceConstants.SocketURLKeys.SESSION_ID, "", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceConstants$AssuranceEnvironment;Landroidx/compose/runtime/Composer;I)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nPinScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,79:1\n76#2:80\n81#3,11:81\n36#4:92\n36#4:99\n1114#5,6:93\n1114#5,6:100\n*S KotlinDebug\n*F\n+ 1 PinScreen.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/pin/PinScreenKt\n*L\n34#1:80\n36#1:81,11\n67#1:92\n70#1:99\n67#1:93,6\n70#1:100,6\n*E\n"})
public final class PinScreenKt {
    public static final void PinScreen(final String str, final AssuranceConstants.AssuranceEnvironment assuranceEnvironment, Composer composer, final int i) {
        int i2;
        CreationExtras defaultViewModelCreationExtras;
        Intrinsics.checkNotNullParameter(str, AssuranceConstants.SocketURLKeys.SESSION_ID);
        Intrinsics.checkNotNullParameter(assuranceEnvironment, AssuranceConstants.DataStoreKeys.ENVIRONMENT);
        Composer composerStartRestartGroup = composer.startRestartGroup(2013467546);
        if ((i & 14) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerStartRestartGroup.changed(assuranceEnvironment) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2013467546, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreen (PinScreen.kt:32)");
            }
            final Activity activityFindActivity = ContextExtKt.findActivity((Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
            if (activityFindActivity == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt$PinScreen$activity$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i3) {
                        PinScreenKt.PinScreen(str, assuranceEnvironment, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                    }
                });
                return;
            }
            PinScreenViewModelFactory pinScreenViewModelFactory = new PinScreenViewModelFactory(str, assuranceEnvironment);
            composerStartRestartGroup.startReplaceableGroup(1729797275);
            HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (current instanceof HasDefaultViewModelProviderFactory) {
                defaultViewModelCreationExtras = current.getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = CreationExtras.Empty.INSTANCE;
            }
            ViewModel viewModel = ViewModelKt.viewModel(PinScreenViewModel.class, current, (String) null, pinScreenViewModelFactory, defaultViewModelCreationExtras, composerStartRestartGroup, 36936, 0);
            composerStartRestartGroup.endReplaceableGroup();
            final PinScreenViewModel pinScreenViewModel = (PinScreenViewModel) viewModel;
            final int i3 = 1;
            EffectsKt.DisposableEffect(1, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt.PinScreen.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    Intrinsics.checkNotNullParameter(disposableEffectScope, "$this$DisposableEffect");
                    final int requestedOrientation = activityFindActivity.getRequestedOrientation();
                    activityFindActivity.setRequestedOrientation(i3);
                    final Activity activity = activityFindActivity;
                    return new DisposableEffectResult() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt$PinScreen$1$invoke$$inlined$onDispose$1
                        public void dispose() {
                            activity.setRequestedOrientation(requestedOrientation);
                        }
                    };
                }
            }, composerStartRestartGroup, 0);
            BackHandlerKt.BackHandler(false, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt.PinScreen.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m291invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m291invoke() {
                    pinScreenViewModel.onAction$assurance_phoneRelease(PinScreenAction.Cancel.INSTANCE);
                    activityFindActivity.finish();
                }
            }, composerStartRestartGroup, 0, 1);
            PinScreenState pinScreenState = (PinScreenState) pinScreenViewModel.getState$assurance_phoneRelease().getValue();
            ConnectionState connectionState = pinScreenState.getConnectionState();
            if (connectionState instanceof ConnectionState.Disconnected) {
                composerStartRestartGroup.startReplaceableGroup(1324538852);
                ConnectionState.Disconnected disconnected = (ConnectionState.Disconnected) pinScreenState.getConnectionState();
                if (disconnected.getError() == null) {
                    composerStartRestartGroup.startReplaceableGroup(1324538958);
                    State<PinScreenState> state$assurance_phoneRelease = pinScreenViewModel.getState$assurance_phoneRelease();
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    boolean zChanged = composerStartRestartGroup.changed(pinScreenViewModel);
                    Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new Function1<PinScreenAction, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt$PinScreen$3$1
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((PinScreenAction) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(PinScreenAction pinScreenAction) {
                                Intrinsics.checkNotNullParameter(pinScreenAction, "it");
                                pinScreenViewModel.onAction$assurance_phoneRelease(pinScreenAction);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    DialPadViewKt.DialPadView(state$assurance_phoneRelease, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1324539138);
                    AssuranceConstants.AssuranceConnectionError error = disconnected.getError();
                    composerStartRestartGroup.startReplaceableGroup(1157296644);
                    boolean zChanged2 = composerStartRestartGroup.changed(pinScreenViewModel);
                    Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = new Function1<PinScreenAction, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt$PinScreen$4$1
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((PinScreenAction) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(PinScreenAction pinScreenAction) {
                                Intrinsics.checkNotNullParameter(pinScreenAction, "it");
                                pinScreenViewModel.onAction$assurance_phoneRelease(pinScreenAction);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    PinErrorViewKt.PinErrorView(error, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                composerStartRestartGroup.endReplaceableGroup();
            } else if (connectionState instanceof ConnectionState.Connecting) {
                composerStartRestartGroup.startReplaceableGroup(1324539356);
                PinConnectingViewKt.PinConnectingView(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            } else if (connectionState instanceof ConnectionState.Connected) {
                composerStartRestartGroup.startReplaceableGroup(1324539426);
                composerStartRestartGroup.endReplaceableGroup();
                activityFindActivity.finish();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1324539440);
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt.PinScreen.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i4) {
                PinScreenKt.PinScreen(str, assuranceEnvironment, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }
}
