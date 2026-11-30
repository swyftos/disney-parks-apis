package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<String> f8131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f8132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    BackStackRecordState[] f8133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f8135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<String> f8136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<BackStackState> f8137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ArrayList<FragmentManager.LaunchedFragmentInfo> f8138h;

    class a implements Parcelable.Creator<FragmentManagerState> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState createFromParcel(Parcel parcel) {
            return new FragmentManagerState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentManagerState[] newArray(int i6) {
            return new FragmentManagerState[i6];
        }
    }

    public FragmentManagerState() {
        this.f8135e = null;
        this.f8136f = new ArrayList<>();
        this.f8137g = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f8131a);
        parcel.writeStringList(this.f8132b);
        parcel.writeTypedArray(this.f8133c, i6);
        parcel.writeInt(this.f8134d);
        parcel.writeString(this.f8135e);
        parcel.writeStringList(this.f8136f);
        parcel.writeTypedList(this.f8137g);
        parcel.writeTypedList(this.f8138h);
    }

    public FragmentManagerState(Parcel parcel) {
        this.f8135e = null;
        this.f8136f = new ArrayList<>();
        this.f8137g = new ArrayList<>();
        this.f8131a = parcel.createStringArrayList();
        this.f8132b = parcel.createStringArrayList();
        this.f8133c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        this.f8134d = parcel.readInt();
        this.f8135e = parcel.readString();
        this.f8136f = parcel.createStringArrayList();
        this.f8137g = parcel.createTypedArrayList(BackStackState.CREATOR);
        this.f8138h = parcel.createTypedArrayList(FragmentManager.LaunchedFragmentInfo.CREATOR);
    }
}
