package com.newrelic.agent.android.sessionReplay.compose;

import android.graphics.Rect;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class ComposeViewDetails {
    public String backgroundColor;
    public final float density;
    public final Rect frame;
    public final boolean isHidden;
    public float paddingBottom;
    public float paddingLeft;
    public float paddingRight;
    public float paddingTop;
    public final int parentId;
    public final SemanticsNode semanticsNode;
    public final int viewId;
    public final String viewName;

    public String getCssSelector() {
        return this.viewName + "-" + this.viewId;
    }

    public ComposeViewDetails(SemanticsNode semanticsNode, float f) {
        this.semanticsNode = semanticsNode;
        this.density = f;
        Placeable placeable = ReflectionUtils.getPlaceable(ReflectionUtils.getLayoutNode(semanticsNode));
        this.backgroundColor = extractBackgroundColor(semanticsNode);
        androidx.compose.ui.geometry.Rect boundsInRoot = semanticsNode.getBoundsInRoot();
        semanticsNode.getLayoutInfo().getModifierInfo().forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f$0.m637xd0716215((ModifierInfo) obj);
            }
        });
        int left = (int) (boundsInRoot.getLeft() / f);
        int top = (int) (boundsInRoot.getTop() / f);
        int right = (int) (boundsInRoot.getRight() / f);
        int bottom = (int) (boundsInRoot.getBottom() / f);
        if (boundsInRoot != new androidx.compose.ui.geometry.Rect(0.0f, 0.0f, 0.0f, 0.0f) && placeable != null) {
            right = left + ((int) (placeable.getWidth() / f));
            bottom = top + ((int) (placeable.getHeight() / f));
        }
        this.frame = new Rect(left, top, right, bottom);
        this.isHidden = extractVisibility(semanticsNode);
        this.viewName = extractViewName(semanticsNode);
        this.viewId = semanticsNode.getId();
        this.parentId = generateParentId(semanticsNode);
    }

    /* JADX INFO: renamed from: lambda$new$0$com-newrelic-agent-android-sessionReplay-compose-ComposeViewDetails, reason: not valid java name */
    /* synthetic */ void m637xd0716215(ModifierInfo modifierInfo) {
        if (modifierInfo.getModifier().toString().contains("androidx.compose.foundation.layout.PaddingElement")) {
            try {
                this.paddingTop = ReflectionUtils.getPaddingTop(modifierInfo.getModifier());
                this.paddingBottom = ReflectionUtils.getPaddingBottom(modifierInfo.getModifier());
                this.paddingLeft = ReflectionUtils.getPaddingStart(modifierInfo.getModifier());
                this.paddingRight = ReflectionUtils.getPaddingEnd(modifierInfo.getModifier());
                return;
            } catch (ClassNotFoundException unused) {
                this.paddingTop = 0.0f;
                this.paddingBottom = 0.0f;
                this.paddingLeft = 0.0f;
                this.paddingRight = 0.0f;
                return;
            }
        }
        if (modifierInfo.getModifier().toString().contains(ComposeSessionReplayConstants.ReflectionFields.BACKGROUND_ELEMENT_CLASS)) {
            try {
                this.backgroundColor = SemanticsNodeUtil.INSTANCE.getBackgroundColor(modifierInfo.getModifier());
            } catch (ClassNotFoundException unused2) {
            }
        }
    }

    private String extractBackgroundColor(SemanticsNode semanticsNode) {
        return "transparent";
    }

    private boolean extractVisibility(SemanticsNode semanticsNode) {
        try {
            androidx.compose.ui.geometry.Rect touchBoundsInRoot = semanticsNode.getTouchBoundsInRoot();
            return touchBoundsInRoot.getWidth() <= 0.0f || touchBoundsInRoot.getHeight() <= 0.0f;
        } catch (NoSuchMethodError unused) {
            androidx.compose.ui.geometry.Rect boundsInRoot = semanticsNode.getBoundsInRoot();
            return boundsInRoot.getWidth() <= 0.0f || boundsInRoot.getHeight() <= 0.0f;
        }
    }

    private String extractViewName(SemanticsNode semanticsNode) {
        Role role;
        if (semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getRole()) && (role = (Role) semanticsNode.getConfig().get(SemanticsProperties.INSTANCE.getRole())) != null) {
            return "Compose" + role;
        }
        if (semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getText())) {
            return "ComposeText";
        }
        if (semanticsNode.getConfig().contains(SemanticsActions.INSTANCE.getOnClick())) {
            return "ComposeButton";
        }
        if (semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getContentDescription())) {
            return "ComposeView";
        }
        return "ComposeNode";
    }

    private int generateStableId(SemanticsNode semanticsNode) {
        return semanticsNode.getId();
    }

    private int generateParentId(SemanticsNode semanticsNode) {
        SemanticsNode parent = semanticsNode.getParent();
        if (parent != null) {
            return generateStableId(parent);
        }
        return 0;
    }

    public int getViewId() {
        return this.viewId;
    }

    public Rect getFrame() {
        return this.frame;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public boolean isHidden() {
        return this.isHidden;
    }

    public String getViewName() {
        return this.viewName;
    }

    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(" #");
        sb.append(getCssSelector()).append(" { ").append(generateInlineCSS());
        return sb.toString();
    }

    public String generateInlineCSS() {
        StringBuilder sb = new StringBuilder();
        sb.append(generatePositionCss()).append(" ").append(generateBackgroundColorCss()).append(" ").append(generateComposeCss());
        if (this.isHidden) {
            sb.append("visibility: hidden;");
        }
        return sb.toString();
    }

    private String generatePositionCss() {
        StringBuilder sb = new StringBuilder("position: fixed;left: ");
        sb.append(this.frame.left).append("px;top: ").append(this.frame.top).append("px;width: ").append(this.frame.width()).append("px;height: ").append(this.frame.height()).append("px;padding-top:").append(this.paddingTop).append("px;");
        return sb.toString();
    }

    private String generateBackgroundColorCss() {
        StringBuilder sb = new StringBuilder();
        String str = this.backgroundColor;
        if (str != null && !str.isEmpty() && !this.backgroundColor.equals("transparent")) {
            sb.append("background-color: #").append(this.backgroundColor).append(";");
        }
        return sb.toString();
    }

    private String generateComposeCss() {
        StringBuilder sb = new StringBuilder();
        if (this.semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getText())) {
            sb.append("display: flex;align-items: center;justify-content: center;");
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ComposeViewDetails composeViewDetails = (ComposeViewDetails) obj;
            if (this.viewId == composeViewDetails.viewId && this.isHidden == composeViewDetails.isHidden && Objects.equals(this.frame, composeViewDetails.frame) && Objects.equals(this.backgroundColor, composeViewDetails.backgroundColor) && Objects.equals(this.viewName, composeViewDetails.viewName)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.viewId), this.frame, this.backgroundColor, Boolean.valueOf(this.isHidden), this.viewName);
    }

    public boolean hasText() {
        SemanticsNode semanticsNode = this.semanticsNode;
        return semanticsNode != null && semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getText());
    }

    public String getText() {
        if (hasText()) {
            return ((List) this.semanticsNode.getConfig().get(SemanticsProperties.INSTANCE.getText())).toString();
        }
        return "";
    }
}
