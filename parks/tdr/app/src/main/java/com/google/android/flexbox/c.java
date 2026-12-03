package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FlexLine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f16753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f16754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f16755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f16756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f16757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f16758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f16759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f16760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f16761m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f16763o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f16764p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f16765q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f16766r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f16749a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f16750b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f16751c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f16752d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    List<Integer> f16762n = new ArrayList();

    c() {
    }

    public int a() {
        return this.f16755g;
    }

    public int b() {
        return this.f16756h;
    }

    public int c() {
        return this.f16756h - this.f16757i;
    }

    void d(View view, int i5, int i6, int i7, int i8) {
        b bVar = (b) view.getLayoutParams();
        this.f16749a = Math.min(this.f16749a, (view.getLeft() - bVar.K()) - i5);
        this.f16750b = Math.min(this.f16750b, (view.getTop() - bVar.t()) - i6);
        this.f16751c = Math.max(this.f16751c, view.getRight() + bVar.P() + i7);
        this.f16752d = Math.max(this.f16752d, view.getBottom() + bVar.J() + i8);
    }
}
