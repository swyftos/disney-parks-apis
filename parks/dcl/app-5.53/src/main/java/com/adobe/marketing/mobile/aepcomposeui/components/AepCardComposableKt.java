package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.aepcomposeui.style.AepCardStyle;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepCardComposable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aB\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0007H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "cardStyle", "Lkotlin/Function0;", "", "onClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", MessagingConstants.ContentCard.UIKeys.CONTENT, "AepCardComposable", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class AepCardComposableKt {
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:68:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    public static final void AepCardComposable(AepCardStyle aepCardStyle, Function0<Unit> function0, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        int i3;
        AepCardStyle aepCardStyle2;
        AepCardStyle aepCardStyle3;
        Modifier.Companion modifier;
        Shape shape;
        CardColors colors;
        CardElevation elevation;
        Composer composer2;
        final Function0<Unit> function2;
        final AepCardStyle aepCardStyle4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(function3, MessagingConstants.ContentCard.UIKeys.CONTENT);
        Composer composerStartRestartGroup = composer.startRestartGroup(-526173472);
        int i4 = i2 & 1;
        int i5 = i4 != 0 ? i | 2 : i;
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 112) == 0) {
                function1 = function0;
                i5 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i5 |= 384;
            } else if ((i & 896) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i3 = 256;
                } else {
                    i3 = 128;
                }
                i5 |= i3;
            }
            if (i4 == 1 || (i5 & 731) != 146 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i4 != 0) {
                        aepCardStyle2 = new AepCardStyle(null, null, null, null, null, null, 63, null);
                        i5 &= -15;
                    } else {
                        aepCardStyle2 = aepCardStyle;
                    }
                    if (i6 != 0) {
                        function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposableKt.AepCardComposable.1
                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m271invoke() {
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m271invoke();
                                return Unit.INSTANCE;
                            }
                        };
                    }
                    aepCardStyle3 = aepCardStyle2;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if (i4 != 0) {
                        i5 &= -15;
                    }
                    aepCardStyle3 = aepCardStyle;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-526173472, i5, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposable (AepCardComposable.kt:28)");
                }
                modifier = aepCardStyle3.getModifier();
                if (modifier == null) {
                    modifier = Modifier.Companion;
                }
                Modifier.Companion companion = modifier;
                Boolean enabled = aepCardStyle3.getEnabled();
                boolean zBooleanValue = enabled != null ? enabled.booleanValue() : true;
                shape = aepCardStyle3.getShape();
                composerStartRestartGroup.startReplaceableGroup(409146565);
                if (shape == null) {
                    shape = CardDefaults.INSTANCE.getShape(composerStartRestartGroup, CardDefaults.$stable);
                }
                composerStartRestartGroup.endReplaceableGroup();
                colors = aepCardStyle3.getColors();
                composerStartRestartGroup.startReplaceableGroup(409146621);
                if (colors == null) {
                    colors = CardDefaults.INSTANCE.cardColors(composerStartRestartGroup, CardDefaults.$stable);
                }
                composerStartRestartGroup.endReplaceableGroup();
                elevation = aepCardStyle3.getElevation();
                composerStartRestartGroup.startReplaceableGroup(409146688);
                if (elevation == null) {
                    composer2 = composerStartRestartGroup;
                    elevation = CardDefaults.INSTANCE.elevatedCardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer2, CardDefaults.$stable << 18, 63);
                } else {
                    composer2 = composerStartRestartGroup;
                }
                composer2.endReplaceableGroup();
                int i7 = i5;
                Shape shape2 = shape;
                Function0<Unit> function4 = function1;
                CardKt.Card(function4, companion, zBooleanValue, shape2, colors, elevation, aepCardStyle3.getBorder(), (MutableInteractionSource) null, function3, composer2, ((i7 >> 3) & 14) | ((i7 << 18) & 234881024), 128);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function4;
                aepCardStyle4 = aepCardStyle3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                aepCardStyle4 = aepCardStyle;
                function2 = function1;
                composer2 = composerStartRestartGroup;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposableKt.AepCardComposable.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    AepCardComposableKt.AepCardComposable(aepCardStyle4, function2, function3, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
        i5 |= 48;
        function1 = function0;
        if ((i2 & 4) != 0) {
            i5 |= 384;
        } else if ((i & 896) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i3 = 256;
            } else {
                i3 = 128;
            }
            i5 |= i3;
        }
        if (i4 == 1) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    aepCardStyle2 = new AepCardStyle(null, null, null, null, null, null, 63, null);
                    i5 &= -15;
                } else {
                    aepCardStyle2 = aepCardStyle;
                }
                if (i6 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposableKt.AepCardComposable.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m271invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m271invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
                aepCardStyle3 = aepCardStyle2;
            } else {
                if (i4 != 0) {
                    aepCardStyle2 = new AepCardStyle(null, null, null, null, null, null, 63, null);
                    i5 &= -15;
                } else {
                    aepCardStyle2 = aepCardStyle;
                }
                if (i6 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposableKt.AepCardComposable.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m271invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m271invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
                aepCardStyle3 = aepCardStyle2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-526173472, i5, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposable (AepCardComposable.kt:28)");
            }
            modifier = aepCardStyle3.getModifier();
            if (modifier == null) {
                modifier = Modifier.Companion;
            }
            Modifier.Companion companion2 = modifier;
            Boolean enabled2 = aepCardStyle3.getEnabled();
            if (enabled2 != null) {
            }
            shape = aepCardStyle3.getShape();
            composerStartRestartGroup.startReplaceableGroup(409146565);
            if (shape == null) {
                shape = CardDefaults.INSTANCE.getShape(composerStartRestartGroup, CardDefaults.$stable);
            }
            composerStartRestartGroup.endReplaceableGroup();
            colors = aepCardStyle3.getColors();
            composerStartRestartGroup.startReplaceableGroup(409146621);
            if (colors == null) {
                colors = CardDefaults.INSTANCE.cardColors(composerStartRestartGroup, CardDefaults.$stable);
            }
            composerStartRestartGroup.endReplaceableGroup();
            elevation = aepCardStyle3.getElevation();
            composerStartRestartGroup.startReplaceableGroup(409146688);
            if (elevation == null) {
                composer2 = composerStartRestartGroup;
                elevation = CardDefaults.INSTANCE.elevatedCardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer2, CardDefaults.$stable << 18, 63);
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceableGroup();
            int i8 = i5;
            Shape shape3 = shape;
            Function0<Unit> function5 = function1;
            CardKt.Card(function5, companion2, zBooleanValue, shape3, colors, elevation, aepCardStyle3.getBorder(), (MutableInteractionSource) null, function3, composer2, ((i8 >> 3) & 14) | ((i8 << 18) & 234881024), 128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function5;
            aepCardStyle4 = aepCardStyle3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    aepCardStyle2 = new AepCardStyle(null, null, null, null, null, null, 63, null);
                    i5 &= -15;
                } else {
                    aepCardStyle2 = aepCardStyle;
                }
                if (i6 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposableKt.AepCardComposable.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m271invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m271invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
                aepCardStyle3 = aepCardStyle2;
            } else {
                if (i4 != 0) {
                    aepCardStyle2 = new AepCardStyle(null, null, null, null, null, null, 63, null);
                    i5 &= -15;
                } else {
                    aepCardStyle2 = aepCardStyle;
                }
                if (i6 != 0) {
                    function1 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposableKt.AepCardComposable.1
                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m271invoke() {
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m271invoke();
                            return Unit.INSTANCE;
                        }
                    };
                }
                aepCardStyle3 = aepCardStyle2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-526173472, i5, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposable (AepCardComposable.kt:28)");
            }
            modifier = aepCardStyle3.getModifier();
            if (modifier == null) {
                modifier = Modifier.Companion;
            }
            Modifier.Companion companion3 = modifier;
            Boolean enabled3 = aepCardStyle3.getEnabled();
            if (enabled3 != null) {
            }
            shape = aepCardStyle3.getShape();
            composerStartRestartGroup.startReplaceableGroup(409146565);
            if (shape == null) {
                shape = CardDefaults.INSTANCE.getShape(composerStartRestartGroup, CardDefaults.$stable);
            }
            composerStartRestartGroup.endReplaceableGroup();
            colors = aepCardStyle3.getColors();
            composerStartRestartGroup.startReplaceableGroup(409146621);
            if (colors == null) {
                colors = CardDefaults.INSTANCE.cardColors(composerStartRestartGroup, CardDefaults.$stable);
            }
            composerStartRestartGroup.endReplaceableGroup();
            elevation = aepCardStyle3.getElevation();
            composerStartRestartGroup.startReplaceableGroup(409146688);
            if (elevation == null) {
                composer2 = composerStartRestartGroup;
                elevation = CardDefaults.INSTANCE.elevatedCardElevation-aqJV_2Y(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer2, CardDefaults.$stable << 18, 63);
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceableGroup();
            int i9 = i5;
            Shape shape4 = shape;
            Function0<Unit> function6 = function1;
            CardKt.Card(function6, companion3, zBooleanValue, shape4, colors, elevation, aepCardStyle3.getBorder(), (MutableInteractionSource) null, function3, composer2, ((i9 >> 3) & 14) | ((i9 << 18) & 234881024), 128);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function6;
            aepCardStyle4 = aepCardStyle3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepCardComposableKt.AepCardComposable.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i10) {
                AepCardComposableKt.AepCardComposable(aepCardStyle4, function2, function3, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
