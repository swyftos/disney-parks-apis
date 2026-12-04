package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: compiled from: EmojiMetadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<C0.a> f9072d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f9074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f9075c = 0;

    g(m mVar, int i5) {
        this.f9074b = mVar;
        this.f9073a = i5;
    }

    private C0.a g() {
        ThreadLocal<C0.a> threadLocal = f9072d;
        C0.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new C0.a();
            threadLocal.set(aVar);
        }
        this.f9074b.d().j(aVar, this.f9073a);
        return aVar;
    }

    public void a(Canvas canvas, float f5, float f6, Paint paint) {
        Typeface typefaceG = this.f9074b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceG);
        canvas.drawText(this.f9074b.c(), this.f9073a * 2, 2, f5, f6, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i5) {
        return g().h(i5);
    }

    public int c() {
        return g().i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int d() {
        return this.f9075c;
    }

    public short e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public short i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void k(boolean z4) {
        this.f9075c = z4 ? 2 : 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int iC = c();
        for (int i5 = 0; i5 < iC; i5++) {
            sb.append(Integer.toHexString(b(i5)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
