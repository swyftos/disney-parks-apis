package com.disney.wdpro.dine.service.manager.error;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/error/UnknownErrorMessageHandler;", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageHandler;", "errorMessageProvider", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;", "<init>", "(Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;)V", "handle", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "exception", "", "bookingFlow", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UnknownErrorMessageHandler extends ErrorMessageHandler {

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnknownErrorMessageHandler(@NotNull ErrorMessageProvider errorMessageProvider) {
        super(errorMessageProvider);
        Intrinsics.checkNotNullParameter(errorMessageProvider, "errorMessageProvider");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dine.service.manager.error.ErrorMessageHandler
    @NotNull
    public ErrorMessage handle(@NotNull Throwable exception, @NotNull BookingErrorMessageHandler.BookingFlow bookingFlow) throws NoWhenBranchMatchedException {
        BookingApiErrorType bookingApiErrorType;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(bookingFlow, "bookingFlow");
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
        ErrorMessage message = getMessage(bookingApiErrorType);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(String.format(ErrorMessageHandler.GENERAL_ERROR_LOG_FORMAT, Arrays.copyOf(new Object[]{"Unknown", exception.toString(), exception.getMessage()}, 3)), "format(...)");
        return message;
    }
}
