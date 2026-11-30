package com.disney.wdpro.dinecheckin.walkup.cancel;

import android.os.Bundle;
import androidx.lifecycle.b1;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import java.util.HashMap;
import u8.y;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class WalkUpListCancelFragmentArgs implements y {
    private final HashMap arguments;

    public static WalkUpListCancelFragmentArgs fromBundle(Bundle bundle) {
        WalkUpListCancelFragmentArgs walkUpListCancelFragmentArgs = new WalkUpListCancelFragmentArgs();
        bundle.setClassLoader(WalkUpListCancelFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            throw new IllegalArgumentException("Required argument \"facilityId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
        walkUpListCancelFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, string);
        if (!bundle.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER)) {
            throw new IllegalArgumentException("Required argument \"confirmationNumber\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"confirmationNumber\" is marked as non-null but was passed a null value.");
        }
        walkUpListCancelFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, string2);
        return walkUpListCancelFragmentArgs;
    }

    public static WalkUpListCancelFragmentArgs fromSavedStateHandle(b1 b1Var) {
        WalkUpListCancelFragmentArgs walkUpListCancelFragmentArgs = new WalkUpListCancelFragmentArgs();
        if (!b1Var.a(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            throw new IllegalArgumentException("Required argument \"facilityId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
        walkUpListCancelFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
        if (!b1Var.a(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER)) {
            throw new IllegalArgumentException("Required argument \"confirmationNumber\" is missing and does not have an android:defaultValue");
        }
        String str2 = (String) b1Var.b(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        if (str2 == null) {
            throw new IllegalArgumentException("Argument \"confirmationNumber\" is marked as non-null but was passed a null value.");
        }
        walkUpListCancelFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, str2);
        return walkUpListCancelFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WalkUpListCancelFragmentArgs walkUpListCancelFragmentArgs = (WalkUpListCancelFragmentArgs) obj;
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID) != walkUpListCancelFragmentArgs.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            return false;
        }
        if (getFacilityId() == null ? walkUpListCancelFragmentArgs.getFacilityId() != null : !getFacilityId().equals(walkUpListCancelFragmentArgs.getFacilityId())) {
            return false;
        }
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER) != walkUpListCancelFragmentArgs.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER)) {
            return false;
        }
        return getConfirmationNumber() == null ? walkUpListCancelFragmentArgs.getConfirmationNumber() == null : getConfirmationNumber().equals(walkUpListCancelFragmentArgs.getConfirmationNumber());
    }

    public String getConfirmationNumber() {
        return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
    }

    public String getFacilityId() {
        return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
    }

    public int hashCode() {
        return (((getFacilityId() != null ? getFacilityId().hashCode() : 0) + 31) * 31) + (getConfirmationNumber() != null ? getConfirmationNumber().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            bundle.putString(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID));
        }
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER)) {
            bundle.putString(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            b1Var.d(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID));
        }
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER)) {
            b1Var.d(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER));
        }
        return b1Var;
    }

    public String toString() {
        return "WalkUpListCancelFragmentArgs{facilityId=" + getFacilityId() + ", confirmationNumber=" + getConfirmationNumber() + "}";
    }

    private WalkUpListCancelFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(WalkUpListCancelFragmentArgs walkUpListCancelFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(walkUpListCancelFragmentArgs.arguments);
        }

        public WalkUpListCancelFragmentArgs build() {
            return new WalkUpListCancelFragmentArgs(this.arguments);
        }

        public String getConfirmationNumber() {
            return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        }

        public String getFacilityId() {
            return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        }

        public Builder setConfirmationNumber(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"confirmationNumber\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, str);
            return this;
        }

        public Builder setFacilityId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
            return this;
        }

        public Builder(String str, String str2) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
                if (str2 != null) {
                    map.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, str2);
                    return;
                }
                throw new IllegalArgumentException("Argument \"confirmationNumber\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
    }

    private WalkUpListCancelFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
