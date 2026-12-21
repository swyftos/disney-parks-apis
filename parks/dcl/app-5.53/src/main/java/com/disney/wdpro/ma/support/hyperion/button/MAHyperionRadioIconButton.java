package com.disney.wdpro.ma.support.hyperion.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.hyperion.R$color;
import com.disney.wdpro.ma.support.hyperion.R$styleable;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAHyperionRadioIconButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0002*+J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "Landroid/content/res/TypedArray;", "typedArray", "", "setRadioBtnCheckedState", "(Landroid/content/res/TypedArray;)V", "setDisplayedText", "setTextSize", "setTextColor", "setTypeFace", "setMessageText", "setMessageStyle", "setContentDescription", "", "iconDimenPxSize", "setIconImageSize", "(I)V", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textConfig", "setTextStyle", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;)V", "messageConfig", "setMessageTextStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "getRadioIconData", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "", "isChecked", "setRadioBtnChecked", "(Z)V", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioButton;", "radioButton", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioButton;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "iconAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "displayedTextView", "Landroid/widget/TextView;", "messageTextView", "Companion", "RadioIconData", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionRadioIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionRadioIconButton.kt\ncom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,230:1\n1#2:231\n*E\n"})
public final class MAHyperionRadioIconButton extends ConstraintLayout implements MAViewExtensions {
    private final TextView displayedTextView;
    private final MAAssetView iconAssetView;
    private final TextView messageTextView;
    private final MAHyperionRadioButton radioButton;

    /* JADX INFO: compiled from: MAHyperionRadioIconButton.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton$RadioIconData;", "", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class RadioIconData {
    }

    public final RadioIconData getRadioIconData() {
        return null;
    }

    @Override // com.disney.wdpro.ma.view_commons.extensions.MATypedArrayExtensions
    public Typeface getTypeface(TypedArray typedArray, Context context, int i, int i2) {
        return MAViewExtensions.DefaultImpls.getTypeface(this, typedArray, context, i, i2);
    }

    public final void setTextStyle(MATextStyleConfig textConfig) {
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        MATextStyleConfigKt.applyTextConfig(this.displayedTextView, textConfig);
    }

    public final void setMessageTextStyle(MATextStyleConfig messageConfig) {
        if (messageConfig != null && messageConfig.getTextWithAccessibility().getText().length() > 0) {
            this.messageTextView.setVisibility(0);
            MATextStyleConfigKt.applyTextConfig(this.messageTextView, messageConfig);
        } else {
            this.messageTextView.setVisibility(8);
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
        this.radioButton.setChecked(typedArray.getBoolean(R$styleable.MAHyperionRadioIconButton_radioBtnChecked, false));
    }

    private final void setDisplayedText(TypedArray typedArray) {
        TextView textView = this.displayedTextView;
        String string = typedArray.getString(R$styleable.MAHyperionRadioIconButton_android_text);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
    }

    private final void setTextSize(TypedArray typedArray) {
        this.displayedTextView.setTextSize(0, typedArray.getDimension(R$styleable.MAHyperionRadioIconButton_android_textSize, 44.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTextColor(TypedArray typedArray) {
        this.displayedTextView.setTextColor(typedArray.getColor(R$styleable.MAHyperionRadioIconButton_android_textColor, ContextCompat.getColor(getContext(), R$color.hyperion_slate_900)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTypeFace(TypedArray typedArray) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Typeface typeface$default = MATypedArrayExtensions.DefaultImpls.getTypeface$default(this, typedArray, context, R$styleable.MAHyperionRadioIconButton_android_fontFamily, 0, 4, null);
        if (typeface$default != null) {
            this.displayedTextView.setTypeface(typeface$default);
        }
    }

    private final void setMessageText(TypedArray typedArray) {
        String string = typedArray.getString(R$styleable.MAHyperionRadioIconButton_messageText);
        if (string != null && string.length() > 0) {
            this.messageTextView.setVisibility(0);
            this.messageTextView.setText(string);
        } else {
            this.messageTextView.setVisibility(8);
        }
    }

    private final void setMessageStyle(TypedArray typedArray) {
        Integer numValueOf = Integer.valueOf(typedArray.getResourceId(R$styleable.MAHyperionRadioIconButton_messageTextStyle, 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.messageTextView.setTextAppearance(numValueOf.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setContentDescription(TypedArray typedArray) {
        CharSequence string = typedArray.getString(R$styleable.MAHyperionRadioIconButton_android_contentDescription);
        if (string == null) {
            string = this.displayedTextView.getText();
        }
        setContentDescription(string);
    }

    private final void setIconImageSize(int iconDimenPxSize) {
        MAAssetView mAAssetView = this.iconAssetView;
        ViewGroup.LayoutParams layoutParams = mAAssetView.getLayoutParams();
        layoutParams.height = iconDimenPxSize;
        layoutParams.width = iconDimenPxSize;
        mAAssetView.setLayoutParams(layoutParams);
    }
}
