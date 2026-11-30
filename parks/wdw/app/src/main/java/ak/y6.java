package ak;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Base64;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nScreenWiseGraphHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenWiseGraphHelper.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/screengraphhelper/ScreenWiseGraphHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,185:1\n766#2:186\n857#2,2:187\n1855#2,2:189\n1549#2:191\n1620#2,3:192\n1963#2,14:198\n1855#2,2:212\n1549#2:214\n1620#2,3:215\n43#3,3:195\n*S KotlinDebug\n*F\n+ 1 ScreenWiseGraphHelper.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/screengraphhelper/ScreenWiseGraphHelper\n*L\n42#1:186\n42#1:187,2\n43#1:189,2\n66#1:191\n66#1:192,3\n123#1:198,14\n155#1:212,2\n177#1:214\n177#1:215,3\n103#1:195,3\n*E\n"})
public final class y6 {
    public static final String a(y6 y6Var, Rect rect, Bitmap bitmap) {
        y6Var.getClass();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.width(), rect.height(), gj.g.j(bitmap.getConfig()));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …fig.orDefault()\n        )");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect2 = new Rect(rect);
        rect2.offsetTo(0, 0);
        canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
        Intrinsics.checkNotNullParameter(bitmapCreateBitmap, "bitmap");
        if (bitmapCreateBitmap.getHeight() <= 0 || bitmapCreateBitmap.getWidth() <= 0) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
        Intrinsics.checkNotNullParameter(byteArray, "imageByteArray");
        String strEncodeToString = Base64.encodeToString(byteArray, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(imageByteArray, Base64.NO_WRAP)");
        return strEncodeToString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.util.List<ak.q8>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    public static void c(q8 q8Var, k6 k6Var, z5 z5Var) throws JSONException {
        ?? EmptyList;
        z5Var.invoke(q8Var);
        List<q8> list = q8Var.d;
        if (list != null) {
            EmptyList = new ArrayList();
            for (Object obj : list) {
                if (((Boolean) k6Var.invoke(obj)).booleanValue()) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = 0;
        }
        if (EmptyList == 0) {
            EmptyList = CollectionsKt.emptyList();
        }
        Iterator it = EmptyList.iterator();
        while (it.hasNext()) {
            c((q8) it.next(), k6Var, z5Var);
        }
        q8Var.d = EmptyList;
    }

    public final void b(@NotNull l2 l2Var, @NotNull Rect rect, @NotNull Bitmap bitmap, @NotNull q8 q8Var) throws JSONException {
        Intrinsics.checkNotNullParameter(l2Var, "context");
        Intrinsics.checkNotNullParameter(rect, "rootViewRect");
        Intrinsics.checkNotNullParameter(bitmap, "screenshot");
        Intrinsics.checkNotNullParameter(q8Var, "containerViewJson");
        Intrinsics.checkNotNullParameter(l2Var, "context");
        Intrinsics.checkNotNullParameter(rect, "rootViewRect");
        Intrinsics.checkNotNullParameter(bitmap, "screenshot");
        k6 k6Var = new k6(bitmap.getHeight() - (rect.bottom - l2Var.a.bottom));
        Intrinsics.checkNotNullParameter(l2Var, "context");
        Intrinsics.checkNotNullParameter(rect, "rootViewRect");
        Intrinsics.checkNotNullParameter(bitmap, "screenshot");
        c(q8Var, k6Var, new z5(bitmap.getHeight() - (rect.bottom - l2Var.a.bottom), this, bitmap));
    }
}
