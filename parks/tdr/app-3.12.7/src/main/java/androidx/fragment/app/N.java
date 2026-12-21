package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.p013lifecycle.AbstractC2335h;

/* JADX INFO: compiled from: FragmentState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class N implements Parcelable {
    public static final Parcelable.Creator<N> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f18714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f18715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f18716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f18717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f18718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f18719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f18720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f18721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f18722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f18723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f18724k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f18725l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final String f18726m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f18727n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f18728o;

    /* JADX INFO: compiled from: FragmentState.java */
    class a implements Parcelable.Creator<N> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public N createFromParcel(Parcel parcel) {
            return new N(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public N[] newArray(int i10) {
            return new N[i10];
        }
    }

    N(Fragment fragment) {
        this.f18714a = fragment.getClass().getName();
        this.f18715b = fragment.mWho;
        this.f18716c = fragment.mFromLayout;
        this.f18717d = fragment.mInDynamicContainer;
        this.f18718e = fragment.mFragmentId;
        this.f18719f = fragment.mContainerId;
        this.f18720g = fragment.mTag;
        this.f18721h = fragment.mRetainInstance;
        this.f18722i = fragment.mRemoving;
        this.f18723j = fragment.mDetached;
        this.f18724k = fragment.mHidden;
        this.f18725l = fragment.mMaxState.ordinal();
        this.f18726m = fragment.mTargetWho;
        this.f18727n = fragment.mTargetRequestCode;
        this.f18728o = fragment.mUserVisibleHint;
    }

    Fragment a(C2325y c2325y, ClassLoader classLoader) {
        Fragment fragmentA = c2325y.a(classLoader, this.f18714a);
        fragmentA.mWho = this.f18715b;
        fragmentA.mFromLayout = this.f18716c;
        fragmentA.mInDynamicContainer = this.f18717d;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f18718e;
        fragmentA.mContainerId = this.f18719f;
        fragmentA.mTag = this.f18720g;
        fragmentA.mRetainInstance = this.f18721h;
        fragmentA.mRemoving = this.f18722i;
        fragmentA.mDetached = this.f18723j;
        fragmentA.mHidden = this.f18724k;
        fragmentA.mMaxState = AbstractC2335h.b.values()[this.f18725l];
        fragmentA.mTargetWho = this.f18726m;
        fragmentA.mTargetRequestCode = this.f18727n;
        fragmentA.mUserVisibleHint = this.f18728o;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f18714a);
        sb2.append(" (");
        sb2.append(this.f18715b);
        sb2.append(")}:");
        if (this.f18716c) {
            sb2.append(" fromLayout");
        }
        if (this.f18717d) {
            sb2.append(" dynamicContainer");
        }
        if (this.f18719f != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f18719f));
        }
        String str = this.f18720g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f18720g);
        }
        if (this.f18721h) {
            sb2.append(" retainInstance");
        }
        if (this.f18722i) {
            sb2.append(" removing");
        }
        if (this.f18723j) {
            sb2.append(" detached");
        }
        if (this.f18724k) {
            sb2.append(" hidden");
        }
        if (this.f18726m != null) {
            sb2.append(" targetWho=");
            sb2.append(this.f18726m);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f18727n);
        }
        if (this.f18728o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f18714a);
        parcel.writeString(this.f18715b);
        parcel.writeInt(this.f18716c ? 1 : 0);
        parcel.writeInt(this.f18717d ? 1 : 0);
        parcel.writeInt(this.f18718e);
        parcel.writeInt(this.f18719f);
        parcel.writeString(this.f18720g);
        parcel.writeInt(this.f18721h ? 1 : 0);
        parcel.writeInt(this.f18722i ? 1 : 0);
        parcel.writeInt(this.f18723j ? 1 : 0);
        parcel.writeInt(this.f18724k ? 1 : 0);
        parcel.writeInt(this.f18725l);
        parcel.writeString(this.f18726m);
        parcel.writeInt(this.f18727n);
        parcel.writeInt(this.f18728o ? 1 : 0);
    }

    N(Parcel parcel) {
        this.f18714a = parcel.readString();
        this.f18715b = parcel.readString();
        this.f18716c = parcel.readInt() != 0;
        this.f18717d = parcel.readInt() != 0;
        this.f18718e = parcel.readInt();
        this.f18719f = parcel.readInt();
        this.f18720g = parcel.readString();
        this.f18721h = parcel.readInt() != 0;
        this.f18722i = parcel.readInt() != 0;
        this.f18723j = parcel.readInt() != 0;
        this.f18724k = parcel.readInt() != 0;
        this.f18725l = parcel.readInt();
        this.f18726m = parcel.readString();
        this.f18727n = parcel.readInt();
        this.f18728o = parcel.readInt() != 0;
    }
}
