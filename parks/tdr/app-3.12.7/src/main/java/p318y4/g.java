package p318y4;

import android.os.Parcel;
import android.os.Parcelable;
import p305x4.a;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g extends a {
    public static final Parcelable.Creator<g> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f60927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f60928b;

    public g(int i10) {
        this(i10, false);
    }

    public final boolean X() {
        return this.f60928b;
    }

    public int h() {
        return this.f60927a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = b.a(parcel);
        b.n(parcel, 1, h());
        b.c(parcel, 2, this.f60928b);
        b.b(parcel, iA);
    }

    public g(int i10, boolean z10) {
        this.f60927a = i10;
        this.f60928b = z10;
    }
}
