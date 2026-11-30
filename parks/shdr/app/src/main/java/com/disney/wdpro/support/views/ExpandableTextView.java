package com.disney.wdpro.support.views;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.AlignmentSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.util.PatternsCompat;
import com.disney.wdpro.shdr_binding_lib.fragments.ScanFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.models.ExpandableStatusFix;
import com.disney.wdpro.support.models.FormatData;
import com.disney.wdpro.support.models.LinkType;
import com.disney.wdpro.support.models.StatusType;
import com.disney.wdpro.support.models.UUIDUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u009e\u00012\u00020\u0001:\f\u0099\u0001\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010b\u001a\u00020c2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010d\u001a\u00020e2\b\u0010f\u001a\u0004\u0018\u00010CH\u0002J\u0010\u0010g\u001a\u00020c2\b\u0010h\u001a\u0004\u0018\u00010RJ\u0010\u0010i\u001a\u00020c2\b\u0010j\u001a\u0004\u0018\u00010RJ\u0010\u0010k\u001a\u00020c2\b\u0010f\u001a\u0004\u0018\u00010RJ\b\u0010l\u001a\u00020cH\u0002J\u001a\u0010q\u001a\u00020e2\b\u0010r\u001a\u0004\u0018\u0001002\u0006\u0010s\u001a\u00020\rH\u0002J\u0018\u0010t\u001a\u00020\u00072\u0006\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020vH\u0002J \u0010x\u001a\u00020c2\u0006\u0010y\u001a\u00020e2\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020\u0007H\u0002J \u0010}\u001a\u00020c2\u0006\u0010y\u001a\u00020e2\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020\u0007H\u0002J \u0010~\u001a\u00020c2\u0006\u0010y\u001a\u00020e2\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020\u0007H\u0002J\u0012\u0010\u007f\u001a\u00020c2\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001J\u0017\u0010\u0082\u0001\u001a\u00020c2\f\b\u0002\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002J>\u0010\u0083\u0001\u001a\u00020\u00072\u0007\u0010\u0084\u0001\u001a\u00020R2\u0006\u0010|\u001a\u00020\u00072\u0007\u0010\u0085\u0001\u001a\u00020\u00072\u0007\u0010\u0086\u0001\u001a\u00020v2\u0007\u0010\u0087\u0001\u001a\u00020v2\u0007\u0010\u0088\u0001\u001a\u00020vH\u0002J\u0012\u0010r\u001a\u0002002\b\u0010f\u001a\u0004\u0018\u00010CH\u0002J\u0012\u0010\u0089\u0001\u001a\u00020c2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0014J\u0013\u0010\u008e\u0001\u001a\u00020\r2\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0016J\u0007\u0010\u0097\u0001\u001a\u00020\rJ\u000f\u0010\u0098\u0001\u001a\u00020c2\u0006\u00104\u001a\u00020\rJ\u0018\u0010+\u001a\u00020c2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010&\u001a\u00020\rR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u0011R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00101\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u0010\u0011R\u000e\u00103\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u000f\"\u0004\b6\u0010\u0011R\u001a\u00107\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u000f\"\u0004\b8\u0010\u0011R\u001a\u00109\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u000f\"\u0004\b:\u0010\u0011R\u001a\u0010;\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u000f\"\u0004\b<\u0010\u0011R\u001a\u0010=\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0010\u0010B\u001a\u0004\u0018\u00010CX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010D\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010?\"\u0004\bF\u0010AR\u000e\u0010G\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010H\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010?\"\u0004\bJ\u0010AR\u001a\u0010K\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010?\"\u0004\bM\u0010AR\u001a\u0010N\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010?\"\u0004\bP\u0010AR\u001c\u0010Q\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001c\u0010W\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010T\"\u0004\bY\u0010VR\u001c\u0010Z\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010T\"\u0004\b\\\u0010VR\u0010\u0010]\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010^\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010?\"\u0004\b`\u0010AR\u000e\u0010a\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010m\u001a\u00020R8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010TR\u0014\u0010o\u001a\u00020R8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010TR\u001d\u0010\u008b\u0001\u001a\u00020\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u000f\"\u0005\b\u008d\u0001\u0010\u0011R\"\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0092\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "textPaint", "Landroid/text/TextPaint;", "linkHit", "", "getLinkHit", "()Z", "setLinkHit", "(Z)V", "mContext", "mModel", "Lcom/disney/wdpro/support/models/ExpandableStatusFix;", "mDynamicLayout", "Landroid/text/DynamicLayout;", "mLimitLines", "currentLines", "mWidth", "linkDrawable", "Landroid/graphics/drawable/Drawable;", "getLinkDrawable", "()Landroid/graphics/drawable/Drawable;", "setLinkDrawable", "(Landroid/graphics/drawable/Drawable;)V", "linkClickListener", "Lcom/disney/wdpro/support/views/ExpandableTextView$OnLinkClickListener;", "getLinkClickListener", "()Lcom/disney/wdpro/support/views/ExpandableTextView$OnLinkClickListener;", "setLinkClickListener", "(Lcom/disney/wdpro/support/views/ExpandableTextView$OnLinkClickListener;)V", "needRealExpandOrContract", "expandOrContractClickListener", "Lcom/disney/wdpro/support/views/ExpandableTextView$OnExpandOrContractClickListener;", "getExpandOrContractClickListener", "()Lcom/disney/wdpro/support/views/ExpandableTextView$OnExpandOrContractClickListener;", "setExpandOrContractClickListener", "(Lcom/disney/wdpro/support/views/ExpandableTextView$OnExpandOrContractClickListener;)V", "isNeedContract", "setNeedContract", "mFormatData", "Lcom/disney/wdpro/support/models/FormatData;", "isNeedExpend", "setNeedExpend", "mNeedConvertUrl", "mNeedMention", "isNeedLink", "setNeedLink", "isNeedSelf", "setNeedSelf", "isNeedAlwaysShowRight", "setNeedAlwaysShowRight", "isNeedAnimation", "setNeedAnimation", "expandableLineCount", "getExpandableLineCount", "()I", "setExpandableLineCount", "(I)V", "mContent", "", "expandTextColor", "getExpandTextColor", "setExpandTextColor", "mMentionTextColor", "expandableLinkTextColor", "getExpandableLinkTextColor", "setExpandableLinkTextColor", "selfTextColor", "getSelfTextColor", "setSelfTextColor", "contractTextColor", "getContractTextColor", "setContractTextColor", "expandString", "", "getExpandString", "()Ljava/lang/String;", "setExpandString", "(Ljava/lang/String;)V", "contractString", "getContractString", "setContractString", "selfString", "getSelfString", "setSelfString", "mEndExpandContent", "endExpandTextColor", "getEndExpandTextColor", "setEndExpandTextColor", "isAttached", "init", "", "setRealContent", "Landroid/text/SpannableStringBuilder;", "content", "setEndExpendContent", "endExpendContent", "setSelfContent", "self", "setContent", "doSetContent", "expandEndContent", "getExpandEndContent", "hideEndContent", "getHideEndContent", "dealLink", "formatData", "ignoreMore", "getFitSpaceCount", "emptyWidth", "", "endStringWidth", "addSelf", "ssb", "data", "Lcom/disney/wdpro/support/models/FormatData$PositionData;", "endPosition", "addMention", "addUrl", "setCurrStatus", "type", "Lcom/disney/wdpro/support/models/StatusType;", UIProperty.action, "getFitPosition", "endString", "startPosition", "lineWidth", "endStringWith", "offset", ScanFragment.SERVICE_URL_ACTION_PARAM, "model", "dontConsumeNonUrlClicks", "getDontConsumeNonUrlClicks", "setDontConsumeNonUrlClicks", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "onGetLineCountListener", "Lcom/disney/wdpro/support/views/ExpandableTextView$OnGetLineCountListener;", "getOnGetLineCountListener", "()Lcom/disney/wdpro/support/views/ExpandableTextView$OnGetLineCountListener;", "setOnGetLineCountListener", "(Lcom/disney/wdpro/support/views/ExpandableTextView$OnGetLineCountListener;)V", "ismNeedMention", "setNeedMention", "SelfImageSpan", "LocalLinkMovementMethod", "OnLinkClickListener", "OnGetLineCountListener", "OnExpandOrContractClickListener", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExpandableTextView extends AppCompatTextView {
    public static final String DEFAULT_CONTENT = "                                                                                                                                                                                                                                                                                                                           ";
    private static final int DEF_MAX_LINE = 4;
    public static final String IMAGE_TARGET = "";
    public static final String Space = " ";
    public static final String regexp_mention = "@[\\w\\p{InCJKUnifiedIdeographs}-]{1,26}";
    private static int retryTime = 0;
    public static final String self_regex = "\\[([^\\[]*)\\]\\(([^\\(]*)\\)";
    private String contractString;
    private int contractTextColor;
    private int currentLines;
    private boolean dontConsumeNonUrlClicks;
    private int endExpandTextColor;
    private OnExpandOrContractClickListener expandOrContractClickListener;
    private String expandString;
    private int expandTextColor;
    private int expandableLineCount;
    private int expandableLinkTextColor;
    private boolean isAttached;
    private boolean isNeedAlwaysShowRight;
    private boolean isNeedAnimation;
    private boolean isNeedContract;
    private boolean isNeedExpend;
    private boolean isNeedLink;
    private boolean isNeedSelf;
    private OnLinkClickListener linkClickListener;
    private Drawable linkDrawable;
    private boolean linkHit;
    private CharSequence mContent;
    private Context mContext;
    private DynamicLayout mDynamicLayout;
    private String mEndExpandContent;
    private FormatData mFormatData;
    private int mLimitLines;
    private int mMentionTextColor;
    private ExpandableStatusFix mModel;
    private boolean mNeedConvertUrl;
    private boolean mNeedMention;
    private int mWidth;
    private boolean needRealExpandOrContract;
    private OnGetLineCountListener onGetLineCountListener;
    private String selfString;
    private int selfTextColor;
    private TextPaint textPaint;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String TEXT_CONTRACT = "";
    private static String TEXT_EXPEND = "";
    private static String TEXT_TARGET = "";
    private static final String TARGET = "";

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000bR\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView$Companion;", "", "<init>", "()V", "DEF_MAX_LINE", "", "TEXT_CONTRACT", "", "getTEXT_CONTRACT", "()Ljava/lang/String;", "setTEXT_CONTRACT", "(Ljava/lang/String;)V", "TEXT_EXPEND", "getTEXT_EXPEND", "setTEXT_EXPEND", "Space", "TEXT_TARGET", "getTEXT_TARGET", "setTEXT_TARGET", "IMAGE_TARGET", "TARGET", "getTARGET", "DEFAULT_CONTENT", "retryTime", "regexp_mention", "self_regex", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTARGET() {
            return ExpandableTextView.TARGET;
        }

        public final String getTEXT_CONTRACT() {
            return ExpandableTextView.TEXT_CONTRACT;
        }

        public final String getTEXT_EXPEND() {
            return ExpandableTextView.TEXT_EXPEND;
        }

        public final String getTEXT_TARGET() {
            return ExpandableTextView.TEXT_TARGET;
        }

        public final void setTEXT_CONTRACT(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            ExpandableTextView.TEXT_CONTRACT = str;
        }

        public final void setTEXT_EXPEND(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            ExpandableTextView.TEXT_EXPEND = str;
        }

        public final void setTEXT_TARGET(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            ExpandableTextView.TEXT_TARGET = str;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView$LocalLinkMovementMethod;", "Landroid/text/method/LinkMovementMethod;", "<init>", "()V", "onTouchEvent", "", "widget", "Landroid/widget/TextView;", "buffer", "Landroid/text/Spannable;", "event", "Landroid/view/MotionEvent;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LocalLinkMovementMethod extends LinkMovementMethod {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static LocalLinkMovementMethod sInstance;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView$LocalLinkMovementMethod$Companion;", "", "<init>", "()V", "sInstance", "Lcom/disney/wdpro/support/views/ExpandableTextView$LocalLinkMovementMethod;", "getSInstance", "()Lcom/disney/wdpro/support/views/ExpandableTextView$LocalLinkMovementMethod;", "setSInstance", "(Lcom/disney/wdpro/support/views/ExpandableTextView$LocalLinkMovementMethod;)V", "instance", "getInstance", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final LocalLinkMovementMethod getInstance() {
                if (getSInstance() == null) {
                    setSInstance(new LocalLinkMovementMethod());
                }
                return getSInstance();
            }

            public final LocalLinkMovementMethod getSInstance() {
                return LocalLinkMovementMethod.sInstance;
            }

            public final void setSInstance(LocalLinkMovementMethod localLinkMovementMethod) {
                LocalLinkMovementMethod.sInstance = localLinkMovementMethod;
            }
        }

        @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
        public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            Intrinsics.checkNotNullParameter(event, "event");
            int action = event.getAction();
            if (action != 0 && action != 1) {
                return Touch.onTouchEvent(widget, buffer, event);
            }
            int x = (int) event.getX();
            int y = (int) event.getY();
            int totalPaddingLeft = x - widget.getTotalPaddingLeft();
            int totalPaddingTop = y - widget.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + widget.getScrollX();
            int scrollY = totalPaddingTop + widget.getScrollY();
            Layout layout = widget.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            Intrinsics.checkNotNull(clickableSpanArr);
            if (clickableSpanArr.length == 0) {
                Selection.removeSelection(buffer);
                Touch.onTouchEvent(widget, buffer, event);
                return false;
            }
            if (action == 0) {
                Selection.setSelection(buffer, buffer.getSpanStart(clickableSpanArr[0]), buffer.getSpanEnd(clickableSpanArr[0]));
            } else if (action == 1) {
                clickableSpanArr[0].onClick(widget);
            }
            if (widget instanceof ExpandableTextView) {
                ((ExpandableTextView) widget).setLinkHit(true);
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView$OnExpandOrContractClickListener;", "", "onClick", "", "type", "Lcom/disney/wdpro/support/models/StatusType;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnExpandOrContractClickListener {
        void onClick(StatusType type);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView$OnGetLineCountListener;", "", "onGetLineCount", "", "lineCount", "", "canExpand", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnGetLineCountListener {
        void onGetLineCount(int lineCount, boolean canExpand);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView$OnLinkClickListener;", "", "onLinkClickListener", "", "type", "Lcom/disney/wdpro/support/models/LinkType;", "content", "", "selfContent", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnLinkClickListener {
        void onLinkClickListener(LinkType type, String content, String selfContent);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016JP\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/views/ExpandableTextView$SelfImageSpan;", "Landroid/text/style/ImageSpan;", "drawable", "Landroid/graphics/drawable/Drawable;", "verticalAlignment", "", "<init>", "(Lcom/disney/wdpro/support/views/ExpandableTextView;Landroid/graphics/drawable/Drawable;I)V", "getDrawable", "draw", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "start", "end", "x", "", UIProperty.top, "y", UIProperty.bottom, "paint", "Landroid/graphics/Paint;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class SelfImageSpan extends ImageSpan {
        private final Drawable drawable;
        final /* synthetic */ ExpandableTextView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelfImageSpan(ExpandableTextView expandableTextView, Drawable drawable, int i) {
            super(drawable, i);
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            this.this$0 = expandableTextView;
            this.drawable = drawable;
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(paint, "paint");
            Drawable drawable = getDrawable();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int i = ((((fontMetricsInt.descent + y) + y) + fontMetricsInt.ascent) / 2) - (drawable.getBounds().bottom / 2);
            canvas.save();
            canvas.translate(x, i);
            drawable.draw(canvas);
            canvas.restore();
        }

        @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
        public Drawable getDrawable() {
            return this.drawable;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.needRealExpandOrContract = true;
        this.isNeedContract = true;
        this.isNeedExpend = true;
        this.mNeedConvertUrl = true;
        this.mNeedMention = true;
        this.isNeedLink = true;
        this.isNeedAnimation = true;
        this.dontConsumeNonUrlClicks = true;
        init(context, attributeSet, i);
        setMovementMethod(LocalLinkMovementMethod.INSTANCE.getInstance());
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.disney.wdpro.support.views.ExpandableTextView.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (!ExpandableTextView.this.isAttached) {
                    ExpandableTextView.this.doSetContent();
                }
                ExpandableTextView.this.isAttached = true;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        });
    }

    public /* synthetic */ ExpandableTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void action(StatusType type) {
        int i = this.currentLines;
        int i2 = this.expandableLineCount;
        final boolean z = i < i2;
        if (type != null) {
            this.isNeedAnimation = false;
        }
        if (this.isNeedAnimation) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.support.views.ExpandableTextView$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ExpandableTextView.action$lambda$1(z, this, valueAnimator);
                }
            });
            valueAnimatorOfFloat.setDuration(100L);
            valueAnimatorOfFloat.start();
            return;
        }
        if (z) {
            int i3 = this.mLimitLines;
            this.currentLines = i3 + (i2 - i3);
        } else if (this.isNeedContract) {
            this.currentLines = this.mLimitLines;
        }
        setText(setRealContent(this.mContent));
    }

    static /* synthetic */ void action$default(ExpandableTextView expandableTextView, StatusType statusType, int i, Object obj) {
        if ((i & 1) != 0) {
            statusType = null;
        }
        expandableTextView.action(statusType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void action$lambda$1(boolean z, ExpandableTextView expandableTextView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (z) {
            int i = expandableTextView.mLimitLines;
            expandableTextView.currentLines = i + ((int) ((expandableTextView.expandableLineCount - i) * fFloatValue));
        } else if (expandableTextView.isNeedContract) {
            int i2 = expandableTextView.mLimitLines;
            expandableTextView.currentLines = i2 + ((int) ((expandableTextView.expandableLineCount - i2) * (1 - fFloatValue)));
        }
        expandableTextView.setText(expandableTextView.setRealContent(expandableTextView.mContent));
    }

    private final void addMention(SpannableStringBuilder ssb, final FormatData.PositionData data, int endPosition) {
        ssb.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.views.ExpandableTextView.addMention.1
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View widget) {
                NBSActionInstrumentation.onClickEventEnter(widget);
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (ExpandableTextView.this.getLinkClickListener() != null) {
                    OnLinkClickListener linkClickListener = ExpandableTextView.this.getLinkClickListener();
                    Intrinsics.checkNotNull(linkClickListener);
                    linkClickListener.onLinkClickListener(LinkType.MENTION_TYPE, data.getUrl(), null);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(ExpandableTextView.this.mMentionTextColor);
                ds.setUnderlineText(false);
            }
        }, data.getStart(), endPosition, 17);
    }

    private final void addSelf(SpannableStringBuilder ssb, final FormatData.PositionData data, int endPosition) {
        ssb.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.views.ExpandableTextView.addSelf.1
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View widget) {
                NBSActionInstrumentation.onClickEventEnter(widget);
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (ExpandableTextView.this.getLinkClickListener() != null) {
                    OnLinkClickListener linkClickListener = ExpandableTextView.this.getLinkClickListener();
                    Intrinsics.checkNotNull(linkClickListener);
                    linkClickListener.onLinkClickListener(LinkType.SELF, data.getSelfAim(), data.getSelfContent());
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(ExpandableTextView.this.getSelfTextColor());
                ds.setUnderlineText(false);
            }
        }, data.getStart(), endPosition, 17);
    }

    private final void addUrl(SpannableStringBuilder ssb, final FormatData.PositionData data, int endPosition) {
        ssb.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.support.views.ExpandableTextView.addUrl.1
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View widget) {
                NBSActionInstrumentation.onClickEventEnter(widget);
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (ExpandableTextView.this.getLinkClickListener() != null) {
                    OnLinkClickListener linkClickListener = ExpandableTextView.this.getLinkClickListener();
                    Intrinsics.checkNotNull(linkClickListener);
                    linkClickListener.onLinkClickListener(LinkType.LINK_TYPE, data.getUrl(), null);
                } else {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setFlags(268435456);
                    intent.setData(Uri.parse(data.getUrl()));
                    Context context = ExpandableTextView.this.mContext;
                    Intrinsics.checkNotNull(context);
                    context.startActivity(intent);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(ExpandableTextView.this.getExpandableLinkTextColor());
                ds.setUnderlineText(false);
            }
        }, data.getStart() + 1, endPosition, 17);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    private final SpannableStringBuilder dealLink(FormatData formatData, boolean ignoreMore) {
        int length;
        int length2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ExpandableStatusFix expandableStatusFix = this.mModel;
        if (expandableStatusFix != null) {
            Intrinsics.checkNotNull(expandableStatusFix);
            if (expandableStatusFix.getStatus() != null) {
                ExpandableStatusFix expandableStatusFix2 = this.mModel;
                if ((expandableStatusFix2 != null ? expandableStatusFix2.getStatus() : null) != null) {
                    ExpandableStatusFix expandableStatusFix3 = this.mModel;
                    if ((expandableStatusFix3 != null ? expandableStatusFix3.getStatus() : null) == StatusType.STATUS_CONTRACT) {
                        int i = this.mLimitLines;
                        this.currentLines = i + (this.expandableLineCount - i);
                    } else if (this.isNeedContract) {
                        this.currentLines = this.mLimitLines;
                    }
                } else if (this.isNeedContract) {
                    this.currentLines = this.mLimitLines;
                }
            }
        }
        if (ignoreMore) {
            int i2 = this.currentLines;
            if (i2 < this.expandableLineCount) {
                int i3 = i2 - 1;
                DynamicLayout dynamicLayout = this.mDynamicLayout;
                Intrinsics.checkNotNull(dynamicLayout);
                int lineEnd = dynamicLayout.getLineEnd(i3);
                DynamicLayout dynamicLayout2 = this.mDynamicLayout;
                Intrinsics.checkNotNull(dynamicLayout2);
                int lineStart = dynamicLayout2.getLineStart(i3);
                DynamicLayout dynamicLayout3 = this.mDynamicLayout;
                Intrinsics.checkNotNull(dynamicLayout3);
                float lineWidth = dynamicLayout3.getLineWidth(i3);
                String hideEndContent = getHideEndContent();
                TextPaint textPaint = this.textPaint;
                Intrinsics.checkNotNull(textPaint);
                int fitPosition = getFitPosition(hideEndContent, lineEnd, lineStart, lineWidth, textPaint.measureText(hideEndContent), 0.0f);
                String formatedContent = formatData != null ? formatData.getFormatedContent() : null;
                Intrinsics.checkNotNull(formatedContent);
                String strSubstring = formatedContent.substring(0, fitPosition);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (StringsKt.endsWith$default(strSubstring, "\n", false, 2, (Object) null)) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                spannableStringBuilder.append((CharSequence) strSubstring);
                if (this.isNeedAlwaysShowRight) {
                    float lineWidth2 = 0.0f;
                    for (int i4 = 0; i4 < i3; i4++) {
                        DynamicLayout dynamicLayout4 = this.mDynamicLayout;
                        Intrinsics.checkNotNull(dynamicLayout4);
                        lineWidth2 += dynamicLayout4.getLineWidth(i4);
                    }
                    TextPaint textPaint2 = this.textPaint;
                    Intrinsics.checkNotNull(textPaint2);
                    float fMeasureText = ((lineWidth2 / i3) - lineWidth) - textPaint2.measureText(hideEndContent);
                    if (fMeasureText > 0.0f) {
                        TextPaint textPaint3 = this.textPaint;
                        Intrinsics.checkNotNull(textPaint3);
                        int i5 = 0;
                        while (i5 * textPaint3.measureText(" ") < fMeasureText) {
                            i5++;
                        }
                        int i6 = i5 - 1;
                        for (int i7 = 0; i7 < i6; i7++) {
                            spannableStringBuilder.append(" ");
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) hideEndContent);
                if (TextUtils.isEmpty(this.mEndExpandContent)) {
                    length2 = 0;
                } else {
                    String str = this.mEndExpandContent;
                    Intrinsics.checkNotNull(str);
                    length2 = str.length() + 2;
                }
                Object obj = new ClickableSpan() { // from class: com.disney.wdpro.support.views.ExpandableTextView.dealLink.1
                    @Override // android.text.style.ClickableSpan
                    @SensorsDataInstrumented
                    public void onClick(View widget) {
                        NBSActionInstrumentation.onClickEventEnter(widget);
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        if (ExpandableTextView.this.needRealExpandOrContract) {
                            if (ExpandableTextView.this.mModel != null) {
                                ExpandableStatusFix expandableStatusFix4 = ExpandableTextView.this.mModel;
                                Intrinsics.checkNotNull(expandableStatusFix4);
                                expandableStatusFix4.setStatus(StatusType.STATUS_CONTRACT);
                                ExpandableTextView expandableTextView = ExpandableTextView.this;
                                ExpandableStatusFix expandableStatusFix5 = expandableTextView.mModel;
                                Intrinsics.checkNotNull(expandableStatusFix5);
                                expandableTextView.action(expandableStatusFix5.getStatus());
                            } else {
                                ExpandableTextView.action$default(ExpandableTextView.this, null, 1, null);
                            }
                        }
                        if (ExpandableTextView.this.getExpandOrContractClickListener() != null) {
                            OnExpandOrContractClickListener expandOrContractClickListener = ExpandableTextView.this.getExpandOrContractClickListener();
                            Intrinsics.checkNotNull(expandOrContractClickListener);
                            expandOrContractClickListener.onClick(StatusType.STATUS_EXPAND);
                        }
                        SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                        NBSActionInstrumentation.onClickEventExit();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        super.updateDrawState(ds);
                        ds.setColor(ExpandableTextView.this.getExpandTextColor());
                        ds.setUnderlineText(false);
                    }
                };
                int length3 = spannableStringBuilder.length();
                String str2 = this.expandString;
                Intrinsics.checkNotNull(str2);
                spannableStringBuilder.setSpan(obj, (length3 - str2.length()) - length2, spannableStringBuilder.length(), 17);
            } else {
                Intrinsics.checkNotNull(formatData);
                spannableStringBuilder.append(formatData.getFormatedContent());
                if (this.isNeedContract) {
                    String expandEndContent = getExpandEndContent();
                    if (this.isNeedAlwaysShowRight) {
                        DynamicLayout dynamicLayout5 = this.mDynamicLayout;
                        Intrinsics.checkNotNull(dynamicLayout5);
                        int lineCount = dynamicLayout5.getLineCount() - 1;
                        DynamicLayout dynamicLayout6 = this.mDynamicLayout;
                        Intrinsics.checkNotNull(dynamicLayout6);
                        float lineWidth3 = dynamicLayout6.getLineWidth(lineCount);
                        float lineWidth4 = 0.0f;
                        for (int i8 = 0; i8 < lineCount; i8++) {
                            DynamicLayout dynamicLayout7 = this.mDynamicLayout;
                            Intrinsics.checkNotNull(dynamicLayout7);
                            lineWidth4 += dynamicLayout7.getLineWidth(i8);
                        }
                        float f = (lineWidth4 / lineCount) - lineWidth3;
                        TextPaint textPaint4 = this.textPaint;
                        Intrinsics.checkNotNull(textPaint4);
                        float fMeasureText2 = f - textPaint4.measureText(expandEndContent);
                        if (fMeasureText2 > 0.0f) {
                            TextPaint textPaint5 = this.textPaint;
                            Intrinsics.checkNotNull(textPaint5);
                            int i9 = 0;
                            while (i9 * textPaint5.measureText(" ") < fMeasureText2) {
                                i9++;
                            }
                            int i10 = i9 - 1;
                            for (int i11 = 0; i11 < i10; i11++) {
                                spannableStringBuilder.append(" ");
                            }
                        }
                    }
                    spannableStringBuilder.append((CharSequence) expandEndContent);
                    if (TextUtils.isEmpty(this.mEndExpandContent)) {
                        length = 0;
                    } else {
                        String str3 = this.mEndExpandContent;
                        Intrinsics.checkNotNull(str3);
                        length = str3.length() + 2;
                    }
                    Object obj2 = new ClickableSpan() { // from class: com.disney.wdpro.support.views.ExpandableTextView.dealLink.2
                        @Override // android.text.style.ClickableSpan
                        @SensorsDataInstrumented
                        public void onClick(View widget) {
                            NBSActionInstrumentation.onClickEventEnter(widget);
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            if (ExpandableTextView.this.mModel != null) {
                                ExpandableStatusFix expandableStatusFix4 = ExpandableTextView.this.mModel;
                                Intrinsics.checkNotNull(expandableStatusFix4);
                                expandableStatusFix4.setStatus(StatusType.STATUS_EXPAND);
                                ExpandableTextView expandableTextView = ExpandableTextView.this;
                                ExpandableStatusFix expandableStatusFix5 = expandableTextView.mModel;
                                Intrinsics.checkNotNull(expandableStatusFix5);
                                expandableTextView.action(expandableStatusFix5.getStatus());
                            } else {
                                ExpandableTextView.action$default(ExpandableTextView.this, null, 1, null);
                            }
                            if (ExpandableTextView.this.getExpandOrContractClickListener() != null) {
                                OnExpandOrContractClickListener expandOrContractClickListener = ExpandableTextView.this.getExpandOrContractClickListener();
                                Intrinsics.checkNotNull(expandOrContractClickListener);
                                expandOrContractClickListener.onClick(StatusType.STATUS_CONTRACT);
                            }
                            SensorsDataAutoTrackHelper.trackViewOnClick(widget);
                            NBSActionInstrumentation.onClickEventExit();
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            super.updateDrawState(ds);
                            ds.setColor(ExpandableTextView.this.getContractTextColor());
                            ds.setUnderlineText(false);
                        }
                    };
                    int length4 = spannableStringBuilder.length();
                    String str4 = this.contractString;
                    Intrinsics.checkNotNull(str4);
                    spannableStringBuilder.setSpan(obj2, (length4 - str4.length()) - length, spannableStringBuilder.length(), 17);
                    Object standard = new AlignmentSpan.Standard(Layout.Alignment.ALIGN_OPPOSITE);
                    int length5 = spannableStringBuilder.length();
                    String str5 = this.contractString;
                    Intrinsics.checkNotNull(str5);
                    spannableStringBuilder.setSpan(standard, (length5 - str5.length()) - length, spannableStringBuilder.length(), 17);
                } else if (!TextUtils.isEmpty(this.mEndExpandContent)) {
                    spannableStringBuilder.append(this.mEndExpandContent);
                    Object foregroundColorSpan = new ForegroundColorSpan(this.endExpandTextColor);
                    int length6 = spannableStringBuilder.length();
                    String str6 = this.mEndExpandContent;
                    Intrinsics.checkNotNull(str6);
                    spannableStringBuilder.setSpan(foregroundColorSpan, length6 - str6.length(), spannableStringBuilder.length(), 17);
                }
            }
        } else {
            spannableStringBuilder.append(formatData != null ? formatData.getFormatedContent() : null);
            if (!TextUtils.isEmpty(this.mEndExpandContent)) {
                spannableStringBuilder.append(this.mEndExpandContent);
                Object foregroundColorSpan2 = new ForegroundColorSpan(this.endExpandTextColor);
                int length7 = spannableStringBuilder.length();
                String str7 = this.mEndExpandContent;
                Intrinsics.checkNotNull(str7);
                spannableStringBuilder.setSpan(foregroundColorSpan2, length7 - str7.length(), spannableStringBuilder.length(), 17);
            }
        }
        if (!TextUtils.isEmpty(this.selfString)) {
            Object styleSpan = new StyleSpan(1);
            String str8 = this.selfString;
            Intrinsics.checkNotNull(str8);
            spannableStringBuilder.setSpan(styleSpan, 0, str8.length(), 17);
            Object foregroundColorSpan3 = new ForegroundColorSpan(this.selfTextColor);
            String str9 = this.selfString;
            Intrinsics.checkNotNull(str9);
            spannableStringBuilder.setSpan(foregroundColorSpan3, 0, str9.length(), 17);
        }
        List<FormatData.PositionData> positionDatas = formatData != null ? formatData.getPositionDatas() : null;
        Intrinsics.checkNotNull(positionDatas);
        for (FormatData.PositionData positionData : positionDatas) {
            if (spannableStringBuilder.length() >= positionData.getEnd()) {
                if (positionData.getType() == LinkType.LINK_TYPE) {
                    if (this.isNeedExpend && ignoreMore) {
                        int length8 = spannableStringBuilder.length() - getHideEndContent().length();
                        if (positionData.getStart() < length8) {
                            Drawable drawable = this.linkDrawable;
                            Intrinsics.checkNotNull(drawable);
                            spannableStringBuilder.setSpan(new SelfImageSpan(this, drawable, 1), positionData.getStart(), positionData.getStart() + 1, 18);
                            int end = positionData.getEnd();
                            if (this.currentLines < this.expandableLineCount && length8 > positionData.getStart() + 1 && length8 < positionData.getEnd()) {
                                end = length8;
                            }
                            if (positionData.getStart() + 1 < length8) {
                                addUrl(spannableStringBuilder, positionData, end);
                            }
                        }
                    } else {
                        Drawable drawable2 = this.linkDrawable;
                        Intrinsics.checkNotNull(drawable2);
                        spannableStringBuilder.setSpan(new SelfImageSpan(this, drawable2, 1), positionData.getStart(), positionData.getStart() + 1, 18);
                        addUrl(spannableStringBuilder, positionData, positionData.getEnd());
                    }
                } else if (positionData.getType() == LinkType.MENTION_TYPE) {
                    if (this.isNeedExpend && ignoreMore) {
                        int length9 = spannableStringBuilder.length() - getHideEndContent().length();
                        if (positionData.getStart() < length9) {
                            int end2 = positionData.getEnd();
                            if (this.currentLines >= this.expandableLineCount || length9 >= positionData.getEnd()) {
                                length9 = end2;
                            }
                            addMention(spannableStringBuilder, positionData, length9);
                        }
                    } else {
                        addMention(spannableStringBuilder, positionData, positionData.getEnd());
                    }
                } else if (positionData.getType() == LinkType.SELF) {
                    if (this.isNeedExpend && ignoreMore) {
                        int length10 = spannableStringBuilder.length() - getHideEndContent().length();
                        if (positionData.getStart() < length10) {
                            int end3 = positionData.getEnd();
                            if (this.currentLines >= this.expandableLineCount || length10 >= positionData.getEnd()) {
                                length10 = end3;
                            }
                            addSelf(spannableStringBuilder, positionData, length10);
                        }
                    } else {
                        addSelf(spannableStringBuilder, positionData, positionData.getEnd());
                    }
                }
            }
        }
        setHighlightColor(0);
        setText(spannableStringBuilder);
        return spannableStringBuilder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doSetContent() {
        if (this.mContent == null) {
            return;
        }
        this.currentLines = this.mLimitLines;
        if (this.mWidth <= 0 && getWidth() > 0) {
            this.mWidth = (getWidth() - getPaddingLeft()) - getPaddingRight();
        }
        if (this.mWidth > 0) {
            setRealContent(String.valueOf(this.mContent));
            return;
        }
        if (retryTime > 10) {
            setText(DEFAULT_CONTENT);
        }
        post(new Runnable() { // from class: com.disney.wdpro.support.views.ExpandableTextView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ExpandableTextView.doSetContent$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doSetContent$lambda$0(ExpandableTextView expandableTextView) {
        retryTime++;
        expandableTextView.setContent(String.valueOf(expandableTextView.mContent));
    }

    private final FormatData formatData(CharSequence content) {
        int i;
        int i2;
        boolean z = true;
        FormatData formatData = new FormatData(null, 1, null);
        ArrayList arrayList = new ArrayList();
        int i3 = 2;
        Matcher matcher = Pattern.compile(self_regex, 2).matcher(content);
        StringBuffer stringBuffer = new StringBuffer();
        HashMap map = new HashMap();
        if (this.isNeedSelf) {
            ArrayList arrayList2 = new ArrayList();
            i = 0;
            int i4 = 0;
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                boolean z2 = z;
                String strSubstring = String.valueOf(content).substring(i4, iStart);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                stringBuffer.append(strSubstring);
                String strGroup = matcher.group();
                if (TextUtils.isEmpty(strGroup)) {
                    i = iEnd;
                } else {
                    Intrinsics.checkNotNull(strGroup);
                    String strSubstring2 = strGroup.substring(StringsKt.indexOf$default((CharSequence) strGroup, "[", 0, false, 6, (Object) null) + 1, StringsKt.indexOf$default((CharSequence) strGroup, "]", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String strSubstring3 = strGroup.substring(StringsKt.indexOf$default((CharSequence) strGroup, "(", 0, false, 6, (Object) null) + 1, StringsKt.indexOf$default((CharSequence) strGroup, ")", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    String uuid = UUIDUtils.INSTANCE.getUuid(strSubstring2.length());
                    arrayList2.add(new FormatData.PositionData(stringBuffer.length() + 1, stringBuffer.length() + 2 + strSubstring2.length(), strSubstring2, strSubstring3, LinkType.SELF));
                    map.put(uuid, strSubstring2);
                    stringBuffer.append(" " + uuid + " ");
                    i = iEnd;
                    i4 = i;
                }
                z = z2;
            }
            arrayList.addAll(arrayList2);
        } else {
            i = 0;
        }
        String strSubstring4 = String.valueOf(content).substring(i, String.valueOf(content).length());
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        stringBuffer.append(strSubstring4);
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        if (this.isNeedLink) {
            Matcher matcher2 = PatternsCompat.AUTOLINK_WEB_URL.matcher(string);
            i2 = 0;
            int i5 = 0;
            while (matcher2.find()) {
                int iStart2 = matcher2.start();
                int iEnd2 = matcher2.end();
                String strSubstring5 = string.toString().substring(i5, iStart2);
                Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                stringBuffer2.append(strSubstring5);
                if (this.mNeedConvertUrl) {
                    int length = stringBuffer2.length() + 1;
                    int length2 = stringBuffer2.length() + i3;
                    String str = TARGET;
                    arrayList.add(new FormatData.PositionData(length, length2 + str.length(), matcher2.group(), LinkType.LINK_TYPE));
                    stringBuffer2.append(" " + str + " ");
                } else {
                    String strGroup2 = matcher2.group();
                    String uuid2 = UUIDUtils.INSTANCE.getUuid(strGroup2.length());
                    arrayList.add(new FormatData.PositionData(stringBuffer2.length(), stringBuffer2.length() + 2 + uuid2.length(), strGroup2, LinkType.LINK_TYPE));
                    map.put(uuid2, strGroup2);
                    stringBuffer2.append(" " + uuid2 + " ");
                }
                i2 = iEnd2;
                i5 = i2;
                i3 = i3;
            }
        } else {
            i2 = 0;
        }
        int i6 = i3;
        String strSubstring6 = string.toString().substring(i2, string.toString().length());
        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
        stringBuffer2.append(strSubstring6);
        if (this.mNeedMention) {
            Matcher matcher3 = Pattern.compile(regexp_mention, i6).matcher(stringBuffer2.toString());
            ArrayList arrayList3 = new ArrayList();
            while (matcher3.find()) {
                arrayList3.add(new FormatData.PositionData(matcher3.start(), matcher3.end(), matcher3.group(), LinkType.MENTION_TYPE));
            }
            arrayList.addAll(0, arrayList3);
        }
        if (!map.isEmpty()) {
            String string2 = stringBuffer2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            for (Map.Entry entry : map.entrySet()) {
                string2 = new Regex((String) entry.getKey()).replace(string2, (String) entry.getValue());
            }
            stringBuffer2 = new StringBuffer(string2);
        }
        formatData.setFormatedContent(stringBuffer2.toString());
        formatData.setPositionDatas(arrayList);
        return formatData;
    }

    private final String getExpandEndContent() {
        if (TextUtils.isEmpty(this.mEndExpandContent)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), "  %s", Arrays.copyOf(new Object[]{this.contractString}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.getDefault(), "  %s  %s", Arrays.copyOf(new Object[]{this.mEndExpandContent, this.contractString}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final int getFitPosition(String endString, int endPosition, int startPosition, float lineWidth, float endStringWith, float offset) {
        int i = (int) (((lineWidth - (endStringWith + offset)) * (endPosition - startPosition)) / lineWidth);
        if (i <= endString.length()) {
            return endPosition;
        }
        TextPaint textPaint = this.textPaint;
        Intrinsics.checkNotNull(textPaint);
        FormatData formatData = this.mFormatData;
        Intrinsics.checkNotNull(formatData);
        String formatedContent = formatData.getFormatedContent();
        Intrinsics.checkNotNull(formatedContent);
        int i2 = i + startPosition;
        String strSubstring = formatedContent.substring(startPosition, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (textPaint.measureText(strSubstring) <= lineWidth - endStringWith) {
            return i2;
        }
        TextPaint textPaint2 = this.textPaint;
        Intrinsics.checkNotNull(textPaint2);
        return getFitPosition(endString, endPosition, startPosition, lineWidth, endStringWith, offset + textPaint2.measureText(" "));
    }

    private final int getFitSpaceCount(float emptyWidth, float endStringWidth) {
        TextPaint textPaint = this.textPaint;
        Intrinsics.checkNotNull(textPaint);
        int i = 0;
        while ((i * textPaint.measureText(" ")) + endStringWidth < emptyWidth) {
            i++;
        }
        return i - 1;
    }

    private final String getHideEndContent() {
        if (TextUtils.isEmpty(this.mEndExpandContent)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), this.isNeedAlwaysShowRight ? "  %s" : "...  %s", Arrays.copyOf(new Object[]{this.expandString}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.getDefault(), this.isNeedAlwaysShowRight ? "  %s  %s" : "...  %s  %s", Arrays.copyOf(new Object[]{this.mEndExpandContent, this.expandString}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final void init(Context context, AttributeSet attrs, int defStyleAttr) {
        TEXT_CONTRACT = context.getString(R.string.social_contract);
        TEXT_EXPEND = context.getString(R.string.social_expend);
        TEXT_TARGET = context.getString(R.string.social_text_target);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ExpandableTextView, defStyleAttr, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.mLimitLines = typedArrayObtainStyledAttributes.getInt(R.styleable.ExpandableTextView_ep_max_line, 4);
            this.isNeedExpend = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_expand, true);
            this.isNeedContract = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_contract, false);
            this.isNeedAnimation = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_animation, true);
            this.isNeedSelf = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_self, false);
            this.mNeedMention = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_mention, true);
            this.isNeedLink = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_link, true);
            this.isNeedAlwaysShowRight = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_always_showright, false);
            this.mNeedConvertUrl = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExpandableTextView_ep_need_convert_url, true);
            this.contractString = typedArrayObtainStyledAttributes.getString(R.styleable.ExpandableTextView_ep_contract_text);
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.ExpandableTextView_ep_expand_text);
            this.expandString = string;
            if (TextUtils.isEmpty(string)) {
                this.expandString = TEXT_EXPEND;
            }
            if (TextUtils.isEmpty(this.contractString)) {
                this.contractString = TEXT_CONTRACT;
            }
            this.expandTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandableTextView_ep_expand_color, Color.parseColor("#999999"));
            this.endExpandTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandableTextView_ep_expand_color, Color.parseColor("#999999"));
            this.contractTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandableTextView_ep_contract_color, Color.parseColor("#999999"));
            this.expandableLinkTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandableTextView_ep_link_color, Color.parseColor("#FF6200"));
            this.selfTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandableTextView_ep_self_color, Color.parseColor("#494B67"));
            this.mMentionTextColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ExpandableTextView_ep_mention_color, Color.parseColor("#FF6200"));
            this.linkDrawable = getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ExpandableTextView_ep_link_res, R.drawable.ic_cta_get_fp));
            this.currentLines = this.mLimitLines;
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.linkDrawable = context.getResources().getDrawable(R.drawable.ic_cta_get_fp);
        }
        this.mContext = context;
        TextPaint paint = getPaint();
        this.textPaint = paint;
        if (paint != null) {
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        Drawable drawable = this.linkDrawable;
        if (drawable != null) {
            drawable.setBounds(0, 0, 30, 30);
        }
    }

    private final SpannableStringBuilder setRealContent(CharSequence content) {
        this.mFormatData = formatData(content);
        FormatData formatData = this.mFormatData;
        String formatedContent = formatData != null ? formatData.getFormatedContent() : null;
        Intrinsics.checkNotNull(formatedContent);
        TextPaint textPaint = this.textPaint;
        Intrinsics.checkNotNull(textPaint);
        DynamicLayout dynamicLayout = new DynamicLayout(formatedContent, textPaint, this.mWidth, Layout.Alignment.ALIGN_NORMAL, 1.2f, 0.0f, true);
        this.mDynamicLayout = dynamicLayout;
        Intrinsics.checkNotNull(dynamicLayout);
        this.expandableLineCount = dynamicLayout.getLineCount();
        OnGetLineCountListener onGetLineCountListener = this.onGetLineCountListener;
        if (onGetLineCountListener != null) {
            Intrinsics.checkNotNull(onGetLineCountListener);
            int i = this.expandableLineCount;
            onGetLineCountListener.onGetLineCount(i, i > this.mLimitLines);
        }
        return (!this.isNeedExpend || this.expandableLineCount <= this.mLimitLines) ? dealLink(this.mFormatData, false) : dealLink(this.mFormatData, true);
    }

    public final void bind(ExpandableStatusFix model) {
        this.mModel = model;
    }

    public final String getContractString() {
        return this.contractString;
    }

    public final int getContractTextColor() {
        return this.contractTextColor;
    }

    public final boolean getDontConsumeNonUrlClicks() {
        return this.dontConsumeNonUrlClicks;
    }

    public final int getEndExpandTextColor() {
        return this.endExpandTextColor;
    }

    public final OnExpandOrContractClickListener getExpandOrContractClickListener() {
        return this.expandOrContractClickListener;
    }

    public final String getExpandString() {
        return this.expandString;
    }

    public final int getExpandTextColor() {
        return this.expandTextColor;
    }

    public final int getExpandableLineCount() {
        return this.expandableLineCount;
    }

    public final int getExpandableLinkTextColor() {
        return this.expandableLinkTextColor;
    }

    public final OnLinkClickListener getLinkClickListener() {
        return this.linkClickListener;
    }

    public final Drawable getLinkDrawable() {
        return this.linkDrawable;
    }

    public final boolean getLinkHit() {
        return this.linkHit;
    }

    public final OnGetLineCountListener getOnGetLineCountListener() {
        return this.onGetLineCountListener;
    }

    public final String getSelfString() {
        return this.selfString;
    }

    public final int getSelfTextColor() {
        return this.selfTextColor;
    }

    /* JADX INFO: renamed from: isNeedAlwaysShowRight, reason: from getter */
    public final boolean getIsNeedAlwaysShowRight() {
        return this.isNeedAlwaysShowRight;
    }

    /* JADX INFO: renamed from: isNeedAnimation, reason: from getter */
    public final boolean getIsNeedAnimation() {
        return this.isNeedAnimation;
    }

    /* JADX INFO: renamed from: isNeedContract, reason: from getter */
    public final boolean getIsNeedContract() {
        return this.isNeedContract;
    }

    /* JADX INFO: renamed from: isNeedExpend, reason: from getter */
    public final boolean getIsNeedExpend() {
        return this.isNeedExpend;
    }

    /* JADX INFO: renamed from: isNeedLink, reason: from getter */
    public final boolean getIsNeedLink() {
        return this.isNeedLink;
    }

    /* JADX INFO: renamed from: isNeedSelf, reason: from getter */
    public final boolean getIsNeedSelf() {
        return this.isNeedSelf;
    }

    /* JADX INFO: renamed from: ismNeedMention, reason: from getter */
    public final boolean getMNeedMention() {
        return this.mNeedMention;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        this.linkHit = false;
        boolean zOnTouchEvent = super.onTouchEvent(event);
        if (this.dontConsumeNonUrlClicks) {
            return this.linkHit;
        }
        if (action == 1) {
            setTextIsSelectable(false);
        }
        return zOnTouchEvent;
    }

    public final void setContent(String content) {
        this.mContent = content;
        if (this.isAttached) {
            doSetContent();
        }
    }

    public final void setContractString(String str) {
        this.contractString = str;
    }

    public final void setContractTextColor(int i) {
        this.contractTextColor = i;
    }

    public final void setCurrStatus(StatusType type) {
        action(type);
    }

    public final void setDontConsumeNonUrlClicks(boolean z) {
        this.dontConsumeNonUrlClicks = z;
    }

    public final void setEndExpandTextColor(int i) {
        this.endExpandTextColor = i;
    }

    public final void setEndExpendContent(String endExpendContent) {
        this.mEndExpandContent = endExpendContent;
    }

    public final void setExpandOrContractClickListener(OnExpandOrContractClickListener onExpandOrContractClickListener) {
        this.expandOrContractClickListener = onExpandOrContractClickListener;
    }

    public final void setExpandOrContractClickListener(OnExpandOrContractClickListener expandOrContractClickListener, boolean needRealExpandOrContract) {
        this.expandOrContractClickListener = expandOrContractClickListener;
        this.needRealExpandOrContract = needRealExpandOrContract;
    }

    public final void setExpandString(String str) {
        this.expandString = str;
    }

    public final void setExpandTextColor(int i) {
        this.expandTextColor = i;
    }

    public final void setExpandableLineCount(int i) {
        this.expandableLineCount = i;
    }

    public final void setExpandableLinkTextColor(int i) {
        this.expandableLinkTextColor = i;
    }

    public final void setLinkClickListener(OnLinkClickListener onLinkClickListener) {
        this.linkClickListener = onLinkClickListener;
    }

    public final void setLinkDrawable(Drawable drawable) {
        this.linkDrawable = drawable;
    }

    public final void setLinkHit(boolean z) {
        this.linkHit = z;
    }

    public final void setNeedAlwaysShowRight(boolean z) {
        this.isNeedAlwaysShowRight = z;
    }

    public final void setNeedAnimation(boolean z) {
        this.isNeedAnimation = z;
    }

    public final void setNeedContract(boolean z) {
        this.isNeedContract = z;
    }

    public final void setNeedExpend(boolean z) {
        this.isNeedExpend = z;
    }

    public final void setNeedLink(boolean z) {
        this.isNeedLink = z;
    }

    public final void setNeedMention(boolean mNeedMention) {
        this.mNeedMention = mNeedMention;
    }

    public final void setNeedSelf(boolean z) {
        this.isNeedSelf = z;
    }

    public final void setOnGetLineCountListener(OnGetLineCountListener onGetLineCountListener) {
        this.onGetLineCountListener = onGetLineCountListener;
    }

    public final void setSelfContent(String self) {
        this.selfString = self;
    }

    public final void setSelfString(String str) {
        this.selfString = str;
    }

    public final void setSelfTextColor(int i) {
        this.selfTextColor = i;
    }
}
