package com.disney.wdpro.ma.orion.ui.experiences.di;

import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidator;
import com.disney.wdpro.ma.orion.ui.experiences.OrionTipBoardRefreshValidatorImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionTipBoardRefreshValidatorBindingsModule;", "", "<init>", "()V", "provideTipBoardRefreshValidator", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidator;", "impl", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionTipBoardRefreshValidatorImpl;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionTipBoardRefreshValidatorBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract OrionTipBoardRefreshValidator provideTipBoardRefreshValidator(@NotNull OrionTipBoardRefreshValidatorImpl impl);
}
