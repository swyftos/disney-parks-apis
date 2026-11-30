package com.disney.wdpro.mstemplate.ui.media;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Size;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.mstemplate.base.BaseViewModel;
import com.disney.wdpro.mstemplate.bean.MediaData;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.mstemplate.utils.AndroidVersionExt;
import com.disney.wdpro.mstemplate.utils.FileExt;
import com.disney.wdpro.mstemplate.utils.ThreadUtils;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J#\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u0016J \u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\bH\u0002JA\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u001a\u0010\u001d\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001eH\u0002¢\u0006\u0002\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0013\u001a\u00020\u0014H\u0003J;\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020!2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010%\u001a\u00020\u001bH\u0003¢\u0006\u0002\u0010&J\u0012\u0010'\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0002J2\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0014H\u0007J\u0012\u00101\u001a\u00020\u001b2\b\u00102\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u000205H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u00067"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaModel;", "Lcom/disney/wdpro/mstemplate/base/BaseViewModel;", "<init>", "()V", "listener", "Lcom/disney/wdpro/mstemplate/ui/media/MediaListener;", UIProperty.action_value, "", "Lcom/disney/wdpro/mstemplate/bean/MediaData;", "selectedList", "getSelectedList", "()Ljava/util/List;", "UNSUPPORTED_VIDEO_FORMATS", "", "", "[Ljava/lang/String;", "setListener", "", "getMediaList", "type", "", MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, "(I[Ljava/lang/String;)V", "dealSelected", MapController.ITEM_LAYER_TAG, MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "useSelectedList", "", "removeItem", "callback", "Lkotlin/Function1;", "(I[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getMediaCursor", "Landroid/database/Cursor;", "createMediaData", "cursor", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "isVideo", "(Landroid/database/Cursor;[Ljava/lang/String;Ljava/util/List;Z)V", "isGif", "path", "getSafeThumbnail", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "id", "", UIProperty.width, UIProperty.height, "fileIsValid", "filePath", "onDestroy", "owner", "Landroidx/lifecycle/LifecycleOwner;", "MediaColumnNames", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MediaModel extends BaseViewModel {
    private final String[] UNSUPPORTED_VIDEO_FORMATS = {"mpg", "mkv"};
    private MediaListener listener;
    private List<MediaData> selectedList;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/mstemplate/ui/media/MediaModel$MediaColumnNames;", "", "id", "", RtspHeaders.DATE, "thumbnails", "displayName", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDate", "getThumbnails", "getDisplayName", "getMimeType", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class MediaColumnNames {
        private final String date;
        private final String displayName;
        private final String id;
        private final String mimeType;
        private final String thumbnails;

        public MediaColumnNames(String id, String date, String thumbnails, String displayName, String mimeType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(thumbnails, "thumbnails");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.id = id;
            this.date = date;
            this.thumbnails = thumbnails;
            this.displayName = displayName;
            this.mimeType = mimeType;
        }

        public static /* synthetic */ MediaColumnNames copy$default(MediaColumnNames mediaColumnNames, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mediaColumnNames.id;
            }
            if ((i & 2) != 0) {
                str2 = mediaColumnNames.date;
            }
            if ((i & 4) != 0) {
                str3 = mediaColumnNames.thumbnails;
            }
            if ((i & 8) != 0) {
                str4 = mediaColumnNames.displayName;
            }
            if ((i & 16) != 0) {
                str5 = mediaColumnNames.mimeType;
            }
            String str6 = str5;
            String str7 = str3;
            return mediaColumnNames.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getThumbnails() {
            return this.thumbnails;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        public final MediaColumnNames copy(String id, String date, String thumbnails, String displayName, String mimeType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(date, "date");
            Intrinsics.checkNotNullParameter(thumbnails, "thumbnails");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return new MediaColumnNames(id, date, thumbnails, displayName, mimeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaColumnNames)) {
                return false;
            }
            MediaColumnNames mediaColumnNames = (MediaColumnNames) other;
            return Intrinsics.areEqual(this.id, mediaColumnNames.id) && Intrinsics.areEqual(this.date, mediaColumnNames.date) && Intrinsics.areEqual(this.thumbnails, mediaColumnNames.thumbnails) && Intrinsics.areEqual(this.displayName, mediaColumnNames.displayName) && Intrinsics.areEqual(this.mimeType, mediaColumnNames.mimeType);
        }

        public final String getDate() {
            return this.date;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getId() {
            return this.id;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getThumbnails() {
            return this.thumbnails;
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.date.hashCode()) * 31) + this.thumbnails.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.mimeType.hashCode();
        }

        public String toString() {
            return "MediaColumnNames(id=" + this.id + ", date=" + this.date + ", thumbnails=" + this.thumbnails + ", displayName=" + this.displayName + ", mimeType=" + this.mimeType + ")";
        }
    }

    @SuppressLint({"InlinedApi"})
    private final void createMediaData(Cursor cursor, String[] filter, List<MediaData> list, boolean isVideo) {
        MediaColumnNames mediaColumnNames = isVideo ? new MediaColumnNames("_id", "date_added", "_data", "_display_name", "mime_type") : new MediaColumnNames("_id", "date_added", "_data", "_display_name", "mime_type");
        while (cursor.moveToNext()) {
            int i = cursor.getInt(cursor.getColumnIndexOrThrow(mediaColumnNames.getId()));
            String string = cursor.getString(cursor.getColumnIndexOrThrow(mediaColumnNames.getThumbnails()));
            AndroidVersionExt androidVersionExt = AndroidVersionExt.INSTANCE;
            Intrinsics.checkNotNull(string);
            Uri uri = Uri.parse(string);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            String realPathAndroid = androidVersionExt.getRealPathAndroid(uri);
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow(mediaColumnNames.getDisplayName()));
            String string3 = cursor.getString(cursor.getColumnIndexOrThrow(mediaColumnNames.getMimeType()));
            long j = cursor.getLong(cursor.getColumnIndexOrThrow(mediaColumnNames.getDate())) * ((long) 1000);
            if (string.length() != 0) {
                String strSubstringAfterLast = StringsKt.substringAfterLast(string, ".", "");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strSubstringAfterLast.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (ArraysKt.contains(this.UNSUPPORTED_VIDEO_FORMATS, lowerCase) || (filter != null && filter.length != 0 && ArraysKt.contains(filter, lowerCase))) {
                }
            }
            MediaData displayName = new MediaData().setId(i).setMimeType(string3).setPath(realPathAndroid).setDate(j).setDisplayName(string2);
            if (isVideo) {
                displayName.setType(1).setDuration(cursor.getLong(cursor.getColumnIndexOrThrow("duration")));
            } else {
                displayName.setType(2);
            }
            if (isGif(realPathAndroid)) {
                displayName.setIsGif(false);
                displayName.setType(2);
            }
            Intrinsics.checkNotNull(displayName);
            list.add(displayName);
        }
    }

    public static /* synthetic */ void dealSelected$default(MediaModel mediaModel, MediaData mediaData, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        mediaModel.dealSelected(mediaData, i, z);
    }

    private final boolean fileIsValid(String filePath) {
        FileExt fileExt = FileExt.INSTANCE;
        if (fileExt.isAndroidQUriPath(filePath)) {
            return true;
        }
        File fileByPath = fileExt.getFileByPath(filePath);
        return fileByPath != null && fileByPath.exists();
    }

    @SuppressLint({"InlinedApi"})
    private final Cursor getMediaCursor(int type) {
        Triple triple;
        if (type == 1) {
            triple = new Triple(new String[]{"_id", "_id", "_data", "duration", "_size", "date_added", "_display_name", "mime_type", "date_modified"}, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "date_added");
        } else {
            if (type != 2) {
                return null;
            }
            triple = new Triple(new String[]{"_id", "_data", "date_added", "mime_type", "_data", "_display_name"}, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "date_added");
        }
        String[] strArr = (String[]) triple.component1();
        Uri uri = (Uri) triple.component2();
        String str = (String) triple.component3();
        return VideoTemplateContext.INSTANCE.getInstance().getContext().getContentResolver().query(uri, strArr, null, null, str + " DESC");
    }

    private final void getMediaList(final int type, final String[] filter, final Function1 callback) {
        ThreadUtils.getCachedPool().execute(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaModel$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                MediaModel.getMediaList$lambda$9(type, this, callback, filter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getMediaList$lambda$0(MediaModel mediaModel, List mediaList) {
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        MediaListener mediaListener = mediaModel.listener;
        if (mediaListener != null) {
            mediaListener.onMediaBack(mediaList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMediaList$lambda$9(int i, MediaModel mediaModel, final Function1 function1, String[] strArr) throws IOException {
        final ArrayList arrayList = new ArrayList();
        if (i == 0) {
            Cursor mediaCursor = mediaModel.getMediaCursor(2);
            if (mediaCursor != null) {
                Cursor cursor = mediaCursor;
                try {
                    mediaModel.createMediaData(cursor, strArr, arrayList, false);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            }
            Cursor mediaCursor2 = mediaModel.getMediaCursor(1);
            if (mediaCursor2 != null) {
                Cursor cursor2 = mediaCursor2;
                try {
                    mediaModel.createMediaData(cursor2, strArr, arrayList, true);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(cursor2, th3);
                        throw th4;
                    }
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaModel$getMediaList$lambda$9$$inlined$sortByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((MediaData) t2).getDate()), Long.valueOf(((MediaData) t).getDate()));
                    }
                });
            }
        } else {
            Cursor mediaCursor3 = mediaModel.getMediaCursor(i);
            if (mediaCursor3 != null) {
                Cursor cursor3 = mediaCursor3;
                try {
                    mediaModel.createMediaData(cursor3, strArr, arrayList, i == 1);
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor3, null);
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(cursor3, th5);
                        throw th6;
                    }
                }
            }
        }
        if (function1 != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaModel$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(arrayList);
                }
            });
        }
    }

    private final boolean isGif(String path) {
        String upperCase;
        String fileSuffix = FileExt.INSTANCE.getFileSuffix(path);
        if (fileSuffix != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            upperCase = fileSuffix.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        return Intrinsics.areEqual(upperCase, "GIF");
    }

    private final void removeItem(MediaData item) {
        List<MediaData> list = this.selectedList;
        if (list != null) {
            Iterator<MediaData> it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (item.getId() == it.next().getId()) {
                    it.remove();
                    break;
                }
                i++;
            }
            if (i != -1) {
                int size = list.size();
                while (i < size) {
                    MediaData mediaData = list.get(i);
                    i++;
                    mediaData.setPosition(i);
                    MediaListener mediaListener = this.listener;
                    if (mediaListener != null) {
                        mediaListener.onItemChange(mediaData.getPosition());
                    }
                }
            }
        }
    }

    public final void dealSelected(MediaData item, int position, boolean useSelectedList) {
        List<MediaData> list;
        Intrinsics.checkNotNullParameter(item, "item");
        if (useSelectedList && this.selectedList == null) {
            this.selectedList = new ArrayList();
        }
        if (item.getSelectClipCount() <= 0) {
            if (useSelectedList) {
                removeItem(item);
                return;
            }
            MediaListener mediaListener = this.listener;
            if (mediaListener != null) {
                mediaListener.onItemChange(position);
                return;
            }
            return;
        }
        if (useSelectedList && (list = this.selectedList) != null) {
            list.add(item);
            item.setPosition(list.size());
        }
        MediaListener mediaListener2 = this.listener;
        if (mediaListener2 != null) {
            mediaListener2.onItemChange(position);
        }
    }

    public final void getMediaList(int type) {
        getMediaList(type, null);
    }

    public final void getMediaList(int type, String[] filter) {
        getMediaList(type, filter, new Function1() { // from class: com.disney.wdpro.mstemplate.ui.media.MediaModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MediaModel.getMediaList$lambda$0(this.f$0, (List) obj);
            }
        });
    }

    public final Bitmap getSafeThumbnail(Context context, long id, String path, int width, int height) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            if (id != -1) {
                Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id);
                Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
                return context.getContentResolver().loadThumbnail(uriWithAppendedId, new Size(width, height), null);
            }
            byte[] thumbnail = new ExifInterface(path).getThumbnail();
            if (thumbnail != null) {
                return NBSBitmapFactoryInstrumentation.decodeByteArray(thumbnail, 0, thumbnail.length);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final List<MediaData> getSelectedList() {
        return this.selectedList;
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        this.listener = null;
        List<MediaData> list = this.selectedList;
        if (list != null) {
            list.clear();
        }
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // com.disney.wdpro.mstemplate.base.BaseViewModel, androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final void setListener(MediaListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
