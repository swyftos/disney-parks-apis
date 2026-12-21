package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FlexLine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f26231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f26232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f26233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f26234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f26235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f26236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f26237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f26238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f26239m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f26241o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f26242p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f26243q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f26244r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f26227a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f26228b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f26229c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f26230d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    List<Integer> f26240n = new ArrayList();

    c() {
    }

    public int a() {
        return this.f26233g;
    }

    public int b() {
        return this.f26234h;
    }

    public int c() {
        return this.f26234h - this.f26235i;
    }

    void d(View view, int i10, int i11, int i12, int i13) {
        b bVar = (b) view.getLayoutParams();
        this.f26227a = Math.min(this.f26227a, (view.getLeft() - bVar.K()) - i10);
        this.f26228b = Math.min(this.f26228b, (view.getTop() - bVar.s()) - i11);
        this.f26229c = Math.max(this.f26229c, view.getRight() + bVar.Q() + i12);
        this.f26230d = Math.max(this.f26230d, view.getBottom() + bVar.J() + i13);
    }
}
