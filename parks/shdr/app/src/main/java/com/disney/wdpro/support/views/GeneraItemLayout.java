package com.disney.wdpro.support.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.SwitchCompat;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002z{B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010`\u001a\u00020aH\u0002J\u0010\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020dH\u0002J\u0010\u0010e\u001a\u00020a2\u0006\u0010c\u001a\u00020dH\u0002J\u0010\u0010f\u001a\u00020a2\u0006\u0010c\u001a\u00020dH\u0002J\u0010\u0010g\u001a\u00020a2\u0006\u0010c\u001a\u00020dH\u0002J\u0012\u0010h\u001a\u00020a2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010i\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010j\u001a\u00020)H\u0002J\u0010\u0010k\u001a\u00020a2\b\u0010P\u001a\u0004\u0018\u00010OJ\u000e\u0010l\u001a\u00020a2\u0006\u0010m\u001a\u000209J\u0010\u0010n\u001a\u00020a2\b\u0010N\u001a\u0004\u0018\u00010OJ\u0010\u0010o\u001a\u00020a2\b\u0010Q\u001a\u0004\u0018\u00010OJ\u0006\u0010p\u001a\u00020ZJ\u001a\u0010q\u001a\u0002092\b\u0010N\u001a\u0004\u0018\u00010O2\b\u0010Q\u001a\u0004\u0018\u00010OJ\u001a\u0010r\u001a\u0002092\b\u0010s\u001a\u0004\u0018\u00010O2\b\u0010t\u001a\u0004\u0018\u00010OJ\u000e\u0010u\u001a\u00020a2\u0006\u0010v\u001a\u000209J\u0012\u0010w\u001a\u00020x2\b\u0010y\u001a\u0004\u0018\u00010OH\u0002R+\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u000fR+\u0010\u0016\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR+\u0010\u001a\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000fR+\u0010\u001e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0011\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u000fR+\u0010\"\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0011\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010*\u001a\u00020)2\u0006\u0010\n\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u0011\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R+\u00100\u001a\u00020)2\u0006\u0010\n\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u0011\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R+\u00104\u001a\u00020)2\u0006\u0010\n\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\u0011\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R\u000e\u00108\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010:\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010\u0011\u001a\u0004\b;\u0010\r\"\u0004\b<\u0010\u000fR+\u0010>\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010\u0011\u001a\u0004\b?\u0010\r\"\u0004\b@\u0010\u000fR+\u0010B\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010\u0011\u001a\u0004\bC\u0010\r\"\u0004\bD\u0010\u000fR+\u0010F\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010\u0011\u001a\u0004\bG\u0010\r\"\u0004\bH\u0010\u000fR+\u0010J\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010\u0011\u001a\u0004\bK\u0010\r\"\u0004\bL\u0010\u000fR\u0010\u0010N\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u000209X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020TX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020TX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020XX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020ZX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\\X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020)X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020)X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020)X\u0082D¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lcom/disney/wdpro/support/views/GeneraItemLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "itemPaddingLeft", "getItemPaddingLeft", "()I", "setItemPaddingLeft", "(I)V", "itemPaddingLeft$delegate", "Lkotlin/properties/ReadWriteProperty;", "itemPaddingRight", "getItemPaddingRight", "setItemPaddingRight", "itemPaddingRight$delegate", "itemPaddingTop", "getItemPaddingTop", "setItemPaddingTop", "itemPaddingTop$delegate", "itemPaddingBottom", "getItemPaddingBottom", "setItemPaddingBottom", "itemPaddingBottom$delegate", "leftTextMarginVertical", "getLeftTextMarginVertical", "setLeftTextMarginVertical", "leftTextMarginVertical$delegate", "leftLayoutMarginHorizontal", "getLeftLayoutMarginHorizontal", "setLeftLayoutMarginHorizontal", "leftLayoutMarginHorizontal$delegate", "leftTitleTextColor", "rightTextColor", "leftSubTitleTextColor", "", "leftTitleTextSize", "getLeftTitleTextSize", "()F", "setLeftTitleTextSize", "(F)V", "leftTitleTextSize$delegate", "rightTextSize", "getRightTextSize", "setRightTextSize", "rightTextSize$delegate", "leftSubTitleTextSize", "getLeftSubTitleTextSize", "setLeftSubTitleTextSize", "leftSubTitleTextSize$delegate", "stateChecked", "", "rightImageRes", "getRightImageRes", "setRightImageRes", "rightImageRes$delegate", "rightImageWidth", "getRightImageWidth", "setRightImageWidth", "rightImageWidth$delegate", "rightImageHeight", "getRightImageHeight", "setRightImageHeight", "rightImageHeight$delegate", "rightImageMarginLeft", "getRightImageMarginLeft", "setRightImageMarginLeft", "rightImageMarginLeft$delegate", "rightViewType", "getRightViewType", "setRightViewType", "rightViewType$delegate", "leftTitleText", "", "rightText", "leftSubTitleText", "lineShowStatus", "leftTitleTextView", "Landroidx/appcompat/widget/AppCompatTextView;", "rightTextView", "leftSubTitleTextView", "rightImageView", "Landroidx/appcompat/widget/AppCompatImageView;", "rightSwitch", "Landroidx/appcompat/widget/SwitchCompat;", "viewLine", "Landroid/view/View;", "DEFAULT_LEFT_TEXT_SIZE", "DEFAULT_LEFT_SUB_TEXT_SIZE", "DEFAULT_RIGHT_TEXT_SIZE", "initViews", "", "initTextImage", "itemLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "initRightSwitch", "initRightImageView", "initRightTextView", "initAttrs", "px2sp", "pxValue", "setRightText", "setRightSwitch", MyPlanTrackingConstants.MYPLAN_CHECK_CTA_NAME, "setLeftTitleText", "setLeftSubTitleText", "getRightSwitchView", "setItemViewText", "setItemViewTextWithHtml", "itemTitle", "itemSubtitle", "setViewLineShowStatus", "show", "getUrlSpannable", "Landroid/text/Spannable;", "htmlText", "RightView", "NoUnderlineClickableSpan", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeneraItemLayout extends LinearLayout {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "itemPaddingLeft", "getItemPaddingLeft()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "itemPaddingRight", "getItemPaddingRight()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "itemPaddingTop", "getItemPaddingTop()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "itemPaddingBottom", "getItemPaddingBottom()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "leftTextMarginVertical", "getLeftTextMarginVertical()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "leftLayoutMarginHorizontal", "getLeftLayoutMarginHorizontal()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "leftTitleTextSize", "getLeftTitleTextSize()F", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "rightTextSize", "getRightTextSize()F", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "leftSubTitleTextSize", "getLeftSubTitleTextSize()F", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "rightImageRes", "getRightImageRes()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "rightImageWidth", "getRightImageWidth()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "rightImageHeight", "getRightImageHeight()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "rightImageMarginLeft", "getRightImageMarginLeft()I", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(GeneraItemLayout.class, "rightViewType", "getRightViewType()I", 0))};
    private final float DEFAULT_LEFT_SUB_TEXT_SIZE;
    private final float DEFAULT_LEFT_TEXT_SIZE;
    private final float DEFAULT_RIGHT_TEXT_SIZE;

    /* JADX INFO: renamed from: itemPaddingBottom$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty itemPaddingBottom;

    /* JADX INFO: renamed from: itemPaddingLeft$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty itemPaddingLeft;

    /* JADX INFO: renamed from: itemPaddingRight$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty itemPaddingRight;

    /* JADX INFO: renamed from: itemPaddingTop$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty itemPaddingTop;

    /* JADX INFO: renamed from: leftLayoutMarginHorizontal$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty leftLayoutMarginHorizontal;
    private String leftSubTitleText;
    private int leftSubTitleTextColor;

    /* JADX INFO: renamed from: leftSubTitleTextSize$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty leftSubTitleTextSize;
    private AppCompatTextView leftSubTitleTextView;

    /* JADX INFO: renamed from: leftTextMarginVertical$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty leftTextMarginVertical;
    private String leftTitleText;
    private int leftTitleTextColor;

    /* JADX INFO: renamed from: leftTitleTextSize$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty leftTitleTextSize;
    private AppCompatTextView leftTitleTextView;
    private boolean lineShowStatus;

    /* JADX INFO: renamed from: rightImageHeight$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty rightImageHeight;

    /* JADX INFO: renamed from: rightImageMarginLeft$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty rightImageMarginLeft;

    /* JADX INFO: renamed from: rightImageRes$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty rightImageRes;
    private AppCompatImageView rightImageView;

    /* JADX INFO: renamed from: rightImageWidth$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty rightImageWidth;
    private SwitchCompat rightSwitch;
    private String rightText;
    private int rightTextColor;

    /* JADX INFO: renamed from: rightTextSize$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty rightTextSize;
    private AppCompatTextView rightTextView;

    /* JADX INFO: renamed from: rightViewType$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty rightViewType;
    private boolean stateChecked;
    private View viewLine;

    @NBSInstrumented
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/views/GeneraItemLayout$NoUnderlineClickableSpan;", "Landroid/text/style/ClickableSpan;", "url", "", "context", "Landroid/content/Context;", "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class NoUnderlineClickableSpan extends ClickableSpan {
        private final Context context;
        private final String url;

        public NoUnderlineClickableSpan(String url, Context context) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(context, "context");
            this.url = url;
            this.context = context;
        }

        @Override // android.text.style.ClickableSpan
        @SensorsDataInstrumented
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            Intrinsics.checkNotNullParameter(widget, "widget");
            Utils.openUrlInLocalBrowser(widget.getContext(), this.url);
            SensorsDataAutoTrackHelper.trackViewOnClick(widget);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            super.updateDrawState(ds);
            ds.setUnderlineText(false);
            ds.linkColor = this.context.getResources().getColor(R.color.shdr_mulan_activate_blue);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/views/GeneraItemLayout$RightView;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "setType", "(I)V", "TYPE_TEXT", "TYPE_IMAGE", "TYPE_SWITCH", "TYPE_TEXT_IMAGE", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum RightView {
        TYPE_TEXT(1),
        TYPE_IMAGE(2),
        TYPE_SWITCH(3),
        TYPE_TEXT_IMAGE(4);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private int type;

        RightView(int i) {
            this.type = i;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public final void setType(int i) {
            this.type = i;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GeneraItemLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GeneraItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneraItemLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Delegates delegates = Delegates.INSTANCE;
        this.itemPaddingLeft = delegates.notNull();
        this.itemPaddingRight = delegates.notNull();
        this.itemPaddingTop = delegates.notNull();
        this.itemPaddingBottom = delegates.notNull();
        this.leftTextMarginVertical = delegates.notNull();
        this.leftLayoutMarginHorizontal = delegates.notNull();
        this.leftTitleTextColor = -16777216;
        this.rightTextColor = -16777216;
        this.leftSubTitleTextColor = -16777216;
        this.leftTitleTextSize = delegates.notNull();
        this.rightTextSize = delegates.notNull();
        this.leftSubTitleTextSize = delegates.notNull();
        this.rightImageRes = delegates.notNull();
        this.rightImageWidth = delegates.notNull();
        this.rightImageHeight = delegates.notNull();
        this.rightImageMarginLeft = delegates.notNull();
        this.rightViewType = delegates.notNull();
        this.leftTitleText = "";
        this.rightText = "";
        this.leftSubTitleText = "";
        this.lineShowStatus = true;
        this.DEFAULT_LEFT_TEXT_SIZE = 14.0f;
        this.DEFAULT_LEFT_SUB_TEXT_SIZE = 12.0f;
        this.DEFAULT_RIGHT_TEXT_SIZE = 12.0f;
        initAttrs(attributeSet);
        initViews();
    }

    public /* synthetic */ GeneraItemLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final int getItemPaddingBottom() {
        return ((Number) this.itemPaddingBottom.getValue(this, $$delegatedProperties[3])).intValue();
    }

    private final int getItemPaddingLeft() {
        return ((Number) this.itemPaddingLeft.getValue(this, $$delegatedProperties[0])).intValue();
    }

    private final int getItemPaddingRight() {
        return ((Number) this.itemPaddingRight.getValue(this, $$delegatedProperties[1])).intValue();
    }

    private final int getItemPaddingTop() {
        return ((Number) this.itemPaddingTop.getValue(this, $$delegatedProperties[2])).intValue();
    }

    private final int getLeftLayoutMarginHorizontal() {
        return ((Number) this.leftLayoutMarginHorizontal.getValue(this, $$delegatedProperties[5])).intValue();
    }

    private final float getLeftSubTitleTextSize() {
        return ((Number) this.leftSubTitleTextSize.getValue(this, $$delegatedProperties[8])).floatValue();
    }

    private final int getLeftTextMarginVertical() {
        return ((Number) this.leftTextMarginVertical.getValue(this, $$delegatedProperties[4])).intValue();
    }

    private final float getLeftTitleTextSize() {
        return ((Number) this.leftTitleTextSize.getValue(this, $$delegatedProperties[6])).floatValue();
    }

    private final int getRightImageHeight() {
        return ((Number) this.rightImageHeight.getValue(this, $$delegatedProperties[11])).intValue();
    }

    private final int getRightImageMarginLeft() {
        return ((Number) this.rightImageMarginLeft.getValue(this, $$delegatedProperties[12])).intValue();
    }

    private final int getRightImageRes() {
        return ((Number) this.rightImageRes.getValue(this, $$delegatedProperties[9])).intValue();
    }

    private final int getRightImageWidth() {
        return ((Number) this.rightImageWidth.getValue(this, $$delegatedProperties[10])).intValue();
    }

    private final float getRightTextSize() {
        return ((Number) this.rightTextSize.getValue(this, $$delegatedProperties[7])).floatValue();
    }

    private final int getRightViewType() {
        return ((Number) this.rightViewType.getValue(this, $$delegatedProperties[13])).intValue();
    }

    private final Spannable getUrlSpannable(String htmlText) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(htmlText, 63));
        Iterator it = ArrayIteratorKt.iterator((URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class));
        while (it.hasNext()) {
            URLSpan uRLSpan = (URLSpan) it.next();
            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
            spannableStringBuilder.removeSpan(uRLSpan);
            String url = uRLSpan.getURL();
            Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            spannableStringBuilder.setSpan(new NoUnderlineClickableSpan(url, context), spanStart, spanEnd, 33);
        }
        return spannableStringBuilder;
    }

    private final void initAttrs(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.GeneraItemLayout);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setItemPaddingLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_item_padding_left, 0));
        setItemPaddingTop(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_item_padding_top, 0));
        setItemPaddingRight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_item_padding_right, 0));
        setItemPaddingBottom(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_item_padding_bottom, 0));
        setLeftTextMarginVertical(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_left_text_margin_vertical, 0));
        setLeftLayoutMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_left_layout_margin_horizontal, 0));
        this.leftTitleTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.GeneraItemLayout_left_title_text_color, -16777216);
        setLeftTitleTextSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.GeneraItemLayout_left_title_text_size, this.DEFAULT_LEFT_TEXT_SIZE));
        this.leftSubTitleTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.GeneraItemLayout_left_sub_title_text_color, -16777216);
        setLeftSubTitleTextSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.GeneraItemLayout_left_sub_title_text_size, this.DEFAULT_LEFT_SUB_TEXT_SIZE));
        this.rightTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.GeneraItemLayout_right_title_text_color, -16777216);
        setRightTextSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.GeneraItemLayout_right_title_text_size, this.DEFAULT_RIGHT_TEXT_SIZE));
        this.stateChecked = typedArrayObtainStyledAttributes.getBoolean(R.styleable.GeneraItemLayout_right_state_checked, false);
        setRightImageRes(typedArrayObtainStyledAttributes.getResourceId(R.styleable.GeneraItemLayout_right_image_resource, 0));
        setRightImageWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_right_image_width, 0));
        setRightImageHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_right_image_height, 0));
        setRightImageMarginLeft(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GeneraItemLayout_right_image_margin_left, 0));
        setRightViewType(typedArrayObtainStyledAttributes.getInt(R.styleable.GeneraItemLayout_right_view_type, RightView.TYPE_TEXT.getType()));
        this.leftTitleText = typedArrayObtainStyledAttributes.getString(R.styleable.GeneraItemLayout_left_title_text);
        this.rightText = typedArrayObtainStyledAttributes.getString(R.styleable.GeneraItemLayout_right_title_text);
        this.leftSubTitleText = typedArrayObtainStyledAttributes.getString(R.styleable.GeneraItemLayout_left_sub_title_text);
        this.lineShowStatus = typedArrayObtainStyledAttributes.getBoolean(R.styleable.GeneraItemLayout_line_show_status, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void initRightImageView(LinearLayoutCompat itemLayout) {
        this.rightImageView = new AppCompatImageView(getContext());
        View view = null;
        if (getRightImageRes() != 0) {
            AppCompatImageView appCompatImageView = this.rightImageView;
            if (appCompatImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightImageView");
                appCompatImageView = null;
            }
            appCompatImageView.setImageResource(getRightImageRes());
        }
        LinearLayoutCompat.LayoutParams layoutParams = (getRightImageWidth() == 0 || getRightImageHeight() == 0) ? new LinearLayoutCompat.LayoutParams(-2, -2) : new LinearLayoutCompat.LayoutParams(getRightImageWidth(), getRightImageHeight());
        layoutParams.setMargins(getRightImageMarginLeft(), 0, 0, 0);
        View view2 = this.rightImageView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightImageView");
        } else {
            view = view2;
        }
        itemLayout.addView(view, layoutParams);
    }

    private final void initRightSwitch(LinearLayoutCompat itemLayout) {
        SwitchCompat switchCompat = new SwitchCompat(getContext());
        this.rightSwitch = switchCompat;
        switchCompat.setChecked(this.stateChecked);
        SwitchCompat switchCompat2 = this.rightSwitch;
        SwitchCompat switchCompat3 = null;
        if (switchCompat2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightSwitch");
            switchCompat2 = null;
        }
        switchCompat2.setBackground(null);
        SwitchCompat switchCompat4 = this.rightSwitch;
        if (switchCompat4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightSwitch");
            switchCompat4 = null;
        }
        switchCompat4.setThumbResource(R.drawable.switch_setting_circle_normal);
        SwitchCompat switchCompat5 = this.rightSwitch;
        if (switchCompat5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightSwitch");
            switchCompat5 = null;
        }
        switchCompat5.setTrackResource(R.drawable.switch_selector_setting);
        SwitchCompat switchCompat6 = this.rightSwitch;
        if (switchCompat6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightSwitch");
        } else {
            switchCompat3 = switchCompat6;
        }
        itemLayout.addView(switchCompat3);
    }

    private final void initRightTextView(LinearLayoutCompat itemLayout) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.rightTextView = appCompatTextView;
        appCompatTextView.setTextColor(this.rightTextColor);
        AppCompatTextView appCompatTextView2 = this.rightTextView;
        AppCompatTextView appCompatTextView3 = null;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTextView");
            appCompatTextView2 = null;
        }
        float rightTextSize = getRightTextSize();
        float fPx2sp = this.DEFAULT_RIGHT_TEXT_SIZE;
        if (rightTextSize != fPx2sp) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fPx2sp = px2sp(context, getRightTextSize());
        }
        appCompatTextView2.setTextSize(fPx2sp);
        AppCompatTextView appCompatTextView4 = this.rightTextView;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTextView");
            appCompatTextView4 = null;
        }
        appCompatTextView4.setText(this.rightText);
        AppCompatTextView appCompatTextView5 = this.rightTextView;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightTextView");
        } else {
            appCompatTextView3 = appCompatTextView5;
        }
        itemLayout.addView(appCompatTextView3);
    }

    private final void initTextImage(LinearLayoutCompat itemLayout) {
        initRightTextView(itemLayout);
        initRightImageView(itemLayout);
    }

    private final void initViews() {
        setOrientation(1);
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext());
        linearLayoutCompat.setOrientation(0);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-1, -2));
        addView(linearLayoutCompat);
        linearLayoutCompat.setPadding(getItemPaddingLeft(), getItemPaddingTop(), getItemPaddingRight(), getItemPaddingBottom());
        linearLayoutCompat.setGravity(16);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.leftTitleTextView = appCompatTextView;
        appCompatTextView.setTextColor(this.leftTitleTextColor);
        AppCompatTextView appCompatTextView2 = this.leftTitleTextView;
        View view = null;
        if (appCompatTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
            appCompatTextView2 = null;
        }
        float leftTitleTextSize = getLeftTitleTextSize();
        float fPx2sp = this.DEFAULT_LEFT_TEXT_SIZE;
        if (leftTitleTextSize != fPx2sp) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fPx2sp = px2sp(context, getLeftTitleTextSize());
        }
        appCompatTextView2.setTextSize(fPx2sp);
        AppCompatTextView appCompatTextView3 = this.leftTitleTextView;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
            appCompatTextView3 = null;
        }
        appCompatTextView3.setText(this.leftTitleText);
        AppCompatTextView appCompatTextView4 = this.leftTitleTextView;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
            appCompatTextView4 = null;
        }
        linearLayout.addView(appCompatTextView4);
        AppCompatTextView appCompatTextView5 = this.leftTitleTextView;
        if (appCompatTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
            appCompatTextView5 = null;
        }
        ViewGroup.LayoutParams layoutParams = appCompatTextView5.getLayoutParams();
        if (layoutParams != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = new LinearLayoutCompat.LayoutParams(layoutParams);
            layoutParams2.setMargins(0, 0, 0, getLeftTextMarginVertical());
            AppCompatTextView appCompatTextView6 = this.leftTitleTextView;
            if (appCompatTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
                appCompatTextView6 = null;
            }
            appCompatTextView6.setLayoutParams(layoutParams2);
        }
        AppCompatTextView appCompatTextView7 = new AppCompatTextView(getContext());
        this.leftSubTitleTextView = appCompatTextView7;
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        appCompatTextView7.setLineSpacing(densityUtils.dipToPx(context2, 4.0f) * 1.0f, 1.0f);
        AppCompatTextView appCompatTextView8 = this.leftSubTitleTextView;
        if (appCompatTextView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
            appCompatTextView8 = null;
        }
        appCompatTextView8.setTextColor(this.leftSubTitleTextColor);
        AppCompatTextView appCompatTextView9 = this.leftSubTitleTextView;
        if (appCompatTextView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
            appCompatTextView9 = null;
        }
        float leftSubTitleTextSize = getLeftSubTitleTextSize();
        float fPx2sp2 = this.DEFAULT_LEFT_SUB_TEXT_SIZE;
        if (leftSubTitleTextSize != fPx2sp2) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            fPx2sp2 = px2sp(context3, getLeftSubTitleTextSize());
        }
        appCompatTextView9.setTextSize(fPx2sp2);
        AppCompatTextView appCompatTextView10 = this.leftSubTitleTextView;
        if (appCompatTextView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
            appCompatTextView10 = null;
        }
        appCompatTextView10.setText(this.leftSubTitleText);
        AppCompatTextView appCompatTextView11 = this.leftSubTitleTextView;
        if (appCompatTextView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
            appCompatTextView11 = null;
        }
        linearLayout.addView(appCompatTextView11);
        linearLayoutCompat.addView(linearLayout);
        if (linearLayout.getLayoutParams() != null) {
            LinearLayoutCompat.LayoutParams layoutParams3 = new LinearLayoutCompat.LayoutParams(0, -2);
            linearLayout.setGravity(16);
            ((LinearLayout.LayoutParams) layoutParams3).weight = 1.0f;
            layoutParams3.setMargins(0, 0, getLeftLayoutMarginHorizontal(), 0);
            linearLayout.setLayoutParams(layoutParams3);
        }
        int rightViewType = getRightViewType();
        if (rightViewType == RightView.TYPE_TEXT.getType()) {
            initRightTextView(linearLayoutCompat);
        } else if (rightViewType == RightView.TYPE_IMAGE.getType()) {
            initRightImageView(linearLayoutCompat);
        } else if (rightViewType == RightView.TYPE_SWITCH.getType()) {
            initRightSwitch(linearLayoutCompat);
        } else if (rightViewType == RightView.TYPE_TEXT_IMAGE.getType()) {
            initTextImage(linearLayoutCompat);
        }
        this.viewLine = new View(getContext());
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        LinearLayoutCompat.LayoutParams layoutParams4 = new LinearLayoutCompat.LayoutParams(-1, densityUtils.dipToPx(context4, 1.0f));
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        int iDipToPx = densityUtils.dipToPx(context5, 12.0f);
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        layoutParams4.setMargins(iDipToPx, 0, densityUtils.dipToPx(context6, 12.0f), 0);
        View view2 = this.viewLine;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
            view2 = null;
        }
        view2.setLayoutParams(layoutParams4);
        View view3 = this.viewLine;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
            view3 = null;
        }
        view3.setBackgroundColor(getContext().getResources().getColor(R.color.shdr_mulan_gray_eight));
        View view4 = this.viewLine;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
            view4 = null;
        }
        addView(view4);
        if (this.lineShowStatus) {
            return;
        }
        View view5 = this.viewLine;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
        } else {
            view = view5;
        }
        view.setVisibility(8);
    }

    private final int px2sp(Context context, float pxValue) {
        return (int) ((pxValue / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private final void setItemPaddingBottom(int i) {
        this.itemPaddingBottom.setValue(this, $$delegatedProperties[3], Integer.valueOf(i));
    }

    private final void setItemPaddingLeft(int i) {
        this.itemPaddingLeft.setValue(this, $$delegatedProperties[0], Integer.valueOf(i));
    }

    private final void setItemPaddingRight(int i) {
        this.itemPaddingRight.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    private final void setItemPaddingTop(int i) {
        this.itemPaddingTop.setValue(this, $$delegatedProperties[2], Integer.valueOf(i));
    }

    private final void setLeftLayoutMarginHorizontal(int i) {
        this.leftLayoutMarginHorizontal.setValue(this, $$delegatedProperties[5], Integer.valueOf(i));
    }

    private final void setLeftSubTitleTextSize(float f) {
        this.leftSubTitleTextSize.setValue(this, $$delegatedProperties[8], Float.valueOf(f));
    }

    private final void setLeftTextMarginVertical(int i) {
        this.leftTextMarginVertical.setValue(this, $$delegatedProperties[4], Integer.valueOf(i));
    }

    private final void setLeftTitleTextSize(float f) {
        this.leftTitleTextSize.setValue(this, $$delegatedProperties[6], Float.valueOf(f));
    }

    private final void setRightImageHeight(int i) {
        this.rightImageHeight.setValue(this, $$delegatedProperties[11], Integer.valueOf(i));
    }

    private final void setRightImageMarginLeft(int i) {
        this.rightImageMarginLeft.setValue(this, $$delegatedProperties[12], Integer.valueOf(i));
    }

    private final void setRightImageRes(int i) {
        this.rightImageRes.setValue(this, $$delegatedProperties[9], Integer.valueOf(i));
    }

    private final void setRightImageWidth(int i) {
        this.rightImageWidth.setValue(this, $$delegatedProperties[10], Integer.valueOf(i));
    }

    private final void setRightTextSize(float f) {
        this.rightTextSize.setValue(this, $$delegatedProperties[7], Float.valueOf(f));
    }

    private final void setRightViewType(int i) {
        this.rightViewType.setValue(this, $$delegatedProperties[13], Integer.valueOf(i));
    }

    public final SwitchCompat getRightSwitchView() {
        SwitchCompat switchCompat = this.rightSwitch;
        if (switchCompat != null) {
            return switchCompat;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightSwitch");
        return null;
    }

    public final boolean setItemViewText(String leftTitleText, String leftSubTitleText) {
        if (TextUtils.isEmpty(leftTitleText) && TextUtils.isEmpty(leftSubTitleText)) {
            setVisibility(8);
            return false;
        }
        AppCompatTextView appCompatTextView = this.leftTitleTextView;
        AppCompatTextView appCompatTextView2 = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
            appCompatTextView = null;
        }
        appCompatTextView.setText(leftTitleText);
        AppCompatTextView appCompatTextView3 = this.leftSubTitleTextView;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
        } else {
            appCompatTextView2 = appCompatTextView3;
        }
        appCompatTextView2.setText(leftSubTitleText);
        return true;
    }

    public final boolean setItemViewTextWithHtml(String itemTitle, String itemSubtitle) {
        if (TextUtils.isEmpty(itemTitle) && TextUtils.isEmpty(itemSubtitle)) {
            setVisibility(8);
            return false;
        }
        AppCompatTextView appCompatTextView = this.leftTitleTextView;
        AppCompatTextView appCompatTextView2 = null;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
            appCompatTextView = null;
        }
        appCompatTextView.setText(itemTitle);
        AppCompatTextView appCompatTextView3 = this.leftSubTitleTextView;
        if (appCompatTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
            appCompatTextView3 = null;
        }
        appCompatTextView3.setText(getUrlSpannable(itemSubtitle));
        AppCompatTextView appCompatTextView4 = this.leftSubTitleTextView;
        if (appCompatTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
        } else {
            appCompatTextView2 = appCompatTextView4;
        }
        appCompatTextView2.setMovementMethod(LinkMovementMethod.getInstance());
        return true;
    }

    public final void setLeftSubTitleText(String leftSubTitleText) {
        AppCompatTextView appCompatTextView = this.leftSubTitleTextView;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftSubTitleTextView");
            appCompatTextView = null;
        }
        appCompatTextView.setText(leftSubTitleText);
    }

    public final void setLeftTitleText(String leftTitleText) {
        AppCompatTextView appCompatTextView = this.leftTitleTextView;
        if (appCompatTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftTitleTextView");
            appCompatTextView = null;
        }
        appCompatTextView.setText(leftTitleText);
    }

    public final void setRightSwitch(boolean check) {
        if (RightView.TYPE_SWITCH.getType() == getRightViewType()) {
            this.stateChecked = check;
            SwitchCompat switchCompat = this.rightSwitch;
            if (switchCompat == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightSwitch");
                switchCompat = null;
            }
            switchCompat.setChecked(this.stateChecked);
        }
    }

    public final void setRightText(String rightText) {
        if (RightView.TYPE_TEXT.getType() == getRightViewType() || RightView.TYPE_TEXT_IMAGE.getType() == getRightViewType()) {
            AppCompatTextView appCompatTextView = this.rightTextView;
            if (appCompatTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightTextView");
                appCompatTextView = null;
            }
            appCompatTextView.setText(rightText);
        }
    }

    public final void setViewLineShowStatus(boolean show) {
        View view = null;
        if (show) {
            View view2 = this.viewLine;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewLine");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        View view3 = this.viewLine;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewLine");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }
}
