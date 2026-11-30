package ak;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Base64;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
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

/* JADX INFO: loaded from: classes13.dex */
public final class rh {

    @NotNull
    public final jb a;

    @NotNull
    public final ArrayList b;
    public int c;

    @NotNull
    public final cj.c d;

    public static class a implements sg {

        @NotNull
        public static final Bitmap d;

        @NotNull
        public final Bitmap a;
        public final boolean b;

        @NotNull
        public final s8 c;

        static {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(1, 1, Bitmap.Config.ARGB_8888)");
            d = bitmapCreateBitmap;
        }

        public a(@NotNull Bitmap bitmap, boolean z) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.a = bitmap;
            this.b = z;
            this.c = new s8();
        }

        @Override // ak.sg
        public final boolean a() {
            return this.b;
        }

        @Override // ak.sg
        @NotNull
        public final String b(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            return c(iArr[0], iArr[1], view.getWidth(), view.getHeight());
        }

        @Override // ak.sg
        @NotNull
        public String c(int i, int i2, int i3, int i4) {
            Bitmap bitmapCreateBitmap;
            s8 s8Var = this.c;
            int width = this.a.getWidth();
            int height = this.a.getHeight();
            s8Var.getClass();
            boolean z = i + i3 > 0 && i2 + i4 > 0 && i < width && i2 < height;
            this.c.getClass();
            if (i3 <= 0 || i4 <= 0 || !z) {
                Bitmap bitmap = d;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "getByteArrayOutputStream…ULT_BITMAP).toByteArray()");
                return vf.a(byteArray);
            }
            s8.a aVarA = this.c.a(i, i2, i3, i4, 0, 0, this.a.getWidth(), this.a.getHeight());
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
                s8 s8Var2 = this.c;
                Rect rect2 = aVarA.a;
                int i5 = rect2.left;
                int i10 = rect2.top;
                Point point = s8Var2.b;
                point.x = i5 - i;
                point.y = i10 - i2;
                Intrinsics.checkNotNullExpressionValue(point, "rectangleMaths.offset(cl…sXOnScreen, posYOnScreen)");
                new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap3, point.x, point.y, (Paint) null);
                bitmapCreateBitmap = bitmapCreateBitmap2;
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream2);
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray2, "stream.toByteArray()");
            return vf.a(byteArray2);
        }

        @Override // ak.sg
        @NotNull
        public final String d(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "root");
            Bitmap bitmap = this.a;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (bitmap.getHeight() <= 0 || bitmap.getWidth() <= 0) {
                return ResidentOffersDataFactory.EMPTY_STRING;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
            Intrinsics.checkNotNullParameter(byteArray, "imageByteArray");
            String strEncodeToString = Base64.encodeToString(byteArray, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(imageByteArray, Base64.NO_WRAP)");
            return strEncodeToString;
        }

        @Override // ak.sg
        @NotNull
        public final Bitmap a(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "root");
            return this.a;
        }
    }

    public rh(@NotNull tk tkVar, @NotNull jb jbVar) {
        Intrinsics.checkNotNullParameter(tkVar, "pixelCopyInstantiable");
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        this.a = jbVar;
        this.b = new ArrayList();
        this.d = new cj.c("ViewBitmapProviderPixelCopy");
    }

    public static final void b(rh rhVar, Bitmap bitmap, Pair pair, ci ciVar, int i) {
        String str;
        Sequence sequenceA;
        Sequence map;
        Sequence sequenceFlattenSequenceOfIterable;
        Intrinsics.checkNotNullParameter(rhVar, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$currentBitmap");
        Intrinsics.checkNotNullParameter(pair, "$windowAndRoot");
        Intrinsics.checkNotNullParameter(ciVar, "$viewBitmapProviderListener");
        if (i != 0) {
            rhVar.getClass();
            if (i == 2) {
                str = "Error timeout";
            } else if (i == 3) {
                str = "Error source no data";
            } else if (i != 4) {
                str = i != 5 ? "Error Unknown" : "Error destination invalid";
            } else {
                str = "Error source invalid";
            }
            ciVar.a("Capture window failed: ".concat(str));
            return;
        }
        rhVar.b.add(new Pair(bitmap, new int[2]));
        View decorView = ((Window) pair.getFirst()).getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        List listEmptyList = null;
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null && (sequenceA = androidx.core.view.x0.a(viewGroup)) != null && (map = SequencesKt.map(sequenceA, dh.l)) != null && (sequenceFlattenSequenceOfIterable = SequencesKt.flattenSequenceOfIterable(map)) != null) {
            listEmptyList = SequencesKt.toList(sequenceFlattenSequenceOfIterable);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            f(rhVar.b, ciVar);
            return;
        }
        try {
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                rhVar.d(ciVar, (SurfaceView) it.next());
            }
        } catch (IllegalArgumentException e) {
            rhVar.d.i(e, "Capture surface failed: not attached yet.");
            ciVar.a("Capture surface failed: not attached yet.");
        }
    }

    public static final void c(rh rhVar, SurfaceView surfaceView, Bitmap bitmap, ci ciVar, int i) {
        String str;
        Intrinsics.checkNotNullParameter(rhVar, "this$0");
        Intrinsics.checkNotNullParameter(surfaceView, "$surfaceView");
        Intrinsics.checkNotNullParameter(bitmap, "$currentBitmap");
        Intrinsics.checkNotNullParameter(ciVar, "$viewBitmapProviderListener");
        if (i == 0) {
            rhVar.d.f("Successful captured SurfaceView: " + surfaceView);
            int[] iArr = new int[2];
            surfaceView.getLocationInWindow(iArr);
            rhVar.b.add(new Pair(bitmap, iArr));
        } else {
            cj.c cVar = rhVar.d;
            if (i == 2) {
                str = "Error timeout";
            } else if (i == 3) {
                str = "Error source no data";
            } else if (i != 4) {
                str = i != 5 ? "Error Unknown" : "Error destination invalid";
            } else {
                str = "Error source invalid";
            }
            cVar.l("Child SurfaceView capture failed: ".concat(str));
            rhVar.c--;
        }
        if (rhVar.b.size() == rhVar.c) {
            f(rhVar.b, ciVar);
        }
    }

    public static void f(ArrayList arrayList, ci ciVar) {
        Bitmap bitmap = (Bitmap) ((Pair) arrayList.get(0)).getFirst();
        int size = arrayList.size();
        for (int i = 1; i < size; i++) {
            gj.g.c(bitmap, (Bitmap) ((Pair) arrayList.get(i)).getFirst(), ((int[]) ((Pair) arrayList.get(i)).getSecond())[0], ((int[]) ((Pair) arrayList.get(i)).getSecond())[1]);
        }
        a aVar = new a(bitmap, true);
        ciVar.getClass();
        Intrinsics.checkNotNullParameter(aVar, "result");
        ciVar.a.resumeWith(Result.constructor-impl(aVar));
    }

    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuationImpl));
        ci ciVar = new ci(safeContinuation);
        Intrinsics.checkNotNullParameter(ciVar, "viewBitmapProviderListener");
        Activity activity = this.a.a.get();
        Window window = activity != null ? activity.getWindow() : null;
        Pair pair = window != null ? new Pair(window, window.getDecorView()) : null;
        if ((pair != null ? (Window) pair.getFirst() : null) == null || pair.getSecond() == null) {
            ciVar.a("window or decorView is null");
        } else {
            Intrinsics.checkNotNull(pair, "null cannot be cast to non-null type kotlin.Pair<android.view.Window, android.view.View>");
            e(ciVar, pair);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    public final void d(final ci ciVar, final SurfaceView surfaceView) {
        this.d.f("Start capturing SurfaceView: " + surfaceView);
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        this.c++;
        tk.a(surfaceView, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: ak.qh
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                rh.c(this.a, surfaceView, bitmapCreateBitmap, ciVar, i);
            }
        }, surfaceView.getHandler());
    }

    public final void e(final ci ciVar, final Pair pair) {
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((View) pair.getSecond()).getWidth(), ((View) pair.getSecond()).getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        this.c++;
        tk.b((Window) pair.getFirst(), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: ak.ph
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                rh.b(this.a, bitmapCreateBitmap, pair, ciVar, i);
            }
        }, ((View) pair.getSecond()).getHandler());
    }
}
