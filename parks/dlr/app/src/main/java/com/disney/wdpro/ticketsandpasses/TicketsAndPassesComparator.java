package com.disney.wdpro.ticketsandpasses;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesComparator;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Component;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkReservation;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.google.common.collect.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B=\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u001b\u0010#\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/TicketsAndPassesComparator;", "Ljava/util/Comparator;", "Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;", "Lkotlin/Comparator;", "Lcom/disney/wdpro/commons/x;", "time", "", "userSwid", "loggedInGuestName", "", "isWDW", "isTep3Enabled", "", "allEntitlements", "<init>", "(Lcom/disney/wdpro/commons/x;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;)V", "entitlement", "Ljava/util/Date;", "getArrivalDate", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)Ljava/util/Date;", "entitlementOne", "entitlementTwo", "", "compare", "(Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;Lcom/disney/wdpro/ticketsandpasses/data/entitlements/features/Entitlement;)I", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Ljava/lang/String;", "Z", "Ljava/util/List;", "todayTicketExists$delegate", "Lkotlin/Lazy;", "getTodayTicketExists", "()Z", "todayTicketExists", "tickets-and-passes-ui_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nTicketsAndPassesComparator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TicketsAndPassesComparator.kt\ncom/disney/wdpro/ticketsandpasses/TicketsAndPassesComparator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1617#2,9:456\n1869#2:465\n1870#2:468\n1626#2:469\n774#2:470\n865#2,2:471\n1761#2,3:473\n1#3:466\n1#3:467\n*S KotlinDebug\n*F\n+ 1 TicketsAndPassesComparator.kt\ncom/disney/wdpro/ticketsandpasses/TicketsAndPassesComparator\n*L\n51#1:456,9\n51#1:465\n51#1:468\n51#1:469\n55#1:470\n55#1:471,2\n36#1:473,3\n51#1:467\n*E\n"})
public final class TicketsAndPassesComparator implements Comparator<Entitlement> {

    @NotNull
    private final List<Entitlement> allEntitlements;
    private final boolean isTep3Enabled;
    private final boolean isWDW;

    @NotNull
    private final String loggedInGuestName;

    @NotNull
    private final x time;

    /* JADX INFO: renamed from: todayTicketExists$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy todayTicketExists;

    @NotNull
    private final String userSwid;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketsAndPassesComparator(@NotNull x xVar, @NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull List<? extends Entitlement> list) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(str, "userSwid");
        Intrinsics.checkNotNullParameter(str2, "loggedInGuestName");
        Intrinsics.checkNotNullParameter(list, "allEntitlements");
        this.time = xVar;
        this.userSwid = str;
        this.loggedInGuestName = str2;
        this.isWDW = z;
        this.isTep3Enabled = z2;
        this.allEntitlements = list;
        this.todayTicketExists = LazyKt.lazy(new Function0() { // from class: h80.a
            public final Object invoke() {
                return Boolean.valueOf(TicketsAndPassesComparator.todayTicketExists_delegate$lambda$0(this.a));
            }
        });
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
            return TicketsAndPassesDateUtils.getDate(this.time, ((TicketEntitlement) entitlement).getValidStartDate());
        }
        return null;
    }

    private final boolean getTodayTicketExists() {
        return ((Boolean) this.todayTicketExists.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean todayTicketExists_delegate$lambda$0(TicketsAndPassesComparator ticketsAndPassesComparator) {
        Date dateW = ticketsAndPassesComparator.time.w();
        List<Entitlement> list = ticketsAndPassesComparator.allEntitlements;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Date arrivalDate = ticketsAndPassesComparator.getArrivalDate((Entitlement) it.next());
            if (arrivalDate != null && TicketsAndPassesDateUtils.isSameDate(arrivalDate, dateW)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // java.util.Comparator
    public int compare(@NotNull Entitlement entitlementOne, @NotNull Entitlement entitlementTwo) {
        Intrinsics.checkNotNullParameter(entitlementOne, "entitlementOne");
        Intrinsics.checkNotNullParameter(entitlementTwo, "entitlementTwo");
        z zVarK = z.k();
        if (!this.isWDW) {
            zVarK = zVarK.g(entitlementOne, entitlementTwo, new ArrivalDateComparator(this.time, getTodayTicketExists(), this.isTep3Enabled));
        }
        return zVarK.g(entitlementOne, entitlementTwo, new PrimaryComparator(this.userSwid, this.loggedInGuestName, this.isWDW)).g(entitlementOne, entitlementTwo, new TypeComparator()).g(entitlementOne, entitlementTwo, new CategoryComparator()).g(entitlementOne, entitlementTwo, new ValidEndDateComparator(this.time)).g(entitlementOne, entitlementTwo, new ValidStartDateComparator(this.time)).g(entitlementOne, entitlementTwo, new LastNameComparator()).g(entitlementOne, entitlementTwo, new FirstNameComparator()).g(entitlementOne, entitlementTwo, new NickNameComparator()).g(entitlementOne, entitlementTwo, new VisualIdComparator()).j();
    }
}
