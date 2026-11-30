package com.disney.wdpro.photopasscommons.ext;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/widget/ImageView;", "", "url", "", "placeHolder", "errorImage", "", "a", "(Landroid/widget/ImageView;Ljava/lang/String;II)V", "photopasscommons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class j {
    public static final void a(@NotNull ImageView imageView, @NotNull String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        com.bumptech.glide.b.u(imageView).l(str).Y(i).i(i2).D0(imageView);
    }

    public static /* synthetic */ void b(ImageView imageView, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = n40.a.loading_image_square;
        }
        if ((i3 & 4) != 0) {
            i2 = n40.a.no_image;
        }
        a(imageView, str, i, i2);
    }
}
