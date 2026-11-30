package yj;

import android.os.Process;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nCpuCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CpuCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/CpuCollector\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,127:1\n37#2,2:128\n*S KotlinDebug\n*F\n+ 1 CpuCollector.kt\ncom/contentsquare/android/internal/core/telemetry/performance/CpuCollector\n*L\n118#1:128,2\n*E\n"})
public final class i4 implements wj<Float> {
    public static final String g = "/proc/" + Process.myPid() + "/stat";
    public final String a;
    public float b;
    public float c;
    public final Lazy d;
    public final Lazy e;
    public final ln0.i<Float> f;

    public i4() {
        String str = g;
        Intrinsics.checkNotNullParameter(str, "statFilePath");
        this.a = str;
        this.b = -1.0f;
        this.c = -1.0f;
        this.d = LazyKt.lazy(y3.a);
        this.e = LazyKt.lazy(w2.a);
        this.f = ln0.k.J(new n3(this, null));
    }

    @Override // yj.wj
    public final ln0.i<Float> a() {
        return this.f;
    }

    @Override // yj.wj
    public final String getName() {
        return "cpu";
    }
}
