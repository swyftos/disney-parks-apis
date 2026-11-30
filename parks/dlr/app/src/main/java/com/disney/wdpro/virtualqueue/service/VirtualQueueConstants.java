package com.disney.wdpro.virtualqueue.service;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/VirtualQueueConstants;", "", "<init>", "()V", "Companion", "Header", "Path", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String REGION_VIRTUAL_QUEUE = "virtual-queue-cache";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/VirtualQueueConstants$Header;", "", "<init>", "()V", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Header {
        public static final int $stable = 0;

        @NotNull
        public static final String CACHE_CONTROL_KEY = "Cache-Control";

        @NotNull
        public static final String CACHE_CONTROL_NO_CACHE_VALUE = "no-cache, max-age=0";

        @NotNull
        public static final String NETWORK_HEADER_WIFI = "WIFI";

        @NotNull
        public static final String VQ_GEOLOCATION_KEY = "X-VQ-Geolocation-Current-Regions";

        @NotNull
        public static final String VQ_GUEST_ACTIVE_NETWORK_KEY = "X-VQ-Guest-Active-Network";

        @NotNull
        public static final String VQ_GUEST_APP_VERSION_KEY = "X-VQ-Guest-App-Version";

        @NotNull
        public static final String VQ_HIDDEN_QUEUE_SECRET_KEY = "X-VQ-Test-Visibility-Secret";

        @NotNull
        public static final String VQ_SWID_KEY = "x-user-id";
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/VirtualQueueConstants$Path;", "", "<init>", "()V", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Path {
        public static final int $stable = 0;

        @NotNull
        public static final String PATH_GET_LINKED_GUESTS = "guest/getLinkedGuests";

        @NotNull
        public static final String PATH_GET_MY_DAY = "merlin/getMyDay";

        @NotNull
        public static final String PATH_GET_POSITIONS = "guest/getPositions";

        @NotNull
        public static final String PATH_GET_QUEUES = "guest/getQueues";

        @NotNull
        public static final String PATH_JOIN_QUEUE = "guest/joinQueue";

        @NotNull
        public static final String PATH_LEAVE_QUEUE = "guest/leaveQueue";

        @NotNull
        public static final String PATH_UPDATE_ANONYMOUS_PARTY_SIZE = "guest/updateAnonymousPartySize";
    }
}
