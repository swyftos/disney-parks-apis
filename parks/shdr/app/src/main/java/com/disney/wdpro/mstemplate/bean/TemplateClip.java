package com.disney.wdpro.mstemplate.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010!J¸\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\b\u0002\u0010\u0014\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b&\u0010!J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010%\"\u0004\b.\u0010/R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00100\u001a\u0004\b5\u00102\"\u0004\b6\u00104R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00109\u001a\u0004\b:\u0010!\"\u0004\b;\u0010<R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b=\u0010%\"\u0004\b>\u0010/R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00100\u001a\u0004\b?\u00102\"\u0004\b@\u00104R\"\u0010\f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00109\u001a\u0004\bA\u0010!\"\u0004\bB\u0010<R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010,\u001a\u0004\bC\u0010%\"\u0004\bD\u0010/R\"\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u00109\u001a\u0004\bE\u0010!\"\u0004\bF\u0010<R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00109\u001a\u0004\bG\u0010!\"\u0004\bH\u0010<R\"\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00109\u001a\u0004\bI\u0010!\"\u0004\bJ\u0010<R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010K\u001a\u0004\bP\u0010M\"\u0004\bQ\u0010OR\"\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00109\u001a\u0004\bR\u0010!\"\u0004\bS\u0010<¨\u0006T"}, d2 = {"Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "Landroid/os/Parcelable;", "", "filePath", "", "duration", "trimDuration", "trimIn", "", "type", "footageId", "inPoint", "trackIndex", "reversePath", "mediaType", "originalWidth", "originalHeight", "", "clipTrackIndexInTimelineList", "clipIndexInTimelineList", "clipIndex", "<init>", "(Ljava/lang/String;JJJILjava/lang/String;JILjava/lang/String;IIILjava/util/List;Ljava/util/List;I)V", "clip", "", "update", "(Lcom/disney/wdpro/mstemplate/bean/TemplateClip;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", UIProperty.action_type_copy, "(Ljava/lang/String;JJJILjava/lang/String;JILjava/lang/String;IIILjava/util/List;Ljava/util/List;I)Lcom/disney/wdpro/mstemplate/bean/TemplateClip;", "toString", "()Ljava/lang/String;", "hashCode", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFilePath", "setFilePath", "(Ljava/lang/String;)V", "J", "getDuration", "()J", "setDuration", "(J)V", "getTrimDuration", "setTrimDuration", "getTrimIn", "setTrimIn", "I", "getType", "setType", "(I)V", "getFootageId", "setFootageId", "getInPoint", "setInPoint", "getTrackIndex", "setTrackIndex", "getReversePath", "setReversePath", "getMediaType", "setMediaType", "getOriginalWidth", "setOriginalWidth", "getOriginalHeight", "setOriginalHeight", "Ljava/util/List;", "getClipTrackIndexInTimelineList", "()Ljava/util/List;", "setClipTrackIndexInTimelineList", "(Ljava/util/List;)V", "getClipIndexInTimelineList", "setClipIndexInTimelineList", "getClipIndex", "setClipIndex", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TemplateClip implements Parcelable {
    public static final Parcelable.Creator<TemplateClip> CREATOR = new Creator();
    private int clipIndex;
    private List<Integer> clipIndexInTimelineList;
    private List<Integer> clipTrackIndexInTimelineList;
    private long duration;
    private String filePath;
    private String footageId;
    private long inPoint;
    private int mediaType;
    private int originalHeight;
    private int originalWidth;
    private String reversePath;
    private int trackIndex;
    private long trimDuration;
    private long trimIn;
    private int type;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TemplateClip> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TemplateClip createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            int i = parcel.readInt();
            String string2 = parcel.readString();
            long j4 = parcel.readLong();
            int i2 = parcel.readInt();
            String string3 = parcel.readString();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i6);
            int i7 = 0;
            while (i7 != i6) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
                i7++;
                i6 = i6;
            }
            int i8 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i8);
            int i9 = 0;
            while (i9 != i8) {
                arrayList2.add(Integer.valueOf(parcel.readInt()));
                i9++;
                i8 = i8;
            }
            return new TemplateClip(string, j, j2, j3, i, string2, j4, i2, string3, i3, i4, i5, arrayList, arrayList2, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TemplateClip[] newArray(int i) {
            return new TemplateClip[i];
        }
    }

    public TemplateClip(String str, long j, long j2, long j3, int i, String str2, long j4, int i2, String str3, int i3, int i4, int i5, List clipTrackIndexInTimelineList, List clipIndexInTimelineList, int i6) {
        Intrinsics.checkNotNullParameter(clipTrackIndexInTimelineList, "clipTrackIndexInTimelineList");
        Intrinsics.checkNotNullParameter(clipIndexInTimelineList, "clipIndexInTimelineList");
        this.filePath = str;
        this.duration = j;
        this.trimDuration = j2;
        this.trimIn = j3;
        this.type = i;
        this.footageId = str2;
        this.inPoint = j4;
        this.trackIndex = i2;
        this.reversePath = str3;
        this.mediaType = i3;
        this.originalWidth = i4;
        this.originalHeight = i5;
        this.clipTrackIndexInTimelineList = clipTrackIndexInTimelineList;
        this.clipIndexInTimelineList = clipIndexInTimelineList;
        this.clipIndex = i6;
    }

    public /* synthetic */ TemplateClip(String str, long j, long j2, long j3, int i, String str2, long j4, int i2, String str3, int i3, int i4, int i5, List list, List list2, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? 0L : j, (i7 & 4) != 0 ? 0L : j2, (i7 & 8) != 0 ? 0L : j3, (i7 & 16) != 0 ? 0 : i, (i7 & 32) != 0 ? null : str2, (i7 & 64) == 0 ? j4 : 0L, (i7 & 128) != 0 ? 0 : i2, (i7 & 256) == 0 ? str3 : null, (i7 & 512) != 0 ? 0 : i3, (i7 & 1024) != 0 ? 0 : i4, (i7 & 2048) != 0 ? 0 : i5, (i7 & 4096) != 0 ? new ArrayList() : list, (i7 & 8192) != 0 ? new ArrayList() : list2, (i7 & 16384) != 0 ? 0 : i6);
    }

    public final TemplateClip copy(String filePath, long duration, long trimDuration, long trimIn, int type, String footageId, long inPoint, int trackIndex, String reversePath, int mediaType, int originalWidth, int originalHeight, List clipTrackIndexInTimelineList, List clipIndexInTimelineList, int clipIndex) {
        Intrinsics.checkNotNullParameter(clipTrackIndexInTimelineList, "clipTrackIndexInTimelineList");
        Intrinsics.checkNotNullParameter(clipIndexInTimelineList, "clipIndexInTimelineList");
        return new TemplateClip(filePath, duration, trimDuration, trimIn, type, footageId, inPoint, trackIndex, reversePath, mediaType, originalWidth, originalHeight, clipTrackIndexInTimelineList, clipIndexInTimelineList, clipIndex);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateClip)) {
            return false;
        }
        TemplateClip templateClip = (TemplateClip) other;
        return Intrinsics.areEqual(this.filePath, templateClip.filePath) && this.duration == templateClip.duration && this.trimDuration == templateClip.trimDuration && this.trimIn == templateClip.trimIn && this.type == templateClip.type && Intrinsics.areEqual(this.footageId, templateClip.footageId) && this.inPoint == templateClip.inPoint && this.trackIndex == templateClip.trackIndex && Intrinsics.areEqual(this.reversePath, templateClip.reversePath) && this.mediaType == templateClip.mediaType && this.originalWidth == templateClip.originalWidth && this.originalHeight == templateClip.originalHeight && Intrinsics.areEqual(this.clipTrackIndexInTimelineList, templateClip.clipTrackIndexInTimelineList) && Intrinsics.areEqual(this.clipIndexInTimelineList, templateClip.clipIndexInTimelineList) && this.clipIndex == templateClip.clipIndex;
    }

    public final int getClipIndex() {
        return this.clipIndex;
    }

    public final List getClipIndexInTimelineList() {
        return this.clipIndexInTimelineList;
    }

    public final List getClipTrackIndexInTimelineList() {
        return this.clipTrackIndexInTimelineList;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFootageId() {
        return this.footageId;
    }

    public final long getInPoint() {
        return this.inPoint;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getReversePath() {
        return this.reversePath;
    }

    public final int getTrackIndex() {
        return this.trackIndex;
    }

    public final long getTrimDuration() {
        return this.trimDuration;
    }

    public final long getTrimIn() {
        return this.trimIn;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.filePath;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + Long.hashCode(this.duration)) * 31) + Long.hashCode(this.trimDuration)) * 31) + Long.hashCode(this.trimIn)) * 31) + Integer.hashCode(this.type)) * 31;
        String str2 = this.footageId;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.inPoint)) * 31) + Integer.hashCode(this.trackIndex)) * 31;
        String str3 = this.reversePath;
        return ((((((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.mediaType)) * 31) + Integer.hashCode(this.originalWidth)) * 31) + Integer.hashCode(this.originalHeight)) * 31) + this.clipTrackIndexInTimelineList.hashCode()) * 31) + this.clipIndexInTimelineList.hashCode()) * 31) + Integer.hashCode(this.clipIndex);
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    public final void setReversePath(String str) {
        this.reversePath = str;
    }

    public String toString() {
        return "TemplateClip(filePath=" + this.filePath + ", duration=" + this.duration + ", trimDuration=" + this.trimDuration + ", trimIn=" + this.trimIn + ", type=" + this.type + ", footageId=" + this.footageId + ", inPoint=" + this.inPoint + ", trackIndex=" + this.trackIndex + ", reversePath=" + this.reversePath + ", mediaType=" + this.mediaType + ", originalWidth=" + this.originalWidth + ", originalHeight=" + this.originalHeight + ", clipTrackIndexInTimelineList=" + this.clipTrackIndexInTimelineList + ", clipIndexInTimelineList=" + this.clipIndexInTimelineList + ", clipIndex=" + this.clipIndex + ")";
    }

    public final void update(TemplateClip clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        this.filePath = clip.filePath;
        this.duration = clip.duration;
        this.trimDuration = clip.trimDuration;
        this.type = clip.type;
        this.footageId = clip.footageId;
        this.inPoint = clip.inPoint;
        this.trackIndex = clip.trackIndex;
        this.reversePath = clip.reversePath;
        this.clipIndex = clip.clipIndex;
        this.mediaType = clip.mediaType;
        this.trimIn = clip.trimIn;
        this.originalWidth = clip.originalWidth;
        this.originalHeight = clip.originalHeight;
        this.clipIndexInTimelineList = clip.clipIndexInTimelineList;
        this.clipTrackIndexInTimelineList = clip.clipTrackIndexInTimelineList;
        this.clipIndex = clip.clipIndex;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.filePath);
        dest.writeLong(this.duration);
        dest.writeLong(this.trimDuration);
        dest.writeLong(this.trimIn);
        dest.writeInt(this.type);
        dest.writeString(this.footageId);
        dest.writeLong(this.inPoint);
        dest.writeInt(this.trackIndex);
        dest.writeString(this.reversePath);
        dest.writeInt(this.mediaType);
        dest.writeInt(this.originalWidth);
        dest.writeInt(this.originalHeight);
        List<Integer> list = this.clipTrackIndexInTimelineList;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
        List<Integer> list2 = this.clipIndexInTimelineList;
        dest.writeInt(list2.size());
        Iterator<Integer> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeInt(it2.next().intValue());
        }
        dest.writeInt(this.clipIndex);
    }
}
