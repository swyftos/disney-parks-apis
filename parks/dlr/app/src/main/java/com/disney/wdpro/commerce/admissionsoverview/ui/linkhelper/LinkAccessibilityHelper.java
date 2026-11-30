package com.disney.wdpro.commerce.admissionsoverview.ui.linkhelper;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.customview.widget.a;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J)\u0010*\u001a\u00020)2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010-\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/LinkAccessibilityHelper;", "Landroidx/customview/widget/a;", "Landroid/widget/TextView;", "linkTextView", "<init>", "(Landroid/widget/TextView;)V", "", "offset", "Landroid/text/style/ClickableSpan;", "getSpanForOffset", "(I)Landroid/text/style/ClickableSpan;", "span", "", "getTextForSpan", "(Landroid/text/style/ClickableSpan;)Ljava/lang/CharSequence;", "Landroid/graphics/Rect;", "outRect", "getBoundsForSpan", "(Landroid/text/style/ClickableSpan;Landroid/graphics/Rect;)Landroid/graphics/Rect;", "", "x", "y", "getVirtualViewAt", "(FF)I", "", "virtualViewIds", "", "getVisibleVirtualViews", "(Ljava/util/List;)V", "virtualViewId", "Landroid/view/accessibility/AccessibilityEvent;", "event", "onPopulateEventForVirtualView", "(ILandroid/view/accessibility/AccessibilityEvent;)V", "Ly4/j;", "info", "onPopulateNodeForVirtualView", "(ILy4/j;)V", CheckoutConstants.ANALYTICS_COMMERCE_ACTION_KEY, "Landroid/os/Bundle;", "arguments", "", "onPerformActionForVirtualView", "(IILandroid/os/Bundle;)Z", "Landroid/widget/TextView;", "viewRect", "Landroid/graphics/Rect;", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class LinkAccessibilityHelper extends a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "LinkAccessibilityHelper";

    @NotNull
    private final TextView linkTextView;

    @NotNull
    private final Rect viewRect;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J \u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/linkhelper/LinkAccessibilityHelper$Companion;", "", "<init>", "()V", "TAG", "", "getOffsetForPosition", "", "view", "Landroid/widget/TextView;", "x", "", "y", "convertToLocalHorizontalCoordinate", "getLineAtCoordinate", "getOffsetAtCoordinate", "line", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final float convertToLocalHorizontalCoordinate(TextView view, float x) {
            return Math.min((view.getWidth() - view.getTotalPaddingRight()) - 1, Math.max(0.0f, x - view.getTotalPaddingLeft())) + view.getScrollX();
        }

        private final int getLineAtCoordinate(TextView view, float y) {
            return view.getLayout().getLineForVertical((int) (Math.min((view.getHeight() - view.getTotalPaddingBottom()) - 1, Math.max(0.0f, y - view.getTotalPaddingTop())) + view.getScrollY()));
        }

        private final int getOffsetAtCoordinate(TextView view, int line, float x) {
            return view.getLayout().getOffsetForHorizontal(line, convertToLocalHorizontalCoordinate(view, x));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getOffsetForPosition(TextView view, float x, float y) {
            if (view.getLayout() == null) {
                return -1;
            }
            return getOffsetAtCoordinate(view, getLineAtCoordinate(view, y), x);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkAccessibilityHelper(@NotNull TextView textView) {
        super(textView);
        Intrinsics.checkNotNullParameter(textView, "linkTextView");
        this.linkTextView = textView;
        this.viewRect = new Rect();
    }

    private final Rect getBoundsForSpan(ClickableSpan span, Rect outRect) {
        Layout layout;
        CharSequence text = this.linkTextView.getText();
        outRect.setEmpty();
        if ((text instanceof Spanned) && (layout = this.linkTextView.getLayout()) != null) {
            Spanned spanned = (Spanned) text;
            int spanStart = spanned.getSpanStart(span);
            int spanEnd = spanned.getSpanEnd(span);
            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
            int lineForOffset = layout.getLineForOffset(spanStart);
            int lineForOffset2 = layout.getLineForOffset(spanEnd);
            layout.getLineBounds(lineForOffset, outRect);
            if (lineForOffset2 == lineForOffset) {
                outRect.left = (int) Math.min(primaryHorizontal, primaryHorizontal2);
                outRect.right = (int) Math.max(primaryHorizontal, primaryHorizontal2);
            } else if (layout.getParagraphDirection(lineForOffset) == -1) {
                outRect.right = (int) primaryHorizontal;
            } else {
                outRect.left = (int) primaryHorizontal;
            }
            outRect.offset(this.linkTextView.getTotalPaddingLeft(), this.linkTextView.getTotalPaddingTop());
        }
        return outRect;
    }

    private final ClickableSpan getSpanForOffset(int offset) {
        CharSequence text = this.linkTextView.getText();
        if (!(text instanceof Spanned)) {
            return null;
        }
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(offset, offset, ClickableSpan.class);
        if (clickableSpanArr.length == 1) {
            return clickableSpanArr[0];
        }
        return null;
    }

    private final CharSequence getTextForSpan(ClickableSpan span) {
        CharSequence text = this.linkTextView.getText();
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            return spanned.subSequence(spanned.getSpanStart(span), spanned.getSpanEnd(span));
        }
        Intrinsics.checkNotNull(text);
        return text;
    }

    protected int getVirtualViewAt(float x, float y) {
        CharSequence text = this.linkTextView.getText();
        if (!(text instanceof Spanned)) {
            return Integer.MIN_VALUE;
        }
        int offsetForPosition = INSTANCE.getOffsetForPosition(this.linkTextView, x, y);
        Spanned spanned = (Spanned) text;
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForPosition, offsetForPosition, ClickableSpan.class);
        if (clickableSpanArr.length == 1) {
            return spanned.getSpanStart(clickableSpanArr[0]);
        }
        return Integer.MIN_VALUE;
    }

    protected void getVisibleVirtualViews(@NotNull List<Integer> virtualViewIds) {
        Intrinsics.checkNotNullParameter(virtualViewIds, "virtualViewIds");
        CharSequence text = this.linkTextView.getText();
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
            Intrinsics.checkNotNull(clickableSpanArr);
            for (ClickableSpan clickableSpan : clickableSpanArr) {
                virtualViewIds.add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
            }
        }
    }

    protected boolean onPerformActionForVirtualView(int virtualViewId, int action, @Nullable Bundle arguments) {
        if (action != 16) {
            return false;
        }
        ClickableSpan spanForOffset = getSpanForOffset(virtualViewId);
        if (spanForOffset != null) {
            spanForOffset.onClick(this.linkTextView);
            return true;
        }
        LogInstrumentation.e(TAG, "LinkSpan is null for offset: " + virtualViewId);
        return false;
    }

    protected void onPopulateEventForVirtualView(int virtualViewId, @NotNull AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ClickableSpan spanForOffset = getSpanForOffset(virtualViewId);
        if (spanForOffset != null) {
            event.setContentDescription(getTextForSpan(spanForOffset));
            return;
        }
        LogInstrumentation.e(TAG, "LinkSpan is null for offset: " + virtualViewId);
        event.setContentDescription(this.linkTextView.getText());
    }

    protected void onPopulateNodeForVirtualView(int virtualViewId, @NotNull j info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ClickableSpan spanForOffset = getSpanForOffset(virtualViewId);
        if (spanForOffset != null) {
            info.u0(getTextForSpan(spanForOffset));
        } else {
            LogInstrumentation.e(TAG, "LinkSpan is null for offset: " + virtualViewId);
            info.u0(this.linkTextView.getText());
        }
        info.B0(true);
        info.r0(true);
        getBoundsForSpan(spanForOffset, this.viewRect);
        if (this.viewRect.isEmpty()) {
            LogInstrumentation.e(TAG, "LinkSpan bounds is empty for: " + virtualViewId);
            this.viewRect.set(0, 0, 1, 1);
        }
        info.m0(this.viewRect);
        info.a(16);
    }
}
