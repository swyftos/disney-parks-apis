package com.disney.wdpro.ma.orion.ui.party.common;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState;", "", "<init>", "()V", "AboveLimit", "BelowLimit", "Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState$AboveLimit;", "Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState$BelowLimit;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MaxPartyState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState$AboveLimit;", "Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState;", "sizeLimit", "", "<init>", "(I)V", "getSizeLimit", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AboveLimit extends MaxPartyState {
        public static final int $stable = 0;
        private final int sizeLimit;

        public AboveLimit(int i) {
            super(null);
            this.sizeLimit = i;
        }

        public static /* synthetic */ AboveLimit copy$default(AboveLimit aboveLimit, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = aboveLimit.sizeLimit;
            }
            return aboveLimit.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSizeLimit() {
            return this.sizeLimit;
        }

        @NotNull
        public final AboveLimit copy(int sizeLimit) {
            return new AboveLimit(sizeLimit);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AboveLimit) && this.sizeLimit == ((AboveLimit) other).sizeLimit;
        }

        public final int getSizeLimit() {
            return this.sizeLimit;
        }

        public int hashCode() {
            return Integer.hashCode(this.sizeLimit);
        }

        @NotNull
        public String toString() {
            return "AboveLimit(sizeLimit=" + this.sizeLimit + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState$BelowLimit;", "Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class BelowLimit extends MaxPartyState {
        public static final int $stable = 0;

        @NotNull
        public static final BelowLimit INSTANCE = new BelowLimit();

        private BelowLimit() {
            super(null);
        }
    }

    public /* synthetic */ MaxPartyState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MaxPartyState() {
    }
}
