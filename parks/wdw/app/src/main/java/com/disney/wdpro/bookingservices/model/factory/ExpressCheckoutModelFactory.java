package com.disney.wdpro.bookingservices.model.factory;

import com.disney.wdpro.bookingservices.dto.AnnualPassDto;
import com.disney.wdpro.bookingservices.dto.DownPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.MonthlyPaymentAmountDto;
import com.disney.wdpro.bookingservices.dto.PricingDto;
import com.disney.wdpro.bookingservices.dto.response.ExpressCheckoutResponseDto;
import com.disney.wdpro.bookingservices.model.BookingStatus;
import com.disney.wdpro.bookingservices.model.BookingType;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.VisitDayName;
import com.disney.wdpro.bookingservices.model.exception.ModelFactoryException;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.bookingservices.utils.FactoryUtilsKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001b2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001bH\u0002¢\u0006\u0004\b \u0010!J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001bH\u0002¢\u0006\u0004\b#\u0010!J#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020+0$2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010'J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100J#\u00105\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u0002040$2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b5\u00106J'\u0010;\u001a\u0002042\u0006\u00108\u001a\u0002072\u0006\u0010-\u001a\u00020.2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u0002032\u0006\u00108\u001a\u0002072\u0006\u0010-\u001a\u00020.2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b=\u0010>J#\u0010A\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0$2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u0010'J\u0019\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u0004\u0018\u00010B2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u0010DJ\u0019\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020K2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bL\u0010MR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010N\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/factory/ExpressCheckoutModelFactory;", "", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;", "dto", "Lcom/disney/wdpro/bookingservices/model/BookingStatus;", "getBookingStatus", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Lcom/disney/wdpro/bookingservices/model/BookingStatus;", "Lcom/disney/wdpro/bookingservices/model/BookingType;", "getBookingType", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Lcom/disney/wdpro/bookingservices/model/BookingType;", "", "getOrderId", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Ljava/lang/String;", "getConfirmationEmail", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$PaymentUsed;", "getPaymentUsed", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$PaymentUsed;", "Ljava/util/Date;", "getBookingDate", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Ljava/util/Date;", "Lcom/disney/wdpro/bookingservices/model/Pricing;", "getPricing", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Lcom/disney/wdpro/bookingservices/model/Pricing;", "", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$OrderItem;", "getOrderItems", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Ljava/util/List;", "entitlementIds", "getEntitlementIds", "(Ljava/util/List;)Ljava/util/List;", "newEntitlementIds", "getNewEntitlementIds", "", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$GuestInOrder;", "getGuestInOrder", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Ljava/util/Map;", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption;", "getSelectedDeliveryOption", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$DeliveryOption;", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$TieredTicketsCalendar;", "getCalendarItems", "timeZone", "Ljava/util/TimeZone;", "getTimeZone", "(Ljava/lang/String;)Ljava/util/TimeZone;", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto;", "calendarDto", "Ljava/util/Calendar;", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$TieredTicketsCalendar$TieredTicketDate;", "getDateToTicketTierNameMap", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto;)Ljava/util/Map;", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto$DateDto;", "dateDto", "Ljava/text/SimpleDateFormat;", "dateFormatter", "getTieredTicketDate", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto$DateDto;Ljava/util/TimeZone;Ljava/text/SimpleDateFormat;)Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$TieredTicketsCalendar$TieredTicketDate;", "getCalendar", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$CalendarDto$DateDto;Ljava/util/TimeZone;Ljava/text/SimpleDateFormat;)Ljava/util/Calendar;", "Lcom/disney/wdpro/bookingservices/model/VisitDayName;", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel$CalendarName;", "getCalendarNameItems", "Lcom/disney/wdpro/bookingservices/model/Price;", "getMonthlyPayment", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Lcom/disney/wdpro/bookingservices/model/Price;", "getDownPaymentAmount", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto;", "components", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "getAnnualPass", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$OrderItemsDto$EntryDto$ComponentsDto;)Lcom/disney/wdpro/bookingservices/model/response/AnnualPass;", "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel;", "getExpressCheckoutModel", "(Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto;)Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Companion", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpressCheckoutModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpressCheckoutModelFactory.kt\ncom/disney/wdpro/bookingservices/model/factory/ExpressCheckoutModelFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,279:1\n1#2:280\n295#3,2:281\n1563#3:283\n1634#3,2:284\n1563#3:286\n1634#3,3:287\n1636#3:290\n1563#3:291\n1634#3,3:292\n1252#3,4:297\n1869#3,2:301\n1252#3,4:305\n463#4:295\n413#4:296\n463#4:303\n413#4:304\n*S KotlinDebug\n*F\n+ 1 ExpressCheckoutModelFactory.kt\ncom/disney/wdpro/bookingservices/model/factory/ExpressCheckoutModelFactory\n*L\n72#1:281,2\n112#1:283\n112#1:284,2\n115#1:286\n115#1:287,3\n112#1:290\n146#1:291\n146#1:292,3\n190#1:297,4\n217#1:301,2\n248#1:305,4\n190#1:295\n190#1:296\n248#1:303\n248#1:304\n*E\n"})
public final class ExpressCheckoutModelFactory {

    @NotNull
    private static final SimpleDateFormat DATE_PARSER = new SimpleDateFormat("yyyy-MM-dd", Locale.US);

    @NotNull
    private static final String ORDER_TYPE_AP = "ANNUAL_PASS";

    @NotNull
    private final x time;

    @Inject
    public ExpressCheckoutModelFactory(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.time = xVar;
    }

    private final AnnualPass getAnnualPass(ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto components) {
        String text;
        AnnualPassDto.NamesDto.WDPROCartPlusTicketOnlyDto wDPROCartPlusTicketOnly;
        AnnualPassDto.NamesDto.StandardNameDto standardName;
        AnnualPassDto.NamesDto.WdproNameDto wdproName;
        AnnualPassDto.NamesDto.WdproMobileTicketBrickAgeGroupLabelDto wdproMobileTicketBrickAgeGroupLabel;
        AnnualPassDto annualpass = components.getAnnualpass();
        String text2 = null;
        if (annualpass == null) {
            return null;
        }
        String id = annualpass.getId();
        AnnualPassDto.NamesDto names = annualpass.getNames();
        if (names == null || (wdproMobileTicketBrickAgeGroupLabel = names.getWdproMobileTicketBrickAgeGroupLabel()) == null || (text = wdproMobileTicketBrickAgeGroupLabel.getText()) == null) {
            AnnualPassDto.NamesDto names2 = annualpass.getNames();
            text = (names2 == null || (wDPROCartPlusTicketOnly = names2.getWDPROCartPlusTicketOnly()) == null) ? "" : wDPROCartPlusTicketOnly.getText();
        }
        AnnualPassDto.NamesDto names3 = annualpass.getNames();
        String text3 = (names3 == null || (wdproName = names3.getWdproName()) == null) ? null : wdproName.getText();
        AnnualPassDto.NamesDto names4 = annualpass.getNames();
        if (names4 != null && (standardName = names4.getStandardName()) != null) {
            text2 = standardName.getText();
        }
        return new AnnualPass(id, text, text3, text2, annualpass.getQuantity(), FactoryUtilsKt.getTicketUpgradeDataMap(annualpass.getTicketUpgradeData()), annualpass.getPaymentPlan(), FactoryUtilsKt.getDeposit(annualpass), FactoryUtilsKt.getPricePerMonth(annualpass), FactoryUtilsKt.getBaseUnitPrice(annualpass));
    }

    private final Date getBookingDate(ExpressCheckoutResponseDto dto) throws ModelFactoryException {
        String bookingDate = dto.getBookingDate();
        if (bookingDate != null) {
            try {
                return DATE_PARSER.parse(bookingDate);
            } catch (ParseException e) {
                throw new ModelFactoryException(null, e, 1, null);
            }
        }
        if (Intrinsics.areEqual(dto.getOrderType(), FactoryUtilsKt.PHOTO_PASS_ORDER_TYPE)) {
            return new Date();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
    private final BookingStatus getBookingStatus(ExpressCheckoutResponseDto dto) {
        for (BookingStatus bookingStatus : BookingStatus.values()) {
            if (StringsKt.equals(bookingStatus.toString(), dto.getStatus(), true)) {
                if (bookingStatus == null) {
                    return BookingStatus.UNKNOWN;
                }
                return bookingStatus;
            }
        }
        bookingStatus = null;
        if (bookingStatus == null) {
            return BookingStatus.UNKNOWN;
        }
        return bookingStatus;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
    private final BookingType getBookingType(ExpressCheckoutResponseDto dto) {
        for (BookingType bookingType : BookingType.values()) {
            if (StringsKt.equals(bookingType.toString(), dto.getType(), true)) {
                if (bookingType == null) {
                    return BookingType.UNKNOWN;
                }
                return bookingType;
            }
        }
        bookingType = null;
        if (bookingType == null) {
            return BookingType.UNKNOWN;
        }
        return bookingType;
    }

    private final Calendar getCalendar(ExpressCheckoutResponseDto.CalendarDto.DateDto dateDto, TimeZone timeZone, SimpleDateFormat dateFormatter) throws ModelFactoryException {
        Calendar calendarI = this.time.i();
        try {
            calendarI.setTimeZone(timeZone);
            calendarI.setTime(dateFormatter.parse(dateDto.getDate()));
            Intrinsics.checkNotNull(calendarI);
            return calendarI;
        } catch (ParseException unused) {
            throw new ModelFactoryException("Could not parse the dateDto", null, 2, null);
        }
    }

    private final Map<String, ExpressCheckoutModel.TieredTicketsCalendar> getCalendarItems(ExpressCheckoutResponseDto dto) {
        Map<String, ExpressCheckoutResponseDto.CalendarDto> calendars = dto.getCalendars();
        if (calendars == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(calendars.size()));
        Iterator<T> it = calendars.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new ExpressCheckoutModel.TieredTicketsCalendar(getTimeZone(((ExpressCheckoutResponseDto.CalendarDto) entry.getValue()).getTimeZone()), getDateToTicketTierNameMap((ExpressCheckoutResponseDto.CalendarDto) entry.getValue())));
        }
        return linkedHashMap;
    }

    private final Map<VisitDayName, ExpressCheckoutModel.CalendarName> getCalendarNameItems(ExpressCheckoutResponseDto dto) {
        Map<VisitDayName, ExpressCheckoutResponseDto.CalendarNameDto> calendarNames = dto.getCalendarNames();
        if (calendarNames == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(calendarNames.size()));
        Iterator<T> it = calendarNames.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String text = ((ExpressCheckoutResponseDto.CalendarNameDto) entry.getValue()).getText();
            String html = ((ExpressCheckoutResponseDto.CalendarNameDto) entry.getValue()).getHtml();
            if (html == null) {
                html = "";
            }
            linkedHashMap.put(key, new ExpressCheckoutModel.CalendarName(text, html));
        }
        return linkedHashMap;
    }

    private final String getConfirmationEmail(ExpressCheckoutResponseDto dto) {
        String emailAddress;
        ExpressCheckoutResponseDto.ConfirmationEmailDto confirmationEmailDto = (ExpressCheckoutResponseDto.ConfirmationEmailDto) CollectionsKt.firstOrNull(dto.getConfirmationEmails());
        return (confirmationEmailDto == null || (emailAddress = confirmationEmailDto.getEmailAddress()) == null) ? "" : emailAddress;
    }

    private final Map<Calendar, ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate> getDateToTicketTierNameMap(ExpressCheckoutResponseDto.CalendarDto calendarDto) throws ModelFactoryException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TimeZone timeZone = getTimeZone(calendarDto.getTimeZone());
        SimpleDateFormat simpleDateFormatY = this.time.y();
        simpleDateFormatY.setTimeZone(timeZone);
        Calendar calendarI = this.time.i();
        calendarI.setTimeZone(timeZone);
        try {
            calendarI.setTime(simpleDateFormatY.parse(simpleDateFormatY.format(calendarI.getTime())));
            for (ExpressCheckoutResponseDto.CalendarDto.DateDto dateDto : calendarDto.getDates()) {
                Intrinsics.checkNotNull(simpleDateFormatY);
                ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate tieredTicketDate = getTieredTicketDate(dateDto, timeZone, simpleDateFormatY);
                if (calendarI.after(tieredTicketDate.getDate())) {
                    simpleDateFormatY.format(tieredTicketDate.getDate().getTime());
                } else {
                    linkedHashMap.put(tieredTicketDate.getDate(), tieredTicketDate);
                }
            }
            return linkedHashMap;
        } catch (ParseException unused) {
            throw new ModelFactoryException("Could not parse the date returned", null, 2, null);
        }
    }

    private final Price getDownPaymentAmount(ExpressCheckoutResponseDto dto) {
        DownPaymentAmountDto downPaymentAmount = dto.getDownPaymentAmount();
        if (downPaymentAmount != null) {
            return new Price(downPaymentAmount.getCurrency(), new BigDecimal(downPaymentAmount.getValue()));
        }
        return null;
    }

    private final List<String> getEntitlementIds(List<String> entitlementIds) {
        List<String> list = entitlementIds;
        return (list == null || list.isEmpty()) ? CollectionsKt.emptyList() : entitlementIds;
    }

    private final Map<String, ExpressCheckoutModel.GuestInOrder> getGuestInOrder(ExpressCheckoutResponseDto dto) {
        String firstName;
        String lastName;
        List<ExpressCheckoutResponseDto.GuestDto> guests = dto.getGuests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
        for (ExpressCheckoutResponseDto.GuestDto guestDto : guests) {
            String participantId = guestDto.getParticipantId();
            ExpressCheckoutResponseDto.GuestDto.NameDto name = guestDto.getName();
            String str = "";
            if (name == null || (firstName = name.getFirstName()) == null) {
                firstName = "";
            }
            ExpressCheckoutResponseDto.GuestDto.NameDto name2 = guestDto.getName();
            if (name2 == null || (lastName = name2.getLastName()) == null) {
                lastName = "";
            }
            String fullName = FactoryUtilsKt.getFullName(guestDto);
            if (fullName != null) {
                str = fullName;
            }
            arrayList.add(TuplesKt.to(participantId, new ExpressCheckoutModel.GuestInOrder(new ExpressCheckoutModel.GuestInOrder.PersonName(firstName, lastName, str, guestDto.getPrimary()), guestDto.getParticipantId(), guestDto.getAge())));
        }
        return MapsKt.toMap(arrayList);
    }

    private final Price getMonthlyPayment(ExpressCheckoutResponseDto dto) {
        MonthlyPaymentAmountDto monthlyPaymentAmount = dto.getMonthlyPaymentAmount();
        if (monthlyPaymentAmount != null) {
            return new Price(monthlyPaymentAmount.getCurrency(), new BigDecimal(monthlyPaymentAmount.getValue()));
        }
        return null;
    }

    private final List<String> getNewEntitlementIds(List<String> newEntitlementIds) {
        List<String> list = newEntitlementIds;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        String str = newEntitlementIds.get(0);
        return (str == null || str.length() == 0) ? CollectionsKt.emptyList() : newEntitlementIds;
    }

    private final String getOrderId(ExpressCheckoutResponseDto dto) {
        return FactoryUtilsKt.getInstanceId(dto.getLinks(), "Order item ID can't be null");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    private final List<ExpressCheckoutModel.OrderItem> getOrderItems(ExpressCheckoutResponseDto dto) {
        Set setEmptySet;
        String calendarId;
        List<ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto> products;
        ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto productDto;
        List<ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto> products2;
        List<ExpressCheckoutResponseDto.OrderItemsDto.EntryDto> entries = dto.getOrderItems().getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (ExpressCheckoutResponseDto.OrderItemsDto.EntryDto entryDto : entries) {
            String confirmationNumber = entryDto.getConfirmationNumber();
            ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto ticket = entryDto.getComponents().getTicket();
            if (ticket == null || (products2 = ticket.getProducts()) == null) {
                setEmptySet = SetsKt.emptySet();
            } else {
                List<ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto> list = products2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto) it.next()).getId());
                }
                setEmptySet = CollectionsKt.toSet(arrayList2);
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
            }
            Set set = setEmptySet;
            List<String> newEntitlementIds = getNewEntitlementIds(entryDto.getNewEntitlementIds());
            List<String> entitlementIds = getEntitlementIds(entryDto.getEntitlementIds());
            ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto ticket2 = entryDto.getComponents().getTicket();
            if (ticket2 == null || (products = ticket2.getProducts()) == null || (productDto = (ExpressCheckoutResponseDto.OrderItemsDto.EntryDto.ComponentsDto.TicketDto.ProductDto) CollectionsKt.first(products)) == null || (calendarId = productDto.getCalendarId()) == null) {
                calendarId = "";
            }
            arrayList.add(new ExpressCheckoutModel.OrderItem(confirmationNumber, set, newEntitlementIds, entitlementIds, calendarId, entryDto.getEntitlementAssignment().getGuestReferenceIds(), getAnnualPass(entryDto.getComponents())));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    private final ExpressCheckoutModel.PaymentUsed getPaymentUsed(ExpressCheckoutResponseDto dto) {
        ExpressCheckoutResponseDto.PaymentDto.PaymentCardDto paymentCard;
        Object next;
        List<ExpressCheckoutResponseDto.PaymentDto> payments = dto.getPayments();
        if (payments != null) {
            Iterator<T> it = payments.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ExpressCheckoutResponseDto.PaymentDto) next).getPaymentCard().getCardSubType() == null);
            ExpressCheckoutResponseDto.PaymentDto paymentDto = (ExpressCheckoutResponseDto.PaymentDto) next;
            if (paymentDto != null) {
                paymentCard = paymentDto.getPaymentCard();
            } else {
                paymentCard = null;
            }
        } else {
            paymentCard = null;
        }
        if (paymentCard != null) {
            return new ExpressCheckoutModel.PaymentUsed(paymentCard.getMaskedCardNumber(), paymentCard.getCardSubType());
        }
        return null;
    }

    private final Pricing getPricing(ExpressCheckoutResponseDto dto) throws ModelFactoryException {
        PricingDto pricing = dto.getPricing();
        Currency currency = pricing.getCurrency();
        Price price = new Price(currency, new BigDecimal(pricing.getSubtotal()));
        Price price2 = new Price(currency, new BigDecimal(pricing.getTax()));
        Price price3 = new Price(currency, new BigDecimal(pricing.getTotal()));
        Price price4 = new Price(currency, new BigDecimal(pricing.getGratuity()));
        Price price5 = new Price(currency, new BigDecimal(pricing.getBaseTotalValue()));
        String totalTicketValue = pricing.getTotalTicketValue();
        BigDecimal bigDecimal = totalTicketValue != null ? new BigDecimal(totalTicketValue) : BigDecimal.ZERO;
        Intrinsics.checkNotNull(bigDecimal);
        return new Pricing(price, price2, price3, price4, price5, new Price(currency, bigDecimal), pricing.getTaxIncluded());
    }

    private final ExpressCheckoutModel.DeliveryOption getSelectedDeliveryOption(ExpressCheckoutResponseDto dto) {
        ExpressCheckoutResponseDto.DeliveryOptionDto deliveryOption = dto.getDeliveryOption();
        String deliveryMethodDescriptionMobileHeader = dto.getDeliveryOption().getDeliveryMethodDescriptionMobileHeader();
        String deliveryMethodDescriptionMobileBody = dto.getDeliveryOption().getDeliveryMethodDescriptionMobileBody();
        if (StringsKt.equals(dto.getOrderType(), ORDER_TYPE_AP, true)) {
            if (dto.getDeliveryOption().getDeliveryMethodDescriptionMobileHeaderAP() != null) {
                deliveryMethodDescriptionMobileHeader = dto.getDeliveryOption().getDeliveryMethodDescriptionMobileHeaderAP();
            }
            if (dto.getDeliveryOption().getDeliveryMethodDescriptionMobileBodyAP() != null) {
                deliveryMethodDescriptionMobileBody = dto.getDeliveryOption().getDeliveryMethodDescriptionMobileBodyAP();
            }
        }
        ExpressCheckoutModel.DeliveryOption.DisplayDeliveryMethodDescription displayDeliveryMethodDescription = new ExpressCheckoutModel.DeliveryOption.DisplayDeliveryMethodDescription(deliveryMethodDescriptionMobileHeader, deliveryMethodDescriptionMobileBody);
        String mobileDisclaimer = deliveryOption.getMobileDisclaimer();
        String mobileDisclaimerFinePrint = deliveryOption.getMobileDisclaimerFinePrint();
        String eTicketDescriptionMobile = deliveryOption.getETicketDescriptionMobile();
        if (eTicketDescriptionMobile == null) {
            eTicketDescriptionMobile = "";
        }
        return new ExpressCheckoutModel.DeliveryOption(displayDeliveryMethodDescription, mobileDisclaimer, mobileDisclaimerFinePrint, eTicketDescriptionMobile);
    }

    private final ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate getTieredTicketDate(ExpressCheckoutResponseDto.CalendarDto.DateDto dateDto, TimeZone timeZone, SimpleDateFormat dateFormatter) {
        return new ExpressCheckoutModel.TieredTicketsCalendar.TieredTicketDate(getCalendar(dateDto, timeZone, dateFormatter), dateDto.getTier(), dateDto.getCalendarName());
    }

    private final TimeZone getTimeZone(String timeZone) {
        TimeZone timeZone2 = TimeZone.getTimeZone(timeZone);
        if (timeZone2 != null) {
            return timeZone2;
        }
        TimeZone timeZone3 = TimeZone.getDefault();
        Intrinsics.checkNotNullExpressionValue(timeZone3, "getDefault(...)");
        return timeZone3;
    }

    @NotNull
    public final ExpressCheckoutModel getExpressCheckoutModel(@NotNull ExpressCheckoutResponseDto dto) throws ModelFactoryException {
        Intrinsics.checkNotNullParameter(dto, "dto");
        return new ExpressCheckoutModel(getBookingStatus(dto), getBookingType(dto), getOrderId(dto), getConfirmationEmail(dto), getPaymentUsed(dto), getBookingDate(dto), getPricing(dto), getOrderItems(dto), getGuestInOrder(dto), getSelectedDeliveryOption(dto), getCalendarItems(dto), getCalendarNameItems(dto), getMonthlyPayment(dto), getDownPaymentAmount(dto));
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }
}
