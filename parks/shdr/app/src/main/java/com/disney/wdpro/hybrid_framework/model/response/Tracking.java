package com.disney.wdpro.hybrid_framework.model.response;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/model/response/Tracking;", "", "<init>", "()V", "eventBean", "Lcom/disney/wdpro/hybrid_framework/model/response/EventBean;", "getEventBean", "()Lcom/disney/wdpro/hybrid_framework/model/response/EventBean;", "setEventBean", "(Lcom/disney/wdpro/hybrid_framework/model/response/EventBean;)V", "utmBean", "Lcom/disney/wdpro/hybrid_framework/model/response/UTMBean;", "getUtmBean", "()Lcom/disney/wdpro/hybrid_framework/model/response/UTMBean;", "setUtmBean", "(Lcom/disney/wdpro/hybrid_framework/model/response/UTMBean;)V", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Tracking {

    @SerializedName("event")
    private EventBean eventBean;

    @SerializedName("utm")
    private UTMBean utmBean;

    public final EventBean getEventBean() {
        return this.eventBean;
    }

    public final UTMBean getUtmBean() {
        return this.utmBean;
    }

    public final void setEventBean(EventBean eventBean) {
        this.eventBean = eventBean;
    }

    public final void setUtmBean(UTMBean uTMBean) {
        this.utmBean = uTMBean;
    }
}
