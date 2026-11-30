package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.UiAvatar;
import com.disney.wdpro.profile_ui.ui.views.CheckableLinearLayout;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003$%&B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0016\u0010\u001e\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#¨\u0006'"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$AvatarHolder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "onAvatarClickListener", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;", "onAvatarAccessibility", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;)V", "holder", "item", "", "checkSpinner", "(Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$AvatarHolder;Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)V", "", "isSelectedAvatar", "", "avatarName", "", "position", "Landroid/content/Context;", "context", "getAccessibilityDescription", "(ZLjava/lang/String;ILandroid/content/Context;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$AvatarHolder;", "onBindViewHolder", "enableAvatarSpinner", "setEnableAvatarSpinner", "(Z)V", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;", "Z", "AvatarHolder", "OnAvatarClickListener", "OnAvatarAccessibility", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectableAvatarDelegateAdapter implements com.disney.wdpro.commons.adapter.c<AvatarHolder, UiAvatar> {
    private boolean enableAvatarSpinner;

    @NotNull
    private final OnAvatarAccessibility onAvatarAccessibility;

    @NotNull
    private final OnAvatarClickListener onAvatarClickListener;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$AvatarHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View$OnClickListener;", "Landroid/view/ViewGroup;", "parentView", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter;Landroid/view/ViewGroup;)V", "", "avatarName", "imageAvatar", "contentDescriptionAccessibility", "", "onBind", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "showLoader", "()V", "stopLoader", "", "selectedAvatar", "selectAvatar", "(Z)V", "Landroid/view/View;", "view", "onClick", "(Landroid/view/View;)V", "Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;", "rootView", "Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;", "getRootView", "()Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;", "setRootView", "(Lcom/disney/wdpro/profile_ui/ui/views/CheckableLinearLayout;)V", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "name", "Landroid/widget/TextView;", "getName", "()Landroid/widget/TextView;", "setName", "(Landroid/widget/TextView;)V", "Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "loader", "Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "getLoader", "()Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "setLoader", "(Lcom/google/android/material/progressindicator/CircularProgressIndicator;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AvatarHolder extends RecyclerView.g0 implements View.OnClickListener {

        @NotNull
        private ImageView imageView;

        @NotNull
        private CircularProgressIndicator loader;

        @NotNull
        private TextView name;

        @NotNull
        private CheckableLinearLayout rootView;
        final /* synthetic */ SelectableAvatarDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AvatarHolder(@NotNull SelectableAvatarDelegateAdapter selectableAvatarDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.avatar_item, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parentView");
            this.this$0 = selectableAvatarDelegateAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.cll_avatar_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.rootView = (CheckableLinearLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.img_avatar_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.imageView = (ImageView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.txt_avatar_name_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.name = (TextView) viewFindViewById3;
            CircularProgressIndicator circularProgressIndicatorFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.img_avatar_spinner);
            Intrinsics.checkNotNullExpressionValue(circularProgressIndicatorFindViewById, "findViewById(...)");
            this.loader = circularProgressIndicatorFindViewById;
            ((RecyclerView.g0) this).itemView.setOnClickListener(this);
        }

        @NotNull
        public final ImageView getImageView() {
            return this.imageView;
        }

        @NotNull
        public final CircularProgressIndicator getLoader() {
            return this.loader;
        }

        @NotNull
        public final TextView getName() {
            return this.name;
        }

        @NotNull
        public final CheckableLinearLayout getRootView() {
            return this.rootView;
        }

        public final void onBind(@Nullable String avatarName, @Nullable String imageAvatar, @Nullable String contentDescriptionAccessibility) {
            this.name.setText(avatarName);
            this.rootView.setContentDescription(contentDescriptionAccessibility);
            Picasso.get().load(imageAvatar).transform(new com.disney.wdpro.support.widget.b()).placeholder(R.drawable.defaut_avatar_selector).into(this.imageView);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0.onAvatarClickListener.onAvatarClick(view, getAdapterPosition());
        }

        public final void selectAvatar(boolean selectedAvatar) {
            this.rootView.setChecked(selectedAvatar);
        }

        public final void setImageView(@NotNull ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "<set-?>");
            this.imageView = imageView;
        }

        public final void setLoader(@NotNull CircularProgressIndicator circularProgressIndicator) {
            Intrinsics.checkNotNullParameter(circularProgressIndicator, "<set-?>");
            this.loader = circularProgressIndicator;
        }

        public final void setName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.name = textView;
        }

        public final void setRootView(@NotNull CheckableLinearLayout checkableLinearLayout) {
            Intrinsics.checkNotNullParameter(checkableLinearLayout, "<set-?>");
            this.rootView = checkableLinearLayout;
        }

        public final void showLoader() {
            this.loader.setVisibility(0);
            this.loader.r();
        }

        public final void stopLoader() {
            if (this.loader.getVisibility() == 0) {
                this.loader.j();
                this.loader.setVisibility(8);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarAccessibility;", "", "uiAvatarsSize", "", "getUiAvatarsSize", "()I", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnAvatarAccessibility {
        int getUiAvatarsSize();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/SelectableAvatarDelegateAdapter$OnAvatarClickListener;", "", "onAvatarClick", "", "view", "Landroid/view/View;", "position", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnAvatarClickListener {
        void onAvatarClick(@NotNull View view, int position);
    }

    public SelectableAvatarDelegateAdapter(@NotNull OnAvatarClickListener onAvatarClickListener, @NotNull OnAvatarAccessibility onAvatarAccessibility) {
        Intrinsics.checkNotNullParameter(onAvatarClickListener, "onAvatarClickListener");
        Intrinsics.checkNotNullParameter(onAvatarAccessibility, "onAvatarAccessibility");
        this.onAvatarClickListener = onAvatarClickListener;
        this.onAvatarAccessibility = onAvatarAccessibility;
    }

    private final void checkSpinner(AvatarHolder holder, UiAvatar item) {
        if (item.getIsChecked() && this.enableAvatarSpinner) {
            holder.showLoader();
        } else {
            holder.stopLoader();
        }
    }

    private final String getAccessibilityDescription(boolean isSelectedAvatar, String avatarName, int position, Context context) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(avatarName);
        dVar.k(R.string.profile_accessibility_avatar_character_prefix);
        dVar.f(String.valueOf(position + 1));
        dVar.a(R.string.profile_accessibility_avatar_of_prefix);
        dVar.f(String.valueOf(this.onAvatarAccessibility.getUiAvatarsSize()));
        if (isSelectedAvatar) {
            dVar.k(R.string.profile_accessibility_avatar_selected_prefix);
        }
        dVar.k(R.string.profile_accessibility_avatar_button_prefix);
        dVar.a(R.string.profile_accessibility_avatar_text);
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setEnableAvatarSpinner(boolean enableAvatarSpinner) {
        this.enableAvatarSpinner = enableAvatarSpinner;
    }

    @NotNull
    public AvatarHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AvatarHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull AvatarHolder holder, @NotNull UiAvatar item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        String string = StringsKt.trim(item.getName()).toString();
        holder.selectAvatar(item.getIsChecked());
        checkSpinner(holder, item);
        String imageAvatar = item.getImageAvatar();
        boolean isChecked = item.getIsChecked();
        int adapterPosition = holder.getAdapterPosition();
        Context context = holder.getRootView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        holder.onBind(string, imageAvatar, getAccessibilityDescription(isChecked, string, adapterPosition, context));
    }
}
