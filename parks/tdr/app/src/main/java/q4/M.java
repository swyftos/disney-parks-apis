package Q4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class m extends p074y4.a {
    public static final Parcelable.Creator<m> CREATOR = new s();
    private final List a;
    private final boolean b;
    private final boolean c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {
        private final ArrayList a = new ArrayList();
        private boolean b = false;
        private boolean c = false;

        public a a(LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.a.add(locationRequest);
            }
            return this;
        }

        public m b() {
            return new m(this.a, this.b, this.c);
        }

        public a c(boolean z) {
            this.b = z;
            return this;
        }
    }

    m(List list, boolean z, boolean z2) {
        this.a = list;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int iA = p074y4.b.a(parcel);
        p074y4.b.y(parcel, 1, Collections.unmodifiableList(list), false);
        p074y4.b.c(parcel, 2, this.b);
        p074y4.b.c(parcel, 3, this.c);
        p074y4.b.b(parcel, iA);
    }
}
