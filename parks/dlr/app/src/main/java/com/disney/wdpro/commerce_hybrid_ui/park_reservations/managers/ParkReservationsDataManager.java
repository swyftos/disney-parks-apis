package com.disney.wdpro.commerce_hybrid_ui.park_reservations.managers;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H'¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager;", "", "fetchJwtToken", "Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager$JwtTokenResponseEvent;", "JwtTokenResponseEvent", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ParkReservationsDataManager {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/park_reservations/managers/ParkReservationsDataManager$JwtTokenResponseEvent;", "Lcom/disney/wdpro/commons/t;", "Ljava/lang/Void;", "<init>", "()V", "", "jwtToken", "Ljava/lang/String;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JwtTokenResponseEvent extends t<Void> {

        @JvmField
        @Nullable
        public String jwtToken;
    }

    @UIEvent
    @Nullable
    JwtTokenResponseEvent fetchJwtToken();
}
