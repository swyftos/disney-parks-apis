package yj;

import android.app.Application;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nStaticCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticCollector.kt\ncom/contentsquare/android/internal/core/telemetry/collector/static/StaticCollector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
public final class h {
    public final dj.e a;
    public final xi.b b;
    public final uh c;
    public final Application d;
    public final HashMap<String, Object> e;
    public final aj.c f;

    public h(dj.e eVar, xi.b bVar, uh uhVar, Application application) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(uhVar, "dependenciesScanner");
        Intrinsics.checkNotNullParameter(application, "context");
        this.a = eVar;
        this.b = bVar;
        this.c = uhVar;
        this.d = application;
        this.e = new HashMap<>();
        this.f = new aj.c("StaticCollector");
    }
}
