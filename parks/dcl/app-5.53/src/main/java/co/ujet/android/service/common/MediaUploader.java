package co.ujet.android.service.common;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.MultipartContent;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.request.PostUploadRequest;
import co.ujet.android.api.response.PresignedPost;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.data.model.Communication;
import co.ujet.android.data.model.MediaFileUploadResponse;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.common.MediaUploader$uploadVideos$1;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/service/common/MediaUploader;", "", "MediaUploadListener", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nMediaUploader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaUploader.kt\nco/ujet/android/service/common/MediaUploader\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,185:1\n37#2,2:186\n37#2,2:189\n26#3:188\n*S KotlinDebug\n*F\n+ 1 MediaUploader.kt\nco/ujet/android/service/common/MediaUploader\n*L\n57#1:186,2\n182#1:189,2\n182#1:188\n*E\n"})
public final class MediaUploader {
    public final ApiManager a;
    public final UploadRepository b;
    public MediaUploadListener c;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/common/MediaUploader$MediaUploadListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface MediaUploadListener {
        void a(MediaFile[] mediaFileArr);

        void a(MediaFile[] mediaFileArr, MediaFile[] mediaFileArr2);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaFile.Type.values().length];
            try {
                iArr[MediaFile.Type.Video.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaFile.Type.Photo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public MediaUploader(ApiManager apiManager, UploadRepository uploadRepository) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(uploadRepository, "uploadRepository");
        this.a = apiManager;
        this.b = uploadRepository;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [co.ujet.android.service.common.MediaUploader$uploadVideos$1, java.lang.Object] */
    public final void a(Communication communication, MediaFile.Type type, int i) {
        Intrinsics.checkNotNullParameter(communication, "targetComm");
        Intrinsics.checkNotNullParameter(type, "mediaFileType");
        String strName = type.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Logger.e("Start uploading %s", lowerCase);
        ArrayList<MediaFile> arrayList = new ArrayList();
        arrayList.addAll(this.b.a(MediaFile.Status.Pending, type));
        arrayList.addAll(this.b.a(MediaFile.Status.Failed, type));
        if (arrayList.isEmpty()) {
            return;
        }
        UploadRepository uploadRepository = this.b;
        MediaFile.Status status = MediaFile.Status.Uploading;
        uploadRepository.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "targetMedias");
        uploadRepository.c();
        for (MediaFile mediaFile : arrayList) {
            if (mediaFile != null) {
                mediaFile.setStatus(status);
            }
        }
        uploadRepository.d();
        int i2 = WhenMappings.a[type.ordinal()];
        if (i2 != 1) {
            a(communication, i2 != 2 ? AssuranceConstants.ControlType.SCREENSHOT : "photo", arrayList, i);
        } else {
            for (final MediaFile mediaFile2 : arrayList) {
                final ApiManager apiManager = this.a;
                final String strL = communication.getA();
                final int id = communication.getId();
                final ?? r8 = new TaskCallback<MediaFileUploadResponse>() { // from class: co.ujet.android.service.common.MediaUploader$uploadVideos$1
                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        this.a.b.b(mediaFile2);
                        this.a.b.a("video", "failed", 0);
                        MediaUploader.MediaUploadListener mediaUploadListener = this.a.c;
                        if (mediaUploadListener != null) {
                            mediaUploadListener.a(new MediaFile[0], new MediaFile[]{mediaFile2});
                        }
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(MediaFileUploadResponse mediaFileUploadResponse) {
                        MediaFileUploadResponse mediaFileUploadResponse2 = mediaFileUploadResponse;
                        Intrinsics.checkNotNullParameter(mediaFileUploadResponse2, "response");
                        UploadRepository uploadRepository2 = this.a.b;
                        MediaFile mediaFile3 = mediaFile2;
                        int id2 = mediaFileUploadResponse2.getId();
                        uploadRepository2.getClass();
                        Intrinsics.checkNotNullParameter(mediaFile3, "mediaFile");
                        uploadRepository2.c();
                        for (Object obj : uploadRepository2.f) {
                            Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
                            MediaFile mediaFile4 = (MediaFile) obj;
                            if (Intrinsics.areEqual(mediaFile3.getLocalId(), mediaFile4.getLocalId())) {
                                mediaFile4.setMediaId(Integer.valueOf(id2));
                                mediaFile4.setStatus(MediaFile.Status.Uploaded);
                            }
                        }
                        uploadRepository2.d();
                        this.a.b.a("video", "finished", 0);
                        MediaUploader.MediaUploadListener mediaUploadListener = this.a.c;
                        if (mediaUploadListener != null) {
                            mediaUploadListener.a(new MediaFile[]{mediaFile2}, new MediaFile[0]);
                        }
                    }
                };
                apiManager.getClass();
                Intrinsics.checkNotNullParameter(strL, "communicationType");
                Intrinsics.checkNotNullParameter(mediaFile2, "video");
                Intrinsics.checkNotNullParameter((Object) r8, "callback");
                final int i3 = i;
                apiManager.c.a(new HttpRequest.Builder(apiManager.d, "{commType}/{commId}/{mediaType}/upload", HttpMethod.Post).a("commType", (Object) strL).a("commId", Integer.valueOf(id)).a("mediaType", (Object) "videos").a(), PresignedPost.class, new TaskCallbackWrapper(new TaskCallback<PresignedPost>() { // from class: co.ujet.android.api.ApiManager$uploadVideo$1
                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        r8.onTaskFailure();
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(PresignedPost presignedPost) {
                        final PresignedPost presignedPost2 = presignedPost;
                        Intrinsics.checkNotNullParameter(presignedPost2, "presignedPost");
                        ApiManager apiManager2 = apiManager;
                        MediaFile mediaFile3 = mediaFile2;
                        Intrinsics.checkNotNullParameter(mediaFile3, "mediaFile");
                        MultipartContent multipartContent = new MultipartContent(mediaFile3, null, null, null, 14);
                        final ApiManager apiManager3 = apiManager;
                        final String str = strL;
                        final int i4 = id;
                        final int i5 = i3;
                        final MediaUploader$uploadVideos$1 mediaUploader$uploadVideos$1 = (MediaUploader$uploadVideos$1) r8;
                        apiManager2.a(presignedPost2, multipartContent, new TaskCallback<String>() { // from class: co.ujet.android.api.ApiManager$uploadVideo$1$onTaskSuccess$1
                            @Override // co.ujet.android.common.TaskCallback
                            public final void onTaskFailure() {
                                mediaUploader$uploadVideos$1.onTaskFailure();
                            }

                            @Override // co.ujet.android.common.TaskCallback
                            public final void onTaskSuccess(String str2) {
                                String str3;
                                Intrinsics.checkNotNullParameter(str2, "url");
                                ApiManager apiManager4 = apiManager3;
                                String str4 = str;
                                int i6 = i4;
                                HashMap fields = presignedPost2.getFields();
                                if (fields == null || (str3 = (String) fields.get("key")) == null) {
                                    return;
                                }
                                int i7 = i5;
                                TaskCallback taskCallback = mediaUploader$uploadVideos$1;
                                apiManager4.getClass();
                                Intrinsics.checkNotNullParameter(str3, "path");
                                PostUploadRequest postUploadRequest = new PostUploadRequest();
                                if (i7 > 0) {
                                    postUploadRequest.smartActionId = Integer.valueOf(i7);
                                }
                                PostUploadRequest.Data data = new PostUploadRequest.Data();
                                data.a(str3);
                                postUploadRequest.video = data;
                                HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager4.d, "{commType}/{commId}/{mediaType}", HttpMethod.Post).a("commType", (Object) str4).a("commId", Integer.valueOf(i6)).a("mediaType", (Object) "videos");
                                builderA.g = apiManager4.b.serialize(postUploadRequest);
                                builderA.a("Content-Type", "application/json; charset=UTF-8");
                                final MediaUploader$uploadVideos$1 mediaUploader$uploadVideos$2 = (MediaUploader$uploadVideos$1) taskCallback;
                                apiManager4.c.a(builderA.a(), MediaFileUploadResponse.class, new ApiCallback<MediaFileUploadResponse>() { // from class: co.ujet.android.api.ApiManager$postUploadVideo$1
                                    @Override // co.ujet.android.api.lib.ApiCallback
                                    public final void a(HttpRequest httpRequest, Throwable th) {
                                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                                        Intrinsics.checkNotNullParameter(th, "throwable");
                                        mediaUploader$uploadVideos$2.onTaskFailure();
                                    }

                                    @Override // co.ujet.android.api.lib.ApiCallback
                                    public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                                        Intrinsics.checkNotNullParameter(apiResponse, "response");
                                        if (apiResponse.a == 200) {
                                            mediaUploader$uploadVideos$2.onTaskSuccess(apiResponse.c);
                                        } else {
                                            mediaUploader$uploadVideos$2.onTaskFailure();
                                        }
                                    }
                                });
                            }
                        });
                    }
                }));
                i = i3;
            }
        }
        MediaUploadListener mediaUploadListener = this.c;
        if (mediaUploadListener != null) {
            mediaUploadListener.a((MediaFile[]) arrayList.toArray(new MediaFile[0]));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [co.ujet.android.service.common.MediaUploader$uploadPhotos$1, java.lang.Object] */
    public final void a(final Communication communication, final String str, final ArrayList arrayList, final int i) {
        final AtomicInteger atomicInteger = new AtomicInteger(arrayList.size());
        final HashMap map = new HashMap();
        final Runnable runnable = new Runnable() { // from class: co.ujet.android.service.common.MediaUploader$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MediaUploader.a(atomicInteger, map, this, arrayList, str, communication, i);
            }
        };
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final MediaFile mediaFile = (MediaFile) it.next();
            final ApiManager apiManager = this.a;
            String strL = communication.getA();
            int id = communication.getId();
            final ?? r1 = new TaskCallback<String>() { // from class: co.ujet.android.service.common.MediaUploader$uploadPhotos$1
                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskFailure() {
                    runnable.run();
                }

                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskSuccess(String str2) {
                    String str3 = str2;
                    Intrinsics.checkNotNullParameter(str3, "s3Key");
                    map.put(str3, mediaFile);
                    runnable.run();
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(strL, "communicationType");
            Intrinsics.checkNotNullParameter(mediaFile, "photoFile");
            Intrinsics.checkNotNullParameter((Object) r1, "callback");
            TaskCallback<PresignedPost> taskCallback = new TaskCallback<PresignedPost>() { // from class: co.ujet.android.api.ApiManager$uploadPhotoToS3$1
                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskFailure() {
                    r1.onTaskFailure();
                }

                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskSuccess(PresignedPost presignedPost) {
                    PresignedPost presignedPost2 = presignedPost;
                    Intrinsics.checkNotNullParameter(presignedPost2, "presignedPost");
                    ApiManager apiManager2 = apiManager;
                    MediaFile mediaFile2 = mediaFile;
                    Intrinsics.checkNotNullParameter(mediaFile2, "mediaFile");
                    apiManager2.a(presignedPost2, new MultipartContent(mediaFile2, null, null, null, 14), r1);
                }
            };
            apiManager.c.a(new HttpRequest.Builder(apiManager.d, "{commType}/{commId}/{mediaType}/upload", HttpMethod.Post).a("commType", (Object) strL).a("commId", Integer.valueOf(id)).a("mediaType", (Object) "photos").a(), PresignedPost.class, new TaskCallbackWrapper(taskCallback));
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [co.ujet.android.service.common.MediaUploader$uploadPhotos$afterWork$1$1, java.lang.Object] */
    public static final void a(AtomicInteger atomicInteger, final HashMap map, final MediaUploader mediaUploader, final List list, final String str, Communication communication, int i) {
        Intrinsics.checkNotNullParameter(atomicInteger, "$count");
        Intrinsics.checkNotNullParameter(map, "$uploadedS3Paths");
        Intrinsics.checkNotNullParameter(mediaUploader, "this$0");
        Intrinsics.checkNotNullParameter(list, "$mediaFiles");
        Intrinsics.checkNotNullParameter(str, "$photoType");
        Intrinsics.checkNotNullParameter(communication, "$targetComm");
        if (atomicInteger.decrementAndGet() > 0) {
            return;
        }
        if (map.isEmpty()) {
            mediaUploader.getClass();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mediaUploader.b.b((MediaFile) it.next());
            }
            mediaUploader.b.a(str, "failed", 0);
            MediaUploadListener mediaUploadListener = mediaUploader.c;
            if (mediaUploadListener != null) {
                mediaUploadListener.a(new MediaFile[0], (MediaFile[]) list.toArray(new MediaFile[0]));
                return;
            }
            return;
        }
        ApiManager apiManager = mediaUploader.a;
        String strL = communication.getA();
        int id = communication.getId();
        Set<String> setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "uploadedS3Paths.keys");
        final ?? r2 = new TaskCallback<MediaFileUploadResponse[]>() { // from class: co.ujet.android.service.common.MediaUploader$uploadPhotos$afterWork$1$1
            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskFailure() {
                MediaUploader mediaUploader2 = mediaUploader;
                List list2 = list;
                String str2 = str;
                mediaUploader2.getClass();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    mediaUploader2.b.b((MediaFile) it2.next());
                }
                mediaUploader2.b.a(str2, "failed", 0);
                MediaUploader.MediaUploadListener mediaUploadListener2 = mediaUploader2.c;
                if (mediaUploadListener2 != null) {
                    mediaUploadListener2.a(new MediaFile[0], (MediaFile[]) list2.toArray(new MediaFile[0]));
                }
            }

            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskSuccess(MediaFileUploadResponse[] mediaFileUploadResponseArr) {
                MediaFileUploadResponse[] mediaFileUploadResponseArr2 = mediaFileUploadResponseArr;
                Intrinsics.checkNotNullParameter(mediaFileUploadResponseArr2, "result");
                ArrayList arrayList = new ArrayList();
                for (MediaFileUploadResponse mediaFileUploadResponse : mediaFileUploadResponseArr2) {
                    MediaFile mediaFile = (MediaFile) map.get(mediaFileUploadResponse.getS3Path());
                    if (mediaFile != null) {
                        UploadRepository uploadRepository = mediaUploader.b;
                        int id2 = mediaFileUploadResponse.getId();
                        uploadRepository.getClass();
                        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
                        uploadRepository.c();
                        for (Object obj : uploadRepository.f) {
                            Intrinsics.checkNotNullExpressionValue(obj, "mediaFiles");
                            MediaFile mediaFile2 = (MediaFile) obj;
                            if (Intrinsics.areEqual(mediaFile.getLocalId(), mediaFile2.getLocalId())) {
                                mediaFile2.setMediaId(Integer.valueOf(id2));
                                mediaFile2.setStatus(MediaFile.Status.Uploaded);
                            }
                        }
                        uploadRepository.d();
                        arrayList.add(mediaFile);
                        list.remove(mediaFile);
                    }
                }
                if (!arrayList.isEmpty()) {
                    mediaUploader.b.a(str, "finished", arrayList.size());
                }
                if (!list.isEmpty()) {
                    mediaUploader.b.a(str, "failed", 0);
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    mediaUploader.b.b((MediaFile) it2.next());
                }
                MediaUploader.MediaUploadListener mediaUploadListener2 = mediaUploader.c;
                if (mediaUploadListener2 != null) {
                    mediaUploadListener2.a((MediaFile[]) arrayList.toArray(new MediaFile[0]), (MediaFile[]) list.toArray(new MediaFile[0]));
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(strL, "communicationType");
        Intrinsics.checkNotNullParameter(setKeySet, "s3PathSet");
        Intrinsics.checkNotNullParameter(str, "photoType");
        Intrinsics.checkNotNullParameter((Object) r2, "callback");
        Intrinsics.checkNotNullParameter(setKeySet, "paths");
        Intrinsics.checkNotNullParameter(str, "photoType");
        PostUploadRequest postUploadRequest = new PostUploadRequest();
        if (i > 0) {
            postUploadRequest.smartActionId = Integer.valueOf(i);
        }
        postUploadRequest.photo = new ArrayList();
        for (String str2 : setKeySet) {
            PostUploadRequest.Data data = new PostUploadRequest.Data();
            data.a(str2);
            data.b(str);
            ArrayList arrayList = postUploadRequest.photo;
            if (arrayList != null) {
                arrayList.add(data);
            }
        }
        postUploadRequest.multiple = Boolean.TRUE;
        postUploadRequest.photoType = str;
        HttpRequest.Builder builderA = new HttpRequest.Builder(apiManager.d, "{commType}/{commId}/{mediaType}", HttpMethod.Post).a("commType", (Object) strL).a("commId", Integer.valueOf(id)).a("mediaType", (Object) "photos");
        builderA.g = apiManager.b.serialize(postUploadRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        apiManager.c.a(builderA.a(), MediaFileUploadResponse[].class, new ApiCallback<MediaFileUploadResponse[]>() { // from class: co.ujet.android.api.ApiManager$postUploadedPhotos$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                r2.onTaskFailure();
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (apiResponse.a == 200) {
                    r2.onTaskSuccess(apiResponse.c);
                } else {
                    r2.onTaskFailure();
                }
            }
        });
    }
}
