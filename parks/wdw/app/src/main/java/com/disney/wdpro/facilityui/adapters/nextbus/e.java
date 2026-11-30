package com.disney.wdpro.facilityui.adapters.nextbus;

import android.content.Context;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import gp.a0;
import gp.z;
import java.util.List;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<d> {
    private final j<z> configProvider;
    private final j<Context> contextProvider;
    private final j<l> glueTextUtilProvider;
    private final j<List<a0>> parkHourEntriesProvider;
    private final j<x> timeProvider;

    private e(j<Context> jVar, j<x> jVar2, j<List<a0>> jVar3, j<z> jVar4, j<l> jVar5) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.parkHourEntriesProvider = jVar3;
        this.configProvider = jVar4;
        this.glueTextUtilProvider = jVar5;
    }

    public static e a(j<Context> jVar, j<x> jVar2, j<List<a0>> jVar3, j<z> jVar4, j<l> jVar5) {
        return new e(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static d c(Context context, x xVar, List<a0> list, z zVar) {
        return new d(context, xVar, list, zVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        d dVarC = c((Context) this.contextProvider.get(), (x) this.timeProvider.get(), (List) this.parkHourEntriesProvider.get(), (z) this.configProvider.get());
        f.a(dVarC, (l) this.glueTextUtilProvider.get());
        return dVarC;
    }
}
