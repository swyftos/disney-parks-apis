package co.ujet.android.ui.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.MetricAffectingSpan;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.FontStyle;
import co.ujet.android.ui.R;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StyleUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001VB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000fJ9\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0016\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001dJX\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010(J8\u0010)\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u001fJ2\u0010,\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010!\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010-\u001a\u00020\u001dJ\u0012\u0010.\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010\u0007H\u0002J.\u00100\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u00101\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J.\u00100\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u0018\u00102\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u0007J\u0018\u00104\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u0007J\"\u00105\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\b\u00103\u001a\u0004\u0018\u00010\u00072\u0006\u00106\u001a\u00020\u0007H\u0002J)\u00107\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0002\u00108J.\u00109\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u00101\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J,\u00109\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#J>\u0010:\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010>\u001a\u00020\u00042\b\b\u0002\u0010?\u001a\u00020\u001fJ\u0018\u0010@\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020A2\b\b\u0001\u0010B\u001a\u00020\u0004J,\u0010C\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u00101\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#J,\u0010C\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#J,\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020<2\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#J,\u0010C\u001a\u00020\n2\u0006\u0010E\u001a\u00020F2\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#J,\u0010C\u001a\u00020\n2\u0006\u0010G\u001a\u00020H2\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#J,\u0010C\u001a\u00020\n2\u0006\u0010I\u001a\u00020J2\b\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010#J,\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010O2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ,\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010P\u001a\u00020A2\b\u0010N\u001a\u0004\u0018\u00010O2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ,\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010E\u001a\u00020F2\b\u0010N\u001a\u0004\u0018\u00010O2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJO\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010E\u001a\u00020F2\b\u0010Q\u001a\u0004\u0018\u00010\u00072\b\u0010R\u001a\u0004\u0018\u00010\u00072\b\u0010S\u001a\u0004\u0018\u00010\u00042\b\u0010T\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010UJ,\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010G\u001a\u00020H2\b\u0010N\u001a\u0004\u0018\u00010O2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ,\u0010K\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010I\u001a\u00020J2\b\u0010N\u001a\u0004\u0018\u00010O2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lco/ujet/android/ui/util/StyleUtil;", "", "()V", "RESOURCE_NOT_FOUND", "", "cachedColorResIds", "", "", "cachedDrawableResIds", "applyAvatarBorderColor", "", "ujetStyle", "Lco/ujet/android/ui/style/UjetStyle;", "borderColor", "view", "Landroid/view/View;", "applyBorderWidthToDefaultStyle", "context", "Landroid/content/Context;", "borderWidth", "defaultBorderColor", "drawable", "Landroid/graphics/drawable/GradientDrawable;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Integer;ILandroid/graphics/drawable/GradientDrawable;)V", "applyCornerRadiusToDefaultStyle", "cornerRadius", "applyCornerRadiusToImageView", MessagingConstants.ContentCard.UIKeys.IMAGE, "Lcom/google/android/material/imageview/ShapeableImageView;", "", "applyDefaultStyle", "", "containerLayout", "backgroundColor", "borderStyle", "Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;", AnalyticsConstants.APP_STATE_BACKGROUND, "Landroid/graphics/drawable/Drawable;", "backgroundColorFilter", "layoutParams", "Landroid/view/ViewGroup$LayoutParams;", "applyPaddingToCardLayout", "cardLayout", "imageNotAvailable", "createBorderedBackground", "borderRadius", "extractFontStyle", MessagingConstants.ContentCard.UIKeys.STYLE, "getBackgroundDrawable", "backgroundColorRes", "getColorResIdByName", "resIdName", "getDrawableResIdByName", "getResIdByName", "resType", "getTextPaddingWithInBorder", "(Landroid/content/Context;Ljava/lang/String;Lco/ujet/android/modulemanager/common/ui/domain/BorderStyle;)Ljava/lang/Integer;", "isBackgroundStyleAvailable", "setButtonImageOfDefault", "button", "Landroid/widget/ImageView;", "drawableResName", "defaultIconResId", "applyChatStyle", "setCursorColor", "Landroid/widget/EditText;", "color", "updateBackgroundStyle", "imageView", "textView", "Landroid/widget/TextView;", "fancyButton", "Lco/ujet/android/ui/button/FancyButton;", "materialButton", "Lcom/google/android/material/button/MaterialButton;", "updateFontStyle", "menuItem", "Landroid/view/MenuItem;", "font", "Lco/ujet/android/modulemanager/common/ui/domain/FontStyle;", "editText", "fontStyle", "fontFamily", "fontSize", "fontColor", "(Landroid/content/Context;Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lco/ujet/android/ui/style/UjetStyle;)V", "CustomTypefaceSpan", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleUtil.kt\nco/ujet/android/ui/util/StyleUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n1#2:445\n*E\n"})
public final class StyleUtil {
    public static final int RESOURCE_NOT_FOUND = 0;
    public static final StyleUtil INSTANCE = new StyleUtil();
    private static final Map<String, Integer> cachedColorResIds = new LinkedHashMap();
    private static final Map<String, Integer> cachedDrawableResIds = new LinkedHashMap();

    private StyleUtil() {
    }

    public static /* synthetic */ void updateFontStyle$default(StyleUtil styleUtil, Context context, TextView textView, FontStyle fontStyle, UjetStyle ujetStyle, int i, Object obj) {
        if ((i & 8) != 0) {
            ujetStyle = null;
        }
        styleUtil.updateFontStyle(context, textView, fontStyle, ujetStyle);
    }

    public final void updateFontStyle(Context context, TextView textView, FontStyle font, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textView, "textView");
        updateFontStyle(context, textView, font != null ? font.getStyle() : null, font != null ? font.getFamily() : null, font != null ? font.getSize() : null, font != null ? font.getColorReference() : null, ujetStyle);
    }

    public final void updateFontStyle(Context context, TextView textView, String fontStyle, String fontFamily, Integer fontSize, String fontColor, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textView, "textView");
        int colorResIdByName = getColorResIdByName(context, fontColor);
        if (colorResIdByName != 0) {
            textView.setTextColor(ContextCompat.getColor(context, colorResIdByName));
        }
        textView.setTypeface(Typeface.create(DesignUtil.findFont(context, fontFamily, null, ujetStyle != null ? ujetStyle.getTypeFace() : null), extractFontStyle(fontStyle)));
        if (fontSize != null) {
            textView.setTextSize(2, fontSize.intValue());
        }
    }

    public static /* synthetic */ void updateFontStyle$default(StyleUtil styleUtil, Context context, EditText editText, FontStyle fontStyle, UjetStyle ujetStyle, int i, Object obj) {
        if ((i & 8) != 0) {
            ujetStyle = null;
        }
        styleUtil.updateFontStyle(context, editText, fontStyle, ujetStyle);
    }

    public final void updateFontStyle(Context context, EditText editText, FontStyle font, UjetStyle ujetStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editText, "editText");
        updateFontStyle(context, (TextView) editText, font, ujetStyle);
        int colorResIdByName = getColorResIdByName(context, font != null ? font.getColorReference() : null);
        if (colorResIdByName != 0) {
            editText.setHintTextColor(ContextCompat.getColor(context, colorResIdByName));
        }
    }

    public static /* synthetic */ void updateFontStyle$default(StyleUtil styleUtil, Context context, FancyButton fancyButton, FontStyle fontStyle, UjetStyle ujetStyle, int i, Object obj) {
        if ((i & 8) != 0) {
            ujetStyle = null;
        }
        styleUtil.updateFontStyle(context, fancyButton, fontStyle, ujetStyle);
    }

    public final void updateFontStyle(Context context, FancyButton fancyButton, FontStyle font, UjetStyle ujetStyle) {
        Integer size;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fancyButton, "fancyButton");
        int colorResIdByName = getColorResIdByName(context, font != null ? font.getColorReference() : null);
        if (colorResIdByName != 0) {
            fancyButton.setTextColor(ContextCompat.getColor(context, colorResIdByName));
            UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
            fancyButton.setFocusTextColor(ujetViewStyler.getFocusColor(ContextCompat.getColor(context, colorResIdByName)));
            fancyButton.setDisabledTextColor(ujetViewStyler.getDisabledColor(ContextCompat.getColor(context, colorResIdByName)));
        }
        fancyButton.setCustomTypeFace(Typeface.create(DesignUtil.findFont(context, font != null ? font.getFamily() : null, null, ujetStyle != null ? ujetStyle.getTypeFace() : null), extractFontStyle(font != null ? font.getStyle() : null)));
        if (font == null || (size = font.getSize()) == null) {
            return;
        }
        fancyButton.setTextSize(size.intValue());
    }

    public static /* synthetic */ void updateFontStyle$default(StyleUtil styleUtil, Context context, MaterialButton materialButton, FontStyle fontStyle, UjetStyle ujetStyle, int i, Object obj) {
        if ((i & 8) != 0) {
            ujetStyle = null;
        }
        styleUtil.updateFontStyle(context, materialButton, fontStyle, ujetStyle);
    }

    public final void updateFontStyle(Context context, MaterialButton materialButton, FontStyle font, UjetStyle ujetStyle) {
        Integer size;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(materialButton, "materialButton");
        int colorResIdByName = getColorResIdByName(context, font != null ? font.getColorReference() : null);
        if (colorResIdByName != 0) {
            materialButton.setTextColor(ContextCompat.getColor(context, colorResIdByName));
        }
        materialButton.setTypeface(Typeface.create(DesignUtil.findFont(context, font != null ? font.getFamily() : null, null, ujetStyle != null ? ujetStyle.getTypeFace() : null), extractFontStyle(font != null ? font.getStyle() : null)));
        if (font == null || (size = font.getSize()) == null) {
            return;
        }
        materialButton.setTextSize(size.intValue());
    }

    public static /* synthetic */ void updateFontStyle$default(StyleUtil styleUtil, Context context, MenuItem menuItem, FontStyle fontStyle, UjetStyle ujetStyle, int i, Object obj) {
        if ((i & 8) != 0) {
            ujetStyle = null;
        }
        styleUtil.updateFontStyle(context, menuItem, fontStyle, ujetStyle);
    }

    public final void updateFontStyle(Context context, MenuItem menuItem, FontStyle font, UjetStyle ujetStyle) {
        CharSequence title;
        Integer size;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        int iExtractFontStyle = extractFontStyle(font != null ? font.getStyle() : null);
        if (CollectionsKt.listOf(new Integer[]{2, 3}).contains(Integer.valueOf(iExtractFontStyle))) {
            title = ((Object) menuItem.getTitle()) + "  ";
        } else {
            title = menuItem.getTitle();
        }
        SpannableString spannableString = new SpannableString(title);
        int length = spannableString.length();
        int resIdByName = getResIdByName(context, font != null ? font.getColorReference() : null, "color");
        if (resIdByName != 0) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, resIdByName)), 0, length, 18);
        }
        spannableString.setSpan(new CustomTypefaceSpan(Typeface.create(DesignUtil.findFont(context, font != null ? font.getFamily() : null, null, ujetStyle != null ? ujetStyle.getTypeFace() : null), iExtractFontStyle)), 0, length, 0);
        if (font != null && (size = font.getSize()) != null) {
            spannableString.setSpan(new AbsoluteSizeSpan(DesignUtil.spToPx(context, size.intValue()), false), 0, length, 0);
        }
        menuItem.setTitle(spannableString);
    }

    public final void updateBackgroundStyle(TextView textView, String backgroundColor, String cornerRadius, BorderStyle borderStyle) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "textView.context");
        if (isBackgroundStyleAvailable(context, backgroundColor, cornerRadius, borderStyle)) {
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "textView.context");
            textView.setBackground(getBackgroundDrawable(context2, backgroundColor, cornerRadius, borderStyle));
            int dimensionPixelSize = textView.getContext().getResources().getDimensionPixelSize(R.dimen.ujet_chat_message_padding);
            textView.setPaddingRelative(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        }
    }

    public final void updateBackgroundStyle(ImageView imageView, String backgroundColor, String cornerRadius, BorderStyle borderStyle) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "imageView.context");
        if (isBackgroundStyleAvailable(context, backgroundColor, cornerRadius, borderStyle)) {
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "imageView.context");
            imageView.setBackground(getBackgroundDrawable(context2, backgroundColor, cornerRadius, borderStyle));
            Context context3 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "imageView.context");
            Integer textPaddingWithInBorder = getTextPaddingWithInBorder(context3, cornerRadius, borderStyle);
            if (textPaddingWithInBorder != null) {
                int iIntValue = textPaddingWithInBorder.intValue();
                imageView.setPaddingRelative(iIntValue, iIntValue, iIntValue, iIntValue);
            }
        }
    }

    public final void updateBackgroundStyle(View view, String backgroundColor, String cornerRadius, BorderStyle borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        updateBackgroundStyle(view, getColorResIdByName(context, backgroundColor), cornerRadius, borderStyle);
    }

    public final void updateBackgroundStyle(View view, int backgroundColorRes, String cornerRadius, BorderStyle borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        if (isBackgroundStyleAvailable(context, backgroundColorRes, cornerRadius, borderStyle)) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "view.context");
            view.setBackground(getBackgroundDrawable(context2, backgroundColorRes, cornerRadius, borderStyle));
        }
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "view.context");
        Integer textPaddingWithInBorder = getTextPaddingWithInBorder(context3, cornerRadius, borderStyle);
        if (textPaddingWithInBorder != null) {
            int iIntValue = textPaddingWithInBorder.intValue();
            view.setPaddingRelative(iIntValue, iIntValue, iIntValue, iIntValue);
        }
    }

    public final void updateBackgroundStyle(FancyButton fancyButton, String backgroundColor, String cornerRadius, BorderStyle borderStyle) {
        Integer width;
        Intrinsics.checkNotNullParameter(fancyButton, "fancyButton");
        Context context = fancyButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "fancyButton.context");
        int colorResIdByName = getColorResIdByName(context, backgroundColor);
        if (colorResIdByName != 0) {
            fancyButton.setBackgroundColor(ContextCompat.getColor(fancyButton.getContext(), colorResIdByName));
            UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
            fancyButton.setFocusBackgroundColor(ujetViewStyler.getFocusColor(ContextCompat.getColor(fancyButton.getContext(), colorResIdByName)));
            fancyButton.setDisabledBackgroundColor(ujetViewStyler.getDisabledColor(ContextCompat.getColor(fancyButton.getContext(), colorResIdByName)));
        }
        if (cornerRadius != null) {
            fancyButton.setRadius(Integer.parseInt(cornerRadius));
        }
        if (borderStyle != null && (width = borderStyle.getWidth()) != null) {
            fancyButton.setBorderWidth(width.intValue());
        }
        Context context2 = fancyButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "fancyButton.context");
        int colorResIdByName2 = getColorResIdByName(context2, borderStyle != null ? borderStyle.getColor() : null);
        if (colorResIdByName2 != 0) {
            fancyButton.setBorderColor(ContextCompat.getColor(fancyButton.getContext(), colorResIdByName2));
            UjetViewStyler ujetViewStyler2 = UjetViewStyler.INSTANCE;
            fancyButton.setFocusBorderColor(ujetViewStyler2.getFocusColor(ContextCompat.getColor(fancyButton.getContext(), colorResIdByName2)));
            fancyButton.setDisabledBorderColor(ujetViewStyler2.getDisabledColor(ContextCompat.getColor(fancyButton.getContext(), colorResIdByName2)));
        }
        Context context3 = fancyButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "fancyButton.context");
        Integer textPaddingWithInBorder = getTextPaddingWithInBorder(context3, cornerRadius, borderStyle);
        if (textPaddingWithInBorder != null) {
            int iIntValue = textPaddingWithInBorder.intValue();
            fancyButton.setPaddingRelative(iIntValue, iIntValue, iIntValue, iIntValue);
        }
    }

    public final void updateBackgroundStyle(MaterialButton materialButton, String backgroundColor, String cornerRadius, BorderStyle borderStyle) {
        Integer width;
        Intrinsics.checkNotNullParameter(materialButton, "materialButton");
        Context context = materialButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "materialButton.context");
        int colorResIdByName = getColorResIdByName(context, backgroundColor);
        if (colorResIdByName != 0) {
            materialButton.setBackgroundColor(ContextCompat.getColor(materialButton.getContext(), colorResIdByName));
        }
        if (cornerRadius != null) {
            materialButton.setCornerRadius(Integer.parseInt(cornerRadius));
        }
        if (borderStyle != null && (width = borderStyle.getWidth()) != null) {
            materialButton.setStrokeWidth(width.intValue());
        }
        Context context2 = materialButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "materialButton.context");
        int colorResIdByName2 = getColorResIdByName(context2, borderStyle != null ? borderStyle.getColor() : null);
        if (colorResIdByName2 != 0) {
            materialButton.setStrokeColor(ColorStateList.valueOf(ContextCompat.getColor(materialButton.getContext(), colorResIdByName2)));
        }
        Context context3 = materialButton.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "materialButton.context");
        Integer textPaddingWithInBorder = getTextPaddingWithInBorder(context3, cornerRadius, borderStyle);
        if (textPaddingWithInBorder != null) {
            int iIntValue = textPaddingWithInBorder.intValue();
            materialButton.setPaddingRelative(iIntValue, iIntValue, iIntValue, iIntValue);
        }
    }

    public final void applyAvatarBorderColor(UjetStyle ujetStyle, String borderColor, View view) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        int colorResIdByName = getColorResIdByName(context, borderColor);
        if (colorResIdByName != 0) {
            UjetViewStyler.INSTANCE.applyAvatarBorderColor(ujetStyle, ContextCompat.getColor(view.getContext(), colorResIdByName), view);
        }
    }

    public final void applyPaddingToCardLayout(Context context, float cornerRadius, UjetStyle ujetStyle, BorderStyle borderStyle, View cardLayout, boolean imageNotAvailable) {
        int iDpToPx;
        Integer width;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(cardLayout, "cardLayout");
        if (getColorResIdByName(context, borderStyle != null ? borderStyle.getColor() : null) == 0) {
            iDpToPx = 0;
        } else {
            iDpToPx = (int) ujetStyle.dpToPx((borderStyle == null || (width = borderStyle.getWidth()) == null) ? 0.0f : width.intValue());
        }
        if (imageNotAvailable) {
            cardLayout.setPaddingRelative(iDpToPx, ((int) (cornerRadius / 5.0f)) + (iDpToPx / 2), iDpToPx, RangesKt.coerceAtLeast(((int) (cornerRadius / 3.0f)) + iDpToPx, ((int) ujetStyle.dpToPx(16.0f)) + iDpToPx));
        } else {
            cardLayout.setPaddingRelative(iDpToPx, iDpToPx, iDpToPx, RangesKt.coerceAtLeast(((int) (cornerRadius / 2.0f)) + iDpToPx, ((int) ujetStyle.dpToPx(16.0f)) + iDpToPx));
        }
    }

    public final void applyCornerRadiusToImageView(ShapeableImageView image, float cornerRadius) {
        Intrinsics.checkNotNullParameter(image, MessagingConstants.ContentCard.UIKeys.IMAGE);
        image.setShapeAppearanceModel(image.getShapeAppearanceModel().toBuilder().setTopLeftCorner(0, cornerRadius).setTopRightCorner(0, cornerRadius).build());
    }

    private final int getResIdByName(Context context, String resIdName, String resType) {
        if (resIdName == null) {
            return 0;
        }
        return context.getResources().getIdentifier(resIdName, resType, context.getPackageName());
    }

    public final int getColorResIdByName(Context context, String resIdName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, Integer> map = cachedColorResIds;
        Integer num = map.get(resIdName);
        if (num != null) {
            return num.intValue();
        }
        int resIdByName = resIdName != null ? INSTANCE.getResIdByName(context, resIdName, "color") : 0;
        map.put(resIdName, Integer.valueOf(resIdByName));
        return resIdByName;
    }

    public final int getDrawableResIdByName(Context context, String resIdName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<String, Integer> map = cachedDrawableResIds;
        Integer num = map.get(resIdName);
        if (num != null) {
            return num.intValue();
        }
        int resIdByName = resIdName != null ? INSTANCE.getResIdByName(context, resIdName, "drawable") : 0;
        map.put(resIdName, Integer.valueOf(resIdByName));
        return resIdByName;
    }

    public final void setCursorColor(EditText view, int color) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(view);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            Intrinsics.checkNotNullExpressionValue(obj, "field.get(view)");
            Drawable drawable = ContextCompat.getDrawable(view.getContext(), i);
            if (drawable != null) {
                drawable.setColorFilter(ContextCompat.getColor(view.getContext(), color), PorterDuff.Mode.SRC_IN);
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawable, drawable});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean applyDefaultStyle(Context context, UjetStyle ujetStyle, View containerLayout, String backgroundColor, String cornerRadius, BorderStyle borderStyle, Drawable background, int backgroundColorFilter, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(containerLayout, "containerLayout");
        boolean zIsBackgroundStyleAvailable = isBackgroundStyleAvailable(context, backgroundColor, cornerRadius, borderStyle);
        boolean z = !zIsBackgroundStyleAvailable;
        if (!zIsBackgroundStyleAvailable) {
            if (background != null) {
                containerLayout.setBackground(background);
                containerLayout.getBackground().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(backgroundColorFilter, BlendModeCompat.SRC_IN));
            }
            if (layoutParams != null) {
                containerLayout.setLayoutParams(layoutParams);
            }
            int iDpToPx = (int) ujetStyle.dpToPx(10.0f);
            containerLayout.setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
            containerLayout.setMinimumHeight((int) ujetStyle.dpToPx(32.0f));
            Drawable background2 = containerLayout.getBackground();
            applyCornerRadiusToDefaultStyle(cornerRadius, background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null);
        }
        return z;
    }

    public final boolean isBackgroundStyleAvailable(Context context, String backgroundColor, String cornerRadius, BorderStyle borderStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isBackgroundStyleAvailable(context, getColorResIdByName(context, backgroundColor), cornerRadius, borderStyle);
    }

    private final boolean isBackgroundStyleAvailable(Context context, int backgroundColorRes, String cornerRadius, BorderStyle borderStyle) {
        Integer width;
        if (backgroundColorRes == 0) {
            if (getColorResIdByName(context, borderStyle != null ? borderStyle.getColor() : null) == 0) {
                return false;
            }
        }
        if (backgroundColorRes != 0) {
            return true;
        }
        if ((cornerRadius != null ? Float.parseFloat(cornerRadius) : 0.0f) > 0.0f) {
            return true;
        }
        if (((borderStyle == null || (width = borderStyle.getWidth()) == null) ? 0 : width.intValue()) > 0) {
            return true;
        }
        return getColorResIdByName(context, borderStyle != null ? borderStyle.getColor() : null) != 0;
    }

    public final void applyCornerRadiusToDefaultStyle(String cornerRadius, GradientDrawable drawable) {
        if (cornerRadius != null) {
            float f = Float.parseFloat(cornerRadius);
            if (drawable != null) {
                drawable.setCornerRadius(f);
            }
        }
    }

    public final void applyBorderWidthToDefaultStyle(Context context, String borderColor, Integer borderWidth, int defaultBorderColor, GradientDrawable drawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        int colorResIdByName = getColorResIdByName(context, borderColor);
        if (colorResIdByName != 0) {
            defaultBorderColor = ContextCompat.getColor(context, colorResIdByName);
        }
        if (borderWidth != null) {
            int iIntValue = borderWidth.intValue();
            if (drawable != null) {
                drawable.setStroke(iIntValue, defaultBorderColor);
            }
        }
    }

    private final GradientDrawable getBackgroundDrawable(Context context, String backgroundColor, String cornerRadius, BorderStyle borderStyle) {
        return getBackgroundDrawable(context, getColorResIdByName(context, backgroundColor), cornerRadius, borderStyle);
    }

    private final GradientDrawable getBackgroundDrawable(Context context, int backgroundColorRes, String cornerRadius, BorderStyle borderStyle) {
        Integer width;
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (backgroundColorRes != 0) {
            gradientDrawable.setColor(ContextCompat.getColor(context, backgroundColorRes));
        }
        if (cornerRadius != null) {
            gradientDrawable.setCornerRadius(DesignUtil.dpToPx(context, Float.parseFloat(cornerRadius)));
        }
        int colorResIdByName = getColorResIdByName(context, borderStyle != null ? borderStyle.getColor() : null);
        if (colorResIdByName != 0 && borderStyle != null && (width = borderStyle.getWidth()) != null) {
            gradientDrawable.setStroke((int) DesignUtil.dpToPx(context, width.intValue()), ContextCompat.getColor(context, colorResIdByName));
        }
        return gradientDrawable;
    }

    private final int extractFontStyle(String style) {
        if (style == null) {
            return 0;
        }
        if (StringsKt.contains(style, FontStyle.Style.BOLD.getValue(), true)) {
            return StringsKt.contains(style, FontStyle.Style.ITALIC.getValue(), true) ? 3 : 1;
        }
        return StringsKt.contains(style, FontStyle.Style.ITALIC.getValue(), true) ? 2 : 0;
    }

    public final GradientDrawable createBorderedBackground(Context context, int backgroundColor, float borderWidth, String borderColor, float borderRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(borderRadius);
        gradientDrawable.setColor(backgroundColor);
        int colorResIdByName = getColorResIdByName(context, borderColor);
        if (colorResIdByName != 0) {
            gradientDrawable.setStroke((int) borderWidth, ContextCompat.getColor(context, colorResIdByName));
        }
        return gradientDrawable;
    }

    /* JADX INFO: compiled from: StyleUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lco/ujet/android/ui/util/StyleUtil$CustomTypefaceSpan;", "Landroid/text/style/MetricAffectingSpan;", "typeface", "Landroid/graphics/Typeface;", "(Landroid/graphics/Typeface;)V", "updateDrawState", "", "paint", "Landroid/text/TextPaint;", "updateMeasureState", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class CustomTypefaceSpan extends MetricAffectingSpan {
        private final Typeface typeface;

        public CustomTypefaceSpan(Typeface typeface) {
            this.typeface = typeface;
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint paint) {
            Intrinsics.checkNotNullParameter(paint, "paint");
            paint.setTypeface(this.typeface);
        }

        @Override // android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint paint) {
            Intrinsics.checkNotNullParameter(paint, "paint");
            paint.setTypeface(this.typeface);
        }
    }

    public final Integer getTextPaddingWithInBorder(Context context, String cornerRadius, BorderStyle borderStyle) {
        Integer width;
        Intrinsics.checkNotNullParameter(context, "context");
        if (getColorResIdByName(context, borderStyle != null ? borderStyle.getColor() : null) == 0 || borderStyle == null || (width = borderStyle.getWidth()) == null) {
            return null;
        }
        return Integer.valueOf(width.intValue() + (cornerRadius != null ? Integer.parseInt(cornerRadius) / 4 : 0));
    }

    public static /* synthetic */ void setButtonImageOfDefault$default(StyleUtil styleUtil, Context context, UjetStyle ujetStyle, ImageView imageView, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            z = true;
        }
        styleUtil.setButtonImageOfDefault(context, ujetStyle, imageView, str, i, z);
    }

    public final void setButtonImageOfDefault(Context context, UjetStyle ujetStyle, ImageView button, String drawableResName, int defaultIconResId, boolean applyChatStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(button, "button");
        int drawableResIdByName = getDrawableResIdByName(context, drawableResName);
        if (drawableResIdByName == 0) {
            button.setImageResource(defaultIconResId);
        } else {
            button.setImageResource(drawableResIdByName);
        }
        if (applyChatStyle) {
            UjetViewStyler ujetViewStyler = UjetViewStyler.INSTANCE;
            if (ujetStyle == null) {
                return;
            }
            ujetViewStyler.styleChatButton(ujetStyle, button, drawableResIdByName == 0);
        }
    }
}
