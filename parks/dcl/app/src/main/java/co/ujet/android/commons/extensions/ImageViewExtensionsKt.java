package co.ujet.android.commons.extensions;

import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import co.ujet.android.commons.libs.graffiti.BitmapListener;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.fallback_indication.element.FallbackIndicationElement;

/* JADX INFO: compiled from: ImageViewExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006\u001a\u001e\u0010\t\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0006\u001a&\u0010\n\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006\u001aD\u0010\f\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012¨\u0006\u0013"}, d2 = {"loadOrSetDefault", "", "Landroid/widget/ImageView;", "path", "", FallbackIndicationElement.ELEMENT, "", "fallbackTint", "radius", "loadOrSetInvisible", "loadOrSetVisibility", "visibility", "loadRemoteImage", "", "onSuccess", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "onError", "Lkotlin/Function0;", "commons_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ImageViewExtensionsKt {
    public static /* synthetic */ void loadOrSetDefault$default(ImageView imageView, String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        loadOrSetDefault(imageView, str, i, i2, i3);
    }

    public static final void loadOrSetDefault(ImageView imageView, String str, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(0);
        if (str == null || str.length() == 0) {
            imageView.setImageResource(i);
            imageView.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(i2, BlendModeCompat.SRC_IN));
        } else {
            Graffiti.INSTANCE.with(imageView.getContext()).from(str).radius(i3).into(imageView);
        }
    }

    public static /* synthetic */ void loadOrSetVisibility$default(ImageView imageView, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        loadOrSetVisibility(imageView, str, i, i2);
    }

    public static final void loadOrSetVisibility(ImageView imageView, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null) {
            imageView.setVisibility(i);
        } else {
            Graffiti.INSTANCE.with(imageView.getContext()).from(str).radius(i2).into(imageView);
        }
    }

    public static /* synthetic */ void loadRemoteImage$default(ImageView imageView, String str, float f, Function1 function1, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            function1 = new Function1<Bitmap, Unit>() { // from class: co.ujet.android.commons.extensions.ImageViewExtensionsKt.loadRemoteImage.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Bitmap it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                    invoke2(bitmap);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 8) != 0) {
            function0 = new Function0<Unit>() { // from class: co.ujet.android.commons.extensions.ImageViewExtensionsKt.loadRemoteImage.2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        loadRemoteImage(imageView, str, f, function1, function0);
    }

    public static final void loadRemoteImage(final ImageView imageView, String str, final float f, final Function1<? super Bitmap, Unit> onSuccess, final Function0<Unit> onError) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (str == null) {
            onError.invoke();
        } else {
            Graffiti.INSTANCE.with(imageView.getContext()).from(str).listener(new BitmapListener() { // from class: co.ujet.android.commons.extensions.ImageViewExtensionsKt.loadRemoteImage.3
                @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
                public void onReady(Bitmap bitmap) {
                    Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                    RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(imageView.getContext().getResources(), bitmap);
                    Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(context.resources, bitmap)");
                    roundedBitmapDrawableCreate.setCornerRadius(f);
                    roundedBitmapDrawableCreate.setAntiAlias(true);
                    roundedBitmapDrawableCreate.setFilterBitmap(true);
                    imageView.setImageDrawable(roundedBitmapDrawableCreate);
                    onSuccess.invoke(bitmap);
                }

                @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
                public void onFailed() {
                    onError.invoke();
                }
            }).into(imageView);
        }
    }

    public static /* synthetic */ void loadOrSetInvisible$default(ImageView imageView, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        loadOrSetInvisible(imageView, str, i);
    }

    public static final void loadOrSetInvisible(ImageView imageView, String str, int i) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        loadOrSetVisibility(imageView, str, 4, i);
    }
}
