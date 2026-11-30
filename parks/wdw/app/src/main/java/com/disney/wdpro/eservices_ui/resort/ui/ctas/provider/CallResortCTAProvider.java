package com.disney.wdpro.eservices_ui.resort.ui.ctas.provider;

import android.content.Context;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.CallResortCTA;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.views.j;
import gp.v;
import gp.x;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/CallResortCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resortConfiguration", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", MMEConstants.ML_MODEL, "", "getCorrespondingPhoneNumber", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/lang/String;", "resortReservationModel", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/component/ResortConfiguration;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CallResortCTAProvider implements ResortCTAProvider {

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    @NotNull
    private final ResortConfiguration resortConfiguration;

    @Inject
    public CallResortCTAProvider(@NotNull Context context, @NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull ResortConfiguration resortConfiguration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(resortConfiguration, "resortConfiguration");
        this.context = context;
        this.resortAnalyticsUtils = resortAnalyticsUtils;
        this.dateTimeUtils = dateTimeUtils;
        this.resortConfiguration = resortConfiguration;
    }

    private final String getCorrespondingPhoneNumber(ResortReservationModel model) {
        if ((model != null ? model.getReservation() : null) != null) {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            ResortItem reservation = model.getReservation();
            Date startDateTime = reservation != null ? reservation.getStartDateTime() : null;
            ResortItem reservation2 = model.getReservation();
            if (dateTimeUtils.isOnGoingReservation(startDateTime, reservation2 != null ? reservation2.getEndDateTime() : null)) {
                x finderItem = model.getFinderItem();
                Intrinsics.checkNotNull(finderItem, "null cannot be cast to non-null type com.disney.wdpro.facilityui.model.FacilityFinderItem");
                return ((v) finderItem).h();
            }
        }
        return this.resortConfiguration.getResortCallCenterPhoneNumber();
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortReservationModel resortReservationModel) {
        return CollectionsKt.listOf(new CallResortCTA(this.context, getCorrespondingPhoneNumber(resortReservationModel), this.resortAnalyticsUtils));
    }
}
