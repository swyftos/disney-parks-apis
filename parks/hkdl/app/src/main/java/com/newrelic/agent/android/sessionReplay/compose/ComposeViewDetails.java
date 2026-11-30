package com.newrelic.agent.android.sessionReplay.compose;

import android.graphics.Rect;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionUtils;
import d3.a0;
import d3.j;
import d3.n;
import d3.o;
import d3.v;
import e2.g;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import u2.h0;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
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
    public final v semanticsNode;
    public final int viewId;
    public final String viewName;

    public ComposeViewDetails(v vVar, float f) {
        this.semanticsNode = vVar;
        this.density = f;
        androidx.compose.ui.layout.v placeable = ReflectionUtils.getPlaceable(ReflectionUtils.getLayoutNode(vVar));
        this.backgroundColor = extractBackgroundColor(vVar);
        g gVarK = vVar.k();
        vVar.r().w().forEach(new Consumer() { // from class: com.newrelic.agent.android.sessionReplay.compose.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ComposeViewDetails.a(this.a, (h0) obj);
            }
        });
        int i = (int) (gVarK.i() / f);
        int iL = (int) (gVarK.l() / f);
        int iJ = (int) (gVarK.j() / f);
        int iE = (int) (gVarK.e() / f);
        if (gVarK != new g(0.0f, 0.0f, 0.0f, 0.0f) && placeable != null) {
            iJ = i + ((int) (placeable.P0() / f));
            iE = iL + ((int) (placeable.C0() / f));
        }
        this.frame = new Rect(i, iL, iJ, iE);
        this.isHidden = extractVisibility(vVar);
        this.viewName = extractViewName(vVar);
        this.viewId = vVar.q();
        this.parentId = generateParentId(vVar);
    }

    public static /* synthetic */ void a(ComposeViewDetails composeViewDetails, h0 h0Var) {
        composeViewDetails.getClass();
        if (!h0Var.b().toString().contains("androidx.compose.foundation.layout.PaddingElement")) {
            if (h0Var.b().toString().contains(ComposeSessionReplayConstants.ReflectionFields.BACKGROUND_ELEMENT_CLASS)) {
                try {
                    composeViewDetails.backgroundColor = SemanticsNodeUtil.INSTANCE.getBackgroundColor(h0Var.b());
                    return;
                } catch (ClassNotFoundException unused) {
                    return;
                }
            }
            return;
        }
        try {
            composeViewDetails.paddingTop = ReflectionUtils.getPaddingTop(h0Var.b());
            composeViewDetails.paddingBottom = ReflectionUtils.getPaddingBottom(h0Var.b());
            composeViewDetails.paddingLeft = ReflectionUtils.getPaddingStart(h0Var.b());
            composeViewDetails.paddingRight = ReflectionUtils.getPaddingEnd(h0Var.b());
        } catch (ClassNotFoundException unused2) {
            composeViewDetails.paddingTop = 0.0f;
            composeViewDetails.paddingBottom = 0.0f;
            composeViewDetails.paddingLeft = 0.0f;
            composeViewDetails.paddingRight = 0.0f;
        }
    }

    private String extractBackgroundColor(v vVar) {
        return "transparent";
    }

    private String extractViewName(v vVar) {
        j jVar;
        o oVarP = vVar.p();
        a0 a0Var = a0.a;
        if (oVarP.f(a0Var.D()) && (jVar = (j) vVar.p().i(a0Var.D())) != null) {
            return "Compose" + jVar;
        }
        if (vVar.p().f(a0Var.J())) {
            return "ComposeText";
        }
        if (vVar.p().f(n.a.l())) {
            return "ComposeButton";
        }
        return vVar.p().f(a0Var.d()) ? "ComposeView" : "ComposeNode";
    }

    private boolean extractVisibility(v vVar) {
        try {
            g gVarX = vVar.x();
            return gVarX.n() <= 0.0f || gVarX.h() <= 0.0f;
        } catch (NoSuchMethodError unused) {
            g gVarK = vVar.k();
            return gVarK.n() <= 0.0f || gVarK.h() <= 0.0f;
        }
    }

    private String generateBackgroundColorCss() {
        StringBuilder sb = new StringBuilder();
        String str = this.backgroundColor;
        if (str != null && !str.isEmpty() && !this.backgroundColor.equals("transparent")) {
            sb.append("background-color: #");
            sb.append(this.backgroundColor);
            sb.append(";");
        }
        return sb.toString();
    }

    private String generateComposeCss() {
        StringBuilder sb = new StringBuilder();
        if (this.semanticsNode.p().f(a0.a.J())) {
            sb.append("display: flex;");
            sb.append("align-items: center;");
            sb.append("justify-content: center;");
        }
        return sb.toString();
    }

    private int generateParentId(v vVar) {
        v vVarT = vVar.t();
        if (vVarT != null) {
            return generateStableId(vVarT);
        }
        return 0;
    }

    private String generatePositionCss() {
        return "position: fixed;left: " + this.frame.left + "px;top: " + this.frame.top + "px;width: " + this.frame.width() + "px;height: " + this.frame.height() + "px;padding-top:" + this.paddingTop + "px;";
    }

    private int generateStableId(v vVar) {
        return vVar.q();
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

    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder();
        String cssSelector = getCssSelector();
        sb.append(" #");
        sb.append(cssSelector);
        sb.append(" {");
        sb.append(" ");
        sb.append(generateInlineCSS());
        return sb.toString();
    }

    public String generateInlineCSS() {
        StringBuilder sb = new StringBuilder();
        sb.append(generatePositionCss());
        sb.append(" ");
        sb.append(generateBackgroundColorCss());
        sb.append(" ");
        sb.append(generateComposeCss());
        if (this.isHidden) {
            sb.append("visibility: hidden;");
        }
        return sb.toString();
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getCssSelector() {
        return this.viewName + "-" + this.viewId;
    }

    public Rect getFrame() {
        return this.frame;
    }

    public String getText() {
        return hasText() ? ((List) this.semanticsNode.p().i(a0.a.J())).toString() : "";
    }

    public int getViewId() {
        return this.viewId;
    }

    public String getViewName() {
        return this.viewName;
    }

    public boolean hasText() {
        v vVar = this.semanticsNode;
        return vVar != null && vVar.p().f(a0.a.J());
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.viewId), this.frame, this.backgroundColor, Boolean.valueOf(this.isHidden), this.viewName);
    }

    public boolean isHidden() {
        return this.isHidden;
    }
}
