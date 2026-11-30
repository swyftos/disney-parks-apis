package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsIconCtaWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsMapDirectionsCtaViewTypeProvider;", "", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "findMapText", "getDirectionsText", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewType;", "getMapDirectionsCtaViewType", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsIconCtaWithDescriptionDelegateAdapter$PassDetailsCtaWithDescriptionViewType;", "Lcom/disney/wdpro/commons/n;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsMapDirectionsCtaViewTypeProvider {

    @NotNull
    private final n parkAppConfiguration;

    @Inject
    public MADetailsMapDirectionsCtaViewTypeProvider(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.parkAppConfiguration = nVar;
    }

    @NotNull
    public final MADetailsIconCtaWithDescriptionDelegateAdapter.PassDetailsCtaWithDescriptionViewType getMapDirectionsCtaViewType(@NotNull TextWithAccessibility findMapText, @NotNull TextWithAccessibility getDirectionsText) {
        int i;
        Intrinsics.checkNotNullParameter(findMapText, "findMapText");
        Intrinsics.checkNotNullParameter(getDirectionsText, "getDirectionsText");
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            i = R.string.icon_walking;
            findMapText = getDirectionsText;
        } else {
            i = R.string.icon_maps;
        }
        return new MADetailsIconCtaWithDescriptionDelegateAdapter.PassDetailsCtaWithDescriptionViewType(i, findMapText);
    }
}
