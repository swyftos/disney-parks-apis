package y20;

import com.disney.wdpro.commons.config.api.RemoteConfigProvider;
import com.disney.wdpro.commons.config.model.RemoteConfig;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.v0;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class m implements RemoteConfigProvider {
    private bp.a appVersionUtils;
    private final String docId;
    private js.j experienceRepository;
    private final ep.w finderDb;
    private final ObjectMapper mapper;
    private final u secretConfig;
    private Boolean useCouchbaseConfigCache;

    public m(ep.w wVar, u uVar, bp.a aVar, js.j jVar) {
        this.finderDb = wVar;
        this.secretConfig = uVar;
        this.docId = wVar.getDocumentMetaId("feature-flags", wVar.F(ep.i.a.CONFIGURATIONS));
        ObjectMapper objectMapper = new ObjectMapper();
        this.mapper = objectMapper;
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        this.appVersionUtils = aVar;
        this.experienceRepository = jVar;
    }

    private RemoteConfig d(Map<String, Object> map, Exception exc) {
        String localizedMessage = exc.getLocalizedMessage();
        Objects.requireNonNull(localizedMessage);
        String[] strArrSplit = localizedMessage.split("Values");
        if (strArrSplit.length > 1) {
            map.remove(strArrSplit[1].replace("[\"", "").replace("\"])", ""));
            try {
                RemoteConfig.Values values = (RemoteConfig.Values) this.mapper.convertValue(map, RemoteConfig.Values.class);
                RemoteConfig remoteConfig = new RemoteConfig();
                remoteConfig.setValues(values);
                return remoteConfig;
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> e(Map<?, ?> map) {
        HashMap mapN = v0.n();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Map) {
                Map map2 = (Map) value;
                Object obj = map2.get("android");
                if (obj == null) {
                    obj = map2.get("default");
                }
                if (obj != null) {
                    mapN.put((String) entry.getKey(), obj);
                }
            }
        }
        return mapN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RemoteConfig f(Map map) {
        try {
            RemoteConfig.Values values = (RemoteConfig.Values) this.mapper.convertValue(map, RemoteConfig.Values.class);
            RemoteConfig remoteConfig = new RemoteConfig();
            remoteConfig.setValues(values);
            return remoteConfig;
        } catch (Exception e) {
            return d(map, e);
        }
    }

    public RemoteConfig getRemoteConfig() {
        final Class<Map> cls = Map.class;
        return (RemoteConfig) Optional.ofNullable(this.finderDb.b(this.docId)).map(new Function() { // from class: y20.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Map) obj).get("flags");
            }
        }).filter(new Predicate() { // from class: y20.i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance(obj);
            }
        }).map(new Function() { // from class: y20.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Map) cls.cast(obj);
            }
        }).map(new Function() { // from class: y20.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.e((Map) obj);
            }
        }).map(new Function() { // from class: y20.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.f((Map) obj);
            }
        }).orElse(null);
    }

    public boolean useCouchbaseConfig() {
        dp.g gVarD;
        ExperienceInfo.Config configSection;
        ExperienceInfo.General generalSection;
        if (this.useCouchbaseConfigCache == null) {
            js.j jVar = this.experienceRepository;
            this.useCouchbaseConfigCache = Boolean.valueOf(this.secretConfig.getVendoFromCouchbase() || this.appVersionUtils.b((jVar == null || (gVarD = jVar.d()) == null || gVarD.isEmpty() || (configSection = ((ExperienceInfo) gVarD.get(0)).getConfigSection()) == null || (generalSection = configSection.getGeneralSection()) == null) ? null : generalSection.minAppVersionForRemoteConfigFromCB(), false));
        }
        return this.useCouchbaseConfigCache.booleanValue();
    }
}
