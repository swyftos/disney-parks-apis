package com.disney.commerce.hkdlcommercelib.features.mypurchase.record;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.m1;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductGuest;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSection;
import com.disney.dpep_database.DpepDatabasePlugin;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class DPAPurchaseRecordFragmentDirections {

    public static class ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment actionDPAPurchaseRecordFragmentToDPASectionDetailFragment = (ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment) obj;
            if (this.arguments.containsKey(DpepDatabasePlugin.SECTIONS_PROPERTY) != actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.arguments.containsKey(DpepDatabasePlugin.SECTIONS_PROPERTY)) {
                return false;
            }
            if (getSections() == null ? actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.getSections() != null : !getSections().equals(actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.getSections())) {
                return false;
            }
            if (this.arguments.containsKey("anchor") != actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.arguments.containsKey("anchor")) {
                return false;
            }
            if (getAnchor() == null ? actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.getAnchor() == null : getAnchor().equals(actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.getAnchor())) {
                return this.arguments.containsKey("isSinglePOIOrNull") == actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.arguments.containsKey("isSinglePOIOrNull") && getIsSinglePOIOrNull() == actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.getIsSinglePOIOrNull() && getActionId() == actionDPAPurchaseRecordFragmentToDPASectionDetailFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_DPAPurchaseRecordFragment_to_DPASectionDetailFragment;
        }

        public DPADetailSection getAnchor() {
            return (DPADetailSection) this.arguments.get("anchor");
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey(DpepDatabasePlugin.SECTIONS_PROPERTY)) {
                bundle.putParcelableArray(DpepDatabasePlugin.SECTIONS_PROPERTY, (DPADetailSection[]) this.arguments.get(DpepDatabasePlugin.SECTIONS_PROPERTY));
            }
            if (this.arguments.containsKey("anchor")) {
                DPADetailSection dPADetailSection = (DPADetailSection) this.arguments.get("anchor");
                if (Parcelable.class.isAssignableFrom(DPADetailSection.class) || dPADetailSection == null) {
                    bundle.putParcelable("anchor", (Parcelable) Parcelable.class.cast(dPADetailSection));
                } else {
                    if (!Serializable.class.isAssignableFrom(DPADetailSection.class)) {
                        throw new UnsupportedOperationException(DPADetailSection.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                    }
                    bundle.putSerializable("anchor", (Serializable) Serializable.class.cast(dPADetailSection));
                }
            }
            if (this.arguments.containsKey("isSinglePOIOrNull")) {
                bundle.putBoolean("isSinglePOIOrNull", ((Boolean) this.arguments.get("isSinglePOIOrNull")).booleanValue());
            }
            return bundle;
        }

        public boolean getIsSinglePOIOrNull() {
            return ((Boolean) this.arguments.get("isSinglePOIOrNull")).booleanValue();
        }

        public DPADetailSection[] getSections() {
            return (DPADetailSection[]) this.arguments.get(DpepDatabasePlugin.SECTIONS_PROPERTY);
        }

        public int hashCode() {
            return ((((((Arrays.hashCode(getSections()) + 31) * 31) + (getAnchor() != null ? getAnchor().hashCode() : 0)) * 31) + (getIsSinglePOIOrNull() ? 1 : 0)) * 31) + getActionId();
        }

        public ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment setAnchor(DPADetailSection dPADetailSection) {
            if (dPADetailSection == null) {
                throw new IllegalArgumentException("Argument \"anchor\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("anchor", dPADetailSection);
            return this;
        }

        public ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment setIsSinglePOIOrNull(boolean z) {
            this.arguments.put("isSinglePOIOrNull", Boolean.valueOf(z));
            return this;
        }

        public ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment setSections(DPADetailSection[] dPADetailSectionArr) {
            if (dPADetailSectionArr == null) {
                throw new IllegalArgumentException("Argument \"sections\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(DpepDatabasePlugin.SECTIONS_PROPERTY, dPADetailSectionArr);
            return this;
        }

        public String toString() {
            return "ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment(actionId=" + getActionId() + "){sections=" + getSections() + ", anchor=" + getAnchor() + ", isSinglePOIOrNull=" + getIsSinglePOIOrNull() + "}";
        }

        private ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment(DPADetailSection[] dPADetailSectionArr, DPADetailSection dPADetailSection, boolean z) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (dPADetailSectionArr == null) {
                throw new IllegalArgumentException("Argument \"sections\" is marked as non-null but was passed a null value.");
            }
            map.put(DpepDatabasePlugin.SECTIONS_PROPERTY, dPADetailSectionArr);
            if (dPADetailSection == null) {
                throw new IllegalArgumentException("Argument \"anchor\" is marked as non-null but was passed a null value.");
            }
            map.put("anchor", dPADetailSection);
            map.put("isSinglePOIOrNull", Boolean.valueOf(z));
        }
    }

    public static class ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment actionDPAPurchaseRecordFragmentToGuestQRCodeFragment = (ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment) obj;
            if (this.arguments.containsKey("guests") != actionDPAPurchaseRecordFragmentToGuestQRCodeFragment.arguments.containsKey("guests")) {
                return false;
            }
            if (getGuests() == null ? actionDPAPurchaseRecordFragmentToGuestQRCodeFragment.getGuests() == null : getGuests().equals(actionDPAPurchaseRecordFragmentToGuestQRCodeFragment.getGuests())) {
                return getActionId() == actionDPAPurchaseRecordFragmentToGuestQRCodeFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_DPAPurchaseRecordFragment_to_guestQRCodeFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("guests")) {
                bundle.putParcelableArray("guests", (MyPurchaseProductGuest[]) this.arguments.get("guests"));
            }
            return bundle;
        }

        public MyPurchaseProductGuest[] getGuests() {
            return (MyPurchaseProductGuest[]) this.arguments.get("guests");
        }

        public int hashCode() {
            return ((Arrays.hashCode(getGuests()) + 31) * 31) + getActionId();
        }

        public ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment setGuests(MyPurchaseProductGuest[] myPurchaseProductGuestArr) {
            if (myPurchaseProductGuestArr == null) {
                throw new IllegalArgumentException("Argument \"guests\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("guests", myPurchaseProductGuestArr);
            return this;
        }

        public String toString() {
            return "ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment(actionId=" + getActionId() + "){guests=" + getGuests() + "}";
        }

        private ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment(MyPurchaseProductGuest[] myPurchaseProductGuestArr) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (myPurchaseProductGuestArr == null) {
                throw new IllegalArgumentException("Argument \"guests\" is marked as non-null but was passed a null value.");
            }
            map.put("guests", myPurchaseProductGuestArr);
        }
    }

    private DPAPurchaseRecordFragmentDirections() {
    }

    public static ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment actionDPAPurchaseRecordFragmentToDPASectionDetailFragment(DPADetailSection[] dPADetailSectionArr, DPADetailSection dPADetailSection, boolean z) {
        return new ActionDPAPurchaseRecordFragmentToDPASectionDetailFragment(dPADetailSectionArr, dPADetailSection, z);
    }

    public static m1 actionDPAPurchaseRecordFragmentToGuestNamingFragment() {
        return new androidx.navigation.a(R.id.action_DPAPurchaseRecordFragment_to_guestNamingFragment);
    }

    public static ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment actionDPAPurchaseRecordFragmentToGuestQRCodeFragment(MyPurchaseProductGuest[] myPurchaseProductGuestArr) {
        return new ActionDPAPurchaseRecordFragmentToGuestQRCodeFragment(myPurchaseProductGuestArr);
    }
}
