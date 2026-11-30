package com.disney.wdpro.mmdp.di;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.di.MmdpDynamicDataScope;
import com.disney.wdpro.mmdp.di.header.HeaderActivityModule;
import com.disney.wdpro.mmdp.di.header.HeaderActivitySubComponent;
import com.disney.wdpro.mmdp.di.noheader.NoHeaderActivitySubComponent;
import com.disney.wdpro.mmdp.di.noheader.NoHeaderActivitySubComponentsModules;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@MmdpDynamicDataScope
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/di/MmdpUiSubComponent;", "", "plus", "Lcom/disney/wdpro/mmdp/di/header/HeaderActivitySubComponent;", "module", "Lcom/disney/wdpro/mmdp/di/header/HeaderActivityModule;", "Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;", "Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponentsModules;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface MmdpUiSubComponent {
    @NotNull
    HeaderActivitySubComponent plus(@NotNull HeaderActivityModule module);

    @NotNull
    NoHeaderActivitySubComponent plus(@NotNull NoHeaderActivitySubComponentsModules module);
}
