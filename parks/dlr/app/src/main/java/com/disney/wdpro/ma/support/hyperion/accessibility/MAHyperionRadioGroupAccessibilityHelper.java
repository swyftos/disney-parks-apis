package com.disney.wdpro.ma.support.hyperion.accessibility;

import com.disney.wdpro.ma.accessibility.helper.MAAccessibilityRadioGroupHelper;
import com.disney.wdpro.ma.accessibility.model.MAAccessibilityData;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/accessibility/MAHyperionRadioGroupAccessibilityHelper;", "Lcom/disney/wdpro/ma/accessibility/helper/MAAccessibilityRadioGroupHelper;", "addToMap", "", "id", "", "data", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibilityData;", "getData", "announceAccessibilityMessage", "radioIconButton", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "setContentDescription", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAHyperionRadioGroupAccessibilityHelper extends MAAccessibilityRadioGroupHelper {
    void addToMap(@NotNull String id, @NotNull MAAccessibilityData data);

    void announceAccessibilityMessage(@NotNull MAHyperionRadioIconButton radioIconButton);

    @Nullable
    MAAccessibilityData getData(@Nullable String id);

    void setContentDescription(@NotNull MAHyperionRadioIconButton radioIconButton);
}
