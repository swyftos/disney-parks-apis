package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case;

import ct.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a;", "", "<init>", "()V", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a;", "", "vid", "Llt/a;", "hub", "Lct/f;", "deviceStatus", "<init>", "(Ljava/lang/String;Llt/a;Lct/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "Llt/a;", "b", "()Llt/a;", "Lct/f;", "a", "()Lct/f;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Connected extends a {
        public static final int $stable = 8;

        @NotNull
        private final f deviceStatus;

        @NotNull
        private final lt.a hub;

        @NotNull
        private final String vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(@NotNull String str, @NotNull lt.a aVar, @NotNull f fVar) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(aVar, "hub");
            Intrinsics.checkNotNullParameter(fVar, "deviceStatus");
            this.vid = str;
            this.hub = aVar;
            this.deviceStatus = fVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final f getDeviceStatus() {
            return this.deviceStatus;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final lt.a getHub() {
            return this.hub;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Connected)) {
                return false;
            }
            Connected connected = (Connected) other;
            return Intrinsics.areEqual(this.vid, connected.vid) && Intrinsics.areEqual(this.hub, connected.hub) && Intrinsics.areEqual(this.deviceStatus, connected.deviceStatus);
        }

        public int hashCode() {
            return (((this.vid.hashCode() * 31) + this.hub.hashCode()) * 31) + this.deviceStatus.hashCode();
        }

        @NotNull
        public String toString() {
            return "Connected(vid=" + this.vid + ", hub=" + this.hub + ", deviceStatus=" + this.deviceStatus + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a$b, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a;", "", "vid", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVid", "Ljava/lang/Exception;", "a", "()Ljava/lang/Exception;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotConnected extends a {
        public static final int $stable = 8;

        @NotNull
        private final Exception exception;

        @NotNull
        private final String vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotConnected(@NotNull String str, @NotNull Exception exc) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(exc, "exception");
            this.vid = str;
            this.exception = exc;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotConnected)) {
                return false;
            }
            NotConnected notConnected = (NotConnected) other;
            return Intrinsics.areEqual(this.vid, notConnected.vid) && Intrinsics.areEqual(this.exception, notConnected.exception);
        }

        public int hashCode() {
            return (this.vid.hashCode() * 31) + this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotConnected(vid=" + this.vid + ", exception=" + this.exception + ")";
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private a() {
    }
}
