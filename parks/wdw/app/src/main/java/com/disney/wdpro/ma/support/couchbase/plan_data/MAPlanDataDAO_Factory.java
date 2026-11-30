package com.disney.wdpro.ma.support.couchbase.plan_data;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.m;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.plan_data.model.MAPlanData;
import com.google.gson.Gson;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes17.dex */
public final class MAPlanDataDAO_Factory implements e<MAPlanDataDAO> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<m> dbManagerProvider;
    private final j<Gson> gsonProvider;
    private final j<ModelMapper<MAPlanData, MAPlanDataContent>> mapperProvider;
    private final j<MAParkAppConfiguration> parkAppConfigurationProvider;

    private MAPlanDataDAO_Factory(j<Gson> jVar, j<MAParkAppConfiguration> jVar2, j<ModelMapper<MAPlanData, MAPlanDataContent>> jVar3, j<m> jVar4, j<AuthenticationManager> jVar5, j<o> jVar6) {
        this.gsonProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
        this.mapperProvider = jVar3;
        this.dbManagerProvider = jVar4;
        this.authenticationManagerProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static MAPlanDataDAO_Factory create(j<Gson> jVar, j<MAParkAppConfiguration> jVar2, j<ModelMapper<MAPlanData, MAPlanDataContent>> jVar3, j<m> jVar4, j<AuthenticationManager> jVar5, j<o> jVar6) {
        return new MAPlanDataDAO_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MAPlanDataDAO newInstance(Gson gson, MAParkAppConfiguration mAParkAppConfiguration, ModelMapper<MAPlanData, MAPlanDataContent> modelMapper, m mVar, AuthenticationManager authenticationManager, o oVar) {
        return new MAPlanDataDAO(gson, mAParkAppConfiguration, modelMapper, mVar, authenticationManager, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAPlanDataDAO m1get() {
        return newInstance((Gson) this.gsonProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (ModelMapper) this.mapperProvider.get(), (m) this.dbManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (o) this.crashHelperProvider.get());
    }
}
