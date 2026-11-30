package com.disney.wdpro.hawkeye.domain.guest_products.model;

import android.os.Parcel;
import android.os.Parcelable;
import bs.c;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0003:;<B_\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0016J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b-\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b.\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b/\u0010\u001eR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b9\u0010\u001e¨\u0006="}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", StringUtils.EMPTY, "name", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "associatedGuest", "id", "publicId", "mapInUse", "Ljava/time/LocalDateTime;", "linkedDate", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "update", "Lbs/c;", "activationState", "xbandId", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;Lbs/c;Ljava/lang/String;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/lang/String;", "getName", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "a", "()Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "getId", "d", "c", "Ljava/time/LocalDateTime;", "b", "()Ljava/time/LocalDateTime;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "e", "()Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "Lbs/c;", "getActivationState", "()Lbs/c;", "f", "HawkeyeMbpSoftwareInfo", "HawkeyeMbpFirmwareData", "HawkeyeMbpAssetsData", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMagicBandPlusDetails implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HawkeyeMagicBandPlusDetails> CREATOR = new a();

    @Nullable
    private final c activationState;

    @Nullable
    private final MAAssetType asset;

    @Nullable
    private final HawkeyeProduct.HawkeyeProductAssociatedGuest associatedGuest;

    @NotNull
    private final String id;

    @NotNull
    private final LocalDateTime linkedDate;

    @NotNull
    private final String mapInUse;

    @NotNull
    private final String name;

    @NotNull
    private final String publicId;

    @NotNull
    private final HawkeyeMbpSoftwareInfo update;

    @NotNull
    private final String xbandId;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001'B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0017R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "currentAssetMap", "mostRecentVersion", StringUtils.EMPTY, StringUtils.EMPTY, "mostRecentLightSequences", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "mostRecentPersonalizedColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;)Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "f", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "e", "()Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "HawkeyeMbpPersonalizedColor", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpAssetsData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<HawkeyeMbpAssetsData> CREATOR = new a();

        @NotNull
        private final String currentAssetMap;

        @NotNull
        private final Map<Integer, String> mostRecentLightSequences;

        @Nullable
        private final HawkeyeMbpPersonalizedColor mostRecentPersonalizedColor;

        @NotNull
        private final String mostRecentVersion;

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b'\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b(\u0010\u000f¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData$HawkeyeMbpPersonalizedColor;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "red0", "green0", "blue0", "red1", "green1", "blue1", "red2", "green2", "blue2", "<init>", "(IIIIIIIII)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "I", "g", "d", "a", "h", "e", "b", "i", "f", "c", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class HawkeyeMbpPersonalizedColor implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<HawkeyeMbpPersonalizedColor> CREATOR = new a();
            private final int blue0;
            private final int blue1;
            private final int blue2;
            private final int green0;
            private final int green1;
            private final int green2;
            private final int red0;
            private final int red1;
            private final int red2;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Parcelable.Creator<HawkeyeMbpPersonalizedColor> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final HawkeyeMbpPersonalizedColor createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new HawkeyeMbpPersonalizedColor(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final HawkeyeMbpPersonalizedColor[] newArray(int i) {
                    return new HawkeyeMbpPersonalizedColor[i];
                }
            }

            public HawkeyeMbpPersonalizedColor() {
                this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, null);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getBlue0() {
                return this.blue0;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getBlue1() {
                return this.blue1;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getBlue2() {
                return this.blue2;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getGreen0() {
                return this.green0;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final int getGreen1() {
                return this.green1;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HawkeyeMbpPersonalizedColor)) {
                    return false;
                }
                HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor = (HawkeyeMbpPersonalizedColor) other;
                return this.red0 == hawkeyeMbpPersonalizedColor.red0 && this.green0 == hawkeyeMbpPersonalizedColor.green0 && this.blue0 == hawkeyeMbpPersonalizedColor.blue0 && this.red1 == hawkeyeMbpPersonalizedColor.red1 && this.green1 == hawkeyeMbpPersonalizedColor.green1 && this.blue1 == hawkeyeMbpPersonalizedColor.blue1 && this.red2 == hawkeyeMbpPersonalizedColor.red2 && this.green2 == hawkeyeMbpPersonalizedColor.green2 && this.blue2 == hawkeyeMbpPersonalizedColor.blue2;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final int getGreen2() {
                return this.green2;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final int getRed0() {
                return this.red0;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final int getRed1() {
                return this.red1;
            }

            public int hashCode() {
                return (((((((((((((((Integer.hashCode(this.red0) * 31) + Integer.hashCode(this.green0)) * 31) + Integer.hashCode(this.blue0)) * 31) + Integer.hashCode(this.red1)) * 31) + Integer.hashCode(this.green1)) * 31) + Integer.hashCode(this.blue1)) * 31) + Integer.hashCode(this.red2)) * 31) + Integer.hashCode(this.green2)) * 31) + Integer.hashCode(this.blue2);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final int getRed2() {
                return this.red2;
            }

            @NotNull
            public String toString() {
                return "HawkeyeMbpPersonalizedColor(red0=" + this.red0 + ", green0=" + this.green0 + ", blue0=" + this.blue0 + ", red1=" + this.red1 + ", green1=" + this.green1 + ", blue1=" + this.blue1 + ", red2=" + this.red2 + ", green2=" + this.green2 + ", blue2=" + this.blue2 + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(this.red0);
                dest.writeInt(this.green0);
                dest.writeInt(this.blue0);
                dest.writeInt(this.red1);
                dest.writeInt(this.green1);
                dest.writeInt(this.blue1);
                dest.writeInt(this.red2);
                dest.writeInt(this.green2);
                dest.writeInt(this.blue2);
            }

            public HawkeyeMbpPersonalizedColor(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                this.red0 = i;
                this.green0 = i2;
                this.blue0 = i3;
                this.red1 = i4;
                this.green1 = i5;
                this.blue1 = i6;
                this.red2 = i7;
                this.green2 = i8;
                this.blue2 = i9;
            }

            public /* synthetic */ HawkeyeMbpPersonalizedColor(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? 0 : i, (i10 & 2) != 0 ? 0 : i2, (i10 & 4) != 0 ? 0 : i3, (i10 & 8) != 0 ? 0 : i4, (i10 & 16) != 0 ? 0 : i5, (i10 & 32) != 0 ? 0 : i6, (i10 & 64) != 0 ? 0 : i7, (i10 & 128) != 0 ? 0 : i8, (i10 & 256) != 0 ? 0 : i9);
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeMbpAssetsData> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMbpAssetsData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(Integer.valueOf(parcel.readInt()), parcel.readString());
                }
                return new HawkeyeMbpAssetsData(string, string2, linkedHashMap, parcel.readInt() == 0 ? null : HawkeyeMbpPersonalizedColor.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMbpAssetsData[] newArray(int i) {
                return new HawkeyeMbpAssetsData[i];
            }
        }

        public HawkeyeMbpAssetsData(@NotNull String str, @NotNull String str2, @NotNull Map<Integer, String> map, @Nullable HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor) {
            Intrinsics.checkNotNullParameter(str, "currentAssetMap");
            Intrinsics.checkNotNullParameter(str2, "mostRecentVersion");
            Intrinsics.checkNotNullParameter(map, "mostRecentLightSequences");
            this.currentAssetMap = str;
            this.mostRecentVersion = str2;
            this.mostRecentLightSequences = map;
            this.mostRecentPersonalizedColor = hawkeyeMbpPersonalizedColor;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HawkeyeMbpAssetsData b(HawkeyeMbpAssetsData hawkeyeMbpAssetsData, String str, String str2, Map map, HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hawkeyeMbpAssetsData.currentAssetMap;
            }
            if ((i & 2) != 0) {
                str2 = hawkeyeMbpAssetsData.mostRecentVersion;
            }
            if ((i & 4) != 0) {
                map = hawkeyeMbpAssetsData.mostRecentLightSequences;
            }
            if ((i & 8) != 0) {
                hawkeyeMbpPersonalizedColor = hawkeyeMbpAssetsData.mostRecentPersonalizedColor;
            }
            return hawkeyeMbpAssetsData.a(str, str2, map, hawkeyeMbpPersonalizedColor);
        }

        @NotNull
        public final HawkeyeMbpAssetsData a(@NotNull String currentAssetMap, @NotNull String mostRecentVersion, @NotNull Map<Integer, String> mostRecentLightSequences, @Nullable HawkeyeMbpPersonalizedColor mostRecentPersonalizedColor) {
            Intrinsics.checkNotNullParameter(currentAssetMap, "currentAssetMap");
            Intrinsics.checkNotNullParameter(mostRecentVersion, "mostRecentVersion");
            Intrinsics.checkNotNullParameter(mostRecentLightSequences, "mostRecentLightSequences");
            return new HawkeyeMbpAssetsData(currentAssetMap, mostRecentVersion, mostRecentLightSequences, mostRecentPersonalizedColor);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCurrentAssetMap() {
            return this.currentAssetMap;
        }

        @NotNull
        public final Map<Integer, String> d() {
            return this.mostRecentLightSequences;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeMbpPersonalizedColor getMostRecentPersonalizedColor() {
            return this.mostRecentPersonalizedColor;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpAssetsData)) {
                return false;
            }
            HawkeyeMbpAssetsData hawkeyeMbpAssetsData = (HawkeyeMbpAssetsData) other;
            return Intrinsics.areEqual(this.currentAssetMap, hawkeyeMbpAssetsData.currentAssetMap) && Intrinsics.areEqual(this.mostRecentVersion, hawkeyeMbpAssetsData.mostRecentVersion) && Intrinsics.areEqual(this.mostRecentLightSequences, hawkeyeMbpAssetsData.mostRecentLightSequences) && Intrinsics.areEqual(this.mostRecentPersonalizedColor, hawkeyeMbpAssetsData.mostRecentPersonalizedColor);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getMostRecentVersion() {
            return this.mostRecentVersion;
        }

        public int hashCode() {
            int iHashCode = ((((this.currentAssetMap.hashCode() * 31) + this.mostRecentVersion.hashCode()) * 31) + this.mostRecentLightSequences.hashCode()) * 31;
            HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor = this.mostRecentPersonalizedColor;
            return iHashCode + (hawkeyeMbpPersonalizedColor == null ? 0 : hawkeyeMbpPersonalizedColor.hashCode());
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpAssetsData(currentAssetMap=" + this.currentAssetMap + ", mostRecentVersion=" + this.mostRecentVersion + ", mostRecentLightSequences=" + this.mostRecentLightSequences + ", mostRecentPersonalizedColor=" + this.mostRecentPersonalizedColor + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.currentAssetMap);
            dest.writeString(this.mostRecentVersion);
            Map<Integer, String> map = this.mostRecentLightSequences;
            dest.writeInt(map.size());
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                dest.writeInt(entry.getKey().intValue());
                dest.writeString(entry.getValue());
            }
            HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColor = this.mostRecentPersonalizedColor;
            if (hawkeyeMbpPersonalizedColor == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                hawkeyeMbpPersonalizedColor.writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "mostRecentVersion", "downloadLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpFirmwareData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<HawkeyeMbpFirmwareData> CREATOR = new a();

        @NotNull
        private final String downloadLink;

        @NotNull
        private final String mostRecentVersion;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeMbpFirmwareData> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMbpFirmwareData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMbpFirmwareData(parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMbpFirmwareData[] newArray(int i) {
                return new HawkeyeMbpFirmwareData[i];
            }
        }

        public HawkeyeMbpFirmwareData(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "mostRecentVersion");
            Intrinsics.checkNotNullParameter(str2, "downloadLink");
            this.mostRecentVersion = str;
            this.downloadLink = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDownloadLink() {
            return this.downloadLink;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMostRecentVersion() {
            return this.mostRecentVersion;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpFirmwareData)) {
                return false;
            }
            HawkeyeMbpFirmwareData hawkeyeMbpFirmwareData = (HawkeyeMbpFirmwareData) other;
            return Intrinsics.areEqual(this.mostRecentVersion, hawkeyeMbpFirmwareData.mostRecentVersion) && Intrinsics.areEqual(this.downloadLink, hawkeyeMbpFirmwareData.downloadLink);
        }

        public int hashCode() {
            return (this.mostRecentVersion.hashCode() * 31) + this.downloadLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpFirmwareData(mostRecentVersion=" + this.mostRecentVersion + ", downloadLink=" + this.downloadLink + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mostRecentVersion);
            dest.writeString(this.downloadLink);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpSoftwareInfo;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "firmwareData", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "assetData", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "b", "()Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpFirmwareData;", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "a", "()Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails$HawkeyeMbpAssetsData;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpSoftwareInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<HawkeyeMbpSoftwareInfo> CREATOR = new a();

        @NotNull
        private final HawkeyeMbpAssetsData assetData;

        @NotNull
        private final HawkeyeMbpFirmwareData firmwareData;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeMbpSoftwareInfo> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMbpSoftwareInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeMbpSoftwareInfo(HawkeyeMbpFirmwareData.CREATOR.createFromParcel(parcel), HawkeyeMbpAssetsData.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeMbpSoftwareInfo[] newArray(int i) {
                return new HawkeyeMbpSoftwareInfo[i];
            }
        }

        public HawkeyeMbpSoftwareInfo(@NotNull HawkeyeMbpFirmwareData hawkeyeMbpFirmwareData, @NotNull HawkeyeMbpAssetsData hawkeyeMbpAssetsData) {
            Intrinsics.checkNotNullParameter(hawkeyeMbpFirmwareData, "firmwareData");
            Intrinsics.checkNotNullParameter(hawkeyeMbpAssetsData, "assetData");
            this.firmwareData = hawkeyeMbpFirmwareData;
            this.assetData = hawkeyeMbpAssetsData;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final HawkeyeMbpAssetsData getAssetData() {
            return this.assetData;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final HawkeyeMbpFirmwareData getFirmwareData() {
            return this.firmwareData;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpSoftwareInfo)) {
                return false;
            }
            HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo = (HawkeyeMbpSoftwareInfo) other;
            return Intrinsics.areEqual(this.firmwareData, hawkeyeMbpSoftwareInfo.firmwareData) && Intrinsics.areEqual(this.assetData, hawkeyeMbpSoftwareInfo.assetData);
        }

        public int hashCode() {
            return (this.firmwareData.hashCode() * 31) + this.assetData.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpSoftwareInfo(firmwareData=" + this.firmwareData + ", assetData=" + this.assetData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.firmwareData.writeToParcel(dest, flags);
            this.assetData.writeToParcel(dest, flags);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeMagicBandPlusDetails> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMagicBandPlusDetails createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeMagicBandPlusDetails(parcel.readParcelable(HawkeyeMagicBandPlusDetails.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : HawkeyeProduct.HawkeyeProductAssociatedGuest.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), (LocalDateTime) parcel.readSerializable(), HawkeyeMbpSoftwareInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? c.valueOf(parcel.readString()) : null, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMagicBandPlusDetails[] newArray(int i) {
            return new HawkeyeMagicBandPlusDetails[i];
        }
    }

    public HawkeyeMagicBandPlusDetails(@Nullable MAAssetType mAAssetType, @NotNull String str, @Nullable HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull LocalDateTime localDateTime, @NotNull HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfo, @Nullable c cVar, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "id");
        Intrinsics.checkNotNullParameter(str3, "publicId");
        Intrinsics.checkNotNullParameter(str4, "mapInUse");
        Intrinsics.checkNotNullParameter(localDateTime, "linkedDate");
        Intrinsics.checkNotNullParameter(hawkeyeMbpSoftwareInfo, "update");
        Intrinsics.checkNotNullParameter(str5, "xbandId");
        this.asset = mAAssetType;
        this.name = str;
        this.associatedGuest = hawkeyeProductAssociatedGuest;
        this.id = str2;
        this.publicId = str3;
        this.mapInUse = str4;
        this.linkedDate = localDateTime;
        this.update = hawkeyeMbpSoftwareInfo;
        this.activationState = cVar;
        this.xbandId = str5;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeProduct.HawkeyeProductAssociatedGuest getAssociatedGuest() {
        return this.associatedGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final LocalDateTime getLinkedDate() {
        return this.linkedDate;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMapInUse() {
        return this.mapInUse;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPublicId() {
        return this.publicId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeMbpSoftwareInfo getUpdate() {
        return this.update;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMagicBandPlusDetails)) {
            return false;
        }
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) other;
        return Intrinsics.areEqual(this.asset, hawkeyeMagicBandPlusDetails.asset) && Intrinsics.areEqual(this.name, hawkeyeMagicBandPlusDetails.name) && Intrinsics.areEqual(this.associatedGuest, hawkeyeMagicBandPlusDetails.associatedGuest) && Intrinsics.areEqual(this.id, hawkeyeMagicBandPlusDetails.id) && Intrinsics.areEqual(this.publicId, hawkeyeMagicBandPlusDetails.publicId) && Intrinsics.areEqual(this.mapInUse, hawkeyeMagicBandPlusDetails.mapInUse) && Intrinsics.areEqual(this.linkedDate, hawkeyeMagicBandPlusDetails.linkedDate) && Intrinsics.areEqual(this.update, hawkeyeMagicBandPlusDetails.update) && this.activationState == hawkeyeMagicBandPlusDetails.activationState && Intrinsics.areEqual(this.xbandId, hawkeyeMagicBandPlusDetails.xbandId);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getXbandId() {
        return this.xbandId;
    }

    public int hashCode() {
        MAAssetType mAAssetType = this.asset;
        int iHashCode = (((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.name.hashCode()) * 31;
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = this.associatedGuest;
        int iHashCode2 = (((((((((((iHashCode + (hawkeyeProductAssociatedGuest == null ? 0 : hawkeyeProductAssociatedGuest.hashCode())) * 31) + this.id.hashCode()) * 31) + this.publicId.hashCode()) * 31) + this.mapInUse.hashCode()) * 31) + this.linkedDate.hashCode()) * 31) + this.update.hashCode()) * 31;
        c cVar = this.activationState;
        return ((iHashCode2 + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.xbandId.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeMagicBandPlusDetails(asset=" + this.asset + ", name=" + this.name + ", associatedGuest=" + this.associatedGuest + ", id=" + this.id + ", publicId=" + this.publicId + ", mapInUse=" + this.mapInUse + ", linkedDate=" + this.linkedDate + ", update=" + this.update + ", activationState=" + this.activationState + ", xbandId=" + this.xbandId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.asset, flags);
        dest.writeString(this.name);
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = this.associatedGuest;
        if (hawkeyeProductAssociatedGuest == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            hawkeyeProductAssociatedGuest.writeToParcel(dest, flags);
        }
        dest.writeString(this.id);
        dest.writeString(this.publicId);
        dest.writeString(this.mapInUse);
        dest.writeSerializable(this.linkedDate);
        this.update.writeToParcel(dest, flags);
        c cVar = this.activationState;
        if (cVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(cVar.name());
        }
        dest.writeString(this.xbandId);
    }
}
