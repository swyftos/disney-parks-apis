package com.newrelic.agent.android.sessionReplay;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.newrelic.agent.android.sessionReplay.internal.ViewBackgroundHelper;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ViewDetails {
    public final float alpha;
    public final String backgroundColor;
    public final Drawable backgroundDrawable;
    public final float density;
    public final Rect frame;
    public final boolean isHidden;
    public final int parentId;
    public final int viewId;
    public final String viewName;

    public String getCssSelector() {
        return this.viewName + "-" + this.viewId;
    }

    public boolean isVisible() {
        if (this.isHidden || this.alpha <= 0.0f) {
            return false;
        }
        return this.frame.width() > 0 || this.frame.height() > 0;
    }

    public boolean isClear() {
        return this.alpha <= 1.0f;
    }

    public ViewDetails(View view) {
        float f = view.getContext().getResources().getDisplayMetrics().density;
        this.density = f;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f2 = iArr[0] / f;
        boolean z = true;
        int i = (int) f2;
        int i2 = (int) (iArr[1] / f);
        this.frame = new Rect(i, i2, (int) (i + (view.getWidth() / f)), (int) (i2 + (view.getHeight() / f)));
        this.backgroundColor = ViewBackgroundHelper.getBackgroundColor(view);
        this.backgroundDrawable = view.getBackground();
        this.alpha = view.getAlpha();
        if (view.getVisibility() != 8 && view.getVisibility() != 4) {
            z = false;
        }
        this.isHidden = z;
        this.viewName = view.getClass().getSimpleName();
        this.viewId = getStableId(view);
        if (view.getParent() instanceof ViewGroup) {
            this.parentId = getStableId((ViewGroup) view.getParent());
        } else {
            this.parentId = 0;
        }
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

    public float getAlpha() {
        return this.alpha;
    }

    public boolean isHidden() {
        return this.isHidden;
    }

    public String getViewName() {
        return this.viewName;
    }

    public String getCSSSelector() {
        return this.viewName + "-" + this.viewId;
    }

    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder();
        String cSSSelector = getCSSSelector();
        sb.append(" #");
        sb.append(cSSSelector);
        sb.append(" {");
        sb.append(" ");
        sb.append(generateInlineCSS());
        return sb.toString();
    }

    public String generateInlineCSS() {
        return ((CharSequence) generatePositionCss()) + " " + generateBackgroundColorCss();
    }

    private StringBuilder generatePositionCss() {
        StringBuilder sb = new StringBuilder();
        sb.append("position: fixed;");
        sb.append("left: ");
        sb.append(this.frame.left);
        sb.append("px;");
        sb.append("top: ");
        sb.append(this.frame.top);
        sb.append("px;");
        sb.append("width: ");
        sb.append(this.frame.width());
        sb.append("px;");
        sb.append("height: ");
        sb.append(this.frame.height());
        sb.append("px;");
        sb.append("line-height: ");
        sb.append(this.frame.height());
        sb.append("px;");
        return sb;
    }

    private String generateBackgroundColorCss() {
        StringBuilder sb = new StringBuilder();
        if (!this.backgroundColor.isEmpty()) {
            sb.append("background-color: ");
            sb.append(this.backgroundColor);
            sb.append(";");
        }
        Drawable drawable = this.backgroundDrawable;
        if (drawable != null && (drawable instanceof GradientDrawable)) {
            ViewBackgroundHelper.getBackGroundFromDrawable(sb, (GradientDrawable) drawable, this.density);
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ViewDetails viewDetails = (ViewDetails) obj;
            if (this.viewId == viewDetails.viewId && Float.compare(viewDetails.alpha, this.alpha) == 0 && this.isHidden == viewDetails.isHidden && Objects.equals(this.frame, viewDetails.frame) && Objects.equals(this.backgroundColor, viewDetails.backgroundColor) && Objects.equals(this.viewName, viewDetails.viewName)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.viewId), this.frame, this.backgroundColor, Float.valueOf(this.alpha), Boolean.valueOf(this.isHidden), this.viewName);
    }

    private int getStableId(View view) {
        Integer numValueOf = (Integer) view.getTag(-876067254);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            view.setTag(-876067254, numValueOf);
        }
        return numValueOf.intValue();
    }
}
