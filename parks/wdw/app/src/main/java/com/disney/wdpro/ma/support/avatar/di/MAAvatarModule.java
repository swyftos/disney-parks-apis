package com.disney.wdpro.ma.support.avatar.di;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepositoryImpl;
import com.disney.wdpro.ma.support.avatar.MAAvatarURLToMAAssetTransformer;
import com.disney.wdpro.ma.support.avatar.mapper.MAAvatarMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J*\u0010\b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/di/MAAvatarModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideMAAvatarDatabaseQuery", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "impl", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepositoryImpl;", "provideAvatarToMAAvatarMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lkotlin/Pair;", "Lcom/disney/wdpro/facility/model/Avatar;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "mapper", "Lcom/disney/wdpro/ma/support/avatar/mapper/MAAvatarMapper;", "ma-avatar_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAAvatarModule {
    @NotNull
    public final ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> provideAvatarToMAAvatarMapper(@NotNull MAAvatarMapper mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper;
    }

    @NotNull
    public final MAAvatarRepository provideMAAvatarDatabaseQuery(@NotNull MAAvatarRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
