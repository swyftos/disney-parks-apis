package com.disney.hkdluilib.view.noticebar;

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
import androidx.core.content.a;
import com.bumptech.glide.b;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.databinding.ViewNoticeBarBinding;
import com.disney.hkdluilib.view.noticebar.NoticeBar;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import h4.h;
import j70.c;
import j70.d;
import j70.e;
import j70.f;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/hkdluilib/view/noticebar/NoticeBar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isDescriptionShown", "", "binding", "Lcom/disney/hkdluilib/databinding/ViewNoticeBarBinding;", "bind", "", "displayModel", "Lcom/disney/hkdluilib/view/noticebar/NoticeBarDisplayModel;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNoticeBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoticeBar.kt\ncom/disney/hkdluilib/view/noticebar/NoticeBar\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,246:1\n257#2,2:247\n257#2,2:249\n257#2,2:251\n257#2,2:253\n257#2,2:255\n*S KotlinDebug\n*F\n+ 1 NoticeBar.kt\ncom/disney/hkdluilib/view/noticebar/NoticeBar\n*L\n70#1:247,2\n112#1:249,2\n153#1:251,2\n211#1:253,2\n203#1:255,2\n*E\n"})
public final class NoticeBar extends ConstraintLayout {
    public static final int $stable = 8;
    private ViewNoticeBarBinding binding;
    private boolean isDescriptionShown;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NoticeBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$3$6(NoticeBarDisplayModel noticeBarDisplayModel, NoticeBar noticeBar, TextView textView, View view) {
        CharSequence showMoreText;
        if (noticeBarDisplayModel.getDescription() == null) {
            return;
        }
        boolean z = noticeBar.isDescriptionShown;
        noticeBar.isDescriptionShown = !z;
        TextView textView2 = noticeBar.binding.show;
        if (z) {
            textView.setContentDescription(noticeBarDisplayModel.getShowMoreContentDescriptionValue());
            showMoreText = noticeBarDisplayModel.getShowMoreText();
        } else {
            textView.setContentDescription(noticeBarDisplayModel.getShowLessContentDescriptionValue());
            showMoreText = noticeBarDisplayModel.getShowLessText();
        }
        textView2.setText(showMoreText);
        TextView textView3 = noticeBar.binding.description;
        Intrinsics.checkNotNullExpressionValue(textView3, ResortConfigurationModel.MB_DESC_KEY);
        textView3.setVisibility(noticeBar.isDescriptionShown ? 0 : 8);
    }

    public final void bind(final NoticeBarDisplayModel displayModel) {
        Object objValueOf;
        Object objF;
        Object objValueOf2;
        Object objH;
        Object objValueOf3;
        CharSequence showMoreText;
        Object objValueOf4;
        Object objH2;
        Object objValueOf5;
        Object objValueOf6;
        Object objValueOf7;
        Object objH3;
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        ConstraintLayout constraintLayout = this.binding.container;
        constraintLayout.setContentDescription(displayModel.getContainerContentDescriptionValue());
        if (displayModel.getBackgroundColorRes() != null) {
            try {
                Result.Companion companion = Result.Companion;
                objValueOf = Result.constructor-impl(Integer.valueOf(a.getColor(constraintLayout.getContext(), displayModel.getBackgroundColorRes().intValue())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(objValueOf) != null) {
                objValueOf = Integer.valueOf(a.getColor(constraintLayout.getContext(), c.white));
            }
            constraintLayout.setBackgroundColor(((Number) objValueOf).intValue());
        }
        TextView textView = this.binding.title;
        textView.setContentDescription(displayModel.getTitleContentDescriptionValue());
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(displayModel.getTitle() != null ? 0 : 8);
        if (displayModel.getTitle() != null) {
            textView.setText(displayModel.getTitle());
            try {
                Result.Companion companion3 = Result.Companion;
                objValueOf6 = Result.constructor-impl(Float.valueOf(textView.getResources().getDimension(displayModel.getTitleFontSizeRes())));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                objValueOf6 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.exceptionOrNull-impl(objValueOf6) != null) {
                objValueOf6 = Float.valueOf(textView.getResources().getDimension(d.font_size_16));
            }
            textView.setTextSize(0, ((Number) objValueOf6).floatValue());
            try {
                objValueOf7 = Result.constructor-impl(Integer.valueOf(a.getColor(textView.getContext(), displayModel.getTitleFontColorRes())));
            } catch (Throwable th3) {
                Result.Companion companion5 = Result.Companion;
                objValueOf7 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.exceptionOrNull-impl(objValueOf7) != null) {
                objValueOf7 = Integer.valueOf(a.getColor(textView.getContext(), c.hyperion_slate_900));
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
            CharSequence showLessText = displayModel.getShowLessText();
            textView2.setVisibility((showLessText == null || StringsKt.isBlank(showLessText)) && (((showMoreText = displayModel.getShowMoreText()) == null || StringsKt.isBlank(showMoreText)) && !StringsKt.isBlank(displayModel.getDescription())) ? 0 : 8);
            textView2.setText(displayModel.getDescription());
            try {
                Result.Companion companion7 = Result.Companion;
                objValueOf4 = Result.constructor-impl(Float.valueOf(textView2.getResources().getDimension(displayModel.getDescriptionFontSizeRes())));
            } catch (Throwable th5) {
                Result.Companion companion8 = Result.Companion;
                objValueOf4 = Result.constructor-impl(ResultKt.createFailure(th5));
            }
            if (Result.exceptionOrNull-impl(objValueOf4) != null) {
                objValueOf4 = Float.valueOf(textView2.getResources().getDimension(d.font_size_16));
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
                objValueOf5 = Result.constructor-impl(Integer.valueOf(a.getColor(textView2.getContext(), displayModel.getDescriptionFontColorRes())));
            } catch (Throwable th7) {
                Result.Companion companion10 = Result.Companion;
                objValueOf5 = Result.constructor-impl(ResultKt.createFailure(th7));
            }
            if (Result.exceptionOrNull-impl(objValueOf5) != null) {
                objValueOf5 = Integer.valueOf(a.getColor(textView2.getContext(), c.hyperion_slate_900));
            }
            textView2.setTextColor(((Number) objValueOf5).intValue());
        }
        final TextView textView3 = this.binding.show;
        Intrinsics.checkNotNull(textView3);
        CharSequence description = displayModel.getDescription();
        textView3.setVisibility(description != null && (StringsKt.isBlank(description) ^ true) && displayModel.getShowMoreText() != null && displayModel.getShowLessText() != null ? 0 : 8);
        if (displayModel.getShowMoreText() != null) {
            textView3.setContentDescription(displayModel.getShowMoreContentDescriptionValue());
            textView3.setText(displayModel.getShowMoreText());
            try {
                Result.Companion companion11 = Result.Companion;
                objValueOf2 = Result.constructor-impl(Float.valueOf(textView3.getResources().getDimension(displayModel.getShowTextFontSizeRes())));
            } catch (Throwable th8) {
                Result.Companion companion12 = Result.Companion;
                objValueOf2 = Result.constructor-impl(ResultKt.createFailure(th8));
            }
            if (Result.exceptionOrNull-impl(objValueOf2) != null) {
                objValueOf2 = Float.valueOf(textView3.getResources().getDimension(d.font_size_16));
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
                objValueOf3 = Result.constructor-impl(Integer.valueOf(a.getColor(textView3.getContext(), displayModel.getShowTextFontColorRes())));
            } catch (Throwable th10) {
                Result.Companion companion14 = Result.Companion;
                objValueOf3 = Result.constructor-impl(ResultKt.createFailure(th10));
            }
            if (Result.exceptionOrNull-impl(objValueOf3) != null) {
                objValueOf3 = Integer.valueOf(a.getColor(textView3.getContext(), c.hyperion_blue_700));
            }
            textView3.setTextColor(((Number) objValueOf3).intValue());
            textView3.setOnClickListener(new View.OnClickListener() { // from class: cm.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NoticeBar.bind$lambda$3$6(displayModel, this, textView3, view);
                }
            });
        }
        ImageView imageView = this.binding.icon;
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(displayModel.getIcon() != null ? 0 : 8);
        if (displayModel.getIcon() != null) {
            b.u(imageView).k(displayModel.getIcon()).e0(e.mtrl_ic_cancel).O0(this.binding.icon);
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
    public NoticeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public NoticeBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ViewNoticeBarBinding viewNoticeBarBindingInflate = ViewNoticeBarBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(viewNoticeBarBindingInflate, "inflate(...)");
        this.binding = viewNoticeBarBindingInflate;
    }

    public /* synthetic */ NoticeBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
