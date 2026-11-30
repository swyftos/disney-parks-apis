package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<String> f8029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<BackStackRecordState> f8030b;

    class a implements Parcelable.Creator<BackStackState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i6) {
            return new BackStackState[i6];
        }
    }

    BackStackState(List<String> list, List<BackStackRecordState> list2) {
        this.f8029a = list;
        this.f8030b = list2;
    }

    List<androidx.fragment.app.a> a(FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap map2 = new HashMap(this.f8029a.size());
        for (String str : this.f8029a) {
            Fragment fragment = map.get(str);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleB = fragmentManager.D0().B(str, null);
                if (bundleB != null) {
                    ClassLoader classLoader = fragmentManager.F0().getContext().getClassLoader();
                    Fragment fragmentA = ((FragmentState) bundleB.getParcelable(LocationConst.HDYawConst.KEY_HD_YAW_STATE)).a(fragmentManager.C0(), classLoader);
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
        Iterator<BackStackRecordState> it = this.f8030b.iterator();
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
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f8029a);
        parcel.writeTypedList(this.f8030b);
    }

    BackStackState(Parcel parcel) {
        this.f8029a = parcel.createStringArrayList();
        this.f8030b = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }
}
