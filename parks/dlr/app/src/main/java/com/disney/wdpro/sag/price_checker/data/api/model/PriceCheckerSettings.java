package com.disney.wdpro.sag.price_checker.data.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001@Bq\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010(\u001a\u00020\bJ\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u00101\u001a\u00020\u000fHÆ\u0003J~\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u00103J\u0006\u00104\u001a\u00020\u0003J\u0013\u00105\u001a\u00020\b2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u0003HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001J\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b'\u0010\"¨\u0006A"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "Landroid/os/Parcelable;", "distanceInMeters", "", "geolocationCoordinates", "", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings$Coordinate;", "enableDiscountsInCart", "", "enableGeolocationValidation", "enableQRCodeBypassForGeolocationValidation", "enableCheckoutGeolocationValidation", "enableQRCodeBypassForCheckoutGeolocationValidation", "continuousScannerAutoDismissInSeconds", "priceChecker", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;)V", "getDistanceInMeters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGeolocationCoordinates", "()Ljava/util/List;", "getEnableDiscountsInCart", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnableGeolocationValidation", "getEnableQRCodeBypassForGeolocationValidation", "getEnableCheckoutGeolocationValidation", "getEnableQRCodeBypassForCheckoutGeolocationValidation", "getContinuousScannerAutoDismissInSeconds", "getPriceChecker", "()Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;", "isEnabled", "()Z", "scannerCoolDownInMillis", "", "getScannerCoolDownInMillis", "()J", "isMobileCheckoutOnPriceCheckerEnabled", "isStoreSettingsCompleted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;)Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "PriceChecker", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PriceCheckerSettings implements Parcelable {

    @Nullable
    private final Integer continuousScannerAutoDismissInSeconds;

    @Nullable
    private final Integer distanceInMeters;

    @Nullable
    private final Boolean enableCheckoutGeolocationValidation;

    @Nullable
    private final Boolean enableDiscountsInCart;

    @Nullable
    private final Boolean enableGeolocationValidation;

    @Nullable
    private final Boolean enableQRCodeBypassForCheckoutGeolocationValidation;

    @Nullable
    private final Boolean enableQRCodeBypassForGeolocationValidation;

    @Nullable
    private final List<StoreSettings.Coordinate> geolocationCoordinates;

    @NotNull
    private final PriceChecker priceChecker;

    @NotNull
    public static final Parcelable.Creator<PriceCheckerSettings> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PriceCheckerSettings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceCheckerSettings createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(StoreSettings.Coordinate.CREATOR.createFromParcel(parcel));
                }
            }
            return new PriceCheckerSettings(numValueOf, arrayList, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, PriceChecker.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PriceCheckerSettings[] newArray(int i) {
            return new PriceCheckerSettings[i];
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0005J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;", "Landroid/os/Parcelable;", "enabled", "", "scannerCooldown", "", "enableCTA", "<init>", "(ZIZ)V", "getEnabled", "()Z", "getScannerCooldown", "()I", "getEnableCTA", "component1", "component2", "component3", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class PriceChecker implements Parcelable {
        private final boolean enableCTA;
        private final boolean enabled;
        private final int scannerCooldown;

        @NotNull
        public static final Parcelable.Creator<PriceChecker> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PriceChecker> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PriceChecker createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PriceChecker(parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PriceChecker[] newArray(int i) {
                return new PriceChecker[i];
            }
        }

        public PriceChecker(boolean z, int i, boolean z2) {
            this.enabled = z;
            this.scannerCooldown = i;
            this.enableCTA = z2;
        }

        public static /* synthetic */ PriceChecker copy$default(PriceChecker priceChecker, boolean z, int i, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = priceChecker.enabled;
            }
            if ((i2 & 2) != 0) {
                i = priceChecker.scannerCooldown;
            }
            if ((i2 & 4) != 0) {
                z2 = priceChecker.enableCTA;
            }
            return priceChecker.copy(z, i, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getScannerCooldown() {
            return this.scannerCooldown;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getEnableCTA() {
            return this.enableCTA;
        }

        @NotNull
        public final PriceChecker copy(boolean enabled, int scannerCooldown, boolean enableCTA) {
            return new PriceChecker(enabled, scannerCooldown, enableCTA);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceChecker)) {
                return false;
            }
            PriceChecker priceChecker = (PriceChecker) other;
            return this.enabled == priceChecker.enabled && this.scannerCooldown == priceChecker.scannerCooldown && this.enableCTA == priceChecker.enableCTA;
        }

        public final boolean getEnableCTA() {
            return this.enableCTA;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final int getScannerCooldown() {
            return this.scannerCooldown;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.enabled) * 31) + Integer.hashCode(this.scannerCooldown)) * 31) + Boolean.hashCode(this.enableCTA);
        }

        @NotNull
        public String toString() {
            return "PriceChecker(enabled=" + this.enabled + ", scannerCooldown=" + this.scannerCooldown + ", enableCTA=" + this.enableCTA + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.enabled ? 1 : 0);
            dest.writeInt(this.scannerCooldown);
            dest.writeInt(this.enableCTA ? 1 : 0);
        }
    }

    public PriceCheckerSettings(@Nullable Integer num, @Nullable List<StoreSettings.Coordinate> list, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Integer num2, @NotNull PriceChecker priceChecker) {
        Intrinsics.checkNotNullParameter(priceChecker, "priceChecker");
        this.distanceInMeters = num;
        this.geolocationCoordinates = list;
        this.enableDiscountsInCart = bool;
        this.enableGeolocationValidation = bool2;
        this.enableQRCodeBypassForGeolocationValidation = bool3;
        this.enableCheckoutGeolocationValidation = bool4;
        this.enableQRCodeBypassForCheckoutGeolocationValidation = bool5;
        this.continuousScannerAutoDismissInSeconds = num2;
        this.priceChecker = priceChecker;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PriceCheckerSettings copy$default(PriceCheckerSettings priceCheckerSettings, Integer num, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Integer num2, PriceChecker priceChecker, int i, Object obj) {
        if ((i & 1) != 0) {
            num = priceCheckerSettings.distanceInMeters;
        }
        if ((i & 2) != 0) {
            list = priceCheckerSettings.geolocationCoordinates;
        }
        if ((i & 4) != 0) {
            bool = priceCheckerSettings.enableDiscountsInCart;
        }
        if ((i & 8) != 0) {
            bool2 = priceCheckerSettings.enableGeolocationValidation;
        }
        if ((i & 16) != 0) {
            bool3 = priceCheckerSettings.enableQRCodeBypassForGeolocationValidation;
        }
        if ((i & 32) != 0) {
            bool4 = priceCheckerSettings.enableCheckoutGeolocationValidation;
        }
        if ((i & 64) != 0) {
            bool5 = priceCheckerSettings.enableQRCodeBypassForCheckoutGeolocationValidation;
        }
        if ((i & 128) != 0) {
            num2 = priceCheckerSettings.continuousScannerAutoDismissInSeconds;
        }
        if ((i & 256) != 0) {
            priceChecker = priceCheckerSettings.priceChecker;
        }
        Integer num3 = num2;
        PriceChecker priceChecker2 = priceChecker;
        Boolean bool6 = bool4;
        Boolean bool7 = bool5;
        Boolean bool8 = bool3;
        Boolean bool9 = bool;
        return priceCheckerSettings.copy(num, list, bool9, bool2, bool8, bool6, bool7, num3, priceChecker2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @Nullable
    public final List<StoreSettings.Coordinate> component2() {
        return this.geolocationCoordinates;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getEnableDiscountsInCart() {
        return this.enableDiscountsInCart;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getEnableGeolocationValidation() {
        return this.enableGeolocationValidation;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getEnableQRCodeBypassForGeolocationValidation() {
        return this.enableQRCodeBypassForGeolocationValidation;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getEnableCheckoutGeolocationValidation() {
        return this.enableCheckoutGeolocationValidation;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getEnableQRCodeBypassForCheckoutGeolocationValidation() {
        return this.enableQRCodeBypassForCheckoutGeolocationValidation;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getContinuousScannerAutoDismissInSeconds() {
        return this.continuousScannerAutoDismissInSeconds;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PriceChecker getPriceChecker() {
        return this.priceChecker;
    }

    @NotNull
    public final PriceCheckerSettings copy(@Nullable Integer distanceInMeters, @Nullable List<StoreSettings.Coordinate> geolocationCoordinates, @Nullable Boolean enableDiscountsInCart, @Nullable Boolean enableGeolocationValidation, @Nullable Boolean enableQRCodeBypassForGeolocationValidation, @Nullable Boolean enableCheckoutGeolocationValidation, @Nullable Boolean enableQRCodeBypassForCheckoutGeolocationValidation, @Nullable Integer continuousScannerAutoDismissInSeconds, @NotNull PriceChecker priceChecker) {
        Intrinsics.checkNotNullParameter(priceChecker, "priceChecker");
        return new PriceCheckerSettings(distanceInMeters, geolocationCoordinates, enableDiscountsInCart, enableGeolocationValidation, enableQRCodeBypassForGeolocationValidation, enableCheckoutGeolocationValidation, enableQRCodeBypassForCheckoutGeolocationValidation, continuousScannerAutoDismissInSeconds, priceChecker);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceCheckerSettings)) {
            return false;
        }
        PriceCheckerSettings priceCheckerSettings = (PriceCheckerSettings) other;
        return Intrinsics.areEqual(this.distanceInMeters, priceCheckerSettings.distanceInMeters) && Intrinsics.areEqual(this.geolocationCoordinates, priceCheckerSettings.geolocationCoordinates) && Intrinsics.areEqual(this.enableDiscountsInCart, priceCheckerSettings.enableDiscountsInCart) && Intrinsics.areEqual(this.enableGeolocationValidation, priceCheckerSettings.enableGeolocationValidation) && Intrinsics.areEqual(this.enableQRCodeBypassForGeolocationValidation, priceCheckerSettings.enableQRCodeBypassForGeolocationValidation) && Intrinsics.areEqual(this.enableCheckoutGeolocationValidation, priceCheckerSettings.enableCheckoutGeolocationValidation) && Intrinsics.areEqual(this.enableQRCodeBypassForCheckoutGeolocationValidation, priceCheckerSettings.enableQRCodeBypassForCheckoutGeolocationValidation) && Intrinsics.areEqual(this.continuousScannerAutoDismissInSeconds, priceCheckerSettings.continuousScannerAutoDismissInSeconds) && Intrinsics.areEqual(this.priceChecker, priceCheckerSettings.priceChecker);
    }

    @Nullable
    public final Integer getContinuousScannerAutoDismissInSeconds() {
        return this.continuousScannerAutoDismissInSeconds;
    }

    @Nullable
    public final Integer getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @Nullable
    public final Boolean getEnableCheckoutGeolocationValidation() {
        return this.enableCheckoutGeolocationValidation;
    }

    @Nullable
    public final Boolean getEnableDiscountsInCart() {
        return this.enableDiscountsInCart;
    }

    @Nullable
    public final Boolean getEnableGeolocationValidation() {
        return this.enableGeolocationValidation;
    }

    @Nullable
    public final Boolean getEnableQRCodeBypassForCheckoutGeolocationValidation() {
        return this.enableQRCodeBypassForCheckoutGeolocationValidation;
    }

    @Nullable
    public final Boolean getEnableQRCodeBypassForGeolocationValidation() {
        return this.enableQRCodeBypassForGeolocationValidation;
    }

    @Nullable
    public final List<StoreSettings.Coordinate> getGeolocationCoordinates() {
        return this.geolocationCoordinates;
    }

    @NotNull
    public final PriceChecker getPriceChecker() {
        return this.priceChecker;
    }

    public final long getScannerCoolDownInMillis() {
        return ((long) this.priceChecker.getScannerCooldown()) * 1000;
    }

    public int hashCode() {
        Integer num = this.distanceInMeters;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<StoreSettings.Coordinate> list = this.geolocationCoordinates;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.enableDiscountsInCart;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.enableGeolocationValidation;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.enableQRCodeBypassForGeolocationValidation;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.enableCheckoutGeolocationValidation;
        int iHashCode6 = (iHashCode5 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.enableQRCodeBypassForCheckoutGeolocationValidation;
        int iHashCode7 = (iHashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num2 = this.continuousScannerAutoDismissInSeconds;
        return ((iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.priceChecker.hashCode();
    }

    public final boolean isEnabled() {
        return this.priceChecker.getEnabled();
    }

    public final boolean isMobileCheckoutOnPriceCheckerEnabled() {
        return this.priceChecker.getEnableCTA();
    }

    public final boolean isStoreSettingsCompleted() {
        return (this.distanceInMeters == null || this.enableDiscountsInCart == null || this.enableGeolocationValidation == null || this.enableQRCodeBypassForGeolocationValidation == null || this.enableCheckoutGeolocationValidation == null || this.enableQRCodeBypassForCheckoutGeolocationValidation == null) ? false : true;
    }

    @NotNull
    public String toString() {
        return "PriceCheckerSettings(distanceInMeters=" + this.distanceInMeters + ", geolocationCoordinates=" + this.geolocationCoordinates + ", enableDiscountsInCart=" + this.enableDiscountsInCart + ", enableGeolocationValidation=" + this.enableGeolocationValidation + ", enableQRCodeBypassForGeolocationValidation=" + this.enableQRCodeBypassForGeolocationValidation + ", enableCheckoutGeolocationValidation=" + this.enableCheckoutGeolocationValidation + ", enableQRCodeBypassForCheckoutGeolocationValidation=" + this.enableQRCodeBypassForCheckoutGeolocationValidation + ", continuousScannerAutoDismissInSeconds=" + this.continuousScannerAutoDismissInSeconds + ", priceChecker=" + this.priceChecker + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.distanceInMeters;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<StoreSettings.Coordinate> list = this.geolocationCoordinates;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<StoreSettings.Coordinate> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool = this.enableDiscountsInCart;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.enableGeolocationValidation;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.enableQRCodeBypassForGeolocationValidation;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.enableCheckoutGeolocationValidation;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.enableQRCodeBypassForCheckoutGeolocationValidation;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Integer num2 = this.continuousScannerAutoDismissInSeconds;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        this.priceChecker.writeToParcel(dest, flags);
    }

    public /* synthetic */ PriceCheckerSettings(Integer num, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Integer num2, PriceChecker priceChecker, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, list, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : bool3, (i & 32) != 0 ? null : bool4, (i & 64) != 0 ? null : bool5, (i & 128) != 0 ? null : num2, priceChecker);
    }
}
