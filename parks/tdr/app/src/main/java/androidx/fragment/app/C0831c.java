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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
class C0831c implements Parcelable {
    public static final Parcelable.Creator<C0831c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<String> f9507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<C0830b> f9508b;

    /* JADX INFO: renamed from: androidx.fragment.app.c$a */
    /* JADX INFO: compiled from: BackStackState.java */
    class a implements Parcelable.Creator<C0831c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0831c createFromParcel(Parcel parcel) {
            return new C0831c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0831c[] newArray(int i5) {
            return new C0831c[i5];
        }
    }

    C0831c(List<String> list, List<C0830b> list2) {
        this.f9507a = list;
        this.f9508b = list2;
    }

    List<C0829a> a(FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap map2 = new HashMap(this.f9507a.size());
        for (String str : this.f9507a) {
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
        Iterator<C0830b> it = this.f9508b.iterator();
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
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeStringList(this.f9507a);
        parcel.writeTypedList(this.f9508b);
    }

    C0831c(Parcel parcel) {
        this.f9507a = parcel.createStringArrayList();
        this.f9508b = parcel.createTypedArrayList(C0830b.CREATOR);
    }
}
