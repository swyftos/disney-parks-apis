package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.common.kaleidoscope.Kaleidoscope;
import com.disney.wdpro.opp.dine.common.kaleidoscope.KaleidoscopeProvider;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/di/MobileOrderFeatureInitializer;", "", "kaleidoscopeProvider", "Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/kaleidoscope/KaleidoscopeProvider;)V", "init", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderFeatureInitializer {
    public static final int $stable = 8;

    @NotNull
    private final KaleidoscopeProvider kaleidoscopeProvider;

    @Inject
    public MobileOrderFeatureInitializer(@NotNull KaleidoscopeProvider kaleidoscopeProvider) {
        Intrinsics.checkNotNullParameter(kaleidoscopeProvider, "kaleidoscopeProvider");
        this.kaleidoscopeProvider = kaleidoscopeProvider;
    }

    public final void init() {
        Kaleidoscope.setProvider(this.kaleidoscopeProvider);
    }
}
