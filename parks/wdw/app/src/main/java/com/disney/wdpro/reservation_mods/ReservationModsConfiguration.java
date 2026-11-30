package com.disney.wdpro.reservation_mods;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration;", "", "environmentName", "", "conversationId", "startUrl", "cancelReservationCallback", "Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;)V", "getEnvironmentName", "()Ljava/lang/String;", "getConversationId", "getStartUrl", "getCancelReservationCallback", "()Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;", "CancelReservationCallback", "Builder", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationModsConfiguration {

    @Nullable
    private final CancelReservationCallback cancelReservationCallback;

    @Nullable
    private final String conversationId;

    @Nullable
    private final String environmentName;

    @Nullable
    private final String startUrl;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u001bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$Builder;", "", "environmentName", "", "startUrl", "conversationId", "cancelReservationCallback", "Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;)V", "getEnvironmentName", "()Ljava/lang/String;", "setEnvironmentName", "(Ljava/lang/String;)V", "getStartUrl", "setStartUrl", "getConversationId", "setConversationId", "getCancelReservationCallback", "()Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;", "setCancelReservationCallback", "(Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;)V", "withEnvironmentName", "withConversationId", "withStartUrl", "withCancelReservationSuccessCallback", "build", "Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationModsConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationModsConfiguration.kt\ncom/disney/wdpro/reservation_mods/ReservationModsConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n1#2:48\n*E\n"})
    public static final /* data */ class Builder {

        @Nullable
        private CancelReservationCallback cancelReservationCallback;

        @Nullable
        private String conversationId;

        @Nullable
        private String environmentName;

        @Nullable
        private String startUrl;

        public Builder() {
            this(null, null, null, null, 15, null);
        }

        public static /* synthetic */ Builder copy$default(Builder builder, String str, String str2, String str3, CancelReservationCallback cancelReservationCallback, int i, Object obj) {
            if ((i & 1) != 0) {
                str = builder.environmentName;
            }
            if ((i & 2) != 0) {
                str2 = builder.startUrl;
            }
            if ((i & 4) != 0) {
                str3 = builder.conversationId;
            }
            if ((i & 8) != 0) {
                cancelReservationCallback = builder.cancelReservationCallback;
            }
            return builder.copy(str, str2, str3, cancelReservationCallback);
        }

        @NotNull
        public final ReservationModsConfiguration build() {
            return new ReservationModsConfiguration(this.environmentName, this.conversationId, this.startUrl, this.cancelReservationCallback);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEnvironmentName() {
            return this.environmentName;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStartUrl() {
            return this.startUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final CancelReservationCallback getCancelReservationCallback() {
            return this.cancelReservationCallback;
        }

        @NotNull
        public final Builder copy(@Nullable String environmentName, @Nullable String startUrl, @Nullable String conversationId, @Nullable CancelReservationCallback cancelReservationCallback) {
            return new Builder(environmentName, startUrl, conversationId, cancelReservationCallback);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.areEqual(this.environmentName, builder.environmentName) && Intrinsics.areEqual(this.startUrl, builder.startUrl) && Intrinsics.areEqual(this.conversationId, builder.conversationId) && Intrinsics.areEqual(this.cancelReservationCallback, builder.cancelReservationCallback);
        }

        @Nullable
        public final CancelReservationCallback getCancelReservationCallback() {
            return this.cancelReservationCallback;
        }

        @Nullable
        public final String getConversationId() {
            return this.conversationId;
        }

        @Nullable
        public final String getEnvironmentName() {
            return this.environmentName;
        }

        @Nullable
        public final String getStartUrl() {
            return this.startUrl;
        }

        public int hashCode() {
            String str = this.environmentName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.startUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.conversationId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            CancelReservationCallback cancelReservationCallback = this.cancelReservationCallback;
            return iHashCode3 + (cancelReservationCallback != null ? cancelReservationCallback.hashCode() : 0);
        }

        public final void setCancelReservationCallback(@Nullable CancelReservationCallback cancelReservationCallback) {
            this.cancelReservationCallback = cancelReservationCallback;
        }

        public final void setConversationId(@Nullable String str) {
            this.conversationId = str;
        }

        public final void setEnvironmentName(@Nullable String str) {
            this.environmentName = str;
        }

        public final void setStartUrl(@Nullable String str) {
            this.startUrl = str;
        }

        @NotNull
        public String toString() {
            return "Builder(environmentName=" + this.environmentName + ", startUrl=" + this.startUrl + ", conversationId=" + this.conversationId + ", cancelReservationCallback=" + this.cancelReservationCallback + ")";
        }

        @NotNull
        public final Builder withCancelReservationSuccessCallback(@NotNull CancelReservationCallback cancelReservationCallback) {
            Intrinsics.checkNotNullParameter(cancelReservationCallback, "cancelReservationCallback");
            this.cancelReservationCallback = cancelReservationCallback;
            return this;
        }

        @NotNull
        public final Builder withConversationId(@NotNull String conversationId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            this.conversationId = conversationId;
            return this;
        }

        @NotNull
        public final Builder withEnvironmentName(@NotNull String environmentName) {
            Intrinsics.checkNotNullParameter(environmentName, "environmentName");
            this.environmentName = environmentName;
            return this;
        }

        @NotNull
        public final Builder withStartUrl(@NotNull String startUrl) {
            Intrinsics.checkNotNullParameter(startUrl, "startUrl");
            this.startUrl = startUrl;
            return this;
        }

        public Builder(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable CancelReservationCallback cancelReservationCallback) {
            this.environmentName = str;
            this.startUrl = str2;
            this.conversationId = str3;
            this.cancelReservationCallback = cancelReservationCallback;
        }

        public /* synthetic */ Builder(String str, String str2, String str3, CancelReservationCallback cancelReservationCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : cancelReservationCallback);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/reservation_mods/ReservationModsConfiguration$CancelReservationCallback;", "", "onSuccess", "", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CancelReservationCallback {
        void onSuccess();
    }

    public ReservationModsConfiguration(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable CancelReservationCallback cancelReservationCallback) {
        this.environmentName = str;
        this.conversationId = str2;
        this.startUrl = str3;
        this.cancelReservationCallback = cancelReservationCallback;
    }

    @Nullable
    public final CancelReservationCallback getCancelReservationCallback() {
        return this.cancelReservationCallback;
    }

    @Nullable
    public final String getConversationId() {
        return this.conversationId;
    }

    @Nullable
    public final String getEnvironmentName() {
        return this.environmentName;
    }

    @Nullable
    public final String getStartUrl() {
        return this.startUrl;
    }
}
