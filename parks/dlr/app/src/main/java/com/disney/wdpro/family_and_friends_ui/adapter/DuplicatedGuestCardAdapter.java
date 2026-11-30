package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriendDuplicated;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0012\u0013B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestCardViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestActions;", "duplicatedGuestActions", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestCardViewHolder;", "holder", "Lcom/disney/wdpro/commons/adapter/g;", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestCardViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestActions;", "DuplicatedGuestActions", "DuplicatedGuestCardViewHolder", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DuplicatedGuestCardAdapter extends CardViewAdapter<DuplicatedGuestCardViewHolder> {

    @NotNull
    private final DuplicatedGuestActions duplicatedGuestActions;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestActions;", "", "addNewGuest", "", "managedFriendDuplicated", "Lcom/disney/wdpro/family_and_friends_ui/model/UIManagedFriendDuplicated;", "removeNewGuest", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DuplicatedGuestActions {
        void addNewGuest(@NotNull UIManagedFriendDuplicated managedFriendDuplicated);

        void removeNewGuest(@NotNull UIManagedFriendDuplicated managedFriendDuplicated);
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00100\u0001R\f\u0012\b\u0012\u00060\u0000R\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u000fR\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter$DuplicatedGuestCardViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter$CardViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter;", "viewGroup", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/DuplicatedGuestCardAdapter;Landroid/view/ViewGroup;)V", "cardView", "Landroid/widget/RelativeLayout;", "getCardView$family_and_friends_ui_release", "()Landroid/widget/RelativeLayout;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "handleFocusChange", "", "view", "Landroid/view/View;", "hasFocus", "", "handleItemClick", "viewId", "", "showProgress", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DuplicatedGuestCardViewHolder extends CardViewAdapter<DuplicatedGuestCardViewHolder>.CardViewHolder {

        @NotNull
        private final AccessibilityManager accessibilityManager;

        @NotNull
        private final RelativeLayout cardView;
        final /* synthetic */ DuplicatedGuestCardAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DuplicatedGuestCardViewHolder(@NotNull DuplicatedGuestCardAdapter duplicatedGuestCardAdapter, ViewGroup viewGroup) {
            super(duplicatedGuestCardAdapter, viewGroup);
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = duplicatedGuestCardAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.card_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardView = (RelativeLayout) viewFindViewById;
            Object systemService = ((RecyclerView.g0) this).itemView.getContext().getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            this.accessibilityManager = accessibilityManager;
            LinearLayout acceptButton = getAcceptButton();
            ((TextView) acceptButton.findViewById(R.id.fnf_text_button)).setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(acceptButton.getContext(), R.array.fnf_add_guest_duplicate_yes_btn_text, new String[0]));
            acceptButton.setContentDescription(new com.disney.wdpro.support.accessibility.d(acceptButton.getContext()).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(acceptButton.getContext(), R.array.fnf_add_guest_duplicate_yes_btn_text, new String[0])).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(acceptButton.getContext(), R.array.accessibility_button_suffix, new String[0])).toString());
            acceptButton.setFocusableInTouchMode(accessibilityManager.isEnabled());
            acceptButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DuplicatedGuestCardAdapter.DuplicatedGuestCardViewHolder.e(this.a, view);
                }
            });
            acceptButton.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.c
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    DuplicatedGuestCardAdapter.DuplicatedGuestCardViewHolder.d(this.a, view, z);
                }
            });
            LinearLayout declineButton = getDeclineButton();
            ((TextView) declineButton.findViewById(R.id.fnf_text_button)).setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(declineButton.getContext(), R.array.fnf_add_guest_duplicate_no_btn_text, new String[0]));
            declineButton.setContentDescription(new com.disney.wdpro.support.accessibility.d(declineButton.getContext()).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(declineButton.getContext(), R.array.fnf_add_guest_duplicate_no_btn_text, new String[0])).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(declineButton.getContext(), R.array.accessibility_button_suffix, new String[0])).toString());
            declineButton.setFocusableInTouchMode(accessibilityManager.isEnabled());
            declineButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DuplicatedGuestCardAdapter.DuplicatedGuestCardViewHolder.c(this.a, view);
                }
            });
            declineButton.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.e
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    DuplicatedGuestCardAdapter.DuplicatedGuestCardViewHolder.f(this.a, view, z);
                }
            });
        }

        public static void c(DuplicatedGuestCardViewHolder duplicatedGuestCardViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            duplicatedGuestCardViewHolder.handleItemClick(view.getId());
        }

        public static void d(DuplicatedGuestCardViewHolder duplicatedGuestCardViewHolder, View view, boolean z) {
            Intrinsics.checkNotNullParameter(view, "view");
            duplicatedGuestCardViewHolder.handleFocusChange(view, z);
        }

        public static void e(DuplicatedGuestCardViewHolder duplicatedGuestCardViewHolder, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            duplicatedGuestCardViewHolder.handleItemClick(view.getId());
        }

        public static void f(DuplicatedGuestCardViewHolder duplicatedGuestCardViewHolder, View view, boolean z) {
            Intrinsics.checkNotNullParameter(view, "view");
            duplicatedGuestCardViewHolder.handleFocusChange(view, z);
        }

        private final void handleFocusChange(View view, boolean hasFocus) {
            if (this.accessibilityManager.isEnabled() && hasFocus) {
                if (this.cardView.isAccessibilityFocused()) {
                    getAcceptButton().clearFocus();
                } else {
                    handleItemClick(view.getId());
                }
            }
        }

        private final void handleItemClick(int viewId) {
            if (viewId == getDeclineButton().getId()) {
                DuplicatedGuestActions duplicatedGuestActions = this.this$0.duplicatedGuestActions;
                com.disney.wdpro.commons.adapter.g item = getItem();
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriendDuplicated");
                duplicatedGuestActions.addNewGuest((UIManagedFriendDuplicated) item);
                return;
            }
            if (viewId == getAcceptButton().getId()) {
                DuplicatedGuestActions duplicatedGuestActions2 = this.this$0.duplicatedGuestActions;
                com.disney.wdpro.commons.adapter.g item2 = getItem();
                Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriendDuplicated");
                duplicatedGuestActions2.removeNewGuest((UIManagedFriendDuplicated) item2);
            }
        }

        @NotNull
        /* JADX INFO: renamed from: getCardView$family_and_friends_ui_release, reason: from getter */
        public final RelativeLayout getCardView() {
            return this.cardView;
        }

        public final void showProgress() {
            com.disney.wdpro.commons.adapter.g item = getItem();
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIManagedFriendDuplicated");
            boolean isAddingGuestOnProgress = ((UIManagedFriendDuplicated) item).getIsAddingGuestOnProgress();
            VistaRadialLoader vistaRadialLoader = getVistaRadialLoader();
            if (isAddingGuestOnProgress) {
                vistaRadialLoader.u();
            } else {
                vistaRadialLoader.stop();
            }
            getAcceptButton().setVisibility(isAddingGuestOnProgress ? 8 : 0);
            getDeclineButton().setVisibility(isAddingGuestOnProgress ? 8 : 0);
            getVistaRadialLoader().setVisibility(isAddingGuestOnProgress ? 0 : 8);
        }
    }

    public DuplicatedGuestCardAdapter(@NotNull DuplicatedGuestActions duplicatedGuestActions) {
        Intrinsics.checkNotNullParameter(duplicatedGuestActions, "duplicatedGuestActions");
        this.duplicatedGuestActions = duplicatedGuestActions;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.CardViewAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.CardViewAdapter
    @NotNull
    public DuplicatedGuestCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DuplicatedGuestCardViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.CardViewAdapter
    public void onBindViewHolder(@NotNull DuplicatedGuestCardViewHolder holder, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setItem(item);
        super.onBindViewHolder(holder, (com.disney.wdpro.commons.adapter.g) ((UIManagedFriendDuplicated) item).getManagedFriend());
        holder.showProgress();
    }
}
