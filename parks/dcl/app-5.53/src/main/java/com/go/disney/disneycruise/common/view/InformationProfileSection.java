package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.vo.Hyperlink;
import com.go.disney.disneycruise.vo.TextWithHyperlink;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InformationProfileSection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0002¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/view/InformationProfileSection;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setUpdateProfileText", "", "textWithHyperlink", "Lcom/go/disney/disneycruise/vo/TextWithHyperlink;", "setLabelLoggedAsText", "text", "", "isAccessibilityEnabled", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class InformationProfileSection extends ConstraintLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public InformationProfileSection(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ InformationProfileSection(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public InformationProfileSection(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_common_update_profile_item, (ViewGroup) this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUpdateProfileText(final TextWithHyperlink textWithHyperlink) {
        String label;
        Intrinsics.checkNotNullParameter(textWithHyperlink, "textWithHyperlink");
        ((TextView) findViewById(R$id.updateProfile)).setText(textWithHyperlink.getText());
        Hyperlink hyperlink = textWithHyperlink.getHyperlink();
        if (hyperlink == null || (label = hyperlink.getLabel()) == null) {
            return;
        }
        ((TextView) findViewById(R$id.updateProfileLink)).setText(label);
        ((TextView) findViewById(R$id.updateProfileLink)).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.InformationProfileSection$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InformationProfileSection.setUpdateProfileText$lambda$2$lambda$0(textWithHyperlink, view);
            }
        });
        ((LinearLayout) findViewById(R$id.updateProfileContainer)).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.view.InformationProfileSection$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InformationProfileSection.setUpdateProfileText$lambda$2$lambda$1(this.f$0, view);
            }
        });
        ((LinearLayout) findViewById(R$id.updateProfileContainer)).setContentDescription(textWithHyperlink.getText() + label);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpdateProfileText$lambda$2$lambda$0(TextWithHyperlink textWithHyperlink, View view) {
        OnHyperlinkClickListener listener = textWithHyperlink.getListener();
        if (listener != null) {
            listener.onHyperlinkClicked(textWithHyperlink.getHyperlink().getLink());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setUpdateProfileText$lambda$2$lambda$1(InformationProfileSection informationProfileSection, View view) {
        if (informationProfileSection.isAccessibilityEnabled()) {
            ((TextView) informationProfileSection.findViewById(R$id.updateProfileLink)).performClick();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setLabelLoggedAsText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) findViewById(R$id.loginEmailText)).setText(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isAccessibilityEnabled() {
        Object systemService = getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }
}
