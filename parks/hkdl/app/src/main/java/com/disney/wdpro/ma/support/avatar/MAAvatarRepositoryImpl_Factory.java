package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import dl0.e;
import dl0.j;
import kotlin.Pair;
import ov.a;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class MAAvatarRepositoryImpl_Factory implements e<MAAvatarRepositoryImpl> {
    private final j<a> avatarApiClientProvider;
    private final j<n> crashHelperProvider;
    private final j<ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO>> mapperProvider;

    private MAAvatarRepositoryImpl_Factory(j<a> jVar, j<ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO>> jVar2, j<n> jVar3) {
        this.avatarApiClientProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static MAAvatarRepositoryImpl_Factory create(j<a> jVar, j<ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO>> jVar2, j<n> jVar3) {
        return new MAAvatarRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MAAvatarRepositoryImpl newInstance(a aVar, ModelMapper<Pair<Avatar, MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> modelMapper, n nVar) {
        return new MAAvatarRepositoryImpl(aVar, modelMapper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAAvatarRepositoryImpl m3get() {
        return newInstance((a) this.avatarApiClientProvider.get(), (ModelMapper) this.mapperProvider.get(), (n) this.crashHelperProvider.get());
    }
}
