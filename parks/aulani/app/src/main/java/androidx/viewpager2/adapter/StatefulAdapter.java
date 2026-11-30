package androidx.viewpager2.adapter;

import android.os.Parcelable;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface StatefulAdapter {
    void restoreState(Parcelable parcelable);

    Parcelable saveState();
}
