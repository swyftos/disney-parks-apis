package com.disney.wdpro.opp.dine.data.services.arrival.model;

import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowError;", "Lcom/disney/wdpro/httpclient/h0;", "<init>", "()V", "", "Lcom/disney/wdpro/httpclient/h0$a;", "getErrors", "()Ljava/util/List;", "", "getErrorMessage", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowError$Error;", "error", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowError$Error;", "getError", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowError$Error;", "", "errorDetail", "Ljava/lang/Object;", "getErrorDetail", "()Ljava/lang/Object;", "Error", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArrivalWindowError implements h0 {
    public static final int $stable = 8;

    @Nullable
    private final Error error;

    @Nullable
    private final Object errorDetail;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowError$Error;", "", "<init>", "()V", "code", "", "getCode", "()Ljava/lang/String;", "description", "getDescription", OrionCommonAnalyticsConstants.KEY_STATUS, "getStatus", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error {
        public static final int $stable = 0;

        @Nullable
        private final String code;

        @Nullable
        private final String description;

        @Nullable
        private final String status;

        @Nullable
        public final String getCode() {
            return this.code;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }
    }

    @Nullable
    public final Error getError() {
        return this.error;
    }

    @Nullable
    public final Object getErrorDetail() {
        return this.errorDetail;
    }

    @NotNull
    public String getErrorMessage() {
        return "";
    }

    @NotNull
    public List<h0.a> getErrors() {
        return new ArrayList(0);
    }
}
