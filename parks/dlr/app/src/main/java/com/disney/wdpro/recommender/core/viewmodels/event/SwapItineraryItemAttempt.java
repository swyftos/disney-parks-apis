package com.disney.wdpro.recommender.core.viewmodels.event;

import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J,\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/SwapItineraryItemAttempt;", "", "updatedItineraryItems", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "errorMessage", "", "<init>", "([Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/lang/String;)V", "getUpdatedItineraryItems", "()[Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "[Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "getErrorMessage", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "component1", "component2", "copy", "([Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/viewmodels/event/SwapItineraryItemAttempt;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SwapItineraryItemAttempt {
    public static final int $stable = 8;

    @Nullable
    private final String errorMessage;

    @Nullable
    private final ItineraryItem[] updatedItineraryItems;

    /* JADX WARN: Multi-variable type inference failed */
    public SwapItineraryItemAttempt() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SwapItineraryItemAttempt copy$default(SwapItineraryItemAttempt swapItineraryItemAttempt, ItineraryItem[] itineraryItemArr, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            itineraryItemArr = swapItineraryItemAttempt.updatedItineraryItems;
        }
        if ((i & 2) != 0) {
            str = swapItineraryItemAttempt.errorMessage;
        }
        return swapItineraryItemAttempt.copy(itineraryItemArr, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ItineraryItem[] getUpdatedItineraryItems() {
        return this.updatedItineraryItems;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final SwapItineraryItemAttempt copy(@Nullable ItineraryItem[] updatedItineraryItems, @Nullable String errorMessage) {
        return new SwapItineraryItemAttempt(updatedItineraryItems, errorMessage);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof SwapItineraryItemAttempt))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.viewmodels.event.SwapItineraryItemAttempt");
            SwapItineraryItemAttempt swapItineraryItemAttempt = (SwapItineraryItemAttempt) other;
            if (Arrays.equals(this.updatedItineraryItems, swapItineraryItemAttempt.updatedItineraryItems) && Intrinsics.areEqual(this.errorMessage, swapItineraryItemAttempt.errorMessage)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final ItineraryItem[] getUpdatedItineraryItems() {
        return this.updatedItineraryItems;
    }

    public int hashCode() {
        return o.b(new Object[]{this.updatedItineraryItems, this.errorMessage});
    }

    @NotNull
    public String toString() {
        return "{updatedItineraryItems: " + this.updatedItineraryItems + ", errorMessage: " + this.errorMessage + StringUtils.RIGHT_BRACE;
    }

    public SwapItineraryItemAttempt(@Nullable ItineraryItem[] itineraryItemArr, @Nullable String str) {
        this.updatedItineraryItems = itineraryItemArr;
        this.errorMessage = str;
    }

    public /* synthetic */ SwapItineraryItemAttempt(ItineraryItem[] itineraryItemArr, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : itineraryItemArr, (i & 2) != 0 ? null : str);
    }
}
