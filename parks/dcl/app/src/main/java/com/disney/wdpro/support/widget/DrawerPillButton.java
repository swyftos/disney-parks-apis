package com.disney.wdpro.support.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.Pair;
import apptentive.com.android.util.StringUtilsKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$integer;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$styleable;
import com.disney.wdpro.support.util.ColorUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DrawerPillButton.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJG\u0010\u0014\u001a\u00020\u00132\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0018\u001a\u00020\u00172\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!JÅ\u0001\u0010+\u001a\u00020\u001a2\"\u0010#\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\"\u0010$\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\"\u0010%\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\"\u0010&\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f\u0012\u0004\u0012\u00020\u00060\"2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u001a2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\u001a2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u001a2\u0006\u0010?\u001a\u0002012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u001a2\u0006\u0010B\u001a\u000201¢\u0006\u0004\bC\u00104R\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010LR\u0016\u0010N\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010LR&\u0010O\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR&\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR&\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR&\u0010S\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010PR\u0016\u0010T\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010X\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010UR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010UR\u0016\u0010Z\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010[R\u0016\u0010]\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010^\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010[R\u0016\u0010_\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010UR\u0016\u0010`\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0014\u0010e\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lcom/disney/wdpro/support/widget/DrawerPillButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "background", "defaultColor", "angle", "", "buttonCornerRadius", "strokeColor", "Landroid/graphics/drawable/GradientDrawable;", "createGradient", "(Ljava/util/ArrayList;Ljava/lang/String;IFI)Landroid/graphics/drawable/GradientDrawable;", "normalColorsList", "", "getColorsList", "(Ljava/util/ArrayList;Ljava/lang/String;)[I", "", "toggle", "()V", "Lcom/disney/wdpro/support/widget/IconPosition;", "iconPosition", "Landroid/widget/TextView;", "getIconByPosition", "(Lcom/disney/wdpro/support/widget/IconPosition;)Landroid/widget/TextView;", "Landroidx/core/util/Pair;", "normalBackground", "pressedBackground", "selectedBackground", "disabledBackground", "normalStrokeColor", "pressedStrokeColor", "selectedStrokeColor", "disabledStrokeColor", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "(Landroidx/core/util/Pair;Landroidx/core/util/Pair;Landroidx/core/util/Pair;Landroidx/core/util/Pair;FIIII)V", "Landroid/view/View$OnClickListener;", "clickListener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "selected", "setSelected", "(Z)V", "Lcom/disney/wdpro/support/widget/OnCheckedChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCheckedChangeListener", "(Lcom/disney/wdpro/support/widget/OnCheckedChangeListener;)V", "text", "setText", "(Ljava/lang/String;)V", "", "getText", "()Ljava/lang/CharSequence;", "show", "showIcon", "(ZLcom/disney/wdpro/support/widget/IconPosition;)V", "enable", "enableCheckableMode", "checkedModeEnabled", "Z", "onCheckedChangeListener", "Lcom/disney/wdpro/support/widget/OnCheckedChangeListener;", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "externalClickListener", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "pbIconLeft", "Landroid/widget/TextView;", "pbIconRight", "pbText", "normalStateColors", "Ljava/util/ArrayList;", "pressedStateColors", "disabledStateColors", "selectedStateColors", "defaultGradientAngle", "I", "bgNormalGradientAngle", "bgPressedGradientAngle", "bgSelectedGradientAngle", "bgDisabledGradientAngle", "defaultNormalBackground", "Ljava/lang/String;", "defaultPressedBackground", "defaultSelectedBackground", "defaultDisabledBackground", "defaultStrokeWidth", "defaultRadius", CoreConstants.Wrapper.Type.FLUTTER, "cornerRadius", "getDebouncedOnClickListener", "()Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "debouncedOnClickListener", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawerPillButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawerPillButton.kt\ncom/disney/wdpro/support/widget/DrawerPillButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,393:1\n1549#2:394\n1620#2,3:395\n*S KotlinDebug\n*F\n+ 1 DrawerPillButton.kt\ncom/disney/wdpro/support/widget/DrawerPillButton\n*L\n197#1:394\n197#1:395,3\n*E\n"})
public final class DrawerPillButton extends FrameLayout {
    private int bgDisabledGradientAngle;
    private int bgNormalGradientAngle;
    private int bgPressedGradientAngle;
    private int bgSelectedGradientAngle;
    private boolean checkedModeEnabled;
    private float cornerRadius;
    private String defaultDisabledBackground;
    private int defaultGradientAngle;
    private String defaultNormalBackground;
    private String defaultPressedBackground;
    private float defaultRadius;
    private String defaultSelectedBackground;
    private int defaultStrokeWidth;
    private ArrayList<String> disabledStateColors;
    private DebouncedOnClickListener externalClickListener;
    private ArrayList<String> normalStateColors;
    private OnCheckedChangeListener onCheckedChangeListener;
    private TextView pbIconLeft;
    private TextView pbIconRight;
    private TextView pbText;
    private ArrayList<String> pressedStateColors;
    private ArrayList<String> selectedStateColors;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DrawerPillButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DrawerPillButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DrawerPillButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int integer = getResources().getInteger(R$integer.drawer_pill_button_default_gradient_angle);
        this.defaultGradientAngle = integer;
        this.bgNormalGradientAngle = integer;
        this.bgPressedGradientAngle = integer;
        this.bgSelectedGradientAngle = integer;
        this.bgDisabledGradientAngle = integer;
        ColorUtil colorUtil = ColorUtil.INSTANCE;
        this.defaultNormalBackground = colorUtil.getARGBColorString(context, R$color.transparent);
        this.defaultPressedBackground = colorUtil.getARGBColorString(context, R$color.hyperion_blue_actionable);
        this.defaultSelectedBackground = colorUtil.getARGBColorString(context, R$color.hyperion_blue_focus);
        this.defaultDisabledBackground = colorUtil.getARGBColorString(context, R$color.hyperion_blue_disabled);
        this.defaultStrokeWidth = getResources().getDimensionPixelSize(R$dimen.drawer_pill_button_stroke_width);
        float dimension = getResources().getDimension(R$dimen.drawer_pill_button_default_radius);
        this.defaultRadius = dimension;
        this.cornerRadius = dimension;
        LayoutInflater.from(context).inflate(R$layout.drawer_pill_button, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.pb_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.pb_text)");
        this.pbText = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.pb_icon_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.pb_icon_left)");
        this.pbIconLeft = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.pb_icon_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.pb_icon_right)");
        this.pbIconRight = (TextView) viewFindViewById3;
        setClickable(true);
        setFocusable(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PillButton, 0, 0);
        try {
            this.checkedModeEnabled = typedArrayObtainStyledAttributes.getBoolean(R$styleable.PillButton_pbCheckableMode, false);
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBackgroundColorNormal);
            string = string == null ? this.defaultNormalBackground : string;
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.styleable.Pi…: defaultNormalBackground");
            this.normalStateColors = new ArrayList<>(StringsKt.split$default((CharSequence) string, new String[]{AnalyticsConstants.ANALYTICS_DELIMITER}, false, 0, 6, (Object) null));
            int integer2 = typedArrayObtainStyledAttributes.getInteger(R$styleable.PillButton_pbBackgroundNormalGradientAngle, this.defaultGradientAngle);
            this.bgNormalGradientAngle = integer2;
            Pair<ArrayList<String>, Integer> pair = new Pair<>(this.normalStateColors, Integer.valueOf(integer2));
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBackgroundColorPressed);
            String str = string2 == null ? this.defaultPressedBackground : string2;
            Intrinsics.checkNotNullExpressionValue(str, "getString(R.styleable.Pi… defaultPressedBackground");
            this.pressedStateColors = new ArrayList<>(StringsKt.split$default((CharSequence) str, new String[]{AnalyticsConstants.ANALYTICS_DELIMITER}, false, 0, 6, (Object) null));
            int integer3 = typedArrayObtainStyledAttributes.getInteger(R$styleable.PillButton_pbBackgroundPressedGradientAngle, this.defaultGradientAngle);
            this.bgPressedGradientAngle = integer3;
            Pair<ArrayList<String>, Integer> pair2 = new Pair<>(this.pressedStateColors, Integer.valueOf(integer3));
            String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBackgroundColorSelected);
            String str2 = string3 == null ? this.defaultSelectedBackground : string3;
            Intrinsics.checkNotNullExpressionValue(str2, "getString(R.styleable.Pi…defaultSelectedBackground");
            this.selectedStateColors = new ArrayList<>(StringsKt.split$default((CharSequence) str2, new String[]{AnalyticsConstants.ANALYTICS_DELIMITER}, false, 0, 6, (Object) null));
            int integer4 = typedArrayObtainStyledAttributes.getInteger(R$styleable.PillButton_pbBackgroundSelectedGradientAngle, this.defaultGradientAngle);
            this.bgSelectedGradientAngle = integer4;
            Pair<ArrayList<String>, Integer> pair3 = new Pair<>(this.selectedStateColors, Integer.valueOf(integer4));
            String string4 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBackgroundColorDisabled);
            String str3 = string4 == null ? this.defaultDisabledBackground : string4;
            Intrinsics.checkNotNullExpressionValue(str3, "getString(R.styleable.Pi…defaultDisabledBackground");
            this.disabledStateColors = new ArrayList<>(StringsKt.split$default((CharSequence) str3, new String[]{AnalyticsConstants.ANALYTICS_DELIMITER}, false, 0, 6, (Object) null));
            int integer5 = typedArrayObtainStyledAttributes.getInteger(R$styleable.PillButton_pbBackgroundDisabledGradientAngle, this.defaultGradientAngle);
            this.bgDisabledGradientAngle = integer5;
            Pair<ArrayList<String>, Integer> pair4 = new Pair<>(this.disabledStateColors, Integer.valueOf(integer5));
            this.cornerRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.PillButton_pbCornerRadius, this.defaultRadius);
            String aRGBColorString = colorUtil.getARGBColorString(context, R$color.drawer_pill_button_border_stroke_color);
            String string5 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBorderColor);
            if (string5 != null) {
                aRGBColorString = string5;
            }
            Intrinsics.checkNotNullExpressionValue(aRGBColorString, "getString(R.styleable.Pi…or) ?: defaultBorderColor");
            String string6 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBorderColorNormal);
            if (string6 != null) {
                aRGBColorString = string6;
            }
            Intrinsics.checkNotNullExpressionValue(aRGBColorString, "getString(R.styleable.Pi…lorNormal) ?: borderColor");
            String string7 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBorderColorPressed);
            string7 = string7 == null ? aRGBColorString : string7;
            Intrinsics.checkNotNullExpressionValue(string7, "getString(R.styleable.Pi…sed) ?: normalBorderColor");
            String string8 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBorderColorSelected);
            string8 = string8 == null ? aRGBColorString : string8;
            Intrinsics.checkNotNullExpressionValue(string8, "getString(R.styleable.Pi…ted) ?: normalBorderColor");
            String string9 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbBorderColorDisabled);
            string9 = string9 == null ? aRGBColorString : string9;
            Intrinsics.checkNotNullExpressionValue(string9, "getString(R.styleable.Pi…led) ?: normalBorderColor");
            setBackgroundColor(pair, pair2, pair3, pair4, this.cornerRadius, Color.parseColor(aRGBColorString), Color.parseColor(string7), Color.parseColor(string8), Color.parseColor(string9));
            String string10 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbIconRight);
            if (string10 != null && !StringsKt.isBlank(string10)) {
                this.pbIconRight.setText(string10);
                this.pbIconRight.setVisibility(0);
            } else {
                this.pbIconRight.setVisibility(8);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PillButton_pbRightIconStyle, 0);
            if (resourceId != 0) {
                this.pbIconRight.setTextAppearance(resourceId);
            }
            showIcon(typedArrayObtainStyledAttributes.getBoolean(R$styleable.PillButton_pbShowRightIcon, false), IconPosition.RIGHT);
            String string11 = typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbIconRight);
            if (string11 != null && !StringsKt.isBlank(string11)) {
                this.pbIconLeft.setText(string11);
                this.pbIconLeft.setVisibility(0);
            } else {
                this.pbIconLeft.setVisibility(8);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PillButton_pbRightIconStyle, 0);
            if (resourceId2 != 0) {
                this.pbIconLeft.setTextAppearance(resourceId2);
            }
            showIcon(typedArrayObtainStyledAttributes.getBoolean(R$styleable.PillButton_pbShowLeftIcon, false), IconPosition.LEFT);
            setText(typedArrayObtainStyledAttributes.getString(R$styleable.PillButton_pbText));
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.PillButton_pbFont, 0);
            if (resourceId3 != 0) {
                this.pbText.setTypeface(ResourcesCompat.getFont(context, resourceId3));
            }
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.PillButton_pbTextSize, 0.0f);
            if (dimension2 != 0.0f) {
                this.pbText.setTextSize(dimension2);
            }
            typedArrayObtainStyledAttributes.recycle();
            setOnClickListener(getDebouncedOnClickListener());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private final DebouncedOnClickListener getDebouncedOnClickListener() {
        return new DebouncedOnClickListener() { // from class: com.disney.wdpro.support.widget.DrawerPillButton$debouncedOnClickListener$1
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                if (this.this$0.checkedModeEnabled) {
                    this.this$0.toggle();
                }
                DebouncedOnClickListener debouncedOnClickListener = this.this$0.externalClickListener;
                if (debouncedOnClickListener != null) {
                    debouncedOnClickListener.onClick(v);
                }
            }
        };
    }

    private final GradientDrawable createGradient(ArrayList<String> background, String defaultColor, int angle, float buttonCornerRadius, int strokeColor) {
        GradientDrawable gradientDrawable = new GradientDrawable(ColorUtil.INSTANCE.getGradientDrawableOrientation(angle), getColorsList(background, defaultColor));
        gradientDrawable.setGradientType(0);
        gradientDrawable.setCornerRadius(buttonCornerRadius);
        gradientDrawable.setStroke(this.defaultStrokeWidth, strokeColor);
        return gradientDrawable;
    }

    private final int[] getColorsList(ArrayList<String> normalColorsList, String defaultColor) {
        if (normalColorsList.isEmpty()) {
            int[] iArr = {Color.parseColor(defaultColor), Color.parseColor(defaultColor)};
            DLog.d("No colors has been provided. Setting default background color.", new Object[0]);
            return iArr;
        }
        if (normalColorsList.size() < 2) {
            int[] iArr2 = {Color.parseColor(normalColorsList.get(0)), Color.parseColor(normalColorsList.get(0))};
            DLog.d("A single color has been provided. Duplicating color to avoid gradient error.", new Object[0]);
            return iArr2;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(normalColorsList, 10));
        Iterator<T> it = normalColorsList.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        return CollectionsKt.toIntArray(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggle() {
        setSelected(!isSelected());
        invalidate();
    }

    public final void setBackgroundColor(Pair<ArrayList<String>, Integer> normalBackground, Pair<ArrayList<String>, Integer> pressedBackground, Pair<ArrayList<String>, Integer> selectedBackground, Pair<ArrayList<String>, Integer> disabledBackground, float buttonCornerRadius, int normalStrokeColor, int pressedStrokeColor, int selectedStrokeColor, int disabledStrokeColor) {
        Intrinsics.checkNotNullParameter(normalBackground, "normalBackground");
        Intrinsics.checkNotNullParameter(pressedBackground, "pressedBackground");
        Intrinsics.checkNotNullParameter(selectedBackground, "selectedBackground");
        Intrinsics.checkNotNullParameter(disabledBackground, "disabledBackground");
        ArrayList<String> arrayList = normalBackground.first;
        Intrinsics.checkNotNullExpressionValue(arrayList, "normalBackground.first");
        String str = this.defaultNormalBackground;
        Integer num = normalBackground.second;
        Intrinsics.checkNotNullExpressionValue(num, "normalBackground.second");
        GradientDrawable gradientDrawableCreateGradient = createGradient(arrayList, str, num.intValue(), buttonCornerRadius, normalStrokeColor);
        ArrayList<String> arrayList2 = pressedBackground.first;
        Intrinsics.checkNotNullExpressionValue(arrayList2, "pressedBackground.first");
        String str2 = this.defaultPressedBackground;
        Integer num2 = pressedBackground.second;
        Intrinsics.checkNotNullExpressionValue(num2, "pressedBackground.second");
        GradientDrawable gradientDrawableCreateGradient2 = createGradient(arrayList2, str2, num2.intValue(), buttonCornerRadius, pressedStrokeColor);
        ArrayList<String> arrayList3 = selectedBackground.first;
        Intrinsics.checkNotNullExpressionValue(arrayList3, "selectedBackground.first");
        String str3 = this.defaultSelectedBackground;
        Integer num3 = selectedBackground.second;
        Intrinsics.checkNotNullExpressionValue(num3, "selectedBackground.second");
        GradientDrawable gradientDrawableCreateGradient3 = createGradient(arrayList3, str3, num3.intValue(), buttonCornerRadius, selectedStrokeColor);
        ArrayList<String> arrayList4 = disabledBackground.first;
        Intrinsics.checkNotNullExpressionValue(arrayList4, "disabledBackground.first");
        String str4 = this.defaultDisabledBackground;
        Integer num4 = disabledBackground.second;
        Intrinsics.checkNotNullExpressionValue(num4, "disabledBackground.second");
        GradientDrawable gradientDrawableCreateGradient4 = createGradient(arrayList4, str4, num4.intValue(), buttonCornerRadius, disabledStrokeColor);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, gradientDrawableCreateGradient4);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawableCreateGradient2);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawableCreateGradient3);
        stateListDrawable.addState(new int[0], gradientDrawableCreateGradient);
        setBackground(stateListDrawable);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener clickListener) {
        if (clickListener instanceof DebouncedOnClickListener) {
            super.setOnClickListener(clickListener);
        } else {
            if (clickListener != null) {
                throw new IllegalArgumentException("Use DebouncedOnClickListener instead of View.OnClickListener to avoid duplicated click events");
            }
            this.externalClickListener = null;
        }
    }

    @Override // android.view.View
    public void setSelected(boolean selected) {
        super.setSelected(selected);
        OnCheckedChangeListener onCheckedChangeListener = this.onCheckedChangeListener;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onSelectChanged(this, selected);
        }
    }

    public final void setOnCheckedChangeListener(OnCheckedChangeListener listener) {
        this.onCheckedChangeListener = listener;
    }

    public final void setText(String text) {
        if (StringUtilsKt.isNotNullOrEmpty(text)) {
            this.pbText.setVisibility(0);
            this.pbText.setText(text);
        } else {
            this.pbText.setVisibility(8);
        }
    }

    public final CharSequence getText() {
        return this.pbText.getText();
    }

    public final void showIcon(boolean show, IconPosition iconPosition) {
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        getIconByPosition(iconPosition).setVisibility(show ? 0 : 8);
    }

    private final TextView getIconByPosition(IconPosition iconPosition) {
        if (IconPosition.RIGHT == iconPosition) {
            return this.pbIconRight;
        }
        return this.pbIconLeft;
    }

    public final void enableCheckableMode(boolean enable) {
        this.checkedModeEnabled = enable;
    }
}
