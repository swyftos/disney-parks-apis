package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BackStackState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
class C2304c implements Parcelable {
    public static final Parcelable.Creator<C2304c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<String> f18859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<C2303b> f18860b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: BackStackState.java */
    class a implements Parcelable.Creator<C2304c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C2304c createFromParcel(Parcel parcel) {
            return new C2304c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C2304c[] newArray(int i10) {
            return new C2304c[i10];
        }
    }

    C2304c(List<String> list, List<C2303b> list2) {
        this.f18859a = list;
        this.f18860b = list2;
    }

    List<C2302a> a(FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap map2 = new HashMap(this.f18859a.size());
        for (String str : this.f18859a) {
            Fragment fragment = map.get(str);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleB = fragmentManager.A0().B(str, null);
                if (bundleB != null) {
                    ClassLoader classLoader = fragmentManager.C0().getContext().getClassLoader();
                    Fragment fragmentA = ((N) bundleB.getParcelable("state")).a(fragmentManager.z0(), classLoader);
                    fragmentA.mSavedFragmentState = bundleB;
                    if (bundleB.getBundle("savedInstanceState") == null) {
                        fragmentA.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleB.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentA.setArguments(bundle);
                    map2.put(fragmentA.mWho, fragmentA);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C2303b> it = this.f18860b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c(fragmentManager, map2));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f18859a);
        parcel.writeTypedList(this.f18860b);
    }

    C2304c(Parcel parcel) {
        this.f18859a = parcel.createStringArrayList();
        this.f18860b = parcel.createTypedArrayList(C2303b.CREATOR);
    }
}
