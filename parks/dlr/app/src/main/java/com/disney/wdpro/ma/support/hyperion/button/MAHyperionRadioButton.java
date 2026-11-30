package com.disney.wdpro.ma.support.hyperion.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.disney.wdpro.ma.support.hyperion.R;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioButton;", "Landroidx/appcompat/widget/AppCompatRadioButton;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setIsClickable", "", "typedArray", "Landroid/content/res/TypedArray;", "setPadding", "setTextColor", "setTypeFace", "getPaddingTop", "Companion", "ma-hyperion_release"}, k = MAHyperionRadioButton.DEFAULT_MAX_LINES, mv = {2, 2, 0}, xi = 48)
public final class MAHyperionRadioButton extends AppCompatRadioButton implements MAViewExtensions {
    private static final int DEFAULT_MAX_LINES = 1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(MAHyperionRadioButton mAHyperionRadioButton, TypedArray typedArray, TypedArray typedArray2) {
        Intrinsics.checkNotNullParameter(typedArray2, "$this$runWithSafeRecycle");
        mAHyperionRadioButton.setPadding(typedArray);
        mAHyperionRadioButton.setTextColor(typedArray);
        mAHyperionRadioButton.setTypeFace(typedArray);
        mAHyperionRadioButton.setIsClickable(typedArray);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getPaddingTop(TypedArray typedArray) {
        return typedArray.getInt(R.styleable.MAHyperionRadioButton_android_maxLines, DEFAULT_MAX_LINES) > DEFAULT_MAX_LINES ? typedArray.getDimensionPixelSize(R.styleable.MAHyperionRadioButton_android_paddingTop, getContext().getResources().getDimensionPixelSize(R.dimen.ma_radio_btn_padding_top_multi_line)) : getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setIsClickable(TypedArray typedArray) {
        setClickable(typedArray.getBoolean(R.styleable.MAHyperionRadioButton_android_clickable, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setPadding(TypedArray typedArray) {
        setPaddingRelative(typedArray.getDimensionPixelSize(R.styleable.MAHyperionRadioButton_android_paddingStart, getContext().getResources().getDimensionPixelSize(R.dimen.ma_default_radio_btn_to_text_padding)), getPaddingTop(typedArray), getPaddingRight(), getPaddingBottom());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTextColor(TypedArray typedArray) {
        setTextColor(typedArray.getColor(R.styleable.MAHyperionRadioButton_android_textColor, androidx.core.content.a.getColor(getContext(), R.color.hyperion_slate_900)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTypeFace(TypedArray typedArray) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface typeface$default = MATypedArrayExtensions.getTypeface$default(this, typedArray, context, R.styleable.MAHyperionRadioButton_android_fontFamily, 0, 4, (Object) null);
        if (typeface$default != null) {
            setTypeface(typeface$default);
        }
    }

    public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions*/.applyContainerConfig(viewGroup, mAContainerConfig);
    }

    @Nullable
    public /* bridge */ Typeface getTypeface(@NotNull TypedArray typedArray, @NotNull Context context, int i, int i2) {
        return super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.getTypeface(typedArray, context, i, i2);
    }

    public /* bridge */ void runWithSafeRecycle(@NotNull TypedArray typedArray, @NotNull Function1<? super TypedArray, Unit> function1) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.runWithSafeRecycle(typedArray, function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setButtonDrawable(R.drawable.ma_radio_button_selector);
        final TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MAHyperionRadioButton, i, R.style.DefaultMAHyperionRadioButtonStyle);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        runWithSafeRecycle(typedArrayObtainStyledAttributes, new Function1() { // from class: com.disney.wdpro.ma.support.hyperion.button.a
            public final Object invoke(Object obj) {
                return MAHyperionRadioButton._init_$lambda$0(this.a, typedArrayObtainStyledAttributes, (TypedArray) obj);
            }
        });
    }

    public /* synthetic */ MAHyperionRadioButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
