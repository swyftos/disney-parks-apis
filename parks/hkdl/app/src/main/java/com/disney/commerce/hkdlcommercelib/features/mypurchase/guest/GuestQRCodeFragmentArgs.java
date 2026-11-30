package com.disney.commerce.hkdlcommercelib.features.mypurchase.guest;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.b1;
import androidx.navigation.y;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseProductGuest;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class GuestQRCodeFragmentArgs implements y {
    private final HashMap arguments;

    public static GuestQRCodeFragmentArgs fromBundle(Bundle bundle) {
        MyPurchaseProductGuest[] myPurchaseProductGuestArr;
        GuestQRCodeFragmentArgs guestQRCodeFragmentArgs = new GuestQRCodeFragmentArgs();
        bundle.setClassLoader(GuestQRCodeFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("guests")) {
            throw new IllegalArgumentException("Required argument \"guests\" is missing and does not have an android:defaultValue");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("guests");
        if (parcelableArray != null) {
            myPurchaseProductGuestArr = new MyPurchaseProductGuest[parcelableArray.length];
            System.arraycopy(parcelableArray, 0, myPurchaseProductGuestArr, 0, parcelableArray.length);
        } else {
            myPurchaseProductGuestArr = null;
        }
        if (myPurchaseProductGuestArr == null) {
            throw new IllegalArgumentException("Argument \"guests\" is marked as non-null but was passed a null value.");
        }
        guestQRCodeFragmentArgs.arguments.put("guests", myPurchaseProductGuestArr);
        return guestQRCodeFragmentArgs;
    }

    public static GuestQRCodeFragmentArgs fromSavedStateHandle(b1 b1Var) {
        GuestQRCodeFragmentArgs guestQRCodeFragmentArgs = new GuestQRCodeFragmentArgs();
        if (!b1Var.a("guests")) {
            throw new IllegalArgumentException("Required argument \"guests\" is missing and does not have an android:defaultValue");
        }
        MyPurchaseProductGuest[] myPurchaseProductGuestArr = (MyPurchaseProductGuest[]) b1Var.b("guests");
        if (myPurchaseProductGuestArr == null) {
            throw new IllegalArgumentException("Argument \"guests\" is marked as non-null but was passed a null value.");
        }
        guestQRCodeFragmentArgs.arguments.put("guests", myPurchaseProductGuestArr);
        return guestQRCodeFragmentArgs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GuestQRCodeFragmentArgs guestQRCodeFragmentArgs = (GuestQRCodeFragmentArgs) obj;
        if (this.arguments.containsKey("guests") != guestQRCodeFragmentArgs.arguments.containsKey("guests")) {
            return false;
        }
        return getGuests() == null ? guestQRCodeFragmentArgs.getGuests() == null : getGuests().equals(guestQRCodeFragmentArgs.getGuests());
    }

    public MyPurchaseProductGuest[] getGuests() {
        return (MyPurchaseProductGuest[]) this.arguments.get("guests");
    }

    public int hashCode() {
        return 31 + Arrays.hashCode(getGuests());
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (this.arguments.containsKey("guests")) {
            bundle.putParcelableArray("guests", (MyPurchaseProductGuest[]) this.arguments.get("guests"));
        }
        return bundle;
    }

    public b1 toSavedStateHandle() {
        b1 b1Var = new b1();
        if (this.arguments.containsKey("guests")) {
            b1Var.d("guests", (MyPurchaseProductGuest[]) this.arguments.get("guests"));
        }
        return b1Var;
    }

    public String toString() {
        return "GuestQRCodeFragmentArgs{guests=" + getGuests() + "}";
    }

    private GuestQRCodeFragmentArgs() {
        this.arguments = new HashMap();
    }

    public static final class Builder {
        private final HashMap arguments;

        public Builder(GuestQRCodeFragmentArgs guestQRCodeFragmentArgs) {
            HashMap map = new HashMap();
            this.arguments = map;
            map.putAll(guestQRCodeFragmentArgs.arguments);
        }

        public GuestQRCodeFragmentArgs build() {
            return new GuestQRCodeFragmentArgs(this.arguments);
        }

        public MyPurchaseProductGuest[] getGuests() {
            return (MyPurchaseProductGuest[]) this.arguments.get("guests");
        }

        public Builder setGuests(MyPurchaseProductGuest[] myPurchaseProductGuestArr) {
            if (myPurchaseProductGuestArr == null) {
                throw new IllegalArgumentException("Argument \"guests\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("guests", myPurchaseProductGuestArr);
            return this;
        }

        public Builder(MyPurchaseProductGuest[] myPurchaseProductGuestArr) {
            HashMap map = new HashMap();
            this.arguments = map;
            if (myPurchaseProductGuestArr != null) {
                map.put("guests", myPurchaseProductGuestArr);
                return;
            }
            throw new IllegalArgumentException("Argument \"guests\" is marked as non-null but was passed a null value.");
        }
    }

    private GuestQRCodeFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.arguments = map2;
        map2.putAll(map);
    }
}
