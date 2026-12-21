package co.ujet.android.clean.presentation.media.source;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.commons.util.Preconditions;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.data.repository.UploadRepository$addPhoto$2;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.MediaResultsListener;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
class MediaSourcePresenter implements MediaSourceContract.Presenter, MediaResultsListener {
    public final MediaSourceContract.View a;
    public final UploadRepository b;
    public final UseCaseHandler c;
    public final ChooseLanguage d;
    public int e;

    /* JADX INFO: renamed from: co.ujet.android.clean.presentation.media.source.MediaSourcePresenter$1, reason: invalid class name */
    class AnonymousClass1 implements TaskCallback<Integer> {
        public AnonymousClass1() {
        }

        @Override // co.ujet.android.common.TaskCallback
        public final void onTaskFailure() {
            Logger.f("Failed to select the video", new Object[0]);
            if (MediaSourcePresenter.this.a.isActive()) {
                MediaSourcePresenter.this.a.i();
                MediaSourcePresenter.this.a.a();
            }
        }

        @Override // co.ujet.android.common.TaskCallback
        public final void onTaskSuccess(Integer num) {
            Logger.b("Selected the video with local id is %d", num);
            MediaSourcePresenter.this.b();
        }
    }

    public MediaSourcePresenter(UploadRepository uploadRepository, MediaSourceContract.View view, UseCaseHandler useCaseHandler, ChooseLanguage chooseLanguage, int i) {
        this.a = (MediaSourceContract.View) Preconditions.checkNotNull(view);
        this.b = uploadRepository;
        this.c = useCaseHandler;
        this.d = chooseLanguage;
        this.e = i;
    }

    public final void a(Uri uri, String str) throws Throwable {
        String mimeTypeFromExtension;
        UploadRepository uploadRepository = this.b;
        if (uploadRepository == null) {
            b();
            return;
        }
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.getScheme() == null || !Intrinsics.areEqual(uri.getScheme(), MessagingConstants.ContentCard.UIKeys.CONTENT)) {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            Intrinsics.checkNotNullExpressionValue(fileExtensionFromUrl, "getFileExtensionFromUrl(….toString()\n            )");
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            String lowerCase = fileExtensionFromUrl.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
        } else {
            mimeTypeFromExtension = uploadRepository.a.getContentResolver().getType(uri);
        }
        String strA = this.b.a(uri);
        if (!mimeTypeFromExtension.startsWith(MessagingConstants.ContentCard.UIKeys.IMAGE)) {
            if (mimeTypeFromExtension.startsWith("video")) {
                this.b.a(str, strA, false, new AnonymousClass1());
            }
        } else {
            int i = this.e;
            UploadRepository uploadRepository2 = this.b;
            Graffiti.INSTANCE.with(uploadRepository2.a).from(str).diskCache(false).resize(960, 960).get(new UploadRepository$addPhoto$2(uploadRepository2, uploadRepository2.a(), str, strA, 5));
            this.e = i + 1;
        }
    }

    public final void b() {
        if (this.a.isActive()) {
            this.a.a();
        }
    }

    public final double c() {
        UploadRepository uploadRepository = this.b;
        uploadRepository.getClass();
        return FileUtil.getFileSizeInMB(uploadRepository.b(CollectionsKt.listOf(new MediaFile.Status[]{MediaFile.Status.Selected, MediaFile.Status.Pending})));
    }

    public final double d() {
        UploadRepository uploadRepository = this.b;
        uploadRepository.getClass();
        return FileUtil.getFileSizeInMB(uploadRepository.c(CollectionsKt.listOf(MediaFile.Status.Selected)));
    }

    public final void e() {
        if (this.a.isActive()) {
            this.a.i();
            this.a.a();
        }
    }

    public final void f() {
        if (this.b == null) {
            b();
            return;
        }
        if (this.a.isActive()) {
            this.a.k();
        }
        SmartActionManager.k = this;
    }

    public final void a(String str) throws Throwable {
        this.b.a(str, null, true, new AnonymousClass1());
    }

    public final boolean a(long j) {
        UploadRepository uploadRepository = this.b;
        if (uploadRepository != null) {
            return uploadRepository.b(CollectionsKt.listOf(new MediaFile.Status[]{MediaFile.Status.Selected, MediaFile.Status.Pending})) - j > 0;
        }
        b();
        return false;
    }

    @Override // co.ujet.android.smartaction.MediaResultsListener
    public final void a() {
        int i = this.e - 1;
        this.e = i;
        if (i <= 0) {
            b();
        }
    }
}
