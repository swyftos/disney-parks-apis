package co.ujet.android.smartaction.ui.photo.source;

import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.smartaction.MediaResultsListener;
import co.ujet.android.smartaction.manager.SmartActionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/source/PhotoSourcePresenter;", "Lco/ujet/android/smartaction/ui/photo/source/PhotoSourceContract$Presenter;", "Lco/ujet/android/smartaction/MediaResultsListener;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class PhotoSourcePresenter implements PhotoSourceContract.Presenter, MediaResultsListener {
    public final PhotoSourceContract.View a;
    public final UploadRepository b;
    public int c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/smartaction/ui/photo/source/PhotoSourcePresenter$Companion;", "", "", "MAX_PHOTOS_ALLOWED", "I", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public PhotoSourcePresenter(PhotoSourceContract.View view, UploadRepository uploadRepository, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = uploadRepository;
        this.c = i;
    }

    @Override // co.ujet.android.smartaction.MediaResultsListener
    public final void a() {
        int i = this.c - 1;
        this.c = i;
        if (i > 0 || !this.a.isActive()) {
            return;
        }
        this.a.Y1();
    }

    public final void b() {
        if (this.b == null) {
            if (this.a.isActive()) {
                this.a.a(true);
            }
        } else {
            if (this.a.isActive()) {
                this.a.k();
            }
            SmartActionManager.k = this;
        }
    }
}
