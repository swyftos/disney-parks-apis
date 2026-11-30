package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class wm implements nl {

    @NotNull
    public final dj.d a;

    public wm(@NotNull dj.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = dVar;
    }

    @Override // ak.nl
    @NotNull
    public final int a() {
        dj.d dVar = this.a;
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        xl fVar = new f(dVar);
        im.a aVar = im.a;
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "other");
        if (!fVar.a()) {
            fVar = aVar;
        }
        return fVar.getType();
    }

    @Override // ak.nl
    public final boolean b() {
        dj.d dVar = this.a;
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        xl fVar = new f(dVar);
        xl xlVar = im.a;
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(xlVar, "other");
        if (!fVar.a()) {
            fVar = xlVar;
        }
        return !Intrinsics.areEqual(fVar, xlVar);
    }
}
