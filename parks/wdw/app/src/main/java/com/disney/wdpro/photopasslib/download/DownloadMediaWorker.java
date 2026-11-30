package com.disney.wdpro.photopasslib.download;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Size;
import androidx.core.app.NotificationCompat;
import androidx.core.content.a;
import androidx.core.content.b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import com.disney.wdpro.commons.utils.o;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaWorker;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import com.disney.wdpro.photopasslib.util.FaceDetectionHelper;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.squareup.picasso.MemoryPolicy;
import com.squareup.picasso.Picasso;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.a0;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0014J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010 \u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b \u0010!J3\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010\"\u001a\u00020\r2\b\b\u0002\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020\n2\b\b\u0002\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u0002022\b\b\u0002\u00101\u001a\u00020\rH\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020(2\u0006\u0010+\u001a\u00020\n2\u0006\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b5\u0010*J\u0010\u00106\u001a\u000202H\u0096@¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010@\u001a\n ?*\u0004\u0018\u00010>0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/photopasslib/download/DownloadMediaWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;", "mediaWorker", "Landroid/net/Uri;", "downloadMedia", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mediaUrl", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "fileName", "downloadLegacySDKVersions", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRelativePath", "(Ljava/lang/String;)Ljava/lang/String;", "getStorageContentUri", "(Ljava/lang/String;)Landroid/net/Uri;", "getMimeTypeExtension", "contentUri", "", "captureDate", "", "savePicture", "(Landroid/net/Uri;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeCaptureExifDate", "(Landroid/net/Uri;J)V", "saveVideo", "(Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "title", "content", "uri", "showNotification", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaWorker;)V", "notificationUrl", "Landroid/graphics/Bitmap;", "getPhotoThumbnail", "(Landroid/net/Uri;Ljava/lang/String;)Landroid/graphics/Bitmap;", "url", "getCustomThumbnail", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "progress", "showProgressPercentage", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "error", "Landroidx/work/z$a;", "showGenericFailure", "(Ljava/lang/String;)Landroidx/work/z$a;", "getCroppedThumbnail", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroidx/work/WorkerParameters;", "getParams", "()Landroidx/work/WorkerParameters;", "Landroid/content/ContentResolver;", "kotlin.jvm.PlatformType", "contentResolver", "Landroid/content/ContentResolver;", "mediaContentUri", "Landroid/net/Uri;", "mediaData", "Ljava/lang/String;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nDownloadMediaWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadMediaWorker.kt\ncom/disney/wdpro/photopasslib/download/DownloadMediaWorker\n+ 2 Data.kt\nandroidx/work/DataKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,419:1\n31#2,5:420\n31#2,5:426\n31#2,5:431\n1#3:425\n*S KotlinDebug\n*F\n+ 1 DownloadMediaWorker.kt\ncom/disney/wdpro/photopasslib/download/DownloadMediaWorker\n*L\n101#1:420,5\n403#1:426,5\n409#1:431,5\n*E\n"})
public final class DownloadMediaWorker extends CoroutineWorker {

    @NotNull
    public static final String DOWNLOAD_DONE_KEY = "DONE_KEY";

    @NotNull
    public static final String DOWNLOAD_ERROR_KEY = "ERROR_KEY";

    @NotNull
    public static final String DOWNLOAD_PROGRESS_KEY = "PROGRESS_KEY";

    @NotNull
    public static final String MEDIA_WORKER_KEY = "MEDIA_ITEM_UI_KEY";
    public static final int PHOTO_THUMBNAIL_HALF = 2;
    public static final int PHOTO_THUMBNAIL_QUARTER_HEIGHT = 4;
    public static final int PHOTO_THUMBNAIL_THIRD_HEIGHT = 3;
    private final ContentResolver contentResolver;

    @NotNull
    private final Context context;

    @Nullable
    private Uri mediaContentUri;

    @NotNull
    private final String mediaData;

    @NotNull
    private final WorkerParameters params;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String UNDERSCORE = "_";

    @NotNull
    private static final String CUSTOM_DIRECTORY_IMAGES = Environment.DIRECTORY_PICTURES + "/Disney";

    @NotNull
    private static final String CUSTOM_DIRECTORY_VIDEOS = Environment.DIRECTORY_MOVIES + "/Disney";
    private static final int NOTIFICATION_PICTURE_WIDTH = (int) (((float) 256) * Resources.getSystem().getDisplayMetrics().density);
    private static final int NOTIFICATION_PICTURE_HEIGHT = (int) (((float) 128) * Resources.getSystem().getDisplayMetrics().density);

    @NotNull
    private static final PointF NOTIFICATION_ZERO_FACE_DETECTED = new PointF(0.0f, 0.0f);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopasslib/download/DownloadMediaWorker$Companion;", "", "<init>", "()V", "MEDIA_WORKER_KEY", "", "DOWNLOAD_PROGRESS_KEY", "DOWNLOAD_DONE_KEY", "DOWNLOAD_ERROR_KEY", "PHOTO_THUMBNAIL_HALF", "", "PHOTO_THUMBNAIL_THIRD_HEIGHT", "PHOTO_THUMBNAIL_QUARTER_HEIGHT", "UNDERSCORE", "getUNDERSCORE", "()Ljava/lang/String;", "CUSTOM_DIRECTORY_IMAGES", "getCUSTOM_DIRECTORY_IMAGES", "CUSTOM_DIRECTORY_VIDEOS", "getCUSTOM_DIRECTORY_VIDEOS", "NOTIFICATION_PICTURE_WIDTH", "getNOTIFICATION_PICTURE_WIDTH", "()I", "NOTIFICATION_PICTURE_HEIGHT", "getNOTIFICATION_PICTURE_HEIGHT", "NOTIFICATION_ZERO_FACE_DETECTED", "Landroid/graphics/PointF;", "getNOTIFICATION_ZERO_FACE_DETECTED", "()Landroid/graphics/PointF;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getCUSTOM_DIRECTORY_IMAGES() {
            return DownloadMediaWorker.CUSTOM_DIRECTORY_IMAGES;
        }

        @NotNull
        public final String getCUSTOM_DIRECTORY_VIDEOS() {
            return DownloadMediaWorker.CUSTOM_DIRECTORY_VIDEOS;
        }

        public final int getNOTIFICATION_PICTURE_HEIGHT() {
            return DownloadMediaWorker.NOTIFICATION_PICTURE_HEIGHT;
        }

        public final int getNOTIFICATION_PICTURE_WIDTH() {
            return DownloadMediaWorker.NOTIFICATION_PICTURE_WIDTH;
        }

        @NotNull
        public final PointF getNOTIFICATION_ZERO_FACE_DETECTED() {
            return DownloadMediaWorker.NOTIFICATION_ZERO_FACE_DETECTED;
        }

        @NotNull
        public final String getUNDERSCORE() {
            return DownloadMediaWorker.UNDERSCORE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.download.DownloadMediaWorker$doWork$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.download.DownloadMediaWorker", f = "DownloadMediaWorker.kt", i = {}, l = {84}, m = "doWork", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadMediaWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.download.DownloadMediaWorker$downloadLegacySDKVersions$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.download.DownloadMediaWorker", f = "DownloadMediaWorker.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {192, 196, 216}, m = "downloadLegacySDKVersions", n = {"mediaUrl", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "fileName", "mediaWorker", "dirType", "path", "folderDir", "mediaFile", "response", "mediaUrl", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "fileName", "mediaWorker", "dirType", "path", "folderDir", "mediaFile", "response", "sink", "it", "$i$a$-let-DownloadMediaWorker$downloadLegacySDKVersions$2", "mediaUrl", PhotoPassNewRelic.DownloadMetrics.MIME_TYPE, "fileName", "mediaWorker", "dirType", "path", "folderDir", "mediaFile", "response", "sink"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"}, v = 1)
    static final class C00631 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C00631(Continuation<? super C00631> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadMediaWorker.this.downloadLegacySDKVersions(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.download.DownloadMediaWorker$downloadMedia$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.download.DownloadMediaWorker", f = "DownloadMediaWorker.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {140, 142, 143, 157}, m = "downloadMedia", n = {"mediaWorker", "mediaTaken", "contentValues", "it", "$i$a$-let-DownloadMediaWorker$downloadMedia$2", "mediaWorker", "mediaTaken", "contentValues", "it", "$i$a$-let-DownloadMediaWorker$downloadMedia$2", "mediaWorker", "mediaTaken", "contentValues", "it", "$i$a$-let-DownloadMediaWorker$downloadMedia$2", "mediaWorker", "mediaTaken", "contentValues", "it", "$i$a$-let-DownloadMediaWorker$downloadMedia$2"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
    static final class C00641 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00641(Continuation<? super C00641> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadMediaWorker.this.downloadMedia(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.download.DownloadMediaWorker$savePicture$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.download.DownloadMediaWorker", f = "DownloadMediaWorker.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {259, 270}, m = "savePicture", n = {"contentUri", "mediaUrl", "captureDate", "contentUri", "mediaUrl", "imageBitmap", "outputStream", "captureDate", "$i$a$-use-DownloadMediaWorker$savePicture$2"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$4", "J$0", "I$0"}, v = 1)
    static final class C00651 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00651(Continuation<? super C00651> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadMediaWorker.this.savePicture(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.download.DownloadMediaWorker$saveVideo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.download.DownloadMediaWorker", f = "DownloadMediaWorker.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {306, 309, 313}, m = "saveVideo", n = {"contentUri", "mediaUrl", "contentUri", "mediaUrl", "response", "contentUri", "mediaUrl", "response", "outputStream", "sink", "it", "$i$a$-use-DownloadMediaWorker$saveVideo$2", "$i$a$-let-DownloadMediaWorker$saveVideo$2$1"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1"}, v = 1)
    static final class C00661 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00661(Continuation<? super C00661> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadMediaWorker.this.saveVideo(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadMediaWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "params");
        this.context = context;
        this.params = workerParameters;
        this.contentResolver = context.getContentResolver();
        String strG = getInputData().g(MEDIA_WORKER_KEY);
        this.mediaData = strG == null ? "" : strG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x026f, code lost:
    
        if (showProgressPercentage(r5, r3) == r4) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadLegacySDKVersions(String str, String str2, String str3, MediaWorker mediaWorker, Continuation<? super Uri> continuation) throws IOException {
        C00631 c00631;
        String str4;
        File file;
        File file2;
        String str5;
        String str6;
        MediaWorker mediaWorker2;
        Response response;
        String str7;
        f fVarB;
        File file3;
        String str8;
        MediaWorker mediaWorker3;
        BufferedSource bufferedSourceSource;
        f fVar;
        BufferedSource bufferedSource;
        File file4;
        String str9;
        File file5;
        String str10;
        MediaWorker mediaWorker4;
        String str11;
        String str12 = str2;
        if (continuation instanceof C00631) {
            c00631 = (C00631) continuation;
            int i = c00631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00631.label = i - Integer.MIN_VALUE;
            } else {
                c00631 = new C00631(continuation);
            }
        } else {
            c00631 = new C00631(continuation);
        }
        Object obj = c00631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00631.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(str12, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
                str4 = CUSTOM_DIRECTORY_IMAGES;
            } else {
                str4 = Intrinsics.areEqual(str12, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4) ? CUSTOM_DIRECTORY_VIDEOS : Environment.DIRECTORY_PICTURES;
            }
            String absolutePath = Environment.getExternalStoragePublicDirectory(str4).getAbsolutePath();
            file = new File(absolutePath);
            if (!file.exists()) {
                file.mkdirs();
            }
            String mimeTypeExtension = getMimeTypeExtension(str12);
            StringBuilder sb = new StringBuilder();
            str5 = str3;
            sb.append(str5);
            sb.append(".");
            sb.append(mimeTypeExtension);
            file2 = new File(absolutePath, sb.toString());
            OkHttpClient okHttpClient = new OkHttpClient();
            str6 = str;
            Request.Builder builder = new Request.Builder().url(str6).get();
            Response responseExecute = OkHttp3Instrumentation.newCall(okHttpClient, builder == null ? builder.build() : OkHttp3Instrumentation.build(builder)).execute();
            if (!responseExecute.isSuccessful()) {
                throw new RuntimeException("Legacy call: OkHttp failed for some reason");
            }
            long jIntResToLong = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_response_value);
            c00631.L$0 = SpillingKt.nullOutSpilledVariable(str6);
            c00631.L$1 = str12;
            c00631.L$2 = SpillingKt.nullOutSpilledVariable(str5);
            mediaWorker2 = mediaWorker;
            c00631.L$3 = mediaWorker2;
            c00631.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            c00631.L$5 = SpillingKt.nullOutSpilledVariable(absolutePath);
            c00631.L$6 = SpillingKt.nullOutSpilledVariable(file);
            c00631.L$7 = file2;
            c00631.L$8 = responseExecute;
            c00631.label = 1;
            if (showProgressPercentage(jIntResToLong, c00631) != coroutine_suspended) {
                response = responseExecute;
                str7 = absolutePath;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            Response response2 = (Response) c00631.L$8;
            File file6 = (File) c00631.L$7;
            file = (File) c00631.L$6;
            String str13 = (String) c00631.L$5;
            String str14 = (String) c00631.L$4;
            mediaWorker2 = (MediaWorker) c00631.L$3;
            str5 = (String) c00631.L$2;
            String str15 = (String) c00631.L$1;
            String str16 = (String) c00631.L$0;
            ResultKt.throwOnFailure(obj);
            response = response2;
            str4 = str14;
            str12 = str15;
            str6 = str16;
            str7 = str13;
            file2 = file6;
        } else if (i2 == 2) {
            bufferedSource = (BufferedSource) c00631.L$10;
            fVar = (f) c00631.L$9;
            response = (Response) c00631.L$8;
            file4 = (File) c00631.L$7;
            file5 = (File) c00631.L$6;
            str7 = (String) c00631.L$5;
            str11 = (String) c00631.L$4;
            mediaWorker4 = (MediaWorker) c00631.L$3;
            str10 = (String) c00631.L$2;
            str8 = (String) c00631.L$1;
            str9 = (String) c00631.L$0;
            ResultKt.throwOnFailure(obj);
            Boxing.boxLong(fVar.f1(bufferedSource));
            fVarB = fVar;
            str4 = str11;
            mediaWorker3 = mediaWorker4;
            str5 = str10;
            str6 = str9;
            file3 = file5;
            file2 = file4;
            fVarB.close();
            file2.setLastModified(mediaWorker3.getCaptureDate());
            MediaScannerConnection.scanFile(this.context, new String[]{file2.getAbsolutePath()}, new String[]{str8}, null);
            Context context = this.context;
            this.mediaContentUri = b.getUriForFile(context, context.getPackageName(), file2);
            long jIntResToLong2 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_notification_value);
            c00631.L$0 = SpillingKt.nullOutSpilledVariable(str6);
            c00631.L$1 = SpillingKt.nullOutSpilledVariable(str8);
            c00631.L$2 = SpillingKt.nullOutSpilledVariable(str5);
            c00631.L$3 = mediaWorker3;
            c00631.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            c00631.L$5 = SpillingKt.nullOutSpilledVariable(str7);
            c00631.L$6 = SpillingKt.nullOutSpilledVariable(file3);
            c00631.L$7 = SpillingKt.nullOutSpilledVariable(file2);
            c00631.L$8 = SpillingKt.nullOutSpilledVariable(response);
            c00631.L$9 = SpillingKt.nullOutSpilledVariable(fVarB);
            c00631.L$10 = null;
            c00631.label = 3;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaWorker3 = (MediaWorker) c00631.L$3;
            ResultKt.throwOnFailure(obj);
        }
        MediaWorker mediaWorker5 = mediaWorker3;
        Uri uri = this.mediaContentUri;
        if (uri == null) {
            throw new IllegalArgumentException("MediaContentUri from Legacy is null");
        }
        showNotification$default(this, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_download_complete)), null, uri, mediaWorker5, 2, null);
        return this.mediaContentUri;
        fVarB = a0.b(a0.g(file2, false, 1, (Object) null));
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (bufferedSourceSource = responseBodyBody.source()) == null) {
            file3 = file;
            str8 = str12;
            mediaWorker3 = mediaWorker2;
            fVarB.close();
            file2.setLastModified(mediaWorker3.getCaptureDate());
            MediaScannerConnection.scanFile(this.context, new String[]{file2.getAbsolutePath()}, new String[]{str8}, null);
            Context context2 = this.context;
            this.mediaContentUri = b.getUriForFile(context2, context2.getPackageName(), file2);
            long jIntResToLong3 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_notification_value);
            c00631.L$0 = SpillingKt.nullOutSpilledVariable(str6);
            c00631.L$1 = SpillingKt.nullOutSpilledVariable(str8);
            c00631.L$2 = SpillingKt.nullOutSpilledVariable(str5);
            c00631.L$3 = mediaWorker3;
            c00631.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            c00631.L$5 = SpillingKt.nullOutSpilledVariable(str7);
            c00631.L$6 = SpillingKt.nullOutSpilledVariable(file3);
            c00631.L$7 = SpillingKt.nullOutSpilledVariable(file2);
            c00631.L$8 = SpillingKt.nullOutSpilledVariable(response);
            c00631.L$9 = SpillingKt.nullOutSpilledVariable(fVarB);
            c00631.L$10 = null;
            c00631.label = 3;
        } else {
            File file7 = file;
            long jIntResToLong4 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_file_value);
            c00631.L$0 = SpillingKt.nullOutSpilledVariable(str6);
            c00631.L$1 = str12;
            c00631.L$2 = SpillingKt.nullOutSpilledVariable(str5);
            c00631.L$3 = mediaWorker2;
            c00631.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            c00631.L$5 = SpillingKt.nullOutSpilledVariable(str7);
            c00631.L$6 = SpillingKt.nullOutSpilledVariable(file7);
            c00631.L$7 = file2;
            c00631.L$8 = SpillingKt.nullOutSpilledVariable(response);
            c00631.L$9 = fVarB;
            c00631.L$10 = bufferedSourceSource;
            c00631.I$0 = 0;
            c00631.label = 2;
            if (showProgressPercentage(jIntResToLong4, c00631) != coroutine_suspended) {
                str8 = str12;
                fVar = fVarB;
                bufferedSource = bufferedSourceSource;
                file4 = file2;
                str9 = str6;
                file5 = file7;
                str10 = str5;
                mediaWorker4 = mediaWorker2;
                str11 = str4;
                Boxing.boxLong(fVar.f1(bufferedSource));
                fVarB = fVar;
                str4 = str11;
                mediaWorker3 = mediaWorker4;
                str5 = str10;
                str6 = str9;
                file3 = file5;
                file2 = file4;
                fVarB.close();
                file2.setLastModified(mediaWorker3.getCaptureDate());
                MediaScannerConnection.scanFile(this.context, new String[]{file2.getAbsolutePath()}, new String[]{str8}, null);
                Context context3 = this.context;
                this.mediaContentUri = b.getUriForFile(context3, context3.getPackageName(), file2);
                long jIntResToLong5 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_notification_value);
                c00631.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                c00631.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                c00631.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                c00631.L$3 = mediaWorker3;
                c00631.L$4 = SpillingKt.nullOutSpilledVariable(str4);
                c00631.L$5 = SpillingKt.nullOutSpilledVariable(str7);
                c00631.L$6 = SpillingKt.nullOutSpilledVariable(file3);
                c00631.L$7 = SpillingKt.nullOutSpilledVariable(file2);
                c00631.L$8 = SpillingKt.nullOutSpilledVariable(response);
                c00631.L$9 = SpillingKt.nullOutSpilledVariable(fVarB);
                c00631.L$10 = null;
                c00631.label = 3;
            }
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x018a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0153, code lost:
    
        if (savePicture(r1, r2, r3, r5) == r6) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0157, code lost:
    
        r3 = r1;
        r2 = r9;
        r4 = r13;
        r10 = r14;
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x017c, code lost:
    
        if (saveVideo(r1, r2, r5) == r6) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01d4, code lost:
    
        if (showProgressPercentage(r7, r5) == r6) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadMedia(MediaWorker mediaWorker, Continuation<? super Uri> continuation) throws IOException {
        C00641 c00641;
        MediaWorker mediaWorker2;
        String str;
        ContentValues contentValues;
        Uri uri;
        int i;
        Uri uri2;
        MediaWorker mediaWorker3;
        if (continuation instanceof C00641) {
            c00641 = (C00641) continuation;
            int i2 = c00641.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00641.label = i2 - Integer.MIN_VALUE;
            } else {
                c00641 = new C00641(continuation);
            }
        } else {
            c00641 = new C00641(continuation);
        }
        C00641 c00642 = c00641;
        Object obj = c00642.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00642.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            String mimeType = mediaWorker.getMimeType();
            if (!Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
                Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4);
            }
            ContentValues contentValues2 = new ContentValues();
            String mediaId = mediaWorker.getMediaId();
            String str2 = UNDERSCORE;
            String upperCase = mediaWorker.getMediaResolution().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            contentValues2.put("_display_name", mediaId + str2 + upperCase);
            contentValues2.put("relative_path", getRelativePath(mediaWorker.getMimeType()));
            contentValues2.put("mime_type", mediaWorker.getMimeType());
            contentValues2.put("datetaken", Boxing.boxLong(mediaWorker.getCaptureDate()));
            if (PhotoPassExtensionsUtils.isSDK29OrAbove()) {
                contentValues2.put("is_pending", Boxing.boxInt(1));
            }
            Uri uriInsert = this.contentResolver.insert(getStorageContentUri(mediaWorker.getMimeType()), contentValues2);
            this.mediaContentUri = uriInsert;
            if (uriInsert == null) {
                throw new IllegalArgumentException("MediaContentUri is null");
            }
            long jIntResToLong = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_uri_value);
            c00642.L$0 = mediaWorker;
            c00642.L$1 = "datetaken";
            c00642.L$2 = contentValues2;
            c00642.L$3 = uriInsert;
            c00642.I$0 = 0;
            c00642.label = 1;
            if (showProgressPercentage(jIntResToLong, c00642) != coroutine_suspended) {
                mediaWorker2 = mediaWorker;
                str = "datetaken";
                contentValues = contentValues2;
                uri = uriInsert;
                i = 0;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            int i4 = c00642.I$0;
            Uri uri3 = (Uri) c00642.L$3;
            contentValues = (ContentValues) c00642.L$2;
            str = (String) c00642.L$1;
            mediaWorker2 = (MediaWorker) c00642.L$0;
            ResultKt.throwOnFailure(obj);
            i = i4;
            uri = uri3;
        } else if (i3 == 2 || i3 == 3) {
            int i5 = c00642.I$0;
            Uri uri4 = (Uri) c00642.L$3;
            ContentValues contentValues3 = (ContentValues) c00642.L$2;
            String str3 = (String) c00642.L$1;
            MediaWorker mediaWorker4 = (MediaWorker) c00642.L$0;
            ResultKt.throwOnFailure(obj);
            i = i5;
            uri2 = uri4;
            contentValues = contentValues3;
            str = str3;
            mediaWorker3 = mediaWorker4;
            contentValues.clear();
            if (PhotoPassExtensionsUtils.isSDK29OrAbove()) {
                contentValues.put("is_pending", Boxing.boxInt(0));
                contentValues.put(str, Boxing.boxLong(mediaWorker3.getCaptureDate()));
                contentValues.put("date_added", Boxing.boxLong(mediaWorker3.getCaptureDate() / ((long) Constants.MILLIS_PER_SECOND)));
                this.contentResolver.update(uri2, contentValues, null, null);
            }
            long jIntResToLong2 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_notification_value);
            c00642.L$0 = mediaWorker3;
            c00642.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c00642.L$2 = SpillingKt.nullOutSpilledVariable(contentValues);
            c00642.L$3 = uri2;
            c00642.I$0 = i;
            c00642.label = 4;
        } else {
            if (i3 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uri2 = (Uri) c00642.L$3;
            mediaWorker3 = (MediaWorker) c00642.L$0;
            ResultKt.throwOnFailure(obj);
        }
        showNotification$default(this, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_download_complete)), null, uri2, mediaWorker3, 2, null);
        return this.mediaContentUri;
        String mimeType2 = mediaWorker2.getMimeType();
        if (Intrinsics.areEqual(mimeType2, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            String mediaToDownload = mediaWorker2.getMediaToDownload();
            long captureDate = mediaWorker2.getCaptureDate();
            c00642.L$0 = mediaWorker2;
            c00642.L$1 = str;
            c00642.L$2 = contentValues;
            c00642.L$3 = uri;
            c00642.I$0 = i;
            c00642.label = 2;
        } else if (Intrinsics.areEqual(mimeType2, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4)) {
            String mediaToDownload2 = mediaWorker2.getMediaToDownload();
            c00642.L$0 = mediaWorker2;
            c00642.L$1 = str;
            c00642.L$2 = contentValues;
            c00642.L$3 = uri;
            c00642.I$0 = i;
            c00642.label = 3;
        } else {
            uri2 = uri;
            mediaWorker3 = mediaWorker2;
            contentValues.clear();
            if (PhotoPassExtensionsUtils.isSDK29OrAbove()) {
                contentValues.put("is_pending", Boxing.boxInt(0));
                contentValues.put(str, Boxing.boxLong(mediaWorker3.getCaptureDate()));
                contentValues.put("date_added", Boxing.boxLong(mediaWorker3.getCaptureDate() / ((long) Constants.MILLIS_PER_SECOND)));
                this.contentResolver.update(uri2, contentValues, null, null);
            }
            long jIntResToLong3 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_notification_value);
            c00642.L$0 = mediaWorker3;
            c00642.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c00642.L$2 = SpillingKt.nullOutSpilledVariable(contentValues);
            c00642.L$3 = uri2;
            c00642.I$0 = i;
            c00642.label = 4;
        }
        return coroutine_suspended;
    }

    private final Bitmap getCroppedThumbnail(Uri url, String notificationUrl) throws IOException {
        Bitmap photoThumbnail = getPhotoThumbnail(url, notificationUrl);
        return new FaceDetectionHelper().getCroppedThumbnailWithFaces(photoThumbnail, new FaceDetectionHelper().findTotalFaceCenter(photoThumbnail, this.context), 4);
    }

    private final Bitmap getCustomThumbnail(String url) {
        Bitmap bitmapCreateScaledBitmap = Picasso.get().load(url).memoryPolicy(MemoryPolicy.NO_STORE, new MemoryPolicy[0]).get();
        int iMin = Math.min(bitmapCreateScaledBitmap.getWidth() / NOTIFICATION_PICTURE_WIDTH, bitmapCreateScaledBitmap.getHeight() / NOTIFICATION_PICTURE_HEIGHT);
        if (iMin > 1) {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, bitmapCreateScaledBitmap.getWidth() / iMin, bitmapCreateScaledBitmap.getHeight() / iMin, true);
        }
        Intrinsics.checkNotNull(bitmapCreateScaledBitmap);
        return bitmapCreateScaledBitmap;
    }

    private final String getMimeTypeExtension(String mimeType) {
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            return PhotoPassExtensionsUtils.MEDIA_EXTENSION_PHOTO;
        }
        return Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4) ? PhotoPassExtensionsUtils.MEDIA_EXTENSION_VIDEO : "";
    }

    private final Bitmap getPhotoThumbnail(Uri uri, String notificationUrl) throws IOException {
        if (!PhotoPassExtensionsUtils.isSDK29OrAbove()) {
            return getCustomThumbnail(notificationUrl);
        }
        Bitmap bitmapLoadThumbnail = this.contentResolver.loadThumbnail(uri, new Size(NOTIFICATION_PICTURE_WIDTH, NOTIFICATION_PICTURE_HEIGHT), null);
        Intrinsics.checkNotNull(bitmapLoadThumbnail);
        return bitmapLoadThumbnail;
    }

    static /* synthetic */ Bitmap getPhotoThumbnail$default(DownloadMediaWorker downloadMediaWorker, Uri uri, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return downloadMediaWorker.getPhotoThumbnail(uri, str);
    }

    private final String getRelativePath(String mimeType) {
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            return CUSTOM_DIRECTORY_IMAGES;
        }
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4)) {
            return CUSTOM_DIRECTORY_VIDEOS;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x00c4 A[Catch: all -> 0x0044, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:34:0x00c4), top: B:47:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object savePicture(Uri uri, String str, long j, Continuation<? super Unit> continuation) throws FileNotFoundException {
        C00651 c00651;
        Bitmap bitmap;
        OutputStream outputStreamOpenOutputStream;
        Closeable closeable;
        Uri uri2;
        long j2;
        Bitmap bitmap2;
        OutputStream outputStream;
        if (continuation instanceof C00651) {
            c00651 = (C00651) continuation;
            int i = c00651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00651.label = i - Integer.MIN_VALUE;
            } else {
                c00651 = new C00651(continuation);
            }
        } else {
            c00651 = new C00651(continuation);
        }
        Object obj = c00651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00651.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                long jIntResToLong = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_response_value);
                c00651.L$0 = uri;
                c00651.L$1 = str;
                c00651.J$0 = j;
                c00651.label = 1;
                if (showProgressPercentage(jIntResToLong, c00651) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = c00651.J$0;
                outputStream = (OutputStream) c00651.L$4;
                closeable = (Closeable) c00651.L$3;
                bitmap2 = (Bitmap) c00651.L$2;
                uri2 = (Uri) c00651.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (outputStream != null) {
                        Boxing.boxBoolean(bitmap2.compress(Bitmap.CompressFormat.JPEG, 90, outputStream));
                    }
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                    if (j2 > 0) {
                        writeCaptureExifDate(uri2, j2);
                    }
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th2;
                    }
                }
            }
            j = c00651.J$0;
            str = (String) c00651.L$1;
            uri = (Uri) c00651.L$0;
            ResultKt.throwOnFailure(obj);
            if (isStopped()) {
                this.contentResolver.delete(uri, null, null);
            }
            long jIntResToLong2 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_file_value);
            c00651.L$0 = uri;
            c00651.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c00651.L$2 = bitmap;
            c00651.L$3 = outputStreamOpenOutputStream;
            c00651.L$4 = outputStreamOpenOutputStream;
            c00651.J$0 = j;
            c00651.I$0 = 0;
            c00651.label = 2;
            if (showProgressPercentage(jIntResToLong2, c00651) != coroutine_suspended) {
                uri2 = uri;
                j2 = j;
                bitmap2 = bitmap;
                outputStream = outputStreamOpenOutputStream;
                closeable = outputStream;
                if (outputStream != null) {
                    Boxing.boxBoolean(bitmap2.compress(Bitmap.CompressFormat.JPEG, 90, outputStream));
                }
                CloseableKt.closeFinally(closeable, (Throwable) null);
                if (j2 > 0) {
                    writeCaptureExifDate(uri2, j2);
                }
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            closeable = outputStreamOpenOutputStream;
            throw th;
        }
        bitmap = Picasso.get().load(str).get();
        outputStreamOpenOutputStream = this.contentResolver.openOutputStream(uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0130 A[Catch: all -> 0x004d, TryCatch #2 {all -> 0x004d, blocks: (B:14:0x0048, B:45:0x0127, B:47:0x0130, B:52:0x013b), top: B:65:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object saveVideo(Uri uri, String str, Continuation<? super Unit> continuation) throws FileNotFoundException {
        C00661 c00661;
        Uri uri2;
        Response response;
        OutputStream outputStreamOpenOutputStream;
        Closeable closeable;
        f fVarB;
        ResponseBody responseBodyBody;
        BufferedSource bufferedSourceSource;
        Uri uri3;
        f fVar;
        BufferedSource bufferedSource;
        if (continuation instanceof C00661) {
            c00661 = (C00661) continuation;
            int i = c00661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00661.label = i - Integer.MIN_VALUE;
            } else {
                c00661 = new C00661(continuation);
            }
        } else {
            c00661 = new C00661(continuation);
        }
        Object obj = c00661.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00661.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long jIntResToLong = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_stream_value);
            c00661.L$0 = uri;
            c00661.L$1 = str;
            c00661.label = 1;
            if (showProgressPercentage(jIntResToLong, c00661) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bufferedSource = (BufferedSource) c00661.L$6;
                fVar = (f) c00661.L$5;
                closeable = (Closeable) c00661.L$3;
                uri3 = (Uri) c00661.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    fVar.f1(bufferedSource);
                    if (isStopped()) {
                        this.contentResolver.delete(uri3, null, null);
                    }
                    fVarB = fVar;
                    fVarB.close();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th2;
                    }
                }
            }
            response = (Response) c00661.L$2;
            str = (String) c00661.L$1;
            uri2 = (Uri) c00661.L$0;
            ResultKt.throwOnFailure(obj);
            outputStreamOpenOutputStream = this.contentResolver.openOutputStream(uri2);
            if (outputStreamOpenOutputStream != null) {
                try {
                    fVarB = a0.b(a0.f(outputStreamOpenOutputStream));
                    responseBodyBody = response.body();
                    if (responseBodyBody == null && (bufferedSourceSource = responseBodyBody.source()) != null) {
                        long jIntResToLong2 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_file_value);
                        c00661.L$0 = uri2;
                        c00661.L$1 = SpillingKt.nullOutSpilledVariable(str);
                        c00661.L$2 = SpillingKt.nullOutSpilledVariable(response);
                        c00661.L$3 = outputStreamOpenOutputStream;
                        c00661.L$4 = SpillingKt.nullOutSpilledVariable(outputStreamOpenOutputStream);
                        c00661.L$5 = fVarB;
                        c00661.L$6 = bufferedSourceSource;
                        c00661.I$0 = 0;
                        c00661.I$1 = 0;
                        c00661.label = 3;
                        if (showProgressPercentage(jIntResToLong2, c00661) != coroutine_suspended) {
                            closeable = outputStreamOpenOutputStream;
                            uri3 = uri2;
                            fVar = fVarB;
                            bufferedSource = bufferedSourceSource;
                            fVar.f1(bufferedSource);
                            if (isStopped()) {
                                this.contentResolver.delete(uri3, null, null);
                            }
                            fVarB = fVar;
                        }
                        return coroutine_suspended;
                    }
                    closeable = outputStreamOpenOutputStream;
                    fVarB.close();
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                } catch (Throwable th3) {
                    th = th3;
                    closeable = outputStreamOpenOutputStream;
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }
        str = (String) c00661.L$1;
        uri = (Uri) c00661.L$0;
        ResultKt.throwOnFailure(obj);
        OkHttpClient okHttpClient = new OkHttpClient();
        Request.Builder builder = new Request.Builder().url(str).get();
        Response responseExecute = OkHttp3Instrumentation.newCall(okHttpClient, builder == null ? builder.build() : OkHttp3Instrumentation.build(builder)).execute();
        if (responseExecute.isSuccessful()) {
            long jIntResToLong3 = PhotoPassExtensionsUtils.intResToLong(this.context, R.integer.progress_response_value);
            c00661.L$0 = uri;
            c00661.L$1 = SpillingKt.nullOutSpilledVariable(str);
            c00661.L$2 = responseExecute;
            c00661.label = 2;
            if (showProgressPercentage(jIntResToLong3, c00661) != coroutine_suspended) {
                uri2 = uri;
                response = responseExecute;
                outputStreamOpenOutputStream = this.contentResolver.openOutputStream(uri2);
                if (outputStreamOpenOutputStream != null) {
                    fVarB = a0.b(a0.f(outputStreamOpenOutputStream));
                    responseBodyBody = response.body();
                    if (responseBodyBody == null) {
                    }
                    closeable = outputStreamOpenOutputStream;
                    fVarB.close();
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable, (Throwable) null);
                }
            }
            return coroutine_suspended;
        }
        showGenericFailure("Response was not successful: " + responseExecute.message());
        return Unit.INSTANCE;
    }

    private final z.a showGenericFailure(String error) {
        if (error.length() == 0) {
            error = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.download_guest_no_media_url));
        }
        Pair[] pairArr = {TuplesKt.to(DOWNLOAD_ERROR_KEY, error)};
        androidx.work.f.a aVar = new androidx.work.f.a();
        Pair pair = pairArr[0];
        aVar.b((String) pair.getFirst(), pair.getSecond());
        z.a aVarB = z.a.b(aVar.a());
        Intrinsics.checkNotNullExpressionValue(aVarB, "failure(...)");
        return aVarB;
    }

    static /* synthetic */ z.a showGenericFailure$default(DownloadMediaWorker downloadMediaWorker, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return downloadMediaWorker.showGenericFailure(str);
    }

    private final void showNotification(String title, String content, Uri uri, MediaWorker mediaWorker) throws IOException {
        Bitmap customThumbnail;
        String mimeType = mediaWorker.getMimeType();
        if (Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_IMAGE_JPEG)) {
            customThumbnail = getCroppedThumbnail(uri, mediaWorker.getNotificationUrl());
        } else {
            customThumbnail = Intrinsics.areEqual(mimeType, PhotoPassExtensionsUtils.MIME_TYPE_VIDEO_MP4) ? getCustomThumbnail(mediaWorker.getNotificationUrl()) : null;
        }
        Object systemService = this.context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Context context = this.context;
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, context.getString(R.string.photo_pass_notification_channel_name));
        if (PhotoPassExtensionsUtils.isSDK26OrAbove()) {
            notificationManager.createNotificationChannel(new NotificationChannel("default", this.context.getString(R.string.photo_pass_notification_channel_name), 3));
            builder.setChannelId("default");
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, mediaWorker.getMimeType());
        intent.addFlags(268435456);
        intent.addFlags(3);
        PendingIntent activity = Build.VERSION.SDK_INT >= 34 ? PendingIntent.getActivity(this.context, 0, intent, 50331648) : PendingIntent.getActivity(this.context, 0, intent, o.Companion.a());
        builder.setContentTitle(title);
        if (content.length() > 0) {
            builder.setContentText(content);
        }
        builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(customThumbnail));
        builder.setLargeIcon(customThumbnail);
        builder.setColor(a.getColor(this.context, R.color.pp_blue));
        builder.setSmallIcon(R.drawable.ic_notification);
        builder.setContentIntent(activity);
        builder.setAutoCancel(true);
        notificationManager.notify(mediaWorker.getMediaId().hashCode(), builder.build());
        if (customThumbnail == null || customThumbnail.isRecycled()) {
            return;
        }
        customThumbnail.recycle();
    }

    static /* synthetic */ void showNotification$default(DownloadMediaWorker downloadMediaWorker, String str, String str2, Uri uri, MediaWorker mediaWorker, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        downloadMediaWorker.showNotification(str, str2, uri, mediaWorker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProgressPercentage(long j, Continuation<? super Unit> continuation) {
        Pair[] pairArr = {TuplesKt.to(DOWNLOAD_PROGRESS_KEY, Boxing.boxLong(j))};
        androidx.work.f.a aVar = new androidx.work.f.a();
        Pair pair = pairArr[0];
        aVar.b((String) pair.getFirst(), pair.getSecond());
        Object progress = setProgress(aVar.a(), continuation);
        return progress == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? progress : Unit.INSTANCE;
    }

    private final void writeCaptureExifDate(Uri contentUri, long captureDate) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.contentResolver.openFileDescriptor(contentUri, "rw");
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                try {
                    ExifInterface exifInterface = new ExifInterface(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    String str = PhotoPassExtensionsUtils.format(new Date(captureDate), "yyyy:MM:dd HH:mm:ss");
                    exifInterface.setAttribute("DateTimeOriginal", str);
                    exifInterface.setAttribute("DateTime", str);
                    exifInterface.saveAttributes();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(parcelFileDescriptorOpenFileDescriptor, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object doWork(@NotNull Continuation<? super z.a> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objG);
                if (this.mediaData.length() == 0) {
                    return showGenericFailure$default(this, null, 1, null);
                }
                l0 l0VarB = g1.b();
                DownloadMediaWorker$doWork$doWorkResult$1 downloadMediaWorker$doWork$doWorkResult$1 = new DownloadMediaWorker$doWork$doWorkResult$1(this, null);
                anonymousClass1.label = 1;
                objG = i.g(l0VarB, downloadMediaWorker$doWork$doWorkResult$1, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objG);
            }
            Pair[] pairArr = {TuplesKt.to(DOWNLOAD_DONE_KEY, (String) objG)};
            androidx.work.f.a aVar = new androidx.work.f.a();
            Pair pair = pairArr[0];
            aVar.b((String) pair.getFirst(), pair.getSecond());
            z.a aVarE = z.a.e(aVar.a());
            Intrinsics.checkNotNullExpressionValue(aVarE, "success(...)");
            return aVarE;
        } catch (CancellationException e) {
            e.getMessage();
            Uri uri = this.mediaContentUri;
            if (uri != null) {
                Boxing.boxInt(this.contentResolver.delete(uri, null, null));
            }
            String message = e.getMessage();
            return showGenericFailure(message != null ? message : "");
        } catch (Throwable th) {
            th.getMessage();
            String message2 = th.getMessage();
            return showGenericFailure(message2 != null ? message2 : "");
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final WorkerParameters getParams() {
        return this.params;
    }
}
