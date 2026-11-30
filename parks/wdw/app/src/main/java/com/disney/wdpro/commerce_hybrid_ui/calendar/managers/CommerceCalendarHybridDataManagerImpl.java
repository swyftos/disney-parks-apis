package com.disney.wdpro.commerce_hybrid_ui.calendar.managers;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManagerImpl;", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "fetchJwtToken", "Lcom/disney/wdpro/commerce_hybrid_ui/calendar/managers/CommerceCalendarHybridDataManager$JwtTokenResponseEvent;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceCalendarHybridDataManagerImpl implements CommerceCalendarHybridDataManager {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Inject
    public CommerceCalendarHybridDataManagerImpl(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authenticationManager = authenticationManager;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.calendar.managers.CommerceCalendarHybridDataManager
    @NotNull
    public CommerceCalendarHybridDataManager.JwtTokenResponseEvent fetchJwtToken() {
        CommerceCalendarHybridDataManager.JwtTokenResponseEvent jwtTokenResponseEvent = new CommerceCalendarHybridDataManager.JwtTokenResponseEvent();
        try {
            String jwtToken = this.authenticationManager.getJwtToken("standard");
            jwtTokenResponseEvent.setResult(true);
            jwtTokenResponseEvent.jwtToken = jwtToken;
            return jwtTokenResponseEvent;
        } catch (Exception e) {
            e.printStackTrace();
            jwtTokenResponseEvent.setResult(false);
            jwtTokenResponseEvent.setException(e);
            return jwtTokenResponseEvent;
        }
    }
}
