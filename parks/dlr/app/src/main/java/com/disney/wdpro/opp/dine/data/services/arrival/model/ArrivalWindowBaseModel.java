package com.disney.wdpro.opp.dine.data.services.arrival.model;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u0004\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowBaseModel;", "Ljava/io/Serializable;", "<init>", "()V", "links", "", "", "", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowLink;", "getLinks", "()Ljava/util/List;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ArrivalWindowBaseModel implements Serializable {
    private static final long serialVersionUID = 1;

    @Nullable
    private final List<Map<String, ArrivalWindowLink>> links;
    public static final int $stable = 8;

    @Nullable
    public final List<Map<String, ArrivalWindowLink>> getLinks() {
        return this.links;
    }
}
