package Q4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.identity.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class j extends p074y4.a {
    public static final Parcelable.Creator<j> CREATOR = new C();
    private final List a;
    private final int b;
    private final String c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {
        private final List a = new ArrayList();
        private int b = 5;

        public a a(e eVar) {
            C0819m.b(eVar instanceof I, "Geofence must be created using Geofence.Builder.");
            this.a.add((I) eVar);
            return this;
        }

        public a b(List<? extends e> list) {
            Iterator<? extends e> it = list.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            return this;
        }

        public j c() {
            C0819m.b(!this.a.isEmpty(), "No geofence has been added to this request.");
            return new j(new ArrayList(this.a), this.b, null);
        }

        public a d(int i) {
            this.b = i & 7;
            return this;
        }
    }

    j(List list, int i, String str) {
        this.a = list;
        this.b = i;
        this.c = str;
    }

    public int h() {
        return this.b;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.a);
        int length = strValueOf.length();
        int i = this.b;
        StringBuilder sb = new StringBuilder(length + 45 + String.valueOf(i).length() + 1);
        sb.append("GeofencingRequest[geofences=");
        sb.append(strValueOf);
        sb.append(", initialTrigger=");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.y(parcel, 1, list, false);
        p074y4.b.n(parcel, 2, h());
        p074y4.b.u(parcel, 4, this.c, false);
        p074y4.b.b(parcel, iA);
    }
}
