package com.disney.wdpro.dash.dash_secure;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u0018\u0019J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/d0;", "T", "", "", "metaId", "", "setChannel", "(Ljava/lang/String;)V", "", "isEnabled", "setEnabled", "(Z)V", "Lcom/disney/wdpro/dash/dash_secure/d0$b;", "subscriber", "model", "logUpdate", "(Lcom/disney/wdpro/dash/dash_secure/d0$b;Ljava/lang/Object;)V", "status", "setReplicatorStatus", "(Lcom/disney/wdpro/dash/dash_secure/d0$b;Ljava/lang/String;)V", "isValid", "isValidDTO", "recordReplicatorFailed", "()V", "b", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface d0<T> {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/d0$a;", "", "<init>", "(Ljava/lang/String;I)V", "OPEN", "CONNECTING", "FAILED", "CLOSED", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        OPEN,
        CONNECTING,
        FAILED,
        CLOSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/d0$b;", "", "<init>", "(Ljava/lang/String;I)V", "COMMONS", "APP_INSTANCE_ID", "SECURE", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        COMMONS,
        APP_INSTANCE_ID,
        SECURE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    default void isValidDTO(boolean isValid) {
    }

    default void logUpdate(@NotNull b subscriber, @Nullable T model) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
    }

    default void recordReplicatorFailed() {
    }

    default void setChannel(@NotNull String metaId) {
        Intrinsics.checkNotNullParameter(metaId, "metaId");
    }

    default void setEnabled(boolean isEnabled) {
    }

    default void setReplicatorStatus(@NotNull b subscriber, @NotNull String status) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(status, "status");
    }
}
