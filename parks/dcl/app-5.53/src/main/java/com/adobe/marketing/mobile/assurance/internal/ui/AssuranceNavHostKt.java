package com.adobe.marketing.mobile.assurance.internal.ui;

import android.app.Activity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.adobe.marketing.mobile.assurance.internal.AssuranceAppState;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.assurance.internal.ui.error.AssuranceErrorScreenKt;
import com.adobe.marketing.mobile.assurance.internal.ui.pin.PinScreenKt;
import com.adobe.marketing.mobile.assurance.internal.ui.quickconnect.QuickConnectScreenKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AssuranceNavHost.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"AssuranceNavHost", "", "navHostController", "Landroidx/navigation/NavHostController;", "sessionPhase", "Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase;", "(Landroidx/navigation/NavHostController;Lcom/adobe/marketing/mobile/assurance/internal/AssuranceAppState$SessionPhase;Landroidx/compose/runtime/Composer;II)V", "assurance_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nAssuranceNavHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssuranceNavHost.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,95:1\n76#2:96\n*S KotlinDebug\n*F\n+ 1 AssuranceNavHost.kt\ncom/adobe/marketing/mobile/assurance/internal/ui/AssuranceNavHostKt\n*L\n39#1:96\n*E\n"})
public final class AssuranceNavHostKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void AssuranceNavHost(final NavHostController navHostController, final AssuranceAppState.SessionPhase sessionPhase, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(sessionPhase, "sessionPhase");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1764799326);
        int i3 = i2 & 1;
        int i4 = i3 != 0 ? i | 2 : i;
        if ((i2 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= composerStartRestartGroup.changed(sessionPhase) ? 32 : 16;
        }
        if (i3 != 1 || (i4 & 91) != 18 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else if (i3 != 0) {
                navHostController = NavHostControllerKt.rememberNavController(new Navigator[0], composerStartRestartGroup, 8);
            }
            NavHostController navHostController2 = navHostController;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1764799326, i, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost (AssuranceNavHost.kt:33)");
            }
            Object objConsume = composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            final Activity activity = objConsume instanceof Activity ? (Activity) objConsume : null;
            final AssuranceDestination assuranceDestinationFromSessionPhase$assurance_phoneRelease = AssuranceDestination.INSTANCE.fromSessionPhase$assurance_phoneRelease(sessionPhase);
            NavHostKt.NavHost(navHostController2, assuranceDestinationFromSessionPhase$assurance_phoneRelease.getRoute().getPath(), (Modifier) null, (String) null, new Function1<NavGraphBuilder, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHostKt.AssuranceNavHost.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((NavGraphBuilder) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(NavGraphBuilder navGraphBuilder) {
                    Intrinsics.checkNotNullParameter(navGraphBuilder, "$this$NavHost");
                    String path = AssuranceNavRoute.PinCodeRoute.INSTANCE.getPath();
                    final AssuranceDestination assuranceDestination = assuranceDestinationFromSessionPhase$assurance_phoneRelease;
                    final Activity activity2 = activity;
                    NavGraphBuilderKt.composable$default(navGraphBuilder, path, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(-940005337, true, new Function3<NavBackStackEntry, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHostKt.AssuranceNavHost.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((NavBackStackEntry) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(NavBackStackEntry navBackStackEntry, Composer composer2, int i5) {
                            AssuranceAppState.AssuranceAuthorization.PinConnect pinConnect;
                            Intrinsics.checkNotNullParameter(navBackStackEntry, "it");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-940005337, i5, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:43)");
                            }
                            AssuranceDestination assuranceDestination2 = assuranceDestination;
                            AssuranceDestination.PinDestination pinDestination = assuranceDestination2 instanceof AssuranceDestination.PinDestination ? (AssuranceDestination.PinDestination) assuranceDestination2 : null;
                            if (pinDestination == null || (pinConnect = pinDestination.getPinConnect()) == null) {
                                Activity activity3 = activity2;
                                if (activity3 != null) {
                                    activity3.finish();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            PinScreenKt.PinScreen(pinConnect.getSessionId(), pinConnect.getEnvironment(), composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 6, (Object) null);
                    String path2 = AssuranceNavRoute.QuickConnectRoute.INSTANCE.getPath();
                    final AssuranceDestination assuranceDestination2 = assuranceDestinationFromSessionPhase$assurance_phoneRelease;
                    final Activity activity3 = activity;
                    NavGraphBuilderKt.composable$default(navGraphBuilder, path2, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(-174861346, true, new Function3<NavBackStackEntry, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHostKt.AssuranceNavHost.1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((NavBackStackEntry) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(NavBackStackEntry navBackStackEntry, Composer composer2, int i5) {
                            AssuranceAppState.AssuranceAuthorization.QuickConnect quickConnect;
                            Intrinsics.checkNotNullParameter(navBackStackEntry, "it");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-174861346, i5, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:54)");
                            }
                            AssuranceDestination assuranceDestination3 = assuranceDestination2;
                            AssuranceDestination.QuickConnectDestination quickConnectDestination = assuranceDestination3 instanceof AssuranceDestination.QuickConnectDestination ? (AssuranceDestination.QuickConnectDestination) assuranceDestination3 : null;
                            if (quickConnectDestination == null || (quickConnect = quickConnectDestination.getQuickConnect()) == null) {
                                Activity activity4 = activity3;
                                if (activity4 != null) {
                                    activity4.finish();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            QuickConnectScreenKt.QuickConnectScreen(quickConnect.getEnvironment(), composer2, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 6, (Object) null);
                    NavGraphBuilderKt.composable$default(navGraphBuilder, AssuranceNavRoute.StatusRoute.INSTANCE.getPath(), (List) null, (List) null, ComposableSingletons$AssuranceNavHostKt.INSTANCE.m288getLambda1$assurance_phoneRelease(), 6, (Object) null);
                    String path3 = AssuranceNavRoute.ErrorRoute.INSTANCE.getPath();
                    final AssuranceDestination assuranceDestination3 = assuranceDestinationFromSessionPhase$assurance_phoneRelease;
                    final Activity activity4 = activity;
                    NavGraphBuilderKt.composable$default(navGraphBuilder, path3, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(2039522272, true, new Function3<NavBackStackEntry, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHostKt.AssuranceNavHost.1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((NavBackStackEntry) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(NavBackStackEntry navBackStackEntry, Composer composer2, int i5) {
                            Intrinsics.checkNotNullParameter(navBackStackEntry, "it");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2039522272, i5, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:69)");
                            }
                            AssuranceDestination assuranceDestination4 = assuranceDestination3;
                            AssuranceDestination.ErrorDestination errorDestination = assuranceDestination4 instanceof AssuranceDestination.ErrorDestination ? (AssuranceDestination.ErrorDestination) assuranceDestination4 : null;
                            if (errorDestination == null) {
                                Activity activity5 = activity4;
                                if (activity5 != null) {
                                    activity5.finish();
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            AssuranceConstants.AssuranceConnectionError error = errorDestination.getDisconnected().getError();
                            if (error == null) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            } else {
                                AssuranceErrorScreenKt.AssuranceErrorScreen(error, composer2, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }
                    }), 6, (Object) null);
                    String path4 = AssuranceNavRoute.UnknownRoute.INSTANCE.getPath();
                    final Activity activity5 = activity;
                    NavGraphBuilderKt.composable$default(navGraphBuilder, path4, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(999230433, true, new Function3<NavBackStackEntry, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHostKt.AssuranceNavHost.1.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((NavBackStackEntry) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(NavBackStackEntry navBackStackEntry, Composer composer2, int i5) {
                            Intrinsics.checkNotNullParameter(navBackStackEntry, "it");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(999230433, i5, -1, "com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHost.<anonymous>.<anonymous> (AssuranceNavHost.kt:81)");
                            }
                            Activity activity6 = activity5;
                            if (activity6 != null) {
                                activity6.finish();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), 6, (Object) null);
                }
            }, composerStartRestartGroup, 8, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            navHostController = navHostController2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.AssuranceNavHostKt.AssuranceNavHost.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(Composer composer2, int i5) throws NoWhenBranchMatchedException {
                AssuranceNavHostKt.AssuranceNavHost(navHostController, sessionPhase, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
