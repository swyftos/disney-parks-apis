package M4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: M4.r7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0424r7 extends p074y4.a {
    public static final Parcelable.Creator<C0424r7> CREATOR = new C0285f();
    public String a;
    public String b;

    public C0424r7() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = p074y4.b.a(parcel);
        p074y4.b.u(parcel, 2, this.a, false);
        p074y4.b.u(parcel, 3, this.b, false);
        p074y4.b.b(parcel, iA);
    }

    public C0424r7(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
