package com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.MediaStore;
import androidx.core.content.b;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.a0;
import okio.f;
import org.jetbrains.annotations.NotNull;
import vk.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J-\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManagerImpl;", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/io/File;", "fileCache", "", "fileName", "fileType", "", "saveMedia", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)V", "saveLegacySDKVersions", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "Landroid/net/Uri;", "getStorageContentUri", "(Ljava/lang/String;)Landroid/net/Uri;", "getRelativePath", "(Ljava/lang/String;)Ljava/lang/String;", "fileToShare", "contentText", "Landroid/content/Intent;", "createSortIntent", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "", "saveFile", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopasscommons/ext/m;", "Landroid/graphics/Bitmap;", "image", "getFileFromImage", "(Landroid/graphics/Bitmap;)Lcom/disney/wdpro/photopasscommons/ext/m;", "getShareIntentFromFile", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileManagerImpl.kt\ncom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,166:1\n295#2,2:167\n1#3:169\n37#4,2:170\n*S KotlinDebug\n*F\n+ 1 FileManagerImpl.kt\ncom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManagerImpl\n*L\n147#1:167,2\n155#1:170,2\n*E\n"})
public final class FileManagerImpl implements FileManager {

    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String AR_PLUS_DIRECTORY_IMAGES = Environment.DIRECTORY_PICTURES + "/Disney PhotoPass Lenses";

    @NotNull
    private static final String AR_PLUS_DIRECTORY_VIDEOS = Environment.DIRECTORY_MOVIES + "/Disney PhotoPass Lenses";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManagerImpl$Companion;", "", "<init>", "()V", "AR_PLUS_DIRECTORY_IMAGES", "", "getAR_PLUS_DIRECTORY_IMAGES", "()Ljava/lang/String;", "AR_PLUS_DIRECTORY_VIDEOS", "getAR_PLUS_DIRECTORY_VIDEOS", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getAR_PLUS_DIRECTORY_IMAGES() {
            return FileManagerImpl.AR_PLUS_DIRECTORY_IMAGES;
        }

        @NotNull
        public final String getAR_PLUS_DIRECTORY_VIDEOS() {
            return FileManagerImpl.AR_PLUS_DIRECTORY_VIDEOS;
        }

        private Companion() {
        }
    }

    @Inject
    public FileManagerImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final Intent createSortIntent(File fileToShare, String fileType, String contentText) {
        Intent intentShareMedia;
        Object next;
        String str;
        Context context = this.context;
        Uri uriForFile = b.getUriForFile(context, context.getPackageName(), fileToShare);
        Intrinsics.checkNotNull(uriForFile);
        Intent intentShareMedia2 = PhotoPassExtensionsUtils.getIntentShareMedia(uriForFile, fileType, contentText);
        List<ResolveInfo> listQueryIntentActivities = this.context.getPackageManager().queryIntentActivities(intentShareMedia2, 65536);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        if (listQueryIntentActivities.isEmpty()) {
            return intentShareMedia2;
        }
        Iterator<T> it = listQueryIntentActivities.iterator();
        do {
            intentShareMedia = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str = ((ResolveInfo) next).activityInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(str, "packageName");
        } while (!StringsKt.contains$default(str, PhotoPassExtensionsUtils.SNAPCHAT_PACKAGE, false, 2, (Object) null));
        ResolveInfo resolveInfo = (ResolveInfo) next;
        if (resolveInfo != null) {
            intentShareMedia = PhotoPassExtensionsUtils.getIntentShareMedia(uriForFile, fileType, contentText);
            intentShareMedia.setPackage(resolveInfo.activityInfo.packageName);
        }
        Intent intentCreateChooser = Intent.createChooser(intentShareMedia2, "");
        if (intentShareMedia != null) {
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) CollectionsKt.mutableListOf(new Intent[]{intentShareMedia}).toArray(new Parcelable[0]));
        }
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "apply(...)");
        return intentCreateChooser;
    }

    private final String getRelativePath(String mimeType) {
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            return AR_PLUS_DIRECTORY_IMAGES;
        }
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4)) {
            return AR_PLUS_DIRECTORY_VIDEOS;
        }
        throw new IllegalArgumentException("Cannot insert media with type [" + mimeType + "]");
    }

    private final Uri getStorageContentUri(String mimeType) {
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            Uri contentUri = PhotoPassExtensionsUtils.isSDK29OrAbove() ? MediaStore.Images.Media.getContentUri("external_primary") : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNull(contentUri);
            return contentUri;
        }
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4)) {
            Uri contentUri2 = PhotoPassExtensionsUtils.isSDK29OrAbove() ? MediaStore.Video.Media.getContentUri("external_primary") : MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Intrinsics.checkNotNull(contentUri2);
            return contentUri2;
        }
        throw new IllegalArgumentException("Cannot insert media with type [" + mimeType + "]");
    }

    private final void saveLegacySDKVersions(File fileCache, String fileName, String fileType) {
        String absolutePath = Environment.getExternalStoragePublicDirectory(getRelativePath(fileType)).getAbsolutePath();
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(absolutePath, fileName);
        f fVarB = a0.b(a0.g(file2, false, 1, (Object) null));
        fVarB.k1(a0.i(fileCache));
        fVarB.close();
        MediaScannerConnection.scanFile(this.context, new String[]{file2.getAbsolutePath()}, new String[]{fileType}, null);
    }

    private final void saveMedia(File fileCache, String fileName, String fileType) throws FileNotFoundException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", fileName);
        contentValues.put("relative_path", getRelativePath(fileType));
        contentValues.put("mime_type", fileType);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = this.context.getContentResolver().insert(getStorageContentUri(fileType), contentValues);
        if (uriInsert != null) {
            OutputStream outputStreamOpenOutputStream = this.context.getContentResolver().openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream != null) {
                try {
                    f fVarB = a0.b(a0.f(outputStreamOpenOutputStream));
                    fVarB.k1(a0.i(fileCache));
                    fVarB.close();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            }
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            this.context.getContentResolver().update(uriInsert, contentValues, null, null);
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager
    @NotNull
    public m<File> getFileFromImage(@NotNull Bitmap image) {
        Intrinsics.checkNotNullParameter(image, "image");
        try {
            return new m.c(a.a(this.context, image));
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager
    @NotNull
    public m<Intent> getShareIntentFromFile(@NotNull File fileToShare, @NotNull String fileType, @NotNull String contentText) {
        Intrinsics.checkNotNullParameter(fileToShare, "fileToShare");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        try {
            return new m.c(createSortIntent(fileToShare, fileType, contentText));
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager
    @NotNull
    public m<Boolean> saveFile(@NotNull File fileCache, @NotNull String fileType, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileCache, "fileCache");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            if (PhotoPassExtensionsUtils.isSDK29OrAbove()) {
                saveMedia(fileCache, fileName, fileType);
            } else {
                saveLegacySDKVersions(fileCache, fileName, fileType);
            }
            return new m.c(Boolean.TRUE);
        } catch (Throwable th) {
            th.getMessage();
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }
}
