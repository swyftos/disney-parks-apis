package cw;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<ModelMapper<os.a, List<bs.b>>> {
    private final e module;
    private final jm0.j<ModelMapper<os.a.a, bs.b>> rawThemeMapperProvider;

    private j(e eVar, jm0.j<ModelMapper<os.a.a, bs.b>> jVar) {
        this.module = eVar;
        this.rawThemeMapperProvider = jVar;
    }

    public static j a(e eVar, jm0.j<ModelMapper<os.a.a, bs.b>> jVar) {
        return new j(eVar, jVar);
    }

    public static ModelMapper<os.a, List<bs.b>> c(e eVar, ModelMapper<os.a.a, bs.b> modelMapper) {
        return (ModelMapper) jm0.i.e(eVar.e(modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<os.a, List<bs.b>> get() {
        return c(this.module, (ModelMapper) this.rawThemeMapperProvider.get());
    }
}
