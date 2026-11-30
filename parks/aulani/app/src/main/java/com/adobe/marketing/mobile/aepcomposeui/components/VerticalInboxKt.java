package com.adobe.marketing.mobile.aepcomposeui.components;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState;
import com.adobe.marketing.mobile.aepcomposeui.style.AepImageStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepLazyColumnStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.AepUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.style.InboxUIStyle;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VerticalInbox.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0002\u0010\u000b\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"VerticalInbox", "", "ui", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Success;", "inboxStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle;", "readCardsStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;", "unreadCardsStyle", "observer", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "(Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Success;Lcom/adobe/marketing/mobile/aepcomposeui/style/InboxUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepUIStyle;Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;Landroidx/compose/runtime/Composer;I)V", "getDefaultVerticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "reverseLayout", "", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class VerticalInboxKt {
    public static final void VerticalInbox(final InboxUIState.Success success, final InboxUIStyle inboxUIStyle, final AepUIStyle aepUIStyle, final AepUIStyle aepUIStyle2, final AepUIEventObserver aepUIEventObserver, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(success, "ui");
        Intrinsics.checkNotNullParameter(inboxUIStyle, "inboxStyle");
        Intrinsics.checkNotNullParameter(aepUIStyle, "readCardsStyle");
        Intrinsics.checkNotNullParameter(aepUIStyle2, "unreadCardsStyle");
        Composer composerStartRestartGroup = composer.startRestartGroup(2032801588);
        if (ComposerKt.isTraceInProgress()) {
            i2 = i;
            ComposerKt.traceEventStart(2032801588, i2, -1, "com.adobe.marketing.mobile.aepcomposeui.components.VerticalInbox (VerticalInbox.kt:35)");
        } else {
            i2 = i;
        }
        final List listTake = CollectionsKt.take(success.getItems(), success.getTemplate().getCapacity());
        if (!listTake.isEmpty()) {
            AepLazyColumnStyle lazyColumnStyle = inboxUIStyle.getLazyColumnStyle();
            Modifier modifier = lazyColumnStyle.getModifier();
            if (modifier == null) {
                modifier = (Modifier) Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            PaddingValues contentPadding = lazyColumnStyle.getContentPadding();
            if (contentPadding == null) {
                contentPadding = PaddingKt.PaddingValues-0680j_4(Dp.constructor-impl(0));
            }
            PaddingValues paddingValues = contentPadding;
            Boolean reverseLayout = lazyColumnStyle.getReverseLayout();
            boolean zBooleanValue = reverseLayout != null ? reverseLayout.booleanValue() : false;
            Arrangement.Vertical verticalArrangement = lazyColumnStyle.getVerticalArrangement();
            if (verticalArrangement == null) {
                Boolean reverseLayout2 = lazyColumnStyle.getReverseLayout();
                verticalArrangement = getDefaultVerticalArrangement(reverseLayout2 != null ? reverseLayout2.booleanValue() : false);
            }
            Arrangement.Vertical vertical = verticalArrangement;
            Alignment.Horizontal horizontalAlignment = lazyColumnStyle.getHorizontalAlignment();
            if (horizontalAlignment == null) {
                horizontalAlignment = Alignment.Companion.getStart();
            }
            Alignment.Horizontal horizontal = horizontalAlignment;
            FlingBehavior flingBehavior = lazyColumnStyle.getFlingBehavior();
            composerStartRestartGroup.startReplaceableGroup(-499380450);
            if (flingBehavior == null) {
                flingBehavior = ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, ScrollableDefaults.$stable);
            }
            FlingBehavior flingBehavior2 = flingBehavior;
            composerStartRestartGroup.endReplaceableGroup();
            Boolean userScrollEnabled = lazyColumnStyle.getUserScrollEnabled();
            LazyDslKt.LazyColumn(modifier2, (LazyListState) null, paddingValues, zBooleanValue, vertical, horizontal, flingBehavior2, userScrollEnabled != null ? userScrollEnabled.booleanValue() : true, new Function1<LazyListScope, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.VerticalInboxKt.VerticalInbox.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((LazyListScope) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyListScope lazyListScope) {
                    Triple triple;
                    Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
                    List<AepUI<?, ?>> list = listTake;
                    AepUIStyle aepUIStyle3 = aepUIStyle;
                    AepUIStyle aepUIStyle4 = aepUIStyle2;
                    if (success.getTemplate().getUnreadIcon() != null) {
                        AepImage unreadIcon = success.getTemplate().getUnreadIcon();
                        AepImageStyle unreadIconStyle = inboxUIStyle.getUnreadIconStyle();
                        Alignment unreadIconAlignment = inboxUIStyle.getUnreadIconAlignment();
                        if (unreadIconAlignment == null && (unreadIconAlignment = success.getTemplate().getUnreadIconAlignment()) == null) {
                            unreadIconAlignment = Alignment.Companion.getTopStart();
                        }
                        triple = new Triple(unreadIcon, unreadIconStyle, unreadIconAlignment);
                    } else {
                        triple = null;
                    }
                    AepListItemsKt.renderListItems(lazyListScope, list, aepUIStyle3, aepUIStyle4, triple, aepUIEventObserver);
                }
            }, composerStartRestartGroup, 0, 2);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup == null) {
            return;
        }
        final int i3 = i2;
        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.adobe.marketing.mobile.aepcomposeui.components.VerticalInboxKt.VerticalInbox.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i4) {
                VerticalInboxKt.VerticalInbox(success, inboxUIStyle, aepUIStyle, aepUIStyle2, aepUIEventObserver, composer2, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
            }
        });
    }

    private static final Arrangement.Vertical getDefaultVerticalArrangement(boolean z) {
        return z ? Arrangement.INSTANCE.getBottom() : Arrangement.INSTANCE.getTop();
    }
}
