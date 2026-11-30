package ak;

import android.app.Application;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nStaticCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticCollector.kt\ncom/contentsquare/android/internal/core/telemetry/collector/static/StaticCollector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
public final class h {

    @NotNull
    public final fj.e a;

    @Nullable
    public final zi.b b;

    @NotNull
    public final uh c;

    @NotNull
    public final Application d;

    @NotNull
    public final HashMap<String, Object> e;

    @NotNull
    public final cj.c f;

    public h(@NotNull fj.e eVar, @Nullable zi.b bVar, @NotNull uh uhVar, @NotNull Application application) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(uhVar, "dependenciesScanner");
        Intrinsics.checkNotNullParameter(application, "context");
        this.a = eVar;
        this.b = bVar;
        this.c = uhVar;
        this.d = application;
        this.e = new HashMap<>();
        this.f = new cj.c("StaticCollector");
    }
}
