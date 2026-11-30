package com.disney.wdpro.commerce_hybrid_ui.calendar.managers;

import com.disney.wdpro.httpclient.authentication.f;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManagerImpl;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager$JwtTokenResponseEvent;", "fetchJwtToken", "()Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager$JwtTokenResponseEvent;", "Lcom/disney/wdpro/httpclient/authentication/f;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceCalendarHybridDataManagerImpl implements CommerceCalendarHybridDataManager {

    @NotNull
    private final f authenticationManager;

    @Inject
    public CommerceCalendarHybridDataManagerImpl(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.authenticationManager = fVar;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManager
    @NotNull
    public CommerceCalendarHybridDataManager.JwtTokenResponseEvent fetchJwtToken() {
        CommerceCalendarHybridDataManager.JwtTokenResponseEvent jwtTokenResponseEvent = new CommerceCalendarHybridDataManager.JwtTokenResponseEvent();
        try {
            String strJ = this.authenticationManager.j("standard");
            jwtTokenResponseEvent.setResult(true);
            jwtTokenResponseEvent.jwtToken = strJ;
            return jwtTokenResponseEvent;
        } catch (Exception e) {
            e.printStackTrace();
            jwtTokenResponseEvent.setResult(false);
            jwtTokenResponseEvent.setException(e);
            return jwtTokenResponseEvent;
        }
    }
}
