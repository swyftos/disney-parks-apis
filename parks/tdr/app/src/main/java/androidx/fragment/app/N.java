package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.p005lifecycle.AbstractC0862h;

/* JADX INFO: compiled from: FragmentState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class N implements Parcelable {
    public static final Parcelable.Creator<N> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f9362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f9363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f9364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f9365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f9366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f9367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f9368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f9369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f9370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f9371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f9372k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f9373l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final String f9374m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final int f9375n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f9376o;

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
        public N[] newArray(int i5) {
            return new N[i5];
        }
    }

    N(Fragment fragment) {
        this.f9362a = fragment.getClass().getName();
        this.f9363b = fragment.mWho;
        this.f9364c = fragment.mFromLayout;
        this.f9365d = fragment.mInDynamicContainer;
        this.f9366e = fragment.mFragmentId;
        this.f9367f = fragment.mContainerId;
        this.f9368g = fragment.mTag;
        this.f9369h = fragment.mRetainInstance;
        this.f9370i = fragment.mRemoving;
        this.f9371j = fragment.mDetached;
        this.f9372k = fragment.mHidden;
        this.f9373l = fragment.mMaxState.ordinal();
        this.f9374m = fragment.mTargetWho;
        this.f9375n = fragment.mTargetRequestCode;
        this.f9376o = fragment.mUserVisibleHint;
    }

    Fragment a(C0852y c0852y, ClassLoader classLoader) {
        Fragment fragmentA = c0852y.a(classLoader, this.f9362a);
        fragmentA.mWho = this.f9363b;
        fragmentA.mFromLayout = this.f9364c;
        fragmentA.mInDynamicContainer = this.f9365d;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f9366e;
        fragmentA.mContainerId = this.f9367f;
        fragmentA.mTag = this.f9368g;
        fragmentA.mRetainInstance = this.f9369h;
        fragmentA.mRemoving = this.f9370i;
        fragmentA.mDetached = this.f9371j;
        fragmentA.mHidden = this.f9372k;
        fragmentA.mMaxState = AbstractC0862h.b.values()[this.f9373l];
        fragmentA.mTargetWho = this.f9374m;
        fragmentA.mTargetRequestCode = this.f9375n;
        fragmentA.mUserVisibleHint = this.f9376o;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f9362a);
        sb.append(" (");
        sb.append(this.f9363b);
        sb.append(")}:");
        if (this.f9364c) {
            sb.append(" fromLayout");
        }
        if (this.f9365d) {
            sb.append(" dynamicContainer");
        }
        if (this.f9367f != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f9367f));
        }
        String str = this.f9368g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f9368g);
        }
        if (this.f9369h) {
            sb.append(" retainInstance");
        }
        if (this.f9370i) {
            sb.append(" removing");
        }
        if (this.f9371j) {
            sb.append(" detached");
        }
        if (this.f9372k) {
            sb.append(" hidden");
        }
        if (this.f9374m != null) {
            sb.append(" targetWho=");
            sb.append(this.f9374m);
            sb.append(" targetRequestCode=");
            sb.append(this.f9375n);
        }
        if (this.f9376o) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f9362a);
        parcel.writeString(this.f9363b);
        parcel.writeInt(this.f9364c ? 1 : 0);
        parcel.writeInt(this.f9365d ? 1 : 0);
        parcel.writeInt(this.f9366e);
        parcel.writeInt(this.f9367f);
        parcel.writeString(this.f9368g);
        parcel.writeInt(this.f9369h ? 1 : 0);
        parcel.writeInt(this.f9370i ? 1 : 0);
        parcel.writeInt(this.f9371j ? 1 : 0);
        parcel.writeInt(this.f9372k ? 1 : 0);
        parcel.writeInt(this.f9373l);
        parcel.writeString(this.f9374m);
        parcel.writeInt(this.f9375n);
        parcel.writeInt(this.f9376o ? 1 : 0);
    }

    N(Parcel parcel) {
        this.f9362a = parcel.readString();
        this.f9363b = parcel.readString();
        this.f9364c = parcel.readInt() != 0;
        this.f9365d = parcel.readInt() != 0;
        this.f9366e = parcel.readInt();
        this.f9367f = parcel.readInt();
        this.f9368g = parcel.readString();
        this.f9369h = parcel.readInt() != 0;
        this.f9370i = parcel.readInt() != 0;
        this.f9371j = parcel.readInt() != 0;
        this.f9372k = parcel.readInt() != 0;
        this.f9373l = parcel.readInt();
        this.f9374m = parcel.readString();
        this.f9375n = parcel.readInt();
        this.f9376o = parcel.readInt() != 0;
    }
}
