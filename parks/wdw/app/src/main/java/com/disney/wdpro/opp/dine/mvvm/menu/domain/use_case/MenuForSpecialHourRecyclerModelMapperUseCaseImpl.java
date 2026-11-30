package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.FrozenArrivalWindow;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuSpecialEventHour;
import com.disney.wdpro.opp.dine.service.manager.RecyclerModelMapper;
import com.disney.wdpro.opp.dine.ui.model.FacilityPickUpTimeCopyModel;
import com.disney.wdpro.opp.dine.ui.model.SpecialEventHourRecyclerModel;
import com.disney.wdpro.opp.dine.util.KOppTimeUtilsKt;
import com.disney.wdpro.opp.dine.util.OppDineArrivalWindowOrderUtils;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010 H\u0096\u0002¢\u0006\u0004\b!\u0010\"J1\u0010)\u001a\u00020(2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0017H\u0007¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuForSpecialHourRecyclerModelMapperUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuForSpecialHourRecyclerModelMapperUseCase;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityMenu;", "facilityMenu", "Lcom/disney/wdpro/opp/dine/common/ArrivalWindow;", "arrivalWindow", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "getAvailableMenuSpecialEventHourRecyclerModel", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityMenu;Lcom/disney/wdpro/opp/dine/common/ArrivalWindow;)Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuSpecialEventHour;", "specialEventHour", "buildMenuSpecialEventHourRecyclerModel", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuSpecialEventHour;)Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "getSpecialEventCopyHeader", "(Ljava/lang/String;)Ljava/lang/String;", "summary", "getSpecialEventCopySummary", "Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeCopyModel;", "createFacilityPickUpTimeCopyModel", "()Lcom/disney/wdpro/opp/dine/ui/model/FacilityPickUpTimeCopyModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuSpecialEventHourRecyclerMapperUseCaseModel;", "invoke", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/MenuSpecialEventHourRecyclerMapperUseCaseModel;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;", "arrivalWindowOffer", "menuStartTime", "specialEventStartTime", "specialEventEndTime", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isArrivalWindowOfferInSpecialEventHourTimeRange", "(Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowOffer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "getOppSession", "()Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "getOppTimeFormatter", "()Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuForSpecialHourRecyclerModelMapperUseCaseImpl implements MenuForSpecialHourRecyclerModelMapperUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    @NotNull
    private final x time;

    @Inject
    public MenuForSpecialHourRecyclerModelMapperUseCaseImpl(@NotNull OppSession oppSession, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull x xVar, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        this.oppSession = oppSession;
        this.oppTimeFormatter = oppTimeFormatter;
        this.time = xVar;
        this.copyProvider = mobileOrderCopyProvider;
    }

    private final SpecialEventHourRecyclerModel buildMenuSpecialEventHourRecyclerModel(MenuSpecialEventHour specialEventHour) {
        String cta = specialEventHour.getCta();
        String ctaUrl = specialEventHour.getCtaUrl();
        return new SpecialEventHourRecyclerModel.Builder().copyHeader(getSpecialEventCopyHeader(specialEventHour.getCopyHeader())).copySummary(getSpecialEventCopySummary(specialEventHour.getCopySummary())).cta(cta).ctaUrl(specialEventHour.getCtaUrl()).showCta((ctaUrl == null || StringsKt.isBlank(ctaUrl) || cta == null || StringsKt.isBlank(cta)) ? false : true).eventName(specialEventHour.getEventName()).build();
    }

    private final FacilityPickUpTimeCopyModel createFacilityPickUpTimeCopyModel() {
        return new FacilityPickUpTimeCopyModel(this.copyProvider.getMenuPickupTimeTitle(), new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.a
            public final Object invoke(Object obj, Object obj2) {
                return MenuForSpecialHourRecyclerModelMapperUseCaseImpl.createFacilityPickUpTimeCopyModel$lambda$0(this.a, (String) obj, (String) obj2);
            }
        }, this.copyProvider.getMenuPickupTimeNow());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createFacilityPickUpTimeCopyModel$lambda$0(MenuForSpecialHourRecyclerModelMapperUseCaseImpl menuForSpecialHourRecyclerModelMapperUseCaseImpl, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "startTime");
        Intrinsics.checkNotNullParameter(str2, "endTime");
        return menuForSpecialHourRecyclerModelMapperUseCaseImpl.copyProvider.menuPickupTimeFormat(str, str2);
    }

    private final SpecialEventHourRecyclerModel getAvailableMenuSpecialEventHourRecyclerModel(FacilityMenu facilityMenu, ArrivalWindow arrivalWindow) {
        FrozenArrivalWindow frozenArrivalWindow;
        List<MenuSpecialEventHour> specialEventHours = facilityMenu.getSpecialEventHours();
        List list = specialEventHours;
        if (list != null && !list.isEmpty()) {
            boolean z = arrivalWindow != null && arrivalWindow.hasArrivalWindowOffer();
            for (MenuSpecialEventHour menuSpecialEventHour : specialEventHours) {
                String startTime = menuSpecialEventHour.getStartTime();
                String endTime = menuSpecialEventHour.getEndTime();
                if (startTime != null && startTime.length() != 0 && endTime != null && endTime.length() != 0) {
                    if (z) {
                        ArrivalWindowOffer arrivalWindowOffer = (arrivalWindow == null || (frozenArrivalWindow = arrivalWindow.getFrozenArrivalWindow()) == null) ? null : frozenArrivalWindow.getArrivalWindowOffer();
                        String startTime2 = facilityMenu.getStartTime();
                        Intrinsics.checkNotNullExpressionValue(startTime2, "getStartTime(...)");
                        if (isArrivalWindowOfferInSpecialEventHourTimeRange(arrivalWindowOffer, startTime2, startTime, endTime)) {
                            Intrinsics.checkNotNull(menuSpecialEventHour);
                            return buildMenuSpecialEventHourRecyclerModel(menuSpecialEventHour);
                        }
                    } else {
                        x xVar = this.time;
                        String startTime3 = facilityMenu.getStartTime();
                        Intrinsics.checkNotNullExpressionValue(startTime3, "getStartTime(...)");
                        if (KOppTimeUtilsKt.isCurrentTimeInMealPeriodBetweenRange(xVar, startTime3, startTime, endTime)) {
                            Intrinsics.checkNotNull(menuSpecialEventHour);
                            return buildMenuSpecialEventHourRecyclerModel(menuSpecialEventHour);
                        }
                    }
                }
            }
        }
        return null;
    }

    private final String getSpecialEventCopyHeader(String header) {
        return (header == null || StringsKt.isBlank(header)) ? this.copyProvider.getMenuSpecialEventTitle() : header;
    }

    private final String getSpecialEventCopySummary(String summary) {
        return (summary == null || StringsKt.isBlank(summary)) ? this.copyProvider.getMenuSpecialEventSummary() : summary;
    }

    @NotNull
    public final OppSession getOppSession() {
        return this.oppSession;
    }

    @NotNull
    public final OppTimeFormatter getOppTimeFormatter() {
        return this.oppTimeFormatter;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MenuForSpecialHourRecyclerModelMapperUseCase
    @Nullable
    public MenuSpecialEventHourRecyclerMapperUseCaseModel invoke() {
        Facility facility = this.oppSession.getFacility();
        FacilityMenu facilityMenu = facility != null ? facility.getFacilityMenu() : null;
        if (facilityMenu == null) {
            return null;
        }
        ArrivalWindow arrivalWindow = this.oppSession.getArrivalWindow();
        Intrinsics.checkNotNullExpressionValue(arrivalWindow, "getArrivalWindow(...)");
        SpecialEventHourRecyclerModel availableMenuSpecialEventHourRecyclerModel = getAvailableMenuSpecialEventHourRecyclerModel(facilityMenu, arrivalWindow);
        if (availableMenuSpecialEventHourRecyclerModel != null) {
            return new MenuSpecialEventHourRecyclerMapperUseCaseModel(RecyclerModelMapper.mapDomainFacilityToDetailRecyclerModel(facility), RecyclerModelMapper.mapDomainFacilityToRecyclerModel(facility, this.oppTimeFormatter, arrivalWindow, createFacilityPickUpTimeCopyModel()), availableMenuSpecialEventHourRecyclerModel, this.copyProvider.getMenuHeader(), this.oppSession.getArrivalWindow().hasArrivalWindowOffer());
        }
        return null;
    }

    public final boolean isArrivalWindowOfferInSpecialEventHourTimeRange(@Nullable ArrivalWindowOffer arrivalWindowOffer, @NotNull String menuStartTime, @NotNull String specialEventStartTime, @NotNull String specialEventEndTime) {
        Date arrivalWindowTimestampToDate;
        Date arrivalWindowTimestampToDate2;
        Intrinsics.checkNotNullParameter(menuStartTime, "menuStartTime");
        Intrinsics.checkNotNullParameter(specialEventStartTime, "specialEventStartTime");
        Intrinsics.checkNotNullParameter(specialEventEndTime, "specialEventEndTime");
        String startDateTime = arrivalWindowOffer != null ? arrivalWindowOffer.getStartDateTime() : null;
        String endDateTime = arrivalWindowOffer != null ? arrivalWindowOffer.getEndDateTime() : null;
        if (startDateTime == null || startDateTime.length() == 0 || endDateTime == null || endDateTime.length() == 0 || (arrivalWindowTimestampToDate = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(startDateTime, this.oppTimeFormatter)) == null || (arrivalWindowTimestampToDate2 = OppDineArrivalWindowOrderUtils.parseArrivalWindowTimestampToDate(endDateTime, this.oppTimeFormatter)) == null) {
            return false;
        }
        return KOppTimeUtilsKt.isProvidedTimeInMealPeriodBetweenRange(this.time, arrivalWindowTimestampToDate, menuStartTime, specialEventStartTime, specialEventEndTime) || KOppTimeUtilsKt.isProvidedTimeInMealPeriodBetweenRange(this.time, arrivalWindowTimestampToDate2, menuStartTime, specialEventStartTime, specialEventEndTime);
    }
}
