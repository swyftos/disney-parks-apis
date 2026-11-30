package com.disney.wdpro.dine.util;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineAvailabilityPresenter;
import com.disney.wdpro.dine.mvvm.modify.party.DineGuestType;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.service.model.Card;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.base.y;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes34.dex */
public class DineUtils {
    public static final int DEFAULT_ADULT_AGE = 18;
    public static final int DEFAULT_CALENDAR_DAYS = 60;
    public static final int DEFAULT_CHILD_AGE = 9;
    public static final int DEFAULT_INFANT_AGE = 1;
    private static final String GUEST = "Guest";

    public static /* synthetic */ boolean a(String str, x xVar, Calendar calendar, MealPeriod mealPeriod) {
        return (str != null ? str.contains(mealPeriod.getId()) : true) && isMealPeriodInSelectedTime(xVar, mealPeriod, calendar);
    }

    public static List<Guest> createFakeGuestListForUpdateParty(int i, int i2, boolean z) {
        ArrayList arrayListI = q1.i();
        ArrayList arrayList = new ArrayList();
        arrayList.add(Guest.Role.PARTICIPANT.name());
        int i3 = i2 - i;
        for (int i4 = 1; i4 <= i; i4++) {
            Guest.Builder builderGuestType = new Guest.Builder().firstName(GUEST).lastName(String.valueOf(i3 + i4)).roles(arrayList).guestType(DineGuestType.TRANSACTIONAL.getTypeName());
            if (z) {
                builderGuestType.xid(GUEST + i4);
            }
            arrayListI.add(builderGuestType.build());
        }
        return arrayListI;
    }

    public static List<Guest> createFakeGuests(int i) {
        return createFakeGuests(i, null);
    }

    public static p<MealPeriod> findMealPeriodForCalendar(final String str, final x xVar, List<MealPeriod> list, final Calendar calendar) {
        return g0.q(list).p(new t() { // from class: com.disney.wdpro.dine.util.a
            @Override // com.google.common.base.t
            public final boolean apply(Object obj) {
                return DineUtils.a(str, xVar, calendar, (MealPeriod) obj);
            }
        });
    }

    public static String formatPhoneNumber(String str) {
        return str.length() == 10 ? new MessageFormat("({0}) {1}-{2}").format(new String[]{str.substring(0, 3), str.substring(3, 6), str.substring(6)}) : str;
    }

    public static String getMealPeriodPriceRange(String str) {
        String[] mealPeriodPriceValues = getMealPeriodPriceValues(str);
        return (mealPeriodPriceValues == null || mealPeriodPriceValues.length < 2) ? "" : mealPeriodPriceValues[1];
    }

    public static String[] getMealPeriodPriceValues(String str) {
        return y.b(str) ? DineConstants.EMPTY_STRING_ARRAY : str.split("[\\(\\)]");
    }

    private static boolean isMealPeriodInSelectedTime(x xVar, MealPeriod mealPeriod, Calendar calendar) {
        try {
            Date date = xVar.z().parse(mealPeriod.getStartTime());
            Date date2 = xVar.z().parse(mealPeriod.getEndTime());
            Calendar calendar2 = Calendar.getInstance();
            Calendar calendar3 = Calendar.getInstance();
            calendar2.setTime(date);
            calendar3.setTime(date2);
            DiningTimesHelper.toHourMinuteCalendar(calendar2);
            DiningTimesHelper.toHourMinuteCalendar(calendar3);
            DiningTimesHelper.toHourMinuteCalendar(calendar);
            return calendar.getTimeInMillis() >= calendar2.getTimeInMillis() && calendar.getTimeInMillis() <= calendar3.getTimeInMillis();
        } catch (ParseException unused) {
        }
    }

    public static boolean isSelectedTimeAvailable(x xVar, Date date, List<DineAvailabilityPresenter.Offer> list) {
        if (!com.disney.wdpro.commons.utils.d.a(list) && date != null) {
            String str = TimeFormatUtility.getShortTwentyFourHoursTimeFormatter(xVar).format(date);
            SimpleDateFormat shortTwentyFourHoursTimeFormatter = TimeFormatUtility.getShortTwentyFourHoursTimeFormatter(xVar);
            Iterator<DineAvailabilityPresenter.Offer> it = list.iterator();
            while (it.hasNext()) {
                if (shortTwentyFourHoursTimeFormatter.format(it.next().getTime()).equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List<Guest> removeExtraGuests(List<Guest> list, int i) {
        if (list.size() >= i) {
            Collections.sort(list, new GuestOwnerComparator());
            for (int i2 = i - 1; i2 >= 0; i2--) {
                list.remove(i2);
            }
        }
        return list;
    }

    public static void setCreditCardType(Card card) {
        if (card == null) {
            return;
        }
        CreditCardUtils.CreditCardType.Companion companion = CreditCardUtils.CreditCardType.Companion;
        CreditCardUtils.CreditCardType fromName = companion.getFromName(card.getCardType());
        if (fromName == null) {
            fromName = companion.getFromShortName(card.getCardType());
        }
        if (fromName == null) {
            fromName = CreditCardUtils.getTypeByNumber(card.getCardNumber());
        }
        if (fromName != null) {
            card.setCardType(fromName.getShortName());
        }
    }

    public static List<Guest> createFakeGuests(int i, String str) {
        ArrayList arrayListI = q1.i();
        for (int i2 = 1; i2 <= i; i2++) {
            String strValueOf = String.valueOf(i2);
            Guest.Builder builder = new Guest.Builder();
            builder.xid(GUEST + i2);
            builder.firstName(GUEST);
            builder.lastName(strValueOf);
            builder.guestType(DineGuestType.TRANSACTIONAL.getTypeName());
            builder.roles(q1.l(Guest.Role.PARTICIPANT.name()));
            if (!y.b(str)) {
                str.getClass();
                switch (str) {
                    case "INFANT":
                        builder.age(1);
                        break;
                    case "ADULT":
                        builder.age(18);
                        break;
                    case "CHILD":
                        builder.age(9);
                        break;
                }
            }
            builder.avatarId("");
            arrayListI.add(builder.build());
        }
        return arrayListI;
    }
}
