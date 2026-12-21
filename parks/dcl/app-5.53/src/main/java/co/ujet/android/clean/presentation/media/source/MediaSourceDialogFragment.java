package co.ujet.android.clean.presentation.media.source;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.media.CamcorderProfile;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import co.ujet.android.R;
import co.ujet.android.api.lib.a;
import co.ujet.android.api.lib.b;
import co.ujet.android.app.common.BaseDialogFragment;
import co.ujet.android.app.common.DialogBuilderImpl;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.presentation.email.EmailAlertDialogFragment;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.PermissionUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.data.repository.UploadRepository$addPhoto$2;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.materialcamera.MaterialCamera;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lco/ujet/android/clean/presentation/media/source/MediaSourceDialogFragment;", "Lco/ujet/android/app/common/BaseDialogFragment;", "Lco/ujet/android/clean/presentation/media/source/MediaSourceContract$View;", "<init>", "()V", "Companion", "MediaInfo", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMediaSourceDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaSourceDialogFragment.kt\nco/ujet/android/clean/presentation/media/source/MediaSourceDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,768:1\n1#2:769\n*E\n"})
public final class MediaSourceDialogFragment extends BaseDialogFragment implements MediaSourceContract.View {
    public static final /* synthetic */ int u = 0;
    public MediaSourcePresenter o;
    public Uri p;
    public String q;
    public int r;
    public String s;
    public int t;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lco/ujet/android/clean/presentation/media/source/MediaSourceDialogFragment$Companion;", "", "", "MAX_MEDIA_FILE_SIZE", "J", "", "PHOTO_FILE_PREFIX", "Ljava/lang/String;", "", "REQUEST_GET_MEDIA_FROM_LIBRARY", "I", "REQUEST_RECORD_VIDEO", "REQUEST_RECORD_VIDEO_FROM_EXTERNAL_CAMERA_APP", "REQUEST_TAKE_PHOTO", "REQUEST_TAKE_PHOTO_FROM_EXTERNAL_CAMERA_APP", "SAVE_CONVERTING_PHOTO_COUNT", "SAVE_STATE_PHOTO_PATH", "SAVE_STATE_PHOTO_URI", "TAG", "VIDEO_FILE_PREFIX", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/presentation/media/source/MediaSourceDialogFragment$MediaInfo;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class MediaInfo {
        public final String a;
        public final long b;

        public MediaInfo(String str, long j) {
            Intrinsics.checkNotNullParameter(str, "filename");
            this.a = str;
            this.b = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getB() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getA() {
            return this.a;
        }

        public final String toString() {
            return "[MediaInfo] filename : " + this.a + ", fileSize : " + this.b;
        }
    }

    @Keep
    public MediaSourceDialogFragment() {
    }

    public static final void b(MediaSourceDialogFragment mediaSourceDialogFragment, View view) {
        MediaSourcePresenter mediaSourcePresenter;
        Intrinsics.checkNotNullParameter(mediaSourceDialogFragment, "this$0");
        if (mediaSourceDialogFragment.isAdded() && (mediaSourcePresenter = mediaSourceDialogFragment.o) != null && mediaSourcePresenter.a.isActive()) {
            mediaSourcePresenter.a.w();
        }
    }

    public static final void c(MediaSourceDialogFragment mediaSourceDialogFragment, View view) {
        MediaSourcePresenter mediaSourcePresenter;
        Intrinsics.checkNotNullParameter(mediaSourceDialogFragment, "this$0");
        if (mediaSourceDialogFragment.isAdded() && (mediaSourcePresenter = mediaSourceDialogFragment.o) != null && mediaSourcePresenter.a.isActive()) {
            mediaSourcePresenter.a.x();
        }
    }

    public static CamcorderProfile f0() {
        if (CamcorderProfile.hasProfile(5)) {
            return CamcorderProfile.get(5);
        }
        if (CamcorderProfile.hasProfile(4)) {
            return CamcorderProfile.get(4);
        }
        if (CamcorderProfile.hasProfile(6)) {
            return CamcorderProfile.get(6);
        }
        if (CamcorderProfile.hasProfile(1)) {
            return CamcorderProfile.get(1);
        }
        for (int i = 0; i < 9; i++) {
            if (CamcorderProfile.hasProfile(i)) {
                return CamcorderProfile.get(i);
            }
        }
        return null;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void K() {
        MediaSourcePresenter mediaSourcePresenter = this.o;
        if (mediaSourcePresenter != null) {
            mediaSourcePresenter.b();
        }
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", this.t);
        bundle.putInt("result_code", 0);
        String str = this.s;
        if (str != null) {
            getParentFragmentManager().setFragmentResult(str, bundle);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    public final boolean a(Uri uri) throws Throwable {
        Uri uri2;
        ContentResolver contentResolver;
        Cursor cursorQuery;
        MediaInfo mediaInfoA;
        MediaSourcePresenter mediaSourcePresenter;
        String[] strArr = {"_data", "_size", "mime_type"};
        if (uri != null) {
            try {
                FragmentActivity activity = getActivity();
                if (activity == null || (contentResolver = activity.getContentResolver()) == null) {
                    uri2 = uri;
                    cursorQuery = null;
                } else {
                    uri2 = uri;
                    try {
                        cursorQuery = contentResolver.query(uri2, strArr, null, null, null);
                    } catch (Exception e) {
                        e = e;
                        Logger.f("Failed to resolve the content", e);
                        cursorQuery = null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                uri2 = uri;
            }
        } else {
            uri2 = uri;
            cursorQuery = null;
        }
        try {
            if (cursorQuery != null) {
                try {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_size");
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("mime_type");
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(columnIndexOrThrow3);
                    String string2 = cursorQuery.getString(columnIndexOrThrow);
                    long j = cursorQuery.getLong(columnIndexOrThrow2);
                    if (FileUtil.exists(string2)) {
                        Intrinsics.checkNotNullExpressionValue(string2, "filename");
                        mediaInfoA = new MediaInfo(string2, j);
                    } else {
                        Logger.b("Couldn't find file with content resolver %s", uri2);
                        Intrinsics.checkNotNullExpressionValue(string, "mimeType");
                        mediaInfoA = a(uri2, string);
                    }
                    IOUtil.closeQuietly(cursorQuery);
                } catch (IllegalArgumentException e3) {
                    Logger.f("Failed to get information", e3);
                    IOUtil.closeQuietly(cursorQuery);
                    mediaInfoA = null;
                }
                if (uri2 != null || mediaInfoA == null) {
                    mediaSourcePresenter = this.o;
                    if (mediaSourcePresenter != null) {
                        mediaSourcePresenter.e();
                    }
                    return false;
                }
                Logger.b("Selected media information: %s", mediaInfoA);
                MediaSourcePresenter mediaSourcePresenter2 = this.o;
                if (mediaSourcePresenter2 != null && mediaSourcePresenter2.a(mediaInfoA.getB())) {
                    MediaSourcePresenter mediaSourcePresenter3 = this.o;
                    if (mediaSourcePresenter3 != null) {
                        mediaSourcePresenter3.a(uri2, mediaInfoA.getA());
                    }
                    return true;
                }
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Locale locale = Locale.getDefault();
                String string3 = getString(R.string.ujet_email_attachments_error_size_limit);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.ujet_…chments_error_size_limit)");
                String str = FileUtil.getFileSizeInMB(18000000L) + " MB";
                MediaSourcePresenter mediaSourcePresenter4 = this.o;
                String str2 = (mediaSourcePresenter4 != null ? Double.valueOf(mediaSourcePresenter4.d()) : null) + " MB";
                MediaSourcePresenter mediaSourcePresenter5 = this.o;
                String strA = b.a(new Object[]{str, str2, (mediaSourcePresenter5 != null ? Double.valueOf(mediaSourcePresenter5.c()) : null) + " MB"}, 3, locale, string3, "format(...)");
                FragmentManager parentFragmentManager = getParentFragmentManager();
                Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
                if (isAdded() && !isStateSaved()) {
                    EmailAlertDialogFragment.Companion.a("MediaSourceDialogFragment", 0, null, strA, false, false).show(parentFragmentManager, "EmailAlertDialogFragment");
                }
                return false;
            }
            Logger.f("Couldn't resolve uri %s", uri2);
            mediaInfoA = null;
            if (uri2 != null) {
            }
            mediaSourcePresenter = this.o;
            if (mediaSourcePresenter != null) {
                mediaSourcePresenter.e();
            }
            return false;
        } catch (Throwable th) {
            IOUtil.closeQuietly(cursorQuery);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0096  */
    public final void h0() {
        File fileCreateTempFile;
        Toast toastMakeText;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            try {
                fileCreateTempFile = File.createTempFile("ujet_photo_0", ".jpg", activity.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
            } catch (IOException unused) {
                fileCreateTempFile = null;
            }
            if (fileCreateTempFile != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Uri uriForFile = FileProvider.getUriForFile(activity, a.a(new Object[]{activity.getPackageName()}, 1, "%s.ujet.fileprovider", "format(...)"), fileCreateTempFile);
                intent.putExtra("output", uriForFile);
                List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(intent, 65536);
                Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "activity.packageManager.…LT_ONLY\n                )");
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    activity.grantUriPermission(it.next().activityInfo.packageName, uriForFile, 3);
                }
                this.p = uriForFile;
                this.q = fileCreateTempFile.getAbsolutePath();
                startActivityForResult(intent, 11013);
                toastMakeText = Toast.makeText((Context) activity, R.string.ujet_photo_fail_to_open_camera_android, 1);
            } else {
                toastMakeText = Toast.makeText((Context) activity, (CharSequence) "No apps are available for taking a photo", 1);
            }
        } else {
            toastMakeText = Toast.makeText((Context) activity, (CharSequence) "No apps are available for taking a photo", 1);
        }
        toastMakeText.show();
    }

    @Override // co.ujet.android.clean.presentation.media.source.MediaSourceContract.View
    public final void i() {
        if (getActivity() == null || !isAdded()) {
            return;
        }
        FragmentActivity activity = getActivity();
        Toast.makeText((Context) getActivity(), (CharSequence) (activity != null ? activity.getString(R.string.ujet_video_select_error_android) : null), 1).show();
    }

    @Override // co.ujet.android.clean.presentation.media.source.MediaSourceContract.View
    public final void k() {
        FragmentActivity activity = getActivity();
        if (activity == null || PermissionUtil.b(activity)) {
            return;
        }
        PermissionUtil.b((Fragment) this);
    }

    @Override // co.ujet.android.clean.presentation.media.source.MediaSourceContract.View
    public final void o() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (intent.resolveActivity(activity.getPackageManager()) == null) {
            Toast.makeText((Context) activity, (CharSequence) "No apps are available for getting a photo", 1).show();
            Logger.f("No apps are available for getting a photo", new Object[0]);
        } else {
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            startActivityForResult(intent, 11010);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        ClipData.Item itemAt;
        ClipData.Item itemAt2;
        Toast toastMakeText;
        MediaSourcePresenter mediaSourcePresenter;
        String path;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(i, i2, intent);
        File fileCreateTempFile = null;
        file = null;
        File file = null;
        switch (i) {
            case 11010:
                if (i2 == -1) {
                    MediaSourcePresenter mediaSourcePresenter2 = this.o;
                    if (mediaSourcePresenter2 != null) {
                        mediaSourcePresenter2.c.b(mediaSourcePresenter2.d, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.clean.presentation.media.source.MediaSourcePresenter.2
                            public AnonymousClass2() {
                            }

                            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                            public final void a(Object obj) {
                                ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                                if (MediaSourcePresenter.this.a.isActive()) {
                                    MediaSourcePresenter.this.a.c(responseValue.a);
                                }
                            }

                            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                            public final void onError() {
                            }
                        });
                    }
                    if ((intent != null ? intent.getClipData() : null) != null) {
                        ClipData clipData = intent.getClipData();
                        double size = 0.0d;
                        double itemCount = clipData != null ? clipData.getItemCount() : 0.0d;
                        MediaSourcePresenter mediaSourcePresenter3 = this.o;
                        if (mediaSourcePresenter3 != null) {
                            UploadRepository uploadRepository = mediaSourcePresenter3.b;
                            MediaFile.Status status = MediaFile.Status.Selected;
                            uploadRepository.getClass();
                            Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
                            List listListOf = CollectionsKt.listOf(status);
                            uploadRepository.c();
                            size = 5 - uploadRepository.a(listListOf).size();
                        }
                        int iMin = (int) Math.min(itemCount, size);
                        for (int i3 = 0; i3 < iMin; i3++) {
                            ClipData clipData2 = intent.getClipData();
                            Logger.b("Selected media data: %s (expected URI)", (clipData2 == null || (itemAt2 = clipData2.getItemAt(i3)) == null) ? null : itemAt2.getUri());
                            ClipData clipData3 = intent.getClipData();
                            if (!a((clipData3 == null || (itemAt = clipData3.getItemAt(i3)) == null) ? null : itemAt.getUri())) {
                            }
                        }
                    } else if ((intent != null ? intent.getData() : null) != null) {
                        Logger.b("Selected media data: %s (expected URI)", intent.getData());
                        a(intent.getData());
                    }
                }
                break;
            case 11011:
                if (i2 == -1) {
                    MediaSourcePresenter mediaSourcePresenter4 = this.o;
                    if (mediaSourcePresenter4 != null) {
                        UploadRepository uploadRepository2 = mediaSourcePresenter4.b;
                        if (uploadRepository2 == null) {
                            mediaSourcePresenter4.b();
                        } else {
                            mediaSourcePresenter4.e = uploadRepository2.a(intent, 5) + mediaSourcePresenter4.e;
                        }
                    }
                    break;
                } else if (intent != null && intent.hasExtra("mcam_error")) {
                    h0();
                    break;
                }
                break;
            case 11012:
                MediaSourcePresenter mediaSourcePresenter5 = this.o;
                if (mediaSourcePresenter5 != null) {
                    mediaSourcePresenter5.c.b(mediaSourcePresenter5.d, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.clean.presentation.media.source.MediaSourcePresenter.2
                        public AnonymousClass2() {
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj) {
                            ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                            if (MediaSourcePresenter.this.a.isActive()) {
                                MediaSourcePresenter.this.a.c(responseValue.a);
                            }
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                        }
                    });
                }
                if (i2 == -1) {
                    Uri data = intent != null ? intent.getData() : null;
                    if (data == null) {
                        MediaSourcePresenter mediaSourcePresenter6 = this.o;
                        if (mediaSourcePresenter6 != null) {
                            mediaSourcePresenter6.e();
                        }
                        Logger.f("Recorded video data doesn't exist", new Object[0]);
                    } else {
                        Logger.b("Recorded video data: %s", data);
                        String path2 = data.getPath();
                        if (TextUtils.isEmpty(path2)) {
                            Logger.f("Filename of recorded video is null", new Object[0]);
                            MediaSourcePresenter mediaSourcePresenter7 = this.o;
                            if (mediaSourcePresenter7 != null) {
                                mediaSourcePresenter7.e();
                            }
                        } else if (path2 != null) {
                            a(new File(path2));
                        }
                    }
                    break;
                } else if (intent == null || !intent.hasExtra("mcam_error")) {
                    Logger.b("Canceled recording a video", new Object[0]);
                    break;
                } else {
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
                        if (intent2.resolveActivity(activity.getPackageManager()) != null) {
                            try {
                                fileCreateTempFile = File.createTempFile("ujet_video_", ".mp4", activity.getExternalFilesDir(Environment.DIRECTORY_MOVIES));
                                break;
                            } catch (Exception unused) {
                            }
                            if (fileCreateTempFile != null) {
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                Uri uriForFile = FileProvider.getUriForFile(activity, a.a(new Object[]{activity.getPackageName()}, 1, "%s.ujet.fileprovider", "format(...)"), fileCreateTempFile);
                                intent2.putExtra("output", uriForFile);
                                intent2.putExtra("android.intent.extra.videoQuality", 1);
                                intent2.putExtra("android.intent.extra.sizeLimit", 18000000L);
                                intent2.putExtra("android.intent.extra.durationLimit", 8);
                                List<ResolveInfo> listQueryIntentActivities = activity.getPackageManager().queryIntentActivities(intent2, 65536);
                                Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "activity.packageManager.…LT_ONLY\n                )");
                                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                                while (it.hasNext()) {
                                    activity.grantUriPermission(it.next().activityInfo.packageName, uriForFile, 3);
                                }
                                startActivityForResult(intent2, 11014);
                                toastMakeText = Toast.makeText((Context) activity, R.string.ujet_video_fail_to_open_camera_android, 1);
                            } else {
                                toastMakeText = Toast.makeText((Context) activity, (CharSequence) "No apps are available for taking a photo", 1);
                            }
                        } else {
                            toastMakeText = Toast.makeText((Context) activity, (CharSequence) "No apps are available for taking a photo", 1);
                        }
                        toastMakeText.show();
                        break;
                    }
                }
                break;
            case 11013:
                if (i2 == -1) {
                    String str = this.q;
                    if (str != null && (mediaSourcePresenter = this.o) != null) {
                        UploadRepository uploadRepository3 = mediaSourcePresenter.b;
                        if (uploadRepository3 == null) {
                            mediaSourcePresenter.b();
                        } else {
                            int i4 = mediaSourcePresenter.e;
                            Graffiti.INSTANCE.with(uploadRepository3.a).from(str).diskCache(false).resize(960, 960).get(new UploadRepository$addPhoto$2(uploadRepository3, uploadRepository3.a(), str, null, 5));
                            mediaSourcePresenter.e = i4 + 1;
                        }
                    }
                    this.p = null;
                    this.q = null;
                }
                break;
            case 11014:
                MediaSourcePresenter mediaSourcePresenter8 = this.o;
                if (mediaSourcePresenter8 != null) {
                    mediaSourcePresenter8.c.b(mediaSourcePresenter8.d, new ChooseLanguage.RequestValues(), new UseCase.UseCaseCallback<ChooseLanguage.ResponseValue>() { // from class: co.ujet.android.clean.presentation.media.source.MediaSourcePresenter.2
                        public AnonymousClass2() {
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj) {
                            ChooseLanguage.ResponseValue responseValue = (ChooseLanguage.ResponseValue) obj;
                            if (MediaSourcePresenter.this.a.isActive()) {
                                MediaSourcePresenter.this.a.c(responseValue.a);
                            }
                        }

                        @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                        }
                    });
                }
                if (i2 == -1) {
                    if (intent == null || intent.getData() == null) {
                        MediaSourcePresenter mediaSourcePresenter9 = this.o;
                        if (mediaSourcePresenter9 != null) {
                            mediaSourcePresenter9.e();
                        }
                        Logger.f("Recorded video data doesn't exist", new Object[0]);
                        break;
                    } else {
                        FragmentActivity activity2 = getActivity();
                        if (activity2 != null) {
                            Uri data2 = intent.getData();
                            File externalFilesDir = activity2.getExternalFilesDir(null);
                            if (externalFilesDir != null) {
                                if (data2 != null && (path = data2.getPath()) != null) {
                                    file = new File(externalFilesDir, path);
                                }
                                if (file != null) {
                                    a(file);
                                }
                            } else {
                                Logger.f("Can't get save directory path", new Object[0]);
                                MediaSourcePresenter mediaSourcePresenter10 = this.o;
                                if (mediaSourcePresenter10 != null) {
                                    mediaSourcePresenter10.e();
                                }
                            }
                            activity2.revokeUriPermission(data2, 3);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.s = arguments.getString("args_request_key");
            this.t = arguments.getInt("args_request_code");
        }
        if (bundle != null) {
            this.q = bundle.getString("photo_path");
            this.p = (Uri) bundle.getParcelable("photo_uri");
            this.r = bundle.getInt("converting_photo_count");
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        UploadRepository uploadRepositoryP = Injection.p(activity);
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(activity, "context");
        this.o = new MediaSourcePresenter(uploadRepositoryP, this, useCaseHandlerD, new ChooseLanguage(Injection.i(activity)), this.r);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        DialogBuilderImpl dialogBuilderImpl = new DialogBuilderImpl(this, O());
        dialogBuilderImpl.k = R.layout.ujet_dialog_media_source;
        dialogBuilderImpl.e = getString(R.string.ujet_common_attachment);
        dialogBuilderImpl.d = -2;
        dialogBuilderImpl.g = 17;
        Dialog dialogA = dialogBuilderImpl.a(false).a();
        ((ImageView) dialogA.findViewById(R.id.icon)).setColorFilter(O().getColorPrimary());
        FancyButton fancyButton = (FancyButton) dialogA.findViewById(R.id.select_library);
        UjetStyle ujetStyleO = O();
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO, fancyButton);
        }
        fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.media.source.MediaSourceDialogFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaSourceDialogFragment.a(this.f$0, view);
            }
        });
        FancyButton fancyButton2 = (FancyButton) dialogA.findViewById(R.id.take_photo);
        UjetStyle ujetStyleO2 = O();
        if (fancyButton2 != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO2, fancyButton2);
        }
        fancyButton2.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.media.source.MediaSourceDialogFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaSourceDialogFragment.b(this.f$0, view);
            }
        });
        FancyButton fancyButton3 = (FancyButton) dialogA.findViewById(R.id.record_media);
        UjetStyle ujetStyleO3 = O();
        if (fancyButton3 != null) {
            UjetViewStyler.stylePrimaryButton(ujetStyleO3, fancyButton3);
        }
        fancyButton3.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.media.source.MediaSourceDialogFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaSourceDialogFragment.c(this.f$0, view);
            }
        });
        if (bundle != null) {
            this.q = bundle.getString("photo_path");
            this.p = (Uri) bundle.getParcelable("photo_uri");
            this.r = bundle.getInt("converting_photo_count");
        }
        return dialogA;
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onDestroy() {
        if (this.o != null) {
            SmartActionManager.k = null;
        }
        super.onDestroy();
    }

    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        MediaSourcePresenter mediaSourcePresenter;
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantResults");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (i == 4 && !PermissionUtil.b(activity) && (mediaSourcePresenter = this.o) != null) {
            mediaSourcePresenter.b();
        }
        super/*androidx.fragment.app.Fragment*/.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment
    public final void onResume() {
        super.onResume();
        MediaSourcePresenter mediaSourcePresenter = this.o;
        if (mediaSourcePresenter != null) {
            mediaSourcePresenter.f();
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        if (this.p != null) {
            bundle.putString("photo_path", this.q);
            bundle.putParcelable("photo_uri", this.p);
        }
        MediaSourcePresenter mediaSourcePresenter = this.o;
        if (mediaSourcePresenter != null) {
            bundle.putInt("converting_photo_count", mediaSourcePresenter.e);
        }
        super.onSaveInstanceState(bundle);
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        if (bundle != null) {
            this.q = bundle.getString("photo_path");
            this.p = (Uri) bundle.getParcelable("photo_uri");
            this.r = bundle.getInt("converting_photo_count");
        }
    }

    @Override // co.ujet.android.clean.presentation.media.source.MediaSourceContract.View
    public final void w() {
        boolean zMkdirs;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        File file = new File(activity.getCacheDir(), "UjetPictures");
        CamcorderProfile camcorderProfileF0 = f0();
        if (camcorderProfileF0 == null) {
            Toast.makeText((Context) activity, (CharSequence) "There is no available Camcorder profile", 1).show();
            Logger.f("There is no available Camcorder profile", new Object[0]);
            return;
        }
        int i = camcorderProfileF0.videoFrameWidth;
        int i2 = camcorderProfileF0.videoFrameHeight;
        if (file.exists()) {
            zMkdirs = file.isDirectory() || (file.delete() && file.mkdirs());
        } else {
            zMkdirs = file.mkdirs();
        }
        if (!zMkdirs) {
            Toast.makeText((Context) activity, (CharSequence) "Can't create a directory to save a photo", 1).show();
            Logger.f("Can't create a directory to save a photo", new Object[0]);
            return;
        }
        MaterialCamera materialCamera = new MaterialCamera(this);
        materialCamera.e = file.getAbsolutePath();
        materialCamera.r = 18000000L;
        materialCamera.s = camcorderProfileF0.quality;
        materialCamera.p = i2;
        materialCamera.q = i / i2;
        materialCamera.m = true;
        materialCamera.a(11011);
    }

    @Override // co.ujet.android.clean.presentation.media.source.MediaSourceContract.View
    public final void x() {
        boolean zMkdirs;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        File file = new File(activity.getCacheDir(), "UjetMovies");
        if (file.exists()) {
            zMkdirs = file.isDirectory() || (file.delete() && file.mkdirs());
        } else {
            zMkdirs = file.mkdirs();
        }
        if (!zMkdirs) {
            Toast.makeText((Context) activity, (CharSequence) "Can't create a directory to save a video", 1).show();
            Logger.f("Can't create a directory to save a video", new Object[0]);
            return;
        }
        CamcorderProfile camcorderProfileF0 = f0();
        if (camcorderProfileF0 == null) {
            Toast.makeText((Context) activity, (CharSequence) "There is no available Camcorder profile", 1).show();
            Logger.f("There is no available Camcorder profile", new Object[0]);
            return;
        }
        int i = camcorderProfileF0.videoFrameWidth;
        int i2 = camcorderProfileF0.videoFrameHeight;
        MaterialCamera materialCamera = new MaterialCamera(this);
        materialCamera.c = true;
        materialCamera.d = false;
        materialCamera.e = file.getAbsolutePath();
        materialCamera.g = false;
        materialCamera.i = false;
        materialCamera.h = true;
        materialCamera.j = false;
        materialCamera.k = false;
        materialCamera.l = false;
        materialCamera.o = camcorderProfileF0.videoFrameRate;
        materialCamera.s = camcorderProfileF0.quality;
        materialCamera.p = i2;
        materialCamera.q = i / i2;
        materialCamera.r = 18000000L;
        materialCamera.n = true;
        materialCamera.a(11012);
    }

    @Override // co.ujet.android.clean.presentation.media.source.MediaSourceContract.View
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "language");
        FragmentActivity activity = getActivity();
        if (activity == null || !isAdded()) {
            return;
        }
        LocaleUtil.a((Context) activity, str);
    }

    public final void a(File file) throws Throwable {
        if (!file.isFile()) {
            Logger.f("The file of recorded file doesn't exists", new Object[0]);
            MediaSourcePresenter mediaSourcePresenter = this.o;
            if (mediaSourcePresenter != null) {
                mediaSourcePresenter.e();
                return;
            }
            return;
        }
        Logger.b("Recorded video name: %s", file.getName());
        long length = file.length();
        MediaSourcePresenter mediaSourcePresenter2 = this.o;
        if (mediaSourcePresenter2 != null && mediaSourcePresenter2.a(length)) {
            MediaSourcePresenter mediaSourcePresenter3 = this.o;
            if (mediaSourcePresenter3 != null) {
                mediaSourcePresenter3.a(file.getAbsolutePath());
                return;
            }
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.getDefault();
        String string = getString(R.string.ujet_email_attachments_error_size_limit);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…chments_error_size_limit)");
        String str = FileUtil.getFileSizeInMB(18000000L) + " MB";
        MediaSourcePresenter mediaSourcePresenter4 = this.o;
        String str2 = (mediaSourcePresenter4 != null ? Double.valueOf(mediaSourcePresenter4.d()) : null) + " MB";
        MediaSourcePresenter mediaSourcePresenter5 = this.o;
        String strA = b.a(new Object[]{str, str2, (mediaSourcePresenter5 != null ? Double.valueOf(mediaSourcePresenter5.c()) : null) + " MB"}, 3, locale, string, "format(...)");
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parentFragmentManager");
        if (!isAdded() || isStateSaved()) {
            return;
        }
        EmailAlertDialogFragment.Companion.a("MediaSourceDialogFragment", 0, null, strA, false, false).show(parentFragmentManager, "EmailAlertDialogFragment");
    }

    @Override // co.ujet.android.app.common.BaseDialogFragment, co.ujet.android.app.call.inappivr.incall.InAppIvrCallContract.View
    public final void a() {
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", this.t);
        bundle.putInt("result_code", -1);
        String str = this.s;
        if (str != null) {
            getParentFragmentManager().setFragmentResult(str, bundle);
        }
        dismiss();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0038: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:22:0x0038 */
    public final MediaInfo a(Uri uri, String str) throws Throwable {
        Closeable closeable;
        InputStream inputStreamOpenInputStream;
        ContentResolver contentResolver;
        Logger.b("convert temp file %s [%s]", uri, str);
        Closeable closeable2 = null;
        try {
            if (uri != null) {
                try {
                    FragmentActivity activity = getActivity();
                    if (activity == null || (contentResolver = activity.getContentResolver()) == null) {
                        inputStreamOpenInputStream = null;
                    } else {
                        inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    }
                } catch (FileNotFoundException e) {
                    e = e;
                    inputStreamOpenInputStream = null;
                    Logger.b(e, "Upload file not found %s", uri);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                } catch (IOException e2) {
                    e = e2;
                    inputStreamOpenInputStream = null;
                    Logger.b(e, "Error write temp file", new Object[0]);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    IOUtil.closeQuietly(closeable2);
                    throw th;
                }
            } else {
                inputStreamOpenInputStream = null;
            }
            try {
                if (inputStreamOpenInputStream == null) {
                    Logger.f("Failed to open input stream", new Object[0]);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                }
                String str2 = StringsKt.contains$default(str, MessagingConstants.ContentCard.UIKeys.IMAGE, false, 2, (Object) null) ? ".jpg" : ".mp4";
                FragmentActivity activity2 = getActivity();
                File fileCreateTempFile = File.createTempFile("temp", str2, activity2 != null ? activity2.getCacheDir() : null);
                Intrinsics.checkNotNullExpressionValue(fileCreateTempFile, "cacheFile");
                FileUtil.copyInputStreamToFile(inputStreamOpenInputStream, fileCreateTempFile);
                if (!fileCreateTempFile.isFile()) {
                    Logger.f("Failed to write temp upload file", new Object[0]);
                    IOUtil.closeQuietly(inputStreamOpenInputStream);
                    return null;
                }
                String absolutePath = fileCreateTempFile.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "cacheFile.absolutePath");
                MediaInfo mediaInfo = new MediaInfo(absolutePath, fileCreateTempFile.length());
                IOUtil.closeQuietly(inputStreamOpenInputStream);
                return mediaInfo;
            } catch (FileNotFoundException e3) {
                e = e3;
                Logger.b(e, "Upload file not found %s", uri);
                IOUtil.closeQuietly(inputStreamOpenInputStream);
                return null;
            } catch (IOException e4) {
                e = e4;
                Logger.b(e, "Error write temp file", new Object[0]);
                IOUtil.closeQuietly(inputStreamOpenInputStream);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable2 = closeable;
        }
    }

    public static final void a(MediaSourceDialogFragment mediaSourceDialogFragment, View view) {
        MediaSourcePresenter mediaSourcePresenter;
        Intrinsics.checkNotNullParameter(mediaSourceDialogFragment, "this$0");
        if (mediaSourceDialogFragment.isAdded() && (mediaSourcePresenter = mediaSourceDialogFragment.o) != null && mediaSourcePresenter.a.isActive()) {
            mediaSourcePresenter.a.o();
        }
    }
}
