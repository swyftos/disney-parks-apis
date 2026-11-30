package com.disney.wdpro.dinecheckin.partymix.sections;

import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.NestedSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.ParentSingleStepperSection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\u000eHÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0011HÆ\u0003J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\u0014HÆ\u0003J}\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u00106\u001a\u00020\u00112\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006;"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionData;", "", "parentSection", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/ParentSingleStepperSection;", "parentSectionSubtitle", "", "optionsWrapper", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "nestedSection", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;", "nestedOptionsWrapper", "listener", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "stepperListener", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;", "warningText", "warningInitialVisibility", "", "showNestedOptionsOnParentChange", "zLayer", "", "<init>", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/ParentSingleStepperSection;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;Ljava/lang/String;ZZF)V", "getParentSection", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/ParentSingleStepperSection;", "getParentSectionSubtitle", "()Ljava/lang/String;", "getOptionsWrapper", "()Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "getNestedSection", "()Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/NestedSingleStepperSection;", "getNestedOptionsWrapper", "getListener", "()Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "getStepperListener", "()Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;", "getWarningText", "getWarningInitialVisibility", "()Z", "getShowNestedOptionsOnParentChange", "getZLayer", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ParentSingleStepperSectionData {
    public static final int $stable = 8;

    @NotNull
    private final SectionUpdatesListener listener;

    @Nullable
    private final StepperOptionsWrapper nestedOptionsWrapper;

    @Nullable
    private final NestedSingleStepperSection nestedSection;

    @NotNull
    private final StepperOptionsWrapper optionsWrapper;

    @NotNull
    private final ParentSingleStepperSection parentSection;

    @Nullable
    private final String parentSectionSubtitle;
    private final boolean showNestedOptionsOnParentChange;

    @NotNull
    private final QuestionnaireStepperNumberPicker.Listener stepperListener;
    private final boolean warningInitialVisibility;

    @NotNull
    private final String warningText;
    private final float zLayer;

    public ParentSingleStepperSectionData(@NotNull ParentSingleStepperSection parentSingleStepperSection, @Nullable String str, @NotNull StepperOptionsWrapper stepperOptionsWrapper, @Nullable NestedSingleStepperSection nestedSingleStepperSection, @Nullable StepperOptionsWrapper stepperOptionsWrapper2, @NotNull SectionUpdatesListener sectionUpdatesListener, @NotNull QuestionnaireStepperNumberPicker.Listener listener, @NotNull String str2, boolean z, boolean z2, float f) {
        Intrinsics.checkNotNullParameter(parentSingleStepperSection, "parentSection");
        Intrinsics.checkNotNullParameter(stepperOptionsWrapper, "optionsWrapper");
        Intrinsics.checkNotNullParameter(sectionUpdatesListener, "listener");
        Intrinsics.checkNotNullParameter(listener, "stepperListener");
        Intrinsics.checkNotNullParameter(str2, "warningText");
        this.parentSection = parentSingleStepperSection;
        this.parentSectionSubtitle = str;
        this.optionsWrapper = stepperOptionsWrapper;
        this.nestedSection = nestedSingleStepperSection;
        this.nestedOptionsWrapper = stepperOptionsWrapper2;
        this.listener = sectionUpdatesListener;
        this.stepperListener = listener;
        this.warningText = str2;
        this.warningInitialVisibility = z;
        this.showNestedOptionsOnParentChange = z2;
        this.zLayer = f;
    }

    public static /* synthetic */ ParentSingleStepperSectionData copy$default(ParentSingleStepperSectionData parentSingleStepperSectionData, ParentSingleStepperSection parentSingleStepperSection, String str, StepperOptionsWrapper stepperOptionsWrapper, NestedSingleStepperSection nestedSingleStepperSection, StepperOptionsWrapper stepperOptionsWrapper2, SectionUpdatesListener sectionUpdatesListener, QuestionnaireStepperNumberPicker.Listener listener, String str2, boolean z, boolean z2, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            parentSingleStepperSection = parentSingleStepperSectionData.parentSection;
        }
        if ((i & 2) != 0) {
            str = parentSingleStepperSectionData.parentSectionSubtitle;
        }
        if ((i & 4) != 0) {
            stepperOptionsWrapper = parentSingleStepperSectionData.optionsWrapper;
        }
        if ((i & 8) != 0) {
            nestedSingleStepperSection = parentSingleStepperSectionData.nestedSection;
        }
        if ((i & 16) != 0) {
            stepperOptionsWrapper2 = parentSingleStepperSectionData.nestedOptionsWrapper;
        }
        if ((i & 32) != 0) {
            sectionUpdatesListener = parentSingleStepperSectionData.listener;
        }
        if ((i & 64) != 0) {
            listener = parentSingleStepperSectionData.stepperListener;
        }
        if ((i & 128) != 0) {
            str2 = parentSingleStepperSectionData.warningText;
        }
        if ((i & 256) != 0) {
            z = parentSingleStepperSectionData.warningInitialVisibility;
        }
        if ((i & 512) != 0) {
            z2 = parentSingleStepperSectionData.showNestedOptionsOnParentChange;
        }
        if ((i & 1024) != 0) {
            f = parentSingleStepperSectionData.zLayer;
        }
        boolean z3 = z2;
        float f2 = f;
        String str3 = str2;
        boolean z4 = z;
        SectionUpdatesListener sectionUpdatesListener2 = sectionUpdatesListener;
        QuestionnaireStepperNumberPicker.Listener listener2 = listener;
        StepperOptionsWrapper stepperOptionsWrapper3 = stepperOptionsWrapper2;
        StepperOptionsWrapper stepperOptionsWrapper4 = stepperOptionsWrapper;
        return parentSingleStepperSectionData.copy(parentSingleStepperSection, str, stepperOptionsWrapper4, nestedSingleStepperSection, stepperOptionsWrapper3, sectionUpdatesListener2, listener2, str3, z4, z3, f2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ParentSingleStepperSection getParentSection() {
        return this.parentSection;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShowNestedOptionsOnParentChange() {
        return this.showNestedOptionsOnParentChange;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getZLayer() {
        return this.zLayer;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getParentSectionSubtitle() {
        return this.parentSectionSubtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StepperOptionsWrapper getOptionsWrapper() {
        return this.optionsWrapper;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final NestedSingleStepperSection getNestedSection() {
        return this.nestedSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final StepperOptionsWrapper getNestedOptionsWrapper() {
        return this.nestedOptionsWrapper;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SectionUpdatesListener getListener() {
        return this.listener;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final QuestionnaireStepperNumberPicker.Listener getStepperListener() {
        return this.stepperListener;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWarningText() {
        return this.warningText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getWarningInitialVisibility() {
        return this.warningInitialVisibility;
    }

    @NotNull
    public final ParentSingleStepperSectionData copy(@NotNull ParentSingleStepperSection parentSection, @Nullable String parentSectionSubtitle, @NotNull StepperOptionsWrapper optionsWrapper, @Nullable NestedSingleStepperSection nestedSection, @Nullable StepperOptionsWrapper nestedOptionsWrapper, @NotNull SectionUpdatesListener listener, @NotNull QuestionnaireStepperNumberPicker.Listener stepperListener, @NotNull String warningText, boolean warningInitialVisibility, boolean showNestedOptionsOnParentChange, float zLayer) {
        Intrinsics.checkNotNullParameter(parentSection, "parentSection");
        Intrinsics.checkNotNullParameter(optionsWrapper, "optionsWrapper");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(stepperListener, "stepperListener");
        Intrinsics.checkNotNullParameter(warningText, "warningText");
        return new ParentSingleStepperSectionData(parentSection, parentSectionSubtitle, optionsWrapper, nestedSection, nestedOptionsWrapper, listener, stepperListener, warningText, warningInitialVisibility, showNestedOptionsOnParentChange, zLayer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentSingleStepperSectionData)) {
            return false;
        }
        ParentSingleStepperSectionData parentSingleStepperSectionData = (ParentSingleStepperSectionData) other;
        return Intrinsics.areEqual(this.parentSection, parentSingleStepperSectionData.parentSection) && Intrinsics.areEqual(this.parentSectionSubtitle, parentSingleStepperSectionData.parentSectionSubtitle) && Intrinsics.areEqual(this.optionsWrapper, parentSingleStepperSectionData.optionsWrapper) && Intrinsics.areEqual(this.nestedSection, parentSingleStepperSectionData.nestedSection) && Intrinsics.areEqual(this.nestedOptionsWrapper, parentSingleStepperSectionData.nestedOptionsWrapper) && Intrinsics.areEqual(this.listener, parentSingleStepperSectionData.listener) && Intrinsics.areEqual(this.stepperListener, parentSingleStepperSectionData.stepperListener) && Intrinsics.areEqual(this.warningText, parentSingleStepperSectionData.warningText) && this.warningInitialVisibility == parentSingleStepperSectionData.warningInitialVisibility && this.showNestedOptionsOnParentChange == parentSingleStepperSectionData.showNestedOptionsOnParentChange && Float.compare(this.zLayer, parentSingleStepperSectionData.zLayer) == 0;
    }

    @NotNull
    public final SectionUpdatesListener getListener() {
        return this.listener;
    }

    @Nullable
    public final StepperOptionsWrapper getNestedOptionsWrapper() {
        return this.nestedOptionsWrapper;
    }

    @Nullable
    public final NestedSingleStepperSection getNestedSection() {
        return this.nestedSection;
    }

    @NotNull
    public final StepperOptionsWrapper getOptionsWrapper() {
        return this.optionsWrapper;
    }

    @NotNull
    public final ParentSingleStepperSection getParentSection() {
        return this.parentSection;
    }

    @Nullable
    public final String getParentSectionSubtitle() {
        return this.parentSectionSubtitle;
    }

    public final boolean getShowNestedOptionsOnParentChange() {
        return this.showNestedOptionsOnParentChange;
    }

    @NotNull
    public final QuestionnaireStepperNumberPicker.Listener getStepperListener() {
        return this.stepperListener;
    }

    public final boolean getWarningInitialVisibility() {
        return this.warningInitialVisibility;
    }

    @NotNull
    public final String getWarningText() {
        return this.warningText;
    }

    public final float getZLayer() {
        return this.zLayer;
    }

    public int hashCode() {
        int iHashCode = this.parentSection.hashCode() * 31;
        String str = this.parentSectionSubtitle;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.optionsWrapper.hashCode()) * 31;
        NestedSingleStepperSection nestedSingleStepperSection = this.nestedSection;
        int iHashCode3 = (iHashCode2 + (nestedSingleStepperSection == null ? 0 : nestedSingleStepperSection.hashCode())) * 31;
        StepperOptionsWrapper stepperOptionsWrapper = this.nestedOptionsWrapper;
        return ((((((((((((iHashCode3 + (stepperOptionsWrapper != null ? stepperOptionsWrapper.hashCode() : 0)) * 31) + this.listener.hashCode()) * 31) + this.stepperListener.hashCode()) * 31) + this.warningText.hashCode()) * 31) + Boolean.hashCode(this.warningInitialVisibility)) * 31) + Boolean.hashCode(this.showNestedOptionsOnParentChange)) * 31) + Float.hashCode(this.zLayer);
    }

    @NotNull
    public String toString() {
        return "ParentSingleStepperSectionData(parentSection=" + this.parentSection + ", parentSectionSubtitle=" + this.parentSectionSubtitle + ", optionsWrapper=" + this.optionsWrapper + ", nestedSection=" + this.nestedSection + ", nestedOptionsWrapper=" + this.nestedOptionsWrapper + ", listener=" + this.listener + ", stepperListener=" + this.stepperListener + ", warningText=" + this.warningText + ", warningInitialVisibility=" + this.warningInitialVisibility + ", showNestedOptionsOnParentChange=" + this.showNestedOptionsOnParentChange + ", zLayer=" + this.zLayer + ")";
    }
}
