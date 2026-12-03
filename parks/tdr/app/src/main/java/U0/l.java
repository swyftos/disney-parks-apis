package U0;

import N0.G;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkCryptoConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l implements Q0.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f4461d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f4462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final boolean f4464c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z4;
        if ("Amazon".equals(G.f3054c)) {
            String str = G.f3055d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        f4461d = z4;
    }

    public l(UUID uuid, byte[] bArr, boolean z4) {
        this.f4462a = uuid;
        this.f4463b = bArr;
        this.f4464c = z4;
    }
}
