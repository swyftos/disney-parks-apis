package com.disney.wdpro.ma.orion.ui.party.common;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionMaxPartyLimiter;", "<init>", "()V", "maxPartySpec", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec;", "setSelectionLimit", "", "selectionLimit", "", "(Ljava/lang/Integer;)V", "calculateMaxPartyState", "Lcom/disney/wdpro/ma/orion/ui/party/common/MaxPartyState;", "partyCount", "isBelowLimit", "", "OrionMaxPartySpec", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionMaxPartyLimiter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionMaxPartyLimiter.kt\ncom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class OrionDefaultMaxPartyLimiter implements OrionMaxPartyLimiter {
    public static final int $stable = 8;

    @NotNull
    private OrionMaxPartySpec maxPartySpec = OrionMaxPartySpec.Unlimited.INSTANCE;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec;", "", "<init>", "()V", "FixedSize", "Unlimited", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec$FixedSize;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec$Unlimited;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class OrionMaxPartySpec {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec$FixedSize;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec;", ServicesConstants.VALUE, "", "<init>", "(I)V", "getValue", "()I", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class FixedSize extends OrionMaxPartySpec {
            public static final int $stable = 0;
            private final int value;

            public FixedSize(int i) {
                super(null);
                this.value = i;
            }

            public final int getValue() {
                return this.value;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec$Unlimited;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionDefaultMaxPartyLimiter$OrionMaxPartySpec;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Unlimited extends OrionMaxPartySpec {
            public static final int $stable = 0;

            @NotNull
            public static final Unlimited INSTANCE = new Unlimited();

            private Unlimited() {
                super(null);
            }
        }

        public /* synthetic */ OrionMaxPartySpec(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OrionMaxPartySpec() {
        }
    }

    @Inject
    public OrionDefaultMaxPartyLimiter() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter
    @NotNull
    public MaxPartyState calculateMaxPartyState(int partyCount) throws NoWhenBranchMatchedException {
        OrionMaxPartySpec orionMaxPartySpec = this.maxPartySpec;
        if (Intrinsics.areEqual(orionMaxPartySpec, OrionMaxPartySpec.Unlimited.INSTANCE)) {
            return MaxPartyState.BelowLimit.INSTANCE;
        }
        if (!(orionMaxPartySpec instanceof OrionMaxPartySpec.FixedSize)) {
            throw new NoWhenBranchMatchedException();
        }
        OrionMaxPartySpec.FixedSize fixedSize = (OrionMaxPartySpec.FixedSize) orionMaxPartySpec;
        return partyCount <= fixedSize.getValue() ? MaxPartyState.BelowLimit.INSTANCE : new MaxPartyState.AboveLimit(fixedSize.getValue());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter
    public boolean isBelowLimit(int partyCount) {
        return calculateMaxPartyState(partyCount) instanceof MaxPartyState.BelowLimit;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionMaxPartyLimiter
    public void setSelectionLimit(@Nullable Integer selectionLimit) {
        this.maxPartySpec = selectionLimit != null ? new OrionMaxPartySpec.FixedSize(selectionLimit.intValue()) : OrionMaxPartySpec.Unlimited.INSTANCE;
    }
}
