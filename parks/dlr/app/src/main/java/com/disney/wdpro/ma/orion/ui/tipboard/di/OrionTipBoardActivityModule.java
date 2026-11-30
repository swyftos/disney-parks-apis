package com.disney.wdpro.ma.orion.ui.tipboard.di;

import com.disney.wdpro.ma.support.core.common.DefaultMANavigationIconFactory;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivityModule;", "", "<init>", "()V", "provideMANavigationIconFactory", "Lcom/disney/wdpro/ma/support/core/common/MANavigationIconFactory;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardActivityModule {
    public static final int $stable = 0;

    @NotNull
    public final MANavigationIconFactory provideMANavigationIconFactory() {
        return new DefaultMANavigationIconFactory();
    }
}
