package co.ujet.android.smartaction.ui.photo.selected;

import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.manager.SmartActionManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedPresenter;", "Lco/ujet/android/smartaction/ui/photo/selected/PhotoSelectedContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PhotoSelectedPresenter implements PhotoSelectedContract.Presenter {
    public final UploadRepository a;
    public final PhotoSelectedContract.View b;

    public PhotoSelectedPresenter(UploadRepository uploadRepository, PhotoSelectedContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = uploadRepository;
        this.b = view;
    }

    public final void a() {
        UploadRepository uploadRepository = this.a;
        if (uploadRepository != null) {
            uploadRepository.b(MediaFile.Status.Selected);
        }
        SmartActionManager.k();
        if (this.b.isActive()) {
            this.b.a(true);
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        UploadRepository uploadRepository = this.a;
        arrayList.addAll(uploadRepository != null ? uploadRepository.a(MediaFile.Status.Selected, MediaFile.Type.Photo) : new ArrayList());
        UploadRepository uploadRepository2 = this.a;
        arrayList.addAll(uploadRepository2 != null ? uploadRepository2.a(MediaFile.Status.Pending, MediaFile.Type.Photo) : new ArrayList());
        return arrayList;
    }

    public final void c() {
        if (this.b.isActive()) {
            if (b().size() <= 0) {
                this.b.g(false);
                return;
            }
            this.b.g(true);
            UploadRepository uploadRepository = this.a;
            if (uploadRepository != null) {
                List listListOf = CollectionsKt.listOf(new MediaFile.Status[]{MediaFile.Status.Selected, MediaFile.Status.Pending});
                MediaFile.Type type = MediaFile.Type.Photo;
                uploadRepository.c();
                boolean z = 4 <= uploadRepository.a(listListOf, type).size();
                Logger.b("is full : %s", Boolean.valueOf(z));
                if (z) {
                    this.b.M(false);
                } else {
                    Logger.b("photo number : %d", Integer.valueOf(b().size()));
                    this.b.M(true);
                }
            }
        }
    }

    public final void d() {
        if (this.a == null) {
            a();
        } else {
            c();
        }
    }
}
