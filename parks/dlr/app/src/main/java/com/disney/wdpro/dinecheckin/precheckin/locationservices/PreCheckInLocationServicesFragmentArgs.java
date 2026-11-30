package com.disney.wdpro.dinecheckin.precheckin.locationservices;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.b1;
import com.disney.wdpro.dinecheckin.precheckin.common.model.LocationServicesFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.io.Serializable;
import java.util.HashMap;
import u8.y;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class PreCheckInLocationServicesFragmentArgs implements y {
    private final HashMap arguments;

    public static PreCheckInLocationServicesFragmentArgs fromBundle(Bundle bundle) {
        PreCheckInLocationServicesFragmentArgs preCheckInLocationServicesFragmentArgs = new PreCheckInLocationServicesFragmentArgs();
        bundle.setClassLoader(PreCheckInLocationServicesFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("diningItem")) {
            throw new IllegalArgumentException("Required argument \"diningItem\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(DiningItem.class) && !Serializable.class.isAssignableFrom(DiningItem.class)) {
            throw new UnsupportedOperationException(DiningItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("diningItem", (DiningItem) bundle.get("diningItem"));
        if (!bundle.containsKey(CheckInServiceConstantsKt.PROPERTY_TITLE)) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(CheckInServiceConstantsKt.PROPERTY_TITLE);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put(CheckInServiceConstantsKt.PROPERTY_TITLE, string);
        if (!bundle.containsKey("subtitle")) {
            throw new IllegalArgumentException("Required argument \"subtitle\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString("subtitle");
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("subtitle", string2);
        if (!bundle.containsKey("headerTitle")) {
            throw new IllegalArgumentException("Required argument \"headerTitle\" is missing and does not have an android:defaultValue");
        }
        String string3 = bundle.getString("headerTitle");
        if (string3 == null) {
            throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("headerTitle", string3);
        if (!bundle.containsKey("locationServicesFlowEntryPoint")) {
            throw new IllegalArgumentException("Required argument \"locationServicesFlowEntryPoint\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(LocationServicesFlowEntryPoint.class) && !Serializable.class.isAssignableFrom(LocationServicesFlowEntryPoint.class)) {
            throw new UnsupportedOperationException(LocationServicesFlowEntryPoint.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        LocationServicesFlowEntryPoint locationServicesFlowEntryPoint = (LocationServicesFlowEntryPoint) bundle.get("locationServicesFlowEntryPoint");
        if (locationServicesFlowEntryPoint == null) {
            throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("locationServicesFlowEntryPoint", locationServicesFlowEntryPoint);
        return preCheckInLocationServicesFragmentArgs;
    }

    public static PreCheckInLocationServicesFragmentArgs fromSavedStateHandle(b1 b1Var) {
        PreCheckInLocationServicesFragmentArgs preCheckInLocationServicesFragmentArgs = new PreCheckInLocationServicesFragmentArgs();
        if (!b1Var.a("diningItem")) {
            throw new IllegalArgumentException("Required argument \"diningItem\" is missing and does not have an android:defaultValue");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("diningItem", (DiningItem) b1Var.b("diningItem"));
        if (!b1Var.a(CheckInServiceConstantsKt.PROPERTY_TITLE)) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b(CheckInServiceConstantsKt.PROPERTY_TITLE);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put(CheckInServiceConstantsKt.PROPERTY_TITLE, str);
        if (!b1Var.a("subtitle")) {
            throw new IllegalArgumentException("Required argument \"subtitle\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b("subtitle");
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("subtitle", str2);
        if (!b1Var.a("headerTitle")) {
            throw new IllegalArgumentException("Required argument \"headerTitle\" is missing and does not have an android:defaultValue");
        }
        String str3 = (String) b1Var.b("headerTitle");
        if (str3 == null) {
            throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("headerTitle", str3);
        if (!b1Var.a("locationServicesFlowEntryPoint")) {
            throw new IllegalArgumentException("Required argument \"locationServicesFlowEntryPoint\" is missing and does not have an android:defaultValue");
        }
        LocationServicesFlowEntryPoint locationServicesFlowEntryPoint = (LocationServicesFlowEntryPoint) b1Var.b("locationServicesFlowEntryPoint");
        if (locationServicesFlowEntryPoint == null) {
            throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
        }
        preCheckInLocationServicesFragmentArgs.arguments.put("locationServicesFlowEntryPoint", locationServicesFlowEntryPoint);
        return preCheckInLocationServicesFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PreCheckInLocationServicesFragmentArgs preCheckInLocationServicesFragmentArgs = (PreCheckInLocationServicesFragmentArgs) obj;
        if (this.arguments.containsKey("diningItem") != preCheckInLocationServicesFragmentArgs.arguments.containsKey("diningItem")) {
            return false;
        }
        if (getDiningItem() == null ? preCheckInLocationServicesFragmentArgs.getDiningItem() != null : !getDiningItem().equals(preCheckInLocationServicesFragmentArgs.getDiningItem())) {
            return false;
        }
        if (this.arguments.containsKey(CheckInServiceConstantsKt.PROPERTY_TITLE) != preCheckInLocationServicesFragmentArgs.arguments.containsKey(CheckInServiceConstantsKt.PROPERTY_TITLE)) {
            return false;
        }
        if (getTitle() == null ? preCheckInLocationServicesFragmentArgs.getTitle() != null : !getTitle().equals(preCheckInLocationServicesFragmentArgs.getTitle())) {
            return false;
        }
        if (this.arguments.containsKey("subtitle") != preCheckInLocationServicesFragmentArgs.arguments.containsKey("subtitle")) {
            return false;
        }
        if (getSubtitle() == null ? preCheckInLocationServicesFragmentArgs.getSubtitle() != null : !getSubtitle().equals(preCheckInLocationServicesFragmentArgs.getSubtitle())) {
            return false;
        }
        if (this.arguments.containsKey("headerTitle") != preCheckInLocationServicesFragmentArgs.arguments.containsKey("headerTitle")) {
            return false;
        }
        if (getHeaderTitle() == null ? preCheckInLocationServicesFragmentArgs.getHeaderTitle() != null : !getHeaderTitle().equals(preCheckInLocationServicesFragmentArgs.getHeaderTitle())) {
            return false;
        }
        if (this.arguments.containsKey("locationServicesFlowEntryPoint") != preCheckInLocationServicesFragmentArgs.arguments.containsKey("locationServicesFlowEntryPoint")) {
            return false;
        }
        return getLocationServicesFlowEntryPoint() == null ? preCheckInLocationServicesFragmentArgs.getLocationServicesFlowEntryPoint() == null : getLocationServicesFlowEntryPoint().equals(preCheckInLocationServicesFragmentArgs.getLocationServicesFlowEntryPoint());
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
        return (((((((((getDiningItem() != null ? getDiningItem().hashCode() : 0) + 31) * 31) + (getTitle() != null ? getTitle().hashCode() : 0)) * 31) + (getSubtitle() != null ? getSubtitle().hashCode() : 0)) * 31) + (getHeaderTitle() != null ? getHeaderTitle().hashCode() : 0)) * 31) + (getLocationServicesFlowEntryPoint() != null ? getLocationServicesFlowEntryPoint().hashCode() : 0);
    }

    public Bundle toBundle() {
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

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("diningItem")) {
            DiningItem diningItem = (DiningItem) this.arguments.get("diningItem");
            if (Parcelable.class.isAssignableFrom(DiningItem.class) || diningItem == null) {
                b1Var.d("diningItem", (Parcelable) Parcelable.class.cast(diningItem));
            } else {
                if (!Serializable.class.isAssignableFrom(DiningItem.class)) {
                    throw new UnsupportedOperationException(DiningItem.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                b1Var.d("diningItem", (Serializable) Serializable.class.cast(diningItem));
            }
        }
        if (this.arguments.containsKey(CheckInServiceConstantsKt.PROPERTY_TITLE)) {
            b1Var.d(CheckInServiceConstantsKt.PROPERTY_TITLE, (String) this.arguments.get(CheckInServiceConstantsKt.PROPERTY_TITLE));
        }
        if (this.arguments.containsKey("subtitle")) {
            b1Var.d("subtitle", (String) this.arguments.get("subtitle"));
        }
        if (this.arguments.containsKey("headerTitle")) {
            b1Var.d("headerTitle", (String) this.arguments.get("headerTitle"));
        }
        if (this.arguments.containsKey("locationServicesFlowEntryPoint")) {
            LocationServicesFlowEntryPoint locationServicesFlowEntryPoint = (LocationServicesFlowEntryPoint) this.arguments.get("locationServicesFlowEntryPoint");
            if (!Parcelable.class.isAssignableFrom(LocationServicesFlowEntryPoint.class) && locationServicesFlowEntryPoint != null) {
                if (Serializable.class.isAssignableFrom(LocationServicesFlowEntryPoint.class)) {
                    b1Var.d("locationServicesFlowEntryPoint", (Serializable) Serializable.class.cast(locationServicesFlowEntryPoint));
                    return b1Var;
                }
                throw new UnsupportedOperationException(LocationServicesFlowEntryPoint.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            b1Var.d("locationServicesFlowEntryPoint", (Parcelable) Parcelable.class.cast(locationServicesFlowEntryPoint));
        }
        return b1Var;
    }

    public String toString() {
        return "PreCheckInLocationServicesFragmentArgs{diningItem=" + getDiningItem() + ", title=" + getTitle() + ", subtitle=" + getSubtitle() + ", headerTitle=" + getHeaderTitle() + ", locationServicesFlowEntryPoint=" + getLocationServicesFlowEntryPoint() + "}";
    }

    private PreCheckInLocationServicesFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(PreCheckInLocationServicesFragmentArgs preCheckInLocationServicesFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(preCheckInLocationServicesFragmentArgs.arguments);
        }

        public PreCheckInLocationServicesFragmentArgs build() {
            return new PreCheckInLocationServicesFragmentArgs(this.arguments);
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

        public Builder setDiningItem(DiningItem diningItem) {
            this.arguments.put("diningItem", diningItem);
            return this;
        }

        public Builder setHeaderTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("headerTitle", str);
            return this;
        }

        public Builder setLocationServicesFlowEntryPoint(LocationServicesFlowEntryPoint locationServicesFlowEntryPoint) {
            if (locationServicesFlowEntryPoint == null) {
                throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("locationServicesFlowEntryPoint", locationServicesFlowEntryPoint);
            return this;
        }

        public Builder setSubtitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("subtitle", str);
            return this;
        }

        public Builder setTitle(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(CheckInServiceConstantsKt.PROPERTY_TITLE, str);
            return this;
        }

        public Builder(DiningItem diningItem, String str, String str2, String str3, LocationServicesFlowEntryPoint locationServicesFlowEntryPoint) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.put("diningItem", diningItem);
            if (str != null) {
                map.put(CheckInServiceConstantsKt.PROPERTY_TITLE, str);
                if (str2 != null) {
                    map.put("subtitle", str2);
                    if (str3 != null) {
                        map.put("headerTitle", str3);
                        if (locationServicesFlowEntryPoint != null) {
                            map.put("locationServicesFlowEntryPoint", locationServicesFlowEntryPoint);
                            return;
                        }
                        throw new IllegalArgumentException("Argument \"locationServicesFlowEntryPoint\" is marked as non-null but was passed a null value.");
                    }
                    throw new IllegalArgumentException("Argument \"headerTitle\" is marked as non-null but was passed a null value.");
                }
                throw new IllegalArgumentException("Argument \"subtitle\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
    }

    private PreCheckInLocationServicesFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
