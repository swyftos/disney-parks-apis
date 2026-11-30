package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.service.business.DestinationCode;
import in0.n;
import java.util.TimeZone;
import javax.inject.Inject;
import jp.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/ParkContextServiceImpl;", "Ljp/c;", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "isDLR", "()Z", "isWdw", "", "shortName", "()Ljava/lang/String;", "Lin0/n;", "timeZone", "()Lin0/n;", "Lcom/disney/wdpro/service/business/DestinationCode;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ParkContextServiceImpl implements c {
    public static final int $stable = 0;

    @NotNull
    private final DestinationCode destinationCode;

    @Inject
    public ParkContextServiceImpl(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.destinationCode = destinationCode;
    }

    public boolean isDLR() {
        return this.destinationCode == DestinationCode.DLR;
    }

    public boolean isWdw() {
        return this.destinationCode == DestinationCode.WDW;
    }

    @NotNull
    public String shortName() {
        return this.destinationCode.name();
    }

    @NotNull
    public n timeZone() {
        String id;
        if (isWdw()) {
            id = TimeZone.getTimeZone("America/New_York").getID();
        } else {
            id = isDLR() ? TimeZone.getTimeZone("America/Los_Angeles").getID() : n.Companion.a().b();
        }
        n.a aVar = n.Companion;
        Intrinsics.checkNotNull(id);
        return aVar.b(id);
    }
}
