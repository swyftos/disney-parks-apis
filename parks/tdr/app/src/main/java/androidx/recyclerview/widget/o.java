package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: LayoutState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f12493e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f12496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f12497i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f12489a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12494f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f12495g = 0;

    o() {
    }

    boolean a(RecyclerView.B b5) {
        int i5 = this.f12491c;
        return i5 >= 0 && i5 < b5.b();
    }

    View b(RecyclerView.w wVar) {
        View viewO = wVar.o(this.f12491c);
        this.f12491c += this.f12492d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f12490b + ", mCurrentPosition=" + this.f12491c + ", mItemDirection=" + this.f12492d + ", mLayoutDirection=" + this.f12493e + ", mStartLine=" + this.f12494f + ", mEndLine=" + this.f12495g + '}';
    }
}
