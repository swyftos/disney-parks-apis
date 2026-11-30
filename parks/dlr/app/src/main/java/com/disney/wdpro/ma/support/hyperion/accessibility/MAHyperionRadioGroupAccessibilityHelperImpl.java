package com.disney.wdpro.ma.support.hyperion.accessibility;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.accessibility.model.MAAccessibilityData;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\bH\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/accessibility/MAHyperionRadioGroupAccessibilityHelperImpl;", "Lcom/disney/wdpro/ma/support/hyperion/accessibility/MAHyperionRadioGroupAccessibilityHelper;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "uniqueIdToAccessibilityDataMap", "", "", "Lcom/disney/wdpro/ma/accessibility/model/MAAccessibilityData;", "addToMap", "", "id", "data", "getData", "getAccessibilityMessage", "getOnAnnounceAccessibilityMessage", "announceAccessibilityMessage", "radioIconButton", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "setContentDescription", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAHyperionRadioGroupAccessibilityHelperImpl implements MAHyperionRadioGroupAccessibilityHelper, MAViewAccessibilityExtensions {

    @NotNull
    private final Map<String, MAAccessibilityData> uniqueIdToAccessibilityDataMap = new LinkedHashMap();

    @Override // com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper
    public void addToMap(@NotNull String id, @NotNull MAAccessibilityData data) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        this.uniqueIdToAccessibilityDataMap.put(id, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper
    public void announceAccessibilityMessage(@NotNull MAHyperionRadioIconButton radioIconButton) {
        Intrinsics.checkNotNullParameter(radioIconButton, "radioIconButton");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(radioIconButton))) {
            MAHyperionRadioIconButton.RadioIconData radioIconData = radioIconButton.getRadioIconData();
            String uniqueId = radioIconData != null ? radioIconData.getUniqueId() : null;
            MAAccessibilityData mAAccessibilityData = this.uniqueIdToAccessibilityDataMap.get(uniqueId);
            MAAccessibilityData mAAccessibilityDataCopy$default = mAAccessibilityData != null ? MAAccessibilityData.copy$default(mAAccessibilityData, (String) null, radioIconButton.isRadioBtnChecked(), 0, 0, false, 29, (Object) null) : null;
            if (uniqueId == null || mAAccessibilityDataCopy$default == null) {
                return;
            }
            radioIconButton.announceForAccessibility(getOnAnnounceAccessibilityMessage(mAAccessibilityDataCopy$default));
        }
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @NotNull
    public String getAccessibilityMessage(@NotNull MAAccessibilityData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.isChecked() ? "selected" : "unselected";
        String str2 = data.getSetCustomPositionalText() ? "guest" : "";
        return data.getText() + ", radio button, " + str + ", " + str2 + ", " + data.getPosition() + " of " + data.getTotalCount();
    }

    @Override // com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper
    @Nullable
    public MAAccessibilityData getData(@Nullable String id) {
        return this.uniqueIdToAccessibilityDataMap.get(id);
    }

    @NotNull
    public String getOnAnnounceAccessibilityMessage(@NotNull MAAccessibilityData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return getAccessibilityMessage(data);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.support.hyperion.accessibility.MAHyperionRadioGroupAccessibilityHelper
    public void setContentDescription(@NotNull MAHyperionRadioIconButton radioIconButton) {
        Intrinsics.checkNotNullParameter(radioIconButton, "radioIconButton");
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(getAccessibilityManager(radioIconButton))) {
            MAHyperionRadioIconButton.RadioIconData radioIconData = radioIconButton.getRadioIconData();
            String uniqueId = radioIconData != null ? radioIconData.getUniqueId() : null;
            MAAccessibilityData mAAccessibilityData = this.uniqueIdToAccessibilityDataMap.get(uniqueId);
            MAAccessibilityData mAAccessibilityDataCopy$default = mAAccessibilityData != null ? MAAccessibilityData.copy$default(mAAccessibilityData, (String) null, radioIconButton.isRadioBtnChecked(), 0, 0, false, 29, (Object) null) : null;
            if (uniqueId == null || mAAccessibilityDataCopy$default == null) {
                return;
            }
            this.uniqueIdToAccessibilityDataMap.put(uniqueId, mAAccessibilityDataCopy$default);
            radioIconButton.setContentDescription(getAccessibilityMessage(mAAccessibilityDataCopy$default));
        }
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }
}
