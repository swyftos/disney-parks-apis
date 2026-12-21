package androidx.fragment.compose;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import apptentive.com.android.encryption.KeyResolver23;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a[\u0010\r\u001a\u00020\u000b\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/Fragment;", "T", "Ljava/lang/Class;", "clazz", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/fragment/compose/FragmentState;", "fragmentState", "Landroid/os/Bundle;", "arguments", "Lkotlin/Function1;", "", "onUpdate", "AndroidFragment", "(Ljava/lang/Class;Landroidx/compose/ui/Modifier;Landroidx/fragment/compose/FragmentState;Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "fragment-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFragment.kt\nandroidx/fragment/compose/AndroidFragmentKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,170:1\n76#2:171\n76#2:178\n1097#3,6:172\n1097#3,6:179\n1097#3,6:185\n*S KotlinDebug\n*F\n+ 1 AndroidFragment.kt\nandroidx/fragment/compose/AndroidFragmentKt\n*L\n88#1:171\n92#1:178\n89#1:172,6\n93#1:179,6\n96#1:185,6\n*E\n"})
public final class AndroidFragmentKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:103:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0129  */
    /* JADX WARN: Code duplicated, block: B:97:0x0131  */
    public static final <T extends Fragment> void AndroidFragment(final Class<T> cls, Modifier modifier, FragmentState fragmentState, Bundle bundle, Function1<? super T, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final FragmentState fragmentState2;
        final Bundle bundle2;
        int i4;
        Function1<? super T, Unit> function2;
        int i5;
        Modifier modifier3;
        FragmentState fragmentStateRememberFragmentState;
        Bundle bundle3;
        int i6;
        FragmentState fragmentState3;
        Function1<? super T, Unit> function3;
        Bundle bundle4;
        final State stateRememberUpdatedState;
        final int currentCompositeKeyHash;
        View view;
        boolean zChanged;
        Object objRememberedValue;
        final FragmentManager fragmentManager;
        final Context context;
        Object objRememberedValue2;
        Composer.Companion companion;
        final FragmentContainerViewFactory fragmentContainerViewFactory;
        boolean zChangedInstance;
        Object obj;
        Composer composer2;
        final Function1<? super T, Unit> function4;
        final Modifier modifier4;
        final FragmentState fragmentState4;
        final Bundle bundle5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1012439764);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(cls) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    fragmentState2 = fragmentState;
                    int i8 = composerStartRestartGroup.changed(fragmentState2) ? KeyResolver23.KEY_LENGTH : 128;
                    i3 |= i8;
                } else {
                    fragmentState2 = fragmentState;
                }
                i3 |= i8;
            } else {
                fragmentState2 = fragmentState;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    bundle2 = bundle;
                    int i9 = composerStartRestartGroup.changedInstance(bundle2) ? 2048 : 1024;
                    i3 |= i9;
                } else {
                    bundle2 = bundle;
                }
                i3 |= i9;
            } else {
                bundle2 = bundle;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                            i3 &= -897;
                        } else {
                            fragmentStateRememberFragmentState = fragmentState2;
                        }
                        if ((i2 & 8) != 0) {
                            bundle3 = Bundle.EMPTY;
                            i3 &= -7169;
                        } else {
                            bundle3 = bundle2;
                        }
                        if (i4 != 0) {
                            i6 = i3;
                            fragmentState3 = fragmentStateRememberFragmentState;
                            bundle4 = bundle3;
                            function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                                /* JADX WARN: Incorrect types in method signature: (TT;)V */
                                public final void invoke(Fragment fragment) {
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((Fragment) obj2);
                                    return Unit.INSTANCE;
                                }
                            };
                        } else {
                            i6 = i3;
                            fragmentState3 = fragmentStateRememberFragmentState;
                            function3 = function2;
                            bundle4 = bundle3;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        i6 = i3;
                        modifier3 = modifier2;
                        fragmentState3 = fragmentState2;
                        function3 = function2;
                        bundle4 = bundle2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1012439764, i6, -1, "androidx.fragment.compose.AndroidFragment (AndroidFragment.kt:84)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i6 >> 12) & 14);
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
                    composerStartRestartGroup.startReplaceableGroup(485393906);
                    zChanged = composerStartRestartGroup.changed(view);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = FragmentManager.findFragmentManager(view);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    fragmentManager = (FragmentManager) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                    composerStartRestartGroup.startReplaceableGroup(485398332);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    companion = Composer.INSTANCE;
                    if (objRememberedValue2 == companion.getEmpty()) {
                        objRememberedValue2 = new FragmentContainerViewFactory(currentCompositeKeyHash);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    fragmentContainerViewFactory = (FragmentContainerViewFactory) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    AndroidView_androidKt.AndroidView(fragmentContainerViewFactory, modifier3, null, composerStartRestartGroup, i6 & 112, 4);
                    Modifier modifier5 = modifier3;
                    Object[] objArr = {fragmentManager, fragmentContainerViewFactory, cls, fragmentState3};
                    composerStartRestartGroup.startReplaceableGroup(485406992);
                    zChangedInstance = composerStartRestartGroup.changedInstance(fragmentManager) | composerStartRestartGroup.changedInstance(fragmentContainerViewFactory) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(cls) | ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(fragmentState3)) || (i6 & 384) == 256) | composerStartRestartGroup.changedInstance(bundle4) | composerStartRestartGroup.changed(currentCompositeKeyHash) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                        fragmentState2 = fragmentState3;
                        bundle2 = bundle4;
                        composer2 = composerStartRestartGroup;
                        obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                                final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                                if (fragmentFindFragmentById == null) {
                                    fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                    FragmentState fragmentState5 = fragmentState2;
                                    Bundle bundle6 = bundle2;
                                    FragmentManager fragmentManager2 = fragmentManager;
                                    FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                    int i10 = currentCompositeKeyHash;
                                    fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                    fragmentFindFragmentById.setArguments(bundle6);
                                    FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                    if (fragmentManager2.isStateSaved()) {
                                        booleanRef.element = true;
                                        fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                            @Override // androidx.lifecycle.DefaultLifecycleObserver
                                            public void onStart(LifecycleOwner owner) {
                                                booleanRef.element = false;
                                                fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                            }
                                        });
                                        fragmentTransactionAdd.commitNowAllowingStateLoss();
                                    } else {
                                        fragmentTransactionAdd.commitNow();
                                    }
                                }
                                fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                                Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                                Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                                function5.invoke(fragmentFindFragmentById);
                                final FragmentManager fragmentManager3 = fragmentManager;
                                final FragmentState fragmentState6 = fragmentState2;
                                return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                        if (booleanRef.element) {
                                            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                        } else {
                                            if (fragmentManager3.isStateSaved()) {
                                                return;
                                            }
                                            FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                            fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                            fragmentTransactionBeginTransaction2.commitNow();
                                        }
                                    }
                                };
                            }
                        };
                        composer2.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue3;
                        fragmentState2 = fragmentState3;
                        bundle2 = bundle4;
                        composer2 = composerStartRestartGroup;
                    }
                    composer2.endReplaceableGroup();
                    EffectsKt.DisposableEffect(objArr, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function3;
                    modifier4 = modifier5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier4 = modifier2;
                    composer2 = composerStartRestartGroup;
                    function4 = function2;
                }
                fragmentState4 = fragmentState2;
                bundle5 = bundle2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            invoke((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i10) {
                            AndroidFragmentKt.AndroidFragment(cls, modifier4, fragmentState4, bundle5, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function2 = function1;
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1012439764, i6, -1, "androidx.fragment.compose.AndroidFragment (AndroidFragment.kt:84)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i6 >> 12) & 14);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
                composerStartRestartGroup.startReplaceableGroup(485393906);
                zChanged = composerStartRestartGroup.changed(view);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                fragmentManager = (FragmentManager) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                composerStartRestartGroup.startReplaceableGroup(485398332);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new FragmentContainerViewFactory(currentCompositeKeyHash);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                fragmentContainerViewFactory = (FragmentContainerViewFactory) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                AndroidView_androidKt.AndroidView(fragmentContainerViewFactory, modifier3, null, composerStartRestartGroup, i6 & 112, 4);
                Modifier modifier6 = modifier3;
                Object[] objArr2 = {fragmentManager, fragmentContainerViewFactory, cls, fragmentState3};
                composerStartRestartGroup.startReplaceableGroup(485406992);
                zChangedInstance = composerStartRestartGroup.changedInstance(fragmentManager) | composerStartRestartGroup.changedInstance(fragmentContainerViewFactory) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(cls) | ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(fragmentState3)) || (i6 & 384) == 256) | composerStartRestartGroup.changedInstance(bundle4) | composerStartRestartGroup.changed(currentCompositeKeyHash) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                } else {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                }
                composer2.endReplaceableGroup();
                EffectsKt.DisposableEffect(objArr2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
                modifier4 = modifier6;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1012439764, i6, -1, "androidx.fragment.compose.AndroidFragment (AndroidFragment.kt:84)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i6 >> 12) & 14);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
                composerStartRestartGroup.startReplaceableGroup(485393906);
                zChanged = composerStartRestartGroup.changed(view);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                fragmentManager = (FragmentManager) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                composerStartRestartGroup.startReplaceableGroup(485398332);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new FragmentContainerViewFactory(currentCompositeKeyHash);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                fragmentContainerViewFactory = (FragmentContainerViewFactory) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                AndroidView_androidKt.AndroidView(fragmentContainerViewFactory, modifier3, null, composerStartRestartGroup, i6 & 112, 4);
                Modifier modifier7 = modifier3;
                Object[] objArr3 = {fragmentManager, fragmentContainerViewFactory, cls, fragmentState3};
                composerStartRestartGroup.startReplaceableGroup(485406992);
                zChangedInstance = composerStartRestartGroup.changedInstance(fragmentManager) | composerStartRestartGroup.changedInstance(fragmentContainerViewFactory) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(cls) | ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(fragmentState3)) || (i6 & 384) == 256) | composerStartRestartGroup.changedInstance(bundle4) | composerStartRestartGroup.changed(currentCompositeKeyHash) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                } else {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                }
                composer2.endReplaceableGroup();
                EffectsKt.DisposableEffect(objArr3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
                modifier4 = modifier7;
            }
            fragmentState4 = fragmentState2;
            bundle5 = bundle2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        AndroidFragmentKt.AndroidFragment(cls, modifier4, fragmentState4, bundle5, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                fragmentState2 = fragmentState;
                if (composerStartRestartGroup.changed(fragmentState2)) {
                }
                i3 |= i8;
            } else {
                fragmentState2 = fragmentState;
            }
            i3 |= i8;
        } else {
            fragmentState2 = fragmentState;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                bundle2 = bundle;
                if (composerStartRestartGroup.changedInstance(bundle2)) {
                }
                i3 |= i9;
            } else {
                bundle2 = bundle;
            }
            i3 |= i9;
        } else {
            bundle2 = bundle;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function2 = function1;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1012439764, i6, -1, "androidx.fragment.compose.AndroidFragment (AndroidFragment.kt:84)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i6 >> 12) & 14);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
                composerStartRestartGroup.startReplaceableGroup(485393906);
                zChanged = composerStartRestartGroup.changed(view);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                fragmentManager = (FragmentManager) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                composerStartRestartGroup.startReplaceableGroup(485398332);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new FragmentContainerViewFactory(currentCompositeKeyHash);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                fragmentContainerViewFactory = (FragmentContainerViewFactory) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                AndroidView_androidKt.AndroidView(fragmentContainerViewFactory, modifier3, null, composerStartRestartGroup, i6 & 112, 4);
                Modifier modifier8 = modifier3;
                Object[] objArr4 = {fragmentManager, fragmentContainerViewFactory, cls, fragmentState3};
                composerStartRestartGroup.startReplaceableGroup(485406992);
                zChangedInstance = composerStartRestartGroup.changedInstance(fragmentManager) | composerStartRestartGroup.changedInstance(fragmentContainerViewFactory) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(cls) | ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(fragmentState3)) || (i6 & 384) == 256) | composerStartRestartGroup.changedInstance(bundle4) | composerStartRestartGroup.changed(currentCompositeKeyHash) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                } else {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                }
                composer2.endReplaceableGroup();
                EffectsKt.DisposableEffect(objArr4, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
                modifier4 = modifier8;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                        i3 &= -897;
                    } else {
                        fragmentStateRememberFragmentState = fragmentState2;
                    }
                    if ((i2 & 8) != 0) {
                        bundle3 = Bundle.EMPTY;
                        i3 &= -7169;
                    } else {
                        bundle3 = bundle2;
                    }
                    if (i4 != 0) {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        bundle4 = bundle3;
                        function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                            /* JADX WARN: Incorrect types in method signature: (TT;)V */
                            public final void invoke(Fragment fragment) {
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((Fragment) obj2);
                                return Unit.INSTANCE;
                            }
                        };
                    } else {
                        i6 = i3;
                        fragmentState3 = fragmentStateRememberFragmentState;
                        function3 = function2;
                        bundle4 = bundle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1012439764, i6, -1, "androidx.fragment.compose.AndroidFragment (AndroidFragment.kt:84)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i6 >> 12) & 14);
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
                composerStartRestartGroup.startReplaceableGroup(485393906);
                zChanged = composerStartRestartGroup.changed(view);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = FragmentManager.findFragmentManager(view);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                fragmentManager = (FragmentManager) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                composerStartRestartGroup.startReplaceableGroup(485398332);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                companion = Composer.INSTANCE;
                if (objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new FragmentContainerViewFactory(currentCompositeKeyHash);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                fragmentContainerViewFactory = (FragmentContainerViewFactory) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                AndroidView_androidKt.AndroidView(fragmentContainerViewFactory, modifier3, null, composerStartRestartGroup, i6 & 112, 4);
                Modifier modifier9 = modifier3;
                Object[] objArr5 = {fragmentManager, fragmentContainerViewFactory, cls, fragmentState3};
                composerStartRestartGroup.startReplaceableGroup(485406992);
                zChangedInstance = composerStartRestartGroup.changedInstance(fragmentManager) | composerStartRestartGroup.changedInstance(fragmentContainerViewFactory) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(cls) | ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(fragmentState3)) || (i6 & 384) == 256) | composerStartRestartGroup.changedInstance(bundle4) | composerStartRestartGroup.changed(currentCompositeKeyHash) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                } else {
                    fragmentState2 = fragmentState3;
                    bundle2 = bundle4;
                    composer2 = composerStartRestartGroup;
                    obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                            if (fragmentFindFragmentById == null) {
                                fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                                FragmentState fragmentState5 = fragmentState2;
                                Bundle bundle6 = bundle2;
                                FragmentManager fragmentManager2 = fragmentManager;
                                FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                                int i10 = currentCompositeKeyHash;
                                fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                                fragmentFindFragmentById.setArguments(bundle6);
                                FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                                if (fragmentManager2.isStateSaved()) {
                                    booleanRef.element = true;
                                    fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                        @Override // androidx.lifecycle.DefaultLifecycleObserver
                                        public void onStart(LifecycleOwner owner) {
                                            booleanRef.element = false;
                                            fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                        }
                                    });
                                    fragmentTransactionAdd.commitNowAllowingStateLoss();
                                } else {
                                    fragmentTransactionAdd.commitNow();
                                }
                            }
                            fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                            Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                            Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                            function5.invoke(fragmentFindFragmentById);
                            final FragmentManager fragmentManager3 = fragmentManager;
                            final FragmentState fragmentState6 = fragmentState2;
                            return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                    if (booleanRef.element) {
                                        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    } else {
                                        if (fragmentManager3.isStateSaved()) {
                                            return;
                                        }
                                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                        fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                        fragmentTransactionBeginTransaction2.commitNow();
                                    }
                                }
                            };
                        }
                    };
                    composer2.updateRememberedValue(obj);
                }
                composer2.endReplaceableGroup();
                EffectsKt.DisposableEffect(objArr5, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function3;
                modifier4 = modifier9;
            }
            fragmentState4 = fragmentState2;
            bundle5 = bundle2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i10) {
                        AndroidFragmentKt.AndroidFragment(cls, modifier4, fragmentState4, bundle5, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        function2 = function1;
        if ((i3 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                    i3 &= -897;
                } else {
                    fragmentStateRememberFragmentState = fragmentState2;
                }
                if ((i2 & 8) != 0) {
                    bundle3 = Bundle.EMPTY;
                    i3 &= -7169;
                } else {
                    bundle3 = bundle2;
                }
                if (i4 != 0) {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    bundle4 = bundle3;
                    function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                        /* JADX WARN: Incorrect types in method signature: (TT;)V */
                        public final void invoke(Fragment fragment) {
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Fragment) obj2);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    function3 = function2;
                    bundle4 = bundle3;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                    i3 &= -897;
                } else {
                    fragmentStateRememberFragmentState = fragmentState2;
                }
                if ((i2 & 8) != 0) {
                    bundle3 = Bundle.EMPTY;
                    i3 &= -7169;
                } else {
                    bundle3 = bundle2;
                }
                if (i4 != 0) {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    bundle4 = bundle3;
                    function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                        /* JADX WARN: Incorrect types in method signature: (TT;)V */
                        public final void invoke(Fragment fragment) {
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Fragment) obj2);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    function3 = function2;
                    bundle4 = bundle3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1012439764, i6, -1, "androidx.fragment.compose.AndroidFragment (AndroidFragment.kt:84)");
            }
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i6 >> 12) & 14);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
            composerStartRestartGroup.startReplaceableGroup(485393906);
            zChanged = composerStartRestartGroup.changed(view);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = FragmentManager.findFragmentManager(view);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = FragmentManager.findFragmentManager(view);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            fragmentManager = (FragmentManager) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            composerStartRestartGroup.startReplaceableGroup(485398332);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new FragmentContainerViewFactory(currentCompositeKeyHash);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            fragmentContainerViewFactory = (FragmentContainerViewFactory) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            AndroidView_androidKt.AndroidView(fragmentContainerViewFactory, modifier3, null, composerStartRestartGroup, i6 & 112, 4);
            Modifier modifier10 = modifier3;
            Object[] objArr6 = {fragmentManager, fragmentContainerViewFactory, cls, fragmentState3};
            composerStartRestartGroup.startReplaceableGroup(485406992);
            zChangedInstance = composerStartRestartGroup.changedInstance(fragmentManager) | composerStartRestartGroup.changedInstance(fragmentContainerViewFactory) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(cls) | ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(fragmentState3)) || (i6 & 384) == 256) | composerStartRestartGroup.changedInstance(bundle4) | composerStartRestartGroup.changed(currentCompositeKeyHash) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                fragmentState2 = fragmentState3;
                bundle2 = bundle4;
                composer2 = composerStartRestartGroup;
                obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                        if (fragmentFindFragmentById == null) {
                            fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                            FragmentState fragmentState5 = fragmentState2;
                            Bundle bundle6 = bundle2;
                            FragmentManager fragmentManager2 = fragmentManager;
                            FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                            int i10 = currentCompositeKeyHash;
                            fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                            fragmentFindFragmentById.setArguments(bundle6);
                            FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                            if (fragmentManager2.isStateSaved()) {
                                booleanRef.element = true;
                                fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public void onStart(LifecycleOwner owner) {
                                        booleanRef.element = false;
                                        fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                    }
                                });
                                fragmentTransactionAdd.commitNowAllowingStateLoss();
                            } else {
                                fragmentTransactionAdd.commitNow();
                            }
                        }
                        fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                        Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                        function5.invoke(fragmentFindFragmentById);
                        final FragmentManager fragmentManager3 = fragmentManager;
                        final FragmentState fragmentState6 = fragmentState2;
                        return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                if (booleanRef.element) {
                                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                } else {
                                    if (fragmentManager3.isStateSaved()) {
                                        return;
                                    }
                                    FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction2.commitNow();
                                }
                            }
                        };
                    }
                };
                composer2.updateRememberedValue(obj);
            } else {
                fragmentState2 = fragmentState3;
                bundle2 = bundle4;
                composer2 = composerStartRestartGroup;
                obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                        if (fragmentFindFragmentById == null) {
                            fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                            FragmentState fragmentState5 = fragmentState2;
                            Bundle bundle6 = bundle2;
                            FragmentManager fragmentManager2 = fragmentManager;
                            FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                            int i10 = currentCompositeKeyHash;
                            fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                            fragmentFindFragmentById.setArguments(bundle6);
                            FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                            if (fragmentManager2.isStateSaved()) {
                                booleanRef.element = true;
                                fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public void onStart(LifecycleOwner owner) {
                                        booleanRef.element = false;
                                        fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                    }
                                });
                                fragmentTransactionAdd.commitNowAllowingStateLoss();
                            } else {
                                fragmentTransactionAdd.commitNow();
                            }
                        }
                        fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                        Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                        function5.invoke(fragmentFindFragmentById);
                        final FragmentManager fragmentManager3 = fragmentManager;
                        final FragmentState fragmentState6 = fragmentState2;
                        return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                if (booleanRef.element) {
                                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                } else {
                                    if (fragmentManager3.isStateSaved()) {
                                        return;
                                    }
                                    FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction2.commitNow();
                                }
                            }
                        };
                    }
                };
                composer2.updateRememberedValue(obj);
            }
            composer2.endReplaceableGroup();
            EffectsKt.DisposableEffect(objArr6, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function3;
            modifier4 = modifier10;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                    i3 &= -897;
                } else {
                    fragmentStateRememberFragmentState = fragmentState2;
                }
                if ((i2 & 8) != 0) {
                    bundle3 = Bundle.EMPTY;
                    i3 &= -7169;
                } else {
                    bundle3 = bundle2;
                }
                if (i4 != 0) {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    bundle4 = bundle3;
                    function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                        /* JADX WARN: Incorrect types in method signature: (TT;)V */
                        public final void invoke(Fragment fragment) {
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Fragment) obj2);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    function3 = function2;
                    bundle4 = bundle3;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 4) != 0) {
                    fragmentStateRememberFragmentState = FragmentStateKt.rememberFragmentState(composerStartRestartGroup, 0);
                    i3 &= -897;
                } else {
                    fragmentStateRememberFragmentState = fragmentState2;
                }
                if ((i2 & 8) != 0) {
                    bundle3 = Bundle.EMPTY;
                    i3 &= -7169;
                } else {
                    bundle3 = bundle2;
                }
                if (i4 != 0) {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    bundle4 = bundle3;
                    function3 = new Function1<T, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.2
                        /* JADX WARN: Incorrect types in method signature: (TT;)V */
                        public final void invoke(Fragment fragment) {
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Fragment) obj2);
                            return Unit.INSTANCE;
                        }
                    };
                } else {
                    i6 = i3;
                    fragmentState3 = fragmentStateRememberFragmentState;
                    function3 = function2;
                    bundle4 = bundle3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1012439764, i6, -1, "androidx.fragment.compose.AndroidFragment (AndroidFragment.kt:84)");
            }
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function3, composerStartRestartGroup, (i6 >> 12) & 14);
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            view = (View) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalView());
            composerStartRestartGroup.startReplaceableGroup(485393906);
            zChanged = composerStartRestartGroup.changed(view);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = FragmentManager.findFragmentManager(view);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = FragmentManager.findFragmentManager(view);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            fragmentManager = (FragmentManager) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            composerStartRestartGroup.startReplaceableGroup(485398332);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            companion = Composer.INSTANCE;
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new FragmentContainerViewFactory(currentCompositeKeyHash);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            fragmentContainerViewFactory = (FragmentContainerViewFactory) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            AndroidView_androidKt.AndroidView(fragmentContainerViewFactory, modifier3, null, composerStartRestartGroup, i6 & 112, 4);
            Modifier modifier11 = modifier3;
            Object[] objArr7 = {fragmentManager, fragmentContainerViewFactory, cls, fragmentState3};
            composerStartRestartGroup.startReplaceableGroup(485406992);
            zChangedInstance = composerStartRestartGroup.changedInstance(fragmentManager) | composerStartRestartGroup.changedInstance(fragmentContainerViewFactory) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(cls) | ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(fragmentState3)) || (i6 & 384) == 256) | composerStartRestartGroup.changedInstance(bundle4) | composerStartRestartGroup.changed(currentCompositeKeyHash) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                fragmentState2 = fragmentState3;
                bundle2 = bundle4;
                composer2 = composerStartRestartGroup;
                obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                        if (fragmentFindFragmentById == null) {
                            fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                            FragmentState fragmentState5 = fragmentState2;
                            Bundle bundle6 = bundle2;
                            FragmentManager fragmentManager2 = fragmentManager;
                            FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                            int i10 = currentCompositeKeyHash;
                            fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                            fragmentFindFragmentById.setArguments(bundle6);
                            FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                            if (fragmentManager2.isStateSaved()) {
                                booleanRef.element = true;
                                fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public void onStart(LifecycleOwner owner) {
                                        booleanRef.element = false;
                                        fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                    }
                                });
                                fragmentTransactionAdd.commitNowAllowingStateLoss();
                            } else {
                                fragmentTransactionAdd.commitNow();
                            }
                        }
                        fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                        Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                        function5.invoke(fragmentFindFragmentById);
                        final FragmentManager fragmentManager3 = fragmentManager;
                        final FragmentState fragmentState6 = fragmentState2;
                        return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                if (booleanRef.element) {
                                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                } else {
                                    if (fragmentManager3.isStateSaved()) {
                                        return;
                                    }
                                    FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction2.commitNow();
                                }
                            }
                        };
                    }
                };
                composer2.updateRememberedValue(obj);
            } else {
                fragmentState2 = fragmentState3;
                bundle2 = bundle4;
                composer2 = composerStartRestartGroup;
                obj = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        final Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(fragmentContainerViewFactory.getContainer().getId());
                        if (fragmentFindFragmentById == null) {
                            fragmentFindFragmentById = fragmentManager.getFragmentFactory().instantiate(context.getClassLoader(), cls.getName());
                            FragmentState fragmentState5 = fragmentState2;
                            Bundle bundle6 = bundle2;
                            FragmentManager fragmentManager2 = fragmentManager;
                            FragmentContainerViewFactory fragmentContainerViewFactory2 = fragmentContainerViewFactory;
                            int i10 = currentCompositeKeyHash;
                            fragmentFindFragmentById.setInitialSavedState(fragmentState5.getState$fragment_compose_release().getValue());
                            fragmentFindFragmentById.setArguments(bundle6);
                            FragmentTransaction fragmentTransactionAdd = fragmentManager2.beginTransaction().setReorderingAllowed(true).add(fragmentContainerViewFactory2.getContainer(), fragmentFindFragmentById, String.valueOf(i10));
                            if (fragmentManager2.isStateSaved()) {
                                booleanRef.element = true;
                                fragmentFindFragmentById.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$fragment$1$1
                                    @Override // androidx.lifecycle.DefaultLifecycleObserver
                                    public void onStart(LifecycleOwner owner) {
                                        booleanRef.element = false;
                                        fragmentFindFragmentById.getLifecycle().removeObserver(this);
                                    }
                                });
                                fragmentTransactionAdd.commitNowAllowingStateLoss();
                            } else {
                                fragmentTransactionAdd.commitNow();
                            }
                        }
                        fragmentManager.onContainerAvailable(fragmentContainerViewFactory.getContainer());
                        Function1 function5 = (Function1) stateRememberUpdatedState.getValue();
                        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type T of androidx.fragment.compose.AndroidFragmentKt.AndroidFragment$lambda$2");
                        function5.invoke(fragmentFindFragmentById);
                        final FragmentManager fragmentManager3 = fragmentManager;
                        final FragmentState fragmentState6 = fragmentState2;
                        return new DisposableEffectResult() { // from class: androidx.fragment.compose.AndroidFragmentKt$AndroidFragment$3$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                fragmentState6.getState$fragment_compose_release().setValue(fragmentManager3.saveFragmentInstanceState(fragmentFindFragmentById));
                                if (booleanRef.element) {
                                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                } else {
                                    if (fragmentManager3.isStateSaved()) {
                                        return;
                                    }
                                    FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager3.beginTransaction();
                                    fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentById);
                                    fragmentTransactionBeginTransaction2.commitNow();
                                }
                            }
                        };
                    }
                };
                composer2.updateRememberedValue(obj);
            }
            composer2.endReplaceableGroup();
            EffectsKt.DisposableEffect(objArr7, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) obj, composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function3;
            modifier4 = modifier11;
        }
        fragmentState4 = fragmentState2;
        bundle5 = bundle2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.fragment.compose.AndroidFragmentKt.AndroidFragment.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i10) {
                    AndroidFragmentKt.AndroidFragment(cls, modifier4, fragmentState4, bundle5, function4, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
