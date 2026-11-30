package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepTextStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyInbox.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"EmptyInbox", "", "emptyMessage", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "emptyMessageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "emptyImage", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "emptyImageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Landroidx/compose/runtime/Composer;II)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class EmptyInboxKt {
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    public static final void EmptyInbox(AepText aepText, AepTextStyle aepTextStyle, AepImage aepImage, AepImageStyle aepImageStyle, Composer composer, final int i, final int i2) {
        final AepText aepText2;
        int i3;
        AepImage aepImage2;
        int i4;
        AepTextStyle aepTextStyle2;
        final AepImageStyle aepImageStyle2;
        final AepImage aepImage3;
        final AepTextStyle aepTextStyle3;
        AepImageStyle aepImageStyle3;
        Composer composer2;
        final AepText aepText3;
        final AepImage aepImage4;
        final AepImageStyle aepImageStyle4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(490010946);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            aepText2 = aepText;
        } else if ((i & 14) == 0) {
            aepText2 = aepText;
            i3 = (composerStartRestartGroup.changed(aepText2) ? 4 : 2) | i;
        } else {
            aepText2 = aepText;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 896) == 0) {
                aepImage2 = aepImage;
                i3 |= composerStartRestartGroup.changed(aepImage2) ? CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 1024;
            }
            if ((i2 & 10) == 10 || (i3 & 5851) != 1170 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i5 != 0) {
                        aepText2 = null;
                    }
                    if (i6 != 0) {
                        aepTextStyle2 = new AepTextStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepTextStyle2 = aepTextStyle;
                    }
                    if (i7 != 0) {
                        aepImage2 = null;
                    }
                    if (i4 != 0) {
                        aepImage3 = aepImage2;
                        aepTextStyle3 = aepTextStyle2;
                        aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                    } else {
                        aepImageStyle2 = aepImageStyle;
                        aepImage3 = aepImage2;
                        aepTextStyle3 = aepTextStyle2;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    aepTextStyle3 = aepTextStyle;
                    aepImageStyle2 = aepImageStyle;
                    aepImage3 = aepImage2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(490010946, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox (EmptyInbox.kt:33)");
                }
                if (aepText2 == null || aepImage3 != null) {
                    aepImageStyle3 = aepImageStyle2;
                    composer2 = composerStartRestartGroup;
                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1464336248, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt.EmptyInbox.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i8) {
                            Composer composer4;
                            if ((i8 & 11) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1464336248, i8, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox.<anonymous> (EmptyInbox.kt:44)");
                                }
                                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                                Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
                                AepText aepText4 = aepText2;
                                AepImage aepImage5 = aepImage3;
                                AepTextStyle aepTextStyle4 = aepTextStyle3;
                                AepImageStyle aepImageStyle5 = aepImageStyle2;
                                composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation(composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer3, 48);
                                composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation(composer3, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Function0 constructor = ComposeUiNode.Companion.getConstructor();
                                Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor);
                                } else {
                                    composer3.useNode();
                                }
                                Composer composer5 = Updater.constructor-impl(composer3);
                                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composer5.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer3)), composer3, 0);
                                composer3.startReplaceableGroup(2058660585);
                                ComposerKt.sourceInformationMarkerStart(composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                                composer3.startReplaceableGroup(2004453916);
                                if (aepText4 != null) {
                                    AepTextKt.AepText(aepText4, aepTextStyle4, composer3, 64, 0);
                                }
                                composer3.endReplaceableGroup();
                                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                                composer3.startReplaceableGroup(-1859249419);
                                if (aepImage5 == null) {
                                    composer4 = composer3;
                                } else {
                                    composer4 = composer3;
                                    AepAsyncImageKt.AepAsyncImage(aepImage5, aepImageStyle5, null, null, composer4, 64, 12);
                                }
                                composer4.endReplaceableGroup();
                                ComposerKt.sourceInformationMarkerEnd(composer4);
                                composer4.endReplaceableGroup();
                                composer4.endNode();
                                composer4.endReplaceableGroup();
                                composer4.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }), composer2, 12583302, 122);
                } else {
                    composer2 = composerStartRestartGroup;
                    aepImageStyle3 = aepImageStyle2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                aepText3 = aepText2;
                aepImage4 = aepImage3;
                aepImageStyle4 = aepImageStyle3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                aepTextStyle3 = aepTextStyle;
                aepImageStyle4 = aepImageStyle;
                composer2 = composerStartRestartGroup;
                aepText3 = aepText2;
                aepImage4 = aepImage2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup == null) {
                return;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt.EmptyInbox.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    EmptyInboxKt.EmptyInbox(aepText3, aepTextStyle3, aepImage4, aepImageStyle4, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
        i3 |= 384;
        aepImage2 = aepImage;
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 1024;
        }
        if ((i2 & 10) == 10) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    aepText2 = null;
                }
                if (i6 != 0) {
                    aepTextStyle2 = new AepTextStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepTextStyle2 = aepTextStyle;
                }
                if (i7 != 0) {
                    aepImage2 = null;
                }
                if (i4 != 0) {
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                }
            } else {
                if (i5 != 0) {
                    aepText2 = null;
                }
                if (i6 != 0) {
                    aepTextStyle2 = new AepTextStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepTextStyle2 = aepTextStyle;
                }
                if (i7 != 0) {
                    aepImage2 = null;
                }
                if (i4 != 0) {
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(490010946, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox (EmptyInbox.kt:33)");
            }
            if (aepText2 == null) {
                aepImageStyle3 = aepImageStyle2;
                composer2 = composerStartRestartGroup;
                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1464336248, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt.EmptyInbox.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        Composer composer4;
                        if ((i8 & 11) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1464336248, i8, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox.<anonymous> (EmptyInbox.kt:44)");
                            }
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
                            AepText aepText4 = aepText2;
                            AepImage aepImage5 = aepImage3;
                            AepTextStyle aepTextStyle4 = aepTextStyle3;
                            AepImageStyle aepImageStyle5 = aepImageStyle2;
                            composer3.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation(composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer3, 48);
                            composer3.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation(composer3, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Function0 constructor = ComposeUiNode.Companion.getConstructor();
                            Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composer5 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composer5.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer3)), composer3, 0);
                            composer3.startReplaceableGroup(2058660585);
                            ComposerKt.sourceInformationMarkerStart(composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            composer3.startReplaceableGroup(2004453916);
                            if (aepText4 != null) {
                                AepTextKt.AepText(aepText4, aepTextStyle4, composer3, 64, 0);
                            }
                            composer3.endReplaceableGroup();
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                            composer3.startReplaceableGroup(-1859249419);
                            if (aepImage5 == null) {
                                composer4 = composer3;
                            } else {
                                composer4 = composer3;
                                AepAsyncImageKt.AepAsyncImage(aepImage5, aepImageStyle5, null, null, composer4, 64, 12);
                            }
                            composer4.endReplaceableGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endReplaceableGroup();
                            composer4.endNode();
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, 12583302, 122);
            } else {
                aepImageStyle3 = aepImageStyle2;
                composer2 = composerStartRestartGroup;
                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1464336248, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt.EmptyInbox.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        Composer composer4;
                        if ((i8 & 11) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1464336248, i8, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox.<anonymous> (EmptyInbox.kt:44)");
                            }
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
                            AepText aepText4 = aepText2;
                            AepImage aepImage5 = aepImage3;
                            AepTextStyle aepTextStyle4 = aepTextStyle3;
                            AepImageStyle aepImageStyle5 = aepImageStyle2;
                            composer3.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation(composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer3, 48);
                            composer3.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation(composer3, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Function0 constructor = ComposeUiNode.Companion.getConstructor();
                            Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composer5 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composer5.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer3)), composer3, 0);
                            composer3.startReplaceableGroup(2058660585);
                            ComposerKt.sourceInformationMarkerStart(composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            composer3.startReplaceableGroup(2004453916);
                            if (aepText4 != null) {
                                AepTextKt.AepText(aepText4, aepTextStyle4, composer3, 64, 0);
                            }
                            composer3.endReplaceableGroup();
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                            composer3.startReplaceableGroup(-1859249419);
                            if (aepImage5 == null) {
                                composer4 = composer3;
                            } else {
                                composer4 = composer3;
                                AepAsyncImageKt.AepAsyncImage(aepImage5, aepImageStyle5, null, null, composer4, 64, 12);
                            }
                            composer4.endReplaceableGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endReplaceableGroup();
                            composer4.endNode();
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, 12583302, 122);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            aepText3 = aepText2;
            aepImage4 = aepImage3;
            aepImageStyle4 = aepImageStyle3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    aepText2 = null;
                }
                if (i6 != 0) {
                    aepTextStyle2 = new AepTextStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepTextStyle2 = aepTextStyle;
                }
                if (i7 != 0) {
                    aepImage2 = null;
                }
                if (i4 != 0) {
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                }
            } else {
                if (i5 != 0) {
                    aepText2 = null;
                }
                if (i6 != 0) {
                    aepTextStyle2 = new AepTextStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepTextStyle2 = aepTextStyle;
                }
                if (i7 != 0) {
                    aepImage2 = null;
                }
                if (i4 != 0) {
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                    aepImageStyle2 = new AepImageStyle(null, null, null, null, null, null, 63, null);
                } else {
                    aepImageStyle2 = aepImageStyle;
                    aepImage3 = aepImage2;
                    aepTextStyle3 = aepTextStyle2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(490010946, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox (EmptyInbox.kt:33)");
            }
            if (aepText2 == null) {
                aepImageStyle3 = aepImageStyle2;
                composer2 = composerStartRestartGroup;
                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1464336248, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt.EmptyInbox.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        Composer composer4;
                        if ((i8 & 11) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1464336248, i8, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox.<anonymous> (EmptyInbox.kt:44)");
                            }
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
                            AepText aepText4 = aepText2;
                            AepImage aepImage5 = aepImage3;
                            AepTextStyle aepTextStyle4 = aepTextStyle3;
                            AepImageStyle aepImageStyle5 = aepImageStyle2;
                            composer3.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation(composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer3, 48);
                            composer3.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation(composer3, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Function0 constructor = ComposeUiNode.Companion.getConstructor();
                            Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composer5 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composer5.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer3)), composer3, 0);
                            composer3.startReplaceableGroup(2058660585);
                            ComposerKt.sourceInformationMarkerStart(composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            composer3.startReplaceableGroup(2004453916);
                            if (aepText4 != null) {
                                AepTextKt.AepText(aepText4, aepTextStyle4, composer3, 64, 0);
                            }
                            composer3.endReplaceableGroup();
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                            composer3.startReplaceableGroup(-1859249419);
                            if (aepImage5 == null) {
                                composer4 = composer3;
                            } else {
                                composer4 = composer3;
                                AepAsyncImageKt.AepAsyncImage(aepImage5, aepImageStyle5, null, null, composer4, 64, 12);
                            }
                            composer4.endReplaceableGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endReplaceableGroup();
                            composer4.endNode();
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, 12583302, 122);
            } else {
                aepImageStyle3 = aepImageStyle2;
                composer2 = composerStartRestartGroup;
                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1464336248, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt.EmptyInbox.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i8) {
                        Composer composer4;
                        if ((i8 & 11) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1464336248, i8, -1, "com.adobe.marketing.mobile.aepcomposeui.components.EmptyInbox.<anonymous> (EmptyInbox.kt:44)");
                            }
                            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16));
                            AepText aepText4 = aepText2;
                            AepImage aepImage5 = aepImage3;
                            AepTextStyle aepTextStyle4 = aepTextStyle3;
                            AepImageStyle aepImageStyle5 = aepImageStyle2;
                            composer3.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation(composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer3, 48);
                            composer3.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation(composer3, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Function0 constructor = ComposeUiNode.Companion.getConstructor();
                            Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composer5 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composer5.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer3)), composer3, 0);
                            composer3.startReplaceableGroup(2058660585);
                            ComposerKt.sourceInformationMarkerStart(composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                            composer3.startReplaceableGroup(2004453916);
                            if (aepText4 != null) {
                                AepTextKt.AepText(aepText4, aepTextStyle4, composer3, 64, 0);
                            }
                            composer3.endReplaceableGroup();
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                            composer3.startReplaceableGroup(-1859249419);
                            if (aepImage5 == null) {
                                composer4 = composer3;
                            } else {
                                composer4 = composer3;
                                AepAsyncImageKt.AepAsyncImage(aepImage5, aepImageStyle5, null, null, composer4, 64, 12);
                            }
                            composer4.endReplaceableGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endReplaceableGroup();
                            composer4.endNode();
                            composer4.endReplaceableGroup();
                            composer4.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }), composer2, 12583302, 122);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            aepText3 = aepText2;
            aepImage4 = aepImage3;
            aepImageStyle4 = aepImageStyle3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.EmptyInboxKt.EmptyInbox.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i8) {
                EmptyInboxKt.EmptyInbox(aepText3, aepTextStyle3, aepImage4, aepImageStyle4, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }
}
