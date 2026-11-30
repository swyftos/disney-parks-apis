package com.disney.wdpro.ma.support.choose_party.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.accessibility.delegates.MAApplyOnceViewAccessibilityDelegate;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.MAPartyMemberSelectionAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAAddAGuestDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MANoGuestsMessageDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.viewtype.MAFocusableGuestViewType;
import com.disney.wdpro.ma.support.list_ui.adapter.MAStickyHeaderAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageWithCTADelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MARadioButtonGroupDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MATitleWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Deprecated(message = "Replaced with MAPartyMemberSelectionDiffUtilAdapter", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.choose_party.MAPartyMemberSelectionDiffUtilAdapter", imports = {}))
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u000243B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020#¢\u0006\u0004\b&\u0010'J\u001b\u0010&\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0!¢\u0006\u0004\b&\u0010(J-\u0010*\u001a\u00020\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0!2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020#¢\u0006\u0004\b*\u0010'J\u001b\u0010*\u001a\u00020\u00182\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0!¢\u0006\u0004\b*\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00100\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00102R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00102¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MAStickyHeaderAdapter;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;", "selectAllListener", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "guestSelectorListener", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$Listener;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;)V", "Lcom/disney/wdpro/commons/adapter/g;", "viewType", OppStringUtils.EMPTY_STRING, "isFocusedForAccessibility", "(Lcom/disney/wdpro/commons/adapter/g;)Z", "Landroid/view/ViewGroup;", "parent", OppStringUtils.EMPTY_STRING, "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "isStickyHeader", "(I)Z", OppStringUtils.EMPTY_STRING, "viewTypes", OppStringUtils.EMPTY_STRING, "accessibilityFocusId", "accessibilityMessage", "addViewTypesToDisplay", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/util/List;)V", "updatedViewTypes", "updateViewTypesToDisplay", OppStringUtils.EMPTY_STRING, "items", "Ljava/util/List;", "Landroidx/collection/m1;", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapters", "Landroidx/collection/m1;", "Ljava/lang/String;", "Companion", "ChoosePartyDiffCallback", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPartyMemberSelectionAdapter extends RecyclerView.h<RecyclerView.g0> implements MAStickyHeaderAdapter {
    private static final int INITIAL_ADAPTER_CAPACITY = 10;

    @NotNull
    private String accessibilityFocusId;

    @NotNull
    private String accessibilityMessage;

    @NotNull
    private final m1<c<?, ?>> delegateAdapters;

    @NotNull
    private final List<g> items;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/MAPartyMemberSelectionAdapter$ChoosePartyDiffCallback;", "Landroidx/recyclerview/widget/h$b;", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/commons/adapter/g;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", OppStringUtils.EMPTY_STRING, "oldItemPosition", "newItemPosition", OppStringUtils.EMPTY_STRING, "areItemsTheSame", "(II)Z", "getOldListSize", "()I", "getNewListSize", "areContentsTheSame", "Ljava/util/List;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ChoosePartyDiffCallback extends h.b {

        @NotNull
        private final List<g> newList;

        @NotNull
        private final List<g> oldList;

        public ChoosePartyDiffCallback(@NotNull List<? extends g> list, @NotNull List<? extends g> list2) {
            Intrinsics.checkNotNullParameter(list, "oldList");
            Intrinsics.checkNotNullParameter(list2, "newList");
            this.oldList = list;
            this.newList = list2;
        }

        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            MAHorzLineDelegateAdapter.MAHorzLineViewType mAHorzLineViewType = (g) this.oldList.get(oldItemPosition);
            MADiffUtilAdapterItem mADiffUtilAdapterItem = (g) this.newList.get(newItemPosition);
            return ((mAHorzLineViewType instanceof MAHorzLineDelegateAdapter.MAHorzLineViewType) && (mADiffUtilAdapterItem instanceof MAHorzLineDelegateAdapter.MAHorzLineViewType)) ? mAHorzLineViewType.compareContentTo(mADiffUtilAdapterItem) : Intrinsics.areEqual(mAHorzLineViewType, mADiffUtilAdapterItem);
        }

        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            MAPartyMemberDelegateAdapter.Model model = (g) this.oldList.get(oldItemPosition);
            MAPartyMemberDelegateAdapter.Model model2 = (g) this.newList.get(newItemPosition);
            if ((model instanceof MASelectAllDelegateAdapter.MASelectAllViewType) && (model2 instanceof MASelectAllDelegateAdapter.MASelectAllViewType)) {
                return true;
            }
            if ((model instanceof MAHorzLineDelegateAdapter.MAHorzLineViewType) && (model2 instanceof MAHorzLineDelegateAdapter.MAHorzLineViewType)) {
                return true;
            }
            if ((model instanceof MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType) && (model2 instanceof MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType)) {
                return true;
            }
            if ((model instanceof MADisplayMessageDelegateAdapter.DisplayMessageViewType) && (model2 instanceof MADisplayMessageDelegateAdapter.DisplayMessageViewType)) {
                return true;
            }
            if ((model instanceof MADisplayMessageWithCTADelegateAdapter.Model) && (model2 instanceof MADisplayMessageWithCTADelegateAdapter.Model)) {
                return true;
            }
            if ((model instanceof MAPartyMemberDelegateAdapter.Model) && (model2 instanceof MAPartyMemberDelegateAdapter.Model)) {
                return Intrinsics.areEqual(model.getGuestId(), model2.getGuestId());
            }
            if ((model instanceof MAAddAGuestDelegateAdapter.Model) && (model2 instanceof MAAddAGuestDelegateAdapter.Model)) {
                return true;
            }
            if ((model instanceof MATitleWithMessageDelegateAdapter.Model) && (model2 instanceof MATitleWithMessageDelegateAdapter.Model)) {
                return true;
            }
            return (model instanceof MARadioButtonGroupDelegateAdapter.Model) && (model2 instanceof MARadioButtonGroupDelegateAdapter.Model);
        }

        public int getNewListSize() {
            return this.newList.size();
        }

        public int getOldListSize() {
            return this.oldList.size();
        }
    }

    public MAPartyMemberSelectionAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MASelectAllDelegateAdapter.Listener listener, @Nullable MAPartyMemberDelegateAdapter.Listener listener2) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(listener, "selectAllListener");
        this.items = new ArrayList();
        m1<c<?, ?>> m1Var = new m1<>(INITIAL_ADAPTER_CAPACITY);
        this.delegateAdapters = m1Var;
        this.accessibilityMessage = OppStringUtils.EMPTY_STRING;
        this.accessibilityFocusId = OppStringUtils.EMPTY_STRING;
        m1Var.k(MASelectAllDelegateAdapter.INSTANCE.getVIEW_TYPE(), new MASelectAllDelegateAdapter(listener));
        m1Var.k(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE(), new MAHorzLineDelegateAdapter());
        m1Var.k(MAStickySectionTitleDelegateAdapter.Companion.getVIEW_TYPE(), new MAStickySectionTitleDelegateAdapter());
        m1Var.k(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE(), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null));
        m1Var.k(MADisplayMessageWithCTADelegateAdapter.Companion.getVIEW_TYPE(), new MADisplayMessageWithCTADelegateAdapter());
        m1Var.k(MAPartyMemberDelegateAdapter.INSTANCE.getVIEW_TYPE(), new MAPartyMemberDelegateAdapter(listener2, mAAssetTypeRendererFactory));
        m1Var.k(MAAddAGuestDelegateAdapter.INSTANCE.getVIEW_TYPE(), new MAAddAGuestDelegateAdapter(mAAssetTypeRendererFactory));
        m1Var.k(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE(), new MAUnableToDisplayDelegateAdapter(mAAssetTypeRendererFactory));
        m1Var.k(MANoGuestsMessageDelegateAdapter.INSTANCE.getVIEW_TYPE(), new MANoGuestsMessageDelegateAdapter());
        m1Var.k(MAImageWithMessageDelegateAdapter.Companion.getVIEW_TYPE(), new MAImageWithMessageDelegateAdapter(mAAssetTypeRendererFactory));
        m1Var.k(MATitleWithMessageDelegateAdapter.Companion.getVIEW_TYPE(), new MATitleWithMessageDelegateAdapter());
        m1Var.k(MARadioButtonGroupDelegateAdapter.Companion.getVIEW_TYPE(), new MARadioButtonGroupDelegateAdapter());
    }

    public static /* synthetic */ void addViewTypesToDisplay$default(MAPartyMemberSelectionAdapter mAPartyMemberSelectionAdapter, List list, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = OppStringUtils.EMPTY_STRING;
        }
        mAPartyMemberSelectionAdapter.addViewTypesToDisplay(list, str, str2);
    }

    private final boolean isFocusedForAccessibility(g viewType) {
        if (!(viewType instanceof MAFocusableGuestViewType)) {
            return false;
        }
        MAFocusableGuestViewType mAFocusableGuestViewType = (MAFocusableGuestViewType) viewType;
        return mAFocusableGuestViewType.getGuestId().length() > 0 && Intrinsics.areEqual(mAFocusableGuestViewType.getGuestId(), this.accessibilityFocusId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(MAPartyMemberSelectionAdapter mAPartyMemberSelectionAdapter, AccessibilityNodeInfo accessibilityNodeInfo) {
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "it");
        accessibilityNodeInfo.setText(mAPartyMemberSelectionAdapter.accessibilityMessage);
        accessibilityNodeInfo.setContentDescription(mAPartyMemberSelectionAdapter.accessibilityMessage);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(RecyclerView.g0 g0Var) {
        g0Var.itemView.requestFocus();
    }

    public static /* synthetic */ void updateViewTypesToDisplay$default(MAPartyMemberSelectionAdapter mAPartyMemberSelectionAdapter, List list, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = OppStringUtils.EMPTY_STRING;
        }
        mAPartyMemberSelectionAdapter.updateViewTypesToDisplay(list, str, str2);
    }

    public final void addViewTypesToDisplay(@NotNull List<? extends g> viewTypes, @NotNull String accessibilityFocusId, @NotNull String accessibilityMessage) {
        Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
        Intrinsics.checkNotNullParameter(accessibilityFocusId, "accessibilityFocusId");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        this.accessibilityFocusId = accessibilityFocusId;
        this.accessibilityMessage = accessibilityMessage;
        addViewTypesToDisplay(viewTypes);
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    public boolean isStickyHeader(int position) {
        MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType mAStickySectionTitleViewType = (g) CollectionsKt.getOrNull(this.items, position);
        if (mAStickySectionTitleViewType != null && (mAStickySectionTitleViewType instanceof MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType)) {
            MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType mAStickySectionTitleViewType2 = mAStickySectionTitleViewType;
            if (mAStickySectionTitleViewType2.isSticky() && mAStickySectionTitleViewType2.getShouldPush()) {
                return true;
            }
        }
        return false;
    }

    public void onBindViewHolder(@NotNull final RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(position);
        g gVar = this.items.get(position);
        Object objE = this.delegateAdapters.e(itemViewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((c) objE).onBindViewHolder(holder, gVar);
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(ViewAccessibilityExtensionsKt.getAccessibilityManager(view)) && isFocusedForAccessibility(gVar)) {
            this.accessibilityFocusId = OppStringUtils.EMPTY_STRING;
            if (this.accessibilityMessage.length() > 0) {
                holder.itemView.setAccessibilityDelegate(new MAApplyOnceViewAccessibilityDelegate(500L, new Function1() { // from class: f20.c
                    public final Object invoke(Object obj) {
                        return MAPartyMemberSelectionAdapter.onBindViewHolder$lambda$0(this.a, (AccessibilityNodeInfo) obj);
                    }
                }));
                holder.itemView.postDelayed(new Runnable() { // from class: f20.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        MAPartyMemberSelectionAdapter.onBindViewHolder$lambda$1(holder);
                    }
                }, 100L);
            }
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE);
        RecyclerView.g0 g0VarOnCreateViewHolder = ((c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    public /* bridge */ void setupStickyHeaderView(@NotNull View view) {
        super.setupStickyHeaderView(view);
    }

    public /* bridge */ void teardownStickyHeaderView(@NotNull View view) {
        super.teardownStickyHeaderView(view);
    }

    public final void updateViewTypesToDisplay(@NotNull List<? extends g> updatedViewTypes, @NotNull String accessibilityFocusId, @NotNull String accessibilityMessage) {
        Intrinsics.checkNotNullParameter(updatedViewTypes, "updatedViewTypes");
        Intrinsics.checkNotNullParameter(accessibilityFocusId, "accessibilityFocusId");
        Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
        this.accessibilityFocusId = accessibilityFocusId;
        this.accessibilityMessage = accessibilityMessage;
        updateViewTypesToDisplay(updatedViewTypes);
    }

    public final void addViewTypesToDisplay(@NotNull List<? extends g> viewTypes) {
        Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
        this.items.clear();
        this.items.addAll(viewTypes);
        notifyDataSetChanged();
    }

    public final void updateViewTypesToDisplay(@NotNull List<? extends g> updatedViewTypes) {
        Intrinsics.checkNotNullParameter(updatedViewTypes, "updatedViewTypes");
        h.e eVarB = h.b(new ChoosePartyDiffCallback(this.items, updatedViewTypes));
        Intrinsics.checkNotNullExpressionValue(eVarB, "calculateDiff(...)");
        this.items.clear();
        this.items.addAll(updatedViewTypes);
        eVarB.c(this);
    }
}
