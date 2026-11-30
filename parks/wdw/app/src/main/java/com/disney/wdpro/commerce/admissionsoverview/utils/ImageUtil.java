package com.disney.wdpro.commerce.admissionsoverview.utils;

import android.widget.ImageView;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/utils/ImageUtil;", "", "<init>", "()V", "loadImage", "", "imageView", "Landroid/widget/ImageView;", "imageUrl", "", "placeholder", "", "getLoad", "Lcom/squareup/picasso/RequestCreator;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageUtil {

    @NotNull
    public static final ImageUtil INSTANCE = new ImageUtil();

    private ImageUtil() {
    }

    private final RequestCreator getLoad(String imageUrl) {
        RequestCreator requestCreatorLoad = Picasso.get().load(imageUrl);
        Intrinsics.checkNotNullExpressionValue(requestCreatorLoad, "load(...)");
        return requestCreatorLoad;
    }

    public final void loadImage(@NotNull ImageView imageView, @Nullable String imageUrl, int placeholder) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (android.text.TextUtils.isEmpty(imageUrl)) {
            imageView.setImageResource(placeholder);
        } else {
            getLoad(imageUrl).placeholder(placeholder).error(placeholder).into(imageView);
        }
    }

    public final void loadImage(@NotNull ImageView imageView, @Nullable String imageUrl) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (android.text.TextUtils.isEmpty(imageUrl)) {
            return;
        }
        getLoad(imageUrl).noPlaceholder().into(imageView);
    }
}
