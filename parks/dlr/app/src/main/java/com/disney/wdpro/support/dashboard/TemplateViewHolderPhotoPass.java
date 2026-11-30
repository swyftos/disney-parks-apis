package com.disney.wdpro.support.dashboard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.disney.wdpro.facility.flex.r;
import com.squareup.picasso.c0;
import com.squareup.picasso.j0;
import com.squareup.picasso.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/support/dashboard/TemplateViewHolderPhotoPass;", "Lcom/disney/wdpro/support/dashboard/TemplateViewHolderShowcase;", "Lcom/disney/wdpro/support/dashboard/PhotoPassCardItem;", "Landroid/view/View;", "itemView", "Lcom/disney/wdpro/support/dashboard/ActionHandler;", "actionHandler", "Lcom/squareup/picasso/j0;", "photopassCropper", "<init>", "(Landroid/view/View;Lcom/disney/wdpro/support/dashboard/ActionHandler;Lcom/squareup/picasso/j0;)V", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "cardViewItem", "", "bind", "(Lcom/disney/wdpro/support/dashboard/CardViewItem;)V", "Landroid/content/Context;", "context", "", "imageUrl", "Landroid/widget/ImageView;", "imgvw", "", "placeholder", "Landroid/graphics/drawable/Drawable;", "peptasiaDrawable", "loadImage", "(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;)V", "Lcom/squareup/picasso/j0;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAdapter.kt\ncom/disney/wdpro/support/dashboard/TemplateViewHolderPhotoPass\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2120:1\n1#2:2121\n*E\n"})
public final class TemplateViewHolderPhotoPass extends TemplateViewHolderShowcase<PhotoPassCardItem> {

    @Nullable
    private final j0 photopassCropper;
    public static final int $stable = 8;
    private static boolean shouldAnimateBadge = true;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateViewHolderPhotoPass(@NotNull View view, @NotNull ActionHandler actionHandler, @Nullable j0 j0Var) {
        super(view, actionHandler);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.photopassCropper = j0Var;
    }

    @Override // com.disney.wdpro.support.dashboard.TemplateViewHolderShowcase, com.disney.wdpro.support.dashboard.ViewHolder
    public void bind(@NotNull CardViewItem<PhotoPassCardItem> cardViewItem) {
        Intrinsics.checkNotNullParameter(cardViewItem, "cardViewItem");
        super.bind(cardViewItem);
        PhotoPassBadgeItem badge = ((PhotoPassCardItem) cardViewItem.getCardItem()).getBadge();
        if (badge != null) {
            setBadgeText(badge.getMessageCount(), badge.getMessageTitle(), shouldAnimateBadge);
            shouldAnimateBadge = false;
        }
    }

    @Override // com.disney.wdpro.support.dashboard.ViewHolder
    public void loadImage(@NotNull Context context, @NotNull String imageUrl, @NotNull ImageView imgvw, @Nullable Integer placeholder, @Nullable Drawable peptasiaDrawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(imgvw, "imgvw");
        if (this.photopassCropper == null) {
            r.k(context, imageUrl, imgvw, placeholder, peptasiaDrawable, false, null, 96, null);
            return;
        }
        c0 c0VarU = v.h().l(imageUrl).u(this.photopassCropper);
        if (placeholder != null) {
            c0VarU.q(placeholder.intValue());
        }
        c0VarU.s(context.getResources().getDisplayMetrics().widthPixels, 0).p().j(imgvw);
    }
}
