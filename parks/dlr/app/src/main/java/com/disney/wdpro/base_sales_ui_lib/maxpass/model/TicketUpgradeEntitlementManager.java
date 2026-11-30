package com.disney.wdpro.base_sales_ui_lib.maxpass.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.google.common.base.s;
import com.google.common.collect.f1;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.t2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class TicketUpgradeEntitlementManager implements Parcelable {
    public static final Parcelable.Creator<TicketUpgradeEntitlementManager> CREATOR = new Parcelable.Creator<TicketUpgradeEntitlementManager>() { // from class: com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlementManager.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TicketUpgradeEntitlementManager createFromParcel(Parcel parcel) {
            return new TicketUpgradeEntitlementManager(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TicketUpgradeEntitlementManager[] newArray(int i) {
            return new TicketUpgradeEntitlementManager[i];
        }
    };
    private final ArrayList<TicketUpgradeEntitlement> allEntitlements;
    private final HashMap<TicketUpgradeEntitlement.EntitlementState, HashSet<TicketUpgradeEntitlement>> entitlementStateToEntitlementMap;
    private final HashMap<EntitlementType, ArrayList<TicketUpgradeEntitlement>> entitlementTypeToEntitlementMap;
    private HashSet<UpgradeEntitlementManagerUpdateListener> updateListeners = t2.g();
    private final HashMap<String, TicketUpgradeEntitlement> entitlementIdToEntitlementMap = q1.t();

    public interface UpgradeEntitlementManagerUpdateListener {
        void onUpgradeEntitlementStateUpdated();
    }

    public TicketUpgradeEntitlementManager(ArrayList<TicketUpgradeEntitlement> arrayList) {
        this.allEntitlements = n1.j(arrayList);
        HashMap<TicketUpgradeEntitlement.EntitlementState, HashSet<TicketUpgradeEntitlement>> mapT = q1.t();
        this.entitlementStateToEntitlementMap = mapT;
        mapT.put(TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT, t2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE, t2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE, t2.g());
        HashMap<EntitlementType, ArrayList<TicketUpgradeEntitlement>> mapT2 = q1.t();
        this.entitlementTypeToEntitlementMap = mapT2;
        mapT2.put(EntitlementType.ANNUAL_PASS, new ArrayList<>());
        mapT2.put(EntitlementType.THEME_PARK_TICKET, new ArrayList<>());
        populateMaps();
    }

    private void notifyChange() {
        Iterator<UpgradeEntitlementManagerUpdateListener> it = this.updateListeners.iterator();
        while (it.hasNext()) {
            it.next().onUpgradeEntitlementStateUpdated();
        }
    }

    private void populateMaps() {
        for (TicketUpgradeEntitlement ticketUpgradeEntitlement : this.allEntitlements) {
            this.entitlementIdToEntitlementMap.put(ticketUpgradeEntitlement.getEntitlementId(), ticketUpgradeEntitlement);
            this.entitlementStateToEntitlementMap.get(ticketUpgradeEntitlement.getEntitlementState()).add(ticketUpgradeEntitlement);
            this.entitlementTypeToEntitlementMap.get(ticketUpgradeEntitlement.getEntitlementType()).add(ticketUpgradeEntitlement);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<TicketUpgradeEntitlement> getAllEntitlements() {
        return Collections.unmodifiableList(this.allEntitlements);
    }

    public f1<TicketUpgradeEntitlement> getChosenForUpgradeEntitlements() {
        return f1.H(this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE));
    }

    public Map<EntitlementType, ArrayList<TicketUpgradeEntitlement>> getEntitlementTypeToEntitlementMap() {
        return Collections.unmodifiableMap(this.entitlementTypeToEntitlementMap);
    }

    public f1<TicketUpgradeEntitlement> getNotChosenForUpgradeEntitlements() {
        return f1.H(this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE));
    }

    public TicketUpgradeEntitlement getTicketUpgradeEntitlement(String str) {
        TicketUpgradeEntitlement ticketUpgradeEntitlement = this.entitlementIdToEntitlementMap.get(str);
        s.e(ticketUpgradeEntitlement != null, "Invalid entitlementId passed as argument");
        return ticketUpgradeEntitlement;
    }

    public f1<TicketUpgradeEntitlement> getUpgradedEntitlements() {
        return f1.H(this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT));
    }

    public boolean hasAllEntitlementsUpgraded() {
        return this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE).isEmpty() && this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE).isEmpty() && this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT).size() == this.allEntitlements.size();
    }

    public boolean registerUpdateListener(UpgradeEntitlementManagerUpdateListener upgradeEntitlementManagerUpdateListener) {
        return this.updateListeners.add(upgradeEntitlementManagerUpdateListener);
    }

    public boolean unregisterListener(UpgradeEntitlementManagerUpdateListener upgradeEntitlementManagerUpdateListener) {
        return this.updateListeners.remove(upgradeEntitlementManagerUpdateListener);
    }

    public void updateEntitlementState(TicketUpgradeEntitlement ticketUpgradeEntitlement, TicketUpgradeEntitlement.EntitlementState entitlementState) {
        TicketUpgradeEntitlement.EntitlementState entitlementState2 = ticketUpgradeEntitlement.getEntitlementState();
        if (entitlementState2 == entitlementState) {
            return;
        }
        this.entitlementStateToEntitlementMap.get(entitlementState2).remove(ticketUpgradeEntitlement);
        ticketUpgradeEntitlement.setEntitlementState(entitlementState);
        this.entitlementStateToEntitlementMap.get(ticketUpgradeEntitlement.getEntitlementState()).add(ticketUpgradeEntitlement);
        notifyChange();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.allEntitlements);
    }

    public TicketUpgradeEntitlementManager(Parcel parcel) {
        this.allEntitlements = (ArrayList) parcel.readSerializable();
        HashMap<TicketUpgradeEntitlement.EntitlementState, HashSet<TicketUpgradeEntitlement>> mapT = q1.t();
        this.entitlementStateToEntitlementMap = mapT;
        mapT.put(TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT, t2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE, t2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE, t2.g());
        HashMap<EntitlementType, ArrayList<TicketUpgradeEntitlement>> mapT2 = q1.t();
        this.entitlementTypeToEntitlementMap = mapT2;
        mapT2.put(EntitlementType.ANNUAL_PASS, new ArrayList<>());
        mapT2.put(EntitlementType.THEME_PARK_TICKET, new ArrayList<>());
        populateMaps();
    }
}
