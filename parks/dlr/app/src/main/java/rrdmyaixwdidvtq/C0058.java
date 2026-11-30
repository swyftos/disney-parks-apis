package rrdmyaixwdidvtq;

import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import jq0.p1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλππππ, reason: contains not printable characters */
/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/core/api/EntitlementsService;", "", "storage", "Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "serializer", "Lcom/inmobile/sse/serialization/JsonSerializationService;", "(Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;Lcom/inmobile/sse/serialization/JsonSerializationService;)V", "getSerializer", "()Lcom/inmobile/sse/serialization/JsonSerializationService;", "getStorage", "()Lcom/inmobile/sse/core/storage/SecurePreferencesImpl;", "hasEntitlement", "", "entitlement", "Lcom/inmobile/sse/core/api/Entitlements;", "defaultToTrue", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0058 {
    public static int c = 91;
    public static int d = 1;
    public static int e = 2;
    public static int f;

    @NotNull
    private final jq0.h0 a;

    @NotNull
    private final p1 b;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πλλππππ$πππλπππ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/inmobile/sse/core/api/EntitlementsService$hasEntitlement$typeToken$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0059 extends TypeToken<List<? extends String>> {
    }

    public C0058(@NotNull jq0.h0 h0Var, @NotNull p1 p1Var) {
        Intrinsics.checkNotNullParameter(h0Var, "storage");
        Intrinsics.checkNotNullParameter(p1Var, "serializer");
        this.a = h0Var;
        this.b = p1Var;
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 2;
    }

    public static int c() {
        return 79;
    }

    public static /* synthetic */ boolean e(C0058 c0058, jq0.k0 k0Var, boolean z, int i, Object obj) {
        if (((c() + d) * c()) % e != f) {
            if (((c + a()) * c) % e != f) {
                c = 66;
                f = c();
            }
            c = c();
            f = 52;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        int i2 = c;
        if (((d + i2) * i2) % e != f) {
            c = 3;
            f = c();
        }
        return c0058.d(k0Var, z);
    }

    public final boolean d(@NotNull jq0.k0 k0Var, boolean z) {
        List list;
        Intrinsics.checkNotNullParameter(k0Var, "entitlement");
        String strH = jq0.h0.h(this.a, jq0.d0.f8041C041C041C, "entitlements", null, 4, null);
        if (strH == null) {
            return z;
        }
        Type type = new C0059().getType();
        p1 p1Var = this.b;
        Intrinsics.checkNotNullExpressionValue(type, "typeToken");
        int i = c;
        if ((i * (d + i)) % b() != 0) {
            int i2 = c;
            if (((d + i2) * i2) % e != f) {
                c = 22;
                f = c();
            }
            c = c();
            f = c();
        }
        List list2 = (List) p1Var.f(strH, type);
        if (z && ((list = list2) == null || list.isEmpty())) {
            return true;
        }
        boolean zContains = list2.contains(k0Var.m1318046B046B046B());
        int i3 = c;
        if ((i3 * (d + i3)) % e != 0) {
            c = 24;
            f = c();
        }
        return zContains;
    }
}
