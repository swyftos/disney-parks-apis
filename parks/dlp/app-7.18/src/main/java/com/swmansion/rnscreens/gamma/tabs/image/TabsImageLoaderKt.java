package com.swmansion.rnscreens.gamma.tabs.image;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.swmansion.rnscreens.gamma.tabs.TabScreen;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a,\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0002\u001a\u001a\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\u000e"}, d2 = {"loadTabImage", "", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "uri", "", "view", "Lcom/swmansion/rnscreens/gamma/tabs/TabScreen;", "loadTabImageInternal", "onLoaded", "Lkotlin/Function1;", "Landroid/graphics/drawable/Drawable;", "resolveTabImageSource", "Lcom/swmansion/rnscreens/gamma/tabs/image/RNSImageSource;", "react-native-screens_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabsImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabsImageLoader.kt\ncom/swmansion/rnscreens/gamma/tabs/image/TabsImageLoaderKt\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,115:1\n29#2:116\n29#2:117\n*S KotlinDebug\n*F\n+ 1 TabsImageLoader.kt\ncom/swmansion/rnscreens/gamma/tabs/image/TabsImageLoaderKt\n*L\n44#1:116\n47#1:117\n*E\n"})
public final class TabsImageLoaderKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void loadTabImage(@NotNull Context context, @NotNull String str, @NotNull final TabScreen tabScreen) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "uri");
        Intrinsics.checkNotNullParameter(tabScreen, "view");
        loadTabImageInternal(context, str, new Function1() { // from class: com.swmansion.rnscreens.gamma.tabs.image.TabsImageLoaderKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return TabsImageLoaderKt.loadTabImage$lambda$1(tabScreen, (Drawable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadTabImage$lambda$1(final TabScreen tabScreen, final Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.swmansion.rnscreens.gamma.tabs.image.TabsImageLoaderKt$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                tabScreen.setIcon(drawable);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void loadTabImageInternal(final Context context, final String str, final Function1<? super Drawable, Unit> function1) throws NoWhenBranchMatchedException {
        Uri uri;
        RNSImageSource rNSImageSourceResolveTabImageSource = resolveTabImageSource(context, str);
        if (rNSImageSourceResolveTabImageSource == null) {
            return;
        }
        if (rNSImageSourceResolveTabImageSource instanceof RNSImageSource.DrawableRes) {
            uri = Uri.parse("res://" + context.getPackageName() + "/" + ((RNSImageSource.DrawableRes) rNSImageSourceResolveTabImageSource).getResId());
        } else if (rNSImageSourceResolveTabImageSource instanceof RNSImageSource.UriString) {
            uri = Uri.parse(((RNSImageSource.UriString) rNSImageSourceResolveTabImageSource).getUri());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(uri).build(), context).subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: com.swmansion.rnscreens.gamma.tabs.image.TabsImageLoaderKt.loadTabImageInternal.1
            protected void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                CloseableReference closeableReference;
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                if (dataSource.isFinished() && (closeableReference = (CloseableReference) dataSource.getResult()) != null) {
                    Object obj = closeableReference.get();
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    CloseableStaticBitmap closeableStaticBitmap = (CloseableImage) obj;
                    if (closeableStaticBitmap instanceof CloseableStaticBitmap) {
                        Bitmap underlyingBitmap = closeableStaticBitmap.getUnderlyingBitmap();
                        Intrinsics.checkNotNullExpressionValue(underlyingBitmap, "getUnderlyingBitmap(...)");
                        Resources resources = context.getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        function1.invoke(new BitmapDrawable(resources, underlyingBitmap));
                    }
                    closeableReference.close();
                }
            }

            protected void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                Log.e("[RNScreens]", "Error loading image: " + str, dataSource.getFailureCause());
            }
        }, CallerThreadExecutor.getInstance());
    }

    private static final RNSImageSource resolveTabImageSource(Context context, String str) {
        if (StringsKt.startsWith$default(str, "_", false, 2, (Object) null)) {
            int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
            if (identifier != 0) {
                return new RNSImageSource.DrawableRes(identifier);
            }
            int identifier2 = context.getResources().getIdentifier(str, "raw", context.getPackageName());
            if (identifier2 != 0) {
                return new RNSImageSource.DrawableRes(identifier2);
            }
            Log.e("[RNScreens]", "Resource not found in drawable or raw: " + str);
            return null;
        }
        return new RNSImageSource.UriString(str);
    }
}
