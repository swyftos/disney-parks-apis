package com.disney.wdpro.support.views;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.braze.models.FeatureFlag;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.cag.AffiliatedGuestsResponse;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$drawable;
import com.disney.wdpro.support.R$font;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.R$style;
import com.disney.wdpro.support.R$styleable;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.util.ViewUtil;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HyperionButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 b2\u00020\u0001:\u0004cdbeB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J+\u0010/\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b/\u00100J/\u00105\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0014¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b;\u0010\u0013R\"\u0010<\u001a\u00020'8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010*R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\bO\u0010LR\u001b\u0010T\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010F\u001a\u0004\bR\u0010SR\u001b\u0010W\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010F\u001a\u0004\bV\u0010SR\u001b\u0010[\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010F\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010F\u001a\u0004\b]\u0010SR\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006f"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton;", "Landroidx/appcompat/widget/AppCompatButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setCommonProperties", "()V", "updateButtonRadius", "updateLargeButtonPadding", "Landroid/graphics/Canvas;", "canvas", "drawPeptasiaIcon", "(Landroid/graphics/Canvas;)V", "", "isPeptasiaStyleable", "()Z", "setButtonColors", "", "peptasiaIcon", "setPeptasiaIconInternal", "(Ljava/lang/String;)V", "Lkotlin/Pair;", "", "peptasiaIconPosition", "()Lkotlin/Pair;", "Landroid/content/res/ColorStateList;", "colorStateList", "getIconColor", "(Landroid/content/res/ColorStateList;)I", "input", "isHexadecimal", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/support/views/HyperionButton$ButtonType;", "buttonType", "setButtonType", "(Lcom/disney/wdpro/support/views/HyperionButton$ButtonType;)V", "Lcom/disney/wdpro/support/views/HyperionColor;", "backgroundColor", "textColor", "strokeColor", "setCustomColors", "(Lcom/disney/wdpro/support/views/HyperionColor;Lcom/disney/wdpro/support/views/HyperionColor;Lcom/disney/wdpro/support/views/HyperionColor;)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "setButtonProperties", "(Lcom/disney/wdpro/support/dashboard/CTA;)V", "onDraw", "type", "Lcom/disney/wdpro/support/views/HyperionButton$ButtonType;", "getType", "()Lcom/disney/wdpro/support/views/HyperionButton$ButtonType;", "setType", "Lcom/disney/wdpro/support/views/HyperionButton$ButtonSize;", "size", "Lcom/disney/wdpro/support/views/HyperionButton$ButtonSize;", "Landroid/graphics/Paint;", "peptasiaPaint$delegate", "Lkotlin/Lazy;", "getPeptasiaPaint", "()Landroid/graphics/Paint;", "peptasiaPaint", "primaryIconColors$delegate", "getPrimaryIconColors", "()Landroid/content/res/ColorStateList;", "primaryIconColors", "secondaryIconColors$delegate", "getSecondaryIconColors", "secondaryIconColors", "largeButtonHorizontalPadding$delegate", "getLargeButtonHorizontalPadding", "()I", "largeButtonHorizontalPadding", "largeButtonWithIconHorizontalPadding$delegate", "getLargeButtonWithIconHorizontalPadding", "largeButtonWithIconHorizontalPadding", "peptasiaIconSize$delegate", "getPeptasiaIconSize", "()F", "peptasiaIconSize", "peptasiaIconRightPadding$delegate", "getPeptasiaIconRightPadding", "peptasiaIconRightPadding", "Lcom/disney/wdpro/support/views/HyperionButton$PeptasiaIconContext;", "peptasiaIconContext", "Lcom/disney/wdpro/support/views/HyperionButton$PeptasiaIconContext;", "Companion", "ButtonSize", "ButtonType", "PeptasiaIconContext", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class HyperionButton extends AppCompatButton {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Pattern HEXADECIMAL_PATTERN;

    /* JADX INFO: renamed from: largeButtonHorizontalPadding$delegate, reason: from kotlin metadata */
    private final Lazy largeButtonHorizontalPadding;

    /* JADX INFO: renamed from: largeButtonWithIconHorizontalPadding$delegate, reason: from kotlin metadata */
    private final Lazy largeButtonWithIconHorizontalPadding;
    private PeptasiaIconContext peptasiaIconContext;

    /* JADX INFO: renamed from: peptasiaIconRightPadding$delegate, reason: from kotlin metadata */
    private final Lazy peptasiaIconRightPadding;

    /* JADX INFO: renamed from: peptasiaIconSize$delegate, reason: from kotlin metadata */
    private final Lazy peptasiaIconSize;

    /* JADX INFO: renamed from: peptasiaPaint$delegate, reason: from kotlin metadata */
    private final Lazy peptasiaPaint;

    /* JADX INFO: renamed from: primaryIconColors$delegate, reason: from kotlin metadata */
    private final Lazy primaryIconColors;

    /* JADX INFO: renamed from: secondaryIconColors$delegate, reason: from kotlin metadata */
    private final Lazy secondaryIconColors;
    private final ButtonSize size;
    protected ButtonType type;

    /* JADX INFO: compiled from: HyperionButton.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ButtonType.values().length];
            try {
                iArr[ButtonType.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ButtonType.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ButtonType.TERTIARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ButtonType.TRANSACTIONAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HyperionButton(final Context context, AttributeSet attributeSet, int i) {
        super(INSTANCE.mergedContext(context, attributeSet), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.peptasiaPaint = LazyKt.lazy(new Function0<Paint>() { // from class: com.disney.wdpro.support.views.HyperionButton$peptasiaPaint$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Paint m1274invoke() {
                Paint paint = new Paint();
                Context context2 = context;
                HyperionButton hyperionButton = this;
                paint.setTypeface(ResourcesCompat.getFont(context2, R$font.peptasia));
                paint.setTextSize(hyperionButton.getPeptasiaIconSize());
                return paint;
            }
        });
        this.primaryIconColors = LazyKt.lazy(new Function0<ColorStateList>() { // from class: com.disney.wdpro.support.views.HyperionButton$primaryIconColors$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ColorStateList m1275invoke() {
                ColorStateList colorStateList = context.getResources().getColorStateList(R$color.hyperion_button_primary_icon_color, context.getTheme());
                Intrinsics.checkNotNullExpressionValue(colorStateList, "context.resources.getCol…con_color, context.theme)");
                return colorStateList;
            }
        });
        this.secondaryIconColors = LazyKt.lazy(new Function0<ColorStateList>() { // from class: com.disney.wdpro.support.views.HyperionButton$secondaryIconColors$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ColorStateList m1276invoke() {
                ColorStateList colorStateList = context.getResources().getColorStateList(R$color.white, context.getTheme());
                Intrinsics.checkNotNullExpressionValue(colorStateList, "context.resources.getCol…lor.white, context.theme)");
                return colorStateList;
            }
        });
        this.largeButtonHorizontalPadding = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.views.HyperionButton$largeButtonHorizontalPadding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m1270invoke() {
                return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.hyperion_button_large_horizontal_padding));
            }
        });
        this.largeButtonWithIconHorizontalPadding = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.views.HyperionButton$largeButtonWithIconHorizontalPadding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m1271invoke() {
                return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.hyperion_button_large_with_icon_horizontal_padding));
            }
        });
        this.peptasiaIconSize = LazyKt.lazy(new Function0<Float>() { // from class: com.disney.wdpro.support.views.HyperionButton$peptasiaIconSize$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Float m1273invoke() {
                return Float.valueOf(context.getResources().getDimension(R$dimen.hyperion_button_peptasia_icon_size));
            }
        });
        this.peptasiaIconRightPadding = LazyKt.lazy(new Function0<Integer>() { // from class: com.disney.wdpro.support.views.HyperionButton$peptasiaIconRightPadding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Integer m1272invoke() {
                return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.hyperion_button_peptasia_icon_right_padding));
            }
        });
        this.peptasiaIconContext = new PeptasiaIconContext(null, null, 0, 7, null);
        setCommonProperties();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.HyperionButton, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…ble.HyperionButton, 0, 0)");
        setButtonType(ButtonType.INSTANCE.getButtonTypeById(typedArrayObtainStyledAttributes.getInt(R$styleable.HyperionButton_button_type, ButtonType.CUSTOM.getId())));
        this.size = ButtonSize.INSTANCE.getButtonSizeById(typedArrayObtainStyledAttributes.getInt(R$styleable.HyperionButton_button_size, ButtonSize.MEDIUM.getId()));
        setPeptasiaIconInternal(typedArrayObtainStyledAttributes.getString(R$styleable.HyperionButton_peptasia_icon));
        setClickable(attributeSet != null ? attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "clickable", true) : true);
        setStateListAnimator(null);
        setButtonColors();
        updateLargeButtonPadding();
    }

    protected final ButtonType getType() {
        ButtonType buttonType = this.type;
        if (buttonType != null) {
            return buttonType;
        }
        Intrinsics.throwUninitializedPropertyAccessException("type");
        return null;
    }

    protected final void setType(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<set-?>");
        this.type = buttonType;
    }

    private final Paint getPeptasiaPaint() {
        return (Paint) this.peptasiaPaint.getValue();
    }

    private final ColorStateList getPrimaryIconColors() {
        return (ColorStateList) this.primaryIconColors.getValue();
    }

    private final ColorStateList getSecondaryIconColors() {
        return (ColorStateList) this.secondaryIconColors.getValue();
    }

    private final int getLargeButtonHorizontalPadding() {
        return ((Number) this.largeButtonHorizontalPadding.getValue()).intValue();
    }

    private final int getLargeButtonWithIconHorizontalPadding() {
        return ((Number) this.largeButtonWithIconHorizontalPadding.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getPeptasiaIconSize() {
        return ((Number) this.peptasiaIconSize.getValue()).floatValue();
    }

    private final int getPeptasiaIconRightPadding() {
        return ((Number) this.peptasiaIconRightPadding.getValue()).intValue();
    }

    /* JADX INFO: compiled from: HyperionButton.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$Companion;", "", "()V", "ANDROID_NAMESPACE", "", "CLICKABLE_PROPERTY", "HEXADECIMAL_PATTERN", "Ljava/util/regex/Pattern;", "mergedContext", "Landroid/content/Context;", "baseContext", "attrs", "Landroid/util/AttributeSet;", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Context mergedContext(Context baseContext, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(baseContext, "baseContext");
            return (attrs == null || attrs.getStyleAttribute() != 0) ? baseContext : new ContextThemeWrapper(baseContext, R$style.HyperionMediumButton);
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("\\p{XDigit}+");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(\"\\\\p{XDigit}+\")");
        HEXADECIMAL_PATTERN = patternCompile;
    }

    /* JADX INFO: compiled from: HyperionButton.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$ButtonType;", "", FeatureFlag.ID, "", "(Ljava/lang/String;II)V", "getId", "()I", AffiliatedGuestsResponse.Guest.SUBTYPE_PRIMARY, "SECONDARY", "TERTIARY", "TRANSACTIONAL", "CUSTOM", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum ButtonType {
        PRIMARY(0),
        SECONDARY(1),
        TERTIARY(2),
        TRANSACTIONAL(3),
        CUSTOM(4);


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int id;

        ButtonType(int i) {
            this.id = i;
        }

        public final int getId() {
            return this.id;
        }

        /* JADX INFO: compiled from: HyperionButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$ButtonType$Companion;", "", "()V", "getButtonTypeById", "Lcom/disney/wdpro/support/views/HyperionButton$ButtonType;", FeatureFlag.ID, "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nHyperionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionButton.kt\ncom/disney/wdpro/support/views/HyperionButton$ButtonType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ButtonType getButtonTypeById(int id) {
                ButtonType buttonType;
                ButtonType[] buttonTypeArrValues = ButtonType.values();
                int length = buttonTypeArrValues.length - 1;
                if (length < 0) {
                    buttonType = null;
                    break;
                }
                while (true) {
                    int i = length - 1;
                    buttonType = buttonTypeArrValues[length];
                    if (buttonType.getId() == id) {
                        break;
                    }
                    if (i < 0) {
                        buttonType = null;
                        break;
                    }
                    length = i;
                }
                Intrinsics.checkNotNull(buttonType);
                return buttonType;
            }
        }
    }

    /* JADX INFO: compiled from: HyperionButton.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$ButtonSize;", "", FeatureFlag.ID, "", "(Ljava/lang/String;II)V", "getId", "()I", "SMALL", "MEDIUM", "LARGE", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum ButtonSize {
        SMALL(0),
        MEDIUM(1),
        LARGE(2);


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int id;

        ButtonSize(int i) {
            this.id = i;
        }

        public final int getId() {
            return this.id;
        }

        /* JADX INFO: compiled from: HyperionButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$ButtonSize$Companion;", "", "()V", "getButtonSizeById", "Lcom/disney/wdpro/support/views/HyperionButton$ButtonSize;", FeatureFlag.ID, "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nHyperionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HyperionButton.kt\ncom/disney/wdpro/support/views/HyperionButton$ButtonSize$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ButtonSize getButtonSizeById(int id) {
                ButtonSize buttonSize;
                ButtonSize[] buttonSizeArrValues = ButtonSize.values();
                int length = buttonSizeArrValues.length - 1;
                if (length < 0) {
                    buttonSize = null;
                    break;
                }
                while (true) {
                    int i = length - 1;
                    buttonSize = buttonSizeArrValues[length];
                    if (buttonSize.getId() == id) {
                        break;
                    }
                    if (i < 0) {
                        buttonSize = null;
                        break;
                    }
                    length = i;
                }
                Intrinsics.checkNotNull(buttonSize);
                return buttonSize;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HyperionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setButtonType(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        setType(buttonType);
        setButtonColors();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public final void setCustomColors(HyperionColor backgroundColor, HyperionColor textColor, HyperionColor strokeColor) {
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {-16842910};
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(backgroundColor.getDisabled());
        if (strokeColor != null) {
            gradientDrawable.setStroke(getResources().getDimensionPixelSize(R$dimen.hyperion_button_stroke_width), strokeColor.getDisabled());
        }
        Unit unit = Unit.INSTANCE;
        stateListDrawable.addState(iArr, gradientDrawable);
        int[] iArr2 = {R.attr.state_pressed};
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(backgroundColor.getActive());
        if (strokeColor != null) {
            gradientDrawable2.setStroke(getResources().getDimensionPixelSize(R$dimen.hyperion_button_stroke_width), strokeColor.getActive());
        }
        stateListDrawable.addState(iArr2, gradientDrawable2);
        int[] iArr3 = new int[0];
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(backgroundColor.getDefault());
        if (strokeColor != null) {
            gradientDrawable3.setStroke(getResources().getDimensionPixelSize(R$dimen.hyperion_button_stroke_width), strokeColor.getDefault());
        }
        stateListDrawable.addState(iArr3, gradientDrawable3);
        int[][] iArr4 = {new int[]{-16842910}, new int[]{R.attr.state_pressed}, new int[]{R.attr.state_enabled}};
        int[] iArr5 = {textColor.getDisabled(), textColor.getActive(), textColor.getDefault()};
        setBackground(stateListDrawable);
        updateButtonRadius();
        setTextColor(new ColorStateList(iArr4, iArr5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super/*android.view.View*/.onSizeChanged(w, h, oldw, oldh);
        if (w <= 0 || h <= 0) {
            return;
        }
        if (w == oldw && h == oldh) {
            return;
        }
        updateButtonRadius();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setCommonProperties() {
        setTypeface(ResourcesCompat.getFont(getContext(), R$font.twdc_font_heavy));
        setGravity(17);
        setMaxLines(1);
        setAllCaps(false);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateButtonRadius() {
        int[] iArr;
        Drawable background = getBackground();
        StateListDrawable stateListDrawable = background instanceof StateListDrawable ? (StateListDrawable) background : null;
        if (stateListDrawable != null) {
            stateListDrawable.setState(new int[]{R.attr.state_enabled, -16842919});
            Drawable current = stateListDrawable.getCurrent();
            GradientDrawable gradientDrawable = current instanceof GradientDrawable ? (GradientDrawable) current : null;
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(getHeight() * 0.5f);
            }
            stateListDrawable.setState(new int[]{-16842910, -16842919});
            Drawable current2 = stateListDrawable.getCurrent();
            GradientDrawable gradientDrawable2 = current2 instanceof GradientDrawable ? (GradientDrawable) current2 : null;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setCornerRadius(getHeight() * 0.5f);
            }
            stateListDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            Drawable current3 = stateListDrawable.getCurrent();
            GradientDrawable gradientDrawable3 = current3 instanceof GradientDrawable ? (GradientDrawable) current3 : null;
            if (gradientDrawable3 != null) {
                gradientDrawable3.setCornerRadius(getHeight() * 0.5f);
            }
            if (isEnabled()) {
                iArr = new int[]{R.attr.state_enabled, -16842919};
            } else {
                iArr = new int[]{-16842910, -16842919};
            }
            stateListDrawable.setState(iArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setButtonProperties(CTA cta) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        setCustomColors(new HyperionColor(ViewUtil.computeEffectiveColor(getContext(), cta.getDefaultBackgroundColorHex(), R.color.transparent), ViewUtil.computeEffectiveColor(getContext(), cta.getActiveBackgroundColorHex(), R.color.transparent), ViewUtil.computeEffectiveColor(getContext(), cta.getDisabledBackgroundColorHex(), R.color.transparent)), new HyperionColor(ViewUtil.computeEffectiveColor(getContext(), cta.getDefaultColorHex(), R$color.black), ViewUtil.computeEffectiveColor(getContext(), cta.getActiveColorHex(), R$color.white), ViewUtil.computeEffectiveColor(getContext(), cta.getDisabledColorHex(), R$color.black)), new HyperionColor(ViewUtil.computeEffectiveColor(getContext(), cta.getDefaultBorderColorHex(), R$color.black), ViewUtil.computeEffectiveColor(getContext(), cta.getActiveBorderColorHex(), R$color.black), ViewUtil.computeEffectiveColor(getContext(), cta.getDisabledBorderColorHex(), R$color.gray)));
        setEnabled(cta.getEnabled());
        setText(cta.getText().getText());
        setContentDescription(cta.getText().getAccessibilityText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super/*android.view.View*/.onDraw(canvas);
        drawPeptasiaIcon(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateLargeButtonPadding() {
        Pair pair;
        if (this.size == ButtonSize.LARGE) {
            if (isPeptasiaStyleable()) {
                pair = new Pair(Integer.valueOf(getLargeButtonWithIconHorizontalPadding() + this.peptasiaIconContext.getWidth() + getPeptasiaIconRightPadding()), Integer.valueOf(getLargeButtonWithIconHorizontalPadding()));
            } else {
                pair = new Pair(Integer.valueOf(getLargeButtonHorizontalPadding()), Integer.valueOf(getLargeButtonHorizontalPadding()));
            }
            setPadding(((Number) pair.component1()).intValue(), getPaddingTop(), ((Number) pair.component2()).intValue(), getPaddingBottom());
        }
    }

    private final void drawPeptasiaIcon(Canvas canvas) {
        if (isPeptasiaStyleable()) {
            PeptasiaIconContext peptasiaIconContext = this.peptasiaIconContext;
            ColorStateList color = peptasiaIconContext.getColor();
            if (color != null) {
                getPeptasiaPaint().setColor(getIconColor(color));
            }
            Pair<Float, Float> pairPeptasiaIconPosition = peptasiaIconPosition();
            String icon = peptasiaIconContext.getIcon();
            if (icon != null) {
                canvas.drawText(icon, pairPeptasiaIconPosition.getFirst().floatValue(), pairPeptasiaIconPosition.getSecond().floatValue(), getPeptasiaPaint());
            }
        }
    }

    private final boolean isPeptasiaStyleable() {
        if (this.size == ButtonSize.LARGE) {
            return (getType() == ButtonType.PRIMARY || getType() == ButtonType.SECONDARY) && this.peptasiaIconContext.getIcon() != null;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void setButtonColors() {
        Pair pair = new Pair(Integer.valueOf(R$color.white), Integer.valueOf(R$drawable.hyperion_button_primary_bg_selector));
        Pair pair2 = new Pair(Integer.valueOf(R$color.hyperion_button_secondary_text_color), Integer.valueOf(R$drawable.hyperion_button_secondary_bg_selector));
        int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    pair = new Pair(Integer.valueOf(R$color.hyperion_button_tertiary_text_color), Integer.valueOf(R$drawable.hyperion_button_tertiary_bg_selector));
                } else {
                    pair = i != 4 ? null : new Pair(Integer.valueOf(R$color.white), Integer.valueOf(R$drawable.hyperion_button_transactional_bg_selector));
                }
            } else if (!isPeptasiaStyleable()) {
                pair = pair2;
            }
        } else if (isPeptasiaStyleable()) {
            pair = pair2;
        }
        if (pair != null) {
            setTextColor(ContextCompat.getColorStateList(getContext(), ((Number) pair.getFirst()).intValue()));
            if (((Number) pair.getSecond()).intValue() != 0) {
                setBackground(ResourcesCompat.getDrawable(getContext().getResources(), ((Number) pair.getSecond()).intValue(), getContext().getTheme()));
                if (getWidth() <= 0 || getHeight() <= 0) {
                    return;
                }
                updateButtonRadius();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setPeptasiaIconInternal(String peptasiaIcon) {
        PeptasiaIconContext peptasiaIconContext;
        String strPeptasiaIconFromUnicodeString;
        ColorStateList primaryIconColors;
        if (peptasiaIcon != null) {
            if (isHexadecimal(peptasiaIcon)) {
                strPeptasiaIconFromUnicodeString = ViewUtil.peptasiaIconFromHex(getContext(), peptasiaIcon, R$string.icon_guest_services);
            } else {
                strPeptasiaIconFromUnicodeString = ViewUtil.peptasiaIconFromUnicodeString(getContext(), peptasiaIcon, R$string.icon_guest_services);
            }
            Rect rect = new Rect();
            getPeptasiaPaint().getTextBounds(strPeptasiaIconFromUnicodeString, 0, strPeptasiaIconFromUnicodeString.length(), rect);
            int i = WhenMappings.$EnumSwitchMapping$0[getType().ordinal()];
            if (i == 1) {
                primaryIconColors = getPrimaryIconColors();
            } else {
                primaryIconColors = i != 2 ? null : getSecondaryIconColors();
            }
            peptasiaIconContext = new PeptasiaIconContext(strPeptasiaIconFromUnicodeString, primaryIconColors, rect.width());
        } else {
            peptasiaIconContext = new PeptasiaIconContext(null, null, 0, 7, null);
        }
        this.peptasiaIconContext = peptasiaIconContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Pair<Float, Float> peptasiaIconPosition() {
        return new Pair<>(Float.valueOf(((getLayout().getPrimaryHorizontal(0) + getPaddingLeft()) - this.peptasiaIconContext.getWidth()) - getPeptasiaIconRightPadding()), Float.valueOf((getPeptasiaPaint().getTextSize() / 2) + (getHeight() / 2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getIconColor(ColorStateList colorStateList) {
        if (isEnabled()) {
            if (isPressed()) {
                return colorStateList.getColorForState(new int[]{R.attr.state_enabled, R.attr.state_pressed}, R$color.transparent);
            }
            return colorStateList.getColorForState(new int[]{R.attr.state_enabled, -16842919}, R$color.transparent);
        }
        return colorStateList.getColorForState(new int[]{-16842910}, R$color.transparent);
    }

    private final boolean isHexadecimal(String input) {
        Matcher matcher = HEXADECIMAL_PATTERN.matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "HEXADECIMAL_PATTERN.matcher(input)");
        return matcher.matches();
    }

    /* JADX INFO: compiled from: HyperionButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/views/HyperionButton$PeptasiaIconContext;", "", "", InAppMessageBase.ICON, "Landroid/content/res/ColorStateList;", "color", "", "width", "<init>", "(Ljava/lang/String;Landroid/content/res/ColorStateList;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getIcon", "Landroid/content/res/ColorStateList;", "getColor", "()Landroid/content/res/ColorStateList;", "I", "getWidth", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class PeptasiaIconContext {
        private final ColorStateList color;
        private final String icon;
        private final int width;

        public PeptasiaIconContext() {
            this(null, null, 0, 7, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PeptasiaIconContext)) {
                return false;
            }
            PeptasiaIconContext peptasiaIconContext = (PeptasiaIconContext) other;
            return Intrinsics.areEqual(this.icon, peptasiaIconContext.icon) && Intrinsics.areEqual(this.color, peptasiaIconContext.color) && this.width == peptasiaIconContext.width;
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ColorStateList colorStateList = this.color;
            return ((iHashCode + (colorStateList != null ? colorStateList.hashCode() : 0)) * 31) + Integer.hashCode(this.width);
        }

        public String toString() {
            return "PeptasiaIconContext(icon=" + this.icon + ", color=" + this.color + ", width=" + this.width + ")";
        }

        public PeptasiaIconContext(String str, ColorStateList colorStateList, int i) {
            this.icon = str;
            this.color = colorStateList;
            this.width = i;
        }

        public /* synthetic */ PeptasiaIconContext(String str, ColorStateList colorStateList, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : colorStateList, (i2 & 4) != 0 ? 0 : i);
        }

        public final String getIcon() {
            return this.icon;
        }

        public final ColorStateList getColor() {
            return this.color;
        }

        public final int getWidth() {
            return this.width;
        }
    }
}
