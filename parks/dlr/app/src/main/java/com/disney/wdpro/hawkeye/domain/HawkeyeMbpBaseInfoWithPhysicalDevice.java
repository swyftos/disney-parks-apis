package com.disney.wdpro.hawkeye.domain;

import android.os.Parcel;
import android.os.Parcelable;
import bs.b;
import bs.c;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "baseInfo", "Lmt/b;", "physicalDevice", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lmt/b;)V", "a", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;Lmt/b;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "c", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "Lmt/b;", "d", "()Lmt/b;", "HawkeyeMagicBandPlusBaseInfo", "HawkeyeMBPDetailsInfo", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMbpBaseInfoWithPhysicalDevice {

    @NotNull
    private final HawkeyeMagicBandPlusBaseInfo baseInfo;

    @Nullable
    private final HawkeyeDevice physicalDevice;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b%\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "vid", "displayVid", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "name", "Lbs/c;", "activationStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lbs/c;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lbs/c;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMagicBandPlusBaseInfo;", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "e", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "d", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "f", "Lbs/c;", "c", "()Lbs/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMagicBandPlusBaseInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<HawkeyeMagicBandPlusBaseInfo> CREATOR = new a();

        @Nullable
        private final c activationStatus;

        @Nullable
        private final MAAssetType asset;

        @NotNull
        private final String displayVid;

        @NotNull
        private final String name;

        @NotNull
        private final String vid;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeMagicBandPlusBaseInfo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMagicBandPlusBaseInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMagicBandPlusBaseInfo(parcel.readString(), parcel.readString(), parcel.readParcelable(HawkeyeMagicBandPlusBaseInfo.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : c.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMagicBandPlusBaseInfo[] newArray(int i) {
                return new HawkeyeMagicBandPlusBaseInfo[i];
            }
        }

        public HawkeyeMagicBandPlusBaseInfo(@NotNull String str, @NotNull String str2, @Nullable MAAssetType mAAssetType, @NotNull String str3, @Nullable c cVar) {
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(str2, "displayVid");
            Intrinsics.checkNotNullParameter(str3, "name");
            this.vid = str;
            this.displayVid = str2;
            this.asset = mAAssetType;
            this.name = str3;
            this.activationStatus = cVar;
        }

        public static /* synthetic */ HawkeyeMagicBandPlusBaseInfo b(HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, String str, String str2, MAAssetType mAAssetType, String str3, c cVar, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hawkeyeMagicBandPlusBaseInfo.vid;
            }
            if ((i & 2) != 0) {
                str2 = hawkeyeMagicBandPlusBaseInfo.displayVid;
            }
            if ((i & 4) != 0) {
                mAAssetType = hawkeyeMagicBandPlusBaseInfo.asset;
            }
            if ((i & 8) != 0) {
                str3 = hawkeyeMagicBandPlusBaseInfo.name;
            }
            if ((i & 16) != 0) {
                cVar = hawkeyeMagicBandPlusBaseInfo.activationStatus;
            }
            c cVar2 = cVar;
            MAAssetType mAAssetType2 = mAAssetType;
            return hawkeyeMagicBandPlusBaseInfo.a(str, str2, mAAssetType2, str3, cVar2);
        }

        @NotNull
        public final HawkeyeMagicBandPlusBaseInfo a(@NotNull String vid, @NotNull String displayVid, @Nullable MAAssetType asset, @NotNull String name, @Nullable c activationStatus) {
            Intrinsics.checkNotNullParameter(vid, "vid");
            Intrinsics.checkNotNullParameter(displayVid, "displayVid");
            Intrinsics.checkNotNullParameter(name, "name");
            return new HawkeyeMagicBandPlusBaseInfo(vid, displayVid, asset, name, activationStatus);
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final c getActivationStatus() {
            return this.activationStatus;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getDisplayVid() {
            return this.displayVid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMagicBandPlusBaseInfo)) {
                return false;
            }
            HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo = (HawkeyeMagicBandPlusBaseInfo) other;
            return Intrinsics.areEqual(this.vid, hawkeyeMagicBandPlusBaseInfo.vid) && Intrinsics.areEqual(this.displayVid, hawkeyeMagicBandPlusBaseInfo.displayVid) && Intrinsics.areEqual(this.asset, hawkeyeMagicBandPlusBaseInfo.asset) && Intrinsics.areEqual(this.name, hawkeyeMagicBandPlusBaseInfo.name) && this.activationStatus == hawkeyeMagicBandPlusBaseInfo.activationStatus;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        public int hashCode() {
            int iHashCode = ((this.vid.hashCode() * 31) + this.displayVid.hashCode()) * 31;
            MAAssetType mAAssetType = this.asset;
            int iHashCode2 = (((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.name.hashCode()) * 31;
            c cVar = this.activationStatus;
            return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMagicBandPlusBaseInfo(vid=" + this.vid + ", displayVid=" + this.displayVid + ", asset=" + this.asset + ", name=" + this.name + ", activationStatus=" + this.activationStatus + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.vid);
            dest.writeString(this.displayVid);
            dest.writeParcelable(this.asset, flags);
            dest.writeString(this.name);
            c cVar = this.activationStatus;
            if (cVar == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(cVar.name());
            }
        }
    }

    public HawkeyeMbpBaseInfoWithPhysicalDevice(@NotNull HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, @Nullable HawkeyeDevice hawkeyeDevice) {
        Intrinsics.checkNotNullParameter(hawkeyeMagicBandPlusBaseInfo, "baseInfo");
        this.baseInfo = hawkeyeMagicBandPlusBaseInfo;
        this.physicalDevice = hawkeyeDevice;
    }

    public static /* synthetic */ HawkeyeMbpBaseInfoWithPhysicalDevice b(HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice, HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfo, HawkeyeDevice hawkeyeDevice, int i, Object obj) {
        if ((i & 1) != 0) {
            hawkeyeMagicBandPlusBaseInfo = hawkeyeMbpBaseInfoWithPhysicalDevice.baseInfo;
        }
        if ((i & 2) != 0) {
            hawkeyeDevice = hawkeyeMbpBaseInfoWithPhysicalDevice.physicalDevice;
        }
        return hawkeyeMbpBaseInfoWithPhysicalDevice.a(hawkeyeMagicBandPlusBaseInfo, hawkeyeDevice);
    }

    @NotNull
    public final HawkeyeMbpBaseInfoWithPhysicalDevice a(@NotNull HawkeyeMagicBandPlusBaseInfo baseInfo, @Nullable HawkeyeDevice physicalDevice) {
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        return new HawkeyeMbpBaseInfoWithPhysicalDevice(baseInfo, physicalDevice);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeMagicBandPlusBaseInfo getBaseInfo() {
        return this.baseInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeDevice getPhysicalDevice() {
        return this.physicalDevice;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpBaseInfoWithPhysicalDevice)) {
            return false;
        }
        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) other;
        return Intrinsics.areEqual(this.baseInfo, hawkeyeMbpBaseInfoWithPhysicalDevice.baseInfo) && Intrinsics.areEqual(this.physicalDevice, hawkeyeMbpBaseInfoWithPhysicalDevice.physicalDevice);
    }

    public int hashCode() {
        int iHashCode = this.baseInfo.hashCode() * 31;
        HawkeyeDevice hawkeyeDevice = this.physicalDevice;
        return iHashCode + (hawkeyeDevice == null ? 0 : hawkeyeDevice.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeMbpBaseInfoWithPhysicalDevice(baseInfo=" + this.baseInfo + ", physicalDevice=" + this.physicalDevice + ")";
    }

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u00015BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u001a\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b4\u0010\u001c¨\u00066"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "publicId", "themeName", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "associatedGuest", StringUtils.EMPTY, "paired", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "updateDetail", "Ljava/time/LocalDateTime;", "linkedDate", "Lbs/b;", "state", "xbandId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;ZLcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;Ljava/time/LocalDateTime;Lbs/b;Ljava/lang/String;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "d", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "a", "()Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "Z", "b", "()Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "e", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "Ljava/time/LocalDateTime;", "getLinkedDate", "()Ljava/time/LocalDateTime;", "Lbs/b;", "getState", "()Lbs/b;", "f", "HawkeyeUpdateDetail", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMBPDetailsInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<HawkeyeMBPDetailsInfo> CREATOR = new a();

        @Nullable
        private final HawkeyeProduct.HawkeyeProductAssociatedGuest associatedGuest;

        @NotNull
        private final LocalDateTime linkedDate;
        private final boolean paired;

        @NotNull
        private final String publicId;

        @NotNull
        private final b state;

        @NotNull
        private final String themeName;

        @NotNull
        private final HawkeyeUpdateDetail updateDetail;

        @NotNull
        private final String xbandId;

        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo$HawkeyeUpdateDetail;", "Landroid/os/Parcelable;", "Lbs/a;", "quickUpdateStatus", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "detailedUpdateInformation", "<init>", "(Lbs/a;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lbs/a;", "b", "()Lbs/a;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "a", "()Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HawkeyeUpdateDetail implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<HawkeyeUpdateDetail> CREATOR = new a();

            @NotNull
            private final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo detailedUpdateInformation;

            @NotNull
            private final bs.a quickUpdateStatus;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<HawkeyeUpdateDetail> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final HawkeyeUpdateDetail createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new HawkeyeUpdateDetail(bs.a.valueOf(parcel.readString()), HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo.CREATOR.createFromParcel(parcel));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final HawkeyeUpdateDetail[] newArray(int i) {
                    return new HawkeyeUpdateDetail[i];
                }
            }

            public HawkeyeUpdateDetail(@NotNull bs.a aVar, @NotNull HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo) {
                Intrinsics.checkNotNullParameter(aVar, "quickUpdateStatus");
                Intrinsics.checkNotNullParameter(hawkeyeMbpSoftwareInfo, "detailedUpdateInformation");
                this.quickUpdateStatus = aVar;
                this.detailedUpdateInformation = hawkeyeMbpSoftwareInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo getDetailedUpdateInformation() {
                return this.detailedUpdateInformation;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final bs.a getQuickUpdateStatus() {
                return this.quickUpdateStatus;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HawkeyeUpdateDetail)) {
                    return false;
                }
                HawkeyeUpdateDetail hawkeyeUpdateDetail = (HawkeyeUpdateDetail) other;
                return this.quickUpdateStatus == hawkeyeUpdateDetail.quickUpdateStatus && Intrinsics.areEqual(this.detailedUpdateInformation, hawkeyeUpdateDetail.detailedUpdateInformation);
            }

            public int hashCode() {
                return (this.quickUpdateStatus.hashCode() * 31) + this.detailedUpdateInformation.hashCode();
            }

            @NotNull
            public String toString() {
                return "HawkeyeUpdateDetail(quickUpdateStatus=" + this.quickUpdateStatus + ", detailedUpdateInformation=" + this.detailedUpdateInformation + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.quickUpdateStatus.name());
                this.detailedUpdateInformation.writeToParcel(dest, flags);
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeMBPDetailsInfo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMBPDetailsInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMBPDetailsInfo(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : HawkeyeProduct.HawkeyeProductAssociatedGuest.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, HawkeyeUpdateDetail.CREATOR.createFromParcel(parcel), (LocalDateTime) parcel.readSerializable(), b.valueOf(parcel.readString()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMBPDetailsInfo[] newArray(int i) {
                return new HawkeyeMBPDetailsInfo[i];
            }
        }

        public HawkeyeMBPDetailsInfo(@NotNull String str, @NotNull String str2, @Nullable HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest, boolean z, @NotNull HawkeyeUpdateDetail hawkeyeUpdateDetail, @NotNull LocalDateTime localDateTime, @NotNull b bVar, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "publicId");
            Intrinsics.checkNotNullParameter(str2, "themeName");
            Intrinsics.checkNotNullParameter(hawkeyeUpdateDetail, "updateDetail");
            Intrinsics.checkNotNullParameter(localDateTime, "linkedDate");
            Intrinsics.checkNotNullParameter(bVar, "state");
            Intrinsics.checkNotNullParameter(str3, "xbandId");
            this.publicId = str;
            this.themeName = str2;
            this.associatedGuest = hawkeyeProductAssociatedGuest;
            this.paired = z;
            this.updateDetail = hawkeyeUpdateDetail;
            this.linkedDate = localDateTime;
            this.state = bVar;
            this.xbandId = str3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeProduct.HawkeyeProductAssociatedGuest getAssociatedGuest() {
            return this.associatedGuest;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getPaired() {
            return this.paired;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPublicId() {
            return this.publicId;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getThemeName() {
            return this.themeName;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeUpdateDetail getUpdateDetail() {
            return this.updateDetail;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMBPDetailsInfo)) {
                return false;
            }
            HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo = (HawkeyeMBPDetailsInfo) other;
            return Intrinsics.areEqual(this.publicId, hawkeyeMBPDetailsInfo.publicId) && Intrinsics.areEqual(this.themeName, hawkeyeMBPDetailsInfo.themeName) && Intrinsics.areEqual(this.associatedGuest, hawkeyeMBPDetailsInfo.associatedGuest) && this.paired == hawkeyeMBPDetailsInfo.paired && Intrinsics.areEqual(this.updateDetail, hawkeyeMBPDetailsInfo.updateDetail) && Intrinsics.areEqual(this.linkedDate, hawkeyeMBPDetailsInfo.linkedDate) && this.state == hawkeyeMBPDetailsInfo.state && Intrinsics.areEqual(this.xbandId, hawkeyeMBPDetailsInfo.xbandId);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getXbandId() {
            return this.xbandId;
        }

        public int hashCode() {
            int iHashCode = ((this.publicId.hashCode() * 31) + this.themeName.hashCode()) * 31;
            HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = this.associatedGuest;
            return ((((((((((iHashCode + (hawkeyeProductAssociatedGuest == null ? 0 : hawkeyeProductAssociatedGuest.hashCode())) * 31) + Boolean.hashCode(this.paired)) * 31) + this.updateDetail.hashCode()) * 31) + this.linkedDate.hashCode()) * 31) + this.state.hashCode()) * 31) + this.xbandId.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMBPDetailsInfo(publicId=" + this.publicId + ", themeName=" + this.themeName + ", associatedGuest=" + this.associatedGuest + ", paired=" + this.paired + ", updateDetail=" + this.updateDetail + ", linkedDate=" + this.linkedDate + ", state=" + this.state + ", xbandId=" + this.xbandId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.publicId);
            dest.writeString(this.themeName);
            HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = this.associatedGuest;
            if (hawkeyeProductAssociatedGuest == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                hawkeyeProductAssociatedGuest.writeToParcel(dest, flags);
            }
            dest.writeInt(this.paired ? 1 : 0);
            this.updateDetail.writeToParcel(dest, flags);
            dest.writeSerializable(this.linkedDate);
            dest.writeString(this.state.name());
            dest.writeString(this.xbandId);
        }

        public /* synthetic */ HawkeyeMBPDetailsInfo(String str, String str2, HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest, boolean z, HawkeyeUpdateDetail hawkeyeUpdateDetail, LocalDateTime localDateTime, b bVar, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : hawkeyeProductAssociatedGuest, z, hawkeyeUpdateDetail, localDateTime, bVar, str3);
        }
    }
}
