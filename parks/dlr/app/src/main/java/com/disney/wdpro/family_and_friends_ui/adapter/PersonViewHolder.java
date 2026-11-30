package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "layoutResId", "", "<init>", "(Landroid/view/ViewGroup;I)V", "avatarImageView", "Landroid/widget/ImageView;", "getAvatarImageView", "()Landroid/widget/ImageView;", "fullNameTextView", "Landroid/widget/TextView;", "getFullNameTextView", "()Landroid/widget/TextView;", "ageTextView", "getAgeTextView", "descriptionTextView", "getDescriptionTextView", "playIconTextView", "getPlayIconTextView", "qrCodeTextView", "getQrCodeTextView", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PersonViewHolder extends FadeViewHolder {

    @NotNull
    private final TextView ageTextView;

    @NotNull
    private final ImageView avatarImageView;

    @NotNull
    private final TextView descriptionTextView;

    @NotNull
    private final TextView fullNameTextView;

    @Nullable
    private final TextView playIconTextView;

    @Nullable
    private final TextView qrCodeTextView;

    /* JADX WARN: Illegal instructions before constructor call */
    public PersonViewHolder(@NotNull ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        super(viewInflate);
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.image_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.avatarImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_fullname);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.fullNameTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_age);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ageTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.descriptionTextView = (TextView) viewFindViewById4;
        this.playIconTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.play_icon);
        this.qrCodeTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_qr_code);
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
    public final TextView getDescriptionTextView() {
        return this.descriptionTextView;
    }

    @NotNull
    public final TextView getFullNameTextView() {
        return this.fullNameTextView;
    }

    @Nullable
    public final TextView getPlayIconTextView() {
        return this.playIconTextView;
    }

    @Nullable
    public final TextView getQrCodeTextView() {
        return this.qrCodeTextView;
    }
}
