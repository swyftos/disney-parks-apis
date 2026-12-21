package co.ujet.android.smartaction.ui.screenshot.preview;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.clean.presentation.psa.PsaPresenter;
import co.ujet.android.common.util.BitmapUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.MediaResultsListener;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/smartaction/ui/screenshot/preview/ScreenshotPreviewPresenter;", "Lco/ujet/android/smartaction/ui/screenshot/preview/ScreenshotPreviewContract$Presenter;", "Lco/ujet/android/smartaction/MediaResultsListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScreenshotPreviewPresenter implements ScreenshotPreviewContract.Presenter, MediaResultsListener {
    public final UploadRepository a;
    public final ScreenshotPreviewContract.View b;
    public Bitmap c;
    public boolean d;

    public ScreenshotPreviewPresenter(UploadRepository uploadRepository, ScreenshotPreviewContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = uploadRepository;
        this.b = view;
    }

    public static final void a(ScreenshotPreviewPresenter screenshotPreviewPresenter) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(screenshotPreviewPresenter, "this$0");
        if (!screenshotPreviewPresenter.b.isActive()) {
            SmartActionManager.b("photo");
            screenshotPreviewPresenter.c();
            return;
        }
        Fragment fragmentN1 = screenshotPreviewPresenter.b.N1();
        if (fragmentN1 == null) {
            fragmentN1 = screenshotPreviewPresenter.b.j1();
        }
        if (fragmentN1 == null || (activity = fragmentN1.getActivity()) == null || !fragmentN1.isAdded()) {
            return;
        }
        BitmapUtil.a(activity, new Handler(Looper.getMainLooper()), new ScreenshotPreviewPresenter$captureFromActivity$1(screenshotPreviewPresenter));
    }

    public final void b() {
        MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.smartaction.ui.screenshot.preview.ScreenshotPreviewPresenter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ScreenshotPreviewPresenter.a(this.f$0);
            }
        }, 100L);
    }

    public final void c() {
        if (this.b.isActive()) {
            this.b.a();
        }
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.c = null;
    }

    public final void d() {
        if (this.a == null) {
            SmartActionManager.b("photo");
            c();
            return;
        }
        SmartActionManager.k = this;
        if (this.c != null) {
            if (this.b.isActive()) {
                this.b.a(this.c);
                this.b.j(true);
                return;
            }
            return;
        }
        if (this.b.isActive()) {
            this.b.j(false);
        }
        Activity lastActivity = UjetInternal.getLastActivity();
        if (lastActivity != null) {
            BitmapUtil.a(lastActivity, new Handler(Looper.getMainLooper()), new ScreenshotPreviewPresenter$captureFromActivity$1(this));
        } else {
            b();
        }
    }

    @Override // co.ujet.android.smartaction.MediaResultsListener
    public final void a() {
        UploadRepository uploadRepository = this.a;
        if (uploadRepository == null) {
            return;
        }
        MediaFile.Status status = MediaFile.Status.Selected;
        MediaFile.Type type = MediaFile.Type.Screenshot;
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        Intrinsics.checkNotNullParameter(type, "type");
        uploadRepository.c();
        if (uploadRepository.a(status, type).size() == 0) {
            Logger.b("No screenshot to send", new Object[0]);
            return;
        }
        UploadRepository uploadRepository2 = this.a;
        MediaFile.Status status2 = MediaFile.Status.Pending;
        uploadRepository2.getClass();
        Intrinsics.checkNotNullParameter(status, "fromStatus");
        Intrinsics.checkNotNullParameter(type, "mediaType");
        uploadRepository2.c();
        for (Object obj : uploadRepository2.f) {
            Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
            MediaFile mediaFile = (MediaFile) obj;
            if (mediaFile.getType() == type && mediaFile.getStatus() == status) {
                mediaFile.setStatus(status2);
            }
        }
        uploadRepository2.d();
        SmartActionResultsDelegate.a(type, false, (PsaPresenter) SmartActionManager.f);
        c();
    }
}
