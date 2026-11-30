package com.disney.wdpro.dinecheckin.partymix;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.NestedSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/SectionModel;", "", CheckInServiceConstantsKt.PROPERTY_SECTION, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", "headerModel", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "nestedSection", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;", "nextCta", "", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;Ljava/lang/String;)V", "getSection", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", "getHeaderModel", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "getNestedSection", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;", "getNextCta", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SectionModel {
    public static final int $stable = 8;

    @NotNull
    private final CheckInCollapsibleSectionHeader.SummaryModel headerModel;

    @Nullable
    private final NestedSingleStepperSection nestedSection;

    @NotNull
    private final String nextCta;

    @NotNull
    private final Section section;

    public SectionModel(@NotNull Section section, @NotNull CheckInCollapsibleSectionHeader.SummaryModel summaryModel, @Nullable NestedSingleStepperSection nestedSingleStepperSection, @NotNull String str) {
        Intrinsics.checkNotNullParameter(section, CheckInServiceConstantsKt.PROPERTY_SECTION);
        Intrinsics.checkNotNullParameter(summaryModel, "headerModel");
        Intrinsics.checkNotNullParameter(str, "nextCta");
        this.section = section;
        this.headerModel = summaryModel;
        this.nestedSection = nestedSingleStepperSection;
        this.nextCta = str;
    }

    @NotNull
    public final CheckInCollapsibleSectionHeader.SummaryModel getHeaderModel() {
        return this.headerModel;
    }

    @Nullable
    public final NestedSingleStepperSection getNestedSection() {
        return this.nestedSection;
    }

    @NotNull
    public final String getNextCta() {
        return this.nextCta;
    }

    @NotNull
    public final Section getSection() {
        return this.section;
    }

    public /* synthetic */ SectionModel(Section section, CheckInCollapsibleSectionHeader.SummaryModel summaryModel, NestedSingleStepperSection nestedSingleStepperSection, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(section, summaryModel, (i & 4) != 0 ? null : nestedSingleStepperSection, str);
    }
}
