package com.disney.hkdluilib.view.imagestyletextlayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.hkdluilib.databinding.ViewImageStyleTextBinding;
import com.disney.hkdluilib.view.styletextview.StyleTextViewDisplayModel;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import j70.d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewImageStyleTextBinding;", "setImageSize", "", "widthRes", "heightRes", "bind", "displayModel", "Lcom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayoutDisplayModel;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageStyleTextLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageStyleTextLayout.kt\ncom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayout\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,68:1\n257#2,2:69\n257#2,2:71\n*S KotlinDebug\n*F\n+ 1 ImageStyleTextLayout.kt\ncom/disney/hkdluilib/view/imagestyletextlayout/ImageStyleTextLayout\n*L\n61#1:69,2\n62#1:71,2\n*E\n"})
public final class ImageStyleTextLayout extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewImageStyleTextBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageStyleTextLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setImageSize(int widthRes, int heightRes) {
        Object objValueOf;
        Object objValueOf2;
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(widthRes)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Integer.valueOf(getResources().getDimensionPixelSize(d.margin_normal));
        }
        int iIntValue = ((Number) objValueOf).intValue();
        try {
            objValueOf2 = Result.constructor-impl(Integer.valueOf(getResources().getDimensionPixelSize(heightRes)));
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            objValueOf2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.exceptionOrNull-impl(objValueOf2) != null) {
            objValueOf2 = Integer.valueOf(getResources().getDimensionPixelSize(d.margin_normal));
        }
        int iIntValue2 = ((Number) objValueOf2).intValue();
        ImageView imageView = this.binding.image;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).width = iIntValue;
        ((ViewGroup.MarginLayoutParams) bVar).height = iIntValue2;
        imageView.setLayoutParams(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public final void bind(ImageStyleTextLayoutDisplayModel displayModel) {
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        setImportantForAccessibility(1);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setContentDescription(displayModel.getContentDescriptionValue());
        setImageSize(displayModel.getImageWidthRes(), displayModel.getImageHeightRes());
        if (displayModel.getImage() != null) {
            try {
                Result.Companion companion = Result.Companion;
                this.binding.image.setImageDrawable(displayModel.getImage());
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.binding.styleText.bind(new StyleTextViewDisplayModel(null, null, displayModel.getText(), displayModel.getFontColorRes(), displayModel.getFontStyleRes(), displayModel.getFontSizeRes(), 0, displayModel.getTextGravity(), displayModel.getMaxLines(), displayModel.getEllipsize(), 67, null));
        AppCompatTextView appCompatTextView = this.binding.styleText;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "styleText");
        CharSequence text = displayModel.getText();
        appCompatTextView.setVisibility(!(text == null || StringsKt.isBlank(text)) ? 0 : 8);
        ImageView imageView = this.binding.image;
        Intrinsics.checkNotNullExpressionValue(imageView, HKDLProfileWebServices.WEB_MESSAGE_PARAM_IMAGE);
        imageView.setVisibility(displayModel.getImage() != null ? 0 : 8);
        AppCompatTextView appCompatTextView2 = this.binding.styleText;
        ViewGroup.LayoutParams layoutParams = appCompatTextView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        ((ViewGroup.MarginLayoutParams) bVar).leftMargin = displayModel.getImage() != null ? getResources().getDimensionPixelSize(d.margin_5) : 0;
        appCompatTextView2.setLayoutParams(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageStyleTextLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ImageStyleTextLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewImageStyleTextBinding viewImageStyleTextBindingInflate = ViewImageStyleTextBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewImageStyleTextBindingInflate, "inflate(...)");
        this.binding = viewImageStyleTextBindingInflate;
    }

    public /* synthetic */ ImageStyleTextLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
