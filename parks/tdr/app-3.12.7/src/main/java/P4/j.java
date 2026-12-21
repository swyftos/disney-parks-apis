package P4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.identity.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class j extends p305x4.a {
    public static final Parcelable.Creator<j> CREATOR = new C();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9756c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f9757a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9758b = 5;

        public a a(e eVar) {
            C2608m.b(eVar instanceof I, "Geofence must be created using Geofence.Builder.");
            this.f9757a.add((I) eVar);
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
            C2608m.b(!this.f9757a.isEmpty(), "No geofence has been added to this request.");
            return new j(new ArrayList(this.f9757a), this.f9758b, null);
        }

        public a d(int i10) {
            this.f9758b = i10 & 7;
            return this;
        }
    }

    j(List list, int i10, String str) {
        this.f9754a = list;
        this.f9755b = i10;
        this.f9756c = str;
    }

    public int h() {
        return this.f9755b;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f9754a);
        int length = strValueOf.length();
        int i10 = this.f9755b;
        StringBuilder sb2 = new StringBuilder(length + 45 + String.valueOf(i10).length() + 1);
        sb2.append("GeofencingRequest[geofences=");
        sb2.append(strValueOf);
        sb2.append(", initialTrigger=");
        sb2.append(i10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List list = this.f9754a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.y(parcel, 1, list, false);
        p305x4.b.n(parcel, 2, h());
        p305x4.b.u(parcel, 4, this.f9756c, false);
        p305x4.b.b(parcel, iA);
    }
}
