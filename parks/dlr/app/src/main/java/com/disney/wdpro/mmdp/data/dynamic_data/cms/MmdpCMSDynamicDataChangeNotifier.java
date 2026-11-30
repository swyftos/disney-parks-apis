package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeListener;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicDataChangeNotifier;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicDataChangeNotifier;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "documentChangeListeners", "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeListener;", "<init>", "(Ljava/util/Set;)V", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpCMSDynamicDataChangeNotifier extends MmdpDynamicDataChangeNotifier<MmdpCMSDocument> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpCMSDynamicDataChangeNotifier(@NotNull Set<? extends MmdpDynamicDataChangeListener<MmdpCMSDocument>> set) {
        super(set);
        Intrinsics.checkNotNullParameter(set, "documentChangeListeners");
    }
}
