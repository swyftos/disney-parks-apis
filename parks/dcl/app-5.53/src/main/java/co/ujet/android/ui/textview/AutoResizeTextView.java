package co.ujet.android.ui.textview;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoResizeTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001b\u0018\u0000 52\u00020\u0001:\u000256B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ*\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\fH\u0002J0\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0014J(\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0014J(\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0007H\u0014J\b\u0010,\u001a\u00020\u001cH\u0002J\u0018\u0010-\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0002J\u0018\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\fH\u0016J\u0010\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\fH\u0016J\u0018\u00102\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u00020\fH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lco/ujet/android/ui/textview/AutoResizeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "addEllipsis", "", "mTextSize", "", "maxTextSize", "minTextSize", "needsResize", "spacingAdd", "spacingMult", "textResizeListener", "Lco/ujet/android/ui/textview/AutoResizeTextView$OnTextResizeListener;", "getTextHeight", "source", "", "paint", "Landroid/text/TextPaint;", "width", "textSize", "onLayout", "", "changed", "left", "top", "right", "bottom", "onSizeChanged", "w", "h", "oldw", "oldh", "onTextChanged", MessagingConstants.ContentCard.UIKeys.TEXT, "start", "before", "after", "resetTextSize", "resizeText", "height", "setLineSpacing", "add", "mult", "setTextSize", "size", "unit", "Companion", "OnTextResizeListener", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutoResizeTextView extends AppCompatTextView {
    public static final String ELLIPSIS = "...";
    public static final float MIN_TEXT_SIZE = 20.0f;
    private boolean addEllipsis;
    private float mTextSize;
    private float maxTextSize;
    private float minTextSize;
    private boolean needsResize;
    private float spacingAdd;
    private float spacingMult;
    private OnTextResizeListener textResizeListener;

    /* JADX INFO: compiled from: AutoResizeTextView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\t"}, d2 = {"Lco/ujet/android/ui/textview/AutoResizeTextView$OnTextResizeListener;", "", "onTextResize", "", "textView", "Landroid/widget/TextView;", "oldSize", "", "newSize", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface OnTextResizeListener {
        void onTextResize(TextView textView, float oldSize, float newSize);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoResizeTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AutoResizeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AutoResizeTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public AutoResizeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mTextSize = getTextSize();
        this.minTextSize = 20.0f;
        this.spacingMult = 1.0f;
        this.addEllipsis = true;
    }

    protected void onTextChanged(CharSequence text, int start, int before, int after) {
        Intrinsics.checkNotNullParameter(text, MessagingConstants.ContentCard.UIKeys.TEXT);
        this.needsResize = true;
        resetTextSize();
    }

    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (w == oldw && h == oldh) {
            return;
        }
        this.needsResize = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextSize(float size) {
        super/*android.widget.TextView*/.setTextSize(size);
        this.mTextSize = getTextSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextSize(int unit, float size) {
        super.setTextSize(unit, size);
        this.mTextSize = getTextSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLineSpacing(float add, float mult) {
        super/*android.widget.TextView*/.setLineSpacing(add, mult);
        this.spacingMult = mult;
        this.spacingAdd = add;
    }

    private final void resetTextSize() {
        float f = this.mTextSize;
        if (f > 0.0f) {
            super.setTextSize(0, f);
            this.maxTextSize = this.mTextSize;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (changed || this.needsResize) {
            resizeText(((right - left) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((bottom - top) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        }
        super.onLayout(changed, left, top, right, bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void resizeText(int width, int height) {
        float fMax;
        CharSequence text = getText();
        if (text == null || text.length() == 0 || height <= 0 || width <= 0 || this.mTextSize == 0.0f) {
            return;
        }
        if (getTransformationMethod() != null) {
            setText(getTransformationMethod().getTransformation(getText(), this));
        }
        float textSize = getPaint().getTextSize();
        float f = this.maxTextSize;
        if (f > 0.0f) {
            fMax = Math.min(this.mTextSize, f);
        } else {
            fMax = this.mTextSize;
        }
        CharSequence text2 = getText();
        TextPaint paint = getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "paint");
        int textHeight = getTextHeight(text2, paint, width, fMax);
        while (textHeight > height) {
            float f2 = this.minTextSize;
            if (fMax <= f2) {
                break;
            }
            fMax = Math.max(fMax - 2, f2);
            CharSequence text3 = getText();
            TextPaint paint2 = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint2, "paint");
            textHeight = getTextHeight(text3, paint2, width, fMax);
        }
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        if (resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context)) {
            CharSequence text4 = getText();
            TextPaint paint3 = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint3, "paint");
            textHeight = getTextHeight(text4, paint3, width, textSize);
            fMax = textSize;
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        if (!resizeTextAccessibilityUtil.isLargeTextAccessibilityEnabled(context2) && this.addEllipsis && textHeight > height && fMax == this.minTextSize) {
            TextPaint textPaint = new TextPaint(getPaint());
            StaticLayout staticLayout = new StaticLayout(getText(), textPaint, width, Layout.Alignment.ALIGN_NORMAL, this.spacingMult, this.spacingAdd, false);
            if (staticLayout.getLineCount() > 0) {
                int lineForVertical = staticLayout.getLineForVertical(height) - 1;
                if (lineForVertical < 0) {
                    setText("");
                } else {
                    int lineStart = staticLayout.getLineStart(lineForVertical);
                    int lineEnd = staticLayout.getLineEnd(lineForVertical);
                    float lineWidth = staticLayout.getLineWidth(lineForVertical);
                    float fMeasureText = textPaint.measureText(ELLIPSIS);
                    while (true) {
                        CharSequence charSequence = null;
                        if (width >= lineWidth + fMeasureText) {
                            break;
                        }
                        CharSequence text5 = getText();
                        if (text5 != null) {
                            CharSequence charSequenceSubSequence = text5.subSequence(lineStart, lineEnd);
                            lineEnd--;
                            charSequence = charSequenceSubSequence;
                        }
                        lineWidth = textPaint.measureText(String.valueOf(charSequence));
                    }
                    CharSequence text6 = getText();
                    setText(((Object) (text6 != null ? text6.subSequence(0, lineEnd) : null)) + ELLIPSIS);
                }
            }
        }
        setTextSize(0, fMax);
        setLineSpacing(this.spacingAdd, this.spacingMult);
        OnTextResizeListener onTextResizeListener = this.textResizeListener;
        if (onTextResizeListener != null) {
            onTextResizeListener.onTextResize(this, textSize, fMax);
        }
        this.needsResize = false;
    }

    private final int getTextHeight(CharSequence source, TextPaint paint, int width, float textSize) {
        TextPaint textPaint = new TextPaint(paint);
        textPaint.setTextSize(textSize);
        return new StaticLayout(source, textPaint, width, Layout.Alignment.ALIGN_NORMAL, this.spacingMult, this.spacingAdd, true).getHeight();
    }
}
