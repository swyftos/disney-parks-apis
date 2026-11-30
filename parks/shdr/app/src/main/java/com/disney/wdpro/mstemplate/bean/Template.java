package com.disney.wdpro.mstemplate.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.UnstableApi;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.google.android.games.paddleboat.GameControllerManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\bI\b\u0087\b\u0018\u00002\u00020\u0001B±\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\u001c\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000e¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u000e¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b/\u0010,J\u001a\u00102\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010.\"\u0004\b6\u00107R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u00104\u001a\u0004\b8\u0010.\"\u0004\b9\u00107R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00104\u001a\u0004\b:\u0010.\"\u0004\b;\u00107R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00104\u001a\u0004\b<\u0010.\"\u0004\b=\u00107R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00104\u001a\u0004\b>\u0010.\"\u0004\b?\u00107R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00104\u001a\u0004\b@\u0010.\"\u0004\bA\u00107R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00104\u001a\u0004\bB\u0010.\"\u0004\bC\u00107R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00104\u001a\u0004\bD\u0010.\"\u0004\bE\u00107R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00104\u001a\u0004\bF\u0010.\"\u0004\bG\u00107R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010M\u001a\u0004\bN\u0010,\"\u0004\bO\u0010PR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010M\u001a\u0004\bQ\u0010,\"\u0004\bR\u0010PR\"\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010M\u001a\u0004\bS\u0010,\"\u0004\bT\u0010PR\"\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010M\u001a\u0004\bU\u0010,\"\u0004\bV\u0010PR\"\u0010\u0013\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010M\u001a\u0004\bW\u0010,\"\u0004\bX\u0010PR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010\u0016\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010M\u001a\u0004\b^\u0010,\"\u0004\b_\u0010PR\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00104\u001a\u0004\b`\u0010.\"\u0004\ba\u00107R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010\u001a\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010M\u001a\u0004\bg\u0010,\"\u0004\bh\u0010PR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u00104\u001a\u0004\bi\u0010.\"\u0004\bj\u00107R\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010k\u001a\u0004\b\u001d\u0010l\"\u0004\bm\u0010nR\"\u0010\u001e\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010k\u001a\u0004\bo\u0010l\"\u0004\bp\u0010nR$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00104\u001a\u0004\bq\u0010.\"\u0004\br\u00107R\"\u0010 \u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010k\u001a\u0004\bs\u0010l\"\u0004\bt\u0010nR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u00104\u001a\u0004\bu\u0010.\"\u0004\bv\u00107R$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u00104\u001a\u0004\bw\u0010.\"\u0004\bx\u00107¨\u0006y"}, d2 = {"Lcom/disney/wdpro/mstemplate/bean/Template;", "Landroid/os/Parcelable;", "", "id", "displayName", "description", "descriptionZhCn", "coverUrl", "previewVideoUrl", "infoUrl", "packageInfo", "packageUrl", "", "duration", "", "shotsNumber", "useNum", "likeNum", "supportedAspectRatio", "defaultAspectRatio", "Lcom/disney/wdpro/mstemplate/bean/UserInfo;", "userInfo", "version", "createTime", "", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "showBindStatus", "bindMessage", "", "isSdcardTemplate", "showLimitTag", "limitTagContent", "unlocked", "packageName", "packageImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIIIILcom/disney/wdpro/mstemplate/bean/UserInfo;ILjava/lang/String;FILjava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "setId", "(Ljava/lang/String;)V", "getDisplayName", "setDisplayName", "getDescription", "setDescription", "getDescriptionZhCn", "setDescriptionZhCn", "getCoverUrl", "setCoverUrl", "getPreviewVideoUrl", "setPreviewVideoUrl", "getInfoUrl", "setInfoUrl", "getPackageInfo", "setPackageInfo", "getPackageUrl", "setPackageUrl", "J", "getDuration", "()J", "setDuration", "(J)V", "I", "getShotsNumber", "setShotsNumber", "(I)V", "getUseNum", "setUseNum", "getLikeNum", "setLikeNum", "getSupportedAspectRatio", "setSupportedAspectRatio", "getDefaultAspectRatio", "setDefaultAspectRatio", "Lcom/disney/wdpro/mstemplate/bean/UserInfo;", HybridActionConstants.ACTION_GET_USER_INFO, "()Lcom/disney/wdpro/mstemplate/bean/UserInfo;", "setUserInfo", "(Lcom/disney/wdpro/mstemplate/bean/UserInfo;)V", "getVersion", "setVersion", "getCreateTime", "setCreateTime", "F", "getRatio", "()F", "setRatio", "(F)V", "getShowBindStatus", "setShowBindStatus", "getBindMessage", "setBindMessage", "Z", "()Z", "setSdcardTemplate", "(Z)V", "getShowLimitTag", "setShowLimitTag", "getLimitTagContent", "setLimitTagContent", "getUnlocked", "setUnlocked", "getPackageName", "setPackageName", "getPackageImage", "setPackageImage", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@UnstableApi
public final /* data */ class Template implements Parcelable {
    public static final Parcelable.Creator<Template> CREATOR = new Creator();
    private String bindMessage;
    private String coverUrl;
    private String createTime;
    private int defaultAspectRatio;
    private String description;
    private String descriptionZhCn;
    private String displayName;
    private long duration;
    private String id;
    private String infoUrl;
    private boolean isSdcardTemplate;
    private int likeNum;
    private String limitTagContent;
    private String packageImage;
    private String packageInfo;
    private String packageName;
    private String packageUrl;
    private String previewVideoUrl;
    private float ratio;
    private int shotsNumber;
    private int showBindStatus;
    private boolean showLimitTag;
    private int supportedAspectRatio;
    private boolean unlocked;
    private int useNum;
    private UserInfo userInfo;
    private int version;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Template> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Template createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            long j = parcel.readLong();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            UserInfo userInfoCreateFromParcel = parcel.readInt() == 0 ? null : UserInfo.CREATOR.createFromParcel(parcel);
            int i6 = parcel.readInt();
            String string10 = parcel.readString();
            float f = parcel.readFloat();
            int i7 = parcel.readInt();
            String string11 = parcel.readString();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            return new Template(string, string2, string3, string4, string5, string6, string7, string8, string9, j, i, i2, i3, i4, i5, userInfoCreateFromParcel, i6, string10, f, i7, string11, z, z2, parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Template[] newArray(int i) {
            return new Template[i];
        }
    }

    public Template(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, int i, int i2, int i3, int i4, int i5, UserInfo userInfo, int i6, String createTime, float f, int i7, String str10, boolean z, boolean z2, String str11, boolean z3, String str12, String str13) {
        Intrinsics.checkNotNullParameter(createTime, "createTime");
        this.id = str;
        this.displayName = str2;
        this.description = str3;
        this.descriptionZhCn = str4;
        this.coverUrl = str5;
        this.previewVideoUrl = str6;
        this.infoUrl = str7;
        this.packageInfo = str8;
        this.packageUrl = str9;
        this.duration = j;
        this.shotsNumber = i;
        this.useNum = i2;
        this.likeNum = i3;
        this.supportedAspectRatio = i4;
        this.defaultAspectRatio = i5;
        this.userInfo = userInfo;
        this.version = i6;
        this.createTime = createTime;
        this.ratio = f;
        this.showBindStatus = i7;
        this.bindMessage = str10;
        this.isSdcardTemplate = z;
        this.showLimitTag = z2;
        this.limitTagContent = str11;
        this.unlocked = z3;
        this.packageName = str12;
        this.packageImage = str13;
    }

    public /* synthetic */ Template(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j, int i, int i2, int i3, int i4, int i5, UserInfo userInfo, int i6, String str10, float f, int i7, String str11, boolean z, boolean z2, String str12, boolean z3, String str13, String str14, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? null : str, (i8 & 2) != 0 ? null : str2, (i8 & 4) != 0 ? null : str3, (i8 & 8) != 0 ? null : str4, (i8 & 16) != 0 ? null : str5, (i8 & 32) != 0 ? null : str6, (i8 & 64) != 0 ? null : str7, (i8 & 128) != 0 ? null : str8, (i8 & 256) != 0 ? null : str9, (i8 & 512) != 0 ? 0L : j, (i8 & 1024) != 0 ? 0 : i, (i8 & 2048) != 0 ? 0 : i2, (i8 & 4096) != 0 ? 0 : i3, (i8 & 8192) != 0 ? 0 : i4, (i8 & 16384) != 0 ? 0 : i5, (i8 & 32768) != 0 ? null : userInfo, (i8 & 65536) != 0 ? 0 : i6, (i8 & 131072) != 0 ? "" : str10, (i8 & 262144) != 0 ? 0.0f : f, (i8 & PKIFailureInfo.signerNotTrusted) != 0 ? 0 : i7, (i8 & 1048576) != 0 ? null : str11, (i8 & 2097152) != 0 ? false : z, (i8 & 4194304) != 0 ? false : z2, (i8 & 8388608) != 0 ? null : str12, (i8 & GameControllerManager.DEVICEFLAG_LIGHT_PLAYER) != 0 ? false : z3, (i8 & GameControllerManager.DEVICEFLAG_LIGHT_RGB) != 0 ? null : str13, (i8 & 67108864) != 0 ? null : str14);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template)) {
            return false;
        }
        Template template = (Template) other;
        return Intrinsics.areEqual(this.id, template.id) && Intrinsics.areEqual(this.displayName, template.displayName) && Intrinsics.areEqual(this.description, template.description) && Intrinsics.areEqual(this.descriptionZhCn, template.descriptionZhCn) && Intrinsics.areEqual(this.coverUrl, template.coverUrl) && Intrinsics.areEqual(this.previewVideoUrl, template.previewVideoUrl) && Intrinsics.areEqual(this.infoUrl, template.infoUrl) && Intrinsics.areEqual(this.packageInfo, template.packageInfo) && Intrinsics.areEqual(this.packageUrl, template.packageUrl) && this.duration == template.duration && this.shotsNumber == template.shotsNumber && this.useNum == template.useNum && this.likeNum == template.likeNum && this.supportedAspectRatio == template.supportedAspectRatio && this.defaultAspectRatio == template.defaultAspectRatio && Intrinsics.areEqual(this.userInfo, template.userInfo) && this.version == template.version && Intrinsics.areEqual(this.createTime, template.createTime) && Float.compare(this.ratio, template.ratio) == 0 && this.showBindStatus == template.showBindStatus && Intrinsics.areEqual(this.bindMessage, template.bindMessage) && this.isSdcardTemplate == template.isSdcardTemplate && this.showLimitTag == template.showLimitTag && Intrinsics.areEqual(this.limitTagContent, template.limitTagContent) && this.unlocked == template.unlocked && Intrinsics.areEqual(this.packageName, template.packageName) && Intrinsics.areEqual(this.packageImage, template.packageImage);
    }

    public final String getCreateTime() {
        return this.createTime;
    }

    public final int getDefaultAspectRatio() {
        return this.defaultAspectRatio;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLimitTagContent() {
        return this.limitTagContent;
    }

    public final String getPackageImage() {
        return this.packageImage;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getPackageUrl() {
        return this.packageUrl;
    }

    public final String getPreviewVideoUrl() {
        return this.previewVideoUrl;
    }

    public final int getShowBindStatus() {
        return this.showBindStatus;
    }

    public final boolean getShowLimitTag() {
        return this.showLimitTag;
    }

    public final boolean getUnlocked() {
        return this.unlocked;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.descriptionZhCn;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coverUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.previewVideoUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.infoUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.packageInfo;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.packageUrl;
        int iHashCode9 = (((((((((((((iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.shotsNumber)) * 31) + Integer.hashCode(this.useNum)) * 31) + Integer.hashCode(this.likeNum)) * 31) + Integer.hashCode(this.supportedAspectRatio)) * 31) + Integer.hashCode(this.defaultAspectRatio)) * 31;
        UserInfo userInfo = this.userInfo;
        int iHashCode10 = (((((((((iHashCode9 + (userInfo == null ? 0 : userInfo.hashCode())) * 31) + Integer.hashCode(this.version)) * 31) + this.createTime.hashCode()) * 31) + Float.hashCode(this.ratio)) * 31) + Integer.hashCode(this.showBindStatus)) * 31;
        String str10 = this.bindMessage;
        int iHashCode11 = (((((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.isSdcardTemplate)) * 31) + Boolean.hashCode(this.showLimitTag)) * 31;
        String str11 = this.limitTagContent;
        int iHashCode12 = (((iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.unlocked)) * 31;
        String str12 = this.packageName;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.packageImage;
        return iHashCode13 + (str13 != null ? str13.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isSdcardTemplate, reason: from getter */
    public final boolean getIsSdcardTemplate() {
        return this.isSdcardTemplate;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setCreateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createTime = str;
    }

    public final void setDefaultAspectRatio(int i) {
        this.defaultAspectRatio = i;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDescriptionZhCn(String str) {
        this.descriptionZhCn = str;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLimitTagContent(String str) {
        this.limitTagContent = str;
    }

    public final void setPackageImage(String str) {
        this.packageImage = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPackageUrl(String str) {
        this.packageUrl = str;
    }

    public final void setPreviewVideoUrl(String str) {
        this.previewVideoUrl = str;
    }

    public final void setSdcardTemplate(boolean z) {
        this.isSdcardTemplate = z;
    }

    public final void setShotsNumber(int i) {
        this.shotsNumber = i;
    }

    public final void setShowBindStatus(int i) {
        this.showBindStatus = i;
    }

    public final void setShowLimitTag(boolean z) {
        this.showLimitTag = z;
    }

    public final void setUnlocked(boolean z) {
        this.unlocked = z;
    }

    public final void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }

    public String toString() {
        return "Template(id=" + this.id + ", displayName=" + this.displayName + ", description=" + this.description + ", descriptionZhCn=" + this.descriptionZhCn + ", coverUrl=" + this.coverUrl + ", previewVideoUrl=" + this.previewVideoUrl + ", infoUrl=" + this.infoUrl + ", packageInfo=" + this.packageInfo + ", packageUrl=" + this.packageUrl + ", duration=" + this.duration + ", shotsNumber=" + this.shotsNumber + ", useNum=" + this.useNum + ", likeNum=" + this.likeNum + ", supportedAspectRatio=" + this.supportedAspectRatio + ", defaultAspectRatio=" + this.defaultAspectRatio + ", userInfo=" + this.userInfo + ", version=" + this.version + ", createTime=" + this.createTime + ", ratio=" + this.ratio + ", showBindStatus=" + this.showBindStatus + ", bindMessage=" + this.bindMessage + ", isSdcardTemplate=" + this.isSdcardTemplate + ", showLimitTag=" + this.showLimitTag + ", limitTagContent=" + this.limitTagContent + ", unlocked=" + this.unlocked + ", packageName=" + this.packageName + ", packageImage=" + this.packageImage + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.displayName);
        dest.writeString(this.description);
        dest.writeString(this.descriptionZhCn);
        dest.writeString(this.coverUrl);
        dest.writeString(this.previewVideoUrl);
        dest.writeString(this.infoUrl);
        dest.writeString(this.packageInfo);
        dest.writeString(this.packageUrl);
        dest.writeLong(this.duration);
        dest.writeInt(this.shotsNumber);
        dest.writeInt(this.useNum);
        dest.writeInt(this.likeNum);
        dest.writeInt(this.supportedAspectRatio);
        dest.writeInt(this.defaultAspectRatio);
        UserInfo userInfo = this.userInfo;
        if (userInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            userInfo.writeToParcel(dest, flags);
        }
        dest.writeInt(this.version);
        dest.writeString(this.createTime);
        dest.writeFloat(this.ratio);
        dest.writeInt(this.showBindStatus);
        dest.writeString(this.bindMessage);
        dest.writeInt(this.isSdcardTemplate ? 1 : 0);
        dest.writeInt(this.showLimitTag ? 1 : 0);
        dest.writeString(this.limitTagContent);
        dest.writeInt(this.unlocked ? 1 : 0);
        dest.writeString(this.packageName);
        dest.writeString(this.packageImage);
    }
}
