package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0004HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003Jk\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceConflictDialog;", "", "names", "", "", "conflictDialogTitle", "conflictDialogMessage", "conflictDialogActiveButton", "conflictDialogInactiveButton", "shouldShowRemoveAndProceed", "", "onRemoveAndProceed", "Lkotlin/Function0;", "", "onChooseAnotherExperience", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getNames", "()Ljava/util/List;", "getConflictDialogTitle", "()Ljava/lang/String;", "getConflictDialogMessage", "getConflictDialogActiveButton", "getConflictDialogInactiveButton", "getShouldShowRemoveAndProceed", "()Z", "getOnRemoveAndProceed", "()Lkotlin/jvm/functions/Function0;", "getOnChooseAnotherExperience", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SHDRChooseAnExperienceConflictDialog {
    private final String conflictDialogActiveButton;
    private final String conflictDialogInactiveButton;
    private final String conflictDialogMessage;
    private final String conflictDialogTitle;
    private final List<String> names;
    private final Function0 onChooseAnotherExperience;
    private final Function0 onRemoveAndProceed;
    private final boolean shouldShowRemoveAndProceed;

    public SHDRChooseAnExperienceConflictDialog(List<String> names, String conflictDialogTitle, String conflictDialogMessage, String conflictDialogActiveButton, String conflictDialogInactiveButton, boolean z, Function0 onRemoveAndProceed, Function0 onChooseAnotherExperience) {
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(conflictDialogTitle, "conflictDialogTitle");
        Intrinsics.checkNotNullParameter(conflictDialogMessage, "conflictDialogMessage");
        Intrinsics.checkNotNullParameter(conflictDialogActiveButton, "conflictDialogActiveButton");
        Intrinsics.checkNotNullParameter(conflictDialogInactiveButton, "conflictDialogInactiveButton");
        Intrinsics.checkNotNullParameter(onRemoveAndProceed, "onRemoveAndProceed");
        Intrinsics.checkNotNullParameter(onChooseAnotherExperience, "onChooseAnotherExperience");
        this.names = names;
        this.conflictDialogTitle = conflictDialogTitle;
        this.conflictDialogMessage = conflictDialogMessage;
        this.conflictDialogActiveButton = conflictDialogActiveButton;
        this.conflictDialogInactiveButton = conflictDialogInactiveButton;
        this.shouldShowRemoveAndProceed = z;
        this.onRemoveAndProceed = onRemoveAndProceed;
        this.onChooseAnotherExperience = onChooseAnotherExperience;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SHDRChooseAnExperienceConflictDialog copy$default(SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog, List list, String str, String str2, String str3, String str4, boolean z, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sHDRChooseAnExperienceConflictDialog.names;
        }
        if ((i & 2) != 0) {
            str = sHDRChooseAnExperienceConflictDialog.conflictDialogTitle;
        }
        if ((i & 4) != 0) {
            str2 = sHDRChooseAnExperienceConflictDialog.conflictDialogMessage;
        }
        if ((i & 8) != 0) {
            str3 = sHDRChooseAnExperienceConflictDialog.conflictDialogActiveButton;
        }
        if ((i & 16) != 0) {
            str4 = sHDRChooseAnExperienceConflictDialog.conflictDialogInactiveButton;
        }
        if ((i & 32) != 0) {
            z = sHDRChooseAnExperienceConflictDialog.shouldShowRemoveAndProceed;
        }
        if ((i & 64) != 0) {
            function0 = sHDRChooseAnExperienceConflictDialog.onRemoveAndProceed;
        }
        if ((i & 128) != 0) {
            function1 = sHDRChooseAnExperienceConflictDialog.onChooseAnotherExperience;
        }
        Function0 function2 = function0;
        Function0 function3 = function1;
        String str5 = str4;
        boolean z2 = z;
        return sHDRChooseAnExperienceConflictDialog.copy(list, str, str2, str3, str5, z2, function2, function3);
    }

    public final List<String> component1() {
        return this.names;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConflictDialogTitle() {
        return this.conflictDialogTitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConflictDialogMessage() {
        return this.conflictDialogMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConflictDialogActiveButton() {
        return this.conflictDialogActiveButton;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConflictDialogInactiveButton() {
        return this.conflictDialogInactiveButton;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getShouldShowRemoveAndProceed() {
        return this.shouldShowRemoveAndProceed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Function0 getOnRemoveAndProceed() {
        return this.onRemoveAndProceed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Function0 getOnChooseAnotherExperience() {
        return this.onChooseAnotherExperience;
    }

    public final SHDRChooseAnExperienceConflictDialog copy(List<String> names, String conflictDialogTitle, String conflictDialogMessage, String conflictDialogActiveButton, String conflictDialogInactiveButton, boolean shouldShowRemoveAndProceed, Function0 onRemoveAndProceed, Function0 onChooseAnotherExperience) {
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(conflictDialogTitle, "conflictDialogTitle");
        Intrinsics.checkNotNullParameter(conflictDialogMessage, "conflictDialogMessage");
        Intrinsics.checkNotNullParameter(conflictDialogActiveButton, "conflictDialogActiveButton");
        Intrinsics.checkNotNullParameter(conflictDialogInactiveButton, "conflictDialogInactiveButton");
        Intrinsics.checkNotNullParameter(onRemoveAndProceed, "onRemoveAndProceed");
        Intrinsics.checkNotNullParameter(onChooseAnotherExperience, "onChooseAnotherExperience");
        return new SHDRChooseAnExperienceConflictDialog(names, conflictDialogTitle, conflictDialogMessage, conflictDialogActiveButton, conflictDialogInactiveButton, shouldShowRemoveAndProceed, onRemoveAndProceed, onChooseAnotherExperience);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SHDRChooseAnExperienceConflictDialog)) {
            return false;
        }
        SHDRChooseAnExperienceConflictDialog sHDRChooseAnExperienceConflictDialog = (SHDRChooseAnExperienceConflictDialog) other;
        return Intrinsics.areEqual(this.names, sHDRChooseAnExperienceConflictDialog.names) && Intrinsics.areEqual(this.conflictDialogTitle, sHDRChooseAnExperienceConflictDialog.conflictDialogTitle) && Intrinsics.areEqual(this.conflictDialogMessage, sHDRChooseAnExperienceConflictDialog.conflictDialogMessage) && Intrinsics.areEqual(this.conflictDialogActiveButton, sHDRChooseAnExperienceConflictDialog.conflictDialogActiveButton) && Intrinsics.areEqual(this.conflictDialogInactiveButton, sHDRChooseAnExperienceConflictDialog.conflictDialogInactiveButton) && this.shouldShowRemoveAndProceed == sHDRChooseAnExperienceConflictDialog.shouldShowRemoveAndProceed && Intrinsics.areEqual(this.onRemoveAndProceed, sHDRChooseAnExperienceConflictDialog.onRemoveAndProceed) && Intrinsics.areEqual(this.onChooseAnotherExperience, sHDRChooseAnExperienceConflictDialog.onChooseAnotherExperience);
    }

    public final String getConflictDialogActiveButton() {
        return this.conflictDialogActiveButton;
    }

    public final String getConflictDialogInactiveButton() {
        return this.conflictDialogInactiveButton;
    }

    public final String getConflictDialogMessage() {
        return this.conflictDialogMessage;
    }

    public final String getConflictDialogTitle() {
        return this.conflictDialogTitle;
    }

    public final List<String> getNames() {
        return this.names;
    }

    public final Function0 getOnChooseAnotherExperience() {
        return this.onChooseAnotherExperience;
    }

    public final Function0 getOnRemoveAndProceed() {
        return this.onRemoveAndProceed;
    }

    public final boolean getShouldShowRemoveAndProceed() {
        return this.shouldShowRemoveAndProceed;
    }

    public int hashCode() {
        return (((((((((((((this.names.hashCode() * 31) + this.conflictDialogTitle.hashCode()) * 31) + this.conflictDialogMessage.hashCode()) * 31) + this.conflictDialogActiveButton.hashCode()) * 31) + this.conflictDialogInactiveButton.hashCode()) * 31) + Boolean.hashCode(this.shouldShowRemoveAndProceed)) * 31) + this.onRemoveAndProceed.hashCode()) * 31) + this.onChooseAnotherExperience.hashCode();
    }

    public String toString() {
        return "SHDRChooseAnExperienceConflictDialog(names=" + this.names + ", conflictDialogTitle=" + this.conflictDialogTitle + ", conflictDialogMessage=" + this.conflictDialogMessage + ", conflictDialogActiveButton=" + this.conflictDialogActiveButton + ", conflictDialogInactiveButton=" + this.conflictDialogInactiveButton + ", shouldShowRemoveAndProceed=" + this.shouldShowRemoveAndProceed + ", onRemoveAndProceed=" + this.onRemoveAndProceed + ", onChooseAnotherExperience=" + this.onChooseAnotherExperience + ")";
    }
}
