package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class bf implements nl {

    @NotNull
    public final dj.d a;

    @NotNull
    public final fj.e b;

    public bf(@NotNull dj.d dVar, @NotNull fj.e eVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = dVar;
        this.b = eVar;
    }

    @Override // ak.nl
    @NotNull
    public final int a() {
        return c().getType();
    }

    @Override // ak.nl
    public final boolean b() {
        return !Intrinsics.areEqual(c(), im.a);
    }

    public final xl c() {
        dj.d dVar = this.a;
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        xl tmVar = new tm(dVar);
        dj.d dVar2 = this.a;
        fj.e eVar = this.b;
        Intrinsics.checkNotNullParameter(dVar2, "preferencesStore");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        fn fnVar = new fn(dVar2, eVar);
        Intrinsics.checkNotNullParameter(tmVar, "<this>");
        Intrinsics.checkNotNullParameter(fnVar, "other");
        if (!tmVar.a()) {
            tmVar = fnVar.a() ? fnVar : im.a;
        }
        dj.d dVar3 = this.a;
        Intrinsics.checkNotNullParameter(dVar3, "preferencesStore");
        o oVar = new o(dVar3);
        Intrinsics.checkNotNullParameter(tmVar, "<this>");
        Intrinsics.checkNotNullParameter(oVar, "other");
        if (!tmVar.a()) {
            tmVar = oVar.a() ? oVar : im.a;
        }
        dj.d dVar4 = this.a;
        Intrinsics.checkNotNullParameter(dVar4, "preferencesStore");
        f fVar = new f(dVar4);
        Intrinsics.checkNotNullParameter(tmVar, "<this>");
        Intrinsics.checkNotNullParameter(fVar, "other");
        return (tmVar.a() && fVar.a()) ? tmVar : im.a;
    }
}
