package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<i5.a> f8007d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f8009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f8010c = 0;

    o(m mVar, int i6) {
        this.f8009b = mVar;
        this.f8008a = i6;
    }

    private i5.a g() {
        ThreadLocal<i5.a> threadLocal = f8007d;
        i5.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new i5.a();
            threadLocal.set(aVar);
        }
        this.f8009b.d().j(aVar, this.f8008a);
        return aVar;
    }

    public void a(Canvas canvas, float f6, float f7, Paint paint) {
        Typeface typefaceG = this.f8009b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceG);
        canvas.drawText(this.f8009b.c(), this.f8008a * 2, 2, f6, f7, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i6) {
        return g().h(i6);
    }

    public int c() {
        return g().i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int d() {
        return this.f8010c & 3;
    }

    public int e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public int i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    public boolean k() {
        return (this.f8010c & 4) > 0;
    }

    public void l(boolean z6) {
        int iD = d();
        if (z6) {
            this.f8010c = iD | 4;
        } else {
            this.f8010c = iD;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void m(boolean z6) {
        int i6 = this.f8010c & 4;
        this.f8010c = z6 ? i6 | 2 : i6 | 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int iC = c();
        for (int i6 = 0; i6 < iC; i6++) {
            sb.append(Integer.toHexString(b(i6)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
