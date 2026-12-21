package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.profile_ui.R$drawable;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.ui.views.CheckableLinearLayout;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.widget.CropCircleTransformation;
import com.pnikosis.materialishprogress.ProgressWheel;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SelectableAvatarDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001c\u001d\u001eB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001c\u0010\u0017\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u0014\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u001b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$AvatarHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "onAvatarClickListener", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "onAvatarAccessibility", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;", "(Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;)V", "enableAvatarSpinner", "", "checkSpinner", "", "holder", "item", "getAccessibilityDescription", "", "isSelectedAvatar", "avatarName", "position", "", "context", "Landroid/content/Context;", "onBindViewHolder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "setEnableAvatarSpinner", "AvatarHolder", "OnAvatarAccessibility", "OnAvatarClickListener", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SelectableAvatarDelegateAdapter implements DelegateAdapter<AvatarHolder, UiAvatar> {
    private boolean enableAvatarSpinner;
    private final OnAvatarAccessibility onAvatarAccessibility;
    private final OnAvatarClickListener onAvatarClickListener;

    /* JADX INFO: compiled from: SelectableAvatarDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;", "", "uiAvatarsSize", "", "getUiAvatarsSize", "()I", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnAvatarAccessibility {
        int getUiAvatarsSize();
    }

    /* JADX INFO: compiled from: SelectableAvatarDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "", "onAvatarClick", "", "view", "Landroid/view/View;", "position", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnAvatarClickListener {
        void onAvatarClick(View view, int position);
    }

    public SelectableAvatarDelegateAdapter(OnAvatarClickListener onAvatarClickListener, OnAvatarAccessibility onAvatarAccessibility) {
        Intrinsics.checkNotNullParameter(onAvatarClickListener, "onAvatarClickListener");
        Intrinsics.checkNotNullParameter(onAvatarAccessibility, "onAvatarAccessibility");
        this.onAvatarClickListener = onAvatarClickListener;
        this.onAvatarAccessibility = onAvatarAccessibility;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public AvatarHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AvatarHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(AvatarHolder holder, UiAvatar item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        String string = StringsKt.trim(item.getName()).toString();
        holder.selectAvatar(item.getIsChecked());
        checkSpinner(holder, item);
        String imageAvatar = item.getImageAvatar();
        boolean isChecked = item.getIsChecked();
        int adapterPosition = holder.getAdapterPosition();
        Context context = holder.getRootView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "holder.rootView.context");
        holder.onBind(string, imageAvatar, getAccessibilityDescription(isChecked, string, adapterPosition, context));
    }

    private final void checkSpinner(AvatarHolder holder, UiAvatar item) {
        if (item.getIsChecked() && this.enableAvatarSpinner) {
            holder.showLoader();
        } else {
            holder.stopLoader();
        }
    }

    public final void setEnableAvatarSpinner(boolean enableAvatarSpinner) {
        this.enableAvatarSpinner = enableAvatarSpinner;
    }

    private final String getAccessibilityDescription(boolean isSelectedAvatar, String avatarName, int position, Context context) {
        ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(context);
        contentDescriptionBuilder.append(avatarName);
        contentDescriptionBuilder.appendWithSeparator(R$string.profile_accessibility_avatar_character_prefix);
        contentDescriptionBuilder.append(String.valueOf(position + 1));
        contentDescriptionBuilder.append(R$string.profile_accessibility_avatar_of_prefix);
        contentDescriptionBuilder.append(String.valueOf(this.onAvatarAccessibility.getUiAvatarsSize()));
        if (isSelectedAvatar) {
            contentDescriptionBuilder.appendWithSeparator(R$string.profile_accessibility_avatar_selected_prefix);
        }
        contentDescriptionBuilder.appendWithSeparator(R$string.profile_accessibility_avatar_button_prefix);
        contentDescriptionBuilder.append(R$string.profile_accessibility_avatar_text);
        String string = contentDescriptionBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "ContentDescriptionBuilde…ar_text)\n    }.toString()");
        return string;
    }

    /* JADX INFO: compiled from: SelectableAvatarDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$AvatarHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter;Landroid/view/ViewGroup;)V", "", "avatarName", "imageAvatar", "contentDescriptionAccessibility", "", "onBind", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "showLoader", "()V", "stopLoader", "", "selectedAvatar", "selectAvatar", "(Z)V", "Landroid/view/View;", "view", "onClick", "(Landroid/view/View;)V", "Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;", "rootView", "Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;", "getRootView", "()Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;", "setRootView", "(Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;)V", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "name", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "setName", "(Landroid/widget/TextView;)V", "Lcom/pnikosis/materialishprogress/ProgressWheel;", "loader", "Lcom/pnikosis/materialishprogress/ProgressWheel;", "getLoader", "()Lcom/pnikosis/materialishprogress/ProgressWheel;", "setLoader", "(Lcom/pnikosis/materialishprogress/ProgressWheel;)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class AvatarHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private ImageView imageView;
        private ProgressWheel loader;
        private TextView name;
        private CheckableLinearLayout rootView;
        final /* synthetic */ SelectableAvatarDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvatarHolder(SelectableAvatarDelegateAdapter selectableAvatarDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.avatar_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parentView");
            this.this$0 = selectableAvatarDelegateAdapter;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.cll_avatar_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.cll_avatar_container)");
            this.rootView = (CheckableLinearLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.img_avatar_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.img_avatar_item)");
            this.imageView = (ImageView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.txt_avatar_name_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.txt_avatar_name_item)");
            this.name = (TextView) viewFindViewById3;
            ProgressWheel progressWheelFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.img_avatar_spinner);
            Intrinsics.checkNotNullExpressionValue(progressWheelFindViewById, "itemView.findViewById(R.id.img_avatar_spinner)");
            this.loader = progressWheelFindViewById;
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(this);
        }

        public final CheckableLinearLayout getRootView() {
            return this.rootView;
        }

        public final void onBind(String avatarName, String imageAvatar, String contentDescriptionAccessibility) {
            this.name.setText(avatarName);
            this.rootView.setContentDescription(contentDescriptionAccessibility);
            Picasso.get().load(imageAvatar).transform(new CropCircleTransformation()).placeholder(R$drawable.defaut_avatar_selector).into(this.imageView);
        }

        public final void showLoader() {
            this.loader.setVisibility(0);
            this.loader.spin();
        }

        public final void stopLoader() {
            if (this.loader.isSpinning() && this.loader.getVisibility() == 0) {
                this.loader.stopSpinning();
                this.loader.setVisibility(8);
            }
        }

        public final void selectAvatar(boolean selectedAvatar) {
            this.rootView.setChecked(selectedAvatar);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0.onAvatarClickListener.onAvatarClick(view, getAdapterPosition());
        }
    }
}
