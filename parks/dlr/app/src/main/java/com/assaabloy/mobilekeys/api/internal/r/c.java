package com.assaabloy.mobilekeys.api.internal.r;

import com.assaabloy.mobilekeys.api.ApiConfiguration;
import com.assaabloy.mobilekeys.api.EndpointInfo;
import com.assaabloy.mobilekeys.api.Region;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c {
    final Region a;
    public final com.assaabloy.mobilekeys.api.internal.b.a b;
    final com.assaabloy.mobilekeys.api.internal.l.e.a c;
    public final EndpointInfo d;
    public final ApiConfiguration e;

    public c(EndpointInfo endpointInfo, com.assaabloy.mobilekeys.api.internal.b.a aVar, ApiConfiguration apiConfiguration, com.assaabloy.mobilekeys.api.internal.l.e.a aVar2) {
        this(endpointInfo, aVar, apiConfiguration, aVar2, null);
    }

    public c(EndpointInfo endpointInfo, com.assaabloy.mobilekeys.api.internal.b.a aVar, ApiConfiguration apiConfiguration, com.assaabloy.mobilekeys.api.internal.l.e.a aVar2, Region region) {
        this.d = endpointInfo;
        this.b = aVar;
        this.e = apiConfiguration;
        this.c = aVar2;
        this.a = region;
    }
}
