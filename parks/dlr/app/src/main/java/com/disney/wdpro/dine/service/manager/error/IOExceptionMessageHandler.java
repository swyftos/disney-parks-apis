package com.disney.wdpro.dine.service.manager.error;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/error/IOExceptionMessageHandler;", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageHandler;", "errorMessageProvider", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;", "<init>", "(Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;)V", "handle", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "exception", "", "bookingFlow", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IOExceptionMessageHandler extends ErrorMessageHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IOExceptionMessageHandler(@NotNull ErrorMessageProvider errorMessageProvider) {
        super(errorMessageProvider);
        Intrinsics.checkNotNullParameter(errorMessageProvider, "errorMessageProvider");
    }

    @Override // com.disney.wdpro.dine.service.manager.error.ErrorMessageHandler
    @NotNull
    public ErrorMessage handle(@NotNull Throwable exception, @NotNull BookingErrorMessageHandler.BookingFlow bookingFlow) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(bookingFlow, "bookingFlow");
        ErrorMessage message = getMessage(BookingApiErrorType.CONNECTION_ISSUE);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(String.format(ErrorMessageHandler.GENERAL_ERROR_LOG_FORMAT, Arrays.copyOf(new Object[]{"IO", exception.toString(), exception.getMessage()}, 3)), "format(...)");
        return message;
    }
}
