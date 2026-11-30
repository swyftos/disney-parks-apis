package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J4\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/Conflict;", "", "conflictType", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", RecommenderServiceConstants.GUEST_IDS, "", "", "conflictBehavior", "Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/ConflictType;[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;)V", "getConflictType", "()Lcom/disney/wdpro/recommender/services/model/ConflictType;", "getGuestIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getConflictBehavior", "()Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;", "equals", "", "other", "hashCode", "", "toString", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/recommender/services/model/ConflictType;[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ConflictBehavior;)Lcom/disney/wdpro/recommender/services/model/Conflict;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class Conflict {

    @Nullable
    private final ConflictBehavior conflictBehavior;

    @NotNull
    private final ConflictType conflictType;

    @NotNull
    private final String[] guestIds;

    public Conflict(@NotNull ConflictType conflictType, @NotNull String[] strArr, @Nullable ConflictBehavior conflictBehavior) {
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(strArr, RecommenderServiceConstants.GUEST_IDS);
        this.conflictType = conflictType;
        this.guestIds = strArr;
        this.conflictBehavior = conflictBehavior;
    }

    public static /* synthetic */ Conflict copy$default(Conflict conflict, ConflictType conflictType, String[] strArr, ConflictBehavior conflictBehavior, int i, Object obj) {
        if ((i & 1) != 0) {
            conflictType = conflict.conflictType;
        }
        if ((i & 2) != 0) {
            strArr = conflict.guestIds;
        }
        if ((i & 4) != 0) {
            conflictBehavior = conflict.conflictBehavior;
        }
        return conflict.copy(conflictType, strArr, conflictBehavior);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ConflictBehavior getConflictBehavior() {
        return this.conflictBehavior;
    }

    @NotNull
    public final Conflict copy(@NotNull ConflictType conflictType, @NotNull String[] guestIds, @Nullable ConflictBehavior conflictBehavior) {
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(guestIds, RecommenderServiceConstants.GUEST_IDS);
        return new Conflict(conflictType, guestIds, conflictBehavior);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof Conflict))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.Conflict");
            Conflict conflict = (Conflict) other;
            if (this.conflictType == conflict.conflictType && Arrays.equals(this.guestIds, conflict.guestIds) && this.conflictBehavior == conflict.conflictBehavior) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final ConflictBehavior getConflictBehavior() {
        return this.conflictBehavior;
    }

    @NotNull
    public final ConflictType getConflictType() {
        return this.conflictType;
    }

    @NotNull
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    public int hashCode() {
        return o.b(new Object[]{this.conflictType, this.guestIds, this.conflictBehavior});
    }

    @NotNull
    public String toString() {
        String strName = this.conflictType.name();
        String[] strArr = this.guestIds;
        ConflictBehavior conflictBehavior = this.conflictBehavior;
        return "{conflictType: " + strName + ", guestIds: " + strArr + ", conflictBehavior: " + (conflictBehavior != null ? conflictBehavior.name() : null) + "}";
    }

    public /* synthetic */ Conflict(ConflictType conflictType, String[] strArr, ConflictBehavior conflictBehavior, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conflictType, strArr, (i & 4) != 0 ? null : conflictBehavior);
    }
}
