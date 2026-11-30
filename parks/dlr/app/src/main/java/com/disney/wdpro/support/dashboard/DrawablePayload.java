package com.disney.wdpro.support.dashboard;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "", "<init>", "()V", "", "allDrawablesLoaded", "()Z", "", "resetFields", "Landroid/graphics/Bitmap;", "firstFrame", "Landroid/graphics/Bitmap;", "getFirstFrame", "()Landroid/graphics/Bitmap;", "setFirstFrame", "(Landroid/graphics/Bitmap;)V", "Lkh/c;", "gifDrawable", "Lkh/c;", "getGifDrawable", "()Lkh/c;", "setGifDrawable", "(Lkh/c;)V", "Landroid/graphics/drawable/Drawable;", "staticImageDrawable", "Landroid/graphics/drawable/Drawable;", "getStaticImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setStaticImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "hasGif", "Z", "getHasGif", "setHasGif", "(Z)V", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHybridImageTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridImageTarget.kt\ncom/disney/wdpro/support/dashboard/DrawablePayload\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1740#2,3:141\n*S KotlinDebug\n*F\n+ 1 HybridImageTarget.kt\ncom/disney/wdpro/support/dashboard/DrawablePayload\n*L\n117#1:141,3\n*E\n"})
public final class DrawablePayload {

    @Nullable
    private Bitmap firstFrame;

    @Nullable
    private kh.c gifDrawable;
    private boolean hasGif;

    @Nullable
    private Drawable staticImageDrawable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/dashboard/DrawablePayload$Companion;", "", "<init>", "()V", "from", "Lcom/disney/wdpro/support/dashboard/DrawablePayload;", "imageView", "Landroid/widget/ImageView;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final DrawablePayload from(@Nullable ImageView imageView) {
            Object tag = imageView != null ? imageView.getTag() : null;
            if (tag instanceof DrawablePayload) {
                return (DrawablePayload) tag;
            }
            return null;
        }

        private Companion() {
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

    @Nullable
    public final Bitmap getFirstFrame() {
        return this.firstFrame;
    }

    @Nullable
    public final kh.c getGifDrawable() {
        return this.gifDrawable;
    }

    public final boolean getHasGif() {
        return this.hasGif;
    }

    @Nullable
    public final Drawable getStaticImageDrawable() {
        return this.staticImageDrawable;
    }

    public final void resetFields() {
        this.firstFrame = null;
        this.gifDrawable = null;
        this.staticImageDrawable = null;
        this.hasGif = false;
    }

    public final void setFirstFrame(@Nullable Bitmap bitmap) {
        this.firstFrame = bitmap;
    }

    public final void setGifDrawable(@Nullable kh.c cVar) {
        this.gifDrawable = cVar;
    }

    public final void setHasGif(boolean z) {
        this.hasGif = z;
    }

    public final void setStaticImageDrawable(@Nullable Drawable drawable) {
        this.staticImageDrawable = drawable;
    }
}
