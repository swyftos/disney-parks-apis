package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;

/* JADX INFO: loaded from: classes33.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<ModelMapper<MAAvatarDTO, HawkeyeAvatar>> avatarMapperProvider;

    private d(jm0.j<ModelMapper<MAAvatarDTO, HawkeyeAvatar>> jVar) {
        this.avatarMapperProvider = jVar;
    }

    public static d a(jm0.j<ModelMapper<MAAvatarDTO, HawkeyeAvatar>> jVar) {
        return new d(jVar);
    }

    public static c c(ModelMapper<MAAvatarDTO, HawkeyeAvatar> modelMapper) {
        return new c(modelMapper);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((ModelMapper) this.avatarMapperProvider.get());
    }
}
