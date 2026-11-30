package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;", StringUtils.EMPTY, "b", "(Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/g;)Z", "hawkeye-headless-api_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(g gVar) {
        return gVar != null && gVar.getOperatingStatus() == ct.a.READY_FOR_OPERATION;
    }
}
