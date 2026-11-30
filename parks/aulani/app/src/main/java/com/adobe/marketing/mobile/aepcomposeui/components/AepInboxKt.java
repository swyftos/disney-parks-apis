package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.InboxEvent;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepInboxEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState;
import com.adobe.marketing.mobile.aepcomposeui.style.AepButtonStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepCardStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.ImageOnlyUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.InboxUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.LargeImageUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.SmallImageUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepColor;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepInboxLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AepInbox.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001a'\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000eH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000eH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"AepInbox", "", "uiState", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "inboxStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle;", "itemsStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;", "observer", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepInboxEventObserver;", "(Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepInboxEventObserver;Landroidx/compose/runtime/Composer;II)V", "createUnreadCardsStyle", "cardsStyle", "unreadCardColor", "Landroidx/compose/ui/graphics/Color;", "createUnreadCardsStyle-bMF-p3s", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;Landroidx/compose/ui/graphics/Color;Landroidx/compose/runtime/Composer;I)Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;", "createUnreadImageOnlyStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "originalStyle", "createUnreadImageOnlyStyle-RPmYEkk", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;JLandroidx/compose/runtime/Composer;I)Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "createUnreadLargeImageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;", "createUnreadLargeImageStyle-RPmYEkk", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;JLandroidx/compose/runtime/Composer;I)Lcom/adobe/marketing/mobile/aepcomposeui/style/LargeImageUIStyle;", "createUnreadSmallImageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "createUnreadSmallImageStyle-RPmYEkk", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;JLandroidx/compose/runtime/Composer;I)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AepInboxKt {

    /* JADX INFO: compiled from: AepInbox.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AepInboxLayout.values().length];
            try {
                iArr[AepInboxLayout.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AepInboxLayout.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0367  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d9  */
    public static final void AepInbox(final InboxUIState inboxUIState, InboxUIStyle inboxUIStyle, AepUIStyle aepUIStyle, final AepInboxEventObserver aepInboxEventObserver, Composer composer, final int i, final int i2) {
        int i3;
        InboxUIStyle inboxUIStyleBuild;
        int i4;
        final InboxUIStyle inboxUIStyle2;
        AepUIStyle aepUIStyle2;
        InboxUIStyle inboxUIStyle3;
        Color colorM35getDarkQN2ZGVo;
        final InboxUIStyle inboxUIStyle4;
        final AepUIStyle aepUIStyle3;
        Intrinsics.checkNotNullParameter(inboxUIState, "uiState");
        Intrinsics.checkNotNullParameter(aepInboxEventObserver, "observer");
        Composer composerStartRestartGroup = composer.startRestartGroup(-163857077);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AepInbox)P(3)");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(inboxUIState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            i3 |= composerStartRestartGroup.changed(aepInboxEventObserver) ? 2048 : 1024;
        }
        if ((i2 & 6) != 6 || (i3 & 5851) != 1170 || !composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i5 != 0) {
                    inboxUIStyleBuild = new InboxUIStyle.Builder().build();
                    i3 &= -113;
                } else {
                    inboxUIStyleBuild = inboxUIStyle;
                }
                if (i6 != 0) {
                    InboxUIStyle inboxUIStyle5 = inboxUIStyleBuild;
                    i4 = i3 & (-897);
                    inboxUIStyle2 = inboxUIStyle5;
                    aepUIStyle2 = new AepUIStyle(null, null, null, 7, null);
                } else {
                    InboxUIStyle inboxUIStyle6 = inboxUIStyleBuild;
                    i4 = i3;
                    inboxUIStyle2 = inboxUIStyle6;
                    aepUIStyle2 = aepUIStyle;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if (i5 != 0) {
                    i3 &= -113;
                }
                if (i6 != 0) {
                    i3 &= -897;
                }
                aepUIStyle2 = aepUIStyle;
                i4 = i3;
                inboxUIStyle2 = inboxUIStyle;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-163857077, i4, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepInbox (AepInbox.kt:41)");
            }
            if (inboxUIState instanceof InboxUIState.Loading) {
                composerStartRestartGroup.startReplaceableGroup(-831587795);
                inboxUIStyle2.getLoadingView().invoke(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                if (inboxUIState instanceof InboxUIState.Error) {
                    composerStartRestartGroup.startReplaceableGroup(-831587712);
                    inboxUIStyle2.getErrorView().invoke(composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceableGroup();
                } else if (inboxUIState instanceof InboxUIState.Success) {
                    composerStartRestartGroup.startReplaceableGroup(-831587629);
                    InboxUIState.Success success = (InboxUIState.Success) inboxUIState;
                    EffectsKt.LaunchedEffect(success.getTemplate().getId(), Boolean.valueOf(success.getDisplayed$messaging_phoneRelease()), new AnonymousClass1(inboxUIState, aepInboxEventObserver, null), composerStartRestartGroup, 512);
                    composerStartRestartGroup.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Modifier modifier = Modifier.Companion;
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Function0 constructor = ComposeUiNode.Companion.getConstructor();
                    Function3 function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composer2 = Updater.constructor-impl(composerStartRestartGroup);
                    Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.box-impl(SkippableUpdater.constructor-impl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i7 = i4;
                    AepUIStyle aepUIStyle4 = aepUIStyle2;
                    SurfaceKt.Surface-T9BRK9s((Modifier) null, (Shape) null, Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.composableLambda(composerStartRestartGroup, -352903270, true, new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepInboxKt$AepInbox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i8) {
                            if ((i8 & 11) != 2 || !composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-352903270, i8, -1, "com.adobe.marketing.mobile.aepcomposeui.components.AepInbox.<anonymous>.<anonymous> (AepInbox.kt:67)");
                                }
                                AepTextKt.AepText(((InboxUIState.Success) inboxUIState).getTemplate().getHeading(), inboxUIStyle2.getHeadingStyle(), composer3, 64, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, 12583296, 123);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (success.getItems().isEmpty()) {
                        composerStartRestartGroup.startReplaceableGroup(742518911);
                        EmptyInboxKt.EmptyInbox(success.getTemplate().getEmptyMessage(), inboxUIStyle2.getEmptyMessageStyle(), success.getTemplate().getEmptyImage(), inboxUIStyle2.getEmptyImageStyle(), composerStartRestartGroup, 4160, 0);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceableGroup();
                        inboxUIStyle3 = inboxUIStyle2;
                        aepUIStyle2 = aepUIStyle4;
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(742519203);
                        boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup, 0);
                        Boolean boolValueOf = Boolean.valueOf(zIsSystemInDarkTheme);
                        AepColor unreadBgColor = inboxUIStyle2.getUnreadBgColor();
                        AepColor unreadBgColor2 = success.getTemplate().getUnreadBgColor();
                        composerStartRestartGroup.startReplaceableGroup(1618982084);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1,2,3):Composables.kt#9igjgp");
                        boolean zChanged = composerStartRestartGroup.changed(boolValueOf) | composerStartRestartGroup.changed(unreadBgColor) | composerStartRestartGroup.changed(unreadBgColor2);
                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                            if (zIsSystemInDarkTheme) {
                                AepColor unreadBgColor3 = inboxUIStyle2.getUnreadBgColor();
                                if (unreadBgColor3 == null || (colorM35getDarkQN2ZGVo = unreadBgColor3.m35getDarkQN2ZGVo()) == null) {
                                    AepColor unreadBgColor4 = success.getTemplate().getUnreadBgColor();
                                    if (unreadBgColor4 != null) {
                                        colorM35getDarkQN2ZGVo = unreadBgColor4.m35getDarkQN2ZGVo();
                                    } else {
                                        colorM35getDarkQN2ZGVo = null;
                                    }
                                }
                            } else {
                                AepColor unreadBgColor5 = inboxUIStyle2.getUnreadBgColor();
                                if (unreadBgColor5 != null) {
                                    colorM35getDarkQN2ZGVo = Color.box-impl(unreadBgColor5.m36getLight0d7_KjU());
                                } else {
                                    AepColor unreadBgColor6 = success.getTemplate().getUnreadBgColor();
                                    if (unreadBgColor6 != null) {
                                        colorM35getDarkQN2ZGVo = Color.box-impl(unreadBgColor6.m36getLight0d7_KjU());
                                    } else {
                                        colorM35getDarkQN2ZGVo = null;
                                    }
                                }
                            }
                            composerStartRestartGroup.updateRememberedValue(colorM35getDarkQN2ZGVo);
                            objRememberedValue = colorM35getDarkQN2ZGVo;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        AepUIStyle aepUIStyleM14createUnreadCardsStylebMFp3s = m14createUnreadCardsStylebMFp3s(aepUIStyle4, (Color) objRememberedValue, composerStartRestartGroup, 8);
                        int i8 = WhenMappings.$EnumSwitchMapping$0[success.getTemplate().getLayout().ordinal()];
                        if (i8 == 1) {
                            inboxUIStyle3 = inboxUIStyle2;
                            aepUIStyle2 = aepUIStyle4;
                            composerStartRestartGroup.startReplaceableGroup(742520267);
                            VerticalInboxKt.VerticalInbox(success, inboxUIStyle3, aepUIStyle2, aepUIStyleM14createUnreadCardsStylebMFp3s, aepInboxEventObserver, composerStartRestartGroup, (57344 & (i7 << 3)) | 4680);
                            composerStartRestartGroup.endReplaceableGroup();
                        } else if (i8 == 2) {
                            composerStartRestartGroup.startReplaceableGroup(742520707);
                            int i9 = ((i7 << 3) & 57344) | 4680;
                            inboxUIStyle3 = inboxUIStyle2;
                            aepUIStyle2 = aepUIStyle4;
                            HorizontalInboxKt.HorizontalInbox(success, inboxUIStyle3, aepUIStyle2, aepUIStyleM14createUnreadCardsStylebMFp3s, aepInboxEventObserver, composerStartRestartGroup, i9);
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(742521116);
                            composerStartRestartGroup.endReplaceableGroup();
                            inboxUIStyle3 = inboxUIStyle2;
                            aepUIStyle2 = aepUIStyle4;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    inboxUIStyle3 = inboxUIStyle2;
                    composerStartRestartGroup.startReplaceableGroup(-831584725);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                inboxUIStyle4 = inboxUIStyle3;
                aepUIStyle3 = aepUIStyle2;
            }
            inboxUIStyle3 = inboxUIStyle2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            inboxUIStyle4 = inboxUIStyle3;
            aepUIStyle3 = aepUIStyle2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            inboxUIStyle4 = inboxUIStyle;
            aepUIStyle3 = aepUIStyle;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.AepInboxKt.AepInbox.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer3, int i10) {
                AepInboxKt.AepInbox(inboxUIState, inboxUIStyle4, aepUIStyle3, aepInboxEventObserver, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
            }
        });
    }

    /* JADX INFO: renamed from: createUnreadCardsStyle-bMF-p3s, reason: not valid java name */
    private static final AepUIStyle m14createUnreadCardsStylebMFp3s(AepUIStyle aepUIStyle, Color color, Composer composer, int i) {
        composer.startReplaceableGroup(1196830090);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1196830090, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.createUnreadCardsStyle (AepInbox.kt:131)");
        }
        if (color == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return aepUIStyle;
        }
        int i2 = (i & 112) | 8;
        AepUIStyle aepUIStyle2 = new AepUIStyle(m17createUnreadSmallImageStyleRPmYEkk(aepUIStyle.getSmallImageUIStyle(), color.unbox-impl(), composer, i2), m16createUnreadLargeImageStyleRPmYEkk(aepUIStyle.getLargeImageUIStyle(), color.unbox-impl(), composer, i2), m15createUnreadImageOnlyStyleRPmYEkk(aepUIStyle.getImageOnlyUIStyle(), color.unbox-impl(), composer, i2));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return aepUIStyle2;
    }

    /* JADX INFO: renamed from: createUnreadSmallImageStyle-RPmYEkk, reason: not valid java name */
    private static final SmallImageUIStyle m17createUnreadSmallImageStyleRPmYEkk(SmallImageUIStyle smallImageUIStyle, long j, Composer composer, int i) {
        composer.startReplaceableGroup(-389039627);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-389039627, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.createUnreadSmallImageStyle (AepInbox.kt:148)");
        }
        SmallImageUIStyle.Builder builderButtonRowStyle = new SmallImageUIStyle.Builder().cardStyle(new AepCardStyle(smallImageUIStyle.getCardStyle().getModifier(), smallImageUIStyle.getCardStyle().getEnabled(), smallImageUIStyle.getCardStyle().getShape(), CardDefaults.INSTANCE.cardColors-ro_MJ88(j, 0L, 0L, 0L, composer, ((i >> 3) & 14) | (CardDefaults.$stable << 12), 14), smallImageUIStyle.getCardStyle().getElevation(), smallImageUIStyle.getCardStyle().getBorder())).imageStyle(smallImageUIStyle.getImageStyle()).rootRowStyle(smallImageUIStyle.getRootRowStyle()).textColumnStyle(smallImageUIStyle.getTextColumnStyle()).titleAepTextStyle(smallImageUIStyle.getTitleTextStyle()).bodyAepTextStyle(smallImageUIStyle.getBodyTextStyle()).buttonRowStyle(smallImageUIStyle.getButtonRowStyle());
        AepButtonStyle[] buttonStyle = smallImageUIStyle.getButtonStyle();
        ArrayList arrayList = new ArrayList(buttonStyle.length);
        for (AepButtonStyle aepButtonStyle : buttonStyle) {
            arrayList.add(aepButtonStyle);
        }
        SmallImageUIStyle smallImageUIStyleBuild = builderButtonRowStyle.buttonStyle((AepButtonStyle[]) arrayList.toArray(new AepButtonStyle[0])).dismissButtonStyle(smallImageUIStyle.getDismissButtonStyle()).dismissButtonAlignment(smallImageUIStyle.getDismissButtonAlignment()).build();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return smallImageUIStyleBuild;
    }

    /* JADX INFO: renamed from: createUnreadLargeImageStyle-RPmYEkk, reason: not valid java name */
    private static final LargeImageUIStyle m16createUnreadLargeImageStyleRPmYEkk(LargeImageUIStyle largeImageUIStyle, long j, Composer composer, int i) {
        composer.startReplaceableGroup(832980625);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(832980625, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.createUnreadLargeImageStyle (AepInbox.kt:172)");
        }
        LargeImageUIStyle.Builder builderButtonRowStyle = new LargeImageUIStyle.Builder().cardStyle(new AepCardStyle(largeImageUIStyle.getCardStyle().getModifier(), largeImageUIStyle.getCardStyle().getEnabled(), largeImageUIStyle.getCardStyle().getShape(), CardDefaults.INSTANCE.cardColors-ro_MJ88(j, 0L, 0L, 0L, composer, ((i >> 3) & 14) | (CardDefaults.$stable << 12), 14), largeImageUIStyle.getCardStyle().getElevation(), largeImageUIStyle.getCardStyle().getBorder())).imageStyle(largeImageUIStyle.getImageStyle()).rootColumnStyle(largeImageUIStyle.getRootColumnStyle()).textColumnStyle(largeImageUIStyle.getTextColumnStyle()).titleAepTextStyle(largeImageUIStyle.getTitleTextStyle()).bodyAepTextStyle(largeImageUIStyle.getBodyTextStyle()).buttonRowStyle(largeImageUIStyle.getButtonRowStyle());
        AepButtonStyle[] buttonStyle = largeImageUIStyle.getButtonStyle();
        ArrayList arrayList = new ArrayList(buttonStyle.length);
        for (AepButtonStyle aepButtonStyle : buttonStyle) {
            arrayList.add(aepButtonStyle);
        }
        LargeImageUIStyle largeImageUIStyleBuild = builderButtonRowStyle.buttonStyle((AepButtonStyle[]) arrayList.toArray(new AepButtonStyle[0])).dismissButtonStyle(largeImageUIStyle.getDismissButtonStyle()).dismissButtonAlignment(largeImageUIStyle.getDismissButtonAlignment()).build();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return largeImageUIStyleBuild;
    }

    /* JADX INFO: renamed from: createUnreadImageOnlyStyle-RPmYEkk, reason: not valid java name */
    private static final ImageOnlyUIStyle m15createUnreadImageOnlyStyleRPmYEkk(ImageOnlyUIStyle imageOnlyUIStyle, long j, Composer composer, int i) {
        composer.startReplaceableGroup(-1793523098);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1793523098, i, -1, "com.adobe.marketing.mobile.aepcomposeui.components.createUnreadImageOnlyStyle (AepInbox.kt:196)");
        }
        ImageOnlyUIStyle imageOnlyUIStyleBuild = new ImageOnlyUIStyle.Builder().cardStyle(new AepCardStyle(imageOnlyUIStyle.getCardStyle().getModifier(), imageOnlyUIStyle.getCardStyle().getEnabled(), imageOnlyUIStyle.getCardStyle().getShape(), CardDefaults.INSTANCE.cardColors-ro_MJ88(j, 0L, 0L, 0L, composer, ((i >> 3) & 14) | (CardDefaults.$stable << 12), 14), imageOnlyUIStyle.getCardStyle().getElevation(), imageOnlyUIStyle.getCardStyle().getBorder())).imageStyle(imageOnlyUIStyle.getImageStyle()).dismissButtonStyle(imageOnlyUIStyle.getDismissButtonStyle()).dismissButtonAlignment(imageOnlyUIStyle.getDismissButtonAlignment()).build();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return imageOnlyUIStyleBuild;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.aepcomposeui.components.AepInboxKt$AepInbox$1, reason: invalid class name */
    /* JADX INFO: compiled from: AepInbox.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.aepcomposeui.components.AepInboxKt$AepInbox$1", f = "AepInbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AepInboxEventObserver $observer;
        final /* synthetic */ InboxUIState $uiState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InboxUIState inboxUIState, AepInboxEventObserver aepInboxEventObserver, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uiState = inboxUIState;
            this.$observer = aepInboxEventObserver;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$uiState, this.$observer, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!((InboxUIState.Success) this.$uiState).getDisplayed$messaging_phoneRelease()) {
                    this.$observer.onInboxEvent(new InboxEvent.Display((InboxUIState.Success) this.$uiState));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
