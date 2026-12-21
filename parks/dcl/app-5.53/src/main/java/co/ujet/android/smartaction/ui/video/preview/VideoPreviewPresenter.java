package co.ujet.android.smartaction.ui.video.preview;

import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/video/preview/VideoPreviewPresenter;", "Lco/ujet/android/smartaction/ui/video/preview/VideoPreviewContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoPreviewPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPreviewPresenter.kt\nco/ujet/android/smartaction/ui/video/preview/VideoPreviewPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
public final class VideoPreviewPresenter implements VideoPreviewContract.Presenter {
    public final UploadRepository a;
    public final VideoPreviewContract.View b;
    public MediaFile c;

    public VideoPreviewPresenter(UploadRepository uploadRepository, VideoPreviewContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = uploadRepository;
        this.b = view;
    }

    public final void a() {
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(SmartActionType.VIDEO, 0);
        UploadRepository uploadRepository = this.a;
        if (uploadRepository != null) {
            MediaFile.Type type = MediaFile.Type.Video;
            Intrinsics.checkNotNullParameter(type, "type");
            uploadRepository.c();
            Iterator it = uploadRepository.f.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "mediaFiles.iterator()");
            while (it.hasNext()) {
                MediaFile mediaFile = (MediaFile) it.next();
                if (mediaFile.getType() == type) {
                    uploadRepository.a(mediaFile);
                    it.remove();
                }
            }
            uploadRepository.d();
        }
        SmartActionManager.k();
    }

    public final void b() {
        String strSubstring;
        String originalFilename;
        Lazy lazy = SmartActionManager.a;
        ArrayList arrayList = new ArrayList();
        UploadRepository uploadRepository = SmartActionManager.j;
        if (uploadRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            uploadRepository = null;
        }
        MediaFile.Status status = MediaFile.Status.Selected;
        MediaFile.Type type = MediaFile.Type.Video;
        arrayList.addAll(uploadRepository.a(status, type));
        UploadRepository uploadRepository2 = SmartActionManager.j;
        if (uploadRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
            uploadRepository2 = null;
        }
        arrayList.addAll(uploadRepository2.a(MediaFile.Status.Pending, type));
        if (arrayList.isEmpty()) {
            if (this.b.isActive()) {
                this.b.a();
                return;
            }
            return;
        }
        this.c = (MediaFile) arrayList.get(0);
        if (this.b.isActive()) {
            MediaFile mediaFile = this.c;
            if (mediaFile == null || (originalFilename = mediaFile.getOriginalFilename()) == null) {
                strSubstring = null;
            } else {
                strSubstring = originalFilename.substring(StringsKt.lastIndexOf$default(originalFilename, "/", 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            VideoPreviewContract.View view = this.b;
            MediaFile mediaFile2 = this.c;
            view.c(mediaFile2 != null ? mediaFile2.getThumbnailFilename() : null, strSubstring);
        }
    }
}
