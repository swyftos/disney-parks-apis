package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0002\n\u000bB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParkPreference;", "", "localDateTime", "", "parkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocalDateTime", "()Ljava/lang/String;", "getParkId", "Builder", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardParkPreference {

    @NotNull
    public static final String EMPTY = "";

    @NotNull
    private final String localDateTime;

    @NotNull
    private final String parkId;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\rJ\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParkPreference$Builder;", "", "localDateTime", "", "parkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLocalDateTime", "()Ljava/lang/String;", "setLocalDateTime", "(Ljava/lang/String;)V", "getParkId", "setParkId", "Ljava/time/LocalDateTime;", "build", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardParkPreference;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Builder {

        @NotNull
        private String localDateTime;

        @NotNull
        private String parkId;

        /* JADX WARN: Illegal instructions before constructor call */
        public Builder() {
            String str = null;
            this(str, str, 3, str);
        }

        public static /* synthetic */ Builder copy$default(Builder builder, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = builder.localDateTime;
            }
            if ((i & 2) != 0) {
                str2 = builder.parkId;
            }
            return builder.copy(str, str2);
        }

        @NotNull
        public final OrionTipBoardParkPreference build() {
            return new OrionTipBoardParkPreference(this.localDateTime, this.parkId, null);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocalDateTime() {
            return this.localDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        @NotNull
        public final Builder copy(@NotNull String localDateTime, @NotNull String parkId) {
            Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            return new Builder(localDateTime, parkId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.areEqual(this.localDateTime, builder.localDateTime) && Intrinsics.areEqual(this.parkId, builder.parkId);
        }

        @NotNull
        public final String getLocalDateTime() {
            return this.localDateTime;
        }

        @NotNull
        public final String getParkId() {
            return this.parkId;
        }

        public int hashCode() {
            return (this.localDateTime.hashCode() * 31) + this.parkId.hashCode();
        }

        @NotNull
        public final Builder localDateTime(@NotNull LocalDateTime localDateTime) throws DateTimeException {
            Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
            String str = DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(localDateTime);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.localDateTime = str;
            return this;
        }

        @NotNull
        public final Builder parkId(@NotNull String parkId) {
            Intrinsics.checkNotNullParameter(parkId, "parkId");
            this.parkId = parkId;
            return this;
        }

        public final void setLocalDateTime(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.localDateTime = str;
        }

        public final void setParkId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.parkId = str;
        }

        @NotNull
        public String toString() {
            return "Builder(localDateTime=" + this.localDateTime + ", parkId=" + this.parkId + ")";
        }

        public Builder(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "localDateTime");
            Intrinsics.checkNotNullParameter(str2, "parkId");
            this.localDateTime = str;
            this.parkId = str2;
        }

        @NotNull
        public final Builder localDateTime(@NotNull String localDateTime) {
            Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
            this.localDateTime = localDateTime;
            return this;
        }

        public /* synthetic */ Builder(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }
    }

    public /* synthetic */ OrionTipBoardParkPreference(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @NotNull
    public final String getLocalDateTime() {
        return this.localDateTime;
    }

    @NotNull
    public final String getParkId() {
        return this.parkId;
    }

    private OrionTipBoardParkPreference(String str, String str2) {
        this.localDateTime = str;
        this.parkId = str2;
    }
}
