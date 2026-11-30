package com.disney.wdpro.dinecheckin.services.checkin.model.components;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "", "order", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "type", "options", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/Option;", "inlineMessage", "parentStepperSectionId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getParentStepperSectionId", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NestedSingleStepperSection extends Section {
    public static final int $stable = 8;

    @NotNull
    private final String parentStepperSectionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedSingleStepperSection(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull List<Option> list, @Nullable String str4, @NotNull String str5) {
        super(str, i, str2, str3, list, str4);
        Intrinsics.checkNotNullParameter(str, CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID);
        Intrinsics.checkNotNullParameter(str2, CheckInServiceConstantsKt.PROPERTY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(str5, "parentStepperSectionId");
        this.parentStepperSectionId = str5;
    }

    @NotNull
    public final String getParentStepperSectionId() {
        return this.parentStepperSectionId;
    }
}
