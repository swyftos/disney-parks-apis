package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.di.OrionFlexModsModifyExperienceSubcomponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/di/OrionFlexModsActivitySubcomponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFlowActivity;", "flexModsModifyExperienceSubcomponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/di/OrionFlexModsModifyExperienceSubcomponent$Builder;", "getFlexModsModifyExperienceSubcomponentBuilder", "()Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/di/OrionFlexModsModifyExperienceSubcomponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionFlexModsActivitySubcomponent {
    @NotNull
    OrionFlexModsModifyExperienceSubcomponent.Builder getFlexModsModifyExperienceSubcomponentBuilder();

    void inject(@NotNull OrionFlexModsFlowActivity activity);
}
