package p318y4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C2608m;
import p305x4.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class h extends p305x4.a {
    public static final Parcelable.Creator<h> CREATOR = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f60929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f60930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f60931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f60932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f60933e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f60934f;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f60935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f60936b;

        a(long j10, long j11) {
            C2608m.o(j11);
            this.f60935a = j10;
            this.f60936b = j11;
        }
    }

    public h(int i10, int i11, Long l10, Long l11, int i12) {
        this.f60929a = i10;
        this.f60930b = i11;
        this.f60931c = l10;
        this.f60932d = l11;
        this.f60933e = i12;
        this.f60934f = (l10 == null || l11 == null || l11.longValue() == 0) ? null : new a(l10.longValue(), l11.longValue());
    }

    public int X() {
        return this.f60930b;
    }

    public int Y() {
        return this.f60929a;
    }

    public int h() {
        return this.f60933e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = b.a(parcel);
        b.n(parcel, 1, Y());
        b.n(parcel, 2, X());
        b.r(parcel, 3, this.f60931c, false);
        b.r(parcel, 4, this.f60932d, false);
        b.n(parcel, 5, h());
        b.b(parcel, iA);
    }
}
