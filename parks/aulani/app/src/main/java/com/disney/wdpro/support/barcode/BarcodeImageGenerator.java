package com.disney.wdpro.support.barcode;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.disney.wdpro.dlog.DLog;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.Writer;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.pdf417.PDF417Writer;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Request;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.RequestHandler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class BarcodeImageGenerator {
    private Picasso picasso;

    public BarcodeImageGenerator(Context context) {
        this.picasso = new Picasso.Builder(context).addRequestHandler(new BarcodeRequestHandler(new PDF417Writer())).build();
    }

    public RequestCreator getPicassoBarcodeRequestCreatorFor(String barcode) {
        return this.picasso.load(BarcodeRequestHandler.toUri(barcode));
    }

    private static class BarcodeRequestHandler extends RequestHandler {
        private static final int BARCODE_MIN_HEIGHT = 1;
        private static final int BARCODE_MIN_WIDTH = 1;
        private static final String SCHEME_BARCODE = "barcode-pdf417";
        private final Map<EncodeHintType, Integer> hints;
        private final Writer pdf417Writer;

        public BarcodeRequestHandler(Writer decoder) {
            this.pdf417Writer = decoder;
            HashMap map = new HashMap();
            this.hints = map;
            map.put(EncodeHintType.MARGIN, 2);
        }

        @Override // com.squareup.picasso.RequestHandler
        public boolean canHandleRequest(Request data) {
            return SCHEME_BARCODE.equals(data.uri.getScheme());
        }

        @Override // com.squareup.picasso.RequestHandler
        public RequestHandler.Result load(Request data, int networkPolicy) throws IOException {
            String path = data.uri.getPath();
            if (path != null && path.charAt(0) == '/') {
                path = path.substring(1);
            }
            Bitmap bitmapGenerateBarcodeImage = generateBarcodeImage(path);
            if (bitmapGenerateBarcodeImage != null) {
                return new RequestHandler.Result(bitmapGenerateBarcodeImage, Picasso.LoadedFrom.MEMORY);
            }
            return null;
        }

        public static Uri toUri(String barcode) {
            return new Uri.Builder().path(barcode).scheme(SCHEME_BARCODE).build();
        }

        private Bitmap generateBarcodeImage(String data) {
            Bitmap bitmapCreateBitmap = null;
            try {
                BitMatrix bitMatrixEncode = this.pdf417Writer.encode(data, BarcodeFormat.PDF_417, 1, 1, this.hints);
                int height = bitMatrixEncode.getHeight();
                int width = bitMatrixEncode.getWidth();
                bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                for (int i = 0; i < width; i++) {
                    for (int i2 = 0; i2 < height; i2++) {
                        bitmapCreateBitmap.setPixel(i, i2, bitMatrixEncode.get(i, i2) ? -16777216 : -1);
                    }
                }
                return bitmapCreateBitmap;
            } catch (WriterException e) {
                DLog.e("Error generating Barcode Image: " + e.getMessage(), new Object[0]);
                return bitmapCreateBitmap;
            }
        }
    }
}
