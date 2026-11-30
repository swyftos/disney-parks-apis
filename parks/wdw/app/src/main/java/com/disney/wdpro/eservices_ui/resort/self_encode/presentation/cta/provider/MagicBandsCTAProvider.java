package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.cta.provider;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.cta.SelfEncodeCTA;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.cta.provider.MagicBandsCTAProvider;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.ButtonAction;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.ChooseMagicBandsCTA;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.views.j;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB9\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/cta/provider/MagicBandsCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/provider/ResortCTAProvider;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "resortAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "selfEncodeAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeNewRelicUtils;", "selfEncodeNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "", "Lcom/disney/wdpro/support/views/j;", "getCTAs", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeNewRelicUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MagicBandsCTAProvider implements ResortCTAProvider {

    @NotNull
    private static final String CATEGORY = "ResortDetail";

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final ResortAnalyticsUtils resortAnalyticsUtils;

    @NotNull
    private final SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils;

    @NotNull
    private final SelfEncodeNewRelicUtils selfEncodeNewRelicUtils;

    @Inject
    public MagicBandsCTAProvider(@NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, @NotNull SelfEncodeNewRelicUtils selfEncodeNewRelicUtils, @NotNull AccessManager accessManager, @NotNull Context context, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "resortAnalyticsUtils");
        Intrinsics.checkNotNullParameter(selfEncodeAnalyticsUtils, "selfEncodeAnalyticsUtils");
        Intrinsics.checkNotNullParameter(selfEncodeNewRelicUtils, "selfEncodeNewRelicUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.resortAnalyticsUtils = resortAnalyticsUtils;
        this.selfEncodeAnalyticsUtils = selfEncodeAnalyticsUtils;
        this.selfEncodeNewRelicUtils = selfEncodeNewRelicUtils;
        this.accessManager = accessManager;
        this.context = context;
        this.dateTimeUtils = dateTimeUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCTAs$lambda$0$0$0(MagicBandsCTAProvider magicBandsCTAProvider, ResortItem resortItem) {
        magicBandsCTAProvider.selfEncodeAnalyticsUtils.trackSelfEncodeButtonAction(resortItem, ButtonAction.ROOM_ACCESS_MAGIC_BAND, "ResortDetail");
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.ctas.provider.ResortCTAProvider
    @NotNull
    public List<j> getCTAs(@Nullable ResortReservationModel resortReservationModel) {
        final ResortItem reservation;
        ArrayList arrayList = new ArrayList();
        boolean isSelfEncodeEligible = resortReservationModel != null ? resortReservationModel.getIsSelfEncodeEligible() : false;
        if (resortReservationModel != null && (reservation = resortReservationModel.getReservation()) != null && this.accessManager.shouldDisplayMagicBandCTA(reservation)) {
            this.selfEncodeNewRelicUtils.trackDisplaySelfEncodeCTA(reservation, isSelfEncodeEligible, resortReservationModel, this.accessManager);
            if (isSelfEncodeEligible && this.accessManager.shouldDisplaySelfEncodeCTA(reservation)) {
                arrayList.add(new SelfEncodeCTA(this.context, reservation, new Function0() { // from class: fo.a
                    public final Object invoke() {
                        return MagicBandsCTAProvider.getCTAs$lambda$0$0$0(this.a, reservation);
                    }
                }));
                this.selfEncodeNewRelicUtils.trackDisplaySelfEncodeCTA(reservation, true, resortReservationModel, this.accessManager);
                return arrayList;
            }
            if (this.accessManager.showMagicBandCTA(reservation) && !resortReservationModel.isDTRWelcomeMomentActive()) {
                ResortAnalyticsUtils resortAnalyticsUtils = this.resortAnalyticsUtils;
                DateTimeUtils dateTimeUtils = this.dateTimeUtils;
                ResortItem reservation2 = resortReservationModel.getReservation();
                ChooseMagicBandsCTA chooseMagicBandsCTA = new ChooseMagicBandsCTA(resortAnalyticsUtils, dateTimeUtils, reservation2 != null ? reservation2.getStartDateTime() : null);
                this.selfEncodeNewRelicUtils.trackDisplayMagicBandCTA(reservation, resortReservationModel, this.accessManager);
                arrayList.add(chooseMagicBandsCTA);
            }
        }
        return arrayList;
    }
}
