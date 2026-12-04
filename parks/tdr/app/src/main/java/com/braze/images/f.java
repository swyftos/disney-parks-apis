package com.braze.images;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.braze.enums.BrazeViewBounds;
import com.braze.support.BrazeImageUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrazeViewBounds f14510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f14511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f14512c;

    public f(BrazeViewBounds brazeViewBounds, ImageView imageView, Bitmap bitmap) {
        this.f14510a = brazeViewBounds;
        this.f14511b = imageView;
        this.f14512c = bitmap;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(Bitmap bitmap, ImageView imageView) throws NoWhenBranchMatchedException {
        BrazeImageUtils.resizeImageViewToBitmapDimensions(bitmap, imageView);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        t.f(view, "v");
        if (this.f14510a == BrazeViewBounds.BASE_CARD_VIEW) {
            final ImageView imageView = this.f14511b;
            final Bitmap bitmap = this.f14512c;
            imageView.post(new Runnable() { // from class: K2.z
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    com.braze.images.f.a(bitmap, imageView);
                }
            });
        }
        view.removeOnLayoutChangeListener(this);
    }
}
