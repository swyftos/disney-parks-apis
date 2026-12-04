package com.urbanairship.android.layout.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.android.layout.info.LabelInfo;
import com.urbanairship.android.layout.model.Background;
import com.urbanairship.android.layout.model.BaseModel;
import com.urbanairship.android.layout.model.LabelModel;
import com.urbanairship.android.layout.property.HorizontalPosition;
import com.urbanairship.android.layout.property.Image;
import com.urbanairship.android.layout.util.LayoutUtils;
import com.urbanairship.android.layout.util.ResourceUtils;
import com.urbanairship.android.layout.util.StringExtensionsKt;
import com.urbanairship.android.layout.util.ViewExtensionsKt;
import com.urbanairship.util.UAStringUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/urbanairship/android/layout/view/LabelView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lcom/urbanairship/android/layout/view/BaseView;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", TCEventPropertiesNames.TCD_MODEL, "Lcom/urbanairship/android/layout/model/LabelModel;", "(Landroid/content/Context;Lcom/urbanairship/android/layout/model/LabelModel;)V", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LabelView extends AppCompatTextView implements BaseView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LabelView(@NotNull final Context context, @NotNull final LabelModel labelModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, TCEventPropertiesNames.TCE_CONTEXT);
        Intrinsics.checkNotNullParameter(labelModel, TCEventPropertiesNames.TCD_MODEL);
        LayoutUtils.applyLabelModel(this, labelModel, labelModel.getViewInfo().getText());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = labelModel.getViewInfo().getText();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        StringExtensionsKt.ifNotEmpty(labelModel.contentDescription(context), new Function1() { // from class: com.urbanairship.android.layout.view.LabelView.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                LabelView.this.setContentDescription(str);
            }
        });
        if (Intrinsics.areEqual(labelModel.getViewInfo().getAccessibilityHidden(), Boolean.TRUE)) {
            setImportantForAccessibility(2);
        }
        LabelInfo.AccessibilityRole accessibilityRole = labelModel.getViewInfo().getAccessibilityRole();
        ViewCompat.setAccessibilityHeading(this, (accessibilityRole != null ? accessibilityRole.getType() : null) == LabelInfo.AccessibilityRoleType.HEADING);
        setClickable(false);
        labelModel.setListener$urbanairship_layout_release(new BaseModel.Listener() { // from class: com.urbanairship.android.layout.view.LabelView.2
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
                LabelView.this.setVisibility(visible ? 0 : 8);
            }

            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void onStateUpdated(@NotNull ThomasState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                String strResolveText = resolveText(state);
                if (!Intrinsics.areEqual(strResolveText, objectRef.element)) {
                    LayoutUtils.applyLabelModel(LabelView.this, labelModel, strResolveText);
                    objectRef.element = strResolveText;
                }
                LabelInfo.ViewOverrides viewOverrides = labelModel.getViewInfo().getViewOverrides();
                Drawable drawable = null;
                LabelInfo.IconStart iconStart = (LabelInfo.IconStart) state.resolveOptional(viewOverrides != null ? viewOverrides.getIconStart() : null, labelModel.getViewInfo().getIconStart());
                if (iconStart instanceof LabelInfo.IconStart.Floating) {
                    drawable = ((LabelInfo.IconStart.Floating) iconStart).getIcon().getDrawable(context, LabelView.this.isEnabled(), ViewExtensionsKt.isLayoutRtl(LabelView.this) ? HorizontalPosition.END : HorizontalPosition.START);
                }
                if (drawable == null && objectRef2.element != null) {
                    LayoutUtils.applyLabelModel(LabelView.this, labelModel, strResolveText);
                }
                objectRef2.element = drawable;
                if (drawable != null) {
                    Context context2 = context;
                    LabelModel labelModel2 = labelModel;
                    AppCompatTextView appCompatTextView = LabelView.this;
                    int iSpToPx = (int) ResourceUtils.spToPx(context2, labelModel2.getViewInfo().getTextAppearance().getFontSize());
                    drawable.setBounds(0, 0, (iconStart != null ? (int) ResourceUtils.spToPx(context2, iconStart.getSpace()) : 0) + iSpToPx, iSpToPx);
                    Image.CenteredImageSpan centeredImageSpan = new Image.CenteredImageSpan(drawable);
                    if (ViewExtensionsKt.isLayoutRtl(appCompatTextView)) {
                        SpannableString spannableString = new SpannableString(strResolveText + ' ');
                        spannableString.setSpan(centeredImageSpan, spannableString.length() - 1, spannableString.length(), 33);
                        appCompatTextView.setText(spannableString);
                        return;
                    }
                    SpannableString spannableString2 = new SpannableString(' ' + strResolveText);
                    spannableString2.setSpan(centeredImageSpan, 0, 1, 33);
                    appCompatTextView.setText(spannableString2);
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
            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setEnabled(boolean enabled) {
                LabelView.this.setEnabled(enabled);
            }

            @Override // com.urbanairship.android.layout.model.BaseModel.Listener
            public void setBackground(@Nullable Background old, @NotNull Background background) {
                Intrinsics.checkNotNullParameter(background, "new");
                LayoutUtils.updateBackground(LabelView.this, old, background);
            }

            private final String resolveText(ThomasState state) {
                LabelInfo.ViewOverrides viewOverrides = labelModel.getViewInfo().getViewOverrides();
                String str = (String) state.resolveOptional(viewOverrides != null ? viewOverrides.getRef() : null, labelModel.getViewInfo().getRef());
                LabelInfo.ViewOverrides viewOverrides2 = labelModel.getViewInfo().getViewOverrides();
                Object objResolveRequired = state.resolveRequired(viewOverrides2 != null ? viewOverrides2.getText() : null, labelModel.getViewInfo().getText());
                Intrinsics.checkNotNullExpressionValue(objResolveRequired, "resolveRequired(...)");
                String str2 = (String) objResolveRequired;
                if (str == null) {
                    return str2;
                }
                String strNamedStringResource = UAStringUtil.namedStringResource(LabelView.this.getContext(), str, str2);
                Intrinsics.checkNotNull(strNamedStringResource);
                return strNamedStringResource;
            }
        });
    }
}
