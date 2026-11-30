package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.cms.database.dto.model.ConflictData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"mapConflictTypeEnumServicesToCMS", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ModulesEnumsMapperKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConflictType.values().length];
            try {
                iArr[ConflictType.NO_PARK_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConflictType.NO_TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConflictType.LOAD_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConflictType.INVALID_PARK_ADMISSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConflictType.INVALID_PARK_PASS_TIME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ConflictType.INVALID_PARK_TICKET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ConflictType.NO_VALID_ENTITLEMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ConflictType.STACKED_ENTITLEMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ConflictType.NON_MODIFIABLE_ENTITLEMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final ConflictData.ConflictType mapConflictTypeEnumServicesToCMS(@NotNull ConflictType conflictType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(conflictType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[conflictType.ordinal()]) {
            case 1:
                return ConflictData.ConflictType.NO_PARK_PASS;
            case 2:
                return ConflictData.ConflictType.NO_TICKET;
            case 3:
                return ConflictData.ConflictType.LOAD_ERROR;
            case 4:
                return ConflictData.ConflictType.INVALID_PARK_ADMISSION;
            case 5:
                return ConflictData.ConflictType.INVALID_PARK_PASS_TIME;
            case 6:
                return ConflictData.ConflictType.INVALID_PARK_TICKET;
            case 7:
                return ConflictData.ConflictType.NO_VALID_ENTITLEMENT;
            case 8:
                return ConflictData.ConflictType.STACKED_ENTITLEMENT;
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                return ConflictData.ConflictType.NON_MODIFIABLE_ENTITLEMENT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
