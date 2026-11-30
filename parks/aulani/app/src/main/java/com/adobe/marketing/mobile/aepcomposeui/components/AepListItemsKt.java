package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.ImageOnlyUI;
import com.adobe.marketing.mobile.aepcomposeui.LargeImageUI;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.state.AepCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AepListItems.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\\\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0000¨\u0006\u0010"}, d2 = {"renderListItems", "", "Landroidx/compose/foundation/lazy/LazyListScope;", "items", "", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "readItemsStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;", "unreadItemsStyle", "unreadIcon", "Lkotlin/Triple;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "Landroidx/compose/ui/Alignment;", "observer", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepListItemsKt {
    public static /* synthetic */ void renderListItems$default(LazyListScope lazyListScope, List list, AepUIStyle aepUIStyle, AepUIStyle aepUIStyle2, Triple triple, AepUIEventObserver aepUIEventObserver, int i, Object obj) {
        if ((i & 4) != 0) {
            aepUIStyle2 = aepUIStyle;
        }
        if ((i & 8) != 0) {
            triple = null;
        }
        renderListItems(lazyListScope, list, aepUIStyle, aepUIStyle2, triple, aepUIEventObserver);
    }

    public static final void renderListItems(LazyListScope lazyListScope, final List<? extends AepUI<?, ?>> list, final AepUIStyle aepUIStyle, final AepUIStyle aepUIStyle2, final Triple<AepImage, AepImageStyle, ? extends Alignment> triple, final AepUIEventObserver aepUIEventObserver) {
        Intrinsics.checkNotNullParameter(lazyListScope, "<this>");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(aepUIStyle, "readItemsStyle");
        Intrinsics.checkNotNullParameter(aepUIStyle2, "unreadItemsStyle");
        final AnonymousClass1 anonymousClass1 = new Function1<AepUI<?, ?>, Object>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepListItemsKt.renderListItems.1
            public final Object invoke(AepUI<?, ?> aepUI) {
                Intrinsics.checkNotNullParameter(aepUI, "it");
                return aepUI.getTemplate().getId();
            }
        };
        final AepListItemsKt$renderListItems$$inlined$items$default$1 aepListItemsKt$renderListItems$$inlined$items$default$1 = new Function1() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepListItemsKt$renderListItems$$inlined$items$default$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m18invoke(AepUI<?, ?> aepUI) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m18invoke((AepUI<?, ?>) obj);
            }
        };
        lazyListScope.items(list.size(), anonymousClass1 != null ? new Function1<Integer, Object>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepListItemsKt$renderListItems$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return anonymousClass1.invoke(list.get(i));
            }
        } : null, new Function1<Integer, Object>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepListItemsKt$renderListItems$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return aepListItemsKt$renderListItems$$inlined$items$default$1.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepListItemsKt$renderListItems$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                Composer composer2;
                ComposerKt.sourceInformation(composer, "C148@6730L22:LazyDsl.kt#428nma");
                if ((i2 & 14) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 112) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if ((i3 & 731) == 146 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:148)");
                }
                AepUI aepUI = (AepUI) list.get(i);
                AepCardUIState state = aepUI.getState();
                if (!state.getDismissed()) {
                    Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(0));
                    composer.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation(composer, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composer, 0);
                    composer.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composer, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composer3 = Updater.constructor-impl(composer);
                    Updater.set-impl(composer3, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer3.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer)), composer, 0);
                    composer.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composer, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    Boolean read = state.getRead();
                    if (aepUI instanceof SmallImageUI) {
                        composer.startReplaceableGroup(-2139030066);
                        SmallImageCardKt.SmallImageCard((SmallImageUI) aepUI, (Intrinsics.areEqual(read, false) ? aepUIStyle2 : aepUIStyle).getSmallImageUIStyle(), aepUIEventObserver, composer, 72);
                        composer.endReplaceableGroup();
                    } else if (aepUI instanceof LargeImageUI) {
                        composer.startReplaceableGroup(-2139029579);
                        LargeImageCardKt.LargeImageCard((LargeImageUI) aepUI, (Intrinsics.areEqual(read, false) ? aepUIStyle2 : aepUIStyle).getLargeImageUIStyle(), aepUIEventObserver, composer, 72);
                        composer.endReplaceableGroup();
                    } else if (aepUI instanceof ImageOnlyUI) {
                        composer.startReplaceableGroup(-2139029093);
                        ImageOnlyCardKt.ImageOnlyCard((ImageOnlyUI) aepUI, (Intrinsics.areEqual(read, false) ? aepUIStyle2 : aepUIStyle).getImageOnlyUIStyle(), aepUIEventObserver, composer, 64);
                        composer.endReplaceableGroup();
                    } else {
                        composer.startReplaceableGroup(-2139028632);
                        composer.endReplaceableGroup();
                    }
                    composer.startReplaceableGroup(-151477463);
                    if (read == null || read.booleanValue() || triple == null) {
                        composer2 = composer;
                    } else {
                        Modifier modifierAlign = boxScope.align(Modifier.Companion, (Alignment) triple.getThird());
                        composer.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation(composer, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.getTopStart(), false, composer, 0);
                        composer.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation(composer, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                        Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                        Function3 function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierAlign);
                        if (!(composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer.startReusableNode();
                        if (composer.getInserting()) {
                            composer.createNode(constructor2);
                        } else {
                            composer.useNode();
                        }
                        Composer composer4 = Updater.constructor-impl(composer);
                        Updater.set-impl(composer4, measurePolicyRememberBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            composer4.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        function3ModifierMaterializerOf2.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composer)), composer, 0);
                        composer.startReplaceableGroup(2058660585);
                        ComposerKt.sourceInformationMarkerStart(composer, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        composer2 = composer;
                        AepAsyncImageKt.AepAsyncImage((AepImage) triple.getFirst(), (AepImageStyle) triple.getSecond(), null, null, composer2, 64, 12);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                    }
                    composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
    }
}
