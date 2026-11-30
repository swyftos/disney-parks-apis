package com.disney.wdpro.photopasslib.ar_plus.consent.presentation.ui.model;

import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/ui/model/BipaConsentAnalytics;", "", "acceptCTA", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "declineCTA", "termsCTA", "<init>", "(Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;)V", "getAcceptCTA", "()Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "getDeclineCTA", "getTermsCTA", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BipaConsentAnalytics {
    public static final int $stable = 8;

    @Nullable
    private final CBAnalytics acceptCTA;

    @Nullable
    private final CBAnalytics declineCTA;

    @Nullable
    private final CBAnalytics termsCTA;

    public BipaConsentAnalytics(@Nullable CBAnalytics cBAnalytics, @Nullable CBAnalytics cBAnalytics2, @Nullable CBAnalytics cBAnalytics3) {
        this.acceptCTA = cBAnalytics;
        this.declineCTA = cBAnalytics2;
        this.termsCTA = cBAnalytics3;
    }

    @Nullable
    public final CBAnalytics getAcceptCTA() {
        return this.acceptCTA;
    }

    @Nullable
    public final CBAnalytics getDeclineCTA() {
        return this.declineCTA;
    }

    @Nullable
    public final CBAnalytics getTermsCTA() {
        return this.termsCTA;
    }
}
