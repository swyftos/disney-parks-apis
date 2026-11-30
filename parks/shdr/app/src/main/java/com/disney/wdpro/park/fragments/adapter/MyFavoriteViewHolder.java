package com.disney.wdpro.park.fragments.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.facilityui.adapters.FinderListViewHolder;
import com.disney.wdpro.park.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010$\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/park/fragments/adapter/MyFavoriteViewHolder;", "Lcom/disney/wdpro/facilityui/adapters/FinderListViewHolder;", "favoriteItemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "getFavoriteItemView", "()Landroid/view/View;", "setFavoriteItemView", "layoutDelete", "Landroid/widget/LinearLayout;", "getLayoutDelete", "()Landroid/widget/LinearLayout;", "setLayoutDelete", "(Landroid/widget/LinearLayout;)V", "layoutContent", "Landroid/widget/RelativeLayout;", "getLayoutContent", "()Landroid/widget/RelativeLayout;", "setLayoutContent", "(Landroid/widget/RelativeLayout;)V", "layoutMyFavoriteItem", "getLayoutMyFavoriteItem", "setLayoutMyFavoriteItem", "itemDeleteText", "Landroid/widget/TextView;", "getItemDeleteText", "()Landroid/widget/TextView;", "setItemDeleteText", "(Landroid/widget/TextView;)V", "layoutMyFavoriteItemExpire", "getLayoutMyFavoriteItemExpire", "setLayoutMyFavoriteItemExpire", "itemExpireTitleText", "getItemExpireTitleText", "setItemExpireTitleText", "itemExpireContentText", "getItemExpireContentText", "setItemExpireContentText", "itemExpireImageView", "Landroid/widget/ImageView;", "getItemExpireImageView", "()Landroid/widget/ImageView;", "setItemExpireImageView", "(Landroid/widget/ImageView;)V", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyFavoriteViewHolder extends FinderListViewHolder {
    private View favoriteItemView;
    private TextView itemDeleteText;
    private TextView itemExpireContentText;
    private ImageView itemExpireImageView;
    private TextView itemExpireTitleText;
    private RelativeLayout layoutContent;
    private LinearLayout layoutDelete;
    private LinearLayout layoutMyFavoriteItem;
    private LinearLayout layoutMyFavoriteItemExpire;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyFavoriteViewHolder(View favoriteItemView) {
        super(favoriteItemView);
        Intrinsics.checkNotNullParameter(favoriteItemView, "favoriteItemView");
        this.favoriteItemView = favoriteItemView;
        View viewFindViewById = favoriteItemView.findViewById(R.id.my_favorite_delete_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.layoutDelete = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = this.favoriteItemView.findViewById(R.id.my_favorite_content_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.layoutContent = (RelativeLayout) viewFindViewById2;
        View viewFindViewById3 = this.favoriteItemView.findViewById(R.id.my_favorite_item_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.layoutMyFavoriteItem = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = this.favoriteItemView.findViewById(R.id.my_favorite_item_delete_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.itemDeleteText = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.favoriteItemView.findViewById(R.id.my_favorite_expire_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.layoutMyFavoriteItemExpire = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = this.favoriteItemView.findViewById(R.id.expire_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.itemExpireTitleText = (TextView) viewFindViewById6;
        View viewFindViewById7 = this.favoriteItemView.findViewById(R.id.expire_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.itemExpireContentText = (TextView) viewFindViewById7;
        View viewFindViewById8 = this.favoriteItemView.findViewById(R.id.expire_imageview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.itemExpireImageView = (ImageView) viewFindViewById8;
    }

    public final View getFavoriteItemView() {
        return this.favoriteItemView;
    }

    public final TextView getItemDeleteText() {
        return this.itemDeleteText;
    }

    public final TextView getItemExpireContentText() {
        return this.itemExpireContentText;
    }

    public final ImageView getItemExpireImageView() {
        return this.itemExpireImageView;
    }

    public final TextView getItemExpireTitleText() {
        return this.itemExpireTitleText;
    }

    public final RelativeLayout getLayoutContent() {
        return this.layoutContent;
    }

    public final LinearLayout getLayoutDelete() {
        return this.layoutDelete;
    }

    public final LinearLayout getLayoutMyFavoriteItem() {
        return this.layoutMyFavoriteItem;
    }

    public final LinearLayout getLayoutMyFavoriteItemExpire() {
        return this.layoutMyFavoriteItemExpire;
    }

    public final void setFavoriteItemView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.favoriteItemView = view;
    }

    public final void setItemDeleteText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.itemDeleteText = textView;
    }

    public final void setItemExpireContentText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.itemExpireContentText = textView;
    }

    public final void setItemExpireImageView(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.itemExpireImageView = imageView;
    }

    public final void setItemExpireTitleText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.itemExpireTitleText = textView;
    }

    public final void setLayoutContent(RelativeLayout relativeLayout) {
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.layoutContent = relativeLayout;
    }

    public final void setLayoutDelete(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.layoutDelete = linearLayout;
    }

    public final void setLayoutMyFavoriteItem(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.layoutMyFavoriteItem = linearLayout;
    }

    public final void setLayoutMyFavoriteItemExpire(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.layoutMyFavoriteItemExpire = linearLayout;
    }
}
