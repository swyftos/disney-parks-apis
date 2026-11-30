package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.CardViewAdapter.CardViewHolder;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.util.FriendUtils;
import com.disney.wdpro.family_and_friends_ui.util.StringExKt;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0012\b\u0000\u0010\u0002*\f0\u0001R\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u0010B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter$CardViewHolder;", "VH", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter$CardViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter$CardViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "CardViewHolder", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CardViewAdapter<VH extends CardViewAdapter<VH>.CardViewHolder> implements com.disney.wdpro.commons.adapter.c<VH, com.disney.wdpro.commons.adapter.g> {

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R*\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00188\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR*\u0010 \u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u001f8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010'\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020&8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010-\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020&8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R.\u00101\u001a\u0004\u0018\u0001002\b\u0010\u000e\u001a\u0004\u0018\u0001008\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter$CardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/CardViewAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/commons/adapter/g;", "item", "Lcom/disney/wdpro/commons/adapter/g;", "getItem", "()Lcom/disney/wdpro/commons/adapter/g;", "setItem", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Landroid/widget/LinearLayout;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "acceptButton", "Landroid/widget/LinearLayout;", "getAcceptButton", "()Landroid/widget/LinearLayout;", "setAcceptButton", "(Landroid/widget/LinearLayout;)V", "declineButton", "getDeclineButton", "setDeclineButton", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "vistaRadialLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "getVistaRadialLoader", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "setVistaRadialLoader", "(Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;)V", "Landroid/widget/ImageView;", "avatarImageView", "Landroid/widget/ImageView;", "getAvatarImageView", "()Landroid/widget/ImageView;", "setAvatarImageView", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "fullNameTextView", "Landroid/widget/TextView;", "getFullNameTextView", "()Landroid/widget/TextView;", "setFullNameTextView", "(Landroid/widget/TextView;)V", "ageTextView", "getAgeTextView", "setAgeTextView", "Landroid/view/View$OnClickListener;", "clickListener", "Landroid/view/View$OnClickListener;", "getClickListener", "()Landroid/view/View$OnClickListener;", "setClickListener", "(Landroid/view/View$OnClickListener;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public class CardViewHolder extends RecyclerView.g0 {

        @NotNull
        private LinearLayout acceptButton;

        @NotNull
        private TextView ageTextView;

        @NotNull
        private ImageView avatarImageView;

        @Nullable
        private View.OnClickListener clickListener;

        @NotNull
        private LinearLayout declineButton;

        @NotNull
        private TextView fullNameTextView;

        @Nullable
        private com.disney.wdpro.commons.adapter.g item;
        final /* synthetic */ CardViewAdapter<VH> this$0;

        @NotNull
        private VistaRadialLoader vistaRadialLoader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CardViewHolder(@NotNull CardViewAdapter cardViewAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.received_invitation_card_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = cardViewAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.btn_accept_invitation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.acceptButton = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.btn_decline_invitation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.declineButton = (LinearLayout) viewFindViewById2;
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
        }

        @NotNull
        public final LinearLayout getAcceptButton() {
            return this.acceptButton;
        }

        @NotNull
        public final TextView getAgeTextView() {
            return this.ageTextView;
        }

        @NotNull
        public final ImageView getAvatarImageView() {
            return this.avatarImageView;
        }

        @Nullable
        public final View.OnClickListener getClickListener() {
            return this.clickListener;
        }

        @NotNull
        public final LinearLayout getDeclineButton() {
            return this.declineButton;
        }

        @NotNull
        public final TextView getFullNameTextView() {
            return this.fullNameTextView;
        }

        @Nullable
        public final com.disney.wdpro.commons.adapter.g getItem() {
            return this.item;
        }

        @NotNull
        public final VistaRadialLoader getVistaRadialLoader() {
            return this.vistaRadialLoader;
        }

        protected final void setAcceptButton(@NotNull LinearLayout linearLayout) {
            Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
            this.acceptButton = linearLayout;
        }

        protected final void setAgeTextView(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.ageTextView = textView;
        }

        protected final void setAvatarImageView(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.avatarImageView = imageView;
        }

        protected final void setClickListener(@Nullable View.OnClickListener onClickListener) {
            this.clickListener = onClickListener;
        }

        protected final void setDeclineButton(@NotNull LinearLayout linearLayout) {
            Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
            this.declineButton = linearLayout;
        }

        protected final void setFullNameTextView(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.fullNameTextView = textView;
        }

        public final void setItem(@Nullable com.disney.wdpro.commons.adapter.g gVar) {
            this.item = gVar;
        }

        protected final void setVistaRadialLoader(@NotNull VistaRadialLoader vistaRadialLoader) {
            Intrinsics.checkNotNullParameter(vistaRadialLoader, "<set-?>");
            this.vistaRadialLoader = vistaRadialLoader;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // 
    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new CardViewHolder(this, parent);
    }

    @Override // 
    public void onBindViewHolder(@NotNull VH holder, @NotNull com.disney.wdpro.commons.adapter.g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        UIFriend uIFriend = (UIFriend) item;
        holder.getFullNameTextView().setText(uIFriend.getFullName());
        TextView ageTextView = holder.getAgeTextView();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ageTextView.setText(FriendUtils.getAgeText(context, uIFriend.getAge()));
        StringExKt.loadInto(uIFriend.getAvatarURL(), holder.getAvatarImageView(), R.drawable.default_avatar);
        holder.getAcceptButton().setContentDescription(new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext()).a(R.string.fnf_add_guest_duplicate_no_btn_text).f(uIFriend.getFirstName()).f(String.valueOf(uIFriend.getAge())).a(R.string.fnf_accessibility_plus_sign).k(R.string.accessibility_button_suffix).toString());
        holder.getDeclineButton().setContentDescription(new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext()).a(R.string.fnf_add_guest_duplicate_yes_btn_text).f(uIFriend.getFullName()).f(String.valueOf(uIFriend.getAge())).a(R.string.fnf_accessibility_plus_sign).k(R.string.accessibility_button_suffix).toString());
    }
}
