package com.disney.wdpro.family_and_friends_ui.adapter;

import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.base.FadeBaseRecyclerViewAdapter;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/QRAddGuestAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/base/FadeBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;", "validationListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;", "friendProvider", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedGuestOnValidationListener;Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$FriendProvider;)V", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "", "positionInGroup", "(Lcom/disney/wdpro/commons/adapter/g;)I", "sizeGroup", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "uiManagedFriend", "", "showCreateManagedGuestForm", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;)V", "setUiManagedFriendForm", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "loaderMessage", "showAddingGuestLoader", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)V", "hideAddingGuestLoader", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "expandableCopyViewType", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ExpandableNorgieAdapter$ExpandableNorgieViewType;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewType;", "addingGuestLoader", "Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter;", "managedGuestFormAdapter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedFriendToCreateViewType;", "createManagedFriendViewType", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ManagedGuestFormAdapter$ManagedFriendToCreateViewType;", "getManagedFriendToCreate", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriend;", "managedFriendToCreate", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QRAddGuestAdapter extends FadeBaseRecyclerViewAdapter implements AccessibilityUtils.AccessibilityPositionAwareProvider {

    @NotNull
    private final LoadingAdapter.LoadingViewType addingGuestLoader;

    @NotNull
    private final ManagedGuestFormAdapter.ManagedFriendToCreateViewType createManagedFriendViewType;

    @NotNull
    private final ExpandableNorgieAdapter.ExpandableNorgieViewType expandableCopyViewType;

    @NotNull
    private final ManagedGuestFormAdapter managedGuestFormAdapter;

    public QRAddGuestAdapter(@Nullable ManagedGuestFormAdapter.ManagedGuestOnValidationListener managedGuestOnValidationListener, @Nullable ManagedGuestFormAdapter.FriendProvider friendProvider) {
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(RecyclerViewConstants.ADD_FRIEND_LOADER_VIEW_TYPE, "", null, null, 12, null);
        this.addingGuestLoader = loadingViewType;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(loadingViewType.getViewType(), new LoadingAdapter(R.layout.item_add_friend_loader));
        ExpandableNorgieAdapter.ExpandableNorgieViewType expandableNorgieViewType = new ExpandableNorgieAdapter.ExpandableNorgieViewType(RecyclerViewConstants.EXPANDABLE_LEGAL_COPY);
        this.expandableCopyViewType = expandableNorgieViewType;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(expandableNorgieViewType.getViewType(), new ExpandableNorgieAdapter(R.layout.item_expandable_copy, null, 2, null));
        ManagedGuestFormAdapter managedGuestFormAdapter = new ManagedGuestFormAdapter(managedGuestOnValidationListener, friendProvider, ManagedGuestFormAdapter.ManagedGuestFormType.CHILD_ONLY);
        this.managedGuestFormAdapter = managedGuestFormAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.ADD_MANAGED_GUEST_VIEW_TYPE, managedGuestFormAdapter);
        this.createManagedFriendViewType = new ManagedGuestFormAdapter.ManagedFriendToCreateViewType(null);
    }

    @NotNull
    public final UIManagedFriend getManagedFriendToCreate() {
        return this.managedGuestFormAdapter.getManagedGuestForm().getUIManagedFriendFromForm(null, null);
    }

    public final void hideAddingGuestLoader() {
        if (((com.disney.wdpro.commons.adapter.e) this).items.contains(this.addingGuestLoader)) {
            int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.addingGuestLoader);
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(this.addingGuestLoader);
            notifyItemRemoved(iIndexOf);
            changeFadeOutAllExcept(false, this.addingGuestLoader);
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int positionInGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        return ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(recyclerViewType);
    }

    public final void setUiManagedFriendForm() {
        this.createManagedFriendViewType.setUiManagedFriend(getManagedFriendToCreate());
    }

    public final void showAddingGuestLoader(@NotNull RecyclerView recyclerView, @Nullable String loaderMessage) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        setUiManagedFriendForm();
        this.addingGuestLoader.setLoadingText(loaderMessage);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.addingGuestLoader);
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(this.addingGuestLoader);
        notifyItemInserted(iIndexOf);
        recyclerView.smoothScrollToPosition(iIndexOf);
        changeFadeOutAllExcept(true, this.addingGuestLoader);
    }

    public final void showCreateManagedGuestForm(@NotNull UIManagedFriend uiManagedFriend) {
        Intrinsics.checkNotNullParameter(uiManagedFriend, "uiManagedFriend");
        this.createManagedFriendViewType.setUiManagedFriend(uiManagedFriend);
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.expandableCopyViewType);
        ((com.disney.wdpro.commons.adapter.e) this).items.add(this.createManagedFriendViewType);
        notifyItemRangeChanged(0, ((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils.AccessibilityPositionAwareProvider
    public int sizeGroup(@NotNull com.disney.wdpro.commons.adapter.g recyclerViewType) {
        Intrinsics.checkNotNullParameter(recyclerViewType, "recyclerViewType");
        return ((com.disney.wdpro.commons.adapter.e) this).items.size();
    }
}
