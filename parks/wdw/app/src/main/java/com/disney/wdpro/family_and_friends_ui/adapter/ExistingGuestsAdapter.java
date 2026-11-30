package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.base.FnFRecyclerViewAdapter;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriendDuplicated;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 .2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002/.B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R\"\u0010\"\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010+\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FnFRecyclerViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestActions;", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter$DuplicatedGuestActionsListener;", "duplicatedGuestActionsListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter$DuplicatedGuestActionsListener;)V", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;", "newGuest", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "existingGuests", "", "init", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;Ljava/util/List;)V", "", "show", "showNewGuestProgressWheel", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;Z)V", "managedFriendDuplicated", "addNewGuest", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;)V", "removeNewGuest", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "", "positionInGroup", "(Lcom/disney/wdpro/commons/adapter/g;)I", "sizeGroup", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter$DuplicatedGuestActionsListener;", "Ljava/util/List;", "isNewGuestCallInProgress", "Z", "()Z", "setNewGuestCallInProgress", "(Z)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewType;", "warningView", "Lcom/disney/wdpro/family_and_friends_ui/adapter/HeaderDescriptionAdapter$HeaderDescriptionViewType;", "newGuestHeader", "existingGuestHeader", "emptyView", "Lcom/disney/wdpro/commons/adapter/g;", "Companion", "DuplicatedGuestActionsListener", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExistingGuestsAdapter extends FnFRecyclerViewAdapter implements DuplicatedGuestCardAdapter.DuplicatedGuestActions, AccessibilityUtils.AccessibilityPositionAwareProvider {
    private static final int VIEWS_TYPES_COUNT = 7;

    @NotNull
    private final DuplicatedGuestActionsListener duplicatedGuestActionsListener;

    @NotNull
    private final com.disney.wdpro.commons.adapter.g emptyView;

    @NotNull
    private final HeaderDescriptionAdapter.HeaderDescriptionViewType existingGuestHeader;

    @NotNull
    private List<? extends UIPerson> existingGuests;
    private boolean isNewGuestCallInProgress;

    @NotNull
    private final HeaderDescriptionAdapter.HeaderDescriptionViewType newGuestHeader;

    @NotNull
    private final HeaderDescriptionAdapter.HeaderDescriptionViewType warningView;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ExistingGuestsAdapter$DuplicatedGuestActionsListener;", "", "doNotAddGuest", "", "addGuestAnyway", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DuplicatedGuestActionsListener {
        void addGuestAnyway();

        void doNotAddGuest();
    }

    public ExistingGuestsAdapter(@NotNull Context context, @NotNull DuplicatedGuestActionsListener duplicatedGuestActionsListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(duplicatedGuestActionsListener, "duplicatedGuestActionsListener");
        this.duplicatedGuestActionsListener = duplicatedGuestActionsListener;
        this.existingGuests = CollectionsKt.emptyList();
        HeaderDescriptionAdapter.HeaderDescriptionViewType headerDescriptionViewType = new HeaderDescriptionAdapter.HeaderDescriptionViewType(RecyclerViewConstants.DUPLICATED_GUEST_HEADER_VIEW_TYPE, R.array.fnf_add_guest_duplicate_header_title, R.array.fnf_add_guest_duplicate_header_description);
        this.warningView = headerDescriptionViewType;
        HeaderDescriptionAdapter.HeaderDescriptionViewType headerDescriptionViewType2 = new HeaderDescriptionAdapter.HeaderDescriptionViewType(RecyclerViewConstants.DUPLICATED_GUEST_FIRST_SUB_HEADER_VIEW_TYPE, R.array.fnf_add_guest_duplicate_first_sub_header_title, 0, 4, null);
        this.newGuestHeader = headerDescriptionViewType2;
        HeaderDescriptionAdapter.HeaderDescriptionViewType headerDescriptionViewType3 = new HeaderDescriptionAdapter.HeaderDescriptionViewType(RecyclerViewConstants.DUPLICATED_GUEST_SECOND_SUB_HEADER_VIEW_TYPE, R.array.fnf_add_guest_duplicate_second_sub_header_title, 0, 4, null);
        this.existingGuestHeader = headerDescriptionViewType3;
        com.disney.wdpro.commons.adapter.d dVar = new com.disney.wdpro.commons.adapter.d(RecyclerViewConstants.VIEW_GENERIC_TYPE);
        this.emptyView = dVar;
        m1 m1Var = new m1(7);
        m1Var.k(headerDescriptionViewType.getViewType(), new HeaderDescriptionAdapter(context));
        m1Var.k(headerDescriptionViewType2.getViewType(), new HeaderDescriptionAdapter(context, R.layout.item_custom_header));
        m1Var.k(headerDescriptionViewType3.getViewType(), new HeaderDescriptionAdapter(context, R.layout.item_custom_header));
        m1Var.k(RecyclerViewConstants.DUPLICATED_FRIEND, new DuplicatedGuestCardAdapter(this));
        m1Var.k(RecyclerViewConstants.PERSON, new PersonAdapter(R.layout.item_friend_duplicated_list, this));
        m1Var.k(RecyclerViewConstants.MANAGE_FRIEND, new FriendAdapter(R.layout.item_friend_duplicated_list, this));
        m1Var.k(RecyclerViewConstants.FRIEND, new FriendAdapter(R.layout.item_friend_duplicated_list, this));
        m1Var.k(dVar.getViewType(), new GenericLayoutAdapter(R.layout.item_background_empty));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.DuplicatedGuestCardAdapter.DuplicatedGuestActions
    public void addNewGuest(@NotNull UIManagedFriendDuplicated managedFriendDuplicated) {
        Intrinsics.checkNotNullParameter(managedFriendDuplicated, "managedFriendDuplicated");
        if (this.isNewGuestCallInProgress) {
            return;
        }
        this.isNewGuestCallInProgress = true;
        showNewGuestProgressWheel(managedFriendDuplicated, true);
        this.duplicatedGuestActionsListener.addGuestAnyway();
    }

    public final void init(@Nullable UIManagedFriendDuplicated newGuest, @NotNull List<? extends UIPerson> existingGuests) {
        Intrinsics.checkNotNullParameter(existingGuests, "existingGuests");
        this.existingGuests = existingGuests;
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(this.warningView);
        addViewTypeOnceAndNotify(this.newGuestHeader);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(newGuest);
        addViewTypeOnceAndNotify(this.existingGuestHeader);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(existingGuests);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.emptyView);
        notifyItemInserted(((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    /* JADX INFO: renamed from: isNewGuestCallInProgress, reason: from getter */
    public final boolean getIsNewGuestCallInProgress() {
        return this.isNewGuestCallInProgress;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int positionInGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        if (CollectionsKt.contains(this.existingGuests, recyclerViewType)) {
            return CollectionsKt.indexOf(this.existingGuests, recyclerViewType) + 1;
        }
        return 0;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.DuplicatedGuestCardAdapter.DuplicatedGuestActions
    public void removeNewGuest(@NotNull UIManagedFriendDuplicated managedFriendDuplicated) {
        Intrinsics.checkNotNullParameter(managedFriendDuplicated, "managedFriendDuplicated");
        this.duplicatedGuestActionsListener.doNotAddGuest();
    }

    public final void setNewGuestCallInProgress(boolean z) {
        this.isNewGuestCallInProgress = z;
    }

    public final void showNewGuestProgressWheel(@NotNull UIManagedFriendDuplicated newGuest, boolean show) {
        Intrinsics.checkNotNullParameter(newGuest, "newGuest");
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(newGuest);
        if (iIndexOf != -1) {
            newGuest.setAddingGuestOnProgress(show);
            notifyItemChanged(iIndexOf);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int sizeGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        if (CollectionsKt.contains(this.existingGuests, recyclerViewType)) {
            return this.existingGuests.size();
        }
        return 0;
    }
}
