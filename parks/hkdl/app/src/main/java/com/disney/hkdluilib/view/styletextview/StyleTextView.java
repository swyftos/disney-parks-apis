package com.disney.hkdluilib.view.styletextview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.a;
import com.disney.hkdluilib.utils.ContextExtKt;
import com.disney.hkdluilib.view.styletextview.StyleTextView;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import h4.h;
import j70.c;
import j70.d;
import j70.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdluilib/view/styletextview/StyleTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setStyleTextColor", "", "fontColorRes", "setStyleTextFontType", "fontStyleRes", "setStyleTextSize", "fontSizeRes", "setStyleTextFontWeight", "fontWeight", "bind", "displayModel", "Lcom/disney/hkdluilib/view/styletextview/StyleTextViewDisplayModel;", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StyleTextView extends AppCompatTextView {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setStyleTextColor(int fontColorRes) {
        Object objListOf;
        List listListOf;
        try {
            Result.Companion companion = Result.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ContextExtKt.isArrayRes(fontColorRes, context)) {
                TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(fontColorRes);
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
                listListOf = new ArrayList();
                int length = typedArrayObtainTypedArray.length();
                for (int i = 0; i < length; i++) {
                    listListOf.add(Integer.valueOf(typedArrayObtainTypedArray.getColor(i, 0)));
                }
                typedArrayObtainTypedArray.recycle();
            } else {
                listListOf = CollectionsKt.listOf(Integer.valueOf(a.getColor(getContext(), fontColorRes)));
            }
            objListOf = Result.constructor-impl(listListOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objListOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objListOf) != null) {
            objListOf = CollectionsKt.listOf(Integer.valueOf(a.getColor(getContext(), c.hyperion_cool_gray_700)));
        }
        final List list = (List) objListOf;
        post(new Runnable() { // from class: gm.a
            @Override // java.lang.Runnable
            public final void run() {
                StyleTextView.setStyleTextColor$lambda$2(list, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setStyleTextColor$lambda$2(List list, StyleTextView styleTextView) {
        if (list.size() >= 2) {
            float fMeasureText = styleTextView.getPaint().measureText(styleTextView.getText().toString());
            float width = styleTextView.getWidth();
            styleTextView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, fMeasureText > width ? width : fMeasureText, 0.0f, CollectionsKt.toIntArray(list), (float[]) null, Shader.TileMode.CLAMP));
            styleTextView.invalidate();
            return;
        }
        styleTextView.getPaint().setShader(null);
        Integer num = (Integer) CollectionsKt.firstOrNull(list);
        if (num != null) {
            styleTextView.setTextColor(num.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setStyleTextFontType(int fontStyleRes) {
        Object objH;
        try {
            Result.Companion companion = Result.Companion;
            objH = Result.constructor-impl(h.h(getContext(), fontStyleRes));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objH = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objH) != null) {
            objH = h.h(getContext(), f.twdc_font_light);
        }
        setTypeface((Typeface) objH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setStyleTextFontWeight(int fontWeight) {
        setTypeface(getTypeface(), fontWeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setStyleTextSize(int fontSizeRes) {
        Object objValueOf;
        try {
            Result.Companion companion = Result.Companion;
            objValueOf = Result.constructor-impl(Float.valueOf(getResources().getDimension(fontSizeRes)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objValueOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objValueOf) != null) {
            objValueOf = Float.valueOf(getResources().getDimension(d.font_size_16));
        }
        setTextSize(0, ((Number) objValueOf).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bind(StyleTextViewDisplayModel displayModel) {
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        setText(displayModel.getText());
        setContentDescription(displayModel.getContentDescriptionValue());
        setStyleTextColor(displayModel.getFontColorRes());
        setStyleTextSize(displayModel.getFontSizeRes());
        setStyleTextFontType(displayModel.getFontStyleRes());
        setStyleTextFontWeight(displayModel.getFontWeight());
        Integer maxLines = displayModel.getMaxLines();
        if (maxLines != null) {
            setMaxLines(maxLines.intValue());
            TextUtils.TruncateAt ellipsize = displayModel.getEllipsize();
            if (ellipsize == null) {
                ellipsize = TextUtils.TruncateAt.END;
            }
            setEllipsize(ellipsize);
        }
        setGravity(displayModel.getGravity());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public StyleTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        setImportantForAccessibility(1);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    public /* synthetic */ StyleTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
