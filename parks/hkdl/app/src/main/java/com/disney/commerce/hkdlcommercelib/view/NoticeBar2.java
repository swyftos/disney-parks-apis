package com.disney.commerce.hkdlcommercelib.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewNoticeBarBinding;
import h4.h;
import j70.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ1\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\r0\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/NoticeBar2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", C4Constants.LogDomain.DEFAULT, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/hkdluilib/databinding/ViewNoticeBarBinding;", "bind", C4Constants.LogDomain.DEFAULT, "displayModel", "Lcom/disney/commerce/hkdlcommercelib/view/NoticeBarDisplayModel2;", "onClickShowText", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "Lkotlin/ParameterName;", "name", MethodChannelParams.ID, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nNoticeBar2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoticeBar2.kt\ncom/disney/commerce/hkdlcommercelib/view/NoticeBar2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,219:1\n257#2,2:220\n257#2,2:222\n257#2,2:224\n257#2,2:226\n*S KotlinDebug\n*F\n+ 1 NoticeBar2.kt\ncom/disney/commerce/hkdlcommercelib/view/NoticeBar2\n*L\n53#1:220,2\n95#1:222,2\n133#1:224,2\n184#1:226,2\n*E\n"})
public final class NoticeBar2 extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewNoticeBarBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NoticeBar2(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$3$6(Function1 function1, NoticeBarDisplayModel2 noticeBarDisplayModel2, View view) {
        function1.invoke(noticeBarDisplayModel2.getId());
    }

    public final void bind(final NoticeBarDisplayModel2 displayModel, final Function1<? super String, Unit> onClickShowText) {
        Object objValueOf;
        Object objF;
        Object objValueOf2;
        Object objH;
        Object objValueOf3;
        Object objValueOf4;
        Object objH2;
        Object objValueOf5;
        Object objValueOf6;
        Object objValueOf7;
        Object objH3;
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        Intrinsics.checkNotNullParameter(onClickShowText, "onClickShowText");
        ConstraintLayout constraintLayout = this.binding.container;
        constraintLayout.setContentDescription(displayModel.getContainerContentDescriptionValue());
        if (displayModel.getBackgroundColorRes() != null) {
            try {
                Result.Companion companion = Result.Companion;
                objValueOf = Result.constructor-impl(Integer.valueOf(androidx.core.content.a.getColor(constraintLayout.getContext(), displayModel.getBackgroundColorRes().intValue())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(objValueOf) != null) {
                objValueOf = Integer.valueOf(androidx.core.content.a.getColor(constraintLayout.getContext(), j70.c.white));
            }
            constraintLayout.setBackgroundColor(((Number) objValueOf).intValue());
        }
        TextView textView = this.binding.title;
        textView.setContentDescription(displayModel.getTitleContentDescriptionValue());
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(!StringsKt.isBlank(displayModel.getTitle()) ? 0 : 8);
        if (!StringsKt.isBlank(displayModel.getTitle())) {
            textView.setText(displayModel.getTitle());
            try {
                Result.Companion companion3 = Result.Companion;
                objValueOf6 = Result.constructor-impl(Float.valueOf(textView.getResources().getDimension(displayModel.getTitleFontSizeRes())));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                objValueOf6 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.exceptionOrNull-impl(objValueOf6) != null) {
                objValueOf6 = Float.valueOf(textView.getResources().getDimension(j70.d.font_size_16));
            }
            textView.setTextSize(0, ((Number) objValueOf6).floatValue());
            try {
                objValueOf7 = Result.constructor-impl(Integer.valueOf(androidx.core.content.a.getColor(textView.getContext(), displayModel.getTitleFontColorRes())));
            } catch (Throwable th3) {
                Result.Companion companion5 = Result.Companion;
                objValueOf7 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.exceptionOrNull-impl(objValueOf7) != null) {
                objValueOf7 = Integer.valueOf(androidx.core.content.a.getColor(textView.getContext(), j70.c.hyperion_slate_900));
            }
            textView.setTextColor(((Number) objValueOf7).intValue());
            try {
                objH3 = Result.constructor-impl(h.h(textView.getContext(), displayModel.getTitleFontTypeRes()));
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.Companion;
                objH3 = Result.constructor-impl(ResultKt.createFailure(th4));
            }
            if (Result.exceptionOrNull-impl(objH3) != null) {
                objH3 = h.h(textView.getContext(), f.twdc_font_medium);
            }
            textView.setTypeface((Typeface) objH3);
        }
        TextView textView2 = this.binding.description;
        if (displayModel.getDescription() != null) {
            textView2.setContentDescription(displayModel.getDescriptionContentDescriptionValue());
            Intrinsics.checkNotNull(textView2);
            textView2.setVisibility(displayModel.isDescriptionVisible() ? 0 : 8);
            textView2.setText(displayModel.getDescription());
            try {
                Result.Companion companion7 = Result.Companion;
                objValueOf4 = Result.constructor-impl(Float.valueOf(textView2.getResources().getDimension(displayModel.getDescriptionFontSizeRes())));
            } catch (Throwable th5) {
                Result.Companion companion8 = Result.Companion;
                objValueOf4 = Result.constructor-impl(ResultKt.createFailure(th5));
            }
            if (Result.exceptionOrNull-impl(objValueOf4) != null) {
                objValueOf4 = Float.valueOf(textView2.getResources().getDimension(j70.d.font_size_16));
            }
            textView2.setTextSize(0, ((Number) objValueOf4).floatValue());
            try {
                objH2 = Result.constructor-impl(h.h(textView2.getContext(), displayModel.getDescriptionFontTypeRes()));
            } catch (Throwable th6) {
                Result.Companion companion9 = Result.Companion;
                objH2 = Result.constructor-impl(ResultKt.createFailure(th6));
            }
            if (Result.exceptionOrNull-impl(objH2) != null) {
                objH2 = h.h(textView2.getContext(), f.twdc_font_light);
            }
            textView2.setTypeface((Typeface) objH2);
            try {
                objValueOf5 = Result.constructor-impl(Integer.valueOf(androidx.core.content.a.getColor(textView2.getContext(), displayModel.getDescriptionFontColorRes())));
            } catch (Throwable th7) {
                Result.Companion companion10 = Result.Companion;
                objValueOf5 = Result.constructor-impl(ResultKt.createFailure(th7));
            }
            if (Result.exceptionOrNull-impl(objValueOf5) != null) {
                objValueOf5 = Integer.valueOf(androidx.core.content.a.getColor(textView2.getContext(), j70.c.hyperion_slate_900));
            }
            textView2.setTextColor(((Number) objValueOf5).intValue());
        }
        TextView textView3 = this.binding.show;
        Intrinsics.checkNotNull(textView3);
        CharSequence description = displayModel.getDescription();
        textView3.setVisibility(description != null && (StringsKt.isBlank(description) ^ true) && displayModel.getShowMoreText() != null && displayModel.getShowLessText() != null ? 0 : 8);
        if (displayModel.getShowMoreText() != null) {
            textView3.setContentDescription(displayModel.getShowMoreContentDescriptionValue());
            textView3.setText(displayModel.isDescriptionVisible() ? displayModel.getShowLessText() : displayModel.getShowMoreText());
            try {
                Result.Companion companion11 = Result.Companion;
                objValueOf2 = Result.constructor-impl(Float.valueOf(textView3.getResources().getDimension(displayModel.getShowTextFontSizeRes())));
            } catch (Throwable th8) {
                Result.Companion companion12 = Result.Companion;
                objValueOf2 = Result.constructor-impl(ResultKt.createFailure(th8));
            }
            if (Result.exceptionOrNull-impl(objValueOf2) != null) {
                objValueOf2 = Float.valueOf(textView3.getResources().getDimension(j70.d.font_size_16));
            }
            textView3.setTextSize(0, ((Number) objValueOf2).floatValue());
            try {
                objH = Result.constructor-impl(h.h(textView3.getContext(), displayModel.getShowTextFontTypeRes()));
            } catch (Throwable th9) {
                Result.Companion companion13 = Result.Companion;
                objH = Result.constructor-impl(ResultKt.createFailure(th9));
            }
            if (Result.exceptionOrNull-impl(objH) != null) {
                objH = h.h(textView3.getContext(), f.twdc_font_heavy);
            }
            textView3.setTypeface((Typeface) objH);
            try {
                objValueOf3 = Result.constructor-impl(Integer.valueOf(androidx.core.content.a.getColor(textView3.getContext(), displayModel.getShowTextFontColorRes())));
            } catch (Throwable th10) {
                Result.Companion companion14 = Result.Companion;
                objValueOf3 = Result.constructor-impl(ResultKt.createFailure(th10));
            }
            if (Result.exceptionOrNull-impl(objValueOf3) != null) {
                objValueOf3 = Integer.valueOf(androidx.core.content.a.getColor(textView3.getContext(), j70.c.hyperion_blue_700));
            }
            textView3.setTextColor(((Number) objValueOf3).intValue());
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.commerce.hkdlcommercelib.view.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NoticeBar2.bind$lambda$3$6(onClickShowText, displayModel, view);
                }
            });
        }
        ImageView imageView = this.binding.icon;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(displayModel.getIcon() != null ? 0 : 8);
        if (displayModel.getIcon() != null) {
            com.bumptech.glide.b.u(imageView).k(displayModel.getIcon()).e0(j70.e.mtrl_ic_cancel).O0(this.binding.icon);
        }
        ConstraintLayout constraintLayout2 = this.binding.iconContainer;
        if (displayModel.getIconBackgroundColorRes() != null) {
            try {
                Result.Companion companion15 = Result.Companion;
                Drawable drawableF = h.f(constraintLayout2.getResources(), R.drawable.rounded_corner_12dp, (Resources.Theme) null);
                if (drawableF != null) {
                    drawableF.setTint(h.d(constraintLayout2.getResources(), displayModel.getIconBackgroundColorRes().intValue(), (Resources.Theme) null));
                } else {
                    drawableF = null;
                }
                objF = Result.constructor-impl(drawableF);
            } catch (Throwable th11) {
                Result.Companion companion16 = Result.Companion;
                objF = Result.constructor-impl(ResultKt.createFailure(th11));
            }
            if (Result.exceptionOrNull-impl(objF) != null) {
                objF = h.f(constraintLayout2.getResources(), R.drawable.rounded_corner_12dp, (Resources.Theme) null);
            }
            Drawable drawable = (Drawable) objF;
            if (drawable != null) {
                constraintLayout2.setBackground(drawable);
            }
        }
        constraintLayout2.setContentDescription(displayModel.getIconContentDescriptionValue());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NoticeBar2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public NoticeBar2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewNoticeBarBinding viewNoticeBarBindingInflate = ViewNoticeBarBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewNoticeBarBindingInflate, "inflate(...)");
        this.binding = viewNoticeBarBindingInflate;
    }

    public /* synthetic */ NoticeBar2(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
