package com.disney.wdpro.eservices_ui.olci.mvp.model;

import android.app.Activity;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationChecker;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.ServiceYourWayDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ServiceYourWayViewModel;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ServiceYourWayModel;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "analyticsUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "resortConfigurationHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;", "resortConfigurationChecker", "Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;", "commonsManager", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationHelper;Lcom/disney/wdpro/eservices_ui/commons/utils/ResortConfigurationChecker;Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;)V", "trackServiceYourWayStateEdit", "", "classSimpleName", "", "activity", "Landroid/app/Activity;", "getServiceYourWayModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ServiceYourWayModel extends OlciModel {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ServiceYourWayModel(@NotNull OlciAnalyticsUtils olciAnalyticsUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull ResortConfigurationHelper resortConfigurationHelper, @NotNull ResortConfigurationChecker resortConfigurationChecker, @NotNull CommonsManager commonsManager) {
        super(olciAnalyticsUtils, dateTimeUtils, resortConfigurationHelper, resortConfigurationChecker, commonsManager);
        Intrinsics.checkNotNullParameter(olciAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(resortConfigurationHelper, "resortConfigurationHelper");
        Intrinsics.checkNotNullParameter(resortConfigurationChecker, "resortConfigurationChecker");
        Intrinsics.checkNotNullParameter(commonsManager, "commonsManager");
    }

    @NotNull
    public ServiceYourWayViewModel getServiceYourWayModel(@Nullable Activity activity) {
        CommonContent commonContent;
        Boolean boolIsServiceYourWayOptIn = isServiceYourWayOptIn(activity);
        String serviceYourWayGiftCardAmount = getServiceYourWayGiftCardAmount(activity);
        Intrinsics.checkNotNullExpressionValue(serviceYourWayGiftCardAmount, "getServiceYourWayGiftCardAmount(...)");
        ServiceYourWayDetails serviceYourWayDetails = getServiceYourWayDetails(activity);
        String continueLabel = null;
        AdditionalInfo additionalInfo = serviceYourWayDetails != null ? serviceYourWayDetails.getAdditionalInfo() : null;
        CheckInStaticContent olciStaticContent = getOlciStaticContent(activity);
        if (olciStaticContent != null && (commonContent = olciStaticContent.getCommonContent()) != null) {
            continueLabel = commonContent.getContinueLabel();
        }
        return new ServiceYourWayViewModel(boolIsServiceYourWayOptIn, serviceYourWayGiftCardAmount, additionalInfo, continueLabel);
    }

    public void trackServiceYourWayStateEdit(@NotNull String classSimpleName, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(classSimpleName, "classSimpleName");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.analyticsUtils.trackServiceYourWayStateEdit(classSimpleName, getAnalyticsData(activity));
    }
}
