package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsRecyclerModelWrapper;", "", "dietaryRequestsHeaderDescriptionRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsHeaderDescriptionRecyclerModel;", "dietaryRequestsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsRecyclerModel;", "accessibilityRequestsHeaderDescriptionRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionRecyclerModel;", "accessibilityRequestsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsRecyclerModel;", "aboutSpecialRequestsRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsRecyclerModel;", "learnMoreRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsHeaderDescriptionRecyclerModel;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionRecyclerModel;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsRecyclerModel;Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreRecyclerModel;)V", "getDietaryRequestsHeaderDescriptionRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsHeaderDescriptionRecyclerModel;", "getDietaryRequestsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/DietaryRequestsRecyclerModel;", "getAccessibilityRequestsHeaderDescriptionRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsHeaderDescriptionRecyclerModel;", "getAccessibilityRequestsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AccessibilityRequestsRecyclerModel;", "getAboutSpecialRequestsRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/AboutSpecialRequestsRecyclerModel;", "getLearnMoreRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/LearnMoreRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialRequestsRecyclerModelWrapper {

    @NotNull
    private final AboutSpecialRequestsRecyclerModel aboutSpecialRequestsRecyclerModel;

    @Nullable
    private final AccessibilityRequestsHeaderDescriptionRecyclerModel accessibilityRequestsHeaderDescriptionRecyclerModel;

    @Nullable
    private final AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel;

    @Nullable
    private final DietaryRequestsHeaderDescriptionRecyclerModel dietaryRequestsHeaderDescriptionRecyclerModel;

    @Nullable
    private final DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel;

    @NotNull
    private final LearnMoreRecyclerModel learnMoreRecyclerModel;

    public SpecialRequestsRecyclerModelWrapper() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    public final AboutSpecialRequestsRecyclerModel getAboutSpecialRequestsRecyclerModel() {
        return this.aboutSpecialRequestsRecyclerModel;
    }

    @Nullable
    public final AccessibilityRequestsHeaderDescriptionRecyclerModel getAccessibilityRequestsHeaderDescriptionRecyclerModel() {
        return this.accessibilityRequestsHeaderDescriptionRecyclerModel;
    }

    @Nullable
    public final AccessibilityRequestsRecyclerModel getAccessibilityRequestsRecyclerModel() {
        return this.accessibilityRequestsRecyclerModel;
    }

    @Nullable
    public final DietaryRequestsHeaderDescriptionRecyclerModel getDietaryRequestsHeaderDescriptionRecyclerModel() {
        return this.dietaryRequestsHeaderDescriptionRecyclerModel;
    }

    @Nullable
    public final DietaryRequestsRecyclerModel getDietaryRequestsRecyclerModel() {
        return this.dietaryRequestsRecyclerModel;
    }

    @NotNull
    public final LearnMoreRecyclerModel getLearnMoreRecyclerModel() {
        return this.learnMoreRecyclerModel;
    }

    public SpecialRequestsRecyclerModelWrapper(@Nullable DietaryRequestsHeaderDescriptionRecyclerModel dietaryRequestsHeaderDescriptionRecyclerModel, @Nullable DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel, @Nullable AccessibilityRequestsHeaderDescriptionRecyclerModel accessibilityRequestsHeaderDescriptionRecyclerModel, @Nullable AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel, @NotNull AboutSpecialRequestsRecyclerModel aboutSpecialRequestsRecyclerModel, @NotNull LearnMoreRecyclerModel learnMoreRecyclerModel) {
        Intrinsics.checkNotNullParameter(aboutSpecialRequestsRecyclerModel, "aboutSpecialRequestsRecyclerModel");
        Intrinsics.checkNotNullParameter(learnMoreRecyclerModel, "learnMoreRecyclerModel");
        this.dietaryRequestsHeaderDescriptionRecyclerModel = dietaryRequestsHeaderDescriptionRecyclerModel;
        this.dietaryRequestsRecyclerModel = dietaryRequestsRecyclerModel;
        this.accessibilityRequestsHeaderDescriptionRecyclerModel = accessibilityRequestsHeaderDescriptionRecyclerModel;
        this.accessibilityRequestsRecyclerModel = accessibilityRequestsRecyclerModel;
        this.aboutSpecialRequestsRecyclerModel = aboutSpecialRequestsRecyclerModel;
        this.learnMoreRecyclerModel = learnMoreRecyclerModel;
    }

    public /* synthetic */ SpecialRequestsRecyclerModelWrapper(DietaryRequestsHeaderDescriptionRecyclerModel dietaryRequestsHeaderDescriptionRecyclerModel, DietaryRequestsRecyclerModel dietaryRequestsRecyclerModel, AccessibilityRequestsHeaderDescriptionRecyclerModel accessibilityRequestsHeaderDescriptionRecyclerModel, AccessibilityRequestsRecyclerModel accessibilityRequestsRecyclerModel, AboutSpecialRequestsRecyclerModel aboutSpecialRequestsRecyclerModel, LearnMoreRecyclerModel learnMoreRecyclerModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : dietaryRequestsHeaderDescriptionRecyclerModel, (i & 2) != 0 ? null : dietaryRequestsRecyclerModel, (i & 4) != 0 ? null : accessibilityRequestsHeaderDescriptionRecyclerModel, (i & 8) != 0 ? null : accessibilityRequestsRecyclerModel, (i & 16) != 0 ? new AboutSpecialRequestsRecyclerModel() : aboutSpecialRequestsRecyclerModel, (i & 32) != 0 ? new LearnMoreRecyclerModel(null, 1, null) : learnMoreRecyclerModel);
    }
}
