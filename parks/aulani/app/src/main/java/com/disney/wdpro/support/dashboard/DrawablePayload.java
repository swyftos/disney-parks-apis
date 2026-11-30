package com.disney.wdpro.support.dashboard;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HybridImageTarget.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "", "()V", "firstFrame", "Landroid/graphics/Bitmap;", "getFirstFrame", "()Landroid/graphics/Bitmap;", "setFirstFrame", "(Landroid/graphics/Bitmap;)V", "gifDrawable", "Lcom/bumptech/glide/load/resource/gif/GifDrawable;", "getGifDrawable", "()Lcom/bumptech/glide/load/resource/gif/GifDrawable;", "setGifDrawable", "(Lcom/bumptech/glide/load/resource/gif/GifDrawable;)V", "hasGif", "", "getHasGif", "()Z", "setHasGif", "(Z)V", "staticImageDrawable", "Landroid/graphics/drawable/Drawable;", "getStaticImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setStaticImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "allDrawablesLoaded", "resetFields", "", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DrawablePayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Bitmap firstFrame;
    private GifDrawable gifDrawable;
    private boolean hasGif;
    private Drawable staticImageDrawable;

    public final Bitmap getFirstFrame() {
        return this.firstFrame;
    }

    public final void setFirstFrame(Bitmap bitmap) {
        this.firstFrame = bitmap;
    }

    public final GifDrawable getGifDrawable() {
        return this.gifDrawable;
    }

    public final void setGifDrawable(GifDrawable gifDrawable) {
        this.gifDrawable = gifDrawable;
    }

    public final Drawable getStaticImageDrawable() {
        return this.staticImageDrawable;
    }

    public final void setStaticImageDrawable(Drawable drawable) {
        this.staticImageDrawable = drawable;
    }

    public final boolean getHasGif() {
        return this.hasGif;
    }

    public final void setHasGif(boolean z) {
        this.hasGif = z;
    }

    /* JADX INFO: compiled from: HybridImageTarget.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/dashboard/DrawablePayload$Companion;", "", "()V", "from", "Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "imageView", "Landroid/widget/ImageView;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DrawablePayload from(ImageView imageView) {
            Object tag = imageView != null ? imageView.getTag() : null;
            if (tag instanceof DrawablePayload) {
                return (DrawablePayload) tag;
            }
            return null;
        }
    }

    public final boolean allDrawablesLoaded() {
        List listListOf = CollectionsKt.listOf(new Object[]{this.firstFrame, this.gifDrawable});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return true;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    public final void resetFields() {
        this.firstFrame = null;
        this.gifDrawable = null;
        this.staticImageDrawable = null;
        this.hasGif = false;
    }
}
