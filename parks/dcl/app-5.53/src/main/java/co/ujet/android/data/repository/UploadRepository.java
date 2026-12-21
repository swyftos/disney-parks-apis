package co.ujet.android.data.repository;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.a;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.CollectionUtil;
import co.ujet.android.common.util.Predicate;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.graffiti.BitmapListener;
import co.ujet.android.commons.libs.graffiti.Graffiti;
import co.ujet.android.commons.libs.uson.Uson;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.factory.SmartActionsFactory;
import co.ujet.android.smartaction.helper.SmartActionHelper;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.presession.PhotoPreSessionSmartAction;
import co.ujet.android.smartaction.presession.VideoPreSessionSmartAction;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/data/repository/UploadRepository;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nUploadRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UploadRepository.kt\nco/ujet/android/data/repository/UploadRepository\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,737:1\n37#2,2:738\n*S KotlinDebug\n*F\n+ 1 UploadRepository.kt\nco/ujet/android/data/repository/UploadRepository\n*L\n663#1:738,2\n*E\n"})
public final class UploadRepository {
    public static WeakReference g;
    public final Context a;
    public final SharedPreferences b;
    public final LocalRepository c;
    public final ApiManager d;
    public final Uson e;
    public final ArrayList f;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lco/ujet/android/data/repository/UploadRepository$Companion;", "", "", "IMAGE_DESIRED_SIZE", "I", "", "KEY", "Ljava/lang/String;", "MAX_MEDIA_ALLOWED", "", "MAX_MEDIA_FILE_SIZE", "J", "MAX_PHOTOS_ALLOWED", "NEXT_ID_KEY", "SESSION_ID_KEY", "THUMBNAIL_DESIRED_SIZE", "Ljava/lang/ref/WeakReference;", "Lco/ujet/android/data/repository/UploadRepository;", "reference", "Ljava/lang/ref/WeakReference;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public UploadRepository(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.a = applicationContext;
        this.e = new Uson();
        this.f = new ArrayList();
        String str = Configuration.Companion.a().a;
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        this.c = localRepository;
        this.d = Injection.a(context);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        SharedPreferences sharedPreferences = context.getSharedPreferences(a.a(new Object[]{str}, 1, "co.ujet.android.preferences.%s", "format(...)"), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        this.b = sharedPreferences;
    }

    public final int a(Intent intent, final int i) throws Throwable {
        Integer numValueOf;
        ClipData.Item itemAt;
        if (intent == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        if (intent.getClipData() != null) {
            List listListOf = CollectionsKt.listOf(new MediaFile.Status[]{MediaFile.Status.Selected, MediaFile.Status.Pending});
            MediaFile.Type type = MediaFile.Type.Photo;
            c();
            int size = i - a(listListOf, type).size();
            ClipData clipData = intent.getClipData();
            int iMin = (int) Math.min(clipData != null ? clipData.getItemCount() : 0.0d, size);
            for (int i2 = 0; i2 < iMin; i2++) {
                final int iA = a();
                ClipData clipData2 = intent.getClipData();
                if (clipData2 != null && (itemAt = clipData2.getItemAt(i2)) != null) {
                    final Uri uri = itemAt.getUri();
                    Graffiti.INSTANCE.with(this.a).from(uri).diskCache(false).resize(960, 960).get(new BitmapListener() { // from class: co.ujet.android.data.repository.UploadRepository$convertOriginalImage$1
                        @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
                        public final void onFailed() {
                            SmartActionManager.i();
                        }

                        @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
                        public final void onReady(Bitmap bitmap) throws Throwable {
                            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                            File cacheDir = this.a.a.getCacheDir();
                            UploadRepository uploadRepository = this.a;
                            int i3 = iA;
                            uploadRepository.getClass();
                            String strSaveTempImage = FileUtil.saveTempImage(cacheDir, UploadRepository.a(i3), bitmap);
                            Logger.b("converted original image %s", strSaveTempImage);
                            if (strSaveTempImage == null) {
                                SmartActionManager.i();
                            } else {
                                this.a.a(strSaveTempImage, this.a.a(uri), iA, MediaFile.Type.Photo, i, false);
                            }
                        }
                    });
                }
                arrayList.add(Integer.valueOf(iA));
            }
        } else {
            if (intent.getData() != null) {
                final int iA2 = a();
                final Uri data = intent.getData();
                Graffiti.INSTANCE.with(this.a).from(data).diskCache(false).resize(960, 960).get(new BitmapListener() { // from class: co.ujet.android.data.repository.UploadRepository$convertOriginalImage$1
                    @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
                    public final void onFailed() {
                        SmartActionManager.i();
                    }

                    @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
                    public final void onReady(Bitmap bitmap) throws Throwable {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        File cacheDir = this.a.a.getCacheDir();
                        UploadRepository uploadRepository = this.a;
                        int i3 = iA2;
                        uploadRepository.getClass();
                        String strSaveTempImage = FileUtil.saveTempImage(cacheDir, UploadRepository.a(i3), bitmap);
                        Logger.b("converted original image %s", strSaveTempImage);
                        if (strSaveTempImage == null) {
                            SmartActionManager.i();
                        } else {
                            this.a.a(strSaveTempImage, this.a.a(data), iA2, MediaFile.Type.Photo, i, false);
                        }
                    }
                });
                numValueOf = Integer.valueOf(iA2);
            } else if (intent.getExtras() != null) {
                Bundle extras = intent.getExtras();
                Object obj = extras != null ? extras.get("data") : null;
                if (obj instanceof Bitmap) {
                    int iA3 = a();
                    String strSaveTempImage = FileUtil.saveTempImage(this.a.getCacheDir(), a(iA3), (Bitmap) obj);
                    if (strSaveTempImage == null) {
                        SmartActionManager.i();
                    } else {
                        a(strSaveTempImage, null, iA3, MediaFile.Type.Photo, i, false);
                    }
                    numValueOf = Integer.valueOf(iA3);
                }
            }
            arrayList.add(numValueOf);
        }
        return arrayList.size();
    }

    public final long b(List list) {
        Intrinsics.checkNotNullParameter(list, "statuses");
        return 18000000 - c(list);
    }

    public final long c(List list) {
        Intrinsics.checkNotNullParameter(list, "statuses");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(a((MediaFile.Status) it.next()));
        }
        long fileSize = 0;
        for (Object obj : arrayList) {
            Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
            fileSize += FileUtil.getFileSize(((MediaFile) obj).getFilename());
        }
        return fileSize;
    }

    public final void d() {
        synchronized (this.f) {
            if (this.f.isEmpty()) {
                this.b.edit().remove("co.ujet.android.upload.repository").apply();
                return;
            }
            String json = this.e.toJson(this.f.toArray(new MediaFile[0]), MediaFile[].class);
            Intrinsics.checkNotNullExpressionValue(json, "uson.toJson(\n           …:class.java\n            )");
            Logger.b(json, new Object[0]);
            if (!this.b.edit().putString("co.ujet.android.upload.repository", json).commit()) {
                this.b.edit().putString("co.ujet.android.upload.repository", json).apply();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static String b(int i) {
        return "photo_tn_" + i + "_";
    }

    public final MediaFile c(int i) {
        MediaFile mediaFile;
        c();
        int size = this.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            Integer localId = ((MediaFile) this.f.get(i2)).getLocalId();
            if (localId != null && localId.intValue() == i) {
                Object obj = this.f.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles[mediaIndex]");
                a((MediaFile) obj);
                mediaFile = (MediaFile) this.f.remove(i2);
                d();
                return mediaFile;
            }
        }
        mediaFile = null;
        d();
        return mediaFile;
    }

    public final void b() {
        c();
        for (Object obj : this.f) {
            Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
            a((MediaFile) obj);
        }
        this.f.clear();
        d();
        this.b.edit().remove("co.ujet.android.upload.repository.next.id").apply();
        this.b.edit().remove("co.ujet.android.upload.repository.session.id").apply();
    }

    public final void c() {
        MediaFile[] mediaFileArr;
        synchronized (this.f) {
            try {
                if (this.f.isEmpty() && (mediaFileArr = (MediaFile[]) this.e.fromJson(this.b.getString("co.ujet.android.upload.repository", null), MediaFile[].class)) != null) {
                    this.f.addAll(CollectionsKt.listOf(Arrays.copyOf(mediaFileArr, mediaFileArr.length)));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(MediaFile.Status status) {
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        c();
        Iterator it = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "mediaFiles.iterator()");
        while (it.hasNext()) {
            MediaFile mediaFile = (MediaFile) it.next();
            if (mediaFile.getStatus() == status) {
                a(mediaFile);
                it.remove();
            }
        }
        d();
    }

    public final void b(MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        c();
        for (Object obj : this.f) {
            Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
            MediaFile mediaFile2 = (MediaFile) obj;
            if (Intrinsics.areEqual(mediaFile.getLocalId(), mediaFile2.getLocalId())) {
                mediaFile2.setStatus(MediaFile.Status.Failed);
            }
        }
        d();
    }

    public final void a(String str, String str2, boolean z, TaskCallback taskCallback) throws Throwable {
        Intrinsics.checkNotNullParameter(taskCallback, "callback");
        if (str != null) {
            try {
                if (str.length() != 0) {
                    File file = new File(str);
                    if (!file.isFile()) {
                        taskCallback.onTaskFailure();
                        return;
                    }
                    String strSaveTempImage = null;
                    Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(file, new Size(960, 960), null);
                    int iA = a();
                    if (bitmapCreateVideoThumbnail != null) {
                        strSaveTempImage = FileUtil.saveTempImage(this.a.getCacheDir(), "video_tn_" + iA + "_", bitmapCreateVideoThumbnail);
                        bitmapCreateVideoThumbnail.recycle();
                    } else {
                        Logger.f("Couldn't make video thumbnail", new Object[0]);
                    }
                    String str3 = strSaveTempImage;
                    MediaFile.Companion companion = MediaFile.INSTANCE;
                    MediaFile.Type type = MediaFile.Type.Video;
                    MediaFile mediaFileCreate = companion.create(iA, type, MediaFile.Status.Selected, str, str2, str3);
                    SmartActionManager.a(type, z, mediaFileCreate);
                    Intrinsics.checkNotNullParameter(mediaFileCreate, "media");
                    c();
                    this.f.add(mediaFileCreate);
                    d();
                    taskCallback.onTaskSuccess(Integer.valueOf(iA));
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        taskCallback.onTaskFailure();
    }

    public final void a(final String str, final String str2, final int i, final MediaFile.Type type, final int i2, final boolean z) {
        Graffiti.INSTANCE.with(this.a).from(str).diskCache(false).resize(480, 480).get(new BitmapListener() { // from class: co.ujet.android.data.repository.UploadRepository$convertThumbnail$1
            @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
            public final void onFailed() {
                FileUtil.removeFile(str);
                SmartActionManager.i();
            }

            @Override // co.ujet.android.commons.libs.graffiti.BitmapListener
            public final void onReady(Bitmap bitmap) throws Throwable {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                File cacheDir = this.a.a.getCacheDir();
                UploadRepository uploadRepository = this.a;
                int i3 = i;
                uploadRepository.getClass();
                String strSaveTempImage = FileUtil.saveTempImage(cacheDir, UploadRepository.b(i3), bitmap);
                Logger.b("converted thumbnail %s", strSaveTempImage);
                if (strSaveTempImage == null) {
                    SmartActionManager.i();
                } else {
                    this.a.a(str, str2, strSaveTempImage, i, type, i2, z);
                }
            }
        });
    }

    public final void a(String str, String str2, String str3, int i, final MediaFile.Type type, final int i2, final boolean z) {
        final MediaFile mediaFileCreate = MediaFile.INSTANCE.create(i, type, MediaFile.Status.Selected, str, str2, str3);
        MainLooper.post(new Runnable() { // from class: co.ujet.android.data.repository.UploadRepository$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                UploadRepository.a(type, i2, this, mediaFileCreate, z);
            }
        });
    }

    public static final void a(MediaFile.Type type, int i, UploadRepository uploadRepository, MediaFile mediaFile, boolean z) {
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(uploadRepository, "this$0");
        Intrinsics.checkNotNullParameter(mediaFile, "$mediaFile");
        MediaFile.Type type2 = MediaFile.Type.Photo;
        if (type == type2 && i <= uploadRepository.a(MediaFile.Status.Selected, type2).size()) {
            uploadRepository.a(mediaFile);
            SmartActionManager.i();
            return;
        }
        uploadRepository.getClass();
        Intrinsics.checkNotNullParameter(mediaFile, "media");
        uploadRepository.c();
        uploadRepository.f.add(mediaFile);
        uploadRepository.d();
        MediaFile.Status status = MediaFile.Status.Selected;
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        Intrinsics.checkNotNullParameter(type, "type");
        uploadRepository.c();
        Logger.b("set bitmap [%d] photos", Integer.valueOf(uploadRepository.a(status, type).size()));
        SmartActionManager.i();
        SmartActionManager.a(type, z, mediaFile);
    }

    public final ArrayList a(final MediaFile.Status status) {
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        c();
        ArrayList arrayListA = CollectionUtil.a(this.f, new Predicate() { // from class: co.ujet.android.data.repository.UploadRepository$$ExternalSyntheticLambda0
            @Override // co.ujet.android.common.util.Predicate
            public final boolean a(Object obj) {
                return UploadRepository.a(status, (MediaFile) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(arrayListA, "filter(\n            medi…tus() == status\n        }");
        return arrayListA;
    }

    public final ArrayList a(final MediaFile.Status status, final MediaFile.Type type) {
        Intrinsics.checkNotNullParameter(status, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        Intrinsics.checkNotNullParameter(type, "type");
        c();
        ArrayList arrayListA = CollectionUtil.a(this.f, new Predicate() { // from class: co.ujet.android.data.repository.UploadRepository$$ExternalSyntheticLambda2
            @Override // co.ujet.android.common.util.Predicate
            public final boolean a(Object obj) {
                return UploadRepository.a(status, type, (MediaFile) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(arrayListA, "filter(\n            medi…le.type == type\n        }");
        return arrayListA;
    }

    public final ArrayList a(final List list) {
        Intrinsics.checkNotNullParameter(list, "statuses");
        c();
        ArrayList arrayListA = CollectionUtil.a(this.f, new Predicate() { // from class: co.ujet.android.data.repository.UploadRepository$$ExternalSyntheticLambda5
            @Override // co.ujet.android.common.util.Predicate
            public final boolean a(Object obj) {
                return UploadRepository.a(list, (MediaFile) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(arrayListA, "filter(\n            medi…le.getStatus())\n        }");
        return arrayListA;
    }

    public final ArrayList a(final List list, final MediaFile.Type type) {
        Intrinsics.checkNotNullParameter(list, "statuses");
        Intrinsics.checkNotNullParameter(type, "type");
        c();
        ArrayList arrayListA = CollectionUtil.a(this.f, new Predicate() { // from class: co.ujet.android.data.repository.UploadRepository$$ExternalSyntheticLambda3
            @Override // co.ujet.android.common.util.Predicate
            public final boolean a(Object obj) {
                return UploadRepository.a(list, type, (MediaFile) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(arrayListA, "filter(\n            medi…le.type == type\n        }");
        return arrayListA;
    }

    public static final boolean a(List list, MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(list, "$statuses");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        return list.contains(mediaFile.getStatus());
    }

    public static final boolean a(List list, MediaFile.Type type, MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(list, "$statuses");
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        return list.contains(mediaFile.getStatus()) && mediaFile.getType() == type;
    }

    public static final boolean a(MediaFile.Status status, MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(status, "$status");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        return mediaFile.getStatus() == status;
    }

    public static final boolean a(MediaFile.Status status, MediaFile.Type type, MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(status, "$status");
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        return mediaFile.getStatus() == status && mediaFile.getType() == type;
    }

    public final MediaFile a(Integer num) {
        c();
        synchronized (this.f) {
            for (Object obj : this.f) {
                Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
                MediaFile mediaFile = (MediaFile) obj;
                if (mediaFile.getMediaId() != null && Intrinsics.areEqual(mediaFile.getMediaId(), num)) {
                    return mediaFile;
                }
            }
            return null;
        }
    }

    public final int a() {
        int i;
        do {
            i = this.b.getInt("co.ujet.android.upload.repository.next.id", 0) + 1;
        } while (!this.b.edit().putInt("co.ujet.android.upload.repository.next.id", i).commit());
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    public final String a(Uri uri) {
        Uri uri2;
        String string;
        if (Intrinsics.areEqual(uri != null ? uri.getScheme() : null, MessagingConstants.ContentCard.UIKeys.CONTENT)) {
            uri2 = uri;
            Cursor cursorQuery = this.a.getContentResolver().query(uri2, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    } else {
                        string = null;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursorQuery, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                string = null;
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, (Throwable) null);
            }
        } else {
            uri2 = uri;
            string = null;
        }
        if (string != null && string.length() != 0) {
            return string;
        }
        String path = uri2 != null ? uri2.getPath() : null;
        int iLastIndexOf$default = path != null ? StringsKt.lastIndexOf$default(path, '/', 0, false, 6, (Object) null) : -1;
        if (iLastIndexOf$default == -1) {
            return path;
        }
        if (path == null) {
            return null;
        }
        String strSubstring = path.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final int a(final MediaFile.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return CollectionUtil.a(this.f, new Predicate() { // from class: co.ujet.android.data.repository.UploadRepository$$ExternalSyntheticLambda4
            @Override // co.ujet.android.common.util.Predicate
            public final boolean a(Object obj) {
                return UploadRepository.a(type, (MediaFile) obj);
            }
        }).size();
    }

    public static final boolean a(MediaFile.Type type, MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(type, "$type");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        return mediaFile.getType() == type;
    }

    public static String a(int i) {
        return "photo_" + i + "_";
    }

    public final void a(MediaFile mediaFile) {
        File cacheDir = this.a.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "context.cacheDir");
        if (FileUtil.isFileInDir(mediaFile.getFilename(), cacheDir)) {
            FileUtil.removeFile(mediaFile.getFilename());
        }
        if (FileUtil.isFileInDir(mediaFile.getThumbnailFilename(), cacheDir)) {
            FileUtil.removeFile(mediaFile.getThumbnailFilename());
        }
        Lazy lazy = SmartActionManager.a;
        Intrinsics.checkNotNullParameter(mediaFile, "media");
        MediaFile.Type type = mediaFile.getType();
        int i = type == null ? -1 : SmartActionManager.WhenMappings.a[type.ordinal()];
        if (i == 1) {
            SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
            Intrinsics.checkNotNullParameter(PhotoPreSessionSmartAction.class, "clazz");
            Object obj = SmartActionsFactory.b.get(PhotoPreSessionSmartAction.class);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
            PhotoPreSessionSmartAction photoPreSessionSmartAction = (PhotoPreSessionSmartAction) ((PreSessionSmartAction) obj);
            photoPreSessionSmartAction.a(CollectionsKt.listOf(mediaFile));
            Intrinsics.checkNotNullParameter(photoPreSessionSmartAction, "smartAction");
            SmartActionManager.b(photoPreSessionSmartAction);
            return;
        }
        if (i != 2) {
            return;
        }
        SmartActionsFactory smartActionsFactory2 = SmartActionsFactory.a;
        Intrinsics.checkNotNullParameter(VideoPreSessionSmartAction.class, "clazz");
        Object obj2 = SmartActionsFactory.b.get(VideoPreSessionSmartAction.class);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type T of co.ujet.android.smartaction.factory.SmartActionsFactory.getInstance");
        VideoPreSessionSmartAction videoPreSessionSmartAction = (VideoPreSessionSmartAction) ((PreSessionSmartAction) obj2);
        videoPreSessionSmartAction.a(CollectionsKt.listOf(mediaFile));
        Intrinsics.checkNotNullParameter(videoPreSessionSmartAction, "smartAction");
        SmartActionManager.b(videoPreSessionSmartAction);
    }

    public final void a(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "smartActionType");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS);
        if (!this.c.isOngoingSmartActionAgentRequest()) {
            SmartActionHelper.a(this.d, this.c, str, str2, i);
        } else {
            if (Intrinsics.areEqual(str2, "finished")) {
                return;
            }
            SmartActionHelper.a(this.d, this.c, str, str2);
        }
    }
}
