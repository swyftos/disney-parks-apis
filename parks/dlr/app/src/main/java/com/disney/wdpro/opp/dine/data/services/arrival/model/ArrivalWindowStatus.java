package com.disney.wdpro.opp.dine.data.services.arrival.model;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Retention(RetentionPolicy.SOURCE)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowStatus;", "", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@kotlin.annotation.Retention(AnnotationRetention.SOURCE)
public @interface ArrivalWindowStatus {

    @NotNull
    public static final String AVAILABLE = "AVAILABLE";

    @NotNull
    public static final String BOOKED = "BOOKED";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String FREEZE = "FREEZE";

    @NotNull
    public static final String FULFILL = "FULFILL";

    @NotNull
    public static final String UNAVAILABLE = "UNAVAILABLE";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowStatus$Companion;", "", "<init>", "()V", "AVAILABLE", "", "UNAVAILABLE", "FREEZE", "BOOKED", "FULFILL", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String AVAILABLE = "AVAILABLE";

        @NotNull
        public static final String BOOKED = "BOOKED";

        @NotNull
        public static final String FREEZE = "FREEZE";

        @NotNull
        public static final String FULFILL = "FULFILL";

        @NotNull
        public static final String UNAVAILABLE = "UNAVAILABLE";

        private Companion() {
        }
    }
}
