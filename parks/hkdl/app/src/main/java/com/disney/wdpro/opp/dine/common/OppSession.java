package com.disney.wdpro.opp.dine.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.domain.use_case.entity.InventoryCheckSessionWrapper;
import com.disney.wdpro.opp.dine.ui.util.FileStorage;
import com.disney.wdpro.service.model.Profile;
import dy.GetFacilitySettingsResponse;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class OppSession implements Parcelable {
    public static final Parcelable.Creator<OppSession> CREATOR = new a();
    private ArrivalWindow arrivalWindow;
    private com.disney.wdpro.opp.dine.data.services.order.model.a cart;
    ux.a dinePlanStatus;
    private DismissFlowAnalyticsData dismissFlowAnalyticsData;
    private com.disney.wdpro.opp.dine.data.services.order.model.c facility;
    private GetFacilitySettingsResponse facilitySettings;
    private FeatureToggle featureToggle;
    private FileStorage fileStorage;
    private boolean finishCartLoaderOnLaunch;
    private Map<String, String> gatedLocationsAffiliation;
    private int gifLoopCount;
    private boolean hasDisplayedAlcoholWarning;
    private InventoryCheckSessionWrapper inventoryCheck;
    private dy.b orderTotal;
    private List<String> paymentTypes;
    private boolean paymentTypesSet;
    private Profile profile;
    private Promotions promotions;
    private String selectedPackagingOption;

    class a implements Parcelable.Creator<OppSession> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OppSession createFromParcel(Parcel parcel) {
            return new OppSession(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OppSession[] newArray(int i) {
            return new OppSession[i];
        }
    }

    protected OppSession(Parcel parcel) {
        this.fileStorage = (FileStorage) parcel.readParcelable(FileStorage.class.getClassLoader());
        o();
        Serializable serializable = parcel.readSerializable();
        boolean z = serializable instanceof com.disney.wdpro.opp.dine.data.services.order.model.c;
        if (m() || !z) {
            this.facility = this.cart.b();
        } else {
            this.facility = (com.disney.wdpro.opp.dine.data.services.order.model.c) serializable;
        }
        if (z) {
            this.dinePlanStatus = (ux.a) parcel.readSerializable();
        } else {
            this.dinePlanStatus = (ux.a) serializable;
        }
        this.finishCartLoaderOnLaunch = parcel.readByte() == 1;
        this.hasDisplayedAlcoholWarning = parcel.readByte() == 1;
        this.featureToggle = (FeatureToggle) parcel.readParcelable(FeatureToggle.class.getClassLoader());
        this.promotions = (Promotions) parcel.readParcelable(Promotions.class.getClassLoader());
        this.arrivalWindow = (ArrivalWindow) parcel.readParcelable(ArrivalWindow.class.getClassLoader());
        this.dismissFlowAnalyticsData = (DismissFlowAnalyticsData) parcel.readParcelable(DismissFlowAnalyticsData.class.getClassLoader());
        this.selectedPackagingOption = parcel.readString();
        this.orderTotal = (dy.b) parcel.readSerializable();
        if (parcel.dataPosition() < parcel.dataSize()) {
            this.profile = parcel.readSerializable();
        }
        ArrayList arrayList = new ArrayList();
        this.paymentTypes = arrayList;
        parcel.readStringList(arrayList);
        this.paymentTypesSet = parcel.readByte() == 1;
        HashMap map = new HashMap();
        this.gatedLocationsAffiliation = map;
        parcel.readMap(map, String.class.getClassLoader());
        this.gifLoopCount = parcel.readInt();
        this.inventoryCheck = (InventoryCheckSessionWrapper) parcel.readParcelable(InventoryCheckSessionWrapper.class.getClassLoader());
        this.facilitySettings = (GetFacilitySettingsResponse) parcel.readSerializable();
    }

    private void o() {
        com.disney.wdpro.opp.dine.data.services.order.model.a aVar = (com.disney.wdpro.opp.dine.data.services.order.model.a) this.fileStorage.a();
        this.cart = aVar;
        if (aVar == null) {
            this.cart = new com.disney.wdpro.opp.dine.data.services.order.model.a();
        }
    }

    private void p() {
        this.fileStorage.b(this.cart);
    }

    public String a() {
        dy.b bVar = this.orderTotal;
        return bVar == null ? "" : bVar.getAppSessionId();
    }

    public com.disney.wdpro.opp.dine.data.services.order.model.a b() {
        return this.cart;
    }

    public com.disney.wdpro.opp.dine.data.services.order.model.c c() {
        return this.facility;
    }

    public com.disney.wdpro.opp.dine.data.services.order.model.c.a d() {
        return com.disney.wdpro.opp.dine.data.services.order.model.c.a.UNKNOWN;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FeatureToggle e() {
        return this.featureToggle;
    }

    public String g() {
        ArrivalWindow arrivalWindow = this.arrivalWindow;
        return arrivalWindow == null ? "" : arrivalWindow.a();
    }

    public dy.b h() {
        return this.orderTotal;
    }

    public String i() {
        return this.cart.c();
    }

    public List<String> j() {
        if (this.paymentTypesSet) {
            return this.paymentTypes;
        }
        return null;
    }

    public Profile k() {
        return this.profile;
    }

    public Promotions l() {
        return this.promotions;
    }

    public boolean m() {
        return this.cart.e();
    }

    public boolean n() {
        return this.cart.d();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.fileStorage, 0);
        p();
        if (!m()) {
            parcel.writeSerializable(this.facility);
        }
        parcel.writeSerializable(this.dinePlanStatus);
        parcel.writeByte(this.finishCartLoaderOnLaunch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasDisplayedAlcoholWarning ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.featureToggle, 0);
        parcel.writeParcelable(this.promotions, 0);
        parcel.writeParcelable(this.arrivalWindow, 0);
        parcel.writeParcelable(this.dismissFlowAnalyticsData, 0);
        parcel.writeString(this.selectedPackagingOption);
        parcel.writeSerializable(this.orderTotal);
        parcel.writeSerializable(this.profile);
        parcel.writeStringList(this.paymentTypes);
        parcel.writeByte(this.paymentTypesSet ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.gatedLocationsAffiliation);
        parcel.writeInt(this.gifLoopCount);
        parcel.writeParcelable(this.inventoryCheck, 0);
        parcel.writeSerializable(this.facilitySettings);
    }
}
