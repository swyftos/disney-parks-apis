package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.common.DefaultGuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.common.DlrGuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToMAEntitlementPartyGuest;
import com.disney.wdpro.ma.detail.ui.detail.mappers.MAEntitlementParkModelToMAReplacementParkInfoMapper;
import com.disney.wdpro.ma.detail.ui.detail.nav_outputs.MADetailNavigationOutputs;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.service.business.DestinationCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00070\u0006j\u0002`\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MADetailMapFragmentModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "dynamicData", "Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "provideGuestNameFormatter", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;", "mapper", "Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;", "parkMapper", "Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "provideMADetailNavigationOutputs", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;Lcom/disney/wdpro/ma/detail/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/MAEntitlementParkModelToMAReplacementParkInfoMapper;)Lcom/disney/wdpro/ma/detail/ui/detail/nav_outputs/MADetailNavigationOutputs;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailMapFragmentModule {
    @NotNull
    public final GuestNameFormatter provideGuestNameFormatter(@NotNull n parkAppConfiguration, @NotNull MagicAccessDynamicData<MADetailCMSDocument> dynamicData) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        return Intrinsics.areEqual(parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode()) ? new DefaultGuestNameFormatter(dynamicData) : new DlrGuestNameFormatter(dynamicData);
    }

    @NotNull
    public final MADetailNavigationOutputs provideMADetailNavigationOutputs(@NotNull Context context, @NotNull EntitlementGuestDetailsToMAEntitlementPartyGuest mapper, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull MAEntitlementParkModelToMAReplacementParkInfoMapper parkMapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(parkMapper, "parkMapper");
        return new MADetailNavigationOutputs(context, screenNavigationHelper.getNavigator(), mapper, parkMapper);
    }
}
