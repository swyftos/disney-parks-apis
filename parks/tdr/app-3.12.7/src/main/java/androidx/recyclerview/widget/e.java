package androidx.recyclerview.widget;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: BatchingListUpdateCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r f21644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f21645b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f21646c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f21647d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f21648e = null;

    public e(r rVar) {
        this.f21644a = rVar;
    }

    @Override // androidx.recyclerview.widget.r
    public void a(int i10, int i11) {
        int i12;
        if (this.f21645b == 1 && i10 >= (i12 = this.f21646c)) {
            int i13 = this.f21647d;
            if (i10 <= i12 + i13) {
                this.f21647d = i13 + i11;
                this.f21646c = Math.min(i10, i12);
                return;
            }
        }
        e();
        this.f21646c = i10;
        this.f21647d = i11;
        this.f21645b = 1;
    }

    @Override // androidx.recyclerview.widget.r
    public void b(int i10, int i11) {
        int i12;
        if (this.f21645b == 2 && (i12 = this.f21646c) >= i10 && i12 <= i10 + i11) {
            this.f21647d += i11;
            this.f21646c = i10;
        } else {
            e();
            this.f21646c = i10;
            this.f21647d = i11;
            this.f21645b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.r
    @SuppressLint({"UnknownNullness"})
    public void c(int i10, int i11, Object obj) {
        int i12;
        if (this.f21645b == 3) {
            int i13 = this.f21646c;
            int i14 = this.f21647d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f21648e == obj) {
                this.f21646c = Math.min(i10, i13);
                this.f21647d = Math.max(i14 + i13, i12) - this.f21646c;
                return;
            }
        }
        e();
        this.f21646c = i10;
        this.f21647d = i11;
        this.f21648e = obj;
        this.f21645b = 3;
    }

    @Override // androidx.recyclerview.widget.r
    public void d(int i10, int i11) {
        e();
        this.f21644a.d(i10, i11);
    }

    public void e() {
        int i10 = this.f21645b;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.f21644a.a(this.f21646c, this.f21647d);
        } else if (i10 == 2) {
            this.f21644a.b(this.f21646c, this.f21647d);
        } else if (i10 == 3) {
            this.f21644a.c(this.f21646c, this.f21647d, this.f21648e);
        }
        this.f21648e = null;
        this.f21645b = 0;
    }
}
