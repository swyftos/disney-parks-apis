package androidx.navigation.compose;

import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.media3.container.NalUnitUtil;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraph;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavHost.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001aL\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0001¢\u0006\u0002\u0010\u0016\u001a%\u0010\u0017\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00130\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0001¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"NavHost", "", "navController", "Landroidx/navigation/NavHostController;", "graph", "Landroidx/navigation/NavGraph;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/navigation/NavHostController;Landroidx/navigation/NavGraph;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "startDestination", "", "route", "builder", "Lkotlin/Function1;", "Landroidx/navigation/NavGraphBuilder;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/navigation/NavHostController;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberVisibleList", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/navigation/NavBackStackEntry;", "transitionsInProgress", "", "(Ljava/util/Collection;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "PopulateVisibleList", "", "(Ljava/util/List;Ljava/util/Collection;Landroidx/compose/runtime/Composer;I)V", "navigation-compose_release"}, k = 2, mv = {1, 6, 0}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class NavHostKt {
    public static final void NavHost(final NavHostController navHostController, final String str, Modifier modifier, String str2, final Function1<? super NavGraphBuilder, Unit> function1, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(navHostController, "navController");
        Intrinsics.checkNotNullParameter(str, "startDestination");
        Intrinsics.checkNotNullParameter(function1, "builder");
        Composer composerStartRestartGroup = composer.startRestartGroup(1822170819);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavHost)P(2,4,1,3)70@2724L126,68@2684L190:NavHost.kt#opm8kd");
        Modifier modifier2 = (i2 & 4) != 0 ? (Modifier) Modifier.Companion : modifier;
        String str3 = (i2 & 8) != 0 ? null : str2;
        composerStartRestartGroup.startReplaceableGroup(-3686095);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
        boolean zChanged = composerStartRestartGroup.changed(str3) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(function1);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navHostController.get_navigatorProvider(), str, str3);
            function1.invoke(navGraphBuilder);
            objRememberedValue = navGraphBuilder.build();
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        NavHost(navHostController, (NavGraph) objRememberedValue, modifier2, composerStartRestartGroup, (i & 896) | 72, 0);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final Modifier modifier3 = modifier2;
        final String str4 = str3;
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.NavHostKt.NavHost.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                NavHostKt.NavHost(navHostController, str, modifier3, str4, function1, composer2, i | 1, i2);
            }
        });
    }

    public static final void NavHost(final NavHostController navHostController, final NavGraph navGraph, Modifier modifier, Composer composer, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(navHostController, "navController");
        Intrinsics.checkNotNullParameter(navGraph, "graph");
        Composer composerStartRestartGroup = composer.startRestartGroup(1822171735);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavHost)P(2)96@3564L7,*97@3640L7,100@3823L7,111@4327L170,121@4588L29,128@4959L16,129@5048L16,130@5104L42,131@5174L30,132@5238L42,133@5302L30,137@5463L33,174@6960L27:NavHost.kt#opm8kd");
        final Modifier modifier2 = (i2 & 4) != 0 ? (Modifier) Modifier.Companion : modifier;
        CompositionLocal localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object objConsume = composerStartRestartGroup.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
        LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume;
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composerStartRestartGroup, 8);
        if (current == null) {
            throw new IllegalStateException("NavHost requires a ViewModelStoreOwner to be provided via LocalViewModelStoreOwner".toString());
        }
        OnBackPressedDispatcherOwner current2 = LocalOnBackPressedDispatcherOwner.INSTANCE.getCurrent(composerStartRestartGroup, 8);
        OnBackPressedDispatcher onBackPressedDispatcher = current2 == null ? null : current2.getOnBackPressedDispatcher();
        navHostController.setLifecycleOwner(lifecycleOwner);
        ViewModelStore viewModelStore = current.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStoreOwner.viewModelStore");
        navHostController.setViewModelStore(viewModelStore);
        if (onBackPressedDispatcher != null) {
            navHostController.setOnBackPressedDispatcher(onBackPressedDispatcher);
        }
        EffectsKt.DisposableEffect(navHostController, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.navigation.compose.NavHostKt.NavHost.3
            {
                super(1);
            }

            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                Intrinsics.checkNotNullParameter(disposableEffectScope, "$this$DisposableEffect");
                navHostController.enableOnBackPressed(true);
                final NavHostController navHostController2 = navHostController;
                return new DisposableEffectResult() { // from class: androidx.navigation.compose.NavHostKt$NavHost$3$invoke$$inlined$onDispose$1
                    public void dispose() {
                        navHostController2.enableOnBackPressed(false);
                    }
                };
            }
        }, composerStartRestartGroup, 8);
        navHostController.setGraph(navGraph);
        final SaveableStateHolder saveableStateHolderRememberSaveableStateHolder = SaveableStateHolderKt.rememberSaveableStateHolder(composerStartRestartGroup, 0);
        Navigator navigator = navHostController.get_navigatorProvider().getNavigator(ComposeNavigator.NAME);
        final ComposeNavigator composeNavigator = navigator instanceof ComposeNavigator ? (ComposeNavigator) navigator : null;
        if (composeNavigator == null) {
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.NavHostKt$NavHost$composeNavigator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    NavHostKt.NavHost(navHostController, navGraph, modifier2, composer2, i | 1, i2);
                }
            });
            return;
        }
        final State stateCollectAsState = SnapshotStateKt.collectAsState(composeNavigator.getBackStack$navigation_compose_release(), (CoroutineContext) null, composerStartRestartGroup, 8, 1);
        final State stateCollectAsState2 = SnapshotStateKt.collectAsState(composeNavigator.getTransitionsInProgress$navigation_compose_release(), (CoroutineContext) null, composerStartRestartGroup, 8, 1);
        List listRememberVisibleList = rememberVisibleList(m316NavHost$lambda3(stateCollectAsState2), composerStartRestartGroup, 8);
        List listRememberVisibleList2 = rememberVisibleList(m315NavHost$lambda2(stateCollectAsState), composerStartRestartGroup, 8);
        List list = listRememberVisibleList;
        PopulateVisibleList(list, m316NavHost$lambda3(stateCollectAsState2), composerStartRestartGroup, 64);
        List list2 = listRememberVisibleList2;
        PopulateVisibleList(list2, m315NavHost$lambda2(stateCollectAsState), composerStartRestartGroup, 64);
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.lastOrNull(list);
        if (navBackStackEntry == null) {
            navBackStackEntry = (NavBackStackEntry) CollectionsKt.lastOrNull(list2);
        }
        composerStartRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(remember):Composables.kt#9igjgp");
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) objRememberedValue;
        composerStartRestartGroup.startReplaceableGroup(1822173827);
        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5678L1074");
        if (navBackStackEntry != null) {
            Modifier modifier3 = modifier2;
            CrossfadeKt.Crossfade(navBackStackEntry.getId(), modifier3, (FiniteAnimationSpec) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -819892005, true, new Function3<String, Composer, Integer, Unit>() { // from class: androidx.navigation.compose.NavHostKt.NavHost.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(str, "it");
                    ComposerKt.sourceInformation(composer2, "C151@6128L614,151@6100L642:NavHost.kt#opm8kd");
                    if ((i3 & 14) == 0) {
                        i3 |= composer2.changed(str) ? 4 : 2;
                    }
                    if (((i3 & 91) ^ 18) == 0 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    Object obj = null;
                    Object obj2 = null;
                    for (Object obj3 : NavHostKt.m316NavHost$lambda3(stateCollectAsState2)) {
                        if (Intrinsics.areEqual(str, ((NavBackStackEntry) obj3).getId())) {
                            obj2 = obj3;
                        }
                    }
                    final NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj2;
                    if (navBackStackEntry2 == null) {
                        List listM315NavHost$lambda2 = NavHostKt.m315NavHost$lambda2(stateCollectAsState);
                        ListIterator listIterator = listM315NavHost$lambda2.listIterator(listM315NavHost$lambda2.size());
                        while (listIterator.hasPrevious()) {
                            Object objPrevious = listIterator.previous();
                            if (Intrinsics.areEqual(str, ((NavBackStackEntry) objPrevious).getId())) {
                                obj = objPrevious;
                                break;
                            }
                        }
                        navBackStackEntry2 = (NavBackStackEntry) obj;
                    }
                    composer2.startReplaceableGroup(1915606363);
                    ComposerKt.sourceInformation(composer2, "148@5940L147");
                    if (navBackStackEntry2 != null) {
                        NavBackStackEntryProviderKt.LocalOwnersProvider(navBackStackEntry2, saveableStateHolderRememberSaveableStateHolder, ComposableLambdaKt.composableLambda(composer2, -819891757, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.NavHostKt.NavHost.4.1
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj4, Object obj5) {
                                invoke((Composer) obj4, ((Number) obj5).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i4) {
                                ComposerKt.sourceInformation(composer3, "C149@6055L18:NavHost.kt#opm8kd");
                                if (((i4 & 11) ^ 2) == 0 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                } else {
                                    ((ComposeNavigator.Destination) navBackStackEntry2.getDestination()).getContent$navigation_compose_release().invoke(navBackStackEntry2, composer3, 8);
                                }
                            }
                        }), composer2, 456);
                    }
                    composer2.endReplaceableGroup();
                    final MutableState<Boolean> mutableState2 = mutableState;
                    final State<Set<NavBackStackEntry>> state = stateCollectAsState2;
                    final ComposeNavigator composeNavigator2 = composeNavigator;
                    composer2.startReplaceableGroup(-3686095);
                    ComposerKt.sourceInformation(composer2, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                    boolean zChanged = composer2.changed(mutableState2) | composer2.changed(state) | composer2.changed(composeNavigator2);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        objRememberedValue2 = (Function1) new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.navigation.compose.NavHostKt$NavHost$4$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                Intrinsics.checkNotNullParameter(disposableEffectScope, "$this$DisposableEffect");
                                if (NavHostKt.m317NavHost$lambda5(mutableState2)) {
                                    Set setM316NavHost$lambda3 = NavHostKt.m316NavHost$lambda3(state);
                                    ComposeNavigator composeNavigator3 = composeNavigator2;
                                    Iterator it = setM316NavHost$lambda3.iterator();
                                    while (it.hasNext()) {
                                        composeNavigator3.onTransitionComplete$navigation_compose_release((NavBackStackEntry) it.next());
                                    }
                                    NavHostKt.m318NavHost$lambda6(mutableState2, false);
                                }
                                final State<Set<NavBackStackEntry>> state2 = state;
                                final ComposeNavigator composeNavigator4 = composeNavigator2;
                                return new DisposableEffectResult() { // from class: androidx.navigation.compose.NavHostKt$NavHost$4$2$1$invoke$$inlined$onDispose$1
                                    public void dispose() {
                                        Iterator it2 = NavHostKt.m316NavHost$lambda3(state2).iterator();
                                        while (it2.hasNext()) {
                                            composeNavigator4.onTransitionComplete$navigation_compose_release((NavBackStackEntry) it2.next());
                                        }
                                    }
                                };
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    composer2.endReplaceableGroup();
                    EffectsKt.DisposableEffect(navBackStackEntry2, (Function1) objRememberedValue2, composer2, 8);
                }
            }), composerStartRestartGroup, ((i >> 3) & 112) | 3072, 4);
            modifier2 = modifier3;
        }
        composerStartRestartGroup.endReplaceableGroup();
        Navigator navigator2 = navHostController.get_navigatorProvider().getNavigator(DialogNavigator.NAME);
        DialogNavigator dialogNavigator = navigator2 instanceof DialogNavigator ? (DialogNavigator) navigator2 : null;
        if (dialogNavigator == null) {
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup2 == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.NavHostKt$NavHost$dialogNavigator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    NavHostKt.NavHost(navHostController, navGraph, modifier2, composer2, i | 1, i2);
                }
            });
            return;
        }
        DialogHostKt.DialogHost(dialogNavigator, composerStartRestartGroup, 0);
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup3.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.NavHostKt.NavHost.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                NavHostKt.NavHost(navHostController, navGraph, modifier2, composer2, i | 1, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NavHost$lambda-5, reason: not valid java name */
    public static final boolean m317NavHost$lambda5(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NavHost$lambda-6, reason: not valid java name */
    public static final void m318NavHost$lambda6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    public static final void PopulateVisibleList(final List<NavBackStackEntry> list, final Collection<NavBackStackEntry> collection, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(collection, "transitionsInProgress");
        Composer composerStartRestartGroup = composer.startRestartGroup(2019779279);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PopulateVisibleList)*182@7182L876:NavHost.kt#opm8kd");
        for (NavBackStackEntry navBackStackEntry : collection) {
            EffectsKt.DisposableEffect(navBackStackEntry.getLifecycle(), new NavHostKt$PopulateVisibleList$1$1(navBackStackEntry, list), composerStartRestartGroup, 8);
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.navigation.compose.NavHostKt.PopulateVisibleList.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                NavHostKt.PopulateVisibleList(list, collection, composer2, i | 1);
            }
        });
    }

    public static final SnapshotStateList<NavBackStackEntry> rememberVisibleList(Collection<NavBackStackEntry> collection, Composer composer, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(collection, "transitionsInProgress");
        composer.startReplaceableGroup(-151235577);
        ComposerKt.sourceInformation(composer, "C(rememberVisibleList)207@8173L299:NavHost.kt#opm8kd");
        composer.startReplaceableGroup(-3686930);
        ComposerKt.sourceInformation(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = composer.changed(collection);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            obj = objRememberedValue;
            SnapshotStateList snapshotStateListMutableStateListOf = SnapshotStateKt.mutableStateListOf();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collection) {
                if (((NavBackStackEntry) obj2).getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                    arrayList.add(obj2);
                }
            }
            snapshotStateListMutableStateListOf.addAll(arrayList);
            composer.updateRememberedValue(snapshotStateListMutableStateListOf);
            obj = snapshotStateListMutableStateListOf;
        }
        obj = objRememberedValue;
        composer.endReplaceableGroup();
        SnapshotStateList<NavBackStackEntry> snapshotStateList = (SnapshotStateList) obj;
        composer.endReplaceableGroup();
        return snapshotStateList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NavHost$lambda-2, reason: not valid java name */
    public static final List<NavBackStackEntry> m315NavHost$lambda2(State<? extends List<NavBackStackEntry>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NavHost$lambda-3, reason: not valid java name */
    public static final Set<NavBackStackEntry> m316NavHost$lambda3(State<? extends Set<NavBackStackEntry>> state) {
        return (Set) state.getValue();
    }
}
