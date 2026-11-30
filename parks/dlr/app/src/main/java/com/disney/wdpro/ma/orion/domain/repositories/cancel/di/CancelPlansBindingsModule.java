package com.disney.wdpro.ma.orion.domain.repositories.cancel.di;

import com.disney.wdpro.ma.orion.domain.repositories.cancel.CancelPlansRepository;
import com.disney.wdpro.ma.orion.domain.repositories.cancel.CancelPlansRepositoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/cancel/di/CancelPlansBindingsModule;", "", "<init>", "()V", "bindCancelPlansRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/cancel/CancelPlansRepository;", "impl", "Lcom/disney/wdpro/ma/orion/domain/repositories/cancel/CancelPlansRepositoryImpl;", "bindCancelPlansRepository$orion_domain_release", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CancelPlansBindingsModule {
    @NotNull
    public abstract CancelPlansRepository bindCancelPlansRepository$orion_domain_release(@NotNull CancelPlansRepositoryImpl impl);
}
