package com.braze.images;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.braze.enums.BrazeViewBounds;
import com.braze.support.BrazeImageUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f implements View.OnLayoutChangeListener {
    public final /* synthetic */ BrazeViewBounds a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ Bitmap c;

    public f(BrazeViewBounds brazeViewBounds, ImageView imageView, Bitmap bitmap) {
        this.a = brazeViewBounds;
        this.b = imageView;
        this.c = bitmap;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(Bitmap bitmap, ImageView imageView) throws NoWhenBranchMatchedException {
        BrazeImageUtils.resizeImageViewToBitmapDimensions(bitmap, imageView);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(view, "v");
        if (this.a == BrazeViewBounds.BASE_CARD_VIEW) {
            final ImageView imageView = this.b;
            final Bitmap bitmap = this.c;
            imageView.post(new Runnable() { // from class: ef.z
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
