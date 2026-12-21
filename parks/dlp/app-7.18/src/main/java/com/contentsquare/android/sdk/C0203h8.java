package com.contentsquare.android.sdk;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Base64;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewGroupKt;
import androidx.media3.ui.DefaultTimeBar;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.h8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0203h8 {

    @NotNull
    public final S3 a;

    @NotNull
    public final M2 b;

    @NotNull
    public final ArrayList c;
    public int d;

    @NotNull
    public final Logger e;

    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public C0203h8(@NotNull S3 s3, @NotNull M2 m2) {
        Intrinsics.checkNotNullParameter(s3, "pixelCopyInstantiable");
        Intrinsics.checkNotNullParameter(m2, "liveActivityProvider");
        this.a = s3;
        this.b = m2;
        this.c = new ArrayList();
        this.e = new Logger("ViewBitmapProviderPixelCopy");
    }

    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public final void a(final C0213i8 c0213i8, final SurfaceView surfaceView) {
        this.e.d("Start capturing SurfaceView: " + surfaceView);
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        this.d++;
        S3 s3 = this.a;
        PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.contentsquare.android.sdk.h8$$ExternalSyntheticLambda0
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                C0203h8.a(this.f$0, surfaceView, bitmapCreateBitmap, c0213i8, i);
            }
        };
        Handler handler = surfaceView.getHandler();
        s3.getClass();
        S3.a(surfaceView, bitmapCreateBitmap, onPixelCopyFinishedListener, handler);
    }

    public static final void a(C0203h8 c0203h8, SurfaceView surfaceView, Bitmap bitmap, C0213i8 c0213i8, int i) {
        String str;
        Intrinsics.checkNotNullParameter(c0203h8, "this$0");
        Intrinsics.checkNotNullParameter(surfaceView, "$surfaceView");
        Intrinsics.checkNotNullParameter(bitmap, "$currentBitmap");
        Intrinsics.checkNotNullParameter(c0213i8, "$viewBitmapProviderListener");
        if (i == 0) {
            c0203h8.e.d("Successful captured SurfaceView: " + surfaceView);
            int[] iArr = new int[2];
            surfaceView.getLocationInWindow(iArr);
            c0203h8.c.add(new Pair(bitmap, iArr));
        } else {
            Logger logger = c0203h8.e;
            if (i == 2) {
                str = "Error timeout";
            } else if (i == 3) {
                str = "Error source no data";
            } else if (i != 4) {
                str = i != 5 ? "Error Unknown" : "Error destination invalid";
            } else {
                str = "Error source invalid";
            }
            logger.w("Child SurfaceView capture failed: ".concat(str));
            c0203h8.d--;
        }
        if (c0203h8.c.size() == c0203h8.d) {
            a(c0203h8.c, c0213i8);
        }
    }

    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuationImpl));
        C0213i8 c0213i8 = new C0213i8(safeContinuation);
        Intrinsics.checkNotNullParameter(c0213i8, "viewBitmapProviderListener");
        Activity activity = this.b.a.get();
        Window window = activity != null ? activity.getWindow() : null;
        Pair pair = window != null ? new Pair(window, window.getDecorView()) : null;
        if ((pair != null ? (Window) pair.getFirst() : null) == null || pair.getSecond() == null) {
            c0213i8.a("window or decorView is null");
        } else {
            Intrinsics.checkNotNull(pair, "null cannot be cast to non-null type kotlin.Pair<android.view.Window, android.view.View>");
            a(c0213i8, pair);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.h8$a */
    public static class a implements InterfaceC0183f8 {

        @NotNull
        public static final Bitmap d;

        @NotNull
        public final Bitmap a;
        public final boolean b;

        @NotNull
        public final C0298r4 c;

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.h8$a$a, reason: collision with other inner class name */
        public static final class C0034a {
        }

        static {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(1, 1, Bitmap.Config.ARGB_8888)");
            d = bitmapCreateBitmap;
        }

        public a(@NotNull Bitmap bitmap, boolean z) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.a = bitmap;
            this.b = z;
            this.c = new C0298r4();
        }

        @Override // com.contentsquare.android.sdk.InterfaceC0183f8
        @NotNull
        public String a(int i, int i2, int i3, int i4) {
            Bitmap bitmapCreateBitmap;
            C0298r4 c0298r4 = this.c;
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            c0298r4.getClass();
            boolean z = i + i3 > 0 && i2 + i4 > 0 && i < width && i2 < height;
            this.c.getClass();
            if (i3 <= 0 || i4 <= 0 || !z) {
                Bitmap bitmap = d;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "getByteArrayOutputStream…ULT_BITMAP).toByteArray()");
                return C0145c0.a(byteArray);
            }
            C0298r4.a aVarA = this.c.a(i, i2, i3, i4, 0, 0, this.a.getWidth(), this.a.getHeight());
            Intrinsics.checkNotNullExpressionValue(aVarA, "rectangleMaths\n         ….height\n                )");
            if (aVarA.b == 0.0f) {
                bitmapCreateBitmap = Bitmap.createBitmap(this.a, i, i2, i3, i4);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "{\n                Bitmap…th, height)\n            }");
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(\n          …GB_8888\n                )");
                Bitmap bitmap2 = this.a;
                Rect rect = aVarA.a;
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmap2, rect.left, rect.top, rect.width(), aVarA.a.height());
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap3, "createBitmap(\n          …t()\n                    )");
                C0298r4 c0298r5 = this.c;
                Rect rect2 = aVarA.a;
                int i5 = rect2.left;
                int i6 = rect2.top;
                Point point = c0298r5.b;
                point.x = i5 - i;
                point.y = i6 - i2;
                Intrinsics.checkNotNullExpressionValue(point, "rectangleMaths.offset(cl…sXOnScreen, posYOnScreen)");
                new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap3, point.x, point.y, (Paint) null);
                bitmapCreateBitmap = bitmapCreateBitmap2;
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray2, "stream.toByteArray()");
            return C0145c0.a(byteArray2);
        }

        @Override // com.contentsquare.android.sdk.InterfaceC0183f8
        @NotNull
        public final String b(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            return a(iArr[0], iArr[1], view.getWidth(), view.getHeight());
        }

        @Override // com.contentsquare.android.sdk.InterfaceC0183f8
        @NotNull
        public final String a(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Bitmap bitmap = this.a;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (bitmap.getHeight() > 0 && bitmap.getWidth() > 0) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
                Intrinsics.checkNotNullParameter(byteArray, "imageByteArray");
                String strEncodeToString = Base64.encodeToString(byteArray, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(imageByteArray, Base64.NO_WRAP)");
                return strEncodeToString;
            }
            return "";
        }

        @Override // com.contentsquare.android.sdk.InterfaceC0183f8
        @NotNull
        public final Bitmap a(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "root");
            return this.a;
        }

        @Override // com.contentsquare.android.sdk.InterfaceC0183f8
        public final boolean a() {
            return this.b;
        }
    }

    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public final void a(final C0213i8 c0213i8, final Pair pair) {
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) pair.getSecond()).getWidth(), ((View) pair.getSecond()).getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        this.d++;
        S3 s3 = this.a;
        Window window = (Window) pair.getFirst();
        PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.contentsquare.android.sdk.h8$$ExternalSyntheticLambda1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                C0203h8.a(this.f$0, bitmapCreateBitmap, pair, c0213i8, i);
            }
        };
        Handler handler = ((View) pair.getSecond()).getHandler();
        s3.getClass();
        S3.a(window, bitmapCreateBitmap, onPixelCopyFinishedListener, handler);
    }

    public static final void a(C0203h8 c0203h8, Bitmap bitmap, Pair pair, C0213i8 c0213i8, int i) {
        String str;
        Sequence children;
        Sequence map;
        Sequence sequenceFlattenSequenceOfIterable;
        Intrinsics.checkNotNullParameter(c0203h8, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$currentBitmap");
        Intrinsics.checkNotNullParameter(pair, "$windowAndRoot");
        Intrinsics.checkNotNullParameter(c0213i8, "$viewBitmapProviderListener");
        if (i == 0) {
            c0203h8.c.add(new Pair(bitmap, new int[2]));
            View decorView = ((Window) pair.getFirst()).getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            List listEmptyList = null;
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup != null && (children = ViewGroupKt.getChildren(viewGroup)) != null && (map = SequencesKt.map(children, C0193g8.a)) != null && (sequenceFlattenSequenceOfIterable = SequencesKt.flattenSequenceOfIterable(map)) != null) {
                listEmptyList = SequencesKt.toList(sequenceFlattenSequenceOfIterable);
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                a(c0203h8.c, c0213i8);
                return;
            }
            try {
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    c0203h8.a(c0213i8, (SurfaceView) it.next());
                }
                return;
            } catch (IllegalArgumentException e) {
                c0203h8.e.e(e, "Capture surface failed: not attached yet.");
                c0213i8.a("Capture surface failed: not attached yet.");
                return;
            }
        }
        c0203h8.getClass();
        if (i == 2) {
            str = "Error timeout";
        } else if (i == 3) {
            str = "Error source no data";
        } else if (i != 4) {
            str = i != 5 ? "Error Unknown" : "Error destination invalid";
        } else {
            str = "Error source invalid";
        }
        c0213i8.a("Capture window failed: ".concat(str));
    }

    public static void a(ArrayList arrayList, C0213i8 c0213i8) {
        Bitmap bitmap = (Bitmap) ((Pair) arrayList.get(0)).getFirst();
        int size = arrayList.size();
        for (int i = 1; i < size; i++) {
            ExtensionsKt.drawOnTop(bitmap, (Bitmap) ((Pair) arrayList.get(i)).getFirst(), ((int[]) ((Pair) arrayList.get(i)).getSecond())[0], ((int[]) ((Pair) arrayList.get(i)).getSecond())[1]);
        }
        c0213i8.a(new a(bitmap, true));
    }
}
