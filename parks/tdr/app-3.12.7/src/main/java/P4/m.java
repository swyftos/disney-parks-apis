package P4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class m extends p305x4.a {
    public static final Parcelable.Creator<m> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9761c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList f9762a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9763b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9764c = false;

        public a a(LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.f9762a.add(locationRequest);
            }
            return this;
        }

        public m b() {
            return new m(this.f9762a, this.f9763b, this.f9764c);
        }

        public a c(boolean z10) {
            this.f9763b = z10;
            return this;
        }
    }

    m(List list, boolean z10, boolean z11) {
        this.f9759a = list;
        this.f9760b = z10;
        this.f9761c = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        List list = this.f9759a;
        int iA = p305x4.b.a(parcel);
        p305x4.b.y(parcel, 1, Collections.unmodifiableList(list), false);
        p305x4.b.c(parcel, 2, this.f9760b);
        p305x4.b.c(parcel, 3, this.f9761c);
        p305x4.b.b(parcel, iA);
    }
}
