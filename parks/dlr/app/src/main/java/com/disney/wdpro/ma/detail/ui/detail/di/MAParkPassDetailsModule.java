package com.disney.wdpro.ma.detail.ui.detail.di;

import androidx.appcompat.app.d;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/di/MAParkPassDetailsModule;", "", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "providesNavigationProvider$ma_detail_ui_release", "()Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "providesNavigationProvider", "Landroidx/appcompat/app/d;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MAParkPassDetailsModule {

    @NotNull
    private final d activity;

    public MAParkPassDetailsModule(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        this.activity = dVar;
    }

    @NotNull
    public final ScreenNavigationHelper providesNavigationProvider$ma_detail_ui_release() {
        ScreenNavigationHelper screenNavigationHelper = this.activity;
        Intrinsics.checkNotNull(screenNavigationHelper, "null cannot be cast to non-null type com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper");
        return screenNavigationHelper;
    }
}
