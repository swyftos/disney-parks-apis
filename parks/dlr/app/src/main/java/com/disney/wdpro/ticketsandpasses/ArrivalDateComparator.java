package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Component;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkReservation;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0014\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/ArrivalDateComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "Lkotlin/Comparator;", "Lcom/disney/wdpro/commons/x;", "time", "", "todayTicketExists", "isTep3Enabled", "<init>", "(Lcom/disney/wdpro/commons/x;ZZ)V", "entitlementOne", "entitlementTwo", "", "compareIfTodayTicketExists", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)I", "compareIfNoTodayTicketExists", "Ljava/util/Date;", "arrivalDate1", "arrivalDate2", "standardDateSort", "(Ljava/util/Date;Ljava/util/Date;)I", "entitlement", "getArrivalDate", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)Ljava/util/Date;", "compare", "Lcom/disney/wdpro/commons/x;", "Z", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nTicketsAndPassesComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TicketsAndPassesComparator.kt\ncom/disney/wdpro/ticketsandpasses/ArrivalDateComparator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,455:1\n1#2:456\n1#2:467\n1617#3,9:457\n1869#3:466\n1870#3:468\n1626#3:469\n774#3:470\n865#3,2:471\n*S KotlinDebug\n*F\n+ 1 TicketsAndPassesComparator.kt\ncom/disney/wdpro/ticketsandpasses/ArrivalDateComparator\n*L\n436#1:467\n436#1:457,9\n436#1:466\n436#1:468\n436#1:469\n440#1:470\n440#1:471,2\n*E\n"})
public final class ArrivalDateComparator implements Comparator<Entitlement> {
    private final boolean isTep3Enabled;

    @NotNull
    private final x time;
    private final boolean todayTicketExists;

    public ArrivalDateComparator(@NotNull x xVar, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
        this.todayTicketExists = z;
        this.isTep3Enabled = z2;
    }

    private final int compareIfNoTodayTicketExists(Entitlement entitlementOne, Entitlement entitlementTwo) {
        Date arrivalDate = getArrivalDate(entitlementOne);
        Date arrivalDate2 = getArrivalDate(entitlementTwo);
        boolean zAreEqual = Intrinsics.areEqual(entitlementOne.getCategory().getId(), EntitlementLinkingConstants.CATEGORY_PARKING);
        boolean zAreEqual2 = Intrinsics.areEqual(entitlementTwo.getCategory().getId(), EntitlementLinkingConstants.CATEGORY_PARKING);
        if (zAreEqual) {
            return 1;
        }
        if (zAreEqual2) {
            return -1;
        }
        return standardDateSort(arrivalDate, arrivalDate2);
    }

    private final int compareIfTodayTicketExists(Entitlement entitlementOne, Entitlement entitlementTwo) {
        Date arrivalDate = getArrivalDate(entitlementOne);
        Date arrivalDate2 = getArrivalDate(entitlementTwo);
        boolean zAreEqual = Intrinsics.areEqual(entitlementOne.getCategory().getId(), EntitlementLinkingConstants.CATEGORY_PARKING);
        boolean zAreEqual2 = Intrinsics.areEqual(entitlementTwo.getCategory().getId(), EntitlementLinkingConstants.CATEGORY_PARKING);
        if (zAreEqual || zAreEqual2) {
            Date dateW = this.time.w();
            boolean z = false;
            boolean z2 = arrivalDate != null && TicketsAndPassesDateUtils.isSameDate(arrivalDate, dateW);
            if (arrivalDate2 != null && TicketsAndPassesDateUtils.isSameDate(arrivalDate2, dateW)) {
                z = true;
            }
            if (z2 && zAreEqual2) {
                return -1;
            }
            if (z && zAreEqual) {
                return 1;
            }
            if (arrivalDate != null && zAreEqual2) {
                return 1;
            }
            if (zAreEqual && arrivalDate2 != null) {
                return -1;
            }
            if (!zAreEqual) {
                return 1;
            }
            if (!zAreEqual2) {
                return -1;
            }
        }
        return standardDateSort(arrivalDate, arrivalDate2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    private final Date getArrivalDate(Entitlement entitlement) {
        String arrivalDate;
        Collection<Serializable> components = entitlement.isBundle() ? entitlement.getComponents() : entitlement.getParkReservations();
        Collection collection = components;
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Serializable serializable : components) {
                if (entitlement.isBundle() && this.isTep3Enabled) {
                    Component component = serializable instanceof Component ? (Component) serializable : null;
                    if (component != null) {
                        arrivalDate = component.getValidStartDate();
                    } else {
                        arrivalDate = null;
                    }
                } else {
                    ParkReservation parkReservation = serializable instanceof ParkReservation ? (ParkReservation) serializable : null;
                    if (parkReservation != null) {
                        arrivalDate = parkReservation.getArrivalDate();
                    } else {
                        arrivalDate = null;
                    }
                }
                Date date = arrivalDate != null ? TicketsAndPassesDateUtils.getDate(this.time, arrivalDate, "yyyy-MM-dd") : null;
                if (date != null) {
                    arrayList.add(date);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Date) obj).compareTo(this.time.w()) >= 0) {
                    arrayList2.add(obj);
                }
            }
            Date date2 = (Date) CollectionsKt.minOrNull(arrayList2);
            if (date2 != null) {
                return date2;
            }
        }
        if (Intrinsics.areEqual(entitlement.getCategory().getId(), EntitlementLinkingConstants.CATEGORY_SPECIAL_EVENT) && (entitlement instanceof TicketEntitlement)) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((TicketEntitlement) entitlement).getValidStartDate(), TicketsAndPassesConstants.ENTITLEMENT_DISPLAY_TARGET_FORMAT);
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
    public int compare(@NotNull Entitlement entitlementOne, @NotNull Entitlement entitlementTwo) {
        Intrinsics.checkNotNullParameter(entitlementOne, "entitlementOne");
        Intrinsics.checkNotNullParameter(entitlementTwo, "entitlementTwo");
        return this.todayTicketExists ? compareIfTodayTicketExists(entitlementOne, entitlementTwo) : compareIfNoTodayTicketExists(entitlementOne, entitlementTwo);
    }
}
