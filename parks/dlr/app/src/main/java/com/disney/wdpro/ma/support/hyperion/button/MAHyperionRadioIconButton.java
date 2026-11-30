package com.disney.wdpro.ma.support.hyperion.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.hyperion.R;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import com.disney.wdpro.support.util.e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0002<=B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dJ\u0016\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\bJ\b\u0010#\u001a\u0004\u0018\u00010\u0016J\u000e\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010-\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010/\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u00100\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u00101\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0002J\u0018\u00102\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0006\u00103\u001a\u000204H\u0002J\u001a\u00105\u001a\u0004\u0018\u0001062\u0006\u0010)\u001a\u00020*2\u0006\u00107\u001a\u000204H\u0002J\u001a\u00108\u001a\u0004\u0018\u0001062\u0006\u0010)\u001a\u00020*2\u0006\u00107\u001a\u000204H\u0002J\u0010\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\bH\u0002J\u0010\u0010;\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0014H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "radioButton", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioButton;", "iconAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "displayedTextView", "Landroid/widget/TextView;", "messageTextView", "iconAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "radioIconData", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "initialize", "", "maAssetViewConfig", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "setTextStyle", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "setMessageTextStyle", "messageConfig", "setIcon", "assetType", "dimensionPixelSize", "getRadioIconData", "setRadioBtnChecked", "isChecked", "", "isRadioBtnChecked", "setRadioBtnCheckedState", "typedArray", "Landroid/content/res/TypedArray;", "setDisplayedText", "setTextSize", "setTextColor", "setTypeFace", "setMessageText", "setMessageStyle", "setContentDescription", "setIconAttribute", "iconPixels", "", "getLocalReferenceIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "iconSize", "getPeptasiaIcon", "setIconImageSize", "iconDimenPxSize", "showIcon", "RadioIconData", "Companion", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionRadioIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionRadioIconButton.kt\ncom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
public final class MAHyperionRadioIconButton extends ConstraintLayout implements MAViewExtensions {
    private static final int DEFAULT_ICON_DIMEN_PIXEL_SIZE = 154;
    private static final float DEFAULT_TEXT_DIMEN_SIZE = 44.0f;
    private static final int DRAWABLE_NOT_DEFINED = -1;

    @NotNull
    private final TextView displayedTextView;

    @Nullable
    private MAAssetType iconAssetType;

    @NotNull
    private final MAAssetView iconAssetView;

    @NotNull
    private final TextView messageTextView;

    @NotNull
    private final MAHyperionRadioButton radioButton;

    @Nullable
    private RadioIconData radioIconData;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "", "uniqueId", "", "<init>", "(Ljava/lang/String;)V", "getUniqueId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RadioIconData {

        @NotNull
        private final String uniqueId;

        public RadioIconData(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "uniqueId");
            this.uniqueId = str;
        }

        public static /* synthetic */ RadioIconData copy$default(RadioIconData radioIconData, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = radioIconData.uniqueId;
            }
            return radioIconData.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUniqueId() {
            return this.uniqueId;
        }

        @NotNull
        public final RadioIconData copy(@NotNull String uniqueId) {
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            return new RadioIconData(uniqueId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RadioIconData) && Intrinsics.areEqual(this.uniqueId, ((RadioIconData) other).uniqueId);
        }

        @NotNull
        public final String getUniqueId() {
            return this.uniqueId;
        }

        public int hashCode() {
            return this.uniqueId.hashCode();
        }

        @NotNull
        public String toString() {
            return "RadioIconData(uniqueId=" + this.uniqueId + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioIconButton(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(TypedArray typedArray, MAHyperionRadioIconButton mAHyperionRadioIconButton, TypedArray typedArray2) {
        Intrinsics.checkNotNullParameter(typedArray2, "$this$runWithSafeRecycle");
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.MAHyperionRadioIconButton_imageSize, DEFAULT_ICON_DIMEN_PIXEL_SIZE);
        mAHyperionRadioIconButton.setContentDescription(typedArray);
        mAHyperionRadioIconButton.setRadioBtnCheckedState(typedArray);
        mAHyperionRadioIconButton.setDisplayedText(typedArray);
        mAHyperionRadioIconButton.setTextSize(typedArray);
        mAHyperionRadioIconButton.setTextColor(typedArray);
        mAHyperionRadioIconButton.setTypeFace(typedArray);
        mAHyperionRadioIconButton.setMessageText(typedArray);
        mAHyperionRadioIconButton.setMessageStyle(typedArray);
        mAHyperionRadioIconButton.setIconAttribute(typedArray, dimensionPixelSize);
        mAHyperionRadioIconButton.setIconImageSize(dimensionPixelSize);
        return Unit.INSTANCE;
    }

    private final MAAssetType.MAImageAsset getLocalReferenceIcon(TypedArray typedArray, float iconSize) {
        Integer numValueOf = Integer.valueOf(typedArray.getResourceId(R.styleable.MAHyperionRadioIconButton_imageLocalResIcon, DRAWABLE_NOT_DEFINED));
        if (numValueOf.intValue() == DRAWABLE_NOT_DEFINED) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(numValueOf.intValue(), Float.valueOf(iconSize)), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        return null;
    }

    private final MAAssetType.MAImageAsset getPeptasiaIcon(TypedArray typedArray, float iconSize) {
        String string = typedArray.getString(R.styleable.MAHyperionRadioIconButton_imagePeptasiaIcon);
        if (string != null) {
            return new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(string, iconSize, new MAColorType.MAResourceColor(typedArray.getResourceId(R.styleable.MAHyperionRadioIconButton_peptasiaColorRes, R.color.hyperion_slate_900))), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setContentDescription(TypedArray typedArray) {
        CharSequence string = typedArray.getString(R.styleable.MAHyperionRadioIconButton_android_contentDescription);
        if (string == null) {
            string = this.displayedTextView.getText();
        }
        setContentDescription(string);
    }

    private final void setDisplayedText(TypedArray typedArray) {
        TextView textView = this.displayedTextView;
        String string = typedArray.getString(R.styleable.MAHyperionRadioIconButton_android_text);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setIconAttribute(TypedArray typedArray, float iconPixels) {
        float fS = e0.s(iconPixels, getContext());
        MAAssetType.MAImageAsset localReferenceIcon = getLocalReferenceIcon(typedArray, fS);
        if (localReferenceIcon == null) {
            localReferenceIcon = getPeptasiaIcon(typedArray, fS);
        }
        this.iconAssetType = localReferenceIcon;
    }

    private final void setIconImageSize(int iconDimenPxSize) {
        MAAssetView mAAssetView = this.iconAssetView;
        ViewGroup.LayoutParams layoutParams = mAAssetView.getLayoutParams();
        layoutParams.height = iconDimenPxSize;
        layoutParams.width = iconDimenPxSize;
        mAAssetView.setLayoutParams(layoutParams);
    }

    private final void setMessageStyle(TypedArray typedArray) {
        Integer numValueOf = Integer.valueOf(typedArray.getResourceId(R.styleable.MAHyperionRadioIconButton_messageTextStyle, 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.messageTextView.setTextAppearance(numValueOf.intValue());
        }
    }

    private final void setMessageText(TypedArray typedArray) {
        String string = typedArray.getString(R.styleable.MAHyperionRadioIconButton_messageText);
        if (string == null || string.length() <= 0) {
            this.messageTextView.setVisibility(8);
        } else {
            this.messageTextView.setVisibility(0);
            this.messageTextView.setText(string);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setRadioBtnCheckedState(TypedArray typedArray) {
        this.radioButton.setChecked(typedArray.getBoolean(R.styleable.MAHyperionRadioIconButton_radioBtnChecked, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTextColor(TypedArray typedArray) {
        this.displayedTextView.setTextColor(typedArray.getColor(R.styleable.MAHyperionRadioIconButton_android_textColor, androidx.core.content.a.getColor(getContext(), R.color.hyperion_slate_900)));
    }

    private final void setTextSize(TypedArray typedArray) {
        this.displayedTextView.setTextSize(0, typedArray.getDimension(R.styleable.MAHyperionRadioIconButton_android_textSize, DEFAULT_TEXT_DIMEN_SIZE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTypeFace(TypedArray typedArray) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface typeface$default = MATypedArrayExtensions.getTypeface$default(this, typedArray, context, R.styleable.MAHyperionRadioIconButton_android_fontFamily, 0, 4, (Object) null);
        if (typeface$default != null) {
            this.displayedTextView.setTypeface(typeface$default);
        }
    }

    private final void showIcon(MAAssetType assetType) {
        this.iconAssetView.setVisibility(0);
        this.iconAssetView.drawAsset(assetType);
    }

    public /* bridge */ void applyContainerConfig(@NotNull ViewGroup viewGroup, @NotNull MAContainerConfig mAContainerConfig) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MAViewGroupExtensions*/.applyContainerConfig(viewGroup, mAContainerConfig);
    }

    @Nullable
    public final RadioIconData getRadioIconData() {
        return this.radioIconData;
    }

    @Nullable
    public /* bridge */ Typeface getTypeface(@NotNull TypedArray typedArray, @NotNull Context context, int i, int i2) {
        return super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.getTypeface(typedArray, context, i, i2);
    }

    public final void initialize(@NotNull RadioIconData radioIconData, @NotNull MAAssetView.MAAssetViewConfig maAssetViewConfig) {
        Intrinsics.checkNotNullParameter(radioIconData, "radioIconData");
        Intrinsics.checkNotNullParameter(maAssetViewConfig, "maAssetViewConfig");
        this.radioIconData = radioIconData;
        this.iconAssetView.configure(maAssetViewConfig);
        MAAssetType mAAssetType = this.iconAssetType;
        if (mAAssetType != null) {
            showIcon(mAAssetType);
        }
    }

    public final boolean isRadioBtnChecked() {
        return this.radioButton.isChecked();
    }

    public /* bridge */ void runWithSafeRecycle(@NotNull TypedArray typedArray, @NotNull Function1<? super TypedArray, Unit> function1) {
        super/*com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions*/.runWithSafeRecycle(typedArray, function1);
    }

    public final void setIcon(@NotNull MAAssetType assetType, int dimensionPixelSize) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        this.iconAssetType = assetType;
        setIconImageSize(dimensionPixelSize);
        showIcon(assetType);
    }

    public final void setMessageTextStyle(@Nullable MATextStyleConfig messageConfig) {
        if (messageConfig == null || messageConfig.getTextWithAccessibility().getText().length() <= 0) {
            this.messageTextView.setVisibility(8);
        } else {
            this.messageTextView.setVisibility(0);
            MATextStyleConfigKt.applyTextConfig(this.messageTextView, messageConfig);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setRadioBtnChecked(boolean isChecked) {
        this.radioButton.setChecked(isChecked);
    }

    public final void setTextStyle(@NotNull MATextStyleConfig textConfig) {
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        MATextStyleConfigKt.applyTextConfig(this.displayedTextView, textConfig);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioIconButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionRadioIconButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAHyperionRadioIconButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.ma_layout_hyperion_radio_icon_button, (ViewGroup) this);
        Object objFindViewById = findViewById(R.id.ma_radio_btn);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.radioButton = (MAHyperionRadioButton) objFindViewById;
        MAAssetView mAAssetViewFindViewById = findViewById(R.id.ma_icon);
        Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
        this.iconAssetView = mAAssetViewFindViewById;
        View viewFindViewById = findViewById(R.id.ma_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.displayedTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ma_message_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.messageTextView = (TextView) viewFindViewById2;
        final TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MAHyperionRadioIconButton, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        runWithSafeRecycle(typedArrayObtainStyledAttributes, new Function1() { // from class: com.disney.wdpro.ma.support.hyperion.button.b
            public final Object invoke(Object obj) {
                return MAHyperionRadioIconButton._init_$lambda$0(typedArrayObtainStyledAttributes, this, (TypedArray) obj);
            }
        });
    }

    public /* synthetic */ MAHyperionRadioIconButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
