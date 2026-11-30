package com.disney.wdpro.ma.das.ui.booking.jam.model.transformers;

import com.disney.wdpro.ma.das.domain.model.DasEligibilityRule;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamConflictType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/model/transformers/DasConflictTypeToDasJamConflictTypeTransformer;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamConflictType;", "domainConflictType", "Lcom/disney/wdpro/ma/das/domain/model/DasEligibilityRule$Type;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DasConflictTypeToDasJamConflictTypeTransformer {
    public static final int $stable = 0;

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasEligibilityRule.Type.values().length];
            try {
                iArr[DasEligibilityRule.Type.INVALID_PARK_ADMISSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DasEligibilityRule.Type.NOT_IN_PARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DasEligibilityRule.Type.LIMIT_REACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DasEligibilityRule.Type.WAIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DasEligibilityRule.Type.PRIMARY_GUEST_NOT_ELIGIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DasEligibilityRule.Type.RESORT_RESERVATION_NEEDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DasEligibilityRule.Type.ELIGIBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final DasJamConflictType invoke(@NotNull DasEligibilityRule.Type domainConflictType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(domainConflictType, "domainConflictType");
        switch (WhenMappings.$EnumSwitchMapping$0[domainConflictType.ordinal()]) {
            case BERTags.BOOLEAN /* 1 */:
                return DasJamConflictType.INVALID_PARK_ADMISSION;
            case BERTags.INTEGER /* 2 */:
                return DasJamConflictType.NOT_IN_PARK;
            case BERTags.BIT_STRING /* 3 */:
                return DasJamConflictType.LIMIT_REACHED;
            case BERTags.OCTET_STRING /* 4 */:
                return DasJamConflictType.WAIT;
            case BERTags.NULL /* 5 */:
                return DasJamConflictType.PRIMARY_GUEST_NOT_ELIGIBLE;
            case BERTags.OBJECT_IDENTIFIER /* 6 */:
                return DasJamConflictType.RESORT_RESERVATION_NEEDED;
            case BERTags.OBJECT_DESCRIPTOR /* 7 */:
                return DasJamConflictType.ELIGIBLE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
