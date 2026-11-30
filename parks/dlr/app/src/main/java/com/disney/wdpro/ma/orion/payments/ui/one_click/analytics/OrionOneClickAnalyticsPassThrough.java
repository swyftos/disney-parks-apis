package com.disney.wdpro.ma.orion.payments.ui.one_click.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.analytics.AnalyticsExtensionsKt;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u0016*\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u0019\u001a\u00020\u0004*\u00020\u001bH\u0002¢\u0006\u0004\b\u0019\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0007HÂ\u0003¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b,\u0010(J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b0\u0010(J\r\u00101\u001a\u00020\u0007¢\u0006\u0004\b1\u0010#J\u001d\u00105\u001a\u00020\u00162\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u0007¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b7\u0010 J\u0012\u00108\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b8\u0010 J\u0012\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b=\u0010>Jr\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bA\u0010 J\u0010\u0010B\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\bB\u0010#J\u001a\u0010E\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010CHÖ\u0003¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010HR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010HR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010IR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010H\u001a\u0004\bJ\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010H\u001a\u0004\bK\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bM\u0010:R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010N\u001a\u0004\bO\u0010<R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010P\u001a\u0004\bQ\u0010>¨\u0006R"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "Landroid/os/Parcelable;", MAAnalyticsSList.EMPTY, "isPrimaryIncluded", MAAnalyticsSList.EMPTY, "productCode", "productCategory", MAAnalyticsSList.EMPTY, "partySize", "pricePerUnit", "totalPrice", "Ljava/time/LocalTime;", "startTime", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "facilityInfo", "Ljava/time/LocalDate;", "dateOfReservation", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;Ljava/time/LocalDate;)V", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsProductString$Builder;", "Lcom/disney/wdpro/commons/x;", "time", MAAnalyticsSList.EMPTY, "addConversationVarForReservationDate", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsProductString$Builder;Lcom/disney/wdpro/commons/x;Ljava/time/LocalDate;)V", "toAnalyticsPriceFormat", "(Ljava/lang/String;)Ljava/lang/String;", MAAnalyticsSList.EMPTY, "(F)Ljava/lang/String;", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "component4", "()I", "getOfferExpiredProductString", "(Ljava/lang/String;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "getScreenLoadProductString", "getPurchaseWithCardOnFileProductString", "(FLcom/disney/wdpro/commons/x;)Ljava/lang/String;", "reservationNumber", "getSavedBillingAddressProductString", "(Lcom/disney/wdpro/commons/x;Ljava/lang/String;)Ljava/lang/String;", "getPurchaseWithCardOnFileProductStringOntario", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getEventsInformation", "()Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getPaymentFailureProductString", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component5", "component6", "component7", "()Ljava/time/LocalTime;", "component8", "()Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "component9", "()Ljava/time/LocalDate;", "copy", "(ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;Ljava/time/LocalDate;)Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "toString", "hashCode", MAAnalyticsSList.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/String;", "I", "getPricePerUnit", "getTotalPrice", "Ljava/time/LocalTime;", "getStartTime", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "getFacilityInfo", "Ljava/time/LocalDate;", "getDateOfReservation", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionOneClickAnalyticsPassThrough implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionOneClickAnalyticsPassThrough> CREATOR = new Creator();

    @Nullable
    private final LocalDate dateOfReservation;

    @Nullable
    private final OrionPaymentFacilityInfo facilityInfo;
    private final boolean isPrimaryIncluded;
    private final int partySize;

    @NotNull
    private final String pricePerUnit;

    @NotNull
    private final String productCategory;

    @NotNull
    private final String productCode;

    @Nullable
    private final LocalTime startTime;

    @Nullable
    private final String totalPrice;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionOneClickAnalyticsPassThrough> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionOneClickAnalyticsPassThrough createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionOneClickAnalyticsPassThrough(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), (LocalTime) parcel.readSerializable(), parcel.readInt() == 0 ? null : OrionPaymentFacilityInfo.CREATOR.createFromParcel(parcel), (LocalDate) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionOneClickAnalyticsPassThrough[] newArray(int i) {
            return new OrionOneClickAnalyticsPassThrough[i];
        }
    }

    public OrionOneClickAnalyticsPassThrough(boolean z, @NotNull String str, @NotNull String str2, int i, @NotNull String str3, @Nullable String str4, @Nullable LocalTime localTime, @Nullable OrionPaymentFacilityInfo orionPaymentFacilityInfo, @Nullable LocalDate localDate) {
        Intrinsics.checkNotNullParameter(str, "productCode");
        Intrinsics.checkNotNullParameter(str2, "productCategory");
        Intrinsics.checkNotNullParameter(str3, "pricePerUnit");
        this.isPrimaryIncluded = z;
        this.productCode = str;
        this.productCategory = str2;
        this.partySize = i;
        this.pricePerUnit = str3;
        this.totalPrice = str4;
        this.startTime = localTime;
        this.facilityInfo = orionPaymentFacilityInfo;
        this.dateOfReservation = localDate;
    }

    private final void addConversationVarForReservationDate(MAAnalyticsProductString.Builder builder, x xVar, LocalDate localDate) {
        if (localDate == null || xVar == null) {
            return;
        }
        builder.addConversionVar("eVar17=" + TimeExtensionsKt.toLocalDate(xVar).until(localDate, ChronoUnit.DAYS));
        builder.addConversionVar("eVar18=" + localDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final boolean getIsPrimaryIncluded() {
        return this.isPrimaryIncluded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final String getProductCategory() {
        return this.productCategory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final int getPartySize() {
        return this.partySize;
    }

    public static /* synthetic */ OrionOneClickAnalyticsPassThrough copy$default(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, boolean z, String str, String str2, int i, String str3, String str4, LocalTime localTime, OrionPaymentFacilityInfo orionPaymentFacilityInfo, LocalDate localDate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = orionOneClickAnalyticsPassThrough.isPrimaryIncluded;
        }
        if ((i2 & 2) != 0) {
            str = orionOneClickAnalyticsPassThrough.productCode;
        }
        if ((i2 & 4) != 0) {
            str2 = orionOneClickAnalyticsPassThrough.productCategory;
        }
        if ((i2 & 8) != 0) {
            i = orionOneClickAnalyticsPassThrough.partySize;
        }
        if ((i2 & 16) != 0) {
            str3 = orionOneClickAnalyticsPassThrough.pricePerUnit;
        }
        if ((i2 & 32) != 0) {
            str4 = orionOneClickAnalyticsPassThrough.totalPrice;
        }
        if ((i2 & 64) != 0) {
            localTime = orionOneClickAnalyticsPassThrough.startTime;
        }
        if ((i2 & 128) != 0) {
            orionPaymentFacilityInfo = orionOneClickAnalyticsPassThrough.facilityInfo;
        }
        if ((i2 & 256) != 0) {
            localDate = orionOneClickAnalyticsPassThrough.dateOfReservation;
        }
        OrionPaymentFacilityInfo orionPaymentFacilityInfo2 = orionPaymentFacilityInfo;
        LocalDate localDate2 = localDate;
        String str5 = str4;
        LocalTime localTime2 = localTime;
        String str6 = str3;
        String str7 = str2;
        return orionOneClickAnalyticsPassThrough.copy(z, str, str7, i, str6, str5, localTime2, orionPaymentFacilityInfo2, localDate2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEventsInformation$lambda$0(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionOneClickAnalyticsPassThrough.isPrimaryIncluded) {
            builder.addEvent("event140", "1");
        }
        if (orionOneClickAnalyticsPassThrough.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionOneClickAnalyticsPassThrough.toAnalyticsPriceFormat(orionOneClickAnalyticsPassThrough.pricePerUnit));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOfferExpiredProductString$lambda$0(final OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, x xVar, MAAnalyticsProductString.Builder builder) {
        OrionPaymentFacilityInfo orionPaymentFacilityInfo;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(MAAnalyticsEventString.INSTANCE.create(new Function1() { // from class: u00.g
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getOfferExpiredProductString$lambda$0$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        }));
        LocalTime localTime = orionOneClickAnalyticsPassThrough.startTime;
        if (localTime != null) {
            builder.addConversionVar("eVar101=:" + localTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern()));
        }
        builder.addConversionVar("eVar104=" + orionOneClickAnalyticsPassThrough.partySize);
        if (!Intrinsics.areEqual(orionOneClickAnalyticsPassThrough.productCategory, OrionPaymentAnalyticsConstants.VALUE_GPLUS_PRODUCT_CATEGORY) && (orionPaymentFacilityInfo = orionOneClickAnalyticsPassThrough.facilityInfo) != null) {
            builder.addConversionVar(AnalyticsExtensionsKt.getEVar36(orionPaymentFacilityInfo));
        }
        orionOneClickAnalyticsPassThrough.addConversationVarForReservationDate(builder, xVar, orionOneClickAnalyticsPassThrough.dateOfReservation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOfferExpiredProductString$lambda$0$0(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionOneClickAnalyticsPassThrough.isPrimaryIncluded) {
            builder.addEvent("event140", "1");
        }
        if (orionOneClickAnalyticsPassThrough.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionOneClickAnalyticsPassThrough.toAnalyticsPriceFormat(orionOneClickAnalyticsPassThrough.pricePerUnit));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPurchaseWithCardOnFileProductString$lambda$0(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, x xVar, MAAnalyticsProductString.Builder builder) {
        OrionPaymentFacilityInfo orionPaymentFacilityInfo;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(orionOneClickAnalyticsPassThrough.getEventsInformation());
        if (!Intrinsics.areEqual(orionOneClickAnalyticsPassThrough.productCategory, OrionPaymentAnalyticsConstants.VALUE_GPLUS_PRODUCT_CATEGORY) && (orionPaymentFacilityInfo = orionOneClickAnalyticsPassThrough.facilityInfo) != null) {
            builder.addConversionVar(AnalyticsExtensionsKt.getEVar36(orionPaymentFacilityInfo));
        }
        builder.addConversionVar("eVar104=" + orionOneClickAnalyticsPassThrough.partySize);
        orionOneClickAnalyticsPassThrough.addConversationVarForReservationDate(builder, xVar, orionOneClickAnalyticsPassThrough.dateOfReservation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPurchaseWithCardOnFileProductStringOntario$lambda$0(final OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, x xVar, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (orionOneClickAnalyticsPassThrough.facilityInfo != null && !Intrinsics.areEqual(orionOneClickAnalyticsPassThrough.productCategory, OrionPaymentAnalyticsConstants.VALUE_GPLUS_PRODUCT_CATEGORY)) {
            builder.addConversionVar(AnalyticsExtensionsKt.getEVar36(orionOneClickAnalyticsPassThrough.facilityInfo));
        }
        builder.addEvents(MAAnalyticsEventString.INSTANCE.create(new Function1() { // from class: u00.c
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductStringOntario$lambda$0$1(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        }));
        builder.addConversionVar("eVar104=" + orionOneClickAnalyticsPassThrough.partySize);
        orionOneClickAnalyticsPassThrough.addConversationVarForReservationDate(builder, xVar, orionOneClickAnalyticsPassThrough.dateOfReservation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPurchaseWithCardOnFileProductStringOntario$lambda$0$1(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionOneClickAnalyticsPassThrough.isPrimaryIncluded) {
            builder.addEvent("event140", "1");
        }
        if (orionOneClickAnalyticsPassThrough.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionOneClickAnalyticsPassThrough.toAnalyticsPriceFormat(orionOneClickAnalyticsPassThrough.pricePerUnit));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSavedBillingAddressProductString$lambda$0(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, String str, x xVar, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(orionOneClickAnalyticsPassThrough.getEventsInformation());
        builder.addConversionVar("eVar104=" + orionOneClickAnalyticsPassThrough.partySize);
        builder.addConversionVar("eVar15=" + str);
        orionOneClickAnalyticsPassThrough.addConversationVarForReservationDate(builder, xVar, orionOneClickAnalyticsPassThrough.dateOfReservation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getScreenLoadProductString$lambda$0(final OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, x xVar, MAAnalyticsProductString.Builder builder) {
        OrionPaymentFacilityInfo orionPaymentFacilityInfo;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(MAAnalyticsEventString.INSTANCE.create(new Function1() { // from class: u00.h
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getScreenLoadProductString$lambda$0$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        }));
        LocalTime localTime = orionOneClickAnalyticsPassThrough.startTime;
        if (localTime != null) {
            builder.addConversionVar("eVar101=:" + localTime.format(DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern()));
        }
        builder.addConversionVar("eVar104=" + orionOneClickAnalyticsPassThrough.partySize);
        if (!Intrinsics.areEqual(orionOneClickAnalyticsPassThrough.productCategory, OrionPaymentAnalyticsConstants.VALUE_GPLUS_PRODUCT_CATEGORY) && (orionPaymentFacilityInfo = orionOneClickAnalyticsPassThrough.facilityInfo) != null) {
            builder.addConversionVar(AnalyticsExtensionsKt.getEVar36(orionPaymentFacilityInfo));
        }
        orionOneClickAnalyticsPassThrough.addConversationVarForReservationDate(builder, xVar, orionOneClickAnalyticsPassThrough.dateOfReservation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getScreenLoadProductString$lambda$0$0(OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (orionOneClickAnalyticsPassThrough.isPrimaryIncluded) {
            builder.addEvent("event140", "1");
        }
        if (orionOneClickAnalyticsPassThrough.pricePerUnit.length() > 0) {
            builder.addEvent("event276", orionOneClickAnalyticsPassThrough.toAnalyticsPriceFormat(orionOneClickAnalyticsPassThrough.pricePerUnit));
        }
        return Unit.INSTANCE;
    }

    private final String toAnalyticsPriceFormat(String str) {
        String str2 = String.format(Locale.US, "%.02f", Arrays.copyOf(new Object[]{Float.valueOf(Float.parseFloat(StringsKt.replace$default(StringsKt.removePrefix(str, "$"), ",", MAAnalyticsSList.EMPTY, false, 4, (Object) null)))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionPaymentFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalDate getDateOfReservation() {
        return this.dateOfReservation;
    }

    @NotNull
    public final OrionOneClickAnalyticsPassThrough copy(boolean isPrimaryIncluded, @NotNull String productCode, @NotNull String productCategory, int partySize, @NotNull String pricePerUnit, @Nullable String totalPrice, @Nullable LocalTime startTime, @Nullable OrionPaymentFacilityInfo facilityInfo, @Nullable LocalDate dateOfReservation) {
        Intrinsics.checkNotNullParameter(productCode, "productCode");
        Intrinsics.checkNotNullParameter(productCategory, "productCategory");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        return new OrionOneClickAnalyticsPassThrough(isPrimaryIncluded, productCode, productCategory, partySize, pricePerUnit, totalPrice, startTime, facilityInfo, dateOfReservation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionOneClickAnalyticsPassThrough)) {
            return false;
        }
        OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough = (OrionOneClickAnalyticsPassThrough) other;
        return this.isPrimaryIncluded == orionOneClickAnalyticsPassThrough.isPrimaryIncluded && Intrinsics.areEqual(this.productCode, orionOneClickAnalyticsPassThrough.productCode) && Intrinsics.areEqual(this.productCategory, orionOneClickAnalyticsPassThrough.productCategory) && this.partySize == orionOneClickAnalyticsPassThrough.partySize && Intrinsics.areEqual(this.pricePerUnit, orionOneClickAnalyticsPassThrough.pricePerUnit) && Intrinsics.areEqual(this.totalPrice, orionOneClickAnalyticsPassThrough.totalPrice) && Intrinsics.areEqual(this.startTime, orionOneClickAnalyticsPassThrough.startTime) && Intrinsics.areEqual(this.facilityInfo, orionOneClickAnalyticsPassThrough.facilityInfo) && Intrinsics.areEqual(this.dateOfReservation, orionOneClickAnalyticsPassThrough.dateOfReservation);
    }

    @Nullable
    public final LocalDate getDateOfReservation() {
        return this.dateOfReservation;
    }

    @NotNull
    public final MAAnalyticsEventString getEventsInformation() {
        return MAAnalyticsEventString.INSTANCE.create(new Function1() { // from class: u00.f
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getEventsInformation$lambda$0(this.a, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Nullable
    public final OrionPaymentFacilityInfo getFacilityInfo() {
        return this.facilityInfo;
    }

    @NotNull
    public final String getOfferExpiredProductString(@Nullable String totalPrice, @Nullable final x time) {
        String analyticsPriceFormat;
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.INSTANCE;
        String str = this.productCode;
        int i = this.partySize;
        String str2 = this.productCategory;
        if (totalPrice == null || (analyticsPriceFormat = toAnalyticsPriceFormat(totalPrice)) == null) {
            analyticsPriceFormat = "0.00";
        }
        return companion.createProductString(str2, str, i, analyticsPriceFormat, new Function1() { // from class: u00.a
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getOfferExpiredProductString$lambda$0(this.a, time, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @NotNull
    public final String getPaymentFailureProductString(float totalPrice, @Nullable x time) {
        return getPurchaseWithCardOnFileProductString(totalPrice, time);
    }

    @NotNull
    public final String getPricePerUnit() {
        return this.pricePerUnit;
    }

    @NotNull
    public final String getPurchaseWithCardOnFileProductString(float totalPrice, @Nullable final x time) {
        return MAAnalyticsProductString.INSTANCE.createProductString(this.productCategory, this.productCode, this.partySize, toAnalyticsPriceFormat(totalPrice), new Function1() { // from class: u00.i
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductString$lambda$0(this.a, time, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @NotNull
    public final String getPurchaseWithCardOnFileProductStringOntario(float totalPrice, @Nullable final x time) {
        return MAAnalyticsProductString.INSTANCE.createProductString(this.productCategory, this.productCode, this.partySize, toAnalyticsPriceFormat(totalPrice), new Function1() { // from class: u00.b
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getPurchaseWithCardOnFileProductStringOntario$lambda$0(this.a, time, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @NotNull
    public final String getSavedBillingAddressProductString(@Nullable final x time, @NotNull final String reservationNumber) {
        Intrinsics.checkNotNullParameter(reservationNumber, "reservationNumber");
        return MAAnalyticsProductString.INSTANCE.createProductString(this.productCategory, this.productCode, 0, MAAnalyticsSList.EMPTY, new Function1() { // from class: u00.d
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getSavedBillingAddressProductString$lambda$0(this.a, reservationNumber, time, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @NotNull
    public final String getScreenLoadProductString(@Nullable String totalPrice, @Nullable final x time) {
        String analyticsPriceFormat;
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.INSTANCE;
        String str = this.productCode;
        int i = this.partySize;
        String str2 = this.productCategory;
        if (totalPrice == null || (analyticsPriceFormat = toAnalyticsPriceFormat(totalPrice)) == null) {
            analyticsPriceFormat = "0.00";
        }
        return companion.createProductString(str2, str, i, analyticsPriceFormat, new Function1() { // from class: u00.e
            public final Object invoke(Object obj) {
                return OrionOneClickAnalyticsPassThrough.getScreenLoadProductString$lambda$0(this.a, time, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @Nullable
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final String getTotalPrice() {
        return this.totalPrice;
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isPrimaryIncluded) * 31) + this.productCode.hashCode()) * 31) + this.productCategory.hashCode()) * 31) + Integer.hashCode(this.partySize)) * 31) + this.pricePerUnit.hashCode()) * 31;
        String str = this.totalPrice;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalTime localTime = this.startTime;
        int iHashCode3 = (iHashCode2 + (localTime == null ? 0 : localTime.hashCode())) * 31;
        OrionPaymentFacilityInfo orionPaymentFacilityInfo = this.facilityInfo;
        int iHashCode4 = (iHashCode3 + (orionPaymentFacilityInfo == null ? 0 : orionPaymentFacilityInfo.hashCode())) * 31;
        LocalDate localDate = this.dateOfReservation;
        return iHashCode4 + (localDate != null ? localDate.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionOneClickAnalyticsPassThrough(isPrimaryIncluded=" + this.isPrimaryIncluded + ", productCode=" + this.productCode + ", productCategory=" + this.productCategory + ", partySize=" + this.partySize + ", pricePerUnit=" + this.pricePerUnit + ", totalPrice=" + this.totalPrice + ", startTime=" + this.startTime + ", facilityInfo=" + this.facilityInfo + ", dateOfReservation=" + this.dateOfReservation + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isPrimaryIncluded ? 1 : 0);
        dest.writeString(this.productCode);
        dest.writeString(this.productCategory);
        dest.writeInt(this.partySize);
        dest.writeString(this.pricePerUnit);
        dest.writeString(this.totalPrice);
        dest.writeSerializable(this.startTime);
        OrionPaymentFacilityInfo orionPaymentFacilityInfo = this.facilityInfo;
        if (orionPaymentFacilityInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionPaymentFacilityInfo.writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.dateOfReservation);
    }

    private final String toAnalyticsPriceFormat(float f) {
        String str = String.format(Locale.US, "%.02f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public /* synthetic */ OrionOneClickAnalyticsPassThrough(boolean z, String str, String str2, int i, String str3, String str4, LocalTime localTime, OrionPaymentFacilityInfo orionPaymentFacilityInfo, LocalDate localDate, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, i, str3, (i2 & 32) != 0 ? null : str4, (i2 & 64) != 0 ? null : localTime, (i2 & 128) != 0 ? null : orionPaymentFacilityInfo, (i2 & 256) != 0 ? null : localDate);
    }
}
