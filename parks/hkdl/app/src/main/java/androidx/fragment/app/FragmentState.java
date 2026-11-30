package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f8139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f8140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f8141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f8142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f8143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f8144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f8145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f8146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f8147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final boolean f8148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final int f8149k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final String f8150l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final int f8151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f8152n;

    class a implements Parcelable.Creator<FragmentState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i6) {
            return new FragmentState[i6];
        }
    }

    FragmentState(Fragment fragment) {
        this.f8139a = fragment.getClass().getName();
        this.f8140b = fragment.mWho;
        this.f8141c = fragment.mFromLayout;
        this.f8142d = fragment.mFragmentId;
        this.f8143e = fragment.mContainerId;
        this.f8144f = fragment.mTag;
        this.f8145g = fragment.mRetainInstance;
        this.f8146h = fragment.mRemoving;
        this.f8147i = fragment.mDetached;
        this.f8148j = fragment.mHidden;
        this.f8149k = fragment.mMaxState.ordinal();
        this.f8150l = fragment.mTargetWho;
        this.f8151m = fragment.mTargetRequestCode;
        this.f8152n = fragment.mUserVisibleHint;
    }

    Fragment a(v vVar, ClassLoader classLoader) {
        Fragment fragmentA = vVar.a(classLoader, this.f8139a);
        fragmentA.mWho = this.f8140b;
        fragmentA.mFromLayout = this.f8141c;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f8142d;
        fragmentA.mContainerId = this.f8143e;
        fragmentA.mTag = this.f8144f;
        fragmentA.mRetainInstance = this.f8145g;
        fragmentA.mRemoving = this.f8146h;
        fragmentA.mDetached = this.f8147i;
        fragmentA.mHidden = this.f8148j;
        fragmentA.mMaxState = androidx.lifecycle.u.b.values()[this.f8149k];
        fragmentA.mTargetWho = this.f8150l;
        fragmentA.mTargetRequestCode = this.f8151m;
        fragmentA.mUserVisibleHint = this.f8152n;
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f8139a);
        sb.append(" (");
        sb.append(this.f8140b);
        sb.append(")}:");
        if (this.f8141c) {
            sb.append(" fromLayout");
        }
        if (this.f8143e != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f8143e));
        }
        String str = this.f8144f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f8144f);
        }
        if (this.f8145g) {
            sb.append(" retainInstance");
        }
        if (this.f8146h) {
            sb.append(" removing");
        }
        if (this.f8147i) {
            sb.append(" detached");
        }
        if (this.f8148j) {
            sb.append(" hidden");
        }
        if (this.f8150l != null) {
            sb.append(" targetWho=");
            sb.append(this.f8150l);
            sb.append(" targetRequestCode=");
            sb.append(this.f8151m);
        }
        if (this.f8152n) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f8139a);
        parcel.writeString(this.f8140b);
        parcel.writeInt(this.f8141c ? 1 : 0);
        parcel.writeInt(this.f8142d);
        parcel.writeInt(this.f8143e);
        parcel.writeString(this.f8144f);
        parcel.writeInt(this.f8145g ? 1 : 0);
        parcel.writeInt(this.f8146h ? 1 : 0);
        parcel.writeInt(this.f8147i ? 1 : 0);
        parcel.writeInt(this.f8148j ? 1 : 0);
        parcel.writeInt(this.f8149k);
        parcel.writeString(this.f8150l);
        parcel.writeInt(this.f8151m);
        parcel.writeInt(this.f8152n ? 1 : 0);
    }

    FragmentState(Parcel parcel) {
        this.f8139a = parcel.readString();
        this.f8140b = parcel.readString();
        this.f8141c = parcel.readInt() != 0;
        this.f8142d = parcel.readInt();
        this.f8143e = parcel.readInt();
        this.f8144f = parcel.readString();
        this.f8145g = parcel.readInt() != 0;
        this.f8146h = parcel.readInt() != 0;
        this.f8147i = parcel.readInt() != 0;
        this.f8148j = parcel.readInt() != 0;
        this.f8149k = parcel.readInt();
        this.f8150l = parcel.readString();
        this.f8151m = parcel.readInt();
        this.f8152n = parcel.readInt() != 0;
    }
}
