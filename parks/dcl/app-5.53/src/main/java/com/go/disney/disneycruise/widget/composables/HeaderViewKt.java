package com.go.disney.disneycruise.widget.composables;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.widget.HeaderView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HeaderView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"HeaderView", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "onUpNavigationButtonClick", "Lkotlin/Function0;", "enableButton", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHeaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderView.kt\ncom/go/disney/disneycruise/widget/composables/HeaderViewKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,53:1\n75#2:54\n1247#3,6:55\n1247#3,6:61\n1247#3,6:67\n1247#3,6:73\n64#4,5:79\n*S KotlinDebug\n*F\n+ 1 HeaderView.kt\ncom/go/disney/disneycruise/widget/composables/HeaderViewKt\n*L\n20#1:54\n21#1:55,6\n23#1:61,6\n36#1:67,6\n44#1:73,6\n28#1:79,5\n*E\n"})
public final class HeaderViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderView$lambda$11(Modifier modifier, String str, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        HeaderView(modifier, str, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0192  */
    /* JADX WARN: Code duplicated, block: B:104:0x019c  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:74:0x012c  */
    /* JADX WARN: Code duplicated, block: B:75:0x012e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0135  */
    /* JADX WARN: Code duplicated, block: B:79:0x0137  */
    /* JADX WARN: Code duplicated, block: B:82:0x0140  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x015f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0161  */
    /* JADX WARN: Code duplicated, block: B:92:0x0167  */
    /* JADX WARN: Code duplicated, block: B:95:0x0170  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176  */
    public static final void HeaderView(Modifier modifier, final String str, final Function0<Unit> function0, boolean z, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        Modifier modifier3;
        final boolean z3;
        Context context;
        Object objRememberedValue;
        Composer.Companion companion;
        final HeaderView headerView;
        boolean z4;
        boolean z5;
        Object objRememberedValue2;
        int i4;
        boolean z6;
        int i5;
        boolean z7;
        boolean z8;
        Object objRememberedValue3;
        boolean z9;
        boolean z10;
        Object objRememberedValue4;
        final boolean z11;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "onUpNavigationButtonClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1422535124);
        int i6 = i2 & 1;
        if (i6 != 0) {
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
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i6 != 0) {
                    modifier3 = Modifier.Companion;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1422535124, i3, -1, "com.go.disney.disneycruise.widget.composables.HeaderView (HeaderView.kt:18)");
                }
                context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
                composerStartRestartGroup.startReplaceGroup(2127772546);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                companion = Composer.Companion;
                if (objRememberedValue == companion.getEmpty()) {
                    objRememberedValue = new HeaderView(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                headerView = (HeaderView) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(2127775638);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(headerView);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | zChangedInstance;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z5 || objRememberedValue2 == companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return HeaderViewKt.HeaderView$lambda$4$lambda$3(headerView, function0, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(unit, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
                Modifier modifier5 = modifier3;
                Modifier modifier6 = BackgroundKt.background-bw27NRU$default(modifier5, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
                composerStartRestartGroup.startReplaceGroup(2127784761);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(headerView);
                i4 = i3 & 7168;
                if (i4 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z12 = zChangedInstance2 | z6;
                i5 = i3 & 112;
                if (i5 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z12 | z7;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z8 || objRememberedValue3 == companion.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return HeaderViewKt.HeaderView$lambda$7$lambda$6(headerView, z3, str, (Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Function1 function1 = (Function1) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(2127793238);
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(headerView);
                if (i4 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = (i5 == 32) | zChangedInstance3 | z9;
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z10 || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return HeaderViewKt.HeaderView$lambda$10$lambda$9(headerView, z3, str, (HeaderView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                composerStartRestartGroup.endReplaceGroup();
                z11 = z3;
                AndroidView_androidKt.AndroidView(function1, modifier6, (Function1) objRememberedValue4, composerStartRestartGroup, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier4 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
                z11 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj, Object obj2) {
                        return HeaderViewKt.HeaderView$lambda$11(modifier4, str, function0, z11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i3 & 1171) == 1170) {
            if (i6 != 0) {
                modifier3 = Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1422535124, i3, -1, "com.go.disney.disneycruise.widget.composables.HeaderView (HeaderView.kt:18)");
            }
            context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            composerStartRestartGroup.startReplaceGroup(2127772546);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new HeaderView(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            headerView = (HeaderView) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit2 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(2127775638);
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(headerView);
            if ((i3 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | zChangedInstance4;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$4$lambda$3(headerView, function0, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$4$lambda$3(headerView, function0, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(unit2, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
            Modifier modifier7 = modifier3;
            Modifier modifier8 = BackgroundKt.background-bw27NRU$default(modifier7, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
            composerStartRestartGroup.startReplaceGroup(2127784761);
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(headerView);
            i4 = i3 & 7168;
            if (i4 == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z13 = zChangedInstance5 | z6;
            i5 = i3 & 112;
            if (i5 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z13 | z7;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$7$lambda$6(headerView, z3, str, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$7$lambda$6(headerView, z3, str, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function2 = (Function1) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(2127793238);
            boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(headerView);
            if (i4 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = (i5 == 32) | zChangedInstance6 | z9;
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z10) {
                objRememberedValue4 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$10$lambda$9(headerView, z3, str, (HeaderView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$10$lambda$9(headerView, z3, str, (HeaderView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            z11 = z3;
            AndroidView_androidKt.AndroidView(function2, modifier8, (Function1) objRememberedValue4, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier7;
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (i7 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1422535124, i3, -1, "com.go.disney.disneycruise.widget.composables.HeaderView (HeaderView.kt:18)");
            }
            context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            composerStartRestartGroup.startReplaceGroup(2127772546);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new HeaderView(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            headerView = (HeaderView) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit3 = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(2127775638);
            boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(headerView);
            if ((i3 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | zChangedInstance7;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$4$lambda$3(headerView, function0, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$4$lambda$3(headerView, function0, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(unit3, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
            Modifier modifier9 = modifier3;
            Modifier modifier10 = BackgroundKt.background-bw27NRU$default(modifier9, Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null);
            composerStartRestartGroup.startReplaceGroup(2127784761);
            boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(headerView);
            i4 = i3 & 7168;
            if (i4 == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z14 = zChangedInstance8 | z6;
            i5 = i3 & 112;
            if (i5 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z14 | z7;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$7$lambda$6(headerView, z3, str, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$7$lambda$6(headerView, z3, str, (Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function3 = (Function1) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(2127793238);
            boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(headerView);
            if (i4 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = (i5 == 32) | zChangedInstance9 | z9;
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z10) {
                objRememberedValue4 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$10$lambda$9(headerView, z3, str, (HeaderView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return HeaderViewKt.HeaderView$lambda$10$lambda$9(headerView, z3, str, (HeaderView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            z11 = z3;
            AndroidView_androidKt.AndroidView(function3, modifier10, (Function1) objRememberedValue4, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier9;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return HeaderViewKt.HeaderView$lambda$11(modifier4, str, function0, z11, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult HeaderView$lambda$4$lambda$3(final HeaderView headerView, final Function0 function0, DisposableEffectScope disposableEffectScope) {
        Intrinsics.checkNotNullParameter(disposableEffectScope, "$this$DisposableEffect");
        headerView.setOnUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return new DisposableEffectResult() { // from class: com.go.disney.disneycruise.widget.composables.HeaderViewKt$HeaderView$lambda$4$lambda$3$$inlined$onDispose$1
            public void dispose() {
                headerView.setOnUpNavigationButtonClickListener(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final HeaderView HeaderView$lambda$7$lambda$6(HeaderView headerView, boolean z, String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "it");
        headerView.setUpNavigationButtonEnabled(z);
        headerView.setUpNavigationButtonAsCloseButton(z);
        headerView.setText(str);
        headerView.getBackground().setVisible(false, false);
        return headerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderView$lambda$10$lambda$9(HeaderView headerView, boolean z, String str, HeaderView headerView2) {
        Intrinsics.checkNotNullParameter(headerView2, "it");
        headerView.setUpNavigationButtonEnabled(z);
        headerView.setUpNavigationButtonAsCloseButton(z);
        headerView.setText(str);
        return Unit.INSTANCE;
    }
}
