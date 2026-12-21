package co.ujet.android.smartaction.ui.screenshot.preview;

import android.graphics.Bitmap;
import co.ujet.android.smartaction.manager.SmartActionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/smartaction/ui/screenshot/preview/ScreenshotPreviewPresenter$captureFromActivity$1", "Lco/ujet/android/smartaction/ui/screenshot/preview/ScreenshotPreviewBitmapCallback;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScreenshotPreviewPresenter$captureFromActivity$1 implements ScreenshotPreviewBitmapCallback {
    public final /* synthetic */ ScreenshotPreviewPresenter a;

    public ScreenshotPreviewPresenter$captureFromActivity$1(ScreenshotPreviewPresenter screenshotPreviewPresenter) {
        this.a = screenshotPreviewPresenter;
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewBitmapCallback
    public final void a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ScreenshotPreviewPresenter screenshotPreviewPresenter = this.a;
        screenshotPreviewPresenter.c = bitmap;
        if (screenshotPreviewPresenter.b.isActive()) {
            this.a.b.a(bitmap);
            this.a.b.j(true);
        }
    }

    @Override // co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewBitmapCallback
    public final void a() {
        ScreenshotPreviewPresenter screenshotPreviewPresenter = this.a;
        screenshotPreviewPresenter.getClass();
        SmartActionManager.b("photo");
        screenshotPreviewPresenter.c();
    }
}
