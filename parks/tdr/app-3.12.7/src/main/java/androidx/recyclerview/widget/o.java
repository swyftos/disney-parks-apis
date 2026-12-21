package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: LayoutState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f21842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f21843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f21844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f21845e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f21848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f21849i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f21841a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f21846f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f21847g = 0;

    o() {
    }

    boolean a(RecyclerView.B b10) {
        int i10 = this.f21843c;
        return i10 >= 0 && i10 < b10.b();
    }

    View b(RecyclerView.w wVar) {
        View viewO = wVar.o(this.f21843c);
        this.f21843c += this.f21844d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f21842b + ", mCurrentPosition=" + this.f21843c + ", mItemDirection=" + this.f21844d + ", mLayoutDirection=" + this.f21845e + ", mStartLine=" + this.f21846f + ", mEndLine=" + this.f21847g + '}';
    }
}
