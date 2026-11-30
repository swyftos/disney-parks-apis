package com.disney.wdpro.locationservices.location_regions.domain.common;

import androidx.lifecycle.r0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.commons.DeviceTime;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a+\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\t\u001a\u00020\b\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a^\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u000b*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00010\fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a^\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00020\u0001\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0013\"\u0004\b\u0002\u0010\u0014*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00020\f¢\u0006\u0004\b\u0015\u0010\u0012\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001aL\u0010\u0011\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0002\"\u0004\b\u0001\u0010\u000b*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001a2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00010\f¢\u0006\u0004\b\u0011\u0010\u001d\u001a3\u0010\"\u001a\u00020 \"\b\b\u0000\u0010\u0000*\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u00020\u0017\"\b\b\u0000\u0010\u0000*\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001a¢\u0006\u0004\b$\u0010%\u001a%\u0010'\u001a\u0004\u0018\u00010&\"\b\b\u0000\u0010\u0000*\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001a¢\u0006\u0004\b'\u0010(\")\u0010+\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u00018F¢\u0006\u0006\u001a\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006,"}, d2 = {"T", "Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "fallback", "successOr", "(Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/lifecycle/r0;", "liveData", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "updateOnSuccess", "(Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;Landroidx/lifecycle/r0;)V", "R", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "transform", "map", "(Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "E", "NE", "mapError", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isSuccess2XX", "(I)Z", "Lcom/disney/wdpro/httpclient/f0;", "toResult", "(Lcom/disney/wdpro/httpclient/f0;)Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;", "(Lcom/disney/wdpro/httpclient/f0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;", "deviceTime", "Ljava/util/Date;", "fallbackDate", "get2xxServerDateTime", "(Lcom/disney/wdpro/httpclient/f0;Lcom/disney/wdpro/locationservices/location_regions/commons/DeviceTime;Ljava/util/Date;)Ljava/util/Date;", "isSuccessful", "(Lcom/disney/wdpro/httpclient/f0;)Z", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getErrorMessage", "(Lcom/disney/wdpro/httpclient/f0;)Ljava/lang/String;", "getData", "(Lcom/disney/wdpro/locationservices/location_regions/domain/common/Result;)Ljava/lang/Object;", "data", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ResultKt {
    @NotNull
    public static final <T> Date get2xxServerDateTime(@NotNull f0<T> f0Var, @NotNull DeviceTime deviceTime, @NotNull Date date) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Intrinsics.checkNotNullParameter(deviceTime, "deviceTime");
        Intrinsics.checkNotNullParameter(date, "fallbackDate");
        SimpleDateFormat serviceDayInWeekDateTimeUTCFormatter = deviceTime.getServiceDayInWeekDateTimeUTCFormatter();
        if (isSuccess2XX(f0Var.d())) {
            List list = (List) f0Var.b().get("Date");
            String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
            try {
                if (str == null) {
                    throw new IllegalStateException("Timestamp from header is NULL!");
                }
                Date date2 = serviceDayInWeekDateTimeUTCFormatter.parse(str);
                Intrinsics.checkNotNull(date2);
                return date2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return date;
    }

    @Nullable
    public static final <T> T getData(@NotNull Result<? extends T, ? extends Object> result) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Result.Success success = result instanceof Result.Success ? (Result.Success) result : null;
        if (success != null) {
            return (T) success.getData();
        }
        return null;
    }

    @Nullable
    public static final <T> String getErrorMessage(@NotNull f0<T> f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        if (isSuccess2XX(f0Var.d())) {
            return null;
        }
        return new NetworkStatusException(f0Var.d(), null, 2, null).getMessage();
    }

    private static final boolean isSuccess2XX(int i) {
        return 200 <= i && i < 300;
    }

    public static final <T> boolean isSuccessful(@NotNull f0<T> f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        return isSuccess2XX(f0Var.d());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final <T, R> Result<R, Object> map(@NotNull Result<? extends T, ? extends Object> result, @NotNull Function1<? super T, ? extends R> function1) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        if (result instanceof Result.Success) {
            return new Result.Success(function1.invoke(((Result.Success) result).getData()));
        }
        if (result instanceof Result.Error) {
            return new Result.Error(((Result.Error) result).getError());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final <R, E, NE> Result<R, NE> mapError(@NotNull Result<? extends R, ? extends E> result, @NotNull Function1<? super E, ? extends NE> function1) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        if (result instanceof Result.Success) {
            return new Result.Success(((Result.Success) result).getData());
        }
        if (result instanceof Result.Error) {
            return new Result.Error(function1.invoke(((Result.Error) result).getError()));
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final <T> T successOr(@NotNull Result<? extends T, ? extends Object> result, T t) {
        T t2;
        Intrinsics.checkNotNullParameter(result, "<this>");
        Result.Success success = result instanceof Result.Success ? (Result.Success) result : null;
        return (success == null || (t2 = (T) success.getData()) == null) ? t : t2;
    }

    @NotNull
    public static final <T> Result<T, Object> toResult(@NotNull f0<T> f0Var) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Object objC = f0Var.c();
        if (objC != null) {
            return isSuccess2XX(f0Var.d()) ? new Result.Success(objC) : new Result.Error(new NetworkStatusException(f0Var.d(), null, 2, null));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final /* synthetic */ <T> void updateOnSuccess(Result<? extends T, ? extends Object> result, r0<T> r0Var) {
        Intrinsics.checkNotNullParameter(result, "<this>");
        Intrinsics.checkNotNullParameter(r0Var, "liveData");
        if (result instanceof Result.Success) {
            r0Var.setValue(((Result.Success) result).getData());
        }
    }

    public static final <T, R> R map(@NotNull f0<T> f0Var, @NotNull Function1<? super T, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Intrinsics.checkNotNullParameter(function1, "transform");
        Object objC = f0Var.c();
        if (objC != null) {
            return (R) function1.invoke(objC);
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
