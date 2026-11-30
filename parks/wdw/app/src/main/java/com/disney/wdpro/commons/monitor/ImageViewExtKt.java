package com.disney.wdpro.commons.monitor;

import android.widget.ImageView;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.support.util.g;
import com.disney.wdpro.support.widget.l;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u001a\u0014\u0010\b\u001a\u00020\u0001*\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0004¨\u0006\n"}, d2 = {"loadRoundedImageFromUrl", "", "Landroid/widget/ImageView;", "url", "", "loadRoundedImageFromDrawable", "imageResource", "", "setImageToCard", "imageUrl", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class ImageViewExtKt {
    public static final void loadRoundedImageFromDrawable(@NotNull ImageView imageView, int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setImageDrawable(new l(BitmapFactoryInstrumentation.decodeResource(imageView.getContext().getResources(), i)));
    }

    public static final void loadRoundedImageFromUrl(@NotNull ImageView imageView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Picasso.get().load(str).transform(new g()).into(imageView);
    }

    public static final void setImageToCard(@NotNull ImageView imageView, @Nullable String str) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || str.length() == 0) {
            loadRoundedImageFromDrawable(imageView, R.drawable.default_avatar);
        } else {
            loadRoundedImageFromUrl(imageView, str);
        }
    }
}
