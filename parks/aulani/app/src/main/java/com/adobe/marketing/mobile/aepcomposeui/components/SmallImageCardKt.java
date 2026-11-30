package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.UIAction;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepColumnStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepRowStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.SmallImageUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import com.disney.wdpr_digital_key_plugin.utils.FooterTypeAttributes;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SmallImageCard.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"SmallImageCard", "", "ui", "Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;", "style", "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "observer", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "(Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;Landroidx/compose/runtime/Composer;I)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class SmallImageCardKt {
    public static final void SmallImageCard(final SmallImageUI smallImageUI, final SmallImageUIStyle smallImageUIStyle, final AepUIEventObserver aepUIEventObserver, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(smallImageUI, "ui");
        Intrinsics.checkNotNullParameter(smallImageUIStyle, "style");
        Composer composerStartRestartGroup = composer.startRestartGroup(-245622725);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SmallImageCard)P(2,1)");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-245622725, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard (SmallImageCard.kt:32)");
        }
        EffectsKt.LaunchedEffect(smallImageUI.getTemplate().getId(), new AnonymousClass1(aepUIEventObserver, smallImageUI, null), composerStartRestartGroup, 64);
        AepCardKt.AepCard(smallImageUIStyle.getCardStyle(), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m23invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m23invoke() {
                AepUIEventObserver aepUIEventObserver2 = aepUIEventObserver;
                if (aepUIEventObserver2 != null) {
                    aepUIEventObserver2.onEvent(new UIEvent.Interact(smallImageUI, new UIAction.Click(AepUIConstants.InteractionID.CARD_CLICKED, smallImageUI.getTemplate().getActionUrl())));
                }
            }
        }, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1494472634, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope columnScope, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(columnScope, "$this$AepCard");
                if ((i2 & 81) != 16 || !composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1494472634, i2, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard.<anonymous> (SmallImageCard.kt:54)");
                    }
                    final SmallImageUIStyle smallImageUIStyle2 = smallImageUIStyle;
                    final SmallImageUI smallImageUI2 = smallImageUI;
                    final AepUIEventObserver aepUIEventObserver2 = aepUIEventObserver;
                    composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    Modifier modifier = Modifier.Companion;
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composer3 = Updater.constructor-impl(composer2);
                    Updater.set-impl(composer3, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    AepRowKt.AepRow(smallImageUIStyle2.getRootRowStyle(), ComposableLambdaKt.composableLambda(composer2, 641533008, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope rowScope, Composer composer4, int i3) {
                            Composer composer5;
                            Intrinsics.checkNotNullParameter(rowScope, "$this$AepRow");
                            if ((i3 & 81) != 16 || !composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(641533008, i3, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard.<anonymous>.<anonymous>.<anonymous> (SmallImageCard.kt:58)");
                                }
                                AepImage image = smallImageUI2.getTemplate().getImage();
                                composer4.startReplaceableGroup(-1349674743);
                                if (image == null) {
                                    composer5 = composer4;
                                } else {
                                    composer5 = composer4;
                                    AepAsyncImageKt.AepAsyncImage(image, smallImageUIStyle2.getImageStyle(), null, null, composer5, 64, 12);
                                    Unit unit = Unit.INSTANCE;
                                }
                                composer5.endReplaceableGroup();
                                AepColumnStyle textColumnStyle = smallImageUIStyle2.getTextColumnStyle();
                                final SmallImageUI smallImageUI3 = smallImageUI2;
                                final SmallImageUIStyle smallImageUIStyle3 = smallImageUIStyle2;
                                final AepUIEventObserver aepUIEventObserver3 = aepUIEventObserver2;
                                AepColumnKt.AepColumn(textColumnStyle, ComposableLambdaKt.composableLambda(composer5, 197087926, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope columnScope2, Composer composer6, int i4) {
                                        Intrinsics.checkNotNullParameter(columnScope2, "$this$AepColumn");
                                        if ((i4 & 81) != 16 || !composer6.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(197087926, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SmallImageCard.kt:68)");
                                            }
                                            composer6.startReplaceableGroup(1834491880);
                                            AepTextKt.AepText(smallImageUI3.getTemplate().getTitle(), smallImageUIStyle3.getTitleTextStyle(), composer6, 64, 0);
                                            composer6.endReplaceableGroup();
                                            AepText body = smallImageUI3.getTemplate().getBody();
                                            composer6.startReplaceableGroup(1834492111);
                                            if (body != null) {
                                                AepTextKt.AepText(body, smallImageUIStyle3.getBodyTextStyle(), composer6, 64, 0);
                                                Unit unit2 = Unit.INSTANCE;
                                            }
                                            composer6.endReplaceableGroup();
                                            List<AepButton> buttons = smallImageUI3.getTemplate().getButtons();
                                            AepButtonStyle[] buttonStyle = smallImageUIStyle3.getButtonStyle();
                                            AepRowStyle buttonRowStyle = smallImageUIStyle3.getButtonRowStyle();
                                            final AepUIEventObserver aepUIEventObserver4 = aepUIEventObserver3;
                                            final SmallImageUI smallImageUI4 = smallImageUI3;
                                            AepButtonRowKt.AepButtonRow(buttons, buttonStyle, buttonRowStyle, new Function1<AepButton, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.3.1.1.2.3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    invoke((AepButton) obj);
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(AepButton aepButton) {
                                                    Intrinsics.checkNotNullParameter(aepButton, FooterTypeAttributes.BUTTON);
                                                    AepUIEventObserver aepUIEventObserver5 = aepUIEventObserver4;
                                                    if (aepUIEventObserver5 != null) {
                                                        aepUIEventObserver5.onEvent(new UIEvent.Interact(smallImageUI4, new UIAction.Click(aepButton.getId(), aepButton.getActionUrl())));
                                                    }
                                                }
                                            }, composer6, 584, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer6.skipToGroupEnd();
                                    }
                                }), composer5, 56, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer4.skipToGroupEnd();
                        }
                    }), composer2, 56, 0);
                    AepDismissButtonKt.AepDismissButton(boxScope.align(Modifier.Companion, smallImageUIStyle2.getDismissButtonAlignment()), smallImageUI2.getTemplate().getDismissBtn(), smallImageUIStyle2.getDismissButtonStyle(), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m24invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m24invoke() {
                            AepUIEventObserver aepUIEventObserver3 = aepUIEventObserver2;
                            if (aepUIEventObserver3 != null) {
                                aepUIEventObserver3.onEvent(new UIEvent.Dismiss(smallImageUI2));
                            }
                        }
                    }, composer2, 512, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                composer2.skipToGroupEnd();
            }
        }), composerStartRestartGroup, 392, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i2) {
                SmallImageCardKt.SmallImageCard(smallImageUI, smallImageUIStyle, aepUIEventObserver, composer2, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            }
        });
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: SmallImageCard.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$1", f = "SmallImageCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AepUIEventObserver $observer;
        final /* synthetic */ SmallImageUI $ui;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AepUIEventObserver aepUIEventObserver, SmallImageUI smallImageUI, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$observer = aepUIEventObserver;
            this.$ui = smallImageUI;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$observer, this.$ui, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AepUIEventObserver aepUIEventObserver = this.$observer;
                if (aepUIEventObserver != null) {
                    aepUIEventObserver.onEvent(new UIEvent.Display(this.$ui));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
