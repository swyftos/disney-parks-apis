package com.cyberfend.cyfsecurity;

import kq0.f0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
class e implements Runnable {
    final /* synthetic */ CircleProgressBar a;

    e(CircleProgressBar circleProgressBar) {
        this.a = circleProgressBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a.h < 9) {
                CircleProgressBar.c(this.a);
                CircleProgressBar.d(this.a);
                this.a.postInvalidate();
                this.a.i.postDelayed(this.a.j, 100L);
            }
        } catch (Exception e) {
            f0.b(e);
        }
    }
}
