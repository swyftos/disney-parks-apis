package com.disney.wdpro.bookingservices.utils;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.dto.AnnualPassDto;
import com.disney.wdpro.bookingservices.dto.LinkDto;
import com.disney.wdpro.bookingservices.dto.UnitPriceDto;
import com.disney.wdpro.bookingservices.dto.response.ExpressCheckoutResponseDto;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.bookingservices.model.exception.ModelFactoryException;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001\u001a$\u0010\u0007\u001a\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0001\u001a\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001\u001a\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001\u001a\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001\u001a\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0001\u001a*\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0016\u0018\u00010\t\u001a\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a\u001a\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e\u001a\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e\u001a\u0010\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u001e\u001a\u0010\u0010\"\u001a\u0004\u0018\u00010\u00012\u0006\u0010#\u001a\u00020$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"EMPTY_STRING", "", "PREFIX_FULL_NAME_FORMAT", "FULL_NAME_FORMAT", "PHOTO_PASS_ORDER_TYPE", "getLastSegment", "urlString", "getInstanceId", "links", "Ljava/util/HashMap;", "Lcom/disney/wdpro/bookingservices/dto/LinkDto;", "exceptionMessage", "isConfirmationPolicy", "", PhotoPassConstants.CATEGORY_KEY, "isFastPassPolicy", "isFlexPolicy", "isGeneralPolicy", "getTicketUpgradeDataMap", "", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData;", "ticketUpgradeData", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto$TicketUpgradeData;", "getUnitPrice", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$TicketUpgradeData$UnitPrice;", "unitPriceDto", "Lcom/disney/wdpro/bookingservices/dto/UnitPriceDto;", "getDeposit", "Lcom/disney/wdpro/bookingservices/model/Price;", "annualPassDto", "Lcom/disney/wdpro/bookingservices/dto/AnnualPassDto;", "getPricePerMonth", "getBaseUnitPrice", "Lcom/disney/wdpro/bookingservices/model/response/AnnualPass$BaseUnitPrice;", "getFullName", "guest", "Lcom/disney/wdpro/bookingservices/dto/response/ExpressCheckoutResponseDto$GuestDto;", "commerce-booking-services_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFactoryUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FactoryUtils.kt\ncom/disney/wdpro/bookingservices/utils/FactoryUtilsKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n126#2:92\n153#2,3:93\n1#3:96\n*S KotlinDebug\n*F\n+ 1 FactoryUtils.kt\ncom/disney/wdpro/bookingservices/utils/FactoryUtilsKt\n*L\n55#1:92\n55#1:93,3\n*E\n"})
public final class FactoryUtilsKt {

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    public static final String FULL_NAME_FORMAT = "%1$s %2$s";

    @NotNull
    public static final String PHOTO_PASS_ORDER_TYPE = "PHOTO_PASS";

    @NotNull
    public static final String PREFIX_FULL_NAME_FORMAT = "%1$s %2$s %3$s";

    @Nullable
    public static final AnnualPass.BaseUnitPrice getBaseUnitPrice(@NotNull AnnualPassDto annualPassDto) {
        Intrinsics.checkNotNullParameter(annualPassDto, "annualPassDto");
        AnnualPassDto.BaseUnitPriceDto baseUnitPrice = annualPassDto.getBaseUnitPrice();
        if (baseUnitPrice != null) {
            return new AnnualPass.BaseUnitPrice(new Price(baseUnitPrice.getCurrency(), new BigDecimal(baseUnitPrice.getTotal())), new Price(baseUnitPrice.getCurrency(), new BigDecimal(baseUnitPrice.getSubtotal())));
        }
        return null;
    }

    @Nullable
    public static final Price getDeposit(@NotNull AnnualPassDto annualPassDto) {
        Intrinsics.checkNotNullParameter(annualPassDto, "annualPassDto");
        AnnualPassDto.DepositDto deposit = annualPassDto.getDeposit();
        if (deposit != null) {
            return new Price(deposit.getCurrency(), new BigDecimal(deposit.getValue()));
        }
        return null;
    }

    @Nullable
    public static final String getFullName(@NotNull ExpressCheckoutResponseDto.GuestDto guestDto) {
        Intrinsics.checkNotNullParameter(guestDto, "guest");
        ExpressCheckoutResponseDto.GuestDto.NameDto name = guestDto.getName();
        if (name == null) {
            return null;
        }
        String prefix = name.getPrefix();
        if (prefix != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(PREFIX_FULL_NAME_FORMAT, Arrays.copyOf(new Object[]{prefix, name.getFirstName(), name.getLastName()}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(FULL_NAME_FORMAT, Arrays.copyOf(new Object[]{name.getFirstName(), name.getLastName()}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    public static final String getInstanceId(@NotNull HashMap<String, LinkDto> map, @NotNull String str) throws ModelFactoryException {
        Intrinsics.checkNotNullParameter(map, "links");
        Intrinsics.checkNotNullParameter(str, "exceptionMessage");
        LinkDto linkDto = map.get("self");
        String href = linkDto != null ? linkDto.getHref() : null;
        if (href == null || href.length() == 0) {
            throw new ModelFactoryException(str, null, 2, null);
        }
        return getLastSegment(href);
    }

    public static /* synthetic */ String getInstanceId$default(HashMap map, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "Instance Id set can't be null";
        }
        return getInstanceId(map, str);
    }

    @NotNull
    public static final String getLastSegment(@NotNull String str) throws ModelFactoryException {
        Intrinsics.checkNotNullParameter(str, "urlString");
        try {
            String path = new URI(str).getPath();
            Intrinsics.checkNotNull(path);
            String strSubstring = path.substring(StringsKt.lastIndexOf$default(path, '/', 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        } catch (URISyntaxException e) {
            throw new ModelFactoryException("Last segment of Url doesn't match ", e.getCause());
        }
    }

    @Nullable
    public static final Price getPricePerMonth(@NotNull AnnualPassDto annualPassDto) {
        Intrinsics.checkNotNullParameter(annualPassDto, "annualPassDto");
        AnnualPassDto.PricePerMonthDto pricePerMonth = annualPassDto.getPricePerMonth();
        if (pricePerMonth != null) {
            return new Price(pricePerMonth.getCurrency(), new BigDecimal(pricePerMonth.getValue()));
        }
        return null;
    }

    @Nullable
    public static final Map<String, AnnualPass.TicketUpgradeData> getTicketUpgradeDataMap(@Nullable HashMap<String, AnnualPassDto.TicketUpgradeData> map) {
        if (map == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, AnnualPassDto.TicketUpgradeData> entry : map.entrySet()) {
            AnnualPassDto.TicketUpgradeData value = entry.getValue();
            arrayList.add(TuplesKt.to(entry.getKey(), new AnnualPass.TicketUpgradeData(getUnitPrice(value.getUnitPrice()), new Price(value.getDeposit().getCurrency(), new BigDecimal(value.getDeposit().getValue())), new Price(value.getPricePerMonth().getCurrency(), new BigDecimal(value.getPricePerMonth().getValue())), new Price(value.getTicketValue().getCurrency(), new BigDecimal(value.getTicketValue().getValue())), value.getExpirationDate())));
        }
        return MapsKt.toMap(arrayList);
    }

    @NotNull
    public static final AnnualPass.TicketUpgradeData.UnitPrice getUnitPrice(@NotNull UnitPriceDto unitPriceDto) {
        Intrinsics.checkNotNullParameter(unitPriceDto, "unitPriceDto");
        return new AnnualPass.TicketUpgradeData.UnitPrice(new Price(unitPriceDto.getCurrency(), new BigDecimal(unitPriceDto.getTotal())), new Price(unitPriceDto.getCurrency(), new BigDecimal(unitPriceDto.getSubtotal())));
    }

    public static final boolean isConfirmationPolicy(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, PhotoPassConstants.CATEGORY_KEY);
        return Intrinsics.areEqual(str, CheckoutConstants.MOBILE_RESTRICTION);
    }

    public static final boolean isFastPassPolicy(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, PhotoPassConstants.CATEGORY_KEY);
        return (Intrinsics.areEqual(str, CheckoutConstants.MOBILE_RESTRICTION) || Intrinsics.areEqual(str, CheckoutConstants.GENERAL_CONDITION)) ? false : true;
    }

    public static final boolean isFlexPolicy(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, PhotoPassConstants.CATEGORY_KEY);
        return Intrinsics.areEqual(str, CheckoutConstants.RESERVATION_RESTRICTION);
    }

    public static final boolean isGeneralPolicy(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, PhotoPassConstants.CATEGORY_KEY);
        return Intrinsics.areEqual(str, CheckoutConstants.MOBILE_RESTRICTION) || Intrinsics.areEqual(str, CheckoutConstants.GENERAL_CONDITION);
    }
}
