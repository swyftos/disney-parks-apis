package com.disney.wdpro.ma.detail.domain.repositories.di;

import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsContentRepositoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/di/ParkDetailsBindingsModule;", "", "<init>", "()V", "bindPassDetailsContentRepository", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepository;", "impl", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsContentRepositoryImpl;", "bindPassDetailsContentRepository$ma_detail_domain_release", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public abstract class ParkDetailsBindingsModule {
    @NotNull
    public abstract PassDetailsContentRepository bindPassDetailsContentRepository$ma_detail_domain_release(@NotNull PassDetailsContentRepositoryImpl impl);
}
