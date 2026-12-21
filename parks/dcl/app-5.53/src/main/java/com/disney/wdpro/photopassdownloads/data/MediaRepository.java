package com.disney.wdpro.photopassdownloads.data;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo;
import com.disney.wdpro.photopassdownloads.models.DownloadStatus;
import com.disney.wdpro.photopassdownloads.utils.Logger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: MediaRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJD\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"J<\u0010#\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eH\u0086@¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u001e¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0011¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/data/MediaRepository;", "", "Landroid/content/Context;", "context", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "logger", "<init>", "(Landroid/content/Context;Lokhttp3/OkHttpClient;Lcom/disney/wdpro/photopassdownloads/utils/Logger;)V", "Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;", "mediaDownloadInfo", "Landroid/net/Uri;", "mediaContentUri", "Lkotlin/Function2;", "Lcom/disney/wdpro/photopassdownloads/models/DownloadStatus;", "Lkotlin/coroutines/Continuation;", "", "onStatusChanged", "executeDownload", "(Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;Landroid/net/Uri;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mediaName", "mimeType", "ensureFileExtension", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getStorageContentUri", "(Ljava/lang/String;)Landroid/net/Uri;", "getRelativePath", "(Ljava/lang/String;)Ljava/lang/String;", "", "getAvailableStorage", "()J", "cleanupPendingForCollection", "(Ljava/lang/String;)V", "downloadMedia", "(Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requiredSizeInBytes", "", "hasSufficientStorage", "(J)Z", "checkIfFileExists", "(Lcom/disney/wdpro/photopassdownloads/data/db/entities/MediaDownloadInfo;)Z", "cleanupStalePendingMediaFiles", "()V", "Lokhttp3/OkHttpClient;", "Lcom/disney/wdpro/photopassdownloads/utils/Logger;", "Landroid/content/ContentResolver;", "contentResolver", "Landroid/content/ContentResolver;", "Companion", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Singleton
@Instrumented
@SourceDebugExtension({"SMAP\nMediaRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaRepository.kt\ncom/disney/wdpro/photopassdownloads/data/MediaRepository\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n326#2:290\n326#2:292\n1#3:291\n*S KotlinDebug\n*F\n+ 1 MediaRepository.kt\ncom/disney/wdpro/photopassdownloads/data/MediaRepository\n*L\n117#1:290\n140#1:292\n*E\n"})
public final class MediaRepository {
    private final ContentResolver contentResolver;
    private final Logger logger;
    private final OkHttpClient okHttpClient;

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.data.MediaRepository$downloadMedia$1, reason: invalid class name */
    /* JADX INFO: compiled from: MediaRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.data.MediaRepository", f = "MediaRepository.kt", i = {0, 0, 0, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {54, 64, 68, 73, 77}, m = "downloadMedia", n = {"this", "mediaDownloadInfo", "onStatusChanged", "this", "mediaDownloadInfo", "onStatusChanged", "contentValues", "mediaContentUri", "this", "mediaDownloadInfo", "onStatusChanged", "mediaContentUri"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MediaRepository.this.downloadMedia(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopassdownloads.data.MediaRepository$executeDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopassdownloads.data.MediaRepository", f = "MediaRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {150, 156}, m = "executeDownload", n = {"mediaContentUri", "onStatusChanged", "cancellationHandle", "outputStream", "buffer", "bytesCopied", "lastProgress", "inputStream", "totalBytes", "mediaContentUri", "cancellationHandle"}, s = {"L$0", "L$1", "L$2", "L$4", "L$6", "L$7", "L$8", "L$10", "J$0", "L$0", "L$1"})
    static final class C00791 extends ContinuationImpl {
        long J$0;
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

        C00791(Continuation<? super C00791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return MediaRepository.this.executeDownload(null, null, null, this);
        }
    }

    @Inject
    public MediaRepository(Context context, OkHttpClient okHttpClient, Logger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.okHttpClient = okHttpClient;
        this.logger = logger;
        ContentResolver contentResolver = context.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        this.contentResolver = contentResolver;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x015e A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:24:0x0079, B:45:0x0141, B:47:0x015e, B:49:0x0164), top: B:59:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0163  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0121, code lost:
    
        if (r2.invoke(r0, r3) == r4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x018a, code lost:
    
        if (r5.invoke(r0, r3) == r4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01cf, code lost:
    
        if (r5.invoke(r0, r3) == r4) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadMedia(MediaDownloadInfo mediaDownloadInfo, Function2<? super DownloadStatus, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Function2<? super DownloadStatus, ? super Continuation<? super Unit>, ? extends Object> function3;
        MediaDownloadInfo mediaDownloadInfo2;
        MediaRepository mediaRepository;
        MediaDownloadInfo mediaDownloadInfo3;
        MediaRepository mediaRepository2;
        Uri uri;
        Function2<? super DownloadStatus, ? super Continuation<? super Unit>, ? extends Object> function4;
        MediaDownloadInfo mediaDownloadInfo4;
        ContentValues contentValues;
        MediaRepository mediaRepository3;
        HttpUrl httpUrl;
        String strRedact;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DownloadStatus.Downloading downloading = new DownloadStatus.Downloading(0);
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = mediaDownloadInfo;
            anonymousClass1.L$2 = function2;
            anonymousClass1.label = 1;
            if (function2.invoke(downloading, anonymousClass1) != coroutine_suspended) {
                function3 = function2;
                mediaDownloadInfo2 = mediaDownloadInfo;
                mediaRepository = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i2 == 3) {
                uri = (Uri) anonymousClass1.L$4;
                contentValues = (ContentValues) anonymousClass1.L$3;
                function4 = (Function2) anonymousClass1.L$2;
                mediaDownloadInfo4 = (MediaDownloadInfo) anonymousClass1.L$1;
                mediaRepository3 = (MediaRepository) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    contentValues.clear();
                    contentValues.put("is_pending", Boxing.boxInt(0));
                    mediaRepository3.contentResolver.update(uri, contentValues, null, null);
                    Logger logger = mediaRepository3.logger;
                    httpUrl = HttpUrl.Companion.parse(mediaDownloadInfo4.getUrl());
                    if (httpUrl != null) {
                        strRedact = httpUrl.redact();
                    } else {
                        strRedact = null;
                    }
                    Logger.DefaultImpls.log$default(logger, "Finished downloading from: " + strRedact, null, 2, null);
                    DownloadStatus.Completed completed = DownloadStatus.Completed.INSTANCE;
                    anonymousClass1.L$0 = mediaRepository3;
                    anonymousClass1.L$1 = mediaDownloadInfo4;
                    anonymousClass1.L$2 = function4;
                    anonymousClass1.L$3 = uri;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 4;
                } catch (Exception e) {
                    e = e;
                    mediaDownloadInfo3 = mediaDownloadInfo4;
                    mediaRepository2 = mediaRepository3;
                    Logger.DefaultImpls.log$default(mediaRepository2.logger, "Error downloading " + mediaDownloadInfo3.getMediaName() + ": " + e.getMessage(), null, 2, null);
                    mediaRepository2.contentResolver.delete(uri, null, null);
                    DownloadStatus.Failed failed = DownloadStatus.Failed.INSTANCE;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 5;
                }
            } else if (i2 == 4) {
                uri = (Uri) anonymousClass1.L$3;
                function4 = (Function2) anonymousClass1.L$2;
                mediaDownloadInfo3 = (MediaDownloadInfo) anonymousClass1.L$1;
                mediaRepository2 = (MediaRepository) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Logger.DefaultImpls.log$default(mediaRepository2.logger, "Error downloading " + mediaDownloadInfo3.getMediaName() + ": " + e.getMessage(), null, 2, null);
                    mediaRepository2.contentResolver.delete(uri, null, null);
                    DownloadStatus.Failed failed2 = DownloadStatus.Failed.INSTANCE;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 5;
                }
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        Function2<? super DownloadStatus, ? super Continuation<? super Unit>, ? extends Object> function5 = (Function2) anonymousClass1.L$2;
        mediaDownloadInfo2 = (MediaDownloadInfo) anonymousClass1.L$1;
        mediaRepository = (MediaRepository) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        function3 = function5;
        String strEnsureFileExtension = mediaRepository.ensureFileExtension(mediaDownloadInfo2.getMediaName(), mediaDownloadInfo2.getMimeType());
        ContentValues contentValues2 = new ContentValues();
        contentValues2.put("_display_name", strEnsureFileExtension);
        contentValues2.put("relative_path", mediaRepository.getRelativePath(mediaDownloadInfo2.getMimeType()));
        contentValues2.put("mime_type", mediaDownloadInfo2.getMimeType());
        contentValues2.put("is_pending", Boxing.boxInt(1));
        Uri uriInsert = mediaRepository.contentResolver.insert(mediaRepository.getStorageContentUri(mediaDownloadInfo2.getMimeType()), contentValues2);
        if (uriInsert == null) {
            Logger.DefaultImpls.log$default(mediaRepository.logger, "Failed to insert media for " + mediaDownloadInfo2.getMediaName(), null, 2, null);
            DownloadStatus.Failed failed3 = DownloadStatus.Failed.INSTANCE;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 2;
        } else {
            try {
                anonymousClass1.L$0 = mediaRepository;
                anonymousClass1.L$1 = mediaDownloadInfo2;
                anonymousClass1.L$2 = function3;
                anonymousClass1.L$3 = contentValues2;
                anonymousClass1.L$4 = uriInsert;
                anonymousClass1.label = 3;
                if (mediaRepository.executeDownload(mediaDownloadInfo2, uriInsert, function3, anonymousClass1) != coroutine_suspended) {
                    mediaDownloadInfo4 = mediaDownloadInfo2;
                    uri = uriInsert;
                    contentValues = contentValues2;
                    mediaRepository3 = mediaRepository;
                    function4 = function3;
                    contentValues.clear();
                    contentValues.put("is_pending", Boxing.boxInt(0));
                    mediaRepository3.contentResolver.update(uri, contentValues, null, null);
                    Logger logger2 = mediaRepository3.logger;
                    httpUrl = HttpUrl.Companion.parse(mediaDownloadInfo4.getUrl());
                    if (httpUrl != null) {
                        strRedact = httpUrl.redact();
                    } else {
                        strRedact = null;
                    }
                    Logger.DefaultImpls.log$default(logger2, "Finished downloading from: " + strRedact, null, 2, null);
                    DownloadStatus.Completed completed2 = DownloadStatus.Completed.INSTANCE;
                    anonymousClass1.L$0 = mediaRepository3;
                    anonymousClass1.L$1 = mediaDownloadInfo4;
                    anonymousClass1.L$2 = function4;
                    anonymousClass1.L$3 = uri;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 4;
                }
            } catch (Exception e3) {
                e = e3;
                mediaDownloadInfo3 = mediaDownloadInfo2;
                mediaRepository2 = mediaRepository;
                uri = uriInsert;
                function4 = function3;
                Logger.DefaultImpls.log$default(mediaRepository2.logger, "Error downloading " + mediaDownloadInfo3.getMediaName() + ": " + e.getMessage(), null, 2, null);
                mediaRepository2.contentResolver.delete(uri, null, null);
                DownloadStatus.Failed failed4 = DownloadStatus.Failed.INSTANCE;
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.label = 5;
            }
        }
        return coroutine_suspended;
    }

    public final boolean hasSufficientStorage(long requiredSizeInBytes) {
        long availableStorage = getAvailableStorage();
        long j = requiredSizeInBytes + 104857600;
        Logger.DefaultImpls.log$default(this.logger, "Available storage: " + availableStorage + " bytes, Required storage: " + j + " bytes", null, 2, null);
        return availableStorage >= j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:151:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x018f A[Catch: all -> 0x020a, TryCatch #5 {all -> 0x020a, blocks: (B:58:0x0182, B:60:0x018f, B:66:0x01b2), top: B:135:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3, types: [kotlinx.coroutines.DisposableHandle] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x01e2 -> B:73:0x01ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x020e -> B:147:0x020f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object executeDownload(com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo r25, android.net.Uri r26, kotlin.jvm.functions.Function2<? super com.disney.wdpro.photopassdownloads.models.DownloadStatus, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.photopassdownloads.data.MediaRepository.executeDownload(com.disney.wdpro.photopassdownloads.data.db.entities.MediaDownloadInfo, android.net.Uri, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeDownload$lambda$2(Call call, Throwable th) {
        if (th != null) {
            call.cancel();
        }
        return Unit.INSTANCE;
    }

    private final String ensureFileExtension(String mediaName, String mimeType) {
        String extensionFromMimeType;
        if (StringsKt.contains$default(mediaName, '.', false, 2, (Object) null) || (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType)) == null) {
            return mediaName;
        }
        return mediaName + "." + extensionFromMimeType;
    }

    private final Uri getStorageContentUri(String mimeType) {
        if (StringsKt.startsWith$default(mimeType, "video/", false, 2, (Object) null)) {
            Uri contentUri = MediaStore.Video.Media.getContentUri("external_primary");
            Intrinsics.checkNotNull(contentUri);
            return contentUri;
        }
        Uri contentUri2 = MediaStore.Images.Media.getContentUri("external_primary");
        Intrinsics.checkNotNull(contentUri2);
        return contentUri2;
    }

    private final String getRelativePath(String mimeType) {
        if (StringsKt.startsWith$default(mimeType, "video/", false, 2, (Object) null)) {
            return Environment.DIRECTORY_MOVIES + "/Disney";
        }
        return Environment.DIRECTORY_PICTURES + "/Disney";
    }

    public final boolean checkIfFileExists(MediaDownloadInfo mediaDownloadInfo) throws IOException {
        int count;
        Intrinsics.checkNotNullParameter(mediaDownloadInfo, "mediaDownloadInfo");
        Uri storageContentUri = getStorageContentUri(mediaDownloadInfo.getMimeType());
        String[] strArr = {"_display_name", "relative_path"};
        String relativePath = getRelativePath(mediaDownloadInfo.getMimeType());
        if (!StringsKt.endsWith$default(relativePath, "/", false, 2, (Object) null)) {
            relativePath = relativePath + "/";
        }
        Cursor cursorQuery = this.contentResolver.query(storageContentUri, strArr, "_display_name = ? AND relative_path = ?", new String[]{mediaDownloadInfo.getMediaName(), relativePath}, null);
        if (cursorQuery != null) {
            try {
                count = cursorQuery.getCount();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        } else {
            count = 0;
        }
        boolean z = count > 0;
        CloseableKt.closeFinally(cursorQuery, null);
        return z;
    }

    private final long getAvailableStorage() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    public final void cleanupStalePendingMediaFiles() throws IOException {
        cleanupPendingForCollection("image/*");
        cleanupPendingForCollection("video/*");
    }

    private final void cleanupPendingForCollection(String mimeType) throws IOException {
        Uri storageContentUri = getStorageContentUri(mimeType);
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = this.contentResolver;
        Bundle bundle = new Bundle();
        bundle.putInt("android:query-arg-match-pending", 3);
        bundle.putString("relative_path", getRelativePath(mimeType));
        Unit unit = Unit.INSTANCE;
        Cursor cursorQuery = contentResolver.query(storageContentUri, new String[]{"_id"}, bundle, null);
        if (cursorQuery != null) {
            try {
                int columnIndex = cursorQuery.getColumnIndex("_id");
                while (cursorQuery.moveToNext()) {
                    arrayList.add(Long.valueOf(cursorQuery.getLong(columnIndex)));
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uriWithAppendedPath = Uri.withAppendedPath(storageContentUri, String.valueOf(((Number) it.next()).longValue()));
            this.contentResolver.delete(uriWithAppendedPath, null, null);
            Logger.DefaultImpls.log$default(this.logger, "Deleted stale pending media file: " + uriWithAppendedPath, null, 2, null);
        }
    }
}
