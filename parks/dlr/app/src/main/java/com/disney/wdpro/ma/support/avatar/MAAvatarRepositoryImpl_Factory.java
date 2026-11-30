package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Pair;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MAAvatarRepositoryImpl_Factory implements e<MAAvatarRepositoryImpl> {
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO>> mapperProvider;

    private MAAvatarRepositoryImpl_Factory(j<AvatarApiClient> jVar, j<ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO>> jVar2, j<o> jVar3) {
        this.avatarApiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static MAAvatarRepositoryImpl_Factory create(j<AvatarApiClient> jVar, j<ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO>> jVar2, j<o> jVar3) {
        return new MAAvatarRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MAAvatarRepositoryImpl newInstance(AvatarApiClient avatarApiClient, ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> modelMapper, o oVar) {
        return new MAAvatarRepositoryImpl(avatarApiClient, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAvatarRepositoryImpl m6get() {
        return newInstance((AvatarApiClient) this.avatarApiClientProvider.get(), (ModelMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}
