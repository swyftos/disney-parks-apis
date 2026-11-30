package com.disney.wdpro.mmdp.di.noheader;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivityComponentProvider;", "", "noHeaderActivitySubComponent", "Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;", "getNoHeaderActivitySubComponent", "()Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;", "setNoHeaderActivitySubComponent", "(Lcom/disney/wdpro/mmdp/di/noheader/NoHeaderActivitySubComponent;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public interface NoHeaderActivityComponentProvider {
    @NotNull
    NoHeaderActivitySubComponent getNoHeaderActivitySubComponent();

    void setNoHeaderActivitySubComponent(@NotNull NoHeaderActivitySubComponent noHeaderActivitySubComponent);
}
