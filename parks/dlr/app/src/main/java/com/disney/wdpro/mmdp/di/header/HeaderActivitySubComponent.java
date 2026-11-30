package com.disney.wdpro.mmdp.di.header;

import com.disney.wdpro.mmdp.common.MmdpFoundationActivity;
import com.disney.wdpro.mmdp.common.MmdpStackActivity;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.di.scope.ActivityCommonScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@ActivityCommonScope
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/mmdp/common/MmdpStackActivity;", "Lcom/disney/wdpro/mmdp/common/MmdpFoundationActivity;", "plus", "Lcom/disney/wdpro/mmdp/di/header/MmdpActivitySubComponent;", "module", "Lcom/disney/wdpro/mmdp/di/header/MmdpActivityModule;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface HeaderActivitySubComponent {
    void inject(@NotNull MmdpFoundationActivity activity);

    void inject(@NotNull MmdpStackActivity activity);

    @NotNull
    MmdpActivitySubComponent plus(@NotNull MmdpActivityModule module);
}
