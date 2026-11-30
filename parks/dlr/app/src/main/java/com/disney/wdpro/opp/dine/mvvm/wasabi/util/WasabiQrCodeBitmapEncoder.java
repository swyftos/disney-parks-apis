package com.disney.wdpro.opp.dine.mvvm.wasabi.util;

import android.graphics.Bitmap;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.google.zxing.a;
import com.google.zxing.g;
import com.google.zxing.l;
import com.google.zxing.qrcode.decoder.f;
import id0.b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/util/WasabiQrCodeBitmapEncoder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "encodeOrNull", "Landroid/graphics/Bitmap;", "payload", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sizePx", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WasabiQrCodeBitmapEncoder {
    public static final int $stable = 0;

    @NotNull
    public static final WasabiQrCodeBitmapEncoder INSTANCE = new WasabiQrCodeBitmapEncoder();

    private WasabiQrCodeBitmapEncoder() {
    }

    @Nullable
    public final Bitmap encodeOrNull(@NotNull String payload, int sizePx) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (sizePx <= 0) {
            return null;
        }
        try {
            b bVarA = new l().a(payload, a.QR_CODE, sizePx, sizePx, MapsKt.mapOf(new Pair[]{TuplesKt.to(g.ERROR_CORRECTION, f.H), TuplesKt.to(g.MARGIN, 4)}));
            Intrinsics.checkNotNullExpressionValue(bVarA, "encode(...)");
            int iL = bVarA.l();
            int i = bVarA.i();
            int[] iArr = new int[iL * i];
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                for (int i4 = 0; i4 < iL; i4++) {
                    iArr[i2 + i4] = bVarA.f(i4, i3) ? -16777216 : -1;
                }
                i2 += iL;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iL, i, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, iL, 0, 0, iL, i);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }
}
