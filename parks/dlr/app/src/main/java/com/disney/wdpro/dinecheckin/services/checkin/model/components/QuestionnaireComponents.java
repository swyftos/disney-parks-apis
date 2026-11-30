package com.disney.wdpro.dinecheckin.services.checkin.model.components;

import com.disney.wdpro.dinecheckin.model.CheckInSession;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bw\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/QuestionnaireComponents;", "Ljava/io/Serializable;", "singleStepperSection", "", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/SingleStepperSection;", "multipleSelection", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionSection;", "multipleSelectionWithFooter", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionWithFooterSection;", "dropDownMenu", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/DropDownMenuSection;", "parentSingleStepperSection", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/ParentSingleStepperSection;", CheckInSession.STANDALONE_SECTION_TYPE, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/StandaloneMessageSection;", "nestedSingleStepperSection", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSingleStepperSection", "()Ljava/util/List;", "getMultipleSelection", "getMultipleSelectionWithFooter", "getDropDownMenu", "getParentSingleStepperSection", "getStandaloneMessageSection", "getNestedSingleStepperSection", "isEmpty", "", "()Z", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireComponents implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final List<DropDownMenuSection> dropDownMenu;

    @Nullable
    private final List<MultipleSelectionSection> multipleSelection;

    @Nullable
    private final List<MultipleSelectionWithFooterSection> multipleSelectionWithFooter;

    @Nullable
    private final List<NestedSingleStepperSection> nestedSingleStepperSection;

    @Nullable
    private final List<ParentSingleStepperSection> parentSingleStepperSection;

    @Nullable
    private final List<SingleStepperSection> singleStepperSection;

    @Nullable
    private final List<StandaloneMessageSection> standaloneMessageSection;

    public QuestionnaireComponents(@Nullable List<SingleStepperSection> list, @Nullable List<MultipleSelectionSection> list2, @Nullable List<MultipleSelectionWithFooterSection> list3, @Nullable List<DropDownMenuSection> list4, @Nullable List<ParentSingleStepperSection> list5, @Nullable List<StandaloneMessageSection> list6, @Nullable List<NestedSingleStepperSection> list7) {
        this.singleStepperSection = list;
        this.multipleSelection = list2;
        this.multipleSelectionWithFooter = list3;
        this.dropDownMenu = list4;
        this.parentSingleStepperSection = list5;
        this.standaloneMessageSection = list6;
        this.nestedSingleStepperSection = list7;
    }

    @Nullable
    public final List<DropDownMenuSection> getDropDownMenu() {
        return this.dropDownMenu;
    }

    @Nullable
    public final List<MultipleSelectionSection> getMultipleSelection() {
        return this.multipleSelection;
    }

    @Nullable
    public final List<MultipleSelectionWithFooterSection> getMultipleSelectionWithFooter() {
        return this.multipleSelectionWithFooter;
    }

    @Nullable
    public final List<NestedSingleStepperSection> getNestedSingleStepperSection() {
        return this.nestedSingleStepperSection;
    }

    @Nullable
    public final List<ParentSingleStepperSection> getParentSingleStepperSection() {
        return this.parentSingleStepperSection;
    }

    @Nullable
    public final List<SingleStepperSection> getSingleStepperSection() {
        return this.singleStepperSection;
    }

    @Nullable
    public final List<StandaloneMessageSection> getStandaloneMessageSection() {
        return this.standaloneMessageSection;
    }

    public final boolean isEmpty() {
        return this.singleStepperSection == null && this.multipleSelection == null && this.multipleSelectionWithFooter == null && this.dropDownMenu == null && this.parentSingleStepperSection == null && this.standaloneMessageSection == null && this.nestedSingleStepperSection == null;
    }
}
