package T0;

import M0.G;
import java.util.UUID;

/* JADX INFO: compiled from: FrameworkCryptoConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l implements P0.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f11255d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f11256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f11257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final boolean f11258c;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z10;
        if ("Amazon".equals(G.f7401c)) {
            String str = G.f7402d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        f11255d = z10;
    }

    public l(UUID uuid, byte[] bArr, boolean z10) {
        this.f11256a = uuid;
        this.f11257b = bArr;
        this.f11258c = z10;
    }
}
