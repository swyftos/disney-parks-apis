package com.disney.wdpro.commercecheckout.ui.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Annotation;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.r0;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.util.LinkAccessibilityHelper;
import com.disney.wdpro.commercecheckout.util.LinkSpan;
import com.disney.wdpro.support.util.b;

/* JADX INFO: loaded from: classes35.dex */
public class RichTextView extends AppCompatTextView {
    private static final String ANNOTATION_LINK = "link";
    private static final String ANNOTATION_TEXT_APPEARANCE = "textAppearance";
    private static final String TAG = "RichTextView";
    private boolean enlargeTouchArea;
    private LinkAccessibilityHelper mAccessibilityHelper;

    public RichTextView(Context context) {
        super(context);
        this.enlargeTouchArea = false;
        setupAttributes(context, null);
        init(context);
    }

    public static CharSequence getRichText(Context context, CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        SpannableString spannableString = new SpannableString(charSequence);
        for (Annotation annotation : (Annotation[]) spannableString.getSpans(0, spannableString.length(), Annotation.class)) {
            String key = annotation.getKey();
            if (ANNOTATION_TEXT_APPEARANCE.equals(key)) {
                int identifier = context.getResources().getIdentifier(annotation.getValue(), "style", context.getPackageName());
                if (identifier == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Cannot find resource: ");
                    sb.append(identifier);
                }
                replaceSpan(spannableString, annotation, new TextAppearanceSpan(context, identifier));
            } else if (ANNOTATION_LINK.equals(key)) {
                replaceSpan(spannableString, annotation, new LinkSpan(annotation.getValue()));
            }
        }
        return spannableString;
    }

    private boolean hasLinks(CharSequence charSequence) {
        return (charSequence instanceof Spanned) && ((ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class)).length > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init(Context context) {
        LinkAccessibilityHelper linkAccessibilityHelper = new LinkAccessibilityHelper(this, context, this.enlargeTouchArea);
        this.mAccessibilityHelper = linkAccessibilityHelper;
        r0.n0(this, linkAccessibilityHelper);
    }

    public static void replaceSpan(Spannable spannable, Object obj, Object obj2) {
        int spanStart = spannable.getSpanStart(obj);
        int spanEnd = spannable.getSpanEnd(obj);
        spannable.removeSpan(obj);
        spannable.setSpan(obj2, spanStart, spanEnd, 0);
    }

    private void setupAttributes(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RichTextView);
            this.enlargeTouchArea = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RichTextView_enlargeTouchArea, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        LinkAccessibilityHelper linkAccessibilityHelper = this.mAccessibilityHelper;
        if (linkAccessibilityHelper == null || !linkAccessibilityHelper.dispatchHoverEvent(motionEvent)) {
            return super/*android.view.View*/.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence richText = getRichText(getContext(), charSequence);
        super/*android.widget.TextView*/.setText(richText, bufferType);
        boolean zHasLinks = hasLinks(richText);
        setMovementMethod(null);
        if (zHasLinks && !b.u(getContext()).x()) {
            setMovementMethod(LinkMovementMethod.getInstance());
        }
        setFocusable(zHasLinks);
    }

    public RichTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.enlargeTouchArea = false;
        setupAttributes(context, attributeSet);
        init(context);
    }
}
