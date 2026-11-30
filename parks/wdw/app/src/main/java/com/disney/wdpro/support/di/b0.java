package com.disney.wdpro.support.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: classes12.dex */
public final class b0 implements jm0.e<r1> {
    private final z module;
    private final jm0.j<PermissionsRepository> repositoryProvider;

    private b0(z zVar, jm0.j<PermissionsRepository> jVar) {
        this.module = zVar;
        this.repositoryProvider = jVar;
    }

    public static b0 a(z zVar, jm0.j<PermissionsRepository> jVar) {
        return new b0(zVar, jVar);
    }

    public static r1 c(z zVar, PermissionsRepository permissionsRepository) {
        return (r1) jm0.i.e(zVar.b(permissionsRepository));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (PermissionsRepository) this.repositoryProvider.get());
    }
}
