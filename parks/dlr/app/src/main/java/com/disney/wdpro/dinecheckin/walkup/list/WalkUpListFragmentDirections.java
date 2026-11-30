package com.disney.wdpro.dinecheckin.walkup.list;

import android.os.Bundle;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import java.util.HashMap;
import u8.m1;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class WalkUpListFragmentDirections {

    public static class ActionWalkUpListFragmentToWaitTimeFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionWalkUpListFragmentToWaitTimeFragment actionWalkUpListFragmentToWaitTimeFragment = (ActionWalkUpListFragmentToWaitTimeFragment) obj;
            if (this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID) != actionWalkUpListFragmentToWaitTimeFragment.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID)) {
                return false;
            }
            if (getFacilityId() == null ? actionWalkUpListFragmentToWaitTimeFragment.getFacilityId() != null : !getFacilityId().equals(actionWalkUpListFragmentToWaitTimeFragment.getFacilityId())) {
                return false;
            }
            if (this.arguments.containsKey("partySize") != actionWalkUpListFragmentToWaitTimeFragment.arguments.containsKey("partySize") || getPartySize() != actionWalkUpListFragmentToWaitTimeFragment.getPartySize() || this.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK) != actionWalkUpListFragmentToWaitTimeFragment.arguments.containsKey(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK)) {
                return false;
            }
            if (getCompletionDeepLink() == null ? actionWalkUpListFragmentToWaitTimeFragment.getCompletionDeepLink() == null : getCompletionDeepLink().equals(actionWalkUpListFragmentToWaitTimeFragment.getCompletionDeepLink())) {
                return getActionId() == actionWalkUpListFragmentToWaitTimeFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_walkUpListFragment_to_waitTimeFragment;
        }

        public Bundle getArguments() {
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
            return (((((((getFacilityId() != null ? getFacilityId().hashCode() : 0) + 31) * 31) + getPartySize()) * 31) + (getCompletionDeepLink() != null ? getCompletionDeepLink().hashCode() : 0)) * 31) + getActionId();
        }

        public ActionWalkUpListFragmentToWaitTimeFragment setCompletionDeepLink(String str) {
            this.arguments.put(CheckInConstantsKt.DEEP_LINK_COMPLETION_DEEP_LINK, str);
            return this;
        }

        public ActionWalkUpListFragmentToWaitTimeFragment setFacilityId(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
            return this;
        }

        public ActionWalkUpListFragmentToWaitTimeFragment setPartySize(int i) {
            this.arguments.put("partySize", Integer.valueOf(i));
            return this;
        }

        public String toString() {
            return "ActionWalkUpListFragmentToWaitTimeFragment(actionId=" + getActionId() + "){facilityId=" + getFacilityId() + ", partySize=" + getPartySize() + ", completionDeepLink=" + getCompletionDeepLink() + "}";
        }

        private ActionWalkUpListFragmentToWaitTimeFragment(String str, int i) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"facilityId\" is marked as non-null but was passed a null value.");
            }
            map.put(CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, str);
            map.put("partySize", Integer.valueOf(i));
        }
    }

    private WalkUpListFragmentDirections() {
    }

    public static ActionWalkUpListFragmentToWaitTimeFragment actionWalkUpListFragmentToWaitTimeFragment(String str, int i) {
        return new ActionWalkUpListFragmentToWaitTimeFragment(str, i);
    }
}
