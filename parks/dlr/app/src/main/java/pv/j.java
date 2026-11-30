package pv;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<ModelMapper<as.a, List<nr.b>>> {
    private final e module;
    private final tk0.j<ModelMapper<as.a.a, nr.b>> rawThemeMapperProvider;

    private j(e eVar, tk0.j<ModelMapper<as.a.a, nr.b>> jVar) {
        this.module = eVar;
        this.rawThemeMapperProvider = jVar;
    }

    public static j a(e eVar, tk0.j<ModelMapper<as.a.a, nr.b>> jVar) {
        return new j(eVar, jVar);
    }

    public static ModelMapper<as.a, List<nr.b>> c(e eVar, ModelMapper<as.a.a, nr.b> modelMapper) {
        return (ModelMapper) tk0.i.e(eVar.e(modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<as.a, List<nr.b>> get() {
        return c(this.module, (ModelMapper) this.rawThemeMapperProvider.get());
    }
}
