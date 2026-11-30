package com.disney.commerce.hkdlcommercelib.features.dpa.detail;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.disney.commerce.hkdlcommercelib.models.ui.DPADetailSection;
import com.disney.dpep_database.DpepDatabasePlugin;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class DPASectionDetailFragmentArgs implements y {
    private final HashMap arguments;

    public static DPASectionDetailFragmentArgs fromBundle(Bundle bundle) {
        DPADetailSection[] dPADetailSectionArr;
        DPASectionDetailFragmentArgs dPASectionDetailFragmentArgs = new DPASectionDetailFragmentArgs();
        bundle.setClassLoader(DPASectionDetailFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey(DpepDatabasePlugin.SECTIONS_PROPERTY)) {
            throw new IllegalArgumentException("Required argument \"sections\" is missing and does not have an android:defaultValue");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray(DpepDatabasePlugin.SECTIONS_PROPERTY);
        if (parcelableArray != null) {
            dPADetailSectionArr = new DPADetailSection[parcelableArray.length];
            System.arraycopy(parcelableArray, 0, dPADetailSectionArr, 0, parcelableArray.length);
        } else {
            dPADetailSectionArr = null;
        }
        if (dPADetailSectionArr == null) {
            throw new IllegalArgumentException("Argument \"sections\" is marked as non-null but was passed a null value.");
        }
        dPASectionDetailFragmentArgs.arguments.put(DpepDatabasePlugin.SECTIONS_PROPERTY, dPADetailSectionArr);
        if (!bundle.containsKey("anchor")) {
            throw new IllegalArgumentException("Required argument \"anchor\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(DPADetailSection.class) && !Serializable.class.isAssignableFrom(DPADetailSection.class)) {
            throw new UnsupportedOperationException(DPADetailSection.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        DPADetailSection dPADetailSection = (DPADetailSection) bundle.get("anchor");
        if (dPADetailSection == null) {
            throw new IllegalArgumentException("Argument \"anchor\" is marked as non-null but was passed a null value.");
        }
        dPASectionDetailFragmentArgs.arguments.put("anchor", dPADetailSection);
        if (!bundle.containsKey("isSinglePOIOrNull")) {
            throw new IllegalArgumentException("Required argument \"isSinglePOIOrNull\" is missing and does not have an android:defaultValue");
        }
        dPASectionDetailFragmentArgs.arguments.put("isSinglePOIOrNull", Boolean.valueOf(bundle.getBoolean("isSinglePOIOrNull")));
        return dPASectionDetailFragmentArgs;
    }

    public static DPASectionDetailFragmentArgs fromSavedStateHandle(b1 b1Var) {
        DPASectionDetailFragmentArgs dPASectionDetailFragmentArgs = new DPASectionDetailFragmentArgs();
        if (!b1Var.a(DpepDatabasePlugin.SECTIONS_PROPERTY)) {
            throw new IllegalArgumentException("Required argument \"sections\" is missing and does not have an android:defaultValue");
        }
        DPADetailSection[] dPADetailSectionArr = (DPADetailSection[]) b1Var.b(DpepDatabasePlugin.SECTIONS_PROPERTY);
        if (dPADetailSectionArr == null) {
            throw new IllegalArgumentException("Argument \"sections\" is marked as non-null but was passed a null value.");
        }
        dPASectionDetailFragmentArgs.arguments.put(DpepDatabasePlugin.SECTIONS_PROPERTY, dPADetailSectionArr);
        if (!b1Var.a("anchor")) {
            throw new IllegalArgumentException("Required argument \"anchor\" is missing and does not have an android:defaultValue");
        }
        DPADetailSection dPADetailSection = (DPADetailSection) b1Var.b("anchor");
        if (dPADetailSection == null) {
            throw new IllegalArgumentException("Argument \"anchor\" is marked as non-null but was passed a null value.");
        }
        dPASectionDetailFragmentArgs.arguments.put("anchor", dPADetailSection);
        if (!b1Var.a("isSinglePOIOrNull")) {
            throw new IllegalArgumentException("Required argument \"isSinglePOIOrNull\" is missing and does not have an android:defaultValue");
        }
        Boolean bool = (Boolean) b1Var.b("isSinglePOIOrNull");
        bool.booleanValue();
        dPASectionDetailFragmentArgs.arguments.put("isSinglePOIOrNull", bool);
        return dPASectionDetailFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DPASectionDetailFragmentArgs dPASectionDetailFragmentArgs = (DPASectionDetailFragmentArgs) obj;
        if (this.arguments.containsKey(DpepDatabasePlugin.SECTIONS_PROPERTY) != dPASectionDetailFragmentArgs.arguments.containsKey(DpepDatabasePlugin.SECTIONS_PROPERTY)) {
            return false;
        }
        if (getSections() == null ? dPASectionDetailFragmentArgs.getSections() != null : !getSections().equals(dPASectionDetailFragmentArgs.getSections())) {
            return false;
        }
        if (this.arguments.containsKey("anchor") != dPASectionDetailFragmentArgs.arguments.containsKey("anchor")) {
            return false;
        }
        if (getAnchor() == null ? dPASectionDetailFragmentArgs.getAnchor() == null : getAnchor().equals(dPASectionDetailFragmentArgs.getAnchor())) {
            return this.arguments.containsKey("isSinglePOIOrNull") == dPASectionDetailFragmentArgs.arguments.containsKey("isSinglePOIOrNull") && getIsSinglePOIOrNull() == dPASectionDetailFragmentArgs.getIsSinglePOIOrNull();
        }
        return false;
    }

    public DPADetailSection getAnchor() {
        return (DPADetailSection) this.arguments.get("anchor");
    }

    public boolean getIsSinglePOIOrNull() {
        return ((Boolean) this.arguments.get("isSinglePOIOrNull")).booleanValue();
    }

    public DPADetailSection[] getSections() {
        return (DPADetailSection[]) this.arguments.get(DpepDatabasePlugin.SECTIONS_PROPERTY);
    }

    public int hashCode() {
        return ((((Arrays.hashCode(getSections()) + 31) * 31) + (getAnchor() != null ? getAnchor().hashCode() : 0)) * 31) + (getIsSinglePOIOrNull() ? 1 : 0);
    }

    public Bundle toBundle() {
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

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey(DpepDatabasePlugin.SECTIONS_PROPERTY)) {
            b1Var.d(DpepDatabasePlugin.SECTIONS_PROPERTY, (DPADetailSection[]) this.arguments.get(DpepDatabasePlugin.SECTIONS_PROPERTY));
        }
        if (this.arguments.containsKey("anchor")) {
            DPADetailSection dPADetailSection = (DPADetailSection) this.arguments.get("anchor");
            if (Parcelable.class.isAssignableFrom(DPADetailSection.class) || dPADetailSection == null) {
                b1Var.d("anchor", (Parcelable) Parcelable.class.cast(dPADetailSection));
            } else {
                if (!Serializable.class.isAssignableFrom(DPADetailSection.class)) {
                    throw new UnsupportedOperationException(DPADetailSection.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                b1Var.d("anchor", (Serializable) Serializable.class.cast(dPADetailSection));
            }
        }
        if (this.arguments.containsKey("isSinglePOIOrNull")) {
            Boolean bool = (Boolean) this.arguments.get("isSinglePOIOrNull");
            bool.booleanValue();
            b1Var.d("isSinglePOIOrNull", bool);
        }
        return b1Var;
    }

    public String toString() {
        return "DPASectionDetailFragmentArgs{sections=" + getSections() + ", anchor=" + getAnchor() + ", isSinglePOIOrNull=" + getIsSinglePOIOrNull() + "}";
    }

    private DPASectionDetailFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(DPASectionDetailFragmentArgs dPASectionDetailFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(dPASectionDetailFragmentArgs.arguments);
        }

        public DPASectionDetailFragmentArgs build() {
            return new DPASectionDetailFragmentArgs(this.arguments);
        }

        public DPADetailSection getAnchor() {
            return (DPADetailSection) this.arguments.get("anchor");
        }

        public boolean getIsSinglePOIOrNull() {
            return ((Boolean) this.arguments.get("isSinglePOIOrNull")).booleanValue();
        }

        public DPADetailSection[] getSections() {
            return (DPADetailSection[]) this.arguments.get(DpepDatabasePlugin.SECTIONS_PROPERTY);
        }

        public Builder setAnchor(DPADetailSection dPADetailSection) {
            if (dPADetailSection == null) {
                throw new IllegalArgumentException("Argument \"anchor\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("anchor", dPADetailSection);
            return this;
        }

        public Builder setIsSinglePOIOrNull(boolean z) {
            this.arguments.put("isSinglePOIOrNull", Boolean.valueOf(z));
            return this;
        }

        public Builder setSections(DPADetailSection[] dPADetailSectionArr) {
            if (dPADetailSectionArr == null) {
                throw new IllegalArgumentException("Argument \"sections\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(DpepDatabasePlugin.SECTIONS_PROPERTY, dPADetailSectionArr);
            return this;
        }

        public Builder(DPADetailSection[] dPADetailSectionArr, DPADetailSection dPADetailSection, boolean z) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (dPADetailSectionArr != null) {
                map.put(DpepDatabasePlugin.SECTIONS_PROPERTY, dPADetailSectionArr);
                if (dPADetailSection != null) {
                    map.put("anchor", dPADetailSection);
                    map.put("isSinglePOIOrNull", Boolean.valueOf(z));
                    return;
                }
                throw new IllegalArgumentException("Argument \"anchor\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"sections\" is marked as non-null but was passed a null value.");
        }
    }

    private DPASectionDetailFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
