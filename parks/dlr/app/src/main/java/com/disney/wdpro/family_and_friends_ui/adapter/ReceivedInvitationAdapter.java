package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIReceivedInvitation;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeViewHolder;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.StringExKt;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001b\u001cB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationActions;", "receivedInvitationActions", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationActions;)V", "Landroid/view/View;", "view", "", "isAcceptButton", "", "fullName", "secondaryText", "", "setContentDescription", "(Landroid/view/View;ZLjava/lang/String;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationViewHolder;", "viewHolder", "receivedInvitationItem", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationViewHolder;Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;)V", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationActions;", "ReceivedInvitationActions", "ReceivedInvitationViewHolder", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReceivedInvitationAdapter implements com.disney.wdpro.commons.adapter.c<ReceivedInvitationViewHolder, UIReceivedInvitation> {

    @NotNull
    private final ReceivedInvitationActions receivedInvitationActions;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationActions;", "Lcom/disney/wdpro/family_and_friends_ui/util/AccessibilityUtils$AccessibilityPositionAwareProvider;", "acceptInvitation", "", "invitation", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "declineInvitation", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ReceivedInvitationActions extends AccessibilityUtils.AccessibilityPositionAwareProvider {
        void acceptInvitation(@NotNull UIReceivedInvitation invitation);

        void declineInvitation(@NotNull UIReceivedInvitation invitation);
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\r\u0010)\u001a\u00020'H\u0000¢\u0006\u0002\b*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010&\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "receivedInvitationActions", "Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationActions;", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter;Landroid/view/ViewGroup;Lcom/disney/wdpro/family_and_friends_ui/adapter/ReceivedInvitationAdapter$ReceivedInvitationActions;)V", "acceptInvitation", "Landroid/widget/LinearLayout;", "getAcceptInvitation", "()Landroid/widget/LinearLayout;", "declineInvitation", "getDeclineInvitation", "vistaRadialLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "avatarImageView", "Landroid/widget/ImageView;", "getAvatarImageView", "()Landroid/widget/ImageView;", "fullNameTextView", "Landroid/widget/TextView;", "getFullNameTextView", "()Landroid/widget/TextView;", "ageTextView", "getAgeTextView", "managedByTextView", "getManagedByTextView", "receivedInvitationItem", "Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "getReceivedInvitationItem", "()Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;", "setReceivedInvitationItem", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIReceivedInvitation;)V", "performInvitationAction", "", "view", "Landroid/view/View;", "isAccessibilityEnabled", "", "()Z", "showProgress", "showProgress$family_and_friends_ui_release", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ReceivedInvitationViewHolder extends FadeViewHolder {

        @NotNull
        private final LinearLayout acceptInvitation;

        @NotNull
        private final TextView ageTextView;

        @NotNull
        private final ImageView avatarImageView;

        @NotNull
        private final LinearLayout declineInvitation;

        @NotNull
        private final TextView fullNameTextView;

        @NotNull
        private final TextView managedByTextView;

        @NotNull
        private final ReceivedInvitationActions receivedInvitationActions;
        public UIReceivedInvitation receivedInvitationItem;
        final /* synthetic */ ReceivedInvitationAdapter this$0;

        @NotNull
        private final VistaRadialLoader vistaRadialLoader;

        /* JADX WARN: Illegal instructions before constructor call */
        public ReceivedInvitationViewHolder(@NotNull ReceivedInvitationAdapter receivedInvitationAdapter, @NotNull ViewGroup viewGroup, ReceivedInvitationActions receivedInvitationActions) {
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            Intrinsics.checkNotNullParameter(receivedInvitationActions, "receivedInvitationActions");
            this.this$0 = receivedInvitationAdapter;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.received_invitation_card_item, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            super(viewInflate);
            this.receivedInvitationActions = receivedInvitationActions;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.btn_accept_invitation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            final LinearLayout linearLayout = (LinearLayout) viewFindViewById;
            this.acceptInvitation = linearLayout;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.btn_decline_invitation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            final LinearLayout linearLayout2 = (LinearLayout) viewFindViewById2;
            this.declineInvitation = linearLayout2;
            VistaRadialLoader vistaRadialLoaderFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.progress_received_invitation);
            Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
            this.vistaRadialLoader = vistaRadialLoaderFindViewById;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.image_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.avatarImageView = (ImageView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_fullname);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.fullNameTextView = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_age);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.ageTextView = (TextView) viewFindViewById5;
            View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.managed_by);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.managedByTextView = (TextView) viewFindViewById6;
            ((TextView) linearLayout.findViewById(R.id.fnf_text_button)).setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) this).itemView.getContext(), R.array.fnf_received_invitation_accept_button_text, new String[0]));
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReceivedInvitationAdapter.ReceivedInvitationViewHolder.e(this.a, linearLayout, view);
                }
            });
            ((TextView) linearLayout2.findViewById(R.id.fnf_text_button)).setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) this).itemView.getContext(), R.array.fnf_received_invitation_decline_button_text, new String[0]));
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReceivedInvitationAdapter.ReceivedInvitationViewHolder.d(this.a, linearLayout2, view);
                }
            });
        }

        public static void d(ReceivedInvitationViewHolder receivedInvitationViewHolder, LinearLayout linearLayout, View view) {
            receivedInvitationViewHolder.performInvitationAction(linearLayout);
        }

        public static void e(ReceivedInvitationViewHolder receivedInvitationViewHolder, LinearLayout linearLayout, View view) {
            receivedInvitationViewHolder.performInvitationAction(linearLayout);
        }

        private final boolean isAccessibilityEnabled() {
            Object systemService = ((RecyclerView.g0) this).itemView.getContext().getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            return ((AccessibilityManager) systemService).isEnabled();
        }

        private final void performInvitationAction(View view) {
            if (isAccessibilityEnabled() && this.acceptInvitation.isAccessibilityFocused() && Intrinsics.areEqual(view, this.acceptInvitation)) {
                this.receivedInvitationActions.acceptInvitation(getReceivedInvitationItem());
            } else if (Intrinsics.areEqual(view, this.acceptInvitation)) {
                this.receivedInvitationActions.acceptInvitation(getReceivedInvitationItem());
            } else if (Intrinsics.areEqual(view, this.declineInvitation)) {
                this.receivedInvitationActions.declineInvitation(getReceivedInvitationItem());
            }
        }

        @NotNull
        public final LinearLayout getAcceptInvitation() {
            return this.acceptInvitation;
        }

        @NotNull
        public final TextView getAgeTextView() {
            return this.ageTextView;
        }

        @NotNull
        public final ImageView getAvatarImageView() {
            return this.avatarImageView;
        }

        @NotNull
        public final LinearLayout getDeclineInvitation() {
            return this.declineInvitation;
        }

        @NotNull
        public final TextView getFullNameTextView() {
            return this.fullNameTextView;
        }

        @NotNull
        public final TextView getManagedByTextView() {
            return this.managedByTextView;
        }

        @NotNull
        public final UIReceivedInvitation getReceivedInvitationItem() {
            UIReceivedInvitation uIReceivedInvitation = this.receivedInvitationItem;
            if (uIReceivedInvitation != null) {
                return uIReceivedInvitation;
            }
            Intrinsics.throwUninitializedPropertyAccessException("receivedInvitationItem");
            return null;
        }

        public final void setReceivedInvitationItem(@NotNull UIReceivedInvitation uIReceivedInvitation) {
            Intrinsics.checkNotNullParameter(uIReceivedInvitation, "<set-?>");
            this.receivedInvitationItem = uIReceivedInvitation;
        }

        public final boolean showProgress$family_and_friends_ui_release() {
            boolean isOnProgress = getReceivedInvitationItem().getIsOnProgress();
            this.acceptInvitation.setVisibility(isOnProgress ? 8 : 0);
            this.declineInvitation.setVisibility(isOnProgress ? 8 : 0);
            this.vistaRadialLoader.setVisibility(isOnProgress ? 0 : 8);
            return isOnProgress;
        }
    }

    public ReceivedInvitationAdapter(@NotNull ReceivedInvitationActions receivedInvitationActions) {
        Intrinsics.checkNotNullParameter(receivedInvitationActions, "receivedInvitationActions");
        this.receivedInvitationActions = receivedInvitationActions;
    }

    private final void setContentDescription(View view, boolean isAcceptButton, String fullName, String secondaryText) {
        view.setContentDescription(new com.disney.wdpro.support.accessibility.d(view.getContext()).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(view.getContext(), isAcceptButton ? R.array.fnf_received_invitation_accept_button_text : R.array.fnf_received_invitation_decline_button_text, new String[0])).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(view.getContext(), R.array.fnf_invitation_append_text, new String[0])).f(fullName).f(secondaryText).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(view.getContext(), R.array.accessibility_button_suffix, new String[0])).toString());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ReceivedInvitationViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ReceivedInvitationViewHolder(this, parent, this.receivedInvitationActions);
    }

    public void onBindViewHolder(@NotNull ReceivedInvitationViewHolder viewHolder, @NotNull UIReceivedInvitation receivedInvitationItem) {
        String string;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(receivedInvitationItem, "receivedInvitationItem");
        viewHolder.setReceivedInvitationItem(receivedInvitationItem);
        UIPerson managedFriend = receivedInvitationItem.getManagedFriend();
        if (managedFriend == null) {
            managedFriend = receivedInvitationItem.getRegisterFriend();
        }
        viewHolder.getFullNameTextView().setText(managedFriend.getFullName());
        StringExKt.loadInto(managedFriend.getAvatarURL(), viewHolder.getAvatarImageView(), R.drawable.default_avatar);
        if (managedFriend instanceof UIRegisterFriend) {
            viewHolder.getAgeTextView().setVisibility(0);
            TextView ageTextView = viewHolder.getAgeTextView();
            Context context = ((RecyclerView.g0) viewHolder).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ageTextView.setText(FriendUtils.getAgeText(context, ((UIRegisterFriend) managedFriend).getAge()));
            viewHolder.getManagedByTextView().setVisibility(8);
            string = viewHolder.getAgeTextView().getText().toString();
        } else {
            viewHolder.getAgeTextView().setVisibility(8);
            viewHolder.getManagedByTextView().setVisibility(0);
            viewHolder.getManagedByTextView().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) viewHolder).itemView.getContext(), R.array.fnf_friend_item_profile_managed_by, receivedInvitationItem.getRegisterFriend().getFullName()));
            string = viewHolder.getManagedByTextView().getText().toString();
        }
        viewHolder.changeFade(!viewHolder.showProgress$family_and_friends_ui_release() && receivedInvitationItem.getFade());
        View view = ((RecyclerView.g0) viewHolder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        AccessibilityUtils.preAnnouncePositionInSection(view, this.receivedInvitationActions, receivedInvitationItem, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) viewHolder).itemView.getContext(), R.array.fnf_invitation_append_text, new String[0]));
        setContentDescription(viewHolder.getAcceptInvitation(), true, managedFriend.getFullName(), string);
        setContentDescription(viewHolder.getDeclineInvitation(), false, managedFriend.getFullName(), string);
    }
}
