package com.disney.wdpro.dine.service.manager.error;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.httpclient.e;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.j0;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001)B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R$\u0010'\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030&\u0012\u0004\u0012\u00020\f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;", "errorMessageProvider", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;)V", "", "exception", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageHandler;", "getErrorHandler", "(Ljava/lang/Throwable;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageHandler;", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "errorMessage", "", "formattedTime", "Lcom/disney/wdpro/dine/model/DineTime;", "dineTime", "appendTime", "(Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;", "bookingFlow", "processError", "(Ljava/lang/Throwable;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/dine/service/manager/error/BookingApiErrorType;", DineCrashHelper.DINE_ERROR_TYPE, "getMessage", "(Lcom/disney/wdpro/dine/service/manager/error/BookingApiErrorType;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Lcom/disney/wdpro/httpclient/i0$a;", "error", "(Lcom/disney/wdpro/httpclient/i0$a;Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;)Lcom/disney/wdpro/dine/service/manager/error/ErrorMessage;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/dine/service/manager/error/ErrorMessageProvider;", "", "Ljava/lang/Class;", "errorHandlerMap", "Ljava/util/Map;", "BookingFlow", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingErrorMessageHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingErrorMessageHandler.kt\ncom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,70:1\n1#2:71\n*E\n"})
public final class BookingErrorMessageHandler {

    @NotNull
    private final Context context;

    @NotNull
    private final Map<Class<?>, ErrorMessageHandler> errorHandlerMap;

    @NotNull
    private final ErrorMessageProvider errorMessageProvider;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/error/BookingErrorMessageHandler$BookingFlow;", "", "<init>", "(Ljava/lang/String;I)V", "NEW_BOOKING_CREATE_ORDER", "MODS_CREATE_ORDER", "DINNER_SHOW_CREATE_ORDER", "NEW_BOOKING_SUBMIT", "MODS_SUBMIT", "DINNER_SHOW_SUBMIT", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum BookingFlow {
        NEW_BOOKING_CREATE_ORDER,
        MODS_CREATE_ORDER,
        DINNER_SHOW_CREATE_ORDER,
        NEW_BOOKING_SUBMIT,
        MODS_SUBMIT,
        DINNER_SHOW_SUBMIT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<BookingFlow> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public BookingErrorMessageHandler(@NotNull Context context, @NotNull x xVar, @NotNull ErrorMessageProvider errorMessageProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        Intrinsics.checkNotNullParameter(errorMessageProvider, "errorMessageProvider");
        this.context = context;
        this.time = xVar;
        this.errorMessageProvider = errorMessageProvider;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.errorHandlerMap = linkedHashMap;
        linkedHashMap.put(j0.class, new UnSuccessStatusExceptionMessageHandler(errorMessageProvider));
        linkedHashMap.put(IOException.class, new IOExceptionMessageHandler(errorMessageProvider));
        linkedHashMap.put(ConnectException.class, new IOExceptionMessageHandler(errorMessageProvider));
        linkedHashMap.put(UnknownHostException.class, new IOExceptionMessageHandler(errorMessageProvider));
        linkedHashMap.put(SocketTimeoutException.class, new IOExceptionMessageHandler(errorMessageProvider));
        linkedHashMap.put(SocketException.class, new IOExceptionMessageHandler(errorMessageProvider));
        linkedHashMap.put(e.a.class, new IOExceptionMessageHandler(errorMessageProvider));
    }

    private final ErrorMessage appendTime(ErrorMessage errorMessage, String formattedTime, DineTime dineTime) {
        String body = errorMessage.getBody();
        if (body != null && !StringsKt.contains$default((CharSequence) body, (CharSequence) "%", false, 2, (Object) null)) {
            return errorMessage;
        }
        if (formattedTime == null && dineTime == null) {
            return errorMessage;
        }
        if (formattedTime == null) {
            formattedTime = dineTime != null ? dineTime.getFormattedTime(this.context, this.time) : null;
        }
        String title = errorMessage.getTitle();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(errorMessage.getBody(), Arrays.copyOf(new Object[]{formattedTime}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return new ErrorMessage(title, str);
    }

    private final ErrorMessageHandler getErrorHandler(Throwable exception) {
        ErrorMessageHandler errorMessageHandler = this.errorHandlerMap.get(exception.getClass());
        return errorMessageHandler == null ? new UnknownErrorMessageHandler(this.errorMessageProvider) : errorMessageHandler;
    }

    public static /* synthetic */ ErrorMessage getMessage$default(BookingErrorMessageHandler bookingErrorMessageHandler, BookingApiErrorType bookingApiErrorType, String str, DineTime dineTime, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            dineTime = null;
        }
        return bookingErrorMessageHandler.getMessage(bookingApiErrorType, str, dineTime);
    }

    public static /* synthetic */ ErrorMessage processError$default(BookingErrorMessageHandler bookingErrorMessageHandler, Throwable th, BookingFlow bookingFlow, String str, DineTime dineTime, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            dineTime = null;
        }
        return bookingErrorMessageHandler.processError(th, bookingFlow, str, dineTime);
    }

    @NotNull
    public final ErrorMessage getMessage(@NotNull BookingApiErrorType errorType, @Nullable String formattedTime, @Nullable DineTime dineTime) {
        Intrinsics.checkNotNullParameter(errorType, DineCrashHelper.DINE_ERROR_TYPE);
        return appendTime(new UnknownErrorMessageHandler(this.errorMessageProvider).getMessage(errorType), formattedTime, dineTime);
    }

    @NotNull
    public final ErrorMessage processError(@NotNull Throwable exception, @NotNull BookingFlow bookingFlow, @Nullable String formattedTime, @Nullable DineTime dineTime) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(bookingFlow, "bookingFlow");
        return appendTime(getErrorHandler(exception).handle(exception, bookingFlow), formattedTime, dineTime);
    }

    @NotNull
    public final ErrorMessage getMessage(@NotNull i0.a error, @NotNull BookingFlow bookingFlow) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(bookingFlow, "bookingFlow");
        return new UnknownErrorMessageHandler(this.errorMessageProvider).getMessage(error, bookingFlow);
    }
}
