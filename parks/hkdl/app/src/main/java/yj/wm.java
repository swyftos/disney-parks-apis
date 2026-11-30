package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class wm implements nl {
    public final bj.d a;

    public wm(bj.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = dVar;
    }

    @Override // yj.nl
    public final int a() {
        bj.d dVar = this.a;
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

    @Override // yj.nl
    public final boolean b() {
        bj.d dVar = this.a;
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
