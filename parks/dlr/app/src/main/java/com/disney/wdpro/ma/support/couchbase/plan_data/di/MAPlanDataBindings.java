package com.disney.wdpro.ma.support.couchbase.plan_data.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContent;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataContentMapper;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataDAO;
import com.disney.wdpro.ma.support.couchbase.plan_data.MAPlanDataRepository;
import com.disney.wdpro.ma.support.couchbase.plan_data.model.MAPlanData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ!\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000eH!¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/di/MAPlanDataBindings;", "", "<init>", "()V", "providesMAPlanDataRepository", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataRepository;", "impl", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataDAO;", "providesMAPlanDataRepository$ma_couchbase_release", "provideMAPlanDataContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "planDataContentMapper", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContentMapper;", "provideMAPlanDataContentMapper$ma_couchbase_release", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAPlanDataBindings {
    @NotNull
    public abstract ModelMapper<MAPlanData, MAPlanDataContent> provideMAPlanDataContentMapper$ma_couchbase_release(@NotNull MAPlanDataContentMapper planDataContentMapper);

    @NotNull
    public abstract MAPlanDataRepository providesMAPlanDataRepository$ma_couchbase_release(@NotNull MAPlanDataDAO impl);
}
