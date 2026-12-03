package androidx.recyclerview.widget;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: BatchingListUpdateCallback.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r f12292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12293b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12294c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12295d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f12296e = null;

    public e(r rVar) {
        this.f12292a = rVar;
    }

    @Override // androidx.recyclerview.widget.r
    public void a(int i5, int i6) {
        int i7;
        if (this.f12293b == 1 && i5 >= (i7 = this.f12294c)) {
            int i8 = this.f12295d;
            if (i5 <= i7 + i8) {
                this.f12295d = i8 + i6;
                this.f12294c = Math.min(i5, i7);
                return;
            }
        }
        e();
        this.f12294c = i5;
        this.f12295d = i6;
        this.f12293b = 1;
    }

    @Override // androidx.recyclerview.widget.r
    public void b(int i5, int i6) {
        int i7;
        if (this.f12293b == 2 && (i7 = this.f12294c) >= i5 && i7 <= i5 + i6) {
            this.f12295d += i6;
            this.f12294c = i5;
        } else {
            e();
            this.f12294c = i5;
            this.f12295d = i6;
            this.f12293b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.r
    @SuppressLint({"UnknownNullness"})
    public void c(int i5, int i6, Object obj) {
        int i7;
        if (this.f12293b == 3) {
            int i8 = this.f12294c;
            int i9 = this.f12295d;
            if (i5 <= i8 + i9 && (i7 = i5 + i6) >= i8 && this.f12296e == obj) {
                this.f12294c = Math.min(i5, i8);
                this.f12295d = Math.max(i9 + i8, i7) - this.f12294c;
                return;
            }
        }
        e();
        this.f12294c = i5;
        this.f12295d = i6;
        this.f12296e = obj;
        this.f12293b = 3;
    }

    @Override // androidx.recyclerview.widget.r
    public void d(int i5, int i6) {
        e();
        this.f12292a.d(i5, i6);
    }

    public void e() {
        int i5 = this.f12293b;
        if (i5 == 0) {
            return;
        }
        if (i5 == 1) {
            this.f12292a.a(this.f12294c, this.f12295d);
        } else if (i5 == 2) {
            this.f12292a.b(this.f12294c, this.f12295d);
        } else if (i5 == 3) {
            this.f12292a.c(this.f12294c, this.f12295d, this.f12296e);
        }
        this.f12296e = null;
        this.f12293b = 0;
    }
}
