package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.VisibleForTesting;
import com.contentsquare.android.core.utils.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nMergedScreenshotsBitmapBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergedScreenshotsBitmapBuilder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/previewbuilder/MergedScreenshotsBitmapBuilder\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,148:1\n43#2,3:149\n*S KotlinDebug\n*F\n+ 1 MergedScreenshotsBitmapBuilder.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/previewbuilder/MergedScreenshotsBitmapBuilder\n*L\n103#1:149,3\n*E\n"})
public final class C0138b3 {

    @Nullable
    public Bitmap a;
    public int b;
    public int c;
    public int d;

    @VisibleForTesting
    public final void a(@NotNull Bitmap bitmap, @NotNull Rect rect) {
        Bitmap bitmapCreateBitmap;
        Intrinsics.checkNotNullParameter(bitmap, "appendBitmap");
        Intrinsics.checkNotNullParameter(rect, "appendRect");
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        Bitmap bitmap2 = this.a;
        if (bitmap2 != null) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap2.getWidth(), rect.height() + bitmap2.getHeight(), ExtensionsKt.orDefault(bitmap2.getConfig()));
        } else {
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), rect.height(), ExtensionsKt.orDefault(bitmap.getConfig()));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …fig.orDefault()\n        )");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Bitmap bitmap3 = this.a;
        if (bitmap3 != null) {
            canvas.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
        }
        Rect rect2 = new Rect(rect);
        Bitmap bitmap4 = this.a;
        int height = bitmap4 != null ? bitmap4.getHeight() : 0;
        rect2.top = height;
        rect2.bottom = rect.height() + height;
        canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
        this.a = bitmapCreateBitmap;
    }

    public final void b(@NotNull Bitmap bitmap, @NotNull Rect rect) {
        Intrinsics.checkNotNullParameter(bitmap, "screenshot");
        Intrinsics.checkNotNullParameter(rect, "pageRect");
        Rect rect2 = new Rect(0, rect.top, bitmap.getWidth(), rect.bottom);
        a(bitmap, rect2);
        int iHeight = rect2.height() + this.b;
        this.b = iHeight;
        this.d = iHeight - rect.bottom;
        Bitmap bitmap2 = this.a;
        this.c = (bitmap2 != null ? bitmap2.getHeight() : 0) - rect.bottom;
    }

    public final void a(int i) {
        int i2 = i + this.c;
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            if (i2 >= bitmap.getHeight()) {
                this.a = null;
                this.c = 0;
            } else if (i2 > 0) {
                Rect rect = new Rect(0, i2, bitmap.getWidth(), bitmap.getHeight());
                this.a = null;
                a(bitmap, rect);
                this.c -= i2;
            }
        }
    }
}
