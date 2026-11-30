package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.appcompat.widget.AppCompatTextView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.OverLinkMovementMethod;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.lang.reflect.Field;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 i2\u00020\u0001:\u0004fghiB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u00103\u001a\u0002042\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u00105\u001a\u00020\rH\u0016J\u000e\u00106\u001a\u0002042\u0006\u00107\u001a\u00020\u0017J\u0012\u00108\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010:\u001a\u000204H\u0002J\u000e\u0010;\u001a\u0002042\u0006\u0010\u001b\u001a\u00020\rJ\b\u0010<\u001a\u000204H\u0002J\b\u0010=\u001a\u000204H\u0002J\b\u0010>\u001a\u000204H\u0002J\b\u0010?\u001a\u000204H\u0002J\u0012\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0019H\u0002J\u0018\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020'2\u0006\u0010F\u001a\u00020DH\u0002J\u0010\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u00020\u0017H\u0002J\u0010\u0010I\u001a\u0002042\u0006\u0010B\u001a\u00020\u0019H\u0002J\u000e\u0010\u0015\u001a\u0002042\u0006\u0010J\u001a\u00020\nJ\u0010\u0010K\u001a\u0002042\u0006\u0010L\u001a\u00020\nH\u0016J\u000e\u0010M\u001a\u0002042\u0006\u0010N\u001a\u00020'J\u0010\u0010O\u001a\u0002042\b\b\u0001\u0010+\u001a\u00020\nJ\u000e\u0010P\u001a\u0002042\u0006\u0010Q\u001a\u00020'J\u0010\u0010R\u001a\u0002042\b\b\u0001\u0010,\u001a\u00020\nJ\u000e\u0010S\u001a\u0002042\u0006\u0010T\u001a\u00020'J\u0010\u0010U\u001a\u0002042\b\b\u0001\u0010V\u001a\u00020\nJ\u0010\u0010W\u001a\u0002042\b\b\u0001\u0010.\u001a\u00020\nJ\u000e\u0010X\u001a\u0002042\u0006\u0010\"\u001a\u00020\rJ\b\u0010Y\u001a\u000204H\u0002J\b\u0010Z\u001a\u000204H\u0002J\u0012\u0010[\u001a\u0002042\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0010\u0010b\u001a\u0002042\b\u0010c\u001a\u0004\u0018\u00010]J\u0010\u0010d\u001a\u0002042\b\u0010e\u001a\u0004\u0018\u000102R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020'X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\\\u001a\u0004\u0018\u00010]X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010a¨\u0006j"}, d2 = {"Lcom/disney/wdpro/support/views/CustomExpandableTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animating", "", "getAnimating", "()Z", "setAnimating", "(Z)V", "isClosed", "setClosed", "mMaxLines", "initWidth", "originalText", "", "openSpannableStr", "Landroid/text/SpannableStringBuilder;", "closeSpannableStr", "hasAnimation", "openAnim", "Landroid/view/animation/Animation;", "closeAnim", "openHeight", "closeHeight", "expandable", "closeInNewLine", "openSuffixSpan", "Landroid/text/SpannableString;", "closeSuffixSpan", "openSuffixStr", "", "closeSuffixStr", "titleStr", "space", "openSuffixColor", "closeSuffixColor", "titleColor", "linkColor", "onClickListener", "Landroid/view/View$OnClickListener;", "charSequenceToSpannableHandler", "Lcom/disney/wdpro/support/views/CustomExpandableTextView$CharSequenceToSpannableHandler;", "initialize", "", "hasOverlappingRendering", "setOriginalText", "original", "hasEnCharCount", "str", "switchOpenClose", "setHasAnimation", "open", UIProperty.action_type_close, "executeOpenAnim", "executeCloseAnim", "createStaticLayout", "Landroid/text/Layout;", "spannable", "getFloatField", "", "fieldName", "defaultValue", "charSequenceToSpannable", "charSequence", "applyLinkColor", UIProperty.width, "setMaxLines", "maxLines", "setOpenSuffix", "openSuffix", "setOpenSuffixColor", "setCloseSuffix", "closeSuffix", "setCloseSuffixColor", "setTitleSuffix", "titleSuffix", "setTitleColor", "color", "setLinkColor", "setCloseInNewLine", "updateOpenSuffixSpan", "updateCloseSuffixSpan", "setOnClickListener", "openCloseCallback", "Lcom/disney/wdpro/support/views/CustomExpandableTextView$OpenAndCloseCallback;", "getOpenCloseCallback", "()Lcom/disney/wdpro/support/views/CustomExpandableTextView$OpenAndCloseCallback;", "setOpenCloseCallback", "(Lcom/disney/wdpro/support/views/CustomExpandableTextView$OpenAndCloseCallback;)V", "setOpenAndCloseCallback", "callback", "setCharSequenceToSpannableHandler", "handler", "OpenAndCloseCallback", "CharSequenceToSpannableHandler", "ExpandCollapseAnimation", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomExpandableTextView extends AppCompatTextView {
    private static final int DEFAULT_MAX_LINE = 3;
    private volatile boolean animating;
    private CharSequenceToSpannableHandler charSequenceToSpannableHandler;
    private Animation closeAnim;
    private int closeHeight;
    private boolean closeInNewLine;
    private SpannableStringBuilder closeSpannableStr;
    private int closeSuffixColor;
    private SpannableString closeSuffixSpan;
    private String closeSuffixStr;
    private boolean expandable;
    private boolean hasAnimation;
    private int initWidth;
    private boolean isClosed;
    private int linkColor;
    private int mMaxLines;
    private View.OnClickListener onClickListener;
    private Animation openAnim;
    private OpenAndCloseCallback openCloseCallback;
    private int openHeight;
    private SpannableStringBuilder openSpannableStr;
    private int openSuffixColor;
    private SpannableString openSuffixSpan;
    private String openSuffixStr;
    private CharSequence originalText;
    private final String space;
    private int titleColor;
    private String titleStr;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = CustomExpandableTextView.class.getSimpleName();
    private static final String ELLIPSIS_STRING = "&";

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/views/CustomExpandableTextView$CharSequenceToSpannableHandler;", "", "charSequenceToSpannable", "Landroid/text/SpannableStringBuilder;", "charSequence", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface CharSequenceToSpannableHandler {
        SpannableStringBuilder charSequenceToSpannable(CharSequence charSequence);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/views/CustomExpandableTextView$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "ELLIPSIS_STRING", "getELLIPSIS_STRING", "()Ljava/lang/String;", "DEFAULT_MAX_LINE", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getELLIPSIS_STRING() {
            return CustomExpandableTextView.ELLIPSIS_STRING;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/views/CustomExpandableTextView$ExpandCollapseAnimation;", "Landroid/view/animation/Animation;", "mTargetView", "Landroid/view/View;", "mStartHeight", "", "mEndHeight", "<init>", "(Lcom/disney/wdpro/support/views/CustomExpandableTextView;Landroid/view/View;II)V", "applyTransformation", "", "interpolatedTime", "", "t", "Landroid/view/animation/Transformation;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ExpandCollapseAnimation extends Animation {
        private final int mEndHeight;
        private final int mStartHeight;
        private final View mTargetView;
        final /* synthetic */ CustomExpandableTextView this$0;

        public ExpandCollapseAnimation(CustomExpandableTextView customExpandableTextView, View mTargetView, int i, int i2) {
            Intrinsics.checkNotNullParameter(mTargetView, "mTargetView");
            this.this$0 = customExpandableTextView;
            this.mTargetView = mTargetView;
            this.mStartHeight = i;
            this.mEndHeight = i2;
            setDuration(400L);
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            Intrinsics.checkNotNullParameter(t, "t");
            this.mTargetView.setScrollY(0);
            ViewGroup.LayoutParams layoutParams = this.mTargetView.getLayoutParams();
            int i = this.mEndHeight;
            int i2 = this.mStartHeight;
            layoutParams.height = (int) (((i - i2) * interpolatedTime) + i2);
            this.mTargetView.requestLayout();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/views/CustomExpandableTextView$OpenAndCloseCallback;", "", "onOpen", "", "onClose", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OpenAndCloseCallback {
        void onClose();

        void onOpen();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomExpandableTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMaxLines = 3;
        this.openSuffixStr = "";
        this.closeSuffixStr = "";
        this.titleStr = "";
        this.space = " ";
        initialize(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMaxLines = 3;
        this.openSuffixStr = "";
        this.closeSuffixStr = "";
        this.titleStr = "";
        this.space = " ";
        initialize(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMaxLines = 3;
        this.openSuffixStr = "";
        this.closeSuffixStr = "";
        this.titleStr = "";
        this.space = " ";
        initialize(context);
    }

    private final void applyLinkColor(SpannableStringBuilder spannable) {
        Iterator it = ArrayIteratorKt.iterator((URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class));
        while (it.hasNext()) {
            final URLSpan uRLSpan = (URLSpan) it.next();
            int spanStart = spannable.getSpanStart(uRLSpan);
            int spanEnd = spannable.getSpanEnd(uRLSpan);
            int spanFlags = spannable.getSpanFlags(uRLSpan);
            spannable.removeSpan(uRLSpan);
            spannable.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.views.CustomExpandableTextView.applyLinkColor.1
                @Override // android.text.style.ClickableSpan
                @SensorsDataInstrumented
                public void onClick(View widget) {
                    NBSActionInstrumentation.onClickEventEnter(widget);
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    uRLSpan.onClick(widget);
                    SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(this.linkColor);
                    ds.setUnderlineText(true);
                }
            }, spanStart, spanEnd, spanFlags);
        }
    }

    private final SpannableStringBuilder charSequenceToSpannable(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder;
        CharSequenceToSpannableHandler charSequenceToSpannableHandler = this.charSequenceToSpannableHandler;
        if (charSequenceToSpannableHandler != null) {
            Intrinsics.checkNotNull(charSequenceToSpannableHandler);
            spannableStringBuilder = charSequenceToSpannableHandler.charSequenceToSpannable(charSequence);
        } else {
            spannableStringBuilder = null;
        }
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        if (this.linkColor != 0) {
            applyLinkColor(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    private final void close() {
        if (this.hasAnimation) {
            executeCloseAnim();
            return;
        }
        super.setMaxLines(this.mMaxLines);
        setText(this.closeSpannableStr);
        OpenAndCloseCallback openAndCloseCallback = this.openCloseCallback;
        if (openAndCloseCallback != null) {
            Intrinsics.checkNotNull(openAndCloseCallback);
            openAndCloseCallback.onClose();
        }
    }

    private final Layout createStaticLayout(SpannableStringBuilder spannable) {
        int paddingLeft = (this.initWidth - getPaddingLeft()) - getPaddingRight();
        Intrinsics.checkNotNull(spannable);
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), getPaint(), paddingLeft);
        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setIncludePad(getIncludeFontPadding());
        builderObtain.setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier());
        StaticLayout staticLayoutBuild = builderObtain.build();
        Intrinsics.checkNotNull(staticLayoutBuild);
        return staticLayoutBuild;
    }

    private final void executeCloseAnim() {
        if (this.closeAnim == null) {
            ExpandCollapseAnimation expandCollapseAnimation = new ExpandCollapseAnimation(this, this, this.openHeight, this.closeHeight);
            this.closeAnim = expandCollapseAnimation;
            Intrinsics.checkNotNull(expandCollapseAnimation, "null cannot be cast to non-null type com.disney.wdpro.support.views.CustomExpandableTextView.ExpandCollapseAnimation");
            expandCollapseAnimation.setFillAfter(true);
            Animation animation = this.closeAnim;
            Intrinsics.checkNotNull(animation, "null cannot be cast to non-null type com.disney.wdpro.support.views.CustomExpandableTextView.ExpandCollapseAnimation");
            ((ExpandCollapseAnimation) animation).setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.views.CustomExpandableTextView.executeCloseAnim.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                    CustomExpandableTextView.this.setAnimating(false);
                    CustomExpandableTextView customExpandableTextView = CustomExpandableTextView.this;
                    CustomExpandableTextView.super.setMaxLines(customExpandableTextView.mMaxLines);
                    CustomExpandableTextView customExpandableTextView2 = CustomExpandableTextView.this;
                    customExpandableTextView2.setText(customExpandableTextView2.closeSpannableStr);
                    CustomExpandableTextView.this.getLayoutParams().height = CustomExpandableTextView.this.closeHeight;
                    CustomExpandableTextView.this.requestLayout();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                }
            });
        }
        if (this.animating) {
            return;
        }
        this.animating = true;
        clearAnimation();
        startAnimation(this.closeAnim);
    }

    private final void executeOpenAnim() {
        if (this.openAnim == null) {
            ExpandCollapseAnimation expandCollapseAnimation = new ExpandCollapseAnimation(this, this, this.closeHeight, this.openHeight);
            this.openAnim = expandCollapseAnimation;
            Intrinsics.checkNotNull(expandCollapseAnimation, "null cannot be cast to non-null type com.disney.wdpro.support.views.CustomExpandableTextView.ExpandCollapseAnimation");
            expandCollapseAnimation.setFillAfter(true);
            Animation animation = this.openAnim;
            Intrinsics.checkNotNull(animation, "null cannot be cast to non-null type com.disney.wdpro.support.views.CustomExpandableTextView.ExpandCollapseAnimation");
            ((ExpandCollapseAnimation) animation).setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.support.views.CustomExpandableTextView.executeOpenAnim.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                    CustomExpandableTextView.this.getLayoutParams().height = CustomExpandableTextView.this.openHeight;
                    CustomExpandableTextView.this.requestLayout();
                    CustomExpandableTextView.this.setAnimating(false);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation2) {
                    Intrinsics.checkNotNullParameter(animation2, "animation");
                    CustomExpandableTextView.super.setMaxLines(Integer.MAX_VALUE);
                    CustomExpandableTextView customExpandableTextView = CustomExpandableTextView.this;
                    customExpandableTextView.setText(customExpandableTextView.openSpannableStr);
                }
            });
        }
        if (this.animating) {
            return;
        }
        this.animating = true;
        clearAnimation();
        startAnimation(this.openAnim);
    }

    private final float getFloatField(String fieldName, float defaultValue) {
        if (!TextUtils.isEmpty(fieldName)) {
            try {
                Iterator it = ArrayIteratorKt.iterator(CustomExpandableTextView.class.getDeclaredFields());
                while (it.hasNext()) {
                    Field field = (Field) it.next();
                    if (TextUtils.equals(fieldName, field.getName())) {
                        return field.getFloat(this);
                    }
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return defaultValue;
    }

    private final int hasEnCharCount(CharSequence str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        Intrinsics.checkNotNull(str);
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (' ' <= cCharAt && cCharAt < 127) {
                i++;
            }
        }
        return i;
    }

    private final void initialize(Context context) {
        int color = Color.parseColor("#0064F0");
        this.closeSuffixColor = color;
        this.openSuffixColor = color;
        this.openSuffixStr = context.getString(R.string.custom_expand);
        this.closeSuffixStr = context.getString(R.string.custom_close);
        setMovementMethod(OverLinkMovementMethod.INSTANCE.getInstance());
        setIncludeFontPadding(false);
        updateOpenSuffixSpan();
        updateCloseSuffixSpan();
    }

    private final void open() {
        if (this.hasAnimation) {
            this.openHeight = createStaticLayout(this.openSpannableStr).getHeight() + getPaddingTop() + getPaddingBottom();
            executeOpenAnim();
            return;
        }
        super.setMaxLines(Integer.MAX_VALUE);
        setText(this.openSpannableStr);
        OpenAndCloseCallback openAndCloseCallback = this.openCloseCallback;
        if (openAndCloseCallback != null) {
            Intrinsics.checkNotNull(openAndCloseCallback);
            openAndCloseCallback.onOpen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOriginalText$lambda$0(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchOpenClose() {
        if (this.expandable) {
            boolean z = this.isClosed;
            this.isClosed = !z;
            if (z) {
                open();
            } else {
                close();
            }
        }
    }

    private final void updateCloseSuffixSpan() {
        if (TextUtils.isEmpty(this.closeSuffixStr)) {
            this.closeSuffixSpan = null;
            return;
        }
        this.closeSuffixSpan = new SpannableString(this.closeSuffixStr);
        if (this.closeInNewLine) {
            AlignmentSpan.Standard standard = new AlignmentSpan.Standard(Layout.Alignment.ALIGN_OPPOSITE);
            SpannableString spannableString = this.closeSuffixSpan;
            if (spannableString != null) {
                spannableString.setSpan(standard, 0, 1, 33);
            }
        }
        SpannableString spannableString2 = this.closeSuffixSpan;
        if (spannableString2 != null) {
            spannableString2.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.views.CustomExpandableTextView.updateCloseSuffixSpan.1
                @Override // android.text.style.ClickableSpan
                @SensorsDataInstrumented
                public void onClick(View widget) {
                    NBSActionInstrumentation.onClickEventEnter(widget);
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    CustomExpandableTextView.this.switchOpenClose();
                    SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                    NBSActionInstrumentation.onClickEventExit();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(CustomExpandableTextView.this.closeSuffixColor);
                    ds.setUnderlineText(false);
                }
            }, 0, this.closeSuffixStr.length(), 33);
        }
    }

    private final void updateOpenSuffixSpan() {
        if (TextUtils.isEmpty(this.openSuffixStr)) {
            this.openSuffixSpan = null;
            return;
        }
        SpannableString spannableString = new SpannableString(this.openSuffixStr);
        this.openSuffixSpan = spannableString;
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.views.CustomExpandableTextView.updateOpenSuffixSpan.1
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View widget) {
                NBSActionInstrumentation.onClickEventEnter(widget);
                Intrinsics.checkNotNullParameter(widget, "widget");
                CustomExpandableTextView.this.switchOpenClose();
                SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(CustomExpandableTextView.this.openSuffixColor);
                ds.setUnderlineText(false);
            }
        }, 0, this.openSuffixStr.length(), 34);
    }

    public final boolean getAnimating() {
        return this.animating;
    }

    public final OpenAndCloseCallback getOpenCloseCallback() {
        return this.openCloseCallback;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public final void initWidth(int width) {
        this.initWidth = width;
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public final boolean getIsClosed() {
        return this.isClosed;
    }

    public final void setAnimating(boolean z) {
        this.animating = z;
    }

    public final void setCharSequenceToSpannableHandler(CharSequenceToSpannableHandler handler) {
        this.charSequenceToSpannableHandler = handler;
    }

    public final void setCloseInNewLine(boolean closeInNewLine) {
        this.closeInNewLine = closeInNewLine;
        updateCloseSuffixSpan();
    }

    public final void setCloseSuffix(String closeSuffix) {
        Intrinsics.checkNotNullParameter(closeSuffix, "closeSuffix");
        this.closeSuffixStr = closeSuffix;
        updateCloseSuffixSpan();
    }

    public final void setCloseSuffixColor(int closeSuffixColor) {
        this.closeSuffixColor = closeSuffixColor;
        updateCloseSuffixSpan();
    }

    public final void setClosed(boolean z) {
        this.isClosed = z;
    }

    public final void setHasAnimation(boolean hasAnimation) {
        this.hasAnimation = hasAnimation;
    }

    public final void setLinkColor(int linkColor) {
        this.linkColor = linkColor;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int maxLines) {
        this.mMaxLines = maxLines;
        super.setMaxLines(maxLines);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public final void setOpenAndCloseCallback(OpenAndCloseCallback callback) {
        this.openCloseCallback = callback;
    }

    public final void setOpenCloseCallback(OpenAndCloseCallback openAndCloseCallback) {
        this.openCloseCallback = openAndCloseCallback;
    }

    public final void setOpenSuffix(String openSuffix) {
        Intrinsics.checkNotNullParameter(openSuffix, "openSuffix");
        this.openSuffixStr = openSuffix;
        updateOpenSuffixSpan();
    }

    public final void setOpenSuffixColor(int openSuffixColor) {
        this.openSuffixColor = openSuffixColor;
        updateOpenSuffixSpan();
    }

    public final void setOriginalText(CharSequence original) {
        SpannableStringBuilder spannableStringBuilderCharSequenceToSpannable;
        SpannableStringBuilder spannableStringBuilderCharSequenceToSpannable2;
        SpannableStringBuilder spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2;
        Intrinsics.checkNotNullParameter(original, "original");
        if (TextUtils.isEmpty(original)) {
            return;
        }
        this.originalText = Utils.trim(original);
        this.expandable = false;
        this.closeSpannableStr = new SpannableStringBuilder();
        CharSequence charSequence = this.originalText;
        CharSequence charSequence2 = null;
        if (charSequence == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalText");
            charSequence = null;
        }
        int i = StringsKt.endsWith$default(charSequence.toString(), "\n", false, 2, (Object) null) ? this.mMaxLines + 1 : this.mMaxLines;
        CharSequence charSequence3 = this.originalText;
        if (charSequence3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalText");
            charSequence3 = null;
        }
        SpannableStringBuilder spannableStringBuilderCharSequenceToSpannable3 = charSequenceToSpannable(charSequence3);
        CharSequence charSequence4 = this.originalText;
        if (charSequence4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalText");
            charSequence4 = null;
        }
        this.openSpannableStr = charSequenceToSpannable(charSequence4);
        if (i != -1) {
            Layout layoutCreateStaticLayout = createStaticLayout(spannableStringBuilderCharSequenceToSpannable3);
            boolean z = layoutCreateStaticLayout.getLineCount() > i;
            this.expandable = z;
            if (z) {
                if (this.closeInNewLine && (spannableStringBuilder2 = this.openSpannableStr) != null) {
                    spannableStringBuilder2.append((CharSequence) "\n");
                }
                SpannableString spannableString = this.closeSuffixSpan;
                if (spannableString != null && (spannableStringBuilder = this.openSpannableStr) != null) {
                    spannableStringBuilder.append((CharSequence) spannableString);
                }
                int i2 = i - 1;
                int lineEnd = layoutCreateStaticLayout.getLineEnd(i2);
                CharSequence charSequence5 = this.originalText;
                if (charSequence5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originalText");
                    charSequence5 = null;
                }
                if (charSequence5.length() <= lineEnd) {
                    CharSequence charSequence6 = this.originalText;
                    if (charSequence6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalText");
                        charSequence6 = null;
                    }
                    spannableStringBuilderCharSequenceToSpannable = charSequenceToSpannable(charSequence6);
                } else {
                    CharSequence charSequence7 = this.originalText;
                    if (charSequence7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalText");
                        charSequence7 = null;
                    }
                    spannableStringBuilderCharSequenceToSpannable = charSequenceToSpannable(charSequence7.subSequence(0, lineEnd));
                }
                this.closeSpannableStr = spannableStringBuilderCharSequenceToSpannable;
                Intrinsics.checkNotNull(spannableStringBuilderCharSequenceToSpannable);
                SpannableStringBuilder spannableStringBuilderAppend = charSequenceToSpannable(spannableStringBuilderCharSequenceToSpannable).append((CharSequence) ELLIPSIS_STRING);
                SpannableString spannableString2 = this.openSuffixSpan;
                if (spannableString2 != null) {
                    spannableStringBuilderAppend.append((CharSequence) spannableString2);
                }
                Layout layoutCreateStaticLayout2 = createStaticLayout(spannableStringBuilderAppend);
                while (layoutCreateStaticLayout2.getLineCount() > i) {
                    SpannableStringBuilder spannableStringBuilder3 = this.closeSpannableStr;
                    Intrinsics.checkNotNull(spannableStringBuilder3);
                    int length = spannableStringBuilder3.length() - 1;
                    if (length == -1) {
                        break;
                    }
                    CharSequence charSequence8 = this.originalText;
                    if (charSequence8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalText");
                        charSequence8 = null;
                    }
                    if (charSequence8.length() <= length) {
                        CharSequence charSequence9 = this.originalText;
                        if (charSequence9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("originalText");
                            charSequence9 = null;
                        }
                        spannableStringBuilderCharSequenceToSpannable2 = charSequenceToSpannable(charSequence9);
                    } else {
                        CharSequence charSequence10 = this.originalText;
                        if (charSequence10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("originalText");
                            charSequence10 = null;
                        }
                        spannableStringBuilderCharSequenceToSpannable2 = charSequenceToSpannable(charSequence10.subSequence(0, length));
                    }
                    this.closeSpannableStr = spannableStringBuilderCharSequenceToSpannable2;
                    Intrinsics.checkNotNull(spannableStringBuilderCharSequenceToSpannable2);
                    SpannableStringBuilder spannableStringBuilderAppend2 = charSequenceToSpannable(spannableStringBuilderCharSequenceToSpannable2).append((CharSequence) ELLIPSIS_STRING);
                    SpannableString spannableString3 = this.openSuffixSpan;
                    if (spannableString3 != null) {
                        spannableStringBuilderAppend2.append((CharSequence) spannableString3);
                    }
                    layoutCreateStaticLayout2 = createStaticLayout(spannableStringBuilderAppend2);
                }
                SpannableStringBuilder spannableStringBuilder4 = this.closeSpannableStr;
                Intrinsics.checkNotNull(spannableStringBuilder4);
                int length2 = spannableStringBuilder4.length();
                if (length2 >= 0) {
                    CharSequence charSequence11 = this.originalText;
                    if (charSequence11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("originalText");
                        charSequence11 = null;
                    }
                    if (charSequence11.length() > length2) {
                        CharSequence charSequence12 = this.originalText;
                        if (charSequence12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("originalText");
                            charSequence12 = null;
                        }
                        SpannableString spannableString4 = this.openSuffixSpan;
                        Intrinsics.checkNotNull(spannableString4);
                        int iHasEnCharCount = (hasEnCharCount(charSequence12.subSequence(length2, spannableString4.length() + length2)) - hasEnCharCount(this.openSuffixSpan)) + 1;
                        if (iHasEnCharCount > 0) {
                            length2 -= iHasEnCharCount;
                        }
                        if (length2 > 0) {
                            CharSequence charSequence13 = this.originalText;
                            if (charSequence13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("originalText");
                            } else {
                                charSequence2 = charSequence13;
                            }
                            this.closeSpannableStr = charSequenceToSpannable(charSequence2.subSequence(0, length2));
                        }
                    }
                }
                this.closeHeight = layoutCreateStaticLayout2.getHeight() + getPaddingTop() + getPaddingBottom();
                SpannableStringBuilder spannableStringBuilder5 = this.closeSpannableStr;
                if (spannableStringBuilder5 != null) {
                    spannableStringBuilder5.append((CharSequence) ELLIPSIS_STRING);
                }
                if (this.openSuffixSpan != null) {
                    float lineWidth = (this.initWidth - layoutCreateStaticLayout2.getLineWidth(i2)) - getPaint().measureText(this.openSuffixStr);
                    if (lineWidth > 0.0f) {
                        int i3 = 0;
                        while (i3 * getPaint().measureText(this.space) < lineWidth) {
                            i3++;
                        }
                        for (int i4 = 0; i4 < i3; i4++) {
                            SpannableStringBuilder spannableStringBuilder6 = this.closeSpannableStr;
                            Intrinsics.checkNotNull(spannableStringBuilder6);
                            spannableStringBuilder6.append((CharSequence) this.space);
                        }
                    }
                    SpannableStringBuilder spannableStringBuilder7 = this.closeSpannableStr;
                    Intrinsics.checkNotNull(spannableStringBuilder7);
                    spannableStringBuilder7.append((CharSequence) this.openSuffixSpan);
                }
            }
        }
        if (!TextUtils.isEmpty(this.titleStr) && !TextUtils.isEmpty(this.closeSpannableStr)) {
            SpannableStringBuilder spannableStringBuilder8 = this.openSpannableStr;
            if (spannableStringBuilder8 != null) {
                spannableStringBuilder8.setSpan(new StyleSpan(1), 0, this.titleStr.length(), 17);
            }
            SpannableStringBuilder spannableStringBuilder9 = this.openSpannableStr;
            if (spannableStringBuilder9 != null) {
                spannableStringBuilder9.setSpan(new ForegroundColorSpan(this.titleColor), 0, this.titleStr.length(), 17);
            }
            SpannableStringBuilder spannableStringBuilder10 = this.closeSpannableStr;
            if (spannableStringBuilder10 != null) {
                spannableStringBuilder10.setSpan(new StyleSpan(1), 0, this.titleStr.length(), 17);
            }
            SpannableStringBuilder spannableStringBuilder11 = this.closeSpannableStr;
            if (spannableStringBuilder11 != null) {
                spannableStringBuilder11.setSpan(new ForegroundColorSpan(this.titleColor), 0, this.titleStr.length(), 17);
            }
        } else if (!TextUtils.isEmpty(this.titleStr) && TextUtils.isEmpty(this.closeSpannableStr)) {
            SpannableStringBuilder spannableStringBuilder12 = this.openSpannableStr;
            if (spannableStringBuilder12 != null) {
                spannableStringBuilder12.setSpan(new StyleSpan(1), 0, this.titleStr.length(), 17);
            }
            SpannableStringBuilder spannableStringBuilder13 = this.openSpannableStr;
            if (spannableStringBuilder13 != null) {
                spannableStringBuilder13.setSpan(new ForegroundColorSpan(this.titleColor), 0, this.titleStr.length(), 17);
            }
        }
        boolean z2 = this.expandable;
        this.isClosed = z2;
        if (!z2) {
            setText(this.openSpannableStr);
        } else {
            setText(this.closeSpannableStr);
            super.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.CustomExpandableTextView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CustomExpandableTextView.setOriginalText$lambda$0(view);
                }
            });
        }
    }

    public final void setTitleColor(int color) {
        this.titleColor = color;
    }

    public final void setTitleSuffix(String titleSuffix) {
        Intrinsics.checkNotNullParameter(titleSuffix, "titleSuffix");
        this.titleStr = titleSuffix;
    }
}
