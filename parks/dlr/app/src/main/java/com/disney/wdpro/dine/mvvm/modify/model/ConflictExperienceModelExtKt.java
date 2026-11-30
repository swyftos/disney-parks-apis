package com.disney.wdpro.dine.mvvm.modify.model;

import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toConflictExperienceModel", "Lcom/disney/wdpro/dine/mvvm/modify/model/ConflictExperienceModel;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState$ExperienceConflict;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ConflictExperienceModelExtKt {
    @NotNull
    public static final ConflictExperienceModel toConflictExperienceModel(@NotNull CreateOrderState.ExperienceConflict experienceConflict) {
        Intrinsics.checkNotNullParameter(experienceConflict, "<this>");
        return new ConflictExperienceModel(experienceConflict.getOriginalExperienceType(), experienceConflict.getNewExperienceType(), experienceConflict.getHasConflict(), experienceConflict.getCreateDineOrderModel(), experienceConflict.getConflictResolutionModel());
    }
}
