package p189o5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: AdjustedCornerSize.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f49330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f49331b;

    public b(float f10, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f49330a;
            f10 += ((b) cVar).f49331b;
        }
        this.f49330a = cVar;
        this.f49331b = f10;
    }

    @Override // p189o5.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f49330a.a(rectF) + this.f49331b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f49330a.equals(bVar.f49330a) && this.f49331b == bVar.f49331b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49330a, Float.valueOf(this.f49331b)});
    }
}
