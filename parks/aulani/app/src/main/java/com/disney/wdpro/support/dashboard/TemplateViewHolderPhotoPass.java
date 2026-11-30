package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.support.util.ImageUtils;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Transformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardAdapter.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016J;\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0002\u0010\u0019R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderPhotoPass;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "Lcom/disney/wdpro/support/dashboard/PhotoPassCardItem;", "itemView", "Landroid/view/View;", "actionHandler", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "photopassCropper", "Lcom/squareup/picasso/Transformation;", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;Lcom/squareup/picasso/Transformation;)V", "bind", "", "cardViewItem", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "loadImage", "context", "Landroid/content/Context;", "imageUrl", "", "imgvw", "Landroid/widget/ImageView;", "placeholder", "", "peptasiaDrawable", "Landroid/graphics/drawable/Drawable;", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TemplateViewHolderPhotoPass extends TemplateViewHolderShowcase<PhotoPassCardItem> {
    private static boolean shouldAnimateBadge = true;
    private final Transformation photopassCropper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderPhotoPass(View view, ActionHandler actionHandler, Transformation transformation) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.photopassCropper = transformation;
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(CardViewItem<PhotoPassCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        PhotoPassBadgeItem badge = ((PhotoPassCardItem) cardViewItem.getCardItem()).getBadge();
        if (badge != null) {
            setBadgeText(badge.getMessageCount(), badge.getMessageTitle(), shouldAnimateBadge);
            shouldAnimateBadge = false;
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void loadImage(Context context, String imageUrl, ImageView imgvw, Integer placeholder, Drawable peptasiaDrawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        if (this.photopassCropper != null) {
            RequestCreator requestCreatorTransform = Picasso.get().load(imageUrl).transform(this.photopassCropper);
            if (placeholder != null) {
                requestCreatorTransform.placeholder(placeholder.intValue());
            }
            requestCreatorTransform.resize(context.getResources().getDisplayMetrics().widthPixels, 0).onlyScaleDown().into(imgvw);
            return;
        }
        ImageUtils.loadImage$default(context, imageUrl, imgvw, placeholder, peptasiaDrawable, false, (Bitmap) null, 96, (Object) null);
    }
}
