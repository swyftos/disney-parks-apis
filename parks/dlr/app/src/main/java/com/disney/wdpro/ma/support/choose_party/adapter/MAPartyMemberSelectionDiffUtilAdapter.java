package com.disney.wdpro.ma.support.choose_party.adapter;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.accessibility.delegates.MAApplyOnceViewAccessibilityDelegate;
import com.disney.wdpro.ma.support.choose_party.adapter.MAPartyMemberSelectionDiffUtilAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.viewtype.MAFocusableGuestViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyViewType;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionDiffUtilAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderAdapter;", OppStringUtils.EMPTY_STRING, OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/commons/adapter/g;", "viewType", OppStringUtils.EMPTY_STRING, "isFocusedForAccessibility", "(Lcom/disney/wdpro/commons/adapter/g;)Z", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "isStickyHeader", "(I)Z", "Landroid/view/View;", "stickyHeader", "setupStickyHeaderView", "(Landroid/view/View;)V", "teardownStickyHeaderView", OppStringUtils.EMPTY_STRING, "accessibilityFocusId", "accessibilityMessage", "updateAccessibility", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPartyMemberSelectionDiffUtilAdapter extends MABaseDiffUtilAdapter implements MAStickyHeaderAdapter {

    @NotNull
    private String accessibilityFocusId;

    @NotNull
    private String accessibilityMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MAPartyMemberSelectionDiffUtilAdapter(@NotNull Map<Integer, c<?, ?>> map) {
        super(map, (h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(map, "map");
        this.accessibilityMessage = OppStringUtils.EMPTY_STRING;
        this.accessibilityFocusId = OppStringUtils.EMPTY_STRING;
    }

    private final boolean isFocusedForAccessibility(g viewType) {
        if (!(viewType instanceof MAFocusableGuestViewType)) {
            return false;
        }
        MAFocusableGuestViewType mAFocusableGuestViewType = (MAFocusableGuestViewType) viewType;
        return mAFocusableGuestViewType.getGuestId().length() > 0 && Intrinsics.areEqual(mAFocusableGuestViewType.getGuestId(), this.accessibilityFocusId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(MAPartyMemberSelectionDiffUtilAdapter mAPartyMemberSelectionDiffUtilAdapter, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "it");
        accessibilityNodeInfo.setText(mAPartyMemberSelectionDiffUtilAdapter.accessibilityMessage);
        accessibilityNodeInfo.setContentDescription(mAPartyMemberSelectionDiffUtilAdapter.accessibilityMessage);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(RecyclerView.g0 g0Var) {
        g0Var.itemView.requestFocus();
    }

    public static /* synthetic */ void updateAccessibility$default(MAPartyMemberSelectionDiffUtilAdapter mAPartyMemberSelectionDiffUtilAdapter, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = OppStringUtils.EMPTY_STRING;
        }
        mAPartyMemberSelectionDiffUtilAdapter.updateAccessibility(str, str2);
    }

    public boolean isStickyHeader(int position) {
        List currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        return CollectionsKt.getOrNull(currentList, position) instanceof MAStickyViewType;
    }

    public void onBindViewHolder(@NotNull final RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, position);
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(ViewAccessibilityExtensionsKt.getAccessibilityManager(view))) {
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            if (isFocusedForAccessibility((g) item)) {
                this.accessibilityFocusId = OppStringUtils.EMPTY_STRING;
                if (this.accessibilityMessage.length() > 0) {
                    holder.itemView.setAccessibilityDelegate(new MAApplyOnceViewAccessibilityDelegate(500L, new Function1() { // from class: f20.e
                        public final Object invoke(Object obj) {
                            return MAPartyMemberSelectionDiffUtilAdapter.onBindViewHolder$lambda$0(this.a, (AccessibilityNodeInfo) obj);
                        }
                    }));
                    holder.itemView.postDelayed(new Runnable() { // from class: f20.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            MAPartyMemberSelectionDiffUtilAdapter.onBindViewHolder$lambda$1(holder);
                        }
                    }, 100L);
                }
            }
        }
    }

    public void setupStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
        stickyHeader.setElevation(4.0f);
    }

    public void teardownStickyHeaderView(@NotNull View stickyHeader) {
        Intrinsics.checkNotNullParameter(stickyHeader, "stickyHeader");
        stickyHeader.setElevation(AnimUtils.SCALE_DOWN);
    }

    public final void updateAccessibility(@NotNull String accessibilityFocusId, @NotNull String accessibilityMessage) {
        Intrinsics.checkNotNullParameter(accessibilityFocusId, "accessibilityFocusId");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        this.accessibilityFocusId = accessibilityFocusId;
        this.accessibilityMessage = accessibilityMessage;
    }
}
