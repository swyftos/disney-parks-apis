package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Base64;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.utils.ExtensionsKt;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nScreenWiseGraphHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenWiseGraphHelper.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/screengraphhelper/ScreenWiseGraphHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,182:1\n766#2:183\n857#2,2:184\n1855#2,2:186\n1549#2:188\n1620#2,3:189\n1963#2,14:195\n1855#2,2:209\n1549#2:211\n1620#2,3:212\n43#3,3:192\n*S KotlinDebug\n*F\n+ 1 ScreenWiseGraphHelper.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/screengraphhelper/ScreenWiseGraphHelper\n*L\n42#1:183\n42#1:184,2\n43#1:186,2\n66#1:188\n66#1:189,3\n120#1:195,14\n152#1:209,2\n174#1:211\n174#1:212,3\n100#1:192,3\n*E\n"})
public final class C0230k5 {
    public static final String a(C0230k5 c0230k5, Rect rect, Bitmap bitmap) {
        c0230k5.getClass();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.width(), rect.height(), ExtensionsKt.orDefault(bitmap.getConfig()));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …fig.orDefault()\n        )");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect2 = new Rect(rect);
        rect2.offsetTo(0, 0);
        canvas.drawBitmap(bitmap, rect, rect2, (Paint) null);
        Intrinsics.checkNotNullParameter(bitmapCreateBitmap, "bitmap");
        if (bitmapCreateBitmap.getHeight() <= 0 || bitmapCreateBitmap.getWidth() <= 0) {
            return "";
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
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.util.List<com.contentsquare.android.sdk.G2>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    public static void a(G2 g2, C0220j5 c0220j5, C0210i5 c0210i5) throws JSONException {
        ?? EmptyList;
        c0210i5.invoke(g2);
        List<G2> list = g2.c;
        if (list != null) {
            EmptyList = new ArrayList();
            for (Object obj : list) {
                if (((Boolean) c0220j5.invoke(obj)).booleanValue()) {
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
            a((G2) it.next(), c0220j5, c0210i5);
        }
        g2.c = EmptyList;
    }

    public final void a(@NotNull J j, @NotNull Rect rect, @NotNull Bitmap bitmap, @NotNull G2 g2) throws JSONException {
        Intrinsics.checkNotNullParameter(j, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(rect, "rootViewRect");
        Intrinsics.checkNotNullParameter(bitmap, "screenshot");
        Intrinsics.checkNotNullParameter(g2, "containerViewJson");
        Intrinsics.checkNotNullParameter(j, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(rect, "rootViewRect");
        Intrinsics.checkNotNullParameter(bitmap, "screenshot");
        C0220j5 c0220j5 = new C0220j5(bitmap.getHeight() - (rect.bottom - j.a.bottom));
        Intrinsics.checkNotNullParameter(j, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intrinsics.checkNotNullParameter(rect, "rootViewRect");
        Intrinsics.checkNotNullParameter(bitmap, "screenshot");
        a(g2, c0220j5, new C0210i5(bitmap.getHeight() - (rect.bottom - j.a.bottom), this, bitmap));
    }
}
