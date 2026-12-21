package co.ujet.android.common.util;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewPresenter$captureFromActivity$1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class BitmapUtil {
    public static void a(Activity activity, Handler handler, final ScreenshotPreviewPresenter$captureFromActivity$1 screenshotPreviewPresenter$captureFromActivity$1) {
        Window window = activity.getWindow();
        if (window == null) {
            screenshotPreviewPresenter$captureFromActivity$1.a();
            return;
        }
        View rootView = window.getDecorView().getRootView();
        if (rootView == null) {
            screenshotPreviewPresenter$captureFromActivity$1.a();
            return;
        }
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rootView.getWidth(), rootView.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            PixelCopy.request(window, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: co.ujet.android.common.util.BitmapUtil.1
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    if (i == 0) {
                        screenshotPreviewPresenter$captureFromActivity$1.a(bitmapCreateBitmap);
                    } else {
                        screenshotPreviewPresenter$captureFromActivity$1.a();
                    }
                }
            }, handler);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }
}
