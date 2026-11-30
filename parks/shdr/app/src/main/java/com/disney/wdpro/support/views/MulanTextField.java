package com.disney.wdpro.support.views;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.google.android.material.textview.MaterialTextView;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ!\u0010\u0016\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0019J!\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010\"\u001a\u00020\n2&\b\u0004\u0010!\u001a \u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001fH\u0086\bø\u0001\u0000¢\u0006\u0004\b\"\u0010#J;\u0010$\u001a\u00020\n2&\b\u0004\u0010!\u001a \u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001fH\u0086\bø\u0001\u0000¢\u0006\u0004\b$\u0010#J)\u0010'\u001a\u00020\n2\u0014\b\u0004\u0010!\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\n0%H\u0086\bø\u0001\u0000¢\u0006\u0004\b'\u0010(Jy\u0010-\u001a\u00020,2&\b\u0006\u0010)\u001a \u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001f2&\b\u0006\u0010*\u001a \u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001f2\u0014\b\u0006\u0010+\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\n0%H\u0086\bø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0015\u0010-\u001a\u00020\n2\u0006\u0010/\u001a\u00020,¢\u0006\u0004\b-\u00100J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u001b\u00107\u001a\u00020\n2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n05¢\u0006\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010>R\u0014\u0010K\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010IR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010O\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010S\u001a\u0010\u0012\f\u0012\n R*\u0004\u0018\u00010\u00120\u00120Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010PR\u0014\u0010V\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010PR\u0014\u0010W\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010PR\u0014\u0010X\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010PR\u0014\u0010Y\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010PR\u0014\u0010Z\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010PR.\u0010]\u001a\u0004\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010[8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR*\u0010c\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010\u0019\"\u0004\bf\u0010gR.\u0010h\u001a\u0004\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010[8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010^\u001a\u0004\bi\u0010`\"\u0004\bj\u0010bR\u001c\u0010l\u001a\n R*\u0004\u0018\u00010k0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001c\u0010n\u001a\n R*\u0004\u0018\u00010k0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010mR$\u0010o\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00068\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bo\u0010P\"\u0004\bp\u0010qR$\u0010r\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00068\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\br\u0010P\"\u0004\bs\u0010qR\u0011\u0010w\u001a\u00020t8F¢\u0006\u0006\u001a\u0004\bu\u0010vR$\u0010z\u001a\u00020[2\u0006\u0010\\\u001a\u00020[8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010`\"\u0004\by\u0010bR(\u0010}\u001a\u0004\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010[8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010`\"\u0004\b|\u0010bR)\u0010\u0080\u0001\u001a\u0004\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010[8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b~\u0010`\"\u0004\b\u007f\u0010bR'\u0010\u0081\u0001\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020\u000f8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010\u0019\"\u0005\b\u0082\u0001\u0010g\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/wdpro/support/views/MulanTextField;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initListener", "()V", "initFocusedStateObserver", "updateState", "", "isFocused", "isEmpty", "Lcom/disney/wdpro/support/views/FocusedState;", "generateFocusState", "(ZZ)Lcom/disney/wdpro/support/views/FocusedState;", "initBackground", "initText", "(Landroid/util/AttributeSet;I)V", "animateError", "()Z", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "requestFocus", "(ILandroid/graphics/Rect;)Z", "Lkotlin/Function4;", "", UIProperty.action, "doBeforeTextChanged", "(Lkotlin/jvm/functions/Function4;)V", "doOnTextChanged", "Lkotlin/Function1;", "Landroid/text/Editable;", "doAfterTextChanged", "(Lkotlin/jvm/functions/Function1;)V", "beforeTextChanged", "onTextChanged", "afterTextChanged", "Landroid/text/TextWatcher;", "addTextChangedListener", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;)Landroid/text/TextWatcher;", "watcher", "(Landroid/text/TextWatcher;)V", "Landroid/view/View$OnFocusChangeListener;", "listener", "setOnFocusChangeListener", "(Landroid/view/View$OnFocusChangeListener;)V", "Lkotlin/Function0;", "onClick", "setOnTailingClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "motionLayout", "Landroidx/constraintlayout/motion/widget/MotionLayout;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "textFieldLLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Lcom/disney/wdpro/support/views/MulanAnimatedLabelEditText;", "animatedLabelEditText", "Lcom/disney/wdpro/support/views/MulanAnimatedLabelEditText;", "Landroidx/appcompat/widget/AppCompatImageView;", "clearIv", "Landroidx/appcompat/widget/AppCompatImageView;", "editTextPaddingFLayout", "Landroid/widget/FrameLayout;", "Lcom/google/android/material/textview/MaterialTextView;", "tailingTv", "Lcom/google/android/material/textview/MaterialTextView;", "tailingLLayout", "errorTv", "Landroid/graphics/drawable/GradientDrawable;", "backgroundDrawable", "Landroid/graphics/drawable/GradientDrawable;", UIProperty.borderWidth, "I", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "focusedState", "Landroidx/lifecycle/MutableLiveData;", "mulanGrayTow", "mulanRed", "mulanGrayFive", "mulanGrayForty", "mulanActiveBlue", "mulanGrayEight", "", UIProperty.action_value, "tailingText", "Ljava/lang/String;", "getTailingText", "()Ljava/lang/String;", "setTailingText", "(Ljava/lang/String;)V", "disableTailingText", "Z", "getDisableTailingText", "setDisableTailingText", "(Z)V", "errorText", "getErrorText", "setErrorText", "Landroid/animation/ObjectAnimator;", "borderColorAnimator", "Landroid/animation/ObjectAnimator;", "backgroundColorAnimator", UIProperty.borderColor, "setBorderColor", "(I)V", "bgColor", "setBgColor", "Landroidx/appcompat/widget/AppCompatEditText;", "getInnerEditText", "()Landroidx/appcompat/widget/AppCompatEditText;", "innerEditText", "getText", "setText", "text", "getLabelText", "setLabelText", "labelText", "getHintText", "setHintText", "hintText", Constant.API_PARAMS_KEY_ENABLE, "setEnable", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MulanTextField extends FrameLayout {
    private final MulanAnimatedLabelEditText animatedLabelEditText;
    private final ObjectAnimator backgroundColorAnimator;
    private final GradientDrawable backgroundDrawable;
    private int bgColor;
    private int borderColor;
    private final ObjectAnimator borderColorAnimator;
    private final int borderWidth;
    private final AppCompatImageView clearIv;
    private boolean disableTailingText;
    private final FrameLayout editTextPaddingFLayout;
    private String errorText;
    private final MaterialTextView errorTv;
    private final MutableLiveData focusedState;
    private final MotionLayout motionLayout;
    private final int mulanActiveBlue;
    private final int mulanGrayEight;
    private final int mulanGrayFive;
    private final int mulanGrayForty;
    private final int mulanGrayTow;
    private final int mulanRed;
    private final LinearLayoutCompat tailingLLayout;
    private String tailingText;
    private final MaterialTextView tailingTv;
    private final LinearLayoutCompat textFieldLLayout;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FocusedState.values().length];
            try {
                iArr[FocusedState.FocusedEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusedState.FocusedNotEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusedState.NotFocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MulanTextField(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MulanTextField(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MulanTextField(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.borderWidth = (int) ViewExtensionKt.getToPx(1);
        this.focusedState = new MutableLiveData(FocusedState.NotFocusedEmpty);
        int color = context.getColor(R.color.shdr_mulan_gray_two);
        this.mulanGrayTow = color;
        this.mulanRed = context.getColor(R.color.shdr_mulan_red);
        this.mulanGrayFive = context.getColor(R.color.shdr_mulan_gray_five);
        this.mulanGrayForty = context.getColor(R.color.shdr_mulan_gray_forty);
        this.mulanActiveBlue = context.getColor(R.color.shdr_mulan_activate_blue);
        this.mulanGrayEight = context.getColor(R.color.shdr_mulan_gray_eight);
        ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(this, UIProperty.borderColor, 0);
        objectAnimatorOfArgb.setInterpolator(new FastOutSlowInInterpolator());
        objectAnimatorOfArgb.setDuration(200L);
        this.borderColorAnimator = objectAnimatorOfArgb;
        ObjectAnimator objectAnimatorOfArgb2 = ObjectAnimator.ofArgb(this, "bgColor", 0);
        objectAnimatorOfArgb2.setInterpolator(new FastOutSlowInInterpolator());
        objectAnimatorOfArgb2.setDuration(200L);
        this.backgroundColorAnimator = objectAnimatorOfArgb2;
        this.borderColor = color;
        this.bgColor = color;
        View viewInflate = View.inflate(context, R.layout.mulan_textfield_layout, this);
        this.motionLayout = (MotionLayout) viewInflate.findViewById(R.id.motionLayout);
        this.textFieldLLayout = (LinearLayoutCompat) viewInflate.findViewById(R.id.textFieldLLayout);
        this.clearIv = (AppCompatImageView) viewInflate.findViewById(R.id.clearIv);
        this.editTextPaddingFLayout = (FrameLayout) viewInflate.findViewById(R.id.editTextPaddingFLayout);
        this.animatedLabelEditText = (MulanAnimatedLabelEditText) viewInflate.findViewById(R.id.animatedLabelEditText);
        this.tailingLLayout = (LinearLayoutCompat) viewInflate.findViewById(R.id.tailingLLayout);
        this.tailingTv = (MaterialTextView) viewInflate.findViewById(R.id.tailingTv);
        this.errorTv = (MaterialTextView) viewInflate.findViewById(R.id.errorTv);
        Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.mulan_text_feild_bg);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        this.backgroundDrawable = (GradientDrawable) drawable;
        initText(attributeSet, i);
        initBackground();
        initListener();
        initFocusedStateObserver();
    }

    public /* synthetic */ MulanTextField(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public static /* synthetic */ TextWatcher addTextChangedListener$default(MulanTextField mulanTextField, Function4 beforeTextChanged, Function4 onTextChanged, Function1 afterTextChanged, int i, Object obj) {
        if ((i & 1) != 0) {
            beforeTextChanged = new Function4() { // from class: com.disney.wdpro.support.views.MulanTextField.addTextChangedListener.1
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke((CharSequence) obj2, ((Number) obj3).intValue(), ((Number) obj4).intValue(), ((Number) obj5).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(CharSequence charSequence, int i2, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
                }
            };
        }
        if ((i & 2) != 0) {
            onTextChanged = new Function4() { // from class: com.disney.wdpro.support.views.MulanTextField.addTextChangedListener.2
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                    invoke((CharSequence) obj2, ((Number) obj3).intValue(), ((Number) obj4).intValue(), ((Number) obj5).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(CharSequence charSequence, int i2, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
                }
            };
        }
        if ((i & 4) != 0) {
            afterTextChanged = new Function1() { // from class: com.disney.wdpro.support.views.MulanTextField.addTextChangedListener.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Editable) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(Editable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }
            };
        }
        Intrinsics.checkNotNullParameter(beforeTextChanged, "beforeTextChanged");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        Intrinsics.checkNotNullParameter(afterTextChanged, "afterTextChanged");
        MulanTextField$addTextChangedListener$textWatcher$1 mulanTextField$addTextChangedListener$textWatcher$1 = new MulanTextField$addTextChangedListener$textWatcher$1(afterTextChanged, beforeTextChanged, onTextChanged);
        mulanTextField.addTextChangedListener(mulanTextField$addTextChangedListener$textWatcher$1);
        return mulanTextField$addTextChangedListener$textWatcher$1;
    }

    private final void animateError() {
        String str = this.errorText;
        if (str == null || str.length() == 0) {
            this.errorTv.setText("");
            this.motionLayout.transitionToStart();
        } else {
            this.errorTv.setText(this.errorText);
            this.motionLayout.transitionToEnd();
        }
        updateState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FocusedState generateFocusState(boolean isFocused, boolean isEmpty) {
        if (isFocused && isEmpty) {
            return FocusedState.FocusedEmpty;
        }
        if (!isFocused || isEmpty) {
            return (isFocused || !isEmpty) ? FocusedState.NotFocusedNotEmpty : FocusedState.NotFocusedEmpty;
        }
        return FocusedState.FocusedNotEmpty;
    }

    private final void initBackground() {
        this.textFieldLLayout.setBackground(this.backgroundDrawable);
    }

    private final void initFocusedStateObserver() {
        this.focusedState.setValue(generateFocusState(isFocused(), getText().length() == 0));
        MutableLiveData mutableLiveData = this.focusedState;
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.support.views.MulanTextField$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MulanTextField.initFocusedStateObserver$lambda$5(this.f$0, (FocusedState) obj);
            }
        };
        mutableLiveData.observeForever(new Observer() { // from class: com.disney.wdpro.support.views.MulanTextField$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initFocusedStateObserver$lambda$5(MulanTextField mulanTextField, FocusedState focusedState) {
        mulanTextField.updateState();
        return Unit.INSTANCE;
    }

    private final void initListener() {
        setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.views.MulanTextField$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                MulanTextField.initListener$lambda$3(view, z);
            }
        });
        addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.support.views.MulanTextField$initListener$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(text, "text");
                MutableLiveData mutableLiveData = this.this$0.focusedState;
                MulanTextField mulanTextField = this.this$0;
                mutableLiveData.setValue(mulanTextField.generateFocusState(mulanTextField.isFocused(), text.length() == 0));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$3(View view, boolean z) {
    }

    @SuppressLint({"ResourceType"})
    private final void initText(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, R.styleable.MulanTextField, defStyleAttr, -1);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setLabelText(typedArrayObtainStyledAttributes.getString(R.styleable.MulanTextField_label));
        setTailingText(typedArrayObtainStyledAttributes.getString(R.styleable.MulanTextField_tailing));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attrs, new int[]{android.R.attr.text, android.R.attr.enabled, android.R.attr.hint});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes2.getString(0);
        if (string == null) {
            string = "";
        }
        setText(string);
        setEnable(typedArrayObtainStyledAttributes2.getBoolean(1, true));
        setHintText(typedArrayObtainStyledAttributes2.getString(2));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private final void setBgColor(int i) {
        this.bgColor = i;
        this.backgroundDrawable.setColor(i);
    }

    private final void setBorderColor(int i) {
        this.borderColor = i;
        this.backgroundDrawable.setStroke(this.borderWidth, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnFocusChangeListener$lambda$10(MulanTextField mulanTextField, View.OnFocusChangeListener onFocusChangeListener, View view, boolean z) {
        mulanTextField.focusedState.setValue(mulanTextField.generateFocusState(z, mulanTextField.getText().length() == 0));
        onFocusChangeListener.onFocusChange(view, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setOnTailingClickListener$lambda$11(Function0 function0) {
        function0.mo3339invoke();
        return Unit.INSTANCE;
    }

    private final void updateState() {
        int i;
        FocusedState focusedState = (FocusedState) this.focusedState.getValue();
        String str = this.errorText;
        boolean z = str == null || str.length() == 0;
        if (!z) {
            i = this.mulanRed;
        } else if (isEnable()) {
            i = (focusedState == FocusedState.FocusedEmpty || focusedState == FocusedState.FocusedNotEmpty) ? this.mulanActiveBlue : this.mulanGrayEight;
        } else {
            i = this.mulanGrayFive;
        }
        this.borderColorAnimator.setIntValues(this.borderColor, i);
        this.borderColorAnimator.start();
        this.backgroundColorAnimator.setIntValues(this.bgColor, isEnable() ? this.mulanGrayTow : this.mulanGrayFive);
        this.backgroundColorAnimator.start();
        int i2 = focusedState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[focusedState.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            this.animatedLabelEditText.animateLabelToTop();
        } else {
            this.animatedLabelEditText.animateLabelToCenter();
        }
        if ((focusedState != null ? WhenMappings.$EnumSwitchMapping$0[focusedState.ordinal()] : -1) == 2) {
            this.clearIv.setVisibility(0);
            this.clearIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.views.MulanTextField$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MulanTextField.updateState$lambda$7(this.f$0, view);
                }
            });
        } else {
            this.clearIv.setVisibility(4);
            this.clearIv.setClickable(false);
        }
        if (this.disableTailingText || focusedState == FocusedState.FocusedEmpty || focusedState == FocusedState.NotFocusedEmpty || !z || !isEnable()) {
            this.tailingTv.setTextColor(this.mulanGrayForty);
            this.tailingTv.setClickable(false);
        } else {
            this.tailingTv.setTextColor(this.mulanActiveBlue);
            this.tailingTv.setClickable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void updateState$lambda$7(MulanTextField mulanTextField, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        mulanTextField.animatedLabelEditText.setText("");
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public final TextWatcher addTextChangedListener(Function4 beforeTextChanged, Function4 onTextChanged, Function1 afterTextChanged) {
        Intrinsics.checkNotNullParameter(beforeTextChanged, "beforeTextChanged");
        Intrinsics.checkNotNullParameter(onTextChanged, "onTextChanged");
        Intrinsics.checkNotNullParameter(afterTextChanged, "afterTextChanged");
        MulanTextField$addTextChangedListener$textWatcher$1 mulanTextField$addTextChangedListener$textWatcher$1 = new MulanTextField$addTextChangedListener$textWatcher$1(afterTextChanged, beforeTextChanged, onTextChanged);
        addTextChangedListener(mulanTextField$addTextChangedListener$textWatcher$1);
        return mulanTextField$addTextChangedListener$textWatcher$1;
    }

    public final void addTextChangedListener(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        getInnerEditText().addTextChangedListener(watcher);
    }

    public final void doAfterTextChanged(final Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.support.views.MulanTextField$doAfterTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                action.invoke(s);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(text, "text");
            }
        });
    }

    public final void doBeforeTextChanged(final Function4 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.support.views.MulanTextField$doBeforeTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(text, "text");
                action.invoke(text, Integer.valueOf(start), Integer.valueOf(count), Integer.valueOf(after));
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(text, "text");
            }
        });
    }

    public final void doOnTextChanged(final Function4 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        addTextChangedListener(new TextWatcher() { // from class: com.disney.wdpro.support.views.MulanTextField$doOnTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(text, "text");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(text, "text");
                action.invoke(text, Integer.valueOf(start), Integer.valueOf(before), Integer.valueOf(count));
            }
        });
    }

    public final boolean getDisableTailingText() {
        return this.disableTailingText;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public final String getHintText() {
        return this.animatedLabelEditText.getHintText();
    }

    public final AppCompatEditText getInnerEditText() {
        return this.animatedLabelEditText.getInnerEditText();
    }

    public final String getLabelText() {
        return this.animatedLabelEditText.getLabelText();
    }

    public final String getTailingText() {
        return this.tailingText;
    }

    public final String getText() {
        return this.animatedLabelEditText.getText();
    }

    public final boolean isEnable() {
        return this.animatedLabelEditText.getIsEnable();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.animatedLabelEditText.isFocused();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int direction, Rect previouslyFocusedRect) {
        return this.animatedLabelEditText.requestFocus(direction, previouslyFocusedRect);
    }

    public final void setDisableTailingText(boolean z) {
        this.disableTailingText = z;
        updateState();
    }

    public final void setEnable(boolean z) {
        this.animatedLabelEditText.setEnable(z);
        updateState();
    }

    public final void setErrorText(String str) {
        this.errorText = str;
        if (str == null || str.length() == 0) {
            animateError();
        } else {
            animateError();
        }
    }

    public final void setHintText(String str) {
        MulanAnimatedLabelEditText mulanAnimatedLabelEditText = this.animatedLabelEditText;
        if (str == null) {
            str = "";
        }
        mulanAnimatedLabelEditText.setHintText(str);
    }

    public final void setLabelText(String str) {
        this.animatedLabelEditText.setLabelText(str == null ? "" : str);
        if (str == null || str.length() == 0) {
            this.editTextPaddingFLayout.setPadding(0, (int) ViewExtensionKt.getToPx(14), 0, (int) ViewExtensionKt.getToPx(16));
            this.animatedLabelEditText.setEnableLabel(false);
        } else {
            this.editTextPaddingFLayout.setPadding(0, (int) ViewExtensionKt.getToPx(6), 0, (int) ViewExtensionKt.getToPx(8));
            this.animatedLabelEditText.setEnableLabel(true);
        }
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(final View.OnFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.setOnFocusChangeListener(listener);
        this.animatedLabelEditText.getInnerEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.support.views.MulanTextField$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                MulanTextField.setOnFocusChangeListener$lambda$10(this.f$0, listener, view, z);
            }
        });
    }

    public final void setOnTailingClickListener(final Function0 onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        ViewExtensionKt.setDebouncedOnClickListener$default(this.tailingTv, 0L, new Function0() { // from class: com.disney.wdpro.support.views.MulanTextField$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MulanTextField.setOnTailingClickListener$lambda$11(onClick);
            }
        }, 1, null);
    }

    public final void setTailingText(String str) {
        if (str == null || str.length() == 0) {
            this.tailingLLayout.setVisibility(8);
        } else {
            this.tailingLLayout.setVisibility(0);
        }
        this.tailingTv.setText(str);
        this.tailingText = str;
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.animatedLabelEditText.setText(value);
    }
}
