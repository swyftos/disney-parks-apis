package com.disney.wdpro.dine.service.manager.error;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.i0;
import java.util.EnumMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0013R\"\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageHandler;", "", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;", "errorMessageProvider", "<init>", "(Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;)V", "", "exception", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;", "bookingFlow", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "handle", "(Ljava/lang/Throwable;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/dine/service/manager/error/BookingApiErrorType;", DineCrashHelper.DINE_ERROR_TYPE, "getMessage", "(Lcom/disney/wdpro/dine/service/manager/error/BookingApiErrorType;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/httpclient/i0$a;", "serverError", "(Lcom/disney/wdpro/httpclient/i0$a;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Ljava/util/EnumMap;", "messageMap", "Ljava/util/EnumMap;", "", "", "serviceErrorCodeToBookingErrorType", "Ljava/util/Map;", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ErrorMessageHandler {

    @NotNull
    public static final String GENERAL_ERROR_LOG_FORMAT = "Error %s: DineBooking() - Exception: %s - Exception Message: %s";

    @NotNull
    private EnumMap<BookingApiErrorType, ErrorMessage> messageMap;

    @NotNull
    private final Map<String, BookingApiErrorType> serviceErrorCodeToBookingErrorType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BookingErrorMessageHandler.BookingFlow.values().length];
            try {
                iArr[BookingErrorMessageHandler.BookingFlow.NEW_BOOKING_CREATE_ORDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BookingErrorMessageHandler.BookingFlow.MODS_CREATE_ORDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BookingErrorMessageHandler.BookingFlow.DINNER_SHOW_CREATE_ORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BookingErrorMessageHandler.BookingFlow.NEW_BOOKING_SUBMIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BookingErrorMessageHandler.BookingFlow.MODS_SUBMIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BookingErrorMessageHandler.BookingFlow.DINNER_SHOW_SUBMIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ErrorMessageHandler(@NotNull ErrorMessageProvider errorMessageProvider) {
        Intrinsics.checkNotNullParameter(errorMessageProvider, "errorMessageProvider");
        this.messageMap = errorMessageProvider.getBookingErrorMessage();
        this.serviceErrorCodeToBookingErrorType = errorMessageProvider.createServiceErrorCodeToBookingErrorType();
    }

    @NotNull
    public final ErrorMessage getMessage(@NotNull BookingApiErrorType errorType) {
        Intrinsics.checkNotNullParameter(errorType, DineCrashHelper.DINE_ERROR_TYPE);
        ErrorMessage errorMessage = this.messageMap.get(errorType);
        Intrinsics.checkNotNull(errorMessage);
        return errorMessage;
    }

    @NotNull
    public abstract ErrorMessage handle(@NotNull Throwable exception, @NotNull BookingErrorMessageHandler.BookingFlow bookingFlow);

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final ErrorMessage getMessage(@NotNull i0.a serverError, @NotNull BookingErrorMessageHandler.BookingFlow bookingFlow) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(serverError, "serverError");
        Intrinsics.checkNotNullParameter(bookingFlow, "bookingFlow");
        String str = bookingFlow == BookingErrorMessageHandler.BookingFlow.DINNER_SHOW_CREATE_ORDER ? "DINNER_SHOW_CREATE_ORDER" : "";
        BookingApiErrorType bookingApiErrorType = this.serviceErrorCodeToBookingErrorType.get(serverError.getSystemErrorCode() + str);
        if (bookingApiErrorType == null) {
            switch (WhenMappings.$EnumSwitchMapping$0[bookingFlow.ordinal()]) {
                case 1:
                    bookingApiErrorType = BookingApiErrorType.UNKNOWN_NEW_BOOKING_CREATE_ORDER_ERROR;
                    break;
                case 2:
                    bookingApiErrorType = BookingApiErrorType.UNKNOWN_MODS_CREATE_ORDER_ERROR;
                    break;
                case 3:
                    bookingApiErrorType = BookingApiErrorType.UNKNOWN_DINNER_SHOW_CREATE_ORDER_ERROR;
                    break;
                case 4:
                case RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT /* 5 */:
                case RecyclerViewConstants.PRICE_CHANGE_DESCRIPTION_ITEM /* 6 */:
                    bookingApiErrorType = BookingApiErrorType.INVALID_TX_BOOK_RESPONSE;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return getMessage(bookingApiErrorType);
    }
}
