package com.disney.commerce.hkdlcommercelib.features.mypurchase.record;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class DPAPurchaseRecordFragmentArgs implements y {
    private final HashMap arguments;

    public static DPAPurchaseRecordFragmentArgs fromBundle(Bundle bundle) {
        DPAPurchaseRecordFragmentArgs dPAPurchaseRecordFragmentArgs = new DPAPurchaseRecordFragmentArgs();
        bundle.setClassLoader(DPAPurchaseRecordFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("item")) {
            throw new IllegalArgumentException("Required argument \"item\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(MyPurchaseResponse.class) && !Serializable.class.isAssignableFrom(MyPurchaseResponse.class)) {
            throw new UnsupportedOperationException(MyPurchaseResponse.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        MyPurchaseResponse myPurchaseResponse = (MyPurchaseResponse) bundle.get("item");
        if (myPurchaseResponse == null) {
            throw new IllegalArgumentException("Argument \"item\" is marked as non-null but was passed a null value.");
        }
        dPAPurchaseRecordFragmentArgs.arguments.put("item", myPurchaseResponse);
        return dPAPurchaseRecordFragmentArgs;
    }

    public static DPAPurchaseRecordFragmentArgs fromSavedStateHandle(b1 b1Var) {
        DPAPurchaseRecordFragmentArgs dPAPurchaseRecordFragmentArgs = new DPAPurchaseRecordFragmentArgs();
        if (!b1Var.a("item")) {
            throw new IllegalArgumentException("Required argument \"item\" is missing and does not have an android:defaultValue");
        }
        MyPurchaseResponse myPurchaseResponse = (MyPurchaseResponse) b1Var.b("item");
        if (myPurchaseResponse == null) {
            throw new IllegalArgumentException("Argument \"item\" is marked as non-null but was passed a null value.");
        }
        dPAPurchaseRecordFragmentArgs.arguments.put("item", myPurchaseResponse);
        return dPAPurchaseRecordFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DPAPurchaseRecordFragmentArgs dPAPurchaseRecordFragmentArgs = (DPAPurchaseRecordFragmentArgs) obj;
        if (this.arguments.containsKey("item") != dPAPurchaseRecordFragmentArgs.arguments.containsKey("item")) {
            return false;
        }
        return getItem() == null ? dPAPurchaseRecordFragmentArgs.getItem() == null : getItem().equals(dPAPurchaseRecordFragmentArgs.getItem());
    }

    public MyPurchaseResponse getItem() {
        return (MyPurchaseResponse) this.arguments.get("item");
    }

    public int hashCode() {
        return 31 + (getItem() != null ? getItem().hashCode() : 0);
    }

    public Bundle toBundle() {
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

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("item")) {
            MyPurchaseResponse myPurchaseResponse = (MyPurchaseResponse) this.arguments.get("item");
            if (!Parcelable.class.isAssignableFrom(MyPurchaseResponse.class) && myPurchaseResponse != null) {
                if (Serializable.class.isAssignableFrom(MyPurchaseResponse.class)) {
                    b1Var.d("item", (Serializable) Serializable.class.cast(myPurchaseResponse));
                    return b1Var;
                }
                throw new UnsupportedOperationException(MyPurchaseResponse.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            b1Var.d("item", (Parcelable) Parcelable.class.cast(myPurchaseResponse));
        }
        return b1Var;
    }

    public String toString() {
        return "DPAPurchaseRecordFragmentArgs{item=" + getItem() + "}";
    }

    private DPAPurchaseRecordFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(DPAPurchaseRecordFragmentArgs dPAPurchaseRecordFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(dPAPurchaseRecordFragmentArgs.arguments);
        }

        public DPAPurchaseRecordFragmentArgs build() {
            return new DPAPurchaseRecordFragmentArgs(this.arguments);
        }

        public MyPurchaseResponse getItem() {
            return (MyPurchaseResponse) this.arguments.get("item");
        }

        public Builder setItem(MyPurchaseResponse myPurchaseResponse) {
            if (myPurchaseResponse == null) {
                throw new IllegalArgumentException("Argument \"item\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("item", myPurchaseResponse);
            return this;
        }

        public Builder(MyPurchaseResponse myPurchaseResponse) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (myPurchaseResponse != null) {
                map.put("item", myPurchaseResponse);
                return;
            }
            throw new IllegalArgumentException("Argument \"item\" is marked as non-null but was passed a null value.");
        }
    }

    private DPAPurchaseRecordFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
