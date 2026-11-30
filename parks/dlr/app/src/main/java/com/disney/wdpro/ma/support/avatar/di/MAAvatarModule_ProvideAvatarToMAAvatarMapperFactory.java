package com.disney.wdpro.ma.support.avatar.di;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.avatar.MAAvatarURLToMAAssetTransformer;
import com.disney.wdpro.ma.support.avatar.mapper.MAAvatarMapper;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Pair;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MAAvatarModule_ProvideAvatarToMAAvatarMapperFactory implements e<ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO>> {
    private final j<MAAvatarMapper> mapperProvider;
    private final MAAvatarModule module;

    private MAAvatarModule_ProvideAvatarToMAAvatarMapperFactory(MAAvatarModule mAAvatarModule, j<MAAvatarMapper> jVar) {
        this.module = mAAvatarModule;
        this.mapperProvider = jVar;
    }

    public static MAAvatarModule_ProvideAvatarToMAAvatarMapperFactory create(MAAvatarModule mAAvatarModule, j<MAAvatarMapper> jVar) {
        return new MAAvatarModule_ProvideAvatarToMAAvatarMapperFactory(mAAvatarModule, jVar);
    }

    public static ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> provideAvatarToMAAvatarMapper(MAAvatarModule mAAvatarModule, MAAvatarMapper mAAvatarMapper) {
        return (ModelMapper) i.e(mAAvatarModule.provideAvatarToMAAvatarMapper(mAAvatarMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> m7get() {
        return provideAvatarToMAAvatarMapper(this.module, (MAAvatarMapper) this.mapperProvider.get());
    }
}
