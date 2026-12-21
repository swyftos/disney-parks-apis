package p264u2;

import android.graphics.PointF;
import com.airbnb.lottie.a;
import p199p2.c;
import p199p2.o;
import p251t2.b;
import p251t2.m;

/* JADX INFO: compiled from: RectangleShape.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m<PointF, PointF> f54912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m<PointF, PointF> f54913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f54914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f54915e;

    public j(String str, m<PointF, PointF> mVar, m<PointF, PointF> mVar2, b bVar, boolean z10) {
        this.f54911a = str;
        this.f54912b = mVar;
        this.f54913c = mVar2;
        this.f54914d = bVar;
        this.f54915e = z10;
    }

    @Override // p264u2.b
    public c a(a aVar, p277v2.a aVar2) {
        return new o(aVar, aVar2, this);
    }

    public b b() {
        return this.f54914d;
    }

    public String c() {
        return this.f54911a;
    }

    public m<PointF, PointF> d() {
        return this.f54912b;
    }

    public m<PointF, PointF> e() {
        return this.f54913c;
    }

    public boolean f() {
        return this.f54915e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f54912b + ", size=" + this.f54913c + '}';
    }
}
