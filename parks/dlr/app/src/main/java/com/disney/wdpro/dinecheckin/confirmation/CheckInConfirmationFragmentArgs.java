package com.disney.wdpro.dinecheckin.confirmation;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.b1;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import java.io.Serializable;
import java.util.HashMap;
import u8.y;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class CheckInConfirmationFragmentArgs implements y {
    private final HashMap arguments;

    public static CheckInConfirmationFragmentArgs fromBundle(Bundle bundle) {
        CheckInConfirmationFragmentArgs checkInConfirmationFragmentArgs = new CheckInConfirmationFragmentArgs();
        bundle.setClassLoader(CheckInConfirmationFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("addWalkUpResponse")) {
            throw new IllegalArgumentException("Required argument \"addWalkUpResponse\" is missing and does not have an android:defaultValue");
        }
        if (Parcelable.class.isAssignableFrom(AddWalkUpResponse.class) || Serializable.class.isAssignableFrom(AddWalkUpResponse.class)) {
            checkInConfirmationFragmentArgs.arguments.put("addWalkUpResponse", (AddWalkUpResponse) bundle.get("addWalkUpResponse"));
            return checkInConfirmationFragmentArgs;
        }
        throw new UnsupportedOperationException(AddWalkUpResponse.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
    }

    public static CheckInConfirmationFragmentArgs fromSavedStateHandle(b1 b1Var) {
        CheckInConfirmationFragmentArgs checkInConfirmationFragmentArgs = new CheckInConfirmationFragmentArgs();
        if (!b1Var.a("addWalkUpResponse")) {
            throw new IllegalArgumentException("Required argument \"addWalkUpResponse\" is missing and does not have an android:defaultValue");
        }
        checkInConfirmationFragmentArgs.arguments.put("addWalkUpResponse", (AddWalkUpResponse) b1Var.b("addWalkUpResponse"));
        return checkInConfirmationFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CheckInConfirmationFragmentArgs checkInConfirmationFragmentArgs = (CheckInConfirmationFragmentArgs) obj;
        if (this.arguments.containsKey("addWalkUpResponse") != checkInConfirmationFragmentArgs.arguments.containsKey("addWalkUpResponse")) {
            return false;
        }
        return getAddWalkUpResponse() == null ? checkInConfirmationFragmentArgs.getAddWalkUpResponse() == null : getAddWalkUpResponse().equals(checkInConfirmationFragmentArgs.getAddWalkUpResponse());
    }

    public AddWalkUpResponse getAddWalkUpResponse() {
        return (AddWalkUpResponse) this.arguments.get("addWalkUpResponse");
    }

    public int hashCode() {
        return 31 + (getAddWalkUpResponse() != null ? getAddWalkUpResponse().hashCode() : 0);
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("addWalkUpResponse")) {
            AddWalkUpResponse addWalkUpResponse = (AddWalkUpResponse) this.arguments.get("addWalkUpResponse");
            if (!Parcelable.class.isAssignableFrom(AddWalkUpResponse.class) && addWalkUpResponse != null) {
                if (Serializable.class.isAssignableFrom(AddWalkUpResponse.class)) {
                    bundle.putSerializable("addWalkUpResponse", (Serializable) Serializable.class.cast(addWalkUpResponse));
                    return bundle;
                }
                throw new UnsupportedOperationException(AddWalkUpResponse.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            bundle.putParcelable("addWalkUpResponse", (Parcelable) Parcelable.class.cast(addWalkUpResponse));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("addWalkUpResponse")) {
            AddWalkUpResponse addWalkUpResponse = (AddWalkUpResponse) this.arguments.get("addWalkUpResponse");
            if (!Parcelable.class.isAssignableFrom(AddWalkUpResponse.class) && addWalkUpResponse != null) {
                if (Serializable.class.isAssignableFrom(AddWalkUpResponse.class)) {
                    b1Var.d("addWalkUpResponse", (Serializable) Serializable.class.cast(addWalkUpResponse));
                    return b1Var;
                }
                throw new UnsupportedOperationException(AddWalkUpResponse.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            b1Var.d("addWalkUpResponse", (Parcelable) Parcelable.class.cast(addWalkUpResponse));
        }
        return b1Var;
    }

    public String toString() {
        return "CheckInConfirmationFragmentArgs{addWalkUpResponse=" + getAddWalkUpResponse() + "}";
    }

    private CheckInConfirmationFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(CheckInConfirmationFragmentArgs checkInConfirmationFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(checkInConfirmationFragmentArgs.arguments);
        }

        public CheckInConfirmationFragmentArgs build() {
            return new CheckInConfirmationFragmentArgs(this.arguments);
        }

        public AddWalkUpResponse getAddWalkUpResponse() {
            return (AddWalkUpResponse) this.arguments.get("addWalkUpResponse");
        }

        public Builder setAddWalkUpResponse(AddWalkUpResponse addWalkUpResponse) {
            this.arguments.put("addWalkUpResponse", addWalkUpResponse);
            return this;
        }

        public Builder(AddWalkUpResponse addWalkUpResponse) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.put("addWalkUpResponse", addWalkUpResponse);
        }
    }

    private CheckInConfirmationFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
