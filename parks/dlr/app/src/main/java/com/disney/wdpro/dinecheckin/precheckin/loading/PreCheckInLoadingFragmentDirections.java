package com.disney.wdpro.dinecheckin.precheckin.loading;

import android.os.Bundle;
import android.os.Parcelable;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.precheckin.common.model.LocationServicesFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.io.Serializable;
import java.util.HashMap;
import u8.m1;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class PreCheckInLoadingFragmentDirections {

    public static class ActionToDinePreCheckInErrorFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionToDinePreCheckInErrorFragment actionToDinePreCheckInErrorFragment = (ActionToDinePreCheckInErrorFragment) obj;
            if (this.arguments.containsKey("errorMessage") != actionToDinePreCheckInErrorFragment.arguments.containsKey("errorMessage")) {
                return false;
            }
            if (getErrorMessage() == null ? actionToDinePreCheckInErrorFragment.getErrorMessage() == null : getErrorMessage().equals(actionToDinePreCheckInErrorFragment.getErrorMessage())) {
                return getActionId() == actionToDinePreCheckInErrorFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.actionToDinePreCheckInErrorFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("errorMessage")) {
                bundle.putString("errorMessage", (String) this.arguments.get("errorMessage"));
                return bundle;
            }
            bundle.putString("errorMessage", null);
            return bundle;
        }

        public String getErrorMessage() {
            return (String) this.arguments.get("errorMessage");
        }

        public int hashCode() {
            return (((getErrorMessage() != null ? getErrorMessage().hashCode() : 0) + 31) * 31) + getActionId();
        }

        public ActionToDinePreCheckInErrorFragment setErrorMessage(String str) {
            this.arguments.put("errorMessage", str);
            return this;
        }

        public String toString() {
            return "ActionToDinePreCheckInErrorFragment(actionId=" + getActionId() + "){errorMessage=" + getErrorMessage() + "}";
        }

        private ActionToDinePreCheckInErrorFragment() {
            this.arguments = new HashMap();
        }
    }

    public static class ActionToDinePreCheckInLocationServicesFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionToDinePreCheckInLocationServicesFragment actionToDinePreCheckInLocationServicesFragment = (ActionToDinePreCheckInLocationServicesFragment) obj;
            if (this.arguments.containsKey("diningItem") != actionToDinePreCheckInLocationServicesFragment.arguments.containsKey("diningItem")) {
                return false;
            }
            if (getDiningItem() == null ? actionToDinePreCheckInLocationServicesFragment.getDiningItem() != null : !getDiningItem().equals(actionToDinePreCheckInLocationServicesFragment.getDiningItem())) {
                return false;
            }
            if (this.arguments.containsKey(CheckInServiceConstantsKt.PROPERTY_TITLE) != actionToDinePreCheckInLocationServicesFragment.arguments.containsKey(CheckInServiceConstantsKt.PROPERTY_TITLE)) {
                return false;
            }
            if (getTitle() == null ? actionToDinePreCheckInLocationServicesFragment.getTitle() != null : !getTitle().equals(actionToDinePreCheckInLocationServicesFragment.getTitle())) {
                return false;
            }
            if (this.arguments.containsKey("subtitle") != actionToDinePreCheckInLocationServicesFragment.arguments.containsKey("subtitle")) {
                return false;
            }
            if (getSubtitle() == null ? actionToDinePreCheckInLocationServicesFragment.getSubtitle() != null : !getSubtitle().equals(actionToDinePreCheckInLocationServicesFragment.getSubtitle())) {
                return false;
            }
            if (this.arguments.containsKey("headerTitle") != actionToDinePreCheckInLocationServicesFragment.arguments.containsKey("headerTitle")) {
                return false;
            }
            if (getHeaderTitle() == null ? actionToDinePreCheckInLocationServicesFragment.getHeaderTitle() != null : !getHeaderTitle().equals(actionToDinePreCheckInLocationServicesFragment.getHeaderTitle())) {
                return false;
            }
            if (this.arguments.containsKey("locationServicesFlowEntryPoint") != actionToDinePreCheckInLocationServicesFragment.arguments.containsKey("locationServicesFlowEntryPoint")) {
                return false;
            }
            if (getLocationServicesFlowEntryPoint() == null ? actionToDinePreCheckInLocationServicesFragment.getLocationServicesFlowEntryPoint() == null : getLocationServicesFlowEntryPoint().equals(actionToDinePreCheckInLocationServicesFragment.getLocationServicesFlowEntryPoint())) {
                return getActionId() == actionToDinePreCheckInLocationServicesFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.actionToDinePreCheckInLocationServicesFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("diningItem")) {
                DiningItem diningItem = (DiningItem) this.arguments.get("diningItem");
                if (Parcelable.class.isAssignableFrom(DiningItem.class) || diningItem == null) {
                    bundle.putParcelable("diningItem", (Parcelable) Parcelable.class.cast(diningItem));
                } else {
                    if (!Serializable.class.isAssignableFrom(DiningItem.class)) {
                        throw new UnsupportedOperationException(DiningItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                    }
                    bundle.putSerializable("diningItem", (Serializable) Serializable.class.cast(diningItem));
                }
            }
            if (this.arguments.containsKey(CheckInServiceConstantsKt.PROPERTY_TITLE)) {
                bundle.putString(CheckInServiceConstantsKt.PROPERTY_TITLE, (String) this.arguments.get(CheckInServiceConstantsKt.PROPERTY_TITLE));
            }
            if (this.arguments.containsKey("subtitle")) {
                bundle.putString("subtitle", (String) this.arguments.get("subtitle"));
            }
            if (this.arguments.containsKey("headerTitle")) {
                bundle.putString("headerTitle", (String) this.arguments.get("headerTitle"));
            }
            if (this.arguments.containsKey("locationServicesFlowEntryPoint")) {
                LocationServicesFlowEntryPoint locationServicesFlowEntryPoint = (LocationServicesFlowEntryPoint) this.arguments.get("locationServicesFlowEntryPoint");
                if (!Parcelable.class.isAssignableFrom(LocationServicesFlowEntryPoint.class) && locationServicesFlowEntryPoint != null) {
                    if (Serializable.class.isAssignableFrom(LocationServicesFlowEntryPoint.class)) {
                        bundle.putSerializable("locationServicesFlowEntryPoint", (Serializable) Serializable.class.cast(locationServicesFlowEntryPoint));
                        return bundle;
                    }
                    throw new UnsupportedOperationException(LocationServicesFlowEntryPoint.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                bundle.putParcelable("locationServicesFlowEntryPoint", (Parcelable) Parcelable.class.cast(locationServicesFlowEntryPoint));
            }
            return bundle;
        }

        public DiningItem getDiningItem() {
            return (DiningItem) this.arguments.get("diningItem");
        }

        public String getHeaderTitle() {
            return (String) this.arguments.get("headerTitle");
        }

        public LocationServicesFlowEntryPoint getLocationServicesFlowEntryPoint() {
            return (LocationServicesFlowEntryPoint) this.arguments.get("locationServicesFlowEntryPoint");
        }

        public String getSubtitle() {
            return (String) this.arguments.get("subtitle");
        }

        public String getTitle() {
            return (String) this.arguments.get(CheckInServiceConstantsKt.PROPERTY_TITLE);
        }

        public int hashCode() {
            return (((((((((((getDiningItem() != null ? getDiningItem().hashCode() : 0) + 31) * 31) + (getTitle() != null ? getTitle().hashCode() : 0)) * 31) + (getSubtitle() != null ? getSubtitle().hashCode() : 0)) * 31) + (getHeaderTitle() != null ? getHeaderTitle().hashCode() : 0)) * 31) + (getLocationServicesFlowEntryPoint() != null ? getLocationServicesFlowEntryPoint().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionToDinePreCheckInLocationServicesFragment setDiningItem(DiningItem diningItem) {
            this.arguments.put("diningItem", diningItem);
            return this;
        }

        public ActionToDinePreCheckInLocationServicesFragment setHeaderTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("headerTitle", str);
            return this;
        }

        public ActionToDinePreCheckInLocationServicesFragment setLocationServicesFlowEntryPoint(LocationServicesFlowEntryPoint locationServicesFlowEntryPoint) {
            if (locationServicesFlowEntryPoint == null) {
                throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("locationServicesFlowEntryPoint", locationServicesFlowEntryPoint);
            return this;
        }

        public ActionToDinePreCheckInLocationServicesFragment setSubtitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("subtitle", str);
            return this;
        }

        public ActionToDinePreCheckInLocationServicesFragment setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(CheckInServiceConstantsKt.PROPERTY_TITLE, str);
            return this;
        }

        public String toString() {
            return "ActionToDinePreCheckInLocationServicesFragment(actionId=" + getActionId() + "){diningItem=" + getDiningItem() + ", title=" + getTitle() + ", subtitle=" + getSubtitle() + ", headerTitle=" + getHeaderTitle() + ", locationServicesFlowEntryPoint=" + getLocationServicesFlowEntryPoint() + "}";
        }

        private ActionToDinePreCheckInLocationServicesFragment(DiningItem diningItem, String str, String str2, String str3, LocationServicesFlowEntryPoint locationServicesFlowEntryPoint) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.put("diningItem", diningItem);
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            map.put(CheckInServiceConstantsKt.PROPERTY_TITLE, str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
            }
            map.put("subtitle", str2);
            if (str3 == null) {
                throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
            }
            map.put("headerTitle", str3);
            if (locationServicesFlowEntryPoint == null) {
                throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
            }
            map.put("locationServicesFlowEntryPoint", locationServicesFlowEntryPoint);
        }
    }

    private PreCheckInLoadingFragmentDirections() {
    }

    public static ActionToDinePreCheckInErrorFragment actionToDinePreCheckInErrorFragment() {
        return new ActionToDinePreCheckInErrorFragment();
    }

    public static ActionToDinePreCheckInLocationServicesFragment actionToDinePreCheckInLocationServicesFragment(DiningItem diningItem, String str, String str2, String str3, LocationServicesFlowEntryPoint locationServicesFlowEntryPoint) {
        return new ActionToDinePreCheckInLocationServicesFragment(diningItem, str, str2, str3, locationServicesFlowEntryPoint);
    }
}
