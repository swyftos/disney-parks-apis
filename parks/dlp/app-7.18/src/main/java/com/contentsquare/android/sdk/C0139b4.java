package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.VisibleForTesting;
import com.contentsquare.android.core.utils.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nPreviewBitmapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewBitmapBuilder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/previewbuilder/PreviewBitmapBuilder\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,145:1\n43#2,3:146\n*S KotlinDebug\n*F\n+ 1 PreviewBitmapBuilder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/previewbuilder/PreviewBitmapBuilder\n*L\n97#1:146,3\n*E\n"})
public final class C0139b4 {
    public int a;
    public int b;

    @Nullable
    public Bitmap c;
    public int d;

    @VisibleForTesting
    public final void a(@NotNull Bitmap bitmap, @NotNull Rect rect) {
        Bitmap.Config config;
        Bitmap bitmapCreateBitmap;
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "appendBitmap");
        Intrinsics.checkNotNullParameter(rect, "appendRect");
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        Bitmap bitmap2 = this.c;
        if (bitmap2 == null || (config = bitmap2.getConfig()) == null) {
            config = bitmap.getConfig();
        }
        Intrinsics.checkNotNullExpressionValue(config, "bitmap?.config ?: appendBitmap.config");
        int iHeight = rect.height() + this.d;
        int i2 = this.b;
        if (iHeight <= i2) {
            bitmapCreateBitmap = Bitmap.createBitmap(rect.width(), rect.height() + this.d, ExtensionsKt.orDefault(config));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "{\n        Bitmap.createB…Default()\n        )\n    }");
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceIn(MathKt.roundToInt(rect.width() * (i2 / (rect.height() + this.d))), 1, this.a), this.b, ExtensionsKt.orDefault(config));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "{\n        val scale = ma…Default()\n        )\n    }");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float height = canvas.getHeight() / (rect.height() + this.d);
        Bitmap bitmap3 = this.c;
        if (bitmap3 != null) {
            Rect rect2 = new Rect(0, 0, bitmap3.getWidth(), bitmap3.getHeight());
            Rect rect3 = new Rect(0, 0, canvas.getWidth(), MathKt.roundToInt(this.d * height));
            canvas.drawBitmap(bitmap3, rect2, rect3, (Paint) null);
            i = rect3.bottom;
        } else {
            i = 0;
        }
        canvas.drawBitmap(bitmap, rect, new Rect(0, i, canvas.getWidth(), canvas.getHeight()), (Paint) null);
        this.c = bitmapCreateBitmap;
        this.d = rect.height() + this.d;
    }
}
