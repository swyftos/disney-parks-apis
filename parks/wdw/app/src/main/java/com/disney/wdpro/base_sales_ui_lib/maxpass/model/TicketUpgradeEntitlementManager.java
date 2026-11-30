package com.disney.wdpro.base_sales_ui_lib.maxpass.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.google.common.base.s;
import com.google.common.collect.i1;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import com.google.common.collect.w2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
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
    private HashSet<UpgradeEntitlementManagerUpdateListener> updateListeners = w2.g();
    private final HashMap<String, TicketUpgradeEntitlement> entitlementIdToEntitlementMap = t1.t();

    public interface UpgradeEntitlementManagerUpdateListener {
        void onUpgradeEntitlementStateUpdated();
    }

    public TicketUpgradeEntitlementManager(ArrayList<TicketUpgradeEntitlement> arrayList) {
        this.allEntitlements = q1.j(arrayList);
        HashMap<TicketUpgradeEntitlement.EntitlementState, HashSet<TicketUpgradeEntitlement>> mapT = t1.t();
        this.entitlementStateToEntitlementMap = mapT;
        mapT.put(TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT, w2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE, w2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE, w2.g());
        HashMap<EntitlementType, ArrayList<TicketUpgradeEntitlement>> mapT2 = t1.t();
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

    public i1<TicketUpgradeEntitlement> getChosenForUpgradeEntitlements() {
        return i1.G(this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE));
    }

    public Map<EntitlementType, ArrayList<TicketUpgradeEntitlement>> getEntitlementTypeToEntitlementMap() {
        return Collections.unmodifiableMap(this.entitlementTypeToEntitlementMap);
    }

    public i1<TicketUpgradeEntitlement> getNotChosenForUpgradeEntitlements() {
        return i1.G(this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE));
    }

    public TicketUpgradeEntitlement getTicketUpgradeEntitlement(String str) {
        TicketUpgradeEntitlement ticketUpgradeEntitlement = this.entitlementIdToEntitlementMap.get(str);
        s.e(ticketUpgradeEntitlement != null, "Invalid entitlementId passed as argument");
        return ticketUpgradeEntitlement;
    }

    public i1<TicketUpgradeEntitlement> getUpgradedEntitlements() {
        return i1.G(this.entitlementStateToEntitlementMap.get(TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT));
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
        HashMap<TicketUpgradeEntitlement.EntitlementState, HashSet<TicketUpgradeEntitlement>> mapT = t1.t();
        this.entitlementStateToEntitlementMap = mapT;
        mapT.put(TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT, w2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE, w2.g());
        mapT.put(TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE, w2.g());
        HashMap<EntitlementType, ArrayList<TicketUpgradeEntitlement>> mapT2 = t1.t();
        this.entitlementTypeToEntitlementMap = mapT2;
        mapT2.put(EntitlementType.ANNUAL_PASS, new ArrayList<>());
        mapT2.put(EntitlementType.THEME_PARK_TICKET, new ArrayList<>());
        populateMaps();
    }
}
