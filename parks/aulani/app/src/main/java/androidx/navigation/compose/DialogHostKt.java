package androidx.navigation.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.navigation.NavBackStackEntry;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DialogHost.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"DialogHost", "", "dialogNavigator", "Landroidx/navigation/compose/DialogNavigator;", "(Landroidx/navigation/compose/DialogNavigator;Landroidx/compose/runtime/Composer;I)V", "navigation-compose_release"}, k = 2, mv = {1, 6, 0}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class DialogHostKt {
    public static final void DialogHost(final DialogNavigator dialogNavigator, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(dialogNavigator, "dialogNavigator");
        Composer composerStartRestartGroup = composer.startRestartGroup(875187441);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DialogHost)33@1283L29,34@1366L16,35@1410L36,36@1468L36,*40@1631L623:DialogHost.kt#opm8kd");
        if (((((i & 14) == 0 ? (composerStartRestartGroup.changed(dialogNavigator) ? 4 : 2) | i : i) & 11) ^ 2) != 0 || !composerStartRestartGroup.getSkipping()) {
            final SaveableStateHolder saveableStateHolderRememberSaveableStateHolder = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
            State stateCollectAsState = SnapshotStateKt.collectAsState(dialogNavigator.getBackStack$navigation_compose_release(), (CoroutineContext) null, composerStartRestartGroup, 8, 1);
            List<NavBackStackEntry> listRememberVisibleList = NavHostKt.rememberVisibleList(m312DialogHost$lambda0(stateCollectAsState), composerStartRestartGroup, 8);
            NavHostKt.PopulateVisibleList(listRememberVisibleList, m312DialogHost$lambda0(stateCollectAsState), composerStartRestartGroup, 64);
            for (final NavBackStackEntry navBackStackEntry : listRememberVisibleList) {
                final DialogNavigator.Destination destination = (DialogNavigator.Destination) navBackStackEntry.getDestination();
                AndroidDialog_androidKt.Dialog(new Function0<Unit>() { // from class: androidx.navigation.compose.DialogHostKt$DialogHost$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m313invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m313invoke() {
                        dialogNavigator.dismiss$navigation_compose_release(navBackStackEntry);
                    }
                }, destination.getDialogProperties(), ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819896195, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.DialogHostKt$DialogHost$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i2) {
                        ComposerKt.sourceInformation(composer2, "C46@1955L108,50@2077L167:DialogHost.kt#opm8kd");
                        if (((i2 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                            NavBackStackEntry navBackStackEntry2 = navBackStackEntry;
                            SaveableStateHolder saveableStateHolder = saveableStateHolderRememberSaveableStateHolder;
                            final DialogNavigator.Destination destination2 = destination;
                            final NavBackStackEntry navBackStackEntry3 = navBackStackEntry;
                            NavBackStackEntryProviderKt.LocalOwnersProvider(navBackStackEntry2, saveableStateHolder, ComposableLambdaKt.composableLambda(composer2, -819895998, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.DialogHostKt$DialogHost$1$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3) {
                                    ComposerKt.sourceInformation(composer3, "C47@2026L23:DialogHost.kt#opm8kd");
                                    if (((i3 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                    } else {
                                        destination2.getContent$navigation_compose_release().invoke(navBackStackEntry3, composer3, 8);
                                    }
                                }
                            }), composer2, 456);
                            NavBackStackEntry navBackStackEntry4 = navBackStackEntry;
                            final DialogNavigator dialogNavigator2 = dialogNavigator;
                            final NavBackStackEntry navBackStackEntry5 = navBackStackEntry;
                            EffectsKt.DisposableEffect(navBackStackEntry4, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.navigation.compose.DialogHostKt$DialogHost$1$2.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                    Intrinsics.checkNotNullParameter(disposableEffectScope, "$this$DisposableEffect");
                                    final DialogNavigator dialogNavigator3 = dialogNavigator2;
                                    final NavBackStackEntry navBackStackEntry6 = navBackStackEntry5;
                                    return new DisposableEffectResult() { // from class: androidx.navigation.compose.DialogHostKt$DialogHost$1$2$2$invoke$$inlined$onDispose$1
                                        public void dispose() {
                                            dialogNavigator3.onTransitionComplete$navigation_compose_release(navBackStackEntry6);
                                        }
                                    };
                                }
                            }, composer2, 8);
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, RendererCapabilities.DECODER_SUPPORT_MASK, 0);
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.DialogHostKt.DialogHost.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                DialogHostKt.DialogHost(dialogNavigator, composer2, i | 1);
            }
        });
    }

    /* JADX INFO: renamed from: DialogHost$lambda-0, reason: not valid java name */
    private static final List<NavBackStackEntry> m312DialogHost$lambda0(State<? extends List<NavBackStackEntry>> state) {
        return (List) state.getValue();
    }
}
