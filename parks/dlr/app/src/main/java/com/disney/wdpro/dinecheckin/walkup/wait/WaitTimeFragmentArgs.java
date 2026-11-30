package com.disney.wdpro.dinecheckin.walkup.wait;

import android.os.Bundle;
import androidx.lifecycle.b1;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import java.util.HashMap;
import u8.y;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class WaitTimeFragmentArgs implements y {
    private final HashMap arguments;

    public static WaitTimeFragmentArgs fromBundle(Bundle bundle) {
        WaitTimeFragmentArgs waitTimeFragmentArgs = new WaitTimeFragmentArgs();
        bundle.setClassLoader(WaitTimeFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            throw new IllegalArgumentException("Required argument \"facilityId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
        waitTimeFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, string);
        if (!bundle.containsKey("partySize")) {
            throw new IllegalArgumentException("Required argument \"partySize\" is missing and does not have an android:defaultValue");
        }
        waitTimeFragmentArgs.arguments.put("partySize", Integer.valueOf(bundle.getInt("partySize")));
        if (!bundle.containsKey(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK)) {
            waitTimeFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, null);
            return waitTimeFragmentArgs;
        }
        waitTimeFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, bundle.getString(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK));
        return waitTimeFragmentArgs;
    }

    public static WaitTimeFragmentArgs fromSavedStateHandle(b1 b1Var) {
        WaitTimeFragmentArgs waitTimeFragmentArgs = new WaitTimeFragmentArgs();
        if (!b1Var.a(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            throw new IllegalArgumentException("Required argument \"facilityId\" is missing and does not have an android:defaultValue");
        }
        String str = (String) b1Var.b(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        if (str == null) {
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
        waitTimeFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
        if (!b1Var.a("partySize")) {
            throw new IllegalArgumentException("Required argument \"partySize\" is missing and does not have an android:defaultValue");
        }
        Integer num = (Integer) b1Var.b("partySize");
        num.intValue();
        waitTimeFragmentArgs.arguments.put("partySize", num);
        if (!b1Var.a(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK)) {
            waitTimeFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, null);
            return waitTimeFragmentArgs;
        }
        waitTimeFragmentArgs.arguments.put(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, (String) b1Var.b(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK));
        return waitTimeFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WaitTimeFragmentArgs waitTimeFragmentArgs = (WaitTimeFragmentArgs) obj;
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID) != waitTimeFragmentArgs.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            return false;
        }
        if (getFacilityId() == null ? waitTimeFragmentArgs.getFacilityId() != null : !getFacilityId().equals(waitTimeFragmentArgs.getFacilityId())) {
            return false;
        }
        if (this.arguments.containsKey("partySize") == waitTimeFragmentArgs.arguments.containsKey("partySize") && getPartySize() == waitTimeFragmentArgs.getPartySize() && this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK) == waitTimeFragmentArgs.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK)) {
            return getCompletionDeepLink() == null ? waitTimeFragmentArgs.getCompletionDeepLink() == null : getCompletionDeepLink().equals(waitTimeFragmentArgs.getCompletionDeepLink());
        }
        return false;
    }

    public String getCompletionDeepLink() {
        return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK);
    }

    public String getFacilityId() {
        return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
    }

    public int getPartySize() {
        return ((Integer) this.arguments.get("partySize")).intValue();
    }

    public int hashCode() {
        return (((((getFacilityId() != null ? getFacilityId().hashCode() : 0) + 31) * 31) + getPartySize()) * 31) + (getCompletionDeepLink() != null ? getCompletionDeepLink().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            bundle.putString(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID));
        }
        if (this.arguments.containsKey("partySize")) {
            bundle.putInt("partySize", ((Integer) this.arguments.get("partySize")).intValue());
        }
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK)) {
            bundle.putString(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK));
            return bundle;
        }
        bundle.putString(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, null);
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
            b1Var.d(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID));
        }
        if (this.arguments.containsKey("partySize")) {
            Integer num = (Integer) this.arguments.get("partySize");
            num.intValue();
            b1Var.d("partySize", num);
        }
        if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK)) {
            b1Var.d(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK));
            return b1Var;
        }
        b1Var.d(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, (Object) null);
        return b1Var;
    }

    public String toString() {
        return "WaitTimeFragmentArgs{facilityId=" + getFacilityId() + ", partySize=" + getPartySize() + ", completionDeepLink=" + getCompletionDeepLink() + "}";
    }

    private WaitTimeFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(WaitTimeFragmentArgs waitTimeFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(waitTimeFragmentArgs.arguments);
        }

        public WaitTimeFragmentArgs build() {
            return new WaitTimeFragmentArgs(this.arguments);
        }

        public String getCompletionDeepLink() {
            return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK);
        }

        public String getFacilityId() {
            return (String) this.arguments.get(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        }

        public int getPartySize() {
            return ((Integer) this.arguments.get("partySize")).intValue();
        }

        public Builder setCompletionDeepLink(String str) {
            this.arguments.put(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, str);
            return this;
        }

        public Builder setFacilityId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
            return this;
        }

        public Builder setPartySize(int i) {
            this.arguments.put("partySize", Integer.valueOf(i));
            return this;
        }

        public Builder(String str, int i) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str != null) {
                map.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
                map.put("partySize", Integer.valueOf(i));
                return;
            }
            throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
        }
    }

    private WaitTimeFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
