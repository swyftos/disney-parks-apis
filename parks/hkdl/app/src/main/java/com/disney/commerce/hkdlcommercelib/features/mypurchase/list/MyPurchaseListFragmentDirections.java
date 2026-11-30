package com.disney.commerce.hkdlcommercelib.features.mypurchase.list;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.m1;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class MyPurchaseListFragmentDirections {

    public static class ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment implements m1 {
        private final HashMap arguments;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment actionMyPurchaseListFragmentToDPAPurchaseRecordFragment = (ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment) obj;
            if (this.arguments.containsKey("item") != actionMyPurchaseListFragmentToDPAPurchaseRecordFragment.arguments.containsKey("item")) {
                return false;
            }
            if (getItem() == null ? actionMyPurchaseListFragmentToDPAPurchaseRecordFragment.getItem() == null : getItem().equals(actionMyPurchaseListFragmentToDPAPurchaseRecordFragment.getItem())) {
                return getActionId() == actionMyPurchaseListFragmentToDPAPurchaseRecordFragment.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return R.id.action_myPurchaseListFragment_to_DPAPurchaseRecordFragment;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("item")) {
                MyPurchaseResponse myPurchaseResponse = (MyPurchaseResponse) this.arguments.get("item");
                if (!Parcelable.class.isAssignableFrom(MyPurchaseResponse.class) && myPurchaseResponse != null) {
                    if (Serializable.class.isAssignableFrom(MyPurchaseResponse.class)) {
                        bundle.putSerializable("item", (Serializable) Serializable.class.cast(myPurchaseResponse));
                        return bundle;
                    }
                    throw new UnsupportedOperationException(MyPurchaseResponse.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
                bundle.putParcelable("item", (Parcelable) Parcelable.class.cast(myPurchaseResponse));
            }
            return bundle;
        }

        public MyPurchaseResponse getItem() {
            return (MyPurchaseResponse) this.arguments.get("item");
        }

        public int hashCode() {
            return (((getItem() != null ? getItem().hashCode() : 0) + 31) * 31) + getActionId();
        }

        public ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment setItem(MyPurchaseResponse myPurchaseResponse) {
            if (myPurchaseResponse == null) {
                throw new IllegalArgumentException("Argument \"item\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("item", myPurchaseResponse);
            return this;
        }

        public String toString() {
            return "ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment(actionId=" + getActionId() + "){item=" + getItem() + "}";
        }

        private ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment(MyPurchaseResponse myPurchaseResponse) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (myPurchaseResponse == null) {
                throw new IllegalArgumentException("Argument \"item\" is marked as non-null but was passed a null value.");
            }
            map.put("item", myPurchaseResponse);
        }
    }

    private MyPurchaseListFragmentDirections() {
    }

    public static ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment actionMyPurchaseListFragmentToDPAPurchaseRecordFragment(MyPurchaseResponse myPurchaseResponse) {
        return new ActionMyPurchaseListFragmentToDPAPurchaseRecordFragment(myPurchaseResponse);
    }
}
