package yj;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nVerticalInsertAtTopStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalInsertAtTopStrategy.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/previewbuilder/VerticalInsertAtTopStrategy\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n43#2,2:101\n45#2:104\n1#3:103\n*S KotlinDebug\n*F\n+ 1 VerticalInsertAtTopStrategy.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/previewbuilder/VerticalInsertAtTopStrategy\n*L\n72#1:101,2\n72#1:104\n*E\n"})
public final class oc {
    public final Bitmap a(Bitmap bitmap, Bitmap bitmap2, l2 l2Var) {
        Bitmap.Config config;
        Rect rect;
        Intrinsics.checkNotNullParameter(bitmap2, "screenshot");
        Intrinsics.checkNotNullParameter(l2Var, "context");
        Intrinsics.checkNotNullParameter(l2Var, "context");
        Intrinsics.checkNotNullParameter(bitmap2, "appendBitmap");
        int width = bitmap != null ? bitmap.getWidth() : 0;
        int height = bitmap != null ? bitmap.getHeight() : 0;
        if (bitmap == null || (config = bitmap.getConfig()) == null) {
            config = bitmap2.getConfig();
        }
        Intrinsics.checkNotNullExpressionValue(config, "currentBitmap?.config ?: appendBitmap.config");
        Intrinsics.checkNotNullParameter(l2Var, "context");
        Intrinsics.checkNotNullParameter(bitmap2, "appendBitmap");
        Rect rect2 = l2Var.a;
        if (l2Var.e) {
            rect = new Rect(0, 0, bitmap2.getWidth(), rect2.bottom);
        } else if (l2Var.d) {
            rect = new Rect(0, (((l2Var.c - 1) * rect2.height()) + rect2.top) - l2Var.b, bitmap2.getWidth(), bitmap2.getHeight());
        } else {
            rect = new Rect(0, rect2.top, bitmap2.getWidth(), rect2.bottom);
        }
        if (rect.width() <= 0 || rect.height() <= 0) {
            return bitmap;
        }
        Intrinsics.checkNotNullParameter(rect, "appendRect");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(width, rect.width()), rect.height() + height, ej.g.j(config));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …fig.orDefault()\n        )");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, rect.height(), (Paint) null);
        }
        Rect rect3 = new Rect(rect);
        rect3.offsetTo(0, 0);
        canvas.drawBitmap(bitmap2, rect, rect3, (Paint) null);
        return bitmapCreateBitmap;
    }
}
