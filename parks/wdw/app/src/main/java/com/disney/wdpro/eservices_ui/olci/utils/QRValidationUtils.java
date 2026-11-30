package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.resort.utils.CountdownAnalyticsUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\b\u0017\u0018\u0000  2\u00020\u0001:\u0001 B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0012J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0011\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0012J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016J\u0018\u0010\u001a\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016J\u0018\u0010\u001b\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0012J\u0018\u0010\u001c\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0012J\u0018\u0010\u001d\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016J\u0018\u0010\u001e\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016J\u0018\u0010\u001f\u001a\u00020\t2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0017H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006!"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils;", "", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "getDateTimeUtils", "()Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "isTodayOrOnGoingReservation", "", "arrivalDate", "Ljava/util/Date;", "endDate", "isFirstDayOfReservation", "isTomorrowReservation", "calculateDifferenceInDays", "", "isFutureDayOfReservation", "isInVacationReservation", CountdownAnalyticsUtils.START_DATE_KEY, "getTodayReservation", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;", "resortReservations", "", "getFutureReservation", "getInVacationReservation", "hasTodayReservation", "hasFutureReservation", "hasOnGoingReservation", "hasInVacationAndFutureReservation", "hasOnlyAnInVacationReservation", "hasOnlyAFutureReservation", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRValidationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRValidationUtils.kt\ncom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n774#2:119\n865#2,2:120\n774#2:122\n865#2,2:123\n774#2:125\n865#2,2:126\n1761#2,3:128\n1761#2,3:131\n1761#2,3:134\n*S KotlinDebug\n*F\n+ 1 QRValidationUtils.kt\ncom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils\n*L\n56#1:119\n56#1:120,2\n65#1:122\n65#1:123,2\n74#1:125\n74#1:126,2\n83#1:128,3\n90#1:131,3\n97#1:134,3\n*E\n"})
public class QRValidationUtils {
    public static final int FIRST_ELEMENT = 0;

    @NotNull
    private final DateTimeUtils dateTimeUtils;
    public static final int $stable = 8;

    @Inject
    public QRValidationUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.dateTimeUtils = dateTimeUtils;
    }

    private boolean hasFutureReservation(List<? extends DisneyResortItem> resortReservations) {
        if (resortReservations != null) {
            List<? extends DisneyResortItem> list = resortReservations;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (isFutureDayOfReservation(((DisneyResortItem) it.next()).getStartDateTime())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean hasOnGoingReservation(List<? extends DisneyResortItem> resortReservations) {
        if (resortReservations != null) {
            List<? extends DisneyResortItem> list = resortReservations;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (DisneyResortItem disneyResortItem : list) {
                    if (getDateTimeUtils().isOnGoingReservation(disneyResortItem.getStartDateTime(), disneyResortItem.getEndDateTime())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean isFirstDayOfReservation(Date arrivalDate) {
        return getDateTimeUtils().getDifferenceInDays(arrivalDate, Calendar.getInstance().getTime()) == 0;
    }

    private boolean isInVacationReservation(Date startDate, Date endDate) {
        return getDateTimeUtils().isOnGoingReservation(startDate, endDate);
    }

    public long calculateDifferenceInDays(@Nullable Date arrivalDate) {
        LocalDate localDate = Instant.ofEpochMilli(Calendar.getInstance().getTime().getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNull(arrivalDate);
        return ChronoUnit.DAYS.between(localDate, Instant.ofEpochMilli(arrivalDate.getTime()).atZone(ZoneId.systemDefault()).toLocalDate());
    }

    @NotNull
    protected DateTimeUtils getDateTimeUtils() {
        return this.dateTimeUtils;
    }

    @Nullable
    public DisneyResortItem getFutureReservation(@Nullable List<? extends DisneyResortItem> resortReservations) {
        if (resortReservations == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : resortReservations) {
            if (isFutureDayOfReservation(((DisneyResortItem) obj).getStartDateTime())) {
                arrayList.add(obj);
            }
        }
        return (DisneyResortItem) arrayList.get(0);
    }

    @Nullable
    public DisneyResortItem getInVacationReservation(@Nullable List<? extends DisneyResortItem> resortReservations) {
        if (resortReservations == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : resortReservations) {
            DisneyResortItem disneyResortItem = (DisneyResortItem) obj;
            if (isInVacationReservation(disneyResortItem.getStartDateTime(), disneyResortItem.getEndDateTime())) {
                arrayList.add(obj);
            }
        }
        return (DisneyResortItem) arrayList.get(0);
    }

    @Nullable
    public DisneyResortItem getTodayReservation(@Nullable List<? extends DisneyResortItem> resortReservations) {
        if (resortReservations == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : resortReservations) {
            if (isFirstDayOfReservation(((DisneyResortItem) obj).getStartDateTime())) {
                arrayList.add(obj);
            }
        }
        return (DisneyResortItem) arrayList.get(0);
    }

    public boolean hasInVacationAndFutureReservation(@Nullable List<? extends DisneyResortItem> resortReservations) {
        return hasFutureReservation(resortReservations) && hasOnGoingReservation(resortReservations);
    }

    public boolean hasOnlyAFutureReservation(@Nullable List<? extends DisneyResortItem> resortReservations) {
        return hasFutureReservation(resortReservations) && !hasOnGoingReservation(resortReservations);
    }

    public boolean hasOnlyAnInVacationReservation(@Nullable List<? extends DisneyResortItem> resortReservations) {
        return !hasFutureReservation(resortReservations) && hasOnGoingReservation(resortReservations);
    }

    public boolean hasTodayReservation(@Nullable List<? extends DisneyResortItem> resortReservations) {
        if (resortReservations != null) {
            List<? extends DisneyResortItem> list = resortReservations;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (isFirstDayOfReservation(((DisneyResortItem) it.next()).getStartDateTime())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isFutureDayOfReservation(@Nullable Date arrivalDate) {
        return getDateTimeUtils().getDifferenceInDays(Calendar.getInstance().getTime(), arrivalDate) > 0;
    }

    public boolean isTodayOrOnGoingReservation(@Nullable Date arrivalDate, @Nullable Date endDate) {
        return isFirstDayOfReservation(arrivalDate) || isInVacationReservation(arrivalDate, endDate);
    }

    public boolean isTomorrowReservation(@Nullable Date arrivalDate) {
        return getDateTimeUtils().getDifferenceInDays(Calendar.getInstance().getTime(), arrivalDate) == 1;
    }
}
