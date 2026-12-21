package co.ujet.android.app.chat.view;

import android.content.Context;
import android.util.AttributeSet;
import co.ujet.android.internal.Configuration;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.SystemMessageStyle;
import co.ujet.android.ui.util.DesignUtil;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.shape.ShapeAppearanceModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, d2 = {"Lco/ujet/android/app/chat/view/CustomMaterialButtonToggleGroup;", "Lcom/google/android/material/button/MaterialButtonToggleGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CustomMaterialButtonToggleGroup extends MaterialButtonToggleGroup {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomMaterialButtonToggleGroup(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onMeasure(int i, int i2) {
        String cornerRadius;
        ChatStyles chatStyles;
        SystemMessageStyle systemMessages;
        super.onMeasure(i, i2);
        UjetStylesOptions ujetStylesOptions = Configuration.Companion.a().v;
        ButtonStyle buttonStyle = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null || (systemMessages = chatStyles.getSystemMessages()) == null) ? null : systemMessages.getButtonStyle();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (buttonStyle == null || (cornerRadius = buttonStyle.getCornerRadius()) == null) {
            return;
        }
        float fDpToPx = DesignUtil.dpToPx(context, Float.parseFloat(cornerRadius));
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            MaterialButton childAt = getChildAt(i3);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.google.android.material.button.MaterialButton");
            MaterialButton materialButton = childAt;
            if (materialButton.getVisibility() != 8) {
                ShapeAppearanceModel.Builder builder = materialButton.getShapeAppearanceModel().toBuilder();
                Intrinsics.checkNotNullExpressionValue(builder, "button.shapeAppearanceModel.toBuilder()");
                materialButton.setShapeAppearanceModel(builder.setTopLeftCornerSize(fDpToPx).setBottomLeftCornerSize(fDpToPx).setTopRightCornerSize(fDpToPx).setBottomRightCornerSize(fDpToPx).build());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomMaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
