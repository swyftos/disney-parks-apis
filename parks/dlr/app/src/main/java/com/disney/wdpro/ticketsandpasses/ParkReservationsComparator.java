package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkReservation;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import java.util.Comparator;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ParkReservationsComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/ParkReservation;", "Lkotlin/Comparator;", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Date;", "arrivalDate1", "arrivalDate2", "", "standardDateSort", "(Ljava/util/Date;Ljava/util/Date;)I", "parkReservation", "getArrivalDate", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/ParkReservation;)Ljava/util/Date;", "parkReservationOne", "parkReservationTwo", "compare", "(Lcom/disney/wdpro/ticketsandpasses/service/model/evas/ParkReservation;Lcom/disney/wdpro/ticketsandpasses/service/model/evas/ParkReservation;)I", "Lcom/disney/wdpro/commons/x;", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final class ParkReservationsComparator implements Comparator<ParkReservation> {

    @NotNull
    private final x time;

    public ParkReservationsComparator(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    private final Date getArrivalDate(ParkReservation parkReservation) {
        String arrivalDate = parkReservation.getArrivalDate();
        if (arrivalDate != null) {
            return TicketsAndPassesDateUtils.getDate(this.time, arrivalDate, "yyyy-MM-dd");
        }
        return null;
    }

    private final int standardDateSort(Date arrivalDate1, Date arrivalDate2) {
        if (arrivalDate1 == null && arrivalDate2 == null) {
            return 0;
        }
        if (arrivalDate1 == null) {
            return 1;
        }
        if (arrivalDate2 == null) {
            return -1;
        }
        return arrivalDate1.compareTo(arrivalDate2);
    }

    @Override // java.util.Comparator
    public int compare(@NotNull ParkReservation parkReservationOne, @NotNull ParkReservation parkReservationTwo) {
        Intrinsics.checkNotNullParameter(parkReservationOne, "parkReservationOne");
        Intrinsics.checkNotNullParameter(parkReservationTwo, "parkReservationTwo");
        return standardDateSort(getArrivalDate(parkReservationOne), getArrivalDate(parkReservationTwo));
    }
}
