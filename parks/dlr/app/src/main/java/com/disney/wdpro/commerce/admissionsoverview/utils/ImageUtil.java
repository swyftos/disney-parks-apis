package com.disney.wdpro.commerce.admissionsoverview.utils;

import android.widget.ImageView;
import com.squareup.picasso.c0;
import com.squareup.picasso.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/utils/ImageUtil;", "", "<init>", "()V", "", "imageUrl", "Lcom/squareup/picasso/c0;", "getLoad", "(Ljava/lang/String;)Lcom/squareup/picasso/c0;", "Landroid/widget/ImageView;", "imageView", "", "placeholder", "", "loadImage", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageUtil {

    @NotNull
    public static final ImageUtil INSTANCE = new ImageUtil();

    private ImageUtil() {
    }

    private final c0 getLoad(String imageUrl) {
        c0 c0VarL = v.h().l(imageUrl);
        Intrinsics.checkNotNullExpressionValue(c0VarL, "load(...)");
        return c0VarL;
    }

    public final void loadImage(@NotNull ImageView imageView, @Nullable String imageUrl, int placeholder) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (android.text.TextUtils.isEmpty(imageUrl)) {
            imageView.setImageResource(placeholder);
        } else {
            getLoad(imageUrl).q(placeholder).d(placeholder).j(imageView);
        }
    }

    public final void loadImage(@NotNull ImageView imageView, @Nullable String imageUrl) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (android.text.TextUtils.isEmpty(imageUrl)) {
            return;
        }
        getLoad(imageUrl).o().j(imageView);
    }
}
