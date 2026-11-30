package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int[] f8015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<String> f8016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f8017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int[] f8018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f8019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f8020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f8021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f8022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final CharSequence f8023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f8024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CharSequence f8025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final ArrayList<String> f8026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ArrayList<String> f8027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f8028n;

    class a implements Parcelable.Creator<BackStackRecordState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackRecordState[] newArray(int i6) {
            return new BackStackRecordState[i6];
        }
    }

    BackStackRecordState(androidx.fragment.app.a aVar) {
        int size = aVar.f8256c.size();
        this.f8015a = new int[size * 6];
        if (!aVar.f8262i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f8016b = new ArrayList<>(size);
        this.f8017c = new int[size];
        this.f8018d = new int[size];
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            m0.a aVar2 = aVar.f8256c.get(i7);
            int i8 = i6 + 1;
            this.f8015a[i6] = aVar2.f8273a;
            ArrayList<String> arrayList = this.f8016b;
            Fragment fragment = aVar2.f8274b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f8015a;
            iArr[i8] = aVar2.f8275c ? 1 : 0;
            iArr[i6 + 2] = aVar2.f8276d;
            iArr[i6 + 3] = aVar2.f8277e;
            int i9 = i6 + 5;
            iArr[i6 + 4] = aVar2.f8278f;
            i6 += 6;
            iArr[i9] = aVar2.f8279g;
            this.f8017c[i7] = aVar2.f8280h.ordinal();
            this.f8018d[i7] = aVar2.f8281i.ordinal();
        }
        this.f8019e = aVar.f8261h;
        this.f8020f = aVar.f8264k;
        this.f8021g = aVar.f8155v;
        this.f8022h = aVar.f8265l;
        this.f8023i = aVar.f8266m;
        this.f8024j = aVar.f8267n;
        this.f8025k = aVar.f8268o;
        this.f8026l = aVar.f8269p;
        this.f8027m = aVar.f8270q;
        this.f8028n = aVar.f8271r;
    }

    private void a(androidx.fragment.app.a aVar) {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            boolean z6 = true;
            if (i6 >= this.f8015a.length) {
                aVar.f8261h = this.f8019e;
                aVar.f8264k = this.f8020f;
                aVar.f8262i = true;
                aVar.f8265l = this.f8022h;
                aVar.f8266m = this.f8023i;
                aVar.f8267n = this.f8024j;
                aVar.f8268o = this.f8025k;
                aVar.f8269p = this.f8026l;
                aVar.f8270q = this.f8027m;
                aVar.f8271r = this.f8028n;
                return;
            }
            m0.a aVar2 = new m0.a();
            int i8 = i6 + 1;
            aVar2.f8273a = this.f8015a[i6];
            if (FragmentManager.S0(2)) {
                Objects.toString(aVar);
                int i9 = this.f8015a[i8];
            }
            aVar2.f8280h = androidx.lifecycle.u.b.values()[this.f8017c[i7]];
            aVar2.f8281i = androidx.lifecycle.u.b.values()[this.f8018d[i7]];
            int[] iArr = this.f8015a;
            int i10 = i6 + 2;
            if (iArr[i8] == 0) {
                z6 = false;
            }
            aVar2.f8275c = z6;
            int i11 = iArr[i10];
            aVar2.f8276d = i11;
            int i12 = iArr[i6 + 3];
            aVar2.f8277e = i12;
            int i13 = i6 + 5;
            int i14 = iArr[i6 + 4];
            aVar2.f8278f = i14;
            i6 += 6;
            int i15 = iArr[i13];
            aVar2.f8279g = i15;
            aVar.f8257d = i11;
            aVar.f8258e = i12;
            aVar.f8259f = i14;
            aVar.f8260g = i15;
            aVar.g(aVar2);
            i7++;
        }
    }

    public androidx.fragment.app.a b(FragmentManager fragmentManager) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        aVar.f8155v = this.f8021g;
        for (int i6 = 0; i6 < this.f8016b.size(); i6++) {
            String str = this.f8016b.get(i6);
            if (str != null) {
                aVar.f8256c.get(i6).f8274b = fragmentManager.l0(str);
            }
        }
        aVar.C(1);
        return aVar;
    }

    public androidx.fragment.app.a c(FragmentManager fragmentManager, Map<String, Fragment> map) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(fragmentManager);
        a(aVar);
        for (int i6 = 0; i6 < this.f8016b.size(); i6++) {
            String str = this.f8016b.get(i6);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.f8020f + " failed due to missing saved state for Fragment (" + str + ")");
                }
                aVar.f8256c.get(i6).f8274b = fragment;
            }
        }
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f8015a);
        parcel.writeStringList(this.f8016b);
        parcel.writeIntArray(this.f8017c);
        parcel.writeIntArray(this.f8018d);
        parcel.writeInt(this.f8019e);
        parcel.writeString(this.f8020f);
        parcel.writeInt(this.f8021g);
        parcel.writeInt(this.f8022h);
        TextUtils.writeToParcel(this.f8023i, parcel, 0);
        parcel.writeInt(this.f8024j);
        TextUtils.writeToParcel(this.f8025k, parcel, 0);
        parcel.writeStringList(this.f8026l);
        parcel.writeStringList(this.f8027m);
        parcel.writeInt(this.f8028n ? 1 : 0);
    }

    BackStackRecordState(Parcel parcel) {
        this.f8015a = parcel.createIntArray();
        this.f8016b = parcel.createStringArrayList();
        this.f8017c = parcel.createIntArray();
        this.f8018d = parcel.createIntArray();
        this.f8019e = parcel.readInt();
        this.f8020f = parcel.readString();
        this.f8021g = parcel.readInt();
        this.f8022h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f8023i = (CharSequence) creator.createFromParcel(parcel);
        this.f8024j = parcel.readInt();
        this.f8025k = (CharSequence) creator.createFromParcel(parcel);
        this.f8026l = parcel.createStringArrayList();
        this.f8027m = parcel.createStringArrayList();
        this.f8028n = parcel.readInt() != 0;
    }
}
