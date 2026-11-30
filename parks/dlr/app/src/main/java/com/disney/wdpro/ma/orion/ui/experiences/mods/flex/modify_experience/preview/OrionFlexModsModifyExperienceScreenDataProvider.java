package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.preview;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContent;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.OrionFlexModsModifyExperienceFragmentViewModel;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import w3.a;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/preview/OrionFlexModsModifyExperienceScreenDataProvider;", "Lw3/a;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "<init>", "()V", "getAvailabilityServiceFailure", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "Lkotlin/sequences/Sequence;", "values", "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexModsModifyExperienceScreenDataProvider implements a<OrionFlexModsModifyExperienceFragmentViewModel.UiState> {

    @NotNull
    private static final String LOREM = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Phasellus nisi nibh, commodo vel lacus in, volutpat lobortis metus. Nullam sed congue odio, ac lobortis libero.";

    @NotNull
    private final Sequence<OrionFlexModsModifyExperienceFragmentViewModel.UiState> values = SequencesKt.sequenceOf(getAvailabilityServiceFailure());
    public static final int $stable = 8;

    private final OrionFlexModsModifyExperienceFragmentViewModel.UiState getAvailabilityServiceFailure() {
        return new OrionFlexModsModifyExperienceFragmentViewModel.UiState.AvailabilityServiceFailure(new OrionFlexModsModifyExperienceScreenContent.ModsExperiencesLoadingFailedError(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), new TextWithAccessibility("Title AvailabilityServiceFailure", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Description Lorem ipsum dolor sit amet, consectetur adipiscing elit. Phasellus nisi nibh, commodo vel lacus in, volutpat lobortis metus. Nullam sed congue odio, ac lobortis libero.", (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility("Retry", (String) null, 2, (DefaultConstructorMarker) null)), new Throwable(), new Function0() { // from class: k10.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
    }

    public /* bridge */ int getCount() {
        return super.getCount();
    }

    @NotNull
    public Sequence<OrionFlexModsModifyExperienceFragmentViewModel.UiState> getValues() {
        return this.values;
    }
}
