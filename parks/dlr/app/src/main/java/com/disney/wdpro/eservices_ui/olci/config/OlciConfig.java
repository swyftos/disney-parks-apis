package com.disney.wdpro.eservices_ui.olci.config;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fRI\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig;", "", "Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig$Builder;)V", "Lcom/disney/wdpro/aligator/c;", "navigator", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "finishOLCIFlow", "(Lcom/disney/wdpro/aligator/c;Ljava/lang/String;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "finishOlciSteps", "Lkotlin/jvm/functions/Function2;", "getFinishOlciSteps", "()Lkotlin/jvm/functions/Function2;", "Builder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OlciConfig {
    public static final int $stable = 0;

    @NotNull
    private final Function2<c, String, Unit> finishOlciSteps;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BA\u00128\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fRI\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig$Builder;", "", "Lkotlin/Function2;", "Lcom/disney/wdpro/aligator/c;", "Lkotlin/ParameterName;", "name", "navigator", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "", "finishOlciSteps", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig;", "build", "()Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig;", "Lkotlin/jvm/functions/Function2;", "getFinishOlciSteps", "()Lkotlin/jvm/functions/Function2;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 0;

        @NotNull
        private final Function2<c, String, Unit> finishOlciSteps;

        public Builder(@NotNull Function2<? super c, ? super String, Unit> function2) {
            Intrinsics.checkNotNullParameter(function2, "finishOlciSteps");
            this.finishOlciSteps = function2;
        }

        @NotNull
        public final OlciConfig build() {
            return new OlciConfig(this);
        }

        @NotNull
        public final Function2<c, String, Unit> getFinishOlciSteps() {
            return this.finishOlciSteps;
        }
    }

    public OlciConfig(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.finishOlciSteps = builder.getFinishOlciSteps();
    }

    public final void finishOLCIFlow(@NotNull c navigator, @Nullable String reservationNumber) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.finishOlciSteps.invoke(navigator, reservationNumber);
    }

    @NotNull
    public final Function2<c, String, Unit> getFinishOlciSteps() {
        return this.finishOlciSteps;
    }
}
