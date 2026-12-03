package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.p005lifecycle.AbstractC0862h;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackRecordState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class C0830b implements Parcelable {
    public static final Parcelable.Creator<C0830b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f9493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<String> f9494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f9495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f9496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f9497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f9498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f9499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f9500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CharSequence f9501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f9502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f9503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList<String> f9504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ArrayList<String> f9505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f9506n;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: BackStackRecordState.java */
    class a implements Parcelable.Creator<C0830b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0830b createFromParcel(Parcel parcel) {
            return new C0830b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0830b[] newArray(int i5) {
            return new C0830b[i5];
        }
    }

    C0830b(C0829a c0829a) {
        int size = c0829a.f9391c.size();
        this.f9493a = new int[size * 6];
        if (!c0829a.f9397i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f9494b = new ArrayList<>(size);
        this.f9495c = new int[size];
        this.f9496d = new int[size];
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Q.a aVar = c0829a.f9391c.get(i6);
            int i7 = i5 + 1;
            this.f9493a[i5] = aVar.f9408a;
            ArrayList<String> arrayList = this.f9494b;
            Fragment fragment = aVar.f9409b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f9493a;
            iArr[i7] = aVar.f9410c ? 1 : 0;
            iArr[i5 + 2] = aVar.f9411d;
            iArr[i5 + 3] = aVar.f9412e;
            int i8 = i5 + 5;
            iArr[i5 + 4] = aVar.f9413f;
            i5 += 6;
            iArr[i8] = aVar.f9414g;
            this.f9495c[i6] = aVar.f9415h.ordinal();
            this.f9496d[i6] = aVar.f9416i.ordinal();
        }
        this.f9497e = c0829a.f9396h;
        this.f9498f = c0829a.f9399k;
        this.f9499g = c0829a.f9491v;
        this.f9500h = c0829a.f9400l;
        this.f9501i = c0829a.f9401m;
        this.f9502j = c0829a.f9402n;
        this.f9503k = c0829a.f9403o;
        this.f9504l = c0829a.f9404p;
        this.f9505m = c0829a.f9405q;
        this.f9506n = c0829a.f9406r;
    }

    private void a(C0829a c0829a) {
        int i5 = 0;
        int i6 = 0;
        while (true) {
            boolean z4 = true;
            if (i5 >= this.f9493a.length) {
                c0829a.f9396h = this.f9497e;
                c0829a.f9399k = this.f9498f;
                c0829a.f9397i = true;
                c0829a.f9400l = this.f9500h;
                c0829a.f9401m = this.f9501i;
                c0829a.f9402n = this.f9502j;
                c0829a.f9403o = this.f9503k;
                c0829a.f9404p = this.f9504l;
                c0829a.f9405q = this.f9505m;
                c0829a.f9406r = this.f9506n;
                return;
            }
            Q.a aVar = new Q.a();
            int i7 = i5 + 1;
            aVar.f9408a = this.f9493a[i5];
            if (FragmentManager.P0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0829a + " op #" + i6 + " base fragment #" + this.f9493a[i7]);
            }
            aVar.f9415h = AbstractC0862h.b.values()[this.f9495c[i6]];
            aVar.f9416i = AbstractC0862h.b.values()[this.f9496d[i6]];
            int[] iArr = this.f9493a;
            int i8 = i5 + 2;
            if (iArr[i7] == 0) {
                z4 = false;
            }
            aVar.f9410c = z4;
            int i9 = iArr[i8];
            aVar.f9411d = i9;
            int i10 = iArr[i5 + 3];
            aVar.f9412e = i10;
            int i11 = i5 + 5;
            int i12 = iArr[i5 + 4];
            aVar.f9413f = i12;
            i5 += 6;
            int i13 = iArr[i11];
            aVar.f9414g = i13;
            c0829a.f9392d = i9;
            c0829a.f9393e = i10;
            c0829a.f9394f = i12;
            c0829a.f9395g = i13;
            c0829a.f(aVar);
            i6++;
        }
    }

    public C0829a b(FragmentManager fragmentManager) {
        C0829a c0829a = new C0829a(fragmentManager);
        a(c0829a);
        c0829a.f9491v = this.f9499g;
        for (int i5 = 0; i5 < this.f9494b.size(); i5++) {
            String str = this.f9494b.get(i5);
            if (str != null) {
                c0829a.f9391c.get(i5).f9409b = fragmentManager.k0(str);
            }
        }
        c0829a.v(1);
        return c0829a;
    }

    public C0829a c(FragmentManager fragmentManager, Map<String, Fragment> map) {
        C0829a c0829a = new C0829a(fragmentManager);
        a(c0829a);
        for (int i5 = 0; i5 < this.f9494b.size(); i5++) {
            String str = this.f9494b.get(i5);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f9498f + " failed due to missing saved state for Fragment (" + str + ")");
                }
                c0829a.f9391c.get(i5).f9409b = fragment;
            }
        }
        return c0829a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeIntArray(this.f9493a);
        parcel.writeStringList(this.f9494b);
        parcel.writeIntArray(this.f9495c);
        parcel.writeIntArray(this.f9496d);
        parcel.writeInt(this.f9497e);
        parcel.writeString(this.f9498f);
        parcel.writeInt(this.f9499g);
        parcel.writeInt(this.f9500h);
        TextUtils.writeToParcel(this.f9501i, parcel, 0);
        parcel.writeInt(this.f9502j);
        TextUtils.writeToParcel(this.f9503k, parcel, 0);
        parcel.writeStringList(this.f9504l);
        parcel.writeStringList(this.f9505m);
        parcel.writeInt(this.f9506n ? 1 : 0);
    }

    C0830b(Parcel parcel) {
        this.f9493a = parcel.createIntArray();
        this.f9494b = parcel.createStringArrayList();
        this.f9495c = parcel.createIntArray();
        this.f9496d = parcel.createIntArray();
        this.f9497e = parcel.readInt();
        this.f9498f = parcel.readString();
        this.f9499g = parcel.readInt();
        this.f9500h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f9501i = (CharSequence) creator.createFromParcel(parcel);
        this.f9502j = parcel.readInt();
        this.f9503k = (CharSequence) creator.createFromParcel(parcel);
        this.f9504l = parcel.createStringArrayList();
        this.f9505m = parcel.createStringArrayList();
        this.f9506n = parcel.readInt() != 0;
    }
}
