package com.assaabloy.mobilekeys.api.ble.b;

import com.assaabloy.mobilekeys.api.ble.Reader;
import com.assaabloy.mobilekeys.api.ble.SignalFilterCreator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class v extends com.assaabloy.mobilekeys.api.ble.b.c.d.h<Reader> {

    @NotNull
    private final SignalFilterCreator d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.d dVar, @NotNull com.assaabloy.mobilekeys.api.internal.e.h hVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b.b bVar, @NotNull com.assaabloy.mobilekeys.api.ble.b.c.d.b.d dVar2, @NotNull SignalFilterCreator signalFilterCreator) {
        super(dVar, hVar, bVar, dVar2);
        Intrinsics.checkNotNullParameter(dVar, "");
        Intrinsics.checkNotNullParameter(hVar, "");
        Intrinsics.checkNotNullParameter(bVar, "");
        Intrinsics.checkNotNullParameter(dVar2, "");
        Intrinsics.checkNotNullParameter(signalFilterCreator, "");
        this.d = signalFilterCreator;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.h
    public final /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.c.d.b d(String str, com.assaabloy.mobilekeys.api.ble.b.c.d.a.e eVar) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(eVar, "");
        return new t(str, eVar.d, eVar, this.d.createFilter(str));
    }

    @Override // com.assaabloy.mobilekeys.api.ble.b.c.d.h
    public final /* synthetic */ com.assaabloy.mobilekeys.api.ble.b.c.d.b e(com.assaabloy.mobilekeys.api.ble.b.c.d.b bVar) {
        Reader reader = (Reader) bVar;
        Intrinsics.checkNotNullParameter(reader, "");
        o oVarB = ((t) reader).b();
        Intrinsics.checkNotNullExpressionValue(oVarB, "");
        return oVarB;
    }
}
