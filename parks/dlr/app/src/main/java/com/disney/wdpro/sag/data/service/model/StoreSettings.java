package com.disney.wdpro.sag.data.service.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerSettings;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00019Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jx\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0006\u0010-\u001a\u00020\u0003J\u0013\u0010.\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u00020\u0003HÖ\u0001J\t\u00102\u001a\u000203HÖ\u0001J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001f\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006:"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "Landroid/os/Parcelable;", "distanceInMeters", "", "geolocationCoordinates", "", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings$Coordinate;", "enableDiscountsInCart", "", "enableGeolocationValidation", "enableQRCodeBypassForGeolocationValidation", "enableCheckoutGeolocationValidation", "enableQRCodeBypassForCheckoutGeolocationValidation", "continuousScannerAutoDismissInSeconds", "priceChecker", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;ZZZZLjava/lang/Integer;Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;)V", "getDistanceInMeters", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGeolocationCoordinates", "()Ljava/util/List;", "getEnableDiscountsInCart", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEnableGeolocationValidation", "()Z", "getEnableQRCodeBypassForGeolocationValidation", "getEnableCheckoutGeolocationValidation", "getEnableQRCodeBypassForCheckoutGeolocationValidation", "getContinuousScannerAutoDismissInSeconds", "getPriceChecker", "()Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;ZZZZLjava/lang/Integer;Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings$PriceChecker;)Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Coordinate", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class StoreSettings implements Parcelable {

    @Nullable
    private final Integer continuousScannerAutoDismissInSeconds;

    @Nullable
    private final Integer distanceInMeters;
    private final boolean enableCheckoutGeolocationValidation;

    @Nullable
    private final Boolean enableDiscountsInCart;
    private final boolean enableGeolocationValidation;
    private final boolean enableQRCodeBypassForCheckoutGeolocationValidation;
    private final boolean enableQRCodeBypassForGeolocationValidation;

    @Nullable
    private final List<Coordinate> geolocationCoordinates;

    @Nullable
    private final PriceCheckerSettings.PriceChecker priceChecker;

    @NotNull
    public static final Parcelable.Creator<StoreSettings> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/StoreSettings$Coordinate;", "Landroid/os/Parcelable;", "lat", "", "lon", "<init>", "(DD)V", "getLat", "()D", "getLon", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class Coordinate implements Parcelable {
        private final double lat;
        private final double lon;

        @NotNull
        public static final Parcelable.Creator<Coordinate> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Coordinate> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Coordinate createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Coordinate(parcel.readDouble(), parcel.readDouble());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Coordinate[] newArray(int i) {
                return new Coordinate[i];
            }
        }

        public Coordinate(double d, double d2) {
            this.lat = d;
            this.lon = d2;
        }

        public static /* synthetic */ Coordinate copy$default(Coordinate coordinate, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = coordinate.lat;
            }
            if ((i & 2) != 0) {
                d2 = coordinate.lon;
            }
            return coordinate.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getLat() {
            return this.lat;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getLon() {
            return this.lon;
        }

        @NotNull
        public final Coordinate copy(double lat, double lon) {
            return new Coordinate(lat, lon);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Coordinate)) {
                return false;
            }
            Coordinate coordinate = (Coordinate) other;
            return Double.compare(this.lat, coordinate.lat) == 0 && Double.compare(this.lon, coordinate.lon) == 0;
        }

        public final double getLat() {
            return this.lat;
        }

        public final double getLon() {
            return this.lon;
        }

        public int hashCode() {
            return (Double.hashCode(this.lat) * 31) + Double.hashCode(this.lon);
        }

        @NotNull
        public String toString() {
            return "Coordinate(lat=" + this.lat + ", lon=" + this.lon + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeDouble(this.lat);
            dest.writeDouble(this.lon);
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StoreSettings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreSettings createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(Coordinate.CREATOR.createFromParcel(parcel));
                }
            }
            return new StoreSettings(numValueOf, arrayList, parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? PriceCheckerSettings.PriceChecker.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreSettings[] newArray(int i) {
            return new StoreSettings[i];
        }
    }

    public StoreSettings(@Nullable Integer num, @Nullable List<Coordinate> list, @Nullable Boolean bool, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Integer num2, @Nullable PriceCheckerSettings.PriceChecker priceChecker) {
        this.distanceInMeters = num;
        this.geolocationCoordinates = list;
        this.enableDiscountsInCart = bool;
        this.enableGeolocationValidation = z;
        this.enableQRCodeBypassForGeolocationValidation = z2;
        this.enableCheckoutGeolocationValidation = z3;
        this.enableQRCodeBypassForCheckoutGeolocationValidation = z4;
        this.continuousScannerAutoDismissInSeconds = num2;
        this.priceChecker = priceChecker;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreSettings copy$default(StoreSettings storeSettings, Integer num, List list, Boolean bool, boolean z, boolean z2, boolean z3, boolean z4, Integer num2, PriceCheckerSettings.PriceChecker priceChecker, int i, Object obj) {
        if ((i & 1) != 0) {
            num = storeSettings.distanceInMeters;
        }
        if ((i & 2) != 0) {
            list = storeSettings.geolocationCoordinates;
        }
        if ((i & 4) != 0) {
            bool = storeSettings.enableDiscountsInCart;
        }
        if ((i & 8) != 0) {
            z = storeSettings.enableGeolocationValidation;
        }
        if ((i & 16) != 0) {
            z2 = storeSettings.enableQRCodeBypassForGeolocationValidation;
        }
        if ((i & 32) != 0) {
            z3 = storeSettings.enableCheckoutGeolocationValidation;
        }
        if ((i & 64) != 0) {
            z4 = storeSettings.enableQRCodeBypassForCheckoutGeolocationValidation;
        }
        if ((i & 128) != 0) {
            num2 = storeSettings.continuousScannerAutoDismissInSeconds;
        }
        if ((i & 256) != 0) {
            priceChecker = storeSettings.priceChecker;
        }
        Integer num3 = num2;
        PriceCheckerSettings.PriceChecker priceChecker2 = priceChecker;
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z2;
        Boolean bool2 = bool;
        return storeSettings.copy(num, list, bool2, z, z7, z5, z6, num3, priceChecker2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDistanceInMeters() {
        return this.distanceInMeters;
    }

    @Nullable
    public final List<Coordinate> component2() {
        return this.geolocationCoordinates;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getEnableDiscountsInCart() {
        return this.enableDiscountsInCart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnableGeolocationValidation() {
        return this.enableGeolocationValidation;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnableQRCodeBypassForGeolocationValidation() {
        return this.enableQRCodeBypassForGeolocationValidation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnableCheckoutGeolocationValidation() {
        return this.enableCheckoutGeolocationValidation;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnableQRCodeBypassForCheckoutGeolocationValidation() {
        return this.enableQRCodeBypassForCheckoutGeolocationValidation;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getContinuousScannerAutoDismissInSeconds() {
        return this.continuousScannerAutoDismissInSeconds;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PriceCheckerSettings.PriceChecker getPriceChecker() {
        return this.priceChecker;
    }

    @NotNull
    public final StoreSettings copy(@Nullable Integer distanceInMeters, @Nullable List<Coordinate> geolocationCoordinates, @Nullable Boolean enableDiscountsInCart, boolean enableGeolocationValidation, boolean enableQRCodeBypassForGeolocationValidation, boolean enableCheckoutGeolocationValidation, boolean enableQRCodeBypassForCheckoutGeolocationValidation, @Nullable Integer continuousScannerAutoDismissInSeconds, @Nullable PriceCheckerSettings.PriceChecker priceChecker) {
        return new StoreSettings(distanceInMeters, geolocationCoordinates, enableDiscountsInCart, enableGeolocationValidation, enableQRCodeBypassForGeolocationValidation, enableCheckoutGeolocationValidation, enableQRCodeBypassForCheckoutGeolocationValidation, continuousScannerAutoDismissInSeconds, priceChecker);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreSettings)) {
            return false;
        }
        StoreSettings storeSettings = (StoreSettings) other;
        return Intrinsics.areEqual(this.distanceInMeters, storeSettings.distanceInMeters) && Intrinsics.areEqual(this.geolocationCoordinates, storeSettings.geolocationCoordinates) && Intrinsics.areEqual(this.enableDiscountsInCart, storeSettings.enableDiscountsInCart) && this.enableGeolocationValidation == storeSettings.enableGeolocationValidation && this.enableQRCodeBypassForGeolocationValidation == storeSettings.enableQRCodeBypassForGeolocationValidation && this.enableCheckoutGeolocationValidation == storeSettings.enableCheckoutGeolocationValidation && this.enableQRCodeBypassForCheckoutGeolocationValidation == storeSettings.enableQRCodeBypassForCheckoutGeolocationValidation && Intrinsics.areEqual(this.continuousScannerAutoDismissInSeconds, storeSettings.continuousScannerAutoDismissInSeconds) && Intrinsics.areEqual(this.priceChecker, storeSettings.priceChecker);
    }

    @Nullable
    public final Integer getContinuousScannerAutoDismissInSeconds() {
        return this.continuousScannerAutoDismissInSeconds;
    }

    @Nullable
    public final Integer getDistanceInMeters() {
        return this.distanceInMeters;
    }

    public final boolean getEnableCheckoutGeolocationValidation() {
        return this.enableCheckoutGeolocationValidation;
    }

    @Nullable
    public final Boolean getEnableDiscountsInCart() {
        return this.enableDiscountsInCart;
    }

    public final boolean getEnableGeolocationValidation() {
        return this.enableGeolocationValidation;
    }

    public final boolean getEnableQRCodeBypassForCheckoutGeolocationValidation() {
        return this.enableQRCodeBypassForCheckoutGeolocationValidation;
    }

    public final boolean getEnableQRCodeBypassForGeolocationValidation() {
        return this.enableQRCodeBypassForGeolocationValidation;
    }

    @Nullable
    public final List<Coordinate> getGeolocationCoordinates() {
        return this.geolocationCoordinates;
    }

    @Nullable
    public final PriceCheckerSettings.PriceChecker getPriceChecker() {
        return this.priceChecker;
    }

    public int hashCode() {
        Integer num = this.distanceInMeters;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Coordinate> list = this.geolocationCoordinates;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.enableDiscountsInCart;
        int iHashCode3 = (((((((((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.enableGeolocationValidation)) * 31) + Boolean.hashCode(this.enableQRCodeBypassForGeolocationValidation)) * 31) + Boolean.hashCode(this.enableCheckoutGeolocationValidation)) * 31) + Boolean.hashCode(this.enableQRCodeBypassForCheckoutGeolocationValidation)) * 31;
        Integer num2 = this.continuousScannerAutoDismissInSeconds;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        PriceCheckerSettings.PriceChecker priceChecker = this.priceChecker;
        return iHashCode4 + (priceChecker != null ? priceChecker.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StoreSettings(distanceInMeters=" + this.distanceInMeters + ", geolocationCoordinates=" + this.geolocationCoordinates + ", enableDiscountsInCart=" + this.enableDiscountsInCart + ", enableGeolocationValidation=" + this.enableGeolocationValidation + ", enableQRCodeBypassForGeolocationValidation=" + this.enableQRCodeBypassForGeolocationValidation + ", enableCheckoutGeolocationValidation=" + this.enableCheckoutGeolocationValidation + ", enableQRCodeBypassForCheckoutGeolocationValidation=" + this.enableQRCodeBypassForCheckoutGeolocationValidation + ", continuousScannerAutoDismissInSeconds=" + this.continuousScannerAutoDismissInSeconds + ", priceChecker=" + this.priceChecker + ")";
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
        List<Coordinate> list = this.geolocationCoordinates;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Coordinate> it = list.iterator();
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
        dest.writeInt(this.enableGeolocationValidation ? 1 : 0);
        dest.writeInt(this.enableQRCodeBypassForGeolocationValidation ? 1 : 0);
        dest.writeInt(this.enableCheckoutGeolocationValidation ? 1 : 0);
        dest.writeInt(this.enableQRCodeBypassForCheckoutGeolocationValidation ? 1 : 0);
        Integer num2 = this.continuousScannerAutoDismissInSeconds;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        PriceCheckerSettings.PriceChecker priceChecker = this.priceChecker;
        if (priceChecker == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            priceChecker.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ StoreSettings(Integer num, List list, Boolean bool, boolean z, boolean z2, boolean z3, boolean z4, Integer num2, PriceCheckerSettings.PriceChecker priceChecker, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, list, (i & 4) != 0 ? Boolean.FALSE : bool, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? null : num2, (i & 256) != 0 ? null : priceChecker);
    }
}
