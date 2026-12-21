package p182nb;

import Ua.s;
import p144kotlin.Metadata;
import p337za.r;

/* JADX INFO: renamed from: nb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayPools.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"", "a", "I", "MAX_CHARS_IN_POOL", "kotlinx-serialization-json"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C4718d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f49147a;

    static {
        Object objB;
        try {
            r.Companion companion = r.INSTANCE;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objB = r.b(property != null ? s.p(property) : null);
        } catch (Throwable th) {
            r.Companion companion2 = r.INSTANCE;
            objB = r.b(p337za.s.a(th));
        }
        Integer num = (Integer) (r.g(objB) ? null : objB);
        f49147a = num != null ? num.intValue() : 2097152;
    }
}
