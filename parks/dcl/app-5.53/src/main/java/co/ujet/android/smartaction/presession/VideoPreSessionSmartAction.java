package co.ujet.android.smartaction.presession;

import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.libs.uson.SerializedName;
import co.ujet.android.smartaction.PreSessionSmartAction;
import co.ujet.android.smartaction.data.SmartActionType;
import co.ujet.android.smartaction.domain.MediaMetadata;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R$\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006\u0019"}, d2 = {"Lco/ujet/android/smartaction/presession/VideoPreSessionSmartAction;", "Lco/ujet/android/smartaction/PreSessionSmartAction;", "<init>", "()V", "", "Lco/ujet/android/smartaction/domain/MediaMetadata;", "videos", "Ljava/util/List;", "m", "()Ljava/util/List;", "b", "(Ljava/util/List;)V", "", "notifiedAt", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "setNotifiedAt", "(Ljava/lang/String;)V", "endedAt", "j", "d", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "l", "e", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoPreSessionSmartAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPreSessionSmartAction.kt\nco/ujet/android/smartaction/presession/VideoPreSessionSmartAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1863#2,2:65\n*S KotlinDebug\n*F\n+ 1 VideoPreSessionSmartAction.kt\nco/ujet/android/smartaction/presession/VideoPreSessionSmartAction\n*L\n34#1:65,2\n*E\n"})
public final class VideoPreSessionSmartAction extends PreSessionSmartAction {
    public final String a;

    @SerializedName("ended_at")
    private String endedAt;

    @SerializedName("notified_at")
    private String notifiedAt;

    @SerializedName(AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS)
    private String status;

    @SerializedName("videos")
    private List<MediaMetadata> videos;

    public VideoPreSessionSmartAction() {
        Intrinsics.checkNotNullParameter("attachVideosCache.json", "cacheFilePath");
        this.a = "attachVideosCache.json";
        this.videos = new ArrayList();
    }

    @Override // co.ujet.android.smartaction.SmartAction
    public final SmartActionType a() {
        return SmartActionType.VIDEO;
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void b() {
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(this, this.a, this.videos);
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getA() {
        return this.a;
    }

    public final void d(String str) {
        this.endedAt = str;
    }

    public final void e(String str) {
        this.status = "canceled";
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final boolean h() {
        String str = this.notifiedAt;
        return str != null && str.length() > 0;
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void i() {
        List<MediaMetadata> arrayList;
        Lazy lazy = SmartActionManager.a;
        VideoPreSessionSmartAction videoPreSessionSmartAction = (VideoPreSessionSmartAction) SmartActionManager.a(VideoPreSessionSmartAction.class, this, this.a);
        if (videoPreSessionSmartAction == null || (arrayList = videoPreSessionSmartAction.videos) == null) {
            arrayList = new ArrayList<>();
        }
        this.videos = arrayList;
        this.notifiedAt = videoPreSessionSmartAction != null ? videoPreSessionSmartAction.notifiedAt : null;
        this.endedAt = videoPreSessionSmartAction != null ? videoPreSessionSmartAction.endedAt : null;
        this.status = videoPreSessionSmartAction != null ? videoPreSessionSmartAction.status : null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getEndedAt() {
        return this.endedAt;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getNotifiedAt() {
        return this.notifiedAt;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final List getVideos() {
        return this.videos;
    }

    public VideoPreSessionSmartAction(int i) {
        Intrinsics.checkNotNullParameter("attachVideosCache.json", "cacheFilePath");
        this.a = "attachVideosCache.json";
        this.videos = new ArrayList();
    }

    public final void a(List list) {
        Intrinsics.checkNotNullParameter(list, "selectedMedia");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final MediaFile mediaFile = (MediaFile) it.next();
            CollectionsKt.removeAll(this.videos, new Function1<MediaMetadata, Boolean>() { // from class: co.ujet.android.smartaction.presession.VideoPreSessionSmartAction$removeSelectedVideos$1$1
                {
                    super(1);
                }

                public final Object invoke(Object obj) {
                    MediaMetadata mediaMetadata = (MediaMetadata) obj;
                    Intrinsics.checkNotNullParameter(mediaMetadata, "it");
                    return Boolean.valueOf(Intrinsics.areEqual(mediaMetadata.getFile(), mediaFile.getFilename()));
                }
            });
        }
        a(!this.videos.isEmpty());
    }

    @Override // co.ujet.android.smartaction.PreSessionSmartAction
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "notifiedTime");
        this.notifiedAt = str;
    }

    public final void b(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.videos = list;
    }
}
