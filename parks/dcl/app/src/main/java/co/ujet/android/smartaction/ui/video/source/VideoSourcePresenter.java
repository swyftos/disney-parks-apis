package co.ujet.android.smartaction.ui.video.source;

import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.smartaction.manager.SmartActionManager;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/video/source/VideoSourcePresenter;", "Lco/ujet/android/smartaction/ui/video/source/VideoSourceContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VideoSourcePresenter implements VideoSourceContract.Presenter {
    public final UploadRepository a;
    public final VideoSourceContract.View b;
    public final UseCaseHandler c;
    public final ChooseLanguage d;

    public VideoSourcePresenter(UploadRepository uploadRepository, VideoSourceContract.View view, UseCaseHandler useCaseHandler, ChooseLanguage chooseLanguage) {
        Intrinsics.checkNotNullParameter(uploadRepository, "uploadRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        this.a = uploadRepository;
        this.b = view;
        this.c = useCaseHandler;
        this.d = chooseLanguage;
    }

    public final void a() {
        SmartActionManager.b("video");
        UploadRepository uploadRepository = this.a;
        MediaFile.Status status = MediaFile.Status.Pending;
        MediaFile.Type mediaType = MediaFile.Type.Video;
        uploadRepository.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        uploadRepository.c();
        Iterator it = uploadRepository.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "mediaFiles.iterator()");
        while (it.hasNext()) {
            MediaFile mediaFile = (MediaFile) it.next();
            if (mediaFile.getType() == mediaType && mediaFile.getStatus() == status) {
                uploadRepository.a(mediaFile);
                it.remove();
            }
        }
        uploadRepository.d();
        if (this.b.isActive()) {
            this.b.a();
        }
    }

    public final void b() {
        if (this.b.isActive()) {
            this.b.k();
        }
    }
}
