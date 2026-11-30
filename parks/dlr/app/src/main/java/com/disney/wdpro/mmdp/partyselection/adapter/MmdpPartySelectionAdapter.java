package com.disney.wdpro.mmdp.partyselection.adapter;

import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.partyselection.di.MmdpPartySelectionFragmentModule;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u001c\b\u0001\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/MmdpPartySelectionAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapterMap", "<init>", "(Ljava/util/Map;)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPartySelectionAdapter extends MABaseDiffUtilAdapter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MmdpPartySelectionAdapter(@Named(MmdpPartySelectionFragmentModule.DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, com.disney.wdpro.commons.adapter.c<?, ?>> map) {
        super(map, (androidx.recyclerview.widget.h.f) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(map, "delegateAdapterMap");
    }
}
