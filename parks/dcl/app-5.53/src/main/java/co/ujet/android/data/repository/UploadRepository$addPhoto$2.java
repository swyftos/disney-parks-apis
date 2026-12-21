package co.ujet.android.data.repository;

import android.graphics.Bitmap;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.BitmapListener;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.manager.SmartActionManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/data/repository/UploadRepository$addPhoto$2", "Lco/ujet/android/commons/libs/graffiti/BitmapListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UploadRepository$addPhoto$2 implements BitmapListener {
    public final /* synthetic */ UploadRepository a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;

    public UploadRepository$addPhoto$2(UploadRepository uploadRepository, int i, String str, String str2, int i2) {
        this.a = uploadRepository;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = i2;
    }

    @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
    public final void onFailed() {
        SmartActionManager.i();
    }

    @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
    public final void onReady(Bitmap bitmap) throws Throwable {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        File cacheDir = this.a.a.getCacheDir();
        UploadRepository uploadRepository = this.a;
        int i = this.b;
        uploadRepository.getClass();
        String strSaveTempImage = FileUtil.saveTempImage(cacheDir, UploadRepository.a(i), bitmap);
        Logger.b("converted original image %s", this.c);
        if (strSaveTempImage == null) {
            SmartActionManager.i();
        } else {
            this.a.a(strSaveTempImage, this.d, this.b, MediaFile.Type.Photo, this.e, true);
        }
    }
}
