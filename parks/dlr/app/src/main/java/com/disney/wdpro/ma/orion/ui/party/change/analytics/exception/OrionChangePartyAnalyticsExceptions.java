package com.disney.wdpro.ma.orion.ui.party.change.analytics.exception;

import com.disney.wdpro.analytics.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/exception/OrionChangePartyAnalyticsExceptions;", "", "Lcom/disney/wdpro/analytics/o;", "", "callingClass", "", "recordNullOrionDataForChangePartyAnalytics", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;)V", "OrionDataForChangePartyAnalyticsException", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionChangePartyAnalyticsExceptions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void recordNullOrionDataForChangePartyAnalytics(@NotNull OrionChangePartyAnalyticsExceptions orionChangePartyAnalyticsExceptions, @NotNull o oVar, @NotNull String str) {
            Intrinsics.checkNotNullParameter(oVar, "$receiver");
            Intrinsics.checkNotNullParameter(str, "callingClass");
            OrionChangePartyAnalyticsExceptions.super.recordNullOrionDataForChangePartyAnalytics(oVar, str);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/exception/OrionChangePartyAnalyticsExceptions$OrionDataForChangePartyAnalyticsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "callingClass", "", "<init>", "(Ljava/lang/String;)V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class OrionDataForChangePartyAnalyticsException extends Exception {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrionDataForChangePartyAnalyticsException(@NotNull String str) {
            super(str + " should not have a NULL OrionDataForChangePartyAnalytics!");
            Intrinsics.checkNotNullParameter(str, "callingClass");
        }
    }

    default void recordNullOrionDataForChangePartyAnalytics(@NotNull o oVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        oVar.recordHandledException(new OrionDataForChangePartyAnalyticsException(str));
    }
}
