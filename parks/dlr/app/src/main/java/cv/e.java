package cv;

import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: classes31.dex */
public final class e implements tk0.e<ModelMapper<MAAvatarDTO, HawkeyeAvatar>> {
    private final j<com.disney.wdpro.hawkeye.domain.guest.mapper.g> mapperProvider;
    private final a module;

    private e(a aVar, j<com.disney.wdpro.hawkeye.domain.guest.mapper.g> jVar) {
        this.module = aVar;
        this.mapperProvider = jVar;
    }

    public static e a(a aVar, j<com.disney.wdpro.hawkeye.domain.guest.mapper.g> jVar) {
        return new e(aVar, jVar);
    }

    public static ModelMapper<MAAvatarDTO, HawkeyeAvatar> c(a aVar, com.disney.wdpro.hawkeye.domain.guest.mapper.g gVar) {
        return (ModelMapper) i.e(aVar.d(gVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<MAAvatarDTO, HawkeyeAvatar> get() {
        return c(this.module, (com.disney.wdpro.hawkeye.domain.guest.mapper.g) this.mapperProvider.get());
    }
}
