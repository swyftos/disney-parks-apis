package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.p013lifecycle.AbstractC2335h;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecordState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class C2303b implements Parcelable {
    public static final Parcelable.Creator<C2303b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f18845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<String> f18846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f18847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f18848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f18849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f18850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f18851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f18852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CharSequence f18853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f18854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f18855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList<String> f18856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ArrayList<String> f18857m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f18858n;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: BackStackRecordState.java */
    class a implements Parcelable.Creator<C2303b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2303b createFromParcel(Parcel parcel) {
            return new C2303b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2303b[] newArray(int i10) {
            return new C2303b[i10];
        }
    }

    C2303b(C2302a c2302a) {
        int size = c2302a.f18743c.size();
        this.f18845a = new int[size * 6];
        if (!c2302a.f18749i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f18846b = new ArrayList<>(size);
        this.f18847c = new int[size];
        this.f18848d = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Q.a aVar = c2302a.f18743c.get(i11);
            int i12 = i10 + 1;
            this.f18845a[i10] = aVar.f18760a;
            ArrayList<String> arrayList = this.f18846b;
            Fragment fragment = aVar.f18761b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f18845a;
            iArr[i12] = aVar.f18762c ? 1 : 0;
            iArr[i10 + 2] = aVar.f18763d;
            iArr[i10 + 3] = aVar.f18764e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar.f18765f;
            i10 += 6;
            iArr[i13] = aVar.f18766g;
            this.f18847c[i11] = aVar.f18767h.ordinal();
            this.f18848d[i11] = aVar.f18768i.ordinal();
        }
        this.f18849e = c2302a.f18748h;
        this.f18850f = c2302a.f18751k;
        this.f18851g = c2302a.f18843v;
        this.f18852h = c2302a.f18752l;
        this.f18853i = c2302a.f18753m;
        this.f18854j = c2302a.f18754n;
        this.f18855k = c2302a.f18755o;
        this.f18856l = c2302a.f18756p;
        this.f18857m = c2302a.f18757q;
        this.f18858n = c2302a.f18758r;
    }

    private void a(C2302a c2302a) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f18845a.length) {
                c2302a.f18748h = this.f18849e;
                c2302a.f18751k = this.f18850f;
                c2302a.f18749i = true;
                c2302a.f18752l = this.f18852h;
                c2302a.f18753m = this.f18853i;
                c2302a.f18754n = this.f18854j;
                c2302a.f18755o = this.f18855k;
                c2302a.f18756p = this.f18856l;
                c2302a.f18757q = this.f18857m;
                c2302a.f18758r = this.f18858n;
                return;
            }
            Q.a aVar = new Q.a();
            int i12 = i10 + 1;
            aVar.f18760a = this.f18845a[i10];
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Instantiate " + c2302a + " op #" + i11 + " base fragment #" + this.f18845a[i12]);
            }
            aVar.f18767h = AbstractC2335h.b.values()[this.f18847c[i11]];
            aVar.f18768i = AbstractC2335h.b.values()[this.f18848d[i11]];
            int[] iArr = this.f18845a;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar.f18762c = z10;
            int i14 = iArr[i13];
            aVar.f18763d = i14;
            int i15 = iArr[i10 + 3];
            aVar.f18764e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar.f18765f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar.f18766g = i18;
            c2302a.f18744d = i14;
            c2302a.f18745e = i15;
            c2302a.f18746f = i17;
            c2302a.f18747g = i18;
            c2302a.f(aVar);
            i11++;
        }
    }

    public C2302a b(FragmentManager fragmentManager) {
        C2302a c2302a = new C2302a(fragmentManager);
        a(c2302a);
        c2302a.f18843v = this.f18851g;
        for (int i10 = 0; i10 < this.f18846b.size(); i10++) {
            String str = this.f18846b.get(i10);
            if (str != null) {
                c2302a.f18743c.get(i10).f18761b = fragmentManager.k0(str);
            }
        }
        c2302a.v(1);
        return c2302a;
    }

    public C2302a c(FragmentManager fragmentManager, Map<String, Fragment> map) {
        C2302a c2302a = new C2302a(fragmentManager);
        a(c2302a);
        for (int i10 = 0; i10 < this.f18846b.size(); i10++) {
            String str = this.f18846b.get(i10);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f18850f + " failed due to missing saved state for Fragment (" + str + ")");
                }
                c2302a.f18743c.get(i10).f18761b = fragment;
            }
        }
        return c2302a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f18845a);
        parcel.writeStringList(this.f18846b);
        parcel.writeIntArray(this.f18847c);
        parcel.writeIntArray(this.f18848d);
        parcel.writeInt(this.f18849e);
        parcel.writeString(this.f18850f);
        parcel.writeInt(this.f18851g);
        parcel.writeInt(this.f18852h);
        TextUtils.writeToParcel(this.f18853i, parcel, 0);
        parcel.writeInt(this.f18854j);
        TextUtils.writeToParcel(this.f18855k, parcel, 0);
        parcel.writeStringList(this.f18856l);
        parcel.writeStringList(this.f18857m);
        parcel.writeInt(this.f18858n ? 1 : 0);
    }

    C2303b(Parcel parcel) {
        this.f18845a = parcel.createIntArray();
        this.f18846b = parcel.createStringArrayList();
        this.f18847c = parcel.createIntArray();
        this.f18848d = parcel.createIntArray();
        this.f18849e = parcel.readInt();
        this.f18850f = parcel.readString();
        this.f18851g = parcel.readInt();
        this.f18852h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f18853i = (CharSequence) creator.createFromParcel(parcel);
        this.f18854j = parcel.readInt();
        this.f18855k = (CharSequence) creator.createFromParcel(parcel);
        this.f18856l = parcel.createStringArrayList();
        this.f18857m = parcel.createStringArrayList();
        this.f18858n = parcel.readInt() != 0;
    }
}
