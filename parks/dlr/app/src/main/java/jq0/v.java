package jq0;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/inmobile/FlavorHelper;", "", "<init>", "()V", "", "Lcom/inmobile/sse/datacollection/snapshots/Snapshots;", "snapshots", "handleDisclosures$sse_stNormalRelease", "(Ljava/util/List;)Ljava/util/List;", "handleDisclosures", "Lcom/inmobile/sse/core/MMECore;", "core", "", "onInit", "(Lcom/inmobile/sse/core/MMECore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "inAuthenticateLogs", "Ljava/util/List;", "getInAuthenticateLogs", "()Ljava/util/List;", "", "uploadPackageInfo", "Z", "getUploadPackageInfo", "()Z", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class v {

    @NotNull
    public static final v a = new v();

    @NotNull
    private static final List<String> b;
    private static final boolean c = false;
    public static int d = 1;
    public static int e = 2;
    public static int f = 21;
    public static int g;

    static {
        int i = f;
        int iE = i * (e() + i);
        int i2 = e;
        if (iE % i2 != 0) {
            f = 31;
            if (((d + 31) * 31) % i2 != g) {
                f = 55;
                g = f();
            }
            g = 69;
        }
        b = CollectionsKt.listOf(new String[]{"root_check_logs", "malware_info_logs", "device_info_logs"});
    }

    private v() {
    }

    public static int e() {
        return 1;
    }

    public static int f() {
        return 46;
    }

    public static int g() {
        return 0;
    }

    @Nullable
    public final Object a(@NotNull rrdmyaixwdidvtq.n0 n0Var, @NotNull Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    public final boolean b() {
        int iE = (f + e()) * f;
        int i = e;
        if (iE % i != g) {
            f = 78;
            if ((78 * (d + 78)) % i != 0) {
                f = f();
                g = f();
            }
            g = 27;
        }
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<rrdmyaixwdidvtq.h> c(@NotNull List<? extends rrdmyaixwdidvtq.h> list) {
        Intrinsics.checkNotNullParameter(list, "snapshots");
        int i = f;
        if ((i * (d + i)) % e != 0) {
            f = f();
            g = 50;
        }
        return list;
    }

    @NotNull
    public final List<String> d() {
        int i = f;
        if (((d + i) * i) % e != g()) {
            f = f();
            d = 73;
        }
        return b;
    }
}
