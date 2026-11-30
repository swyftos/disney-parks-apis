package com.disney.wdpro.facility.model;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facility/model/OperatingStatus;", "", SelfEncodeViewModel.ENCODE_STATUS, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "RESERVATION_ONLY", "CAPACITY", "CLOSED", "CLOSED_FOR_REFURBISHMENT", "CLOSED_FOR_PRIVATE_EVENT", "TEMPORARILY_CLOSED", "SEE_TIMES_GUIDE", "RENEWAL", "COMING_SOON", "MULTIPLE_SCHEDULES", "VIRTUAL_QUEUE", "OPEN", "Companion", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OperatingStatus {
    RESERVATION_ONLY("reservationOnly"),
    CAPACITY("capacity"),
    CLOSED("closed"),
    CLOSED_FOR_REFURBISHMENT("closedForRefurbishment"),
    CLOSED_FOR_PRIVATE_EVENT("closedForPrivateEvent"),
    TEMPORARILY_CLOSED("temporarilyClosed"),
    SEE_TIMES_GUIDE("seeTimesGuide"),
    RENEWAL("renewal"),
    COMING_SOON("comingSoon"),
    MULTIPLE_SCHEDULES("multipleSchedules"),
    VIRTUAL_QUEUE("virtualQueue"),
    OPEN("open");


    @NotNull
    private final String status;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facility/model/OperatingStatus$Companion;", "", "<init>", "()V", "findByType", "Lcom/disney/wdpro/facility/model/OperatingStatus;", SelfEncodeViewModel.ENCODE_STATUS, "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OperatingStatus findByType(@NotNull String status) {
            Intrinsics.checkNotNullParameter(status, SelfEncodeViewModel.ENCODE_STATUS);
            for (OperatingStatus operatingStatus : OperatingStatus.values()) {
                if (Intrinsics.areEqual(operatingStatus.getStatus(), status)) {
                    return operatingStatus;
                }
            }
            return OperatingStatus.OPEN;
        }

        private Companion() {
        }
    }

    OperatingStatus(String str) {
        this.status = str;
    }

    @NotNull
    public static EnumEntries<OperatingStatus> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }
}
