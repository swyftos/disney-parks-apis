package xa0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class z extends u implements a0 {
    public z() {
        super("com.google.android.play.core.assetpacks.protocol.IAssetModuleServiceCallback");
    }

    @Override // xa0.u
    protected final boolean Y(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 2:
                int i3 = parcel.readInt();
                Bundle bundle = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                D(i3, bundle);
                return true;
            case 3:
                int i4 = parcel.readInt();
                Bundle bundle2 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                v(i4, bundle2);
                return true;
            case 4:
                int i5 = parcel.readInt();
                Bundle bundle3 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                k(i5, bundle3);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
                v.b(parcel);
                E(arrayListCreateTypedArrayList);
                return true;
            case 6:
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle4 = (Bundle) v.a(parcel, creator);
                Bundle bundle5 = (Bundle) v.a(parcel, creator);
                v.b(parcel);
                p(bundle4, bundle5);
                return true;
            case 7:
                Bundle bundle6 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                d(bundle6);
                return true;
            case 8:
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle7 = (Bundle) v.a(parcel, creator2);
                Bundle bundle8 = (Bundle) v.a(parcel, creator2);
                v.b(parcel);
                s(bundle7, bundle8);
                return true;
            case 9:
            default:
                return false;
            case 10:
                Parcelable.Creator creator3 = Bundle.CREATOR;
                Bundle bundle9 = (Bundle) v.a(parcel, creator3);
                Bundle bundle10 = (Bundle) v.a(parcel, creator3);
                v.b(parcel);
                H(bundle9, bundle10);
                return true;
            case 11:
                Parcelable.Creator creator4 = Bundle.CREATOR;
                Bundle bundle11 = (Bundle) v.a(parcel, creator4);
                Bundle bundle12 = (Bundle) v.a(parcel, creator4);
                v.b(parcel);
                n(bundle11, bundle12);
                return true;
            case 12:
                Parcelable.Creator creator5 = Bundle.CREATOR;
                Bundle bundle13 = (Bundle) v.a(parcel, creator5);
                Bundle bundle14 = (Bundle) v.a(parcel, creator5);
                v.b(parcel);
                y(bundle13, bundle14);
                return true;
            case 13:
                Parcelable.Creator creator6 = Bundle.CREATOR;
                Bundle bundle15 = (Bundle) v.a(parcel, creator6);
                Bundle bundle16 = (Bundle) v.a(parcel, creator6);
                v.b(parcel);
                L(bundle15, bundle16);
                return true;
            case 14:
                Parcelable.Creator creator7 = Bundle.CREATOR;
                Bundle bundle17 = (Bundle) v.a(parcel, creator7);
                Bundle bundle18 = (Bundle) v.a(parcel, creator7);
                v.b(parcel);
                J(bundle17, bundle18);
                return true;
            case 15:
                Bundle bundle19 = (Bundle) v.a(parcel, Bundle.CREATOR);
                v.b(parcel);
                c(bundle19);
                return true;
        }
    }
}
