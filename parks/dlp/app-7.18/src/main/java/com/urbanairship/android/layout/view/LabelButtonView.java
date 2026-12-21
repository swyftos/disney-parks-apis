package com.urbanairship.android.layout.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.android.layout.info.LabelButtonInfo;
import com.urbanairship.android.layout.info.LabelInfo;
import com.urbanairship.android.layout.model.Background;
import com.urbanairship.android.layout.model.ButtonModel;
import com.urbanairship.android.layout.model.LabelButtonModel;
import com.urbanairship.android.layout.property.Border;
import com.urbanairship.android.layout.property.Color;
import com.urbanairship.android.layout.property.HorizontalPosition;
import com.urbanairship.android.layout.property.Image;
import com.urbanairship.android.layout.property.TapEffect;
import com.urbanairship.android.layout.util.ColorStateListBuilder;
import com.urbanairship.android.layout.util.LayoutUtils;
import com.urbanairship.android.layout.util.ResourceUtils;
import com.urbanairship.android.layout.util.StringExtensionsKt;
import com.urbanairship.android.layout.util.ViewExtensionsKt;
import com.urbanairship.android.layout.widget.TappableView;
import com.urbanairship.util.UAStringUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0014J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/urbanairship/android/layout/view/LabelButtonView;", "Lcom/google/android/material/button/MaterialButton;", "Lcom/urbanairship/android/layout/view/BaseView;", "Lcom/urbanairship/android/layout/widget/TappableView;", "context", "Landroid/content/Context;", "model", "Lcom/urbanairship/android/layout/model/LabelButtonModel;", "(Landroid/content/Context;Lcom/urbanairship/android/layout/model/LabelButtonModel;)V", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpec", "resolveText", "", "state", "Lcom/urbanairship/android/layout/environment/ThomasState;", "taps", "Lkotlinx/coroutines/flow/Flow;", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LabelButtonView extends MaterialButton implements BaseView, TappableView {
    private LabelButtonModel model;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.String] */
    public LabelButtonView(@NotNull final Context context, @NotNull LabelButtonModel model) {
        super(context, (AttributeSet) null, R.attr.borderlessButtonStyle);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        setAllCaps(false);
        setMinHeight(0);
        setMinimumHeight(0);
        setInsetTop(0);
        setInsetBottom(0);
        LayoutUtils.applyLabelModel(this, this.model.getLabel(), ((LabelButtonInfo) this.model.getViewInfo()).getLabel().getText());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = ((LabelButtonInfo) this.model.getViewInfo()).getLabel().getText();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        setSingleLine(false);
        setIncludeFontPadding(false);
        setEllipsize(TextUtils.TruncateAt.END);
        String strContentDescription = this.model.contentDescription(context);
        if (strContentDescription != null) {
            StringExtensionsKt.ifNotEmpty(strContentDescription, new Function1() { // from class: com.urbanairship.android.layout.view.LabelButtonView.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    LabelButtonView.this.setContentDescription(it);
                }
            });
        }
        this.model.setListener$urbanairship_layout_release(new ButtonModel.Listener() { // from class: com.urbanairship.android.layout.view.LabelButtonView.2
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
            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setEnabled(boolean enabled) {
                LabelButtonView.this.setEnabled(enabled);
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
            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setVisibility(boolean visible) {
                LabelButtonView.this.setVisibility(visible ? 0 : 8);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v19, types: [android.widget.TextView, com.urbanairship.android.layout.view.LabelButtonView] */
            /* JADX WARN: Type inference failed for: r1v24, types: [android.widget.TextView, com.urbanairship.android.layout.view.LabelButtonView] */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, android.graphics.drawable.Drawable] */
            /* JADX WARN: Type inference failed for: r2v7 */
            /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, com.urbanairship.android.layout.view.LabelButtonView] */
            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void onStateUpdated(@NotNull ThomasState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                ?? ResolveText = LabelButtonView.this.resolveText(state);
                if (!Intrinsics.areEqual((Object) ResolveText, objectRef.element)) {
                    ?? r1 = LabelButtonView.this;
                    LayoutUtils.applyLabelModel(r1, ((LabelButtonView) r1).model.getLabel(), ResolveText);
                    objectRef.element = ResolveText;
                }
                LabelInfo.ViewOverrides viewOverrides = ((LabelButtonInfo) LabelButtonView.this.model.getViewInfo()).getLabel().getViewOverrides();
                ?? drawable = 0;
                LabelInfo.IconStart iconStart = (LabelInfo.IconStart) state.resolveOptional(viewOverrides != null ? viewOverrides.getIconStart() : null, ((LabelButtonInfo) LabelButtonView.this.model.getViewInfo()).getLabel().getIconStart());
                if (iconStart instanceof LabelInfo.IconStart.Floating) {
                    drawable = ((LabelInfo.IconStart.Floating) iconStart).getIcon().getDrawable(context, LabelButtonView.this.isEnabled(), ViewExtensionsKt.isLayoutRtl(LabelButtonView.this) ? HorizontalPosition.END : HorizontalPosition.START);
                }
                if (drawable == 0 && objectRef2.element != 0) {
                    ?? r2 = LabelButtonView.this;
                    LayoutUtils.applyLabelModel(r2, ((LabelButtonView) r2).model.getLabel(), ResolveText);
                }
                objectRef2.element = drawable;
                if (drawable != 0) {
                    Context context2 = context;
                    ?? r7 = LabelButtonView.this;
                    int iSpToPx = (int) ResourceUtils.spToPx(context2, ((LabelButtonInfo) ((LabelButtonView) r7).model.getViewInfo()).getLabel().getTextAppearance().getFontSize());
                    drawable.setBounds(0, 0, (iconStart != null ? (int) ResourceUtils.spToPx(context2, iconStart.getSpace()) : 0) + iSpToPx, iSpToPx);
                    Image.CenteredImageSpan centeredImageSpan = new Image.CenteredImageSpan(drawable);
                    if (ViewExtensionsKt.isLayoutRtl(r7)) {
                        SpannableString spannableString = new SpannableString(((String) ResolveText) + ' ');
                        spannableString.setSpan(centeredImageSpan, spannableString.length() - 1, spannableString.length(), 33);
                        r7.setText(spannableString);
                        return;
                    }
                    SpannableString spannableString2 = new SpannableString(' ' + ((String) ResolveText));
                    spannableString2.setSpan(centeredImageSpan, 0, 1, 33);
                    r7.setText(spannableString2);
                }
            }

            @Override // com.urbanairship.android.layout.model.ButtonModel.Listener
            public void dismissSoftKeyboard() {
                LayoutUtils.dismissSoftKeyboard(LabelButtonView.this);
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0098  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setBackground(@Nullable Background old, @NotNull Background background) {
                Color color;
                Integer num;
                Intrinsics.checkNotNullParameter(background, "new");
                Border border = background.getBorder();
                Color color2 = background.getColor();
                int iResolve = LabelButtonView.this.model.getLabel().getViewInfo().getTextAppearance().getColor().resolve(context);
                int iResolve2 = color2 != null ? color2.resolve(context) : 0;
                int alphaComponent = ((LabelButtonInfo) LabelButtonView.this.model.getViewInfo()).getTapEffect() instanceof TapEffect.None ? 0 : ColorUtils.setAlphaComponent(iResolve, Math.round(Color.alpha(iResolve) * 0.2f));
                int iGenerateDisabledColor = LayoutUtils.generateDisabledColor(iResolve2);
                int iIntValue = (border == null || (num = border.strokeWidth) == null) ? 2 : num.intValue();
                int iResolve3 = (border == null || (color = border.strokeColor) == null) ? iResolve2 : color.resolve(context);
                int iGenerateDisabledColor2 = LayoutUtils.generateDisabledColor(iResolve3);
                ShapeAppearanceModel.Builder builder = ShapeAppearanceModel.builder();
                Intrinsics.checkNotNullExpressionValue(builder, "builder(...)");
                if (border != null) {
                    final Context context2 = context;
                    if (!border.applyToShape(builder, new Function1() { // from class: com.urbanairship.android.layout.view.LabelButtonView$2$setBackground$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final Integer invoke(int i) {
                            return Integer.valueOf((int) ResourceUtils.dpToPx(context2, i));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            return invoke(((Number) obj).intValue());
                        }
                    })) {
                        builder.setAllCorners(0, ResourceUtils.dpToPx(context, 0));
                    }
                } else {
                    builder.setAllCorners(0, ResourceUtils.dpToPx(context, 0));
                }
                LabelButtonView.this.setClipToOutline(true);
                LabelButtonView.this.setBackgroundTintList(new ColorStateListBuilder().add(iGenerateDisabledColor, -16842910).add(iResolve2).build());
                LabelButtonView.this.setRippleColor(ColorStateList.valueOf(alphaComponent));
                LabelButtonView.this.setStrokeWidth((int) ResourceUtils.dpToPx(context, iIntValue));
                LabelButtonView.this.setStrokeColor(new ColorStateListBuilder().add(iGenerateDisabledColor2, -16842910).add(iResolve3).build());
                LabelButtonView.this.setShapeAppearanceModel(builder.build());
                LabelButtonView.this.invalidate();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int strokeWidth = getStrokeWidth();
        boolean z = View.MeasureSpec.getMode(heightMeasureSpec) != 1073741824;
        boolean z2 = View.MeasureSpec.getMode(widthMeasureSpec) != 1073741824;
        if (z || z2) {
            int iDpToPx = (int) ResourceUtils.dpToPx(getContext(), 12);
            int i = (z2 ? iDpToPx : 0) + strokeWidth;
            int i2 = (z ? iDpToPx : 0) + strokeWidth;
            setPadding(i, i2, i, i2);
        } else {
            setPadding(strokeWidth, strokeWidth, strokeWidth, strokeWidth);
        }
        super/*android.view.View*/.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.urbanairship.android.layout.widget.TappableView
    @NotNull
    public Flow<Unit> taps() {
        return ViewExtensionsKt.debouncedClicks$default(this, 0L, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final String resolveText(ThomasState state) {
        LabelInfo.ViewOverrides viewOverrides = ((LabelButtonInfo) this.model.getViewInfo()).getLabel().getViewOverrides();
        String str = (String) state.resolveOptional(viewOverrides != null ? viewOverrides.getRef() : null, ((LabelButtonInfo) this.model.getViewInfo()).getLabel().getRef());
        LabelInfo.ViewOverrides viewOverrides2 = ((LabelButtonInfo) this.model.getViewInfo()).getLabel().getViewOverrides();
        Object objResolveRequired = state.resolveRequired(viewOverrides2 != null ? viewOverrides2.getText() : null, ((LabelButtonInfo) this.model.getViewInfo()).getLabel().getText());
        Intrinsics.checkNotNullExpressionValue(objResolveRequired, "resolveRequired(...)");
        String str2 = (String) objResolveRequired;
        if (str == null) {
            return str2;
        }
        String strNamedStringResource = UAStringUtil.namedStringResource(getContext(), str, str2);
        Intrinsics.checkNotNull(strNamedStringResource);
        return strNamedStringResource;
    }
}
