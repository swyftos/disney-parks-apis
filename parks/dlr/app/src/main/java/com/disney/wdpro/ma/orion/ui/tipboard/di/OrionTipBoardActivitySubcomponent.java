package com.disney.wdpro.ma.orion.ui.tipboard.di;

import com.disney.wdpro.ma.orion.ui.experiences.di.OrionExperienceTimeFragmentSubComponent;
import com.disney.wdpro.ma.orion.ui.tipboard.OrionTipboardActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/tipboard/di/OrionTipBoardActivitySubcomponent;", "", "inject", "", "activity", "Lcom/disney/wdpro/ma/orion/ui/tipboard/OrionTipboardActivity;", "getExperienceTimeFragmentSubComponentBuilder", "Lcom/disney/wdpro/ma/orion/ui/experiences/di/OrionExperienceTimeFragmentSubComponent$Builder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionTipBoardActivitySubcomponent {
    @NotNull
    OrionExperienceTimeFragmentSubComponent.Builder getExperienceTimeFragmentSubComponentBuilder();

    void inject(@NotNull OrionTipboardActivity activity);
}
