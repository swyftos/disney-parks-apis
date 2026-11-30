package com.disney.wdpro.eservices_ui.commons.domain;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.ui.model.CheckInCardViewModel;
import com.disney.wdpro.eservices_ui.commons.ui.model.DefaultCardViewModel;
import com.disney.wdpro.eservices_ui.commons.ui.model.DigitalKeyCardViewModel;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.eservices_ui.commons.ui.model.UpdateCheckInCardViewModel;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardManager;", "", "context", "Landroid/content/Context;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "resortCardInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;", "commonAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfoManager;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;)V", "getResortCardViewModel", "Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ResortCardManager {

    @NotNull
    public static final String PAGE_DASHBOARD_CTA = "dashboard";

    @NotNull
    public static final String PAGE_MY_PLANS = "Dashboard";

    @NotNull
    public static final String PAGE_MY_PLANS_CTA = "my_plans";

    @NotNull
    public static final String PAGE_MY_RESORT_DETAIL = "ResortDetail";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final CommonAnalyticsUtils commonAnalyticsUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final ResortCardInfoManager resortCardInfoManager;

    @Inject
    public ResortCardManager(@NotNull Context context, @NotNull AccessManager accessManager, @NotNull ResortCardInfoManager resortCardInfoManager, @NotNull CommonAnalyticsUtils commonAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(resortCardInfoManager, "resortCardInfoManager");
        Intrinsics.checkNotNullParameter(commonAnalyticsUtils, "commonAnalyticsUtils");
        this.context = context;
        this.accessManager = accessManager;
        this.resortCardInfoManager = resortCardInfoManager;
        this.commonAnalyticsUtils = commonAnalyticsUtils;
    }

    @NotNull
    public ResortCardViewModel getResortCardViewModel(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        String resortCardState = this.accessManager.getResortCardState(resortItem);
        ResortCardInfo resortCardInfo = this.resortCardInfoManager.getResortCardInfo(resortItem.getFacilityId(), resortCardState, PAGE_DASHBOARD_CTA);
        if (resortCardInfo != null) {
            this.accessManager.trackOlciWidgetEvent(resortItem, resortCardInfo.getLastUpdate());
        } else {
            this.accessManager.trackResortStaticContent(resortItem, PAGE_DASHBOARD_CTA, resortCardState, CommonNewRelicUtils.RESORT_STATIC_CONTENT_ERROR_TYPE_DB2);
        }
        int iHashCode = resortCardState.hashCode();
        if (iHashCode != -319375322) {
            if (iHashCode != -150018103) {
                if (iHashCode == 756832163 && resortCardState.equals(AccessManager.POST_OLCI_STATE)) {
                    return new UpdateCheckInCardViewModel(this.context, this.commonAnalyticsUtils, resortItem, resortCardInfo);
                }
            } else if (resortCardState.equals(AccessManager.ROOM_ASSIGNED_STATE)) {
                return new DigitalKeyCardViewModel(this.context, this.commonAnalyticsUtils, resortItem, resortCardInfo);
            }
        } else if (resortCardState.equals(AccessManager.PRE_OLCI_STATE)) {
            return new CheckInCardViewModel(this.context, this.commonAnalyticsUtils, resortItem, resortCardInfo);
        }
        return new DefaultCardViewModel();
    }
}
