package com.go.disney.disneycruise.util;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.tagmanager.DataLayer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkAccessibilityHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\"\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\u0012\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\rH\u0002J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\"H\u0002J\u001a\u0010'\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\"2\u0006\u0010(\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/util/LinkAccessibilityHelper;", "Landroidx/customview/widget/ExploreByTouchHelper;", "linkTextView", "Landroid/widget/TextView;", "context", "Landroid/content/Context;", "linkAccessibilityId", "", "<init>", "(Landroid/widget/TextView;Landroid/content/Context;Ljava/lang/String;)V", "viewRect", "Landroid/graphics/Rect;", "getVirtualViewAt", "", "x", "", "y", "getVisibleVirtualViews", "", "virtualViewIds", "", "onPopulateEventForVirtualView", "virtualViewId", DataLayer.EVENT_KEY, "Landroid/view/accessibility/AccessibilityEvent;", "onPopulateNodeForVirtualView", "info", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "onPerformActionForVirtualView", "", OnBoardMetricsAnalyticsConstants.ACTION, "arguments", "Landroid/os/Bundle;", "getSpanForOffset", "Landroid/text/style/ClickableSpan;", "offset", "getTextForSpan", "", "span", "getBoundsForSpan", "outRect", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nLinkAccessibilityHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkAccessibilityHelper.kt\ncom/go/disney/disneycruise/util/LinkAccessibilityHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public final class LinkAccessibilityHelper extends ExploreByTouchHelper {
    private final Context context;
    private final String linkAccessibilityId;
    private final TextView linkTextView;
    private final Rect viewRect;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ LinkAccessibilityHelper(TextView textView, Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textView, context, (i & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkAccessibilityHelper(TextView textView, Context context, String str) {
        super(textView);
        Intrinsics.checkNotNullParameter(textView, "linkTextView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.linkTextView = textView;
        this.context = context;
        this.linkAccessibilityId = str;
        this.viewRect = new Rect();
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

    protected void getVisibleVirtualViews(List<Integer> virtualViewIds) {
        Intrinsics.checkNotNullParameter(virtualViewIds, "virtualViewIds");
        CharSequence text = this.linkTextView.getText();
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            Iterator it = ArrayIteratorKt.iterator((ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class));
            while (it.hasNext()) {
                virtualViewIds.add(Integer.valueOf(spanned.getSpanStart((ClickableSpan) it.next())));
            }
        }
    }

    protected void onPopulateEventForVirtualView(int virtualViewId, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, DataLayer.EVENT_KEY);
        ClickableSpan spanForOffset = getSpanForOffset(virtualViewId);
        if (spanForOffset != null) {
            event.setContentDescription(((Object) getTextForSpan(spanForOffset)) + "link.");
            return;
        }
        DLog.e("LinkAccessibilityHelper", new Object[]{"LinkSpan is null for offset: " + virtualViewId});
        event.setContentDescription(this.linkTextView.getText());
    }

    protected void onPopulateNodeForVirtualView(int virtualViewId, AccessibilityNodeInfoCompat info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String str = this.linkAccessibilityId;
        if (str != null) {
            info.setViewIdResourceName(str);
        }
        ClickableSpan spanForOffset = getSpanForOffset(virtualViewId);
        if (spanForOffset != null) {
            ContentDescriptionBuilder contentDescriptionBuilder = new ContentDescriptionBuilder(this.context);
            contentDescriptionBuilder.append(getTextForSpan(spanForOffset).toString());
            contentDescriptionBuilder.appendWithSeparator("link.");
            info.setContentDescription(contentDescriptionBuilder.toString());
        } else {
            DLog.e("LinkAccessibilityHelper", new Object[]{"LinkSpan is null for offset: " + virtualViewId});
            info.setContentDescription(this.linkTextView.getText());
        }
        info.setFocusable(true);
        info.setClickable(true);
        getBoundsForSpan(spanForOffset, this.viewRect);
        if (this.viewRect.isEmpty()) {
            DLog.e("LinkAccessibilityHelper", new Object[]{"LinkSpan bounds is empty for: " + virtualViewId});
            this.viewRect.set(0, 0, 1, 1);
        }
        info.setBoundsInParent(this.viewRect);
        info.addAction(16);
    }

    protected boolean onPerformActionForVirtualView(int virtualViewId, int action, Bundle arguments) {
        if (action != 16) {
            return false;
        }
        ClickableSpan spanForOffset = getSpanForOffset(virtualViewId);
        if (spanForOffset != null) {
            spanForOffset.onClick(this.linkTextView);
            return true;
        }
        DLog.e("LinkAccessibilityHelper", new Object[]{"LinkSpan is null for offset: " + virtualViewId});
        return false;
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

    /* JADX INFO: compiled from: LinkAccessibilityHelper.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J \u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/util/LinkAccessibilityHelper$Companion;", "", "<init>", "()V", "TAG", "", "LINK", "getOffsetForPosition", "", "view", "Landroid/widget/TextView;", "x", "", "y", "convertToLocalHorizontalCoordinate", "getLineAtCoordinate", "getOffsetAtCoordinate", "line", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getOffsetForPosition(TextView view, float x, float y) {
            if (view.getLayout() == null) {
                return -1;
            }
            return getOffsetAtCoordinate(view, getLineAtCoordinate(view, y), x);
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
    }
}
