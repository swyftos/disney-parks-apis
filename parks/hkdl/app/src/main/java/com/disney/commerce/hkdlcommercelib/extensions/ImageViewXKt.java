package com.disney.commerce.hkdlcommercelib.extensions;

import android.widget.ImageView;
import com.bumptech.glide.n;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"load", C4Constants.LogDomain.DEFAULT, "Landroid/widget/ImageView;", "imageUrl", C4Constants.LogDomain.DEFAULT, "placeholder", C4Constants.LogDomain.DEFAULT, "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/Integer;)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ImageViewXKt {
    public static final void load(ImageView imageView, String str, Integer num) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        if (StringsKt.isBlank(str)) {
            return;
        }
        com.bumptech.glide.b.t(imageView.getContext()).e(imageView);
        imageView.setImageDrawable(null);
        n nVarN = com.bumptech.glide.b.t(imageView.getContext()).n(str);
        Intrinsics.checkNotNullExpressionValue(nVarN, "load(...)");
        if (num != null) {
            nVarN.e0(num.intValue());
        }
        nVarN.O0(imageView);
    }

    public static /* synthetic */ void load$default(ImageView imageView, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        load(imageView, str, num);
    }
}
