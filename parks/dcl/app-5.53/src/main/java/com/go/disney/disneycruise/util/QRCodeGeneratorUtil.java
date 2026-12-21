package com.go.disney.disneycruise.util;

import android.graphics.Bitmap;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: QRCodeGeneratorUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/util/QRCodeGeneratorUtil;", "", "<init>", "()V", "Lcom/google/zxing/common/BitMatrix;", "matrix", "", "color", "Landroid/graphics/Bitmap;", "generateBitmap", "(Lcom/google/zxing/common/BitMatrix;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "", "code", Constants.WIDTH, Constants.HEIGHT, "generate", "(Ljava/lang/String;IILjava/lang/Integer;)Landroid/graphics/Bitmap;", "getRandom5DigitNumber", "()I", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class QRCodeGeneratorUtil {
    public static final QRCodeGeneratorUtil INSTANCE = new QRCodeGeneratorUtil();

    private QRCodeGeneratorUtil() {
    }

    public final Bitmap generate(String code, int width, int height, Integer color) {
        try {
            QRCodeWriter qRCodeWriter = new QRCodeWriter();
            HashMap map = new HashMap();
            map.put(EncodeHintType.MARGIN, 1);
            BitMatrix bitMatrixEncode = qRCodeWriter.encode(code, BarcodeFormat.QR_CODE, width, height, map);
            Intrinsics.checkNotNull(bitMatrixEncode);
            return generateBitmap(bitMatrixEncode, color);
        } catch (WriterException e) {
            DLog.e(e, "Failed to generate qr code image", new Object[0]);
            return null;
        }
    }

    private final Bitmap generateBitmap(BitMatrix matrix, Integer color) {
        int width = matrix.getWidth();
        int height = matrix.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        for (int i = 0; i < width; i++) {
            for (int i2 = 0; i2 < height; i2++) {
                if (!matrix.get(i, i2)) {
                    bitmapCreateBitmap.setPixel(i, i2, -1);
                } else if (color != null) {
                    bitmapCreateBitmap.setPixel(i, i2, color.intValue());
                } else {
                    bitmapCreateBitmap.setPixel(i, i2, -16777216);
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public final int getRandom5DigitNumber() {
        return RangesKt.random(new IntRange(10000, 99999), Random.Default);
    }
}
