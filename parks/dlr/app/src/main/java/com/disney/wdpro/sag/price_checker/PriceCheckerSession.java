package com.disney.wdpro.sag.price_checker;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "Landroid/os/Parcelable;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/facility/model/Facility;", "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "setFacility", "(Lcom/disney/wdpro/facility/model/Facility;)V", "settings", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "getSettings", "()Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "setSettings", "(Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;)V", "isInitialized", "", "clean", "", "getFacilityId", "", "getFacilityName", "writeToParcel", "flags", "", "describeContents", "CREATOR", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PriceCheckerSession implements Parcelable {

    @Nullable
    private Facility facility;

    @Nullable
    private PriceCheckerSettings settings;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.price_checker.PriceCheckerSession$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<PriceCheckerSession> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public PriceCheckerSession createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PriceCheckerSession(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public PriceCheckerSession[] newArray(int size) {
            return new PriceCheckerSession[size];
        }
    }

    @Inject
    public PriceCheckerSession() {
    }

    public final void clean() {
        this.facility = null;
        this.settings = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Facility getFacility() {
        return this.facility;
    }

    @Nullable
    public final String getFacilityId() {
        Facility facility = this.facility;
        if (facility != null) {
            return FacilityExtensionsKt.getOneSourceId(facility);
        }
        return null;
    }

    @Nullable
    public final String getFacilityName() {
        Facility facility = this.facility;
        if (facility != null) {
            return facility.getName();
        }
        return null;
    }

    @Nullable
    public final PriceCheckerSettings getSettings() {
        return this.settings;
    }

    public final boolean isInitialized() {
        return this.facility != null;
    }

    public final void setFacility(@Nullable Facility facility) {
        this.facility = facility;
    }

    public final void setSettings(@Nullable PriceCheckerSettings priceCheckerSettings) {
        this.settings = priceCheckerSettings;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.facility);
        parcel.writeParcelable(this.settings, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PriceCheckerSession(@NotNull Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.facility = parcel.readSerializable();
        this.settings = (PriceCheckerSettings) parcel.readParcelable(PriceCheckerSettings.class.getClassLoader());
    }
}
