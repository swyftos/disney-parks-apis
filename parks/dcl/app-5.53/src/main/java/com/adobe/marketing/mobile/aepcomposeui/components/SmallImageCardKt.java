package com.adobe.marketing.mobile.aepcomposeui.components;

import android.graphics.Bitmap;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.UIAction;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepColumnStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepIconStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepRowStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.SmallImageUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepIcon;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import com.adobe.marketing.mobile.messaging.ContentCardImageManager;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SmallImageCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"SmallImageCard", "", "ui", "Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;", MessagingConstants.ContentCard.UIKeys.STYLE, "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "observer", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "(Lcom/adobe/marketing/mobile/aepcomposeui/SmallImageUI;Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;Landroidx/compose/runtime/Composer;I)V", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nSmallImageCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmallImageCard.kt\ncom/adobe/marketing/mobile/aepcomposeui/components/SmallImageCardKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,153:1\n25#2:154\n25#2:161\n1116#3,6:155\n1116#3,6:162\n81#4:168\n107#4,2:169\n81#4:171\n107#4,2:172\n*S KotlinDebug\n*F\n+ 1 SmallImageCard.kt\ncom/adobe/marketing/mobile/aepcomposeui/components/SmallImageCardKt\n*L\n52#1:154\n53#1:161\n52#1:155,6\n53#1:162,6\n52#1:168\n52#1:169,2\n53#1:171\n53#1:172,2\n*E\n"})
public final class SmallImageCardKt {
    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x008e  */
    public static final void SmallImageCard(final SmallImageUI smallImageUI, final SmallImageUIStyle smallImageUIStyle, final AepUIEventObserver aepUIEventObserver, Composer composer, final int i) {
        AepImage image;
        Intrinsics.checkNotNullParameter(smallImageUI, "ui");
        Intrinsics.checkNotNullParameter(smallImageUIStyle, MessagingConstants.ContentCard.UIKeys.STYLE);
        Composer composerStartRestartGroup = composer.startRestartGroup(-245622725);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-245622725, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard (SmallImageCard.kt:46)");
        }
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        String url = null;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState = (MutableState) objRememberedValue;
        composerStartRestartGroup.startReplaceableGroup(-492369756);
        Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
        }
        composerStartRestartGroup.endReplaceableGroup();
        final MutableState mutableState2 = (MutableState) objRememberedValue2;
        if (DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0)) {
            AepImage image2 = smallImageUI.getTemplate().getImage();
            if ((image2 != null ? image2.getDarkUrl() : null) != null) {
                AepImage image3 = smallImageUI.getTemplate().getImage();
                if (image3 != null) {
                    url = image3.getDarkUrl();
                }
            } else {
                image = smallImageUI.getTemplate().getImage();
                if (image != null) {
                    url = image.getUrl();
                }
            }
        } else {
            image = smallImageUI.getTemplate().getImage();
            if (image != null) {
                url = image.getUrl();
            }
        }
        EffectsKt.LaunchedEffect(smallImageUI.getTemplate().getId(), new AnonymousClass1(aepUIEventObserver, smallImageUI, url, mutableState, mutableState2, null), composerStartRestartGroup, 64);
        AepCardComposableKt.AepCardComposable(smallImageUIStyle.getCardStyle(), new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m273invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m273invoke() {
                AepUIEventObserver aepUIEventObserver2 = aepUIEventObserver;
                if (aepUIEventObserver2 != null) {
                    aepUIEventObserver2.onEvent(new UIEvent.Interact(smallImageUI, new UIAction.Click(AepUIConstants.InteractionID.CARD_CLICKED, smallImageUI.getTemplate().getActionUrl())));
                }
            }
        }, ComposableLambdaKt.composableLambda(composerStartRestartGroup, 1567591527, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope columnScope, Composer composer2, int i2) {
                Intrinsics.checkNotNullParameter(columnScope, "$this$AepCardComposable");
                if ((i2 & 81) != 16 || !composer2.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1567591527, i2, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard.<anonymous> (SmallImageCard.kt:80)");
                    }
                    final SmallImageUI smallImageUI2 = smallImageUI;
                    final SmallImageUIStyle smallImageUIStyle2 = smallImageUIStyle;
                    final AepUIEventObserver aepUIEventObserver2 = aepUIEventObserver;
                    final MutableState<Bitmap> mutableState3 = mutableState2;
                    final MutableState<Boolean> mutableState4 = mutableState;
                    composer2.startReplaceableGroup(733328855);
                    Modifier modifier = Modifier.Companion;
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor = companion2.getConstructor();
                    Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composer3 = Updater.constructor-impl(composer2);
                    Updater.set-impl(composer3, measurePolicyRememberBoxMeasurePolicy, companion2.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = companion2.getSetCompositeKeyHash();
                    if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    AepIcon dismissBtn = smallImageUI2.getTemplate().getDismissBtn();
                    composer2.startReplaceableGroup(391671524);
                    if (dismissBtn != null) {
                        int drawableId = dismissBtn.getDrawableId();
                        AepIconStyle dismissButtonStyle = smallImageUIStyle2.getDismissButtonStyle();
                        Modifier modifier2 = dismissButtonStyle.getModifier();
                        if (modifier2 != null) {
                            modifier = modifier2;
                        }
                        dismissButtonStyle.setModifier(ClickableKt.clickable-XHw0xAI$default(boxScopeInstance.align(modifier, smallImageUIStyle2.getDismissButtonAlignment()), false, (String) null, (Role) null, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m274invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m274invoke() {
                                AepUIEventObserver aepUIEventObserver3 = aepUIEventObserver2;
                                if (aepUIEventObserver3 != null) {
                                    aepUIEventObserver3.onEvent(new UIEvent.Dismiss(smallImageUI2));
                                }
                            }
                        }, 7, (Object) null));
                        Unit unit = Unit.INSTANCE;
                        AepIconComposableKt.AepIconComposable(drawableId, dismissButtonStyle, composer2, 64, 0);
                    }
                    composer2.endReplaceableGroup();
                    AepRowComposableKt.AepRowComposable(smallImageUIStyle2.getRootRowStyle(), ComposableLambdaKt.composableLambda(composer2, 1436188720, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$2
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
                            Intrinsics.checkNotNullParameter(rowScope, "$this$AepRowComposable");
                            if ((i3 & 81) != 16 || !composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1436188720, i3, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard.<anonymous>.<anonymous>.<anonymous> (SmallImageCard.kt:98)");
                                }
                                Bitmap bitmapSmallImageCard$lambda$4 = SmallImageCardKt.SmallImageCard$lambda$4(mutableState3);
                                composer4.startReplaceableGroup(-1349672756);
                                if (bitmapSmallImageCard$lambda$4 != null) {
                                    AepImageComposableKt.AepImageComposable(new BitmapPainter(AndroidImageBitmap_androidKt.asImageBitmap(bitmapSmallImageCard$lambda$4), 0L, 0L, 6, (DefaultConstructorMarker) null), smallImageUIStyle2.getImageStyle(), composer4, 72, 0);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                composer4.endReplaceableGroup();
                                composer4.startReplaceableGroup(-1349672531);
                                if (SmallImageCardKt.SmallImageCard$lambda$1(mutableState4)) {
                                    Modifier.Companion companion3 = Modifier.Companion;
                                    Modifier modifier3 = SizeKt.size-3ABfNKs(companion3, Dp.constructor-impl(100));
                                    Alignment center = Alignment.Companion.getCenter();
                                    composer4.startReplaceableGroup(733328855);
                                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(center, false, composer4, 6);
                                    composer4.startReplaceableGroup(-1323940314);
                                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer4, 0);
                                    CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
                                    Function0 constructor2 = companion4.getConstructor();
                                    Function3 function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier3);
                                    if (composer4.getApplier() == null) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer4.startReusableNode();
                                    if (composer4.getInserting()) {
                                        composer4.createNode(constructor2);
                                    } else {
                                        composer4.useNode();
                                    }
                                    Composer composer6 = Updater.constructor-impl(composer4);
                                    Updater.set-impl(composer6, measurePolicyRememberBoxMeasurePolicy2, companion4.getSetMeasurePolicy());
                                    Updater.set-impl(composer6, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
                                    Function2 setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
                                    if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                                        composer6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                                        composer6.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer4)), composer4, 0);
                                    composer4.startReplaceableGroup(2058660585);
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    composer5 = composer4;
                                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(companion3, Dp.constructor-impl(48)), 0L, Dp.constructor-impl(4), 0L, 0, composer5, 390, 26);
                                    composer5.endReplaceableGroup();
                                    composer5.endNode();
                                    composer5.endReplaceableGroup();
                                    composer5.endReplaceableGroup();
                                } else {
                                    composer5 = composer4;
                                }
                                composer5.endReplaceableGroup();
                                AepColumnStyle textColumnStyle = smallImageUIStyle2.getTextColumnStyle();
                                final SmallImageUI smallImageUI3 = smallImageUI2;
                                final SmallImageUIStyle smallImageUIStyle3 = smallImageUIStyle2;
                                final AepUIEventObserver aepUIEventObserver3 = aepUIEventObserver2;
                                AepColumnComposableKt.AepColumnComposable(textColumnStyle, ComposableLambdaKt.composableLambda(composer5, 1630887555, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$2.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(ColumnScope columnScope2, Composer composer7, int i4) {
                                        Intrinsics.checkNotNullParameter(columnScope2, "$this$AepColumnComposable");
                                        if ((i4 & 81) != 16 || !composer7.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1630887555, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SmallImageCard.kt:119)");
                                            }
                                            composer7.startReplaceableGroup(1834494419);
                                            AepTextComposableKt.AepTextComposable(smallImageUI3.getTemplate().getTitle(), smallImageUIStyle3.getTitleTextStyle(), composer7, 64, 0);
                                            composer7.endReplaceableGroup();
                                            AepText body = smallImageUI3.getTemplate().getBody();
                                            composer7.startReplaceableGroup(1834494660);
                                            if (body != null) {
                                                AepTextComposableKt.AepTextComposable(body, smallImageUIStyle3.getBodyTextStyle(), composer7, 64, 0);
                                                Unit unit3 = Unit.INSTANCE;
                                            }
                                            composer7.endReplaceableGroup();
                                            AepRowStyle buttonRowStyle = smallImageUIStyle3.getButtonRowStyle();
                                            final SmallImageUI smallImageUI4 = smallImageUI3;
                                            final SmallImageUIStyle smallImageUIStyle4 = smallImageUIStyle3;
                                            final AepUIEventObserver aepUIEventObserver4 = aepUIEventObserver3;
                                            AepRowComposableKt.AepRowComposable(buttonRowStyle, ComposableLambdaKt.composableLambda(composer7, -1013722862, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.3.1.2.3.3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(3);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(RowScope rowScope2, Composer composer8, int i5) {
                                                    Intrinsics.checkNotNullParameter(rowScope2, "$this$AepRowComposable");
                                                    if ((((i5 & 14) == 0 ? (composer8.changed(rowScope2) ? 4 : 2) | i5 : i5) & 91) != 18 || !composer8.getSkipping()) {
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventStart(-1013722862, i5, -1, "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SmallImageCard.kt:134)");
                                                        }
                                                        List<AepButton> buttons = smallImageUI4.getTemplate().getButtons();
                                                        if (buttons != null) {
                                                            SmallImageUIStyle smallImageUIStyle5 = smallImageUIStyle4;
                                                            final AepUIEventObserver aepUIEventObserver5 = aepUIEventObserver4;
                                                            final SmallImageUI smallImageUI5 = smallImageUI4;
                                                            int i6 = 0;
                                                            for (Object obj : buttons) {
                                                                int i7 = i6 + 1;
                                                                if (i6 < 0) {
                                                                    CollectionsKt.throwIndexOverflow();
                                                                }
                                                                final AepButton aepButton = (AepButton) obj;
                                                                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$3$1$2$3$3$1$1
                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }

                                                                    public /* bridge */ /* synthetic */ Object invoke() {
                                                                        m275invoke();
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                                                    public final void m275invoke() {
                                                                        AepUIEventObserver aepUIEventObserver6 = aepUIEventObserver5;
                                                                        if (aepUIEventObserver6 != null) {
                                                                            aepUIEventObserver6.onEvent(new UIEvent.Interact(smallImageUI5, new UIAction.Click(aepButton.getId(), aepButton.getActionUrl())));
                                                                        }
                                                                    }
                                                                };
                                                                AepButtonStyle aepButtonStyle = smallImageUIStyle5.getButtonStyle()[i6];
                                                                Modifier.Companion modifier4 = aepButtonStyle.getModifier();
                                                                if (modifier4 == null) {
                                                                    modifier4 = Modifier.Companion;
                                                                }
                                                                aepButtonStyle.setModifier(modifier4.then(rowScope2.weight(Modifier.Companion, 1.0f, false)));
                                                                Unit unit4 = Unit.INSTANCE;
                                                                AepButtonComposableKt.AepButtonComposable(aepButton, function0, aepButtonStyle, composer8, 512, 0);
                                                                i6 = i7;
                                                            }
                                                        }
                                                        if (ComposerKt.isTraceInProgress()) {
                                                            ComposerKt.traceEventEnd();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    composer8.skipToGroupEnd();
                                                }
                                            }), composer7, 56, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer7.skipToGroupEnd();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmallImageCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SmallImageCard$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap SmallImageCard$lambda$4(MutableState<Bitmap> mutableState) {
        return (Bitmap) mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmallImageCard$lambda$5(MutableState<Bitmap> mutableState, Bitmap bitmap) {
        mutableState.setValue(bitmap);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: SmallImageCard.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt$SmallImageCard$1", f = "SmallImageCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<Bitmap> $imageBitmap$delegate;
        final /* synthetic */ String $imageUrl;
        final /* synthetic */ MutableState<Boolean> $isLoading$delegate;
        final /* synthetic */ AepUIEventObserver $observer;
        final /* synthetic */ SmallImageUI $ui;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AepUIEventObserver aepUIEventObserver, SmallImageUI smallImageUI, String str, MutableState<Boolean> mutableState, MutableState<Bitmap> mutableState2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$observer = aepUIEventObserver;
            this.$ui = smallImageUI;
            this.$imageUrl = str;
            this.$isLoading$delegate = mutableState;
            this.$imageBitmap$delegate = mutableState2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$observer, this.$ui, this.$imageUrl, this.$isLoading$delegate, this.$imageBitmap$delegate, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AepUIEventObserver aepUIEventObserver = this.$observer;
                if (aepUIEventObserver != null) {
                    aepUIEventObserver.onEvent(new UIEvent.Display(this.$ui));
                }
                String str = this.$imageUrl;
                if (str == null || StringsKt.isBlank(str)) {
                    SmallImageCardKt.SmallImageCard$lambda$2(this.$isLoading$delegate, false);
                } else {
                    ContentCardImageManager contentCardImageManager = ContentCardImageManager.INSTANCE;
                    String str2 = this.$imageUrl;
                    final MutableState<Bitmap> mutableState = this.$imageBitmap$delegate;
                    final MutableState<Boolean> mutableState2 = this.$isLoading$delegate;
                    ContentCardImageManager.getContentCardImageBitmap$messaging_phoneRelease$default(contentCardImageManager, str2, null, new Function1<Result<? extends Bitmap>, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.SmallImageCardKt.SmallImageCard.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m272invoke(((Result) obj2).unbox-impl());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m272invoke(Object obj2) {
                            MutableState<Bitmap> mutableState3 = mutableState;
                            MutableState<Boolean> mutableState4 = mutableState2;
                            if (Result.isSuccess-impl(obj2)) {
                                SmallImageCardKt.SmallImageCard$lambda$5(mutableState3, (Bitmap) obj2);
                                SmallImageCardKt.SmallImageCard$lambda$2(mutableState4, false);
                            }
                            MutableState<Boolean> mutableState5 = mutableState2;
                            if (Result.exceptionOrNull-impl(obj2) != null) {
                                SmallImageCardKt.SmallImageCard$lambda$2(mutableState5, false);
                            }
                        }
                    }, 2, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
