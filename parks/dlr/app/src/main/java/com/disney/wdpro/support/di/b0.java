package com.disney.wdpro.support.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class b0 implements tk0.e<r1> {
    private final z module;
    private final tk0.j<PermissionsRepository> repositoryProvider;

    private b0(z zVar, tk0.j<PermissionsRepository> jVar) {
        this.module = zVar;
        this.repositoryProvider = jVar;
    }

    public static b0 a(z zVar, tk0.j<PermissionsRepository> jVar) {
        return new b0(zVar, jVar);
    }

    public static r1 c(z zVar, PermissionsRepository permissionsRepository) {
        return (r1) tk0.i.e(zVar.b(permissionsRepository));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (PermissionsRepository) this.repositoryProvider.get());
    }
}
