package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.AllOrionParkEligibilityGuests;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \r2\u00020\u0001:\u0002\f\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardEligibilityGuestsCache;", "", "localDateTime", "", "guests", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;)V", "getLocalDateTime", "()Ljava/lang/String;", "getGuests", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;", "Builder", "Companion", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionTipBoardEligibilityGuestsCache {

    @NotNull
    public static final String EMPTY = "";

    @NotNull
    private final AllOrionParkEligibilityGuests guests;

    @NotNull
    private final String localDateTime;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0010J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardEligibilityGuestsCache$Builder;", "", "localDateTime", "", "guests", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;)V", "getLocalDateTime", "()Ljava/lang/String;", "setLocalDateTime", "(Ljava/lang/String;)V", "getGuests", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;", "setGuests", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/AllOrionParkEligibilityGuests;)V", "Ljava/time/LocalDateTime;", "build", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionTipBoardEligibilityGuestsCache;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Builder {

        @NotNull
        private AllOrionParkEligibilityGuests guests;

        @NotNull
        private String localDateTime;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Builder copy$default(Builder builder, String str, AllOrionParkEligibilityGuests allOrionParkEligibilityGuests, int i, Object obj) {
            if ((i & 1) != 0) {
                str = builder.localDateTime;
            }
            if ((i & 2) != 0) {
                allOrionParkEligibilityGuests = builder.guests;
            }
            return builder.copy(str, allOrionParkEligibilityGuests);
        }

        @NotNull
        public final OrionTipBoardEligibilityGuestsCache build() {
            return new OrionTipBoardEligibilityGuestsCache(this.localDateTime, this.guests, null);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocalDateTime() {
            return this.localDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AllOrionParkEligibilityGuests getGuests() {
            return this.guests;
        }

        @NotNull
        public final Builder copy(@NotNull String localDateTime, @NotNull AllOrionParkEligibilityGuests guests) {
            Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
            Intrinsics.checkNotNullParameter(guests, "guests");
            return new Builder(localDateTime, guests);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.areEqual(this.localDateTime, builder.localDateTime) && Intrinsics.areEqual(this.guests, builder.guests);
        }

        @NotNull
        public final AllOrionParkEligibilityGuests getGuests() {
            return this.guests;
        }

        @NotNull
        public final String getLocalDateTime() {
            return this.localDateTime;
        }

        @NotNull
        public final Builder guests(@NotNull AllOrionParkEligibilityGuests guests) {
            Intrinsics.checkNotNullParameter(guests, "guests");
            this.guests = guests;
            return this;
        }

        public int hashCode() {
            return (this.localDateTime.hashCode() * 31) + this.guests.hashCode();
        }

        @NotNull
        public final Builder localDateTime(@NotNull LocalDateTime localDateTime) throws DateTimeException {
            Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
            String str = DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(localDateTime);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.localDateTime = str;
            return this;
        }

        public final void setGuests(@NotNull AllOrionParkEligibilityGuests allOrionParkEligibilityGuests) {
            Intrinsics.checkNotNullParameter(allOrionParkEligibilityGuests, "<set-?>");
            this.guests = allOrionParkEligibilityGuests;
        }

        public final void setLocalDateTime(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.localDateTime = str;
        }

        @NotNull
        public String toString() {
            return "Builder(localDateTime=" + this.localDateTime + ", guests=" + this.guests + ")";
        }

        public Builder(@NotNull String str, @NotNull AllOrionParkEligibilityGuests allOrionParkEligibilityGuests) {
            Intrinsics.checkNotNullParameter(str, "localDateTime");
            Intrinsics.checkNotNullParameter(allOrionParkEligibilityGuests, "guests");
            this.localDateTime = str;
            this.guests = allOrionParkEligibilityGuests;
        }

        @NotNull
        public final Builder localDateTime(@NotNull String localDateTime) {
            Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
            this.localDateTime = localDateTime;
            return this;
        }

        public /* synthetic */ Builder(String str, AllOrionParkEligibilityGuests allOrionParkEligibilityGuests, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new AllOrionParkEligibilityGuests(MapsKt.emptyMap()) : allOrionParkEligibilityGuests);
        }
    }

    public /* synthetic */ OrionTipBoardEligibilityGuestsCache(String str, AllOrionParkEligibilityGuests allOrionParkEligibilityGuests, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, allOrionParkEligibilityGuests);
    }

    @NotNull
    public final AllOrionParkEligibilityGuests getGuests() {
        return this.guests;
    }

    @NotNull
    public final String getLocalDateTime() {
        return this.localDateTime;
    }

    private OrionTipBoardEligibilityGuestsCache(String str, AllOrionParkEligibilityGuests allOrionParkEligibilityGuests) {
        this.localDateTime = str;
        this.guests = allOrionParkEligibilityGuests;
    }
}
