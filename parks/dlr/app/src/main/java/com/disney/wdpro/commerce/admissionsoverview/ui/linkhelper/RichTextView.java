package com.disney.wdpro.commerce.admissionsoverview.ui.linkhelper;

import android.content.Context;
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
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/RichTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mAccessibilityHelper", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/LinkAccessibilityHelper;", "init", "", "setText", "text", "", "type", "Landroid/widget/TextView$BufferType;", "hasLinks", "", "dispatchHoverEvent", "event", "Landroid/view/MotionEvent;", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RichTextView extends AppCompatTextView {

    @NotNull
    private static final String ANNOTATION_LINK = "link";

    @NotNull
    private static final String ANNOTATION_TEXT_APPEARANCE = "textAppearance";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "RichTextView";

    @Nullable
    private LinkAccessibilityHelper mAccessibilityHelper;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/RichTextView$Companion;", "", "<init>", "()V", "TAG", "", "ANNOTATION_LINK", "ANNOTATION_TEXT_APPEARANCE", "getRichText", "", "context", "Landroid/content/Context;", "text", "replaceSpan", "", "spannable", "Landroid/text/Spannable;", "oldSpan", "newSpan", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CharSequence getRichText(@NotNull Context context, @NotNull CharSequence text) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            if (!(text instanceof Spanned)) {
                return text;
            }
            SpannableString spannableString = new SpannableString(text);
            Annotation[] annotationArr = (Annotation[]) spannableString.getSpans(0, spannableString.length(), Annotation.class);
            Intrinsics.checkNotNull(annotationArr);
            for (Annotation annotation : annotationArr) {
                String key = annotation.getKey();
                if (Intrinsics.areEqual(RichTextView.ANNOTATION_TEXT_APPEARANCE, key)) {
                    int identifier = context.getResources().getIdentifier(annotation.getValue(), "style", context.getPackageName());
                    if (identifier == 0) {
                        LogInstrumentation.w(RichTextView.TAG, "Cannot find resource: " + identifier);
                    }
                    replaceSpan(spannableString, annotation, new TextAppearanceSpan(context, identifier));
                } else if (Intrinsics.areEqual(RichTextView.ANNOTATION_LINK, key)) {
                    String value = annotation.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    replaceSpan(spannableString, annotation, new LinkSpan(value));
                }
            }
            return spannableString;
        }

        public final void replaceSpan(@NotNull Spannable spannable, @Nullable Object oldSpan, @Nullable Object newSpan) {
            Intrinsics.checkNotNullParameter(spannable, "spannable");
            int spanStart = spannable.getSpanStart(oldSpan);
            int spanEnd = spannable.getSpanEnd(oldSpan);
            spannable.removeSpan(oldSpan);
            spannable.setSpan(newSpan, spanStart, spanEnd, 0);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RichTextView(@Nullable Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
        init();
    }

    private final boolean hasLinks(CharSequence text) {
        return (text instanceof Spanned) && ((ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class)).length > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void init() {
        LinkAccessibilityHelper linkAccessibilityHelper = new LinkAccessibilityHelper(this);
        this.mAccessibilityHelper = linkAccessibilityHelper;
        r0.n0(this, linkAccessibilityHelper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected boolean dispatchHoverEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LinkAccessibilityHelper linkAccessibilityHelper = this.mAccessibilityHelper;
        if (linkAccessibilityHelper != null) {
            Intrinsics.checkNotNull(linkAccessibilityHelper);
            if (linkAccessibilityHelper.dispatchHoverEvent(event)) {
                return true;
            }
        }
        return super/*android.view.View*/.dispatchHoverEvent(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(@NotNull CharSequence text, @NotNull TextView.BufferType type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        Companion companion = INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CharSequence richText = companion.getRichText(context, text);
        super/*android.widget.TextView*/.setText(richText, type);
        boolean zHasLinks = hasLinks(richText);
        setMovementMethod(zHasLinks ? LinkMovementMethod.getInstance() : null);
        setFocusable(zHasLinks);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RichTextView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        init();
    }
}
