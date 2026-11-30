package uc0;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_code_scanner.zzoz;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class a implements rc0.a {
    private final zzoz a;

    public a(zzoz zzozVar) {
        this.a = zzozVar;
    }

    @Override // rc0.a
    public final int a() {
        return this.a.zzb();
    }

    @Override // rc0.a
    public final String b() {
        return this.a.zzm();
    }

    @Override // rc0.a
    public final Rect getBoundingBox() {
        return null;
    }

    @Override // rc0.a
    public final Point[] getCornerPoints() {
        return null;
    }

    @Override // rc0.a
    public final int getFormat() {
        return this.a.zza();
    }
}
