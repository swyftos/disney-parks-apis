package com.disney.wdpro.ma.support.choose_party.accessibility.helper;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.delegates.MAApplyOnceViewAccessibilityDelegate;
import com.disney.wdpro.ma.support.list_ui.adapter.accessibility.MAAccessibilityFocusableTitleViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0002 \u001fB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\u00020\u00192\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001c\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MAPartyAccessibilityGuestOnClickHelper;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", OppStringUtils.EMPTY_STRING, "setupRecyclerViewAccessibility", "(Landroidx/recyclerview/widget/RecyclerView;)V", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "items", "clearFocusForAllViews", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)V", OppStringUtils.EMPTY_STRING, "titlePosition", OppStringUtils.EMPTY_STRING, "accessibilityMessage", "requestFocus", "(Landroidx/recyclerview/widget/RecyclerView;ILjava/lang/String;)V", "allItems", "accessibilityFocusId", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition;", "getTitleToFocus", "(Ljava/util/List;I)Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition;", "focusAndAnnounceMessage", "(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;I)V", "Lcom/disney/wdpro/analytics/o;", "Companion", "TitleToFocusPosition", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPartyAccessibilityGuestOnClickHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPartyAccessibilityGuestOnClickHelper.kt\ncom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n1878#2,3:99\n808#2,11:102\n295#2,2:113\n*S KotlinDebug\n*F\n+ 1 MAPartyAccessibilityGuestOnClickHelper.kt\ncom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper\n*L\n63#1:99,3\n82#1:102,11\n83#1:113,2\n*E\n"})
public final class MADefaultPartyAccessibilityGuestOnClickHelper implements MAPartyAccessibilityGuestOnClickHelper, MAViewAccessibilityExtensions {
    private static final long RECYCLERVIEW_ACCESSIBILITY_DELAY = 250;

    @NotNull
    private final o crashHelper;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "TitleToFocus", "NoTitle", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition$NoTitle;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition$TitleToFocus;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class TitleToFocusPosition {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition$NoTitle;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition;", "<init>", "()V", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoTitle extends TitleToFocusPosition {

            @NotNull
            public static final NoTitle INSTANCE = new NoTitle();

            private NoTitle() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition$TitleToFocus;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/helper/MADefaultPartyAccessibilityGuestOnClickHelper$TitleToFocusPosition;", "position", OppStringUtils.EMPTY_STRING, "<init>", "(I)V", "getPosition", "()I", "component1", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", OppStringUtils.EMPTY_STRING, "hashCode", "toString", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TitleToFocus extends TitleToFocusPosition {
            private final int position;

            public TitleToFocus(int i) {
                super(null);
                this.position = i;
            }

            public static /* synthetic */ TitleToFocus copy$default(TitleToFocus titleToFocus, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = titleToFocus.position;
                }
                return titleToFocus.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getPosition() {
                return this.position;
            }

            @NotNull
            public final TitleToFocus copy(int position) {
                return new TitleToFocus(position);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof TitleToFocus) && this.position == ((TitleToFocus) other).position;
            }

            public final int getPosition() {
                return this.position;
            }

            public int hashCode() {
                return Integer.hashCode(this.position);
            }

            @NotNull
            public String toString() {
                return "TitleToFocus(position=" + this.position + ")";
            }
        }

        public /* synthetic */ TitleToFocusPosition(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TitleToFocusPosition() {
        }
    }

    @Inject
    public MADefaultPartyAccessibilityGuestOnClickHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    private final void clearFocusForAllViews(RecyclerView recyclerView, List<? extends MADiffUtilAdapterItem> items) {
        recyclerView.clearFocus();
        int i = 0;
        for (Object obj : items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecyclerView.q layoutManager = recyclerView.getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i) : null;
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.clearFocus();
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void focusAndAnnounceMessage$lambda$0(MADefaultPartyAccessibilityGuestOnClickHelper mADefaultPartyAccessibilityGuestOnClickHelper, List list, int i, RecyclerView recyclerView, String str) throws NoWhenBranchMatchedException {
        TitleToFocusPosition titleToFocus = mADefaultPartyAccessibilityGuestOnClickHelper.getTitleToFocus(list, i);
        if (!(titleToFocus instanceof TitleToFocusPosition.TitleToFocus)) {
            if (!Intrinsics.areEqual(titleToFocus, TitleToFocusPosition.NoTitle.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            mADefaultPartyAccessibilityGuestOnClickHelper.crashHelper.recordHandledException(new IllegalStateException("Accessibility No Title To Focus"));
        } else {
            mADefaultPartyAccessibilityGuestOnClickHelper.setupRecyclerViewAccessibility(recyclerView);
            TitleToFocusPosition.TitleToFocus titleToFocus2 = (TitleToFocusPosition.TitleToFocus) titleToFocus;
            recyclerView.scrollToPosition(titleToFocus2.getPosition());
            mADefaultPartyAccessibilityGuestOnClickHelper.clearFocusForAllViews(recyclerView, list);
            mADefaultPartyAccessibilityGuestOnClickHelper.requestFocus(recyclerView, titleToFocus2.getPosition(), str);
        }
    }

    private final TitleToFocusPosition getTitleToFocus(List<? extends MADiffUtilAdapterItem> allItems, int accessibilityFocusId) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : allItems) {
            if (obj instanceof MAAccessibilityFocusableTitleViewType) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MAAccessibilityFocusableTitleViewType) next).getAccessibilityFocusId() != accessibilityFocusId);
        MADiffUtilAdapterItem mADiffUtilAdapterItem = (MAAccessibilityFocusableTitleViewType) next;
        return mADiffUtilAdapterItem != null ? new TitleToFocusPosition.TitleToFocus(allItems.indexOf(mADiffUtilAdapterItem)) : TitleToFocusPosition.NoTitle.INSTANCE;
    }

    private final void requestFocus(RecyclerView recyclerView, int titlePosition, final String accessibilityMessage) {
        RecyclerView.q layoutManager = recyclerView.getLayoutManager();
        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(titlePosition) : null;
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.setFocusable(true);
        }
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.setFocusableInTouchMode(true);
        }
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.setAccessibilityDelegate(new MAApplyOnceViewAccessibilityDelegate(500L, new Function1() { // from class: com.disney.wdpro.ma.support.choose_party.accessibility.helper.b
                public final Object invoke(Object obj) {
                    return MADefaultPartyAccessibilityGuestOnClickHelper.requestFocus$lambda$0(accessibilityMessage, (AccessibilityNodeInfo) obj);
                }
            }));
        }
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.requestFocus();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestFocus$lambda$0(String str, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "it");
        accessibilityNodeInfo.setText(str);
        accessibilityNodeInfo.setContentDescription(str);
        return Unit.INSTANCE;
    }

    private final void setupRecyclerViewAccessibility(RecyclerView recyclerView) {
        recyclerView.setFocusable(true);
        recyclerView.setFocusableInTouchMode(true);
        recyclerView.setDescendantFocusability(262144);
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @Override // com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAPartyAccessibilityGuestOnClickHelper
    public void focusAndAnnounceMessage(@NotNull final List<? extends MADiffUtilAdapterItem> items, @NotNull final RecyclerView recyclerView, @NotNull final String accessibilityMessage, final int accessibilityFocusId) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        if (!AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(recyclerView)) || accessibilityMessage.length() <= 0 || accessibilityFocusId == -1) {
            return;
        }
        recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.ma.support.choose_party.accessibility.helper.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                MADefaultPartyAccessibilityGuestOnClickHelper.focusAndAnnounceMessage$lambda$0(this.a, items, accessibilityFocusId, recyclerView, accessibilityMessage);
            }
        }, RECYCLERVIEW_ACCESSIBILITY_DELAY);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }
}
