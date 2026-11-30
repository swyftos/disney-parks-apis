package com.disney.wdpro.ma.orion.ui.common.extensions;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toOrionAdmissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$AdmissionType;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AdmissionTypeExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionGuestModel.AdmissionType.values().length];
            try {
                iArr[OrionGuestModel.AdmissionType.SPECIAL_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionGuestModel.AdmissionType.TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionGuestModel.AdmissionType.PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final OrionAdmissionType toOrionAdmissionType(@NotNull OrionGuestModel.AdmissionType admissionType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(admissionType, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[admissionType.ordinal()];
        if (i == 1) {
            return OrionAdmissionType.SPECIAL_EVENT;
        }
        if (i == 2) {
            return OrionAdmissionType.TICKET;
        }
        if (i == 3) {
            return OrionAdmissionType.PASS;
        }
        throw new NoWhenBranchMatchedException();
    }
}
