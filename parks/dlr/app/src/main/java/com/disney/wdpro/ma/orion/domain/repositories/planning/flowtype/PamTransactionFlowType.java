package com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001f B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType;", "Landroid/os/Parcelable;", "flow", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Flow;", "action", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Action;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Flow;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Action;)V", "getFlow", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Flow;", "getAction", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Action;", "isModifyFlow", "", "isPremierFlow", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Flow", "Action", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamTransactionFlowType implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PamTransactionFlowType> CREATOR = new Creator();

    @Nullable
    private final Action action;

    @Nullable
    private final Flow flow;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Action;", "", "<init>", "(Ljava/lang/String;I)V", "PURCHASE", "MODIFICATION", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Action {
        PURCHASE,
        MODIFICATION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PamTransactionFlowType> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamTransactionFlowType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PamTransactionFlowType(parcel.readInt() == 0 ? null : Flow.valueOf(parcel.readString()), parcel.readInt() != 0 ? Action.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamTransactionFlowType[] newArray(int i) {
            return new PamTransactionFlowType[i];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/flowtype/PamTransactionFlowType$Flow;", "", "<init>", "(Ljava/lang/String;I)V", "SINGLE", "MULTI", "PREMIER", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Flow {
        SINGLE,
        MULTI,
        PREMIER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Flow> getEntries() {
            return $ENTRIES;
        }
    }

    public PamTransactionFlowType(@Nullable Flow flow, @Nullable Action action) {
        this.flow = flow;
        this.action = action;
    }

    public static /* synthetic */ PamTransactionFlowType copy$default(PamTransactionFlowType pamTransactionFlowType, Flow flow, Action action, int i, Object obj) {
        if ((i & 1) != 0) {
            flow = pamTransactionFlowType.flow;
        }
        if ((i & 2) != 0) {
            action = pamTransactionFlowType.action;
        }
        return pamTransactionFlowType.copy(flow, action);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Flow getFlow() {
        return this.flow;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    public final PamTransactionFlowType copy(@Nullable Flow flow, @Nullable Action action) {
        return new PamTransactionFlowType(flow, action);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamTransactionFlowType)) {
            return false;
        }
        PamTransactionFlowType pamTransactionFlowType = (PamTransactionFlowType) other;
        return this.flow == pamTransactionFlowType.flow && this.action == pamTransactionFlowType.action;
    }

    @Nullable
    public final Action getAction() {
        return this.action;
    }

    @Nullable
    public final Flow getFlow() {
        return this.flow;
    }

    public int hashCode() {
        Flow flow = this.flow;
        int iHashCode = (flow == null ? 0 : flow.hashCode()) * 31;
        Action action = this.action;
        return iHashCode + (action != null ? action.hashCode() : 0);
    }

    public final boolean isModifyFlow() {
        return this.action == Action.MODIFICATION;
    }

    public final boolean isPremierFlow() {
        return this.flow == Flow.PREMIER;
    }

    @NotNull
    public String toString() {
        return "PamTransactionFlowType(flow=" + this.flow + ", action=" + this.action + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Flow flow = this.flow;
        if (flow == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(flow.name());
        }
        Action action = this.action;
        if (action == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(action.name());
        }
    }
}
