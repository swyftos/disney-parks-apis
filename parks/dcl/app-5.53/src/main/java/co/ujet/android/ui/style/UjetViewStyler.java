package co.ujet.android.ui.style;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.core.graphics.ColorUtils;
import co.ujet.android.ui.R;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.picker.Picker;
import com.google.android.material.button.MaterialButton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UjetViewStyler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ \u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH\u0002J(\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u001e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020!J\u0018\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0016\u0010$\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020!J\u0018\u0010%\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0016\u0010'\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010(\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0016\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010*\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-H\u0007J\u0018\u0010.\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0016\u0010.\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020!J\u0018\u0010/\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0016\u00100\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00101\u001a\u000202J\u0018\u00103\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J \u00104\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u00105\u001a\u00020\u001dJ\u0016\u00106\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u00107\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020!J\u0018\u00108\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u00109\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00101\u001a\u000202H\u0007J\u0016\u0010:\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010;\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u001e\u0010;\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010<\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010=\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00101\u001a\u000202J\u0016\u0010>\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006?"}, d2 = {"Lco/ujet/android/ui/style/UjetViewStyler;", "", "()V", "applyAvatarBackgroundColor", "", "ujetStyle", "Lco/ujet/android/ui/style/UjetStyle;", "view", "Landroid/view/View;", "applyAvatarBorderColor", "color", "", "getDisabledColor", "getFocusColor", "overrideTypeface", "textView", "Landroid/widget/TextView;", "setColor", "drawable", "Landroid/graphics/drawable/Drawable;", "styleButton", "button", "Lco/ujet/android/ui/button/FancyButton;", "backgroundColor", "textColor", "styleButtonIconColor", "styleChatButton", "Landroid/widget/ImageView;", "applyTint", "", "styleChatCustomTitleText", "styleChatQuickReplyIndividualButton", "index", "Lcom/google/android/material/button/MaterialButton;", "styleDangerButton", "styleDialogBackground", "styleDownloadTranscriptButton", "styleFlatButton", "styleFragmentBackground", "styleFragmentBottomBackground", "styleInvertedButton", "styleLocalChatLinkText", "styleLocalChatText", "stylePickerView", "pickerView", "Lco/ujet/android/ui/picker/Picker;", "stylePrimaryButton", "stylePrimaryContentCardButton", "stylePrimaryEditText", "editText", "Landroid/widget/EditText;", "stylePrimaryText", "styleRemoteChatLinkText", "isBackgroundDarkColored", "styleRemoteChatText", "styleSecondaryButton", "styleSecondaryContentCardButton", "styleSecondaryEditText", "styleSecondaryLinkText", "styleSecondaryText", "styleSurveyTitleText", "styleTertiaryEditText", "styleTertiaryText", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetViewStyler {
    public static final UjetViewStyler INSTANCE = new UjetViewStyler();

    private UjetViewStyler() {
    }

    @JvmStatic
    public static final void stylePrimaryButton(UjetStyle ujetStyle, FancyButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        INSTANCE.styleButton(ujetStyle, button, ujetStyle.getColorPrimary(), ujetStyle.getColor(R.color.ujet_white));
    }

    @JvmStatic
    public static final void stylePrimaryContentCardButton(UjetStyle ujetStyle, FancyButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setBackgroundColor(ujetStyle.getColorPrimary());
        UjetViewStyler ujetViewStyler = INSTANCE;
        button.setFocusBackgroundColor(ujetViewStyler.getFocusColor(ujetStyle.getColorPrimary()));
        button.setDisabledBackgroundColor(ujetViewStyler.getDisabledColor(ujetStyle.getColorPrimary()));
        button.setTextColor(ujetStyle.getColor(R.color.ujet_white));
        button.setFocusTextColor(ujetViewStyler.getFocusColor(R.color.ujet_white));
        button.setDisabledTextColor(ujetViewStyler.getDisabledColor(R.color.ujet_white));
        button.setTextSize(ujetStyle.pxToSp(16.0f));
        button.setCustomTypeFace(ujetStyle.getTypeFace());
        button.setRadius((int) ujetStyle.dpToPx(16));
    }

    @JvmStatic
    public static final void styleSecondaryContentCardButton(UjetStyle ujetStyle, FancyButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setBackgroundColor(ujetStyle.getContentCardButtonSecondaryBackgroundColor());
        UjetViewStyler ujetViewStyler = INSTANCE;
        button.setFocusBackgroundColor(ujetViewStyler.getFocusColor(ujetStyle.getContentCardButtonSecondaryBackgroundColor()));
        button.setDisabledBackgroundColor(ujetStyle.getContentCardButtonDisableSecondaryBackgroundColor());
        button.setTextColor(ujetStyle.getColorPrimary());
        button.setFocusTextColor(ujetViewStyler.getFocusColor(ujetStyle.getColorPrimary()));
        button.setDisabledTextColor(ujetViewStyler.getDisabledColor(ujetStyle.getColorPrimary()));
        button.setBorderWidth((int) ujetStyle.dpToPx(2));
        button.setBorderColor(ujetStyle.getColorPrimary());
        button.setFocusBorderColor(ujetViewStyler.getFocusColor(ujetStyle.getColorPrimary()));
        button.setDisabledBorderColor(ujetViewStyler.getDisabledColor(ujetStyle.getColorPrimary()));
        button.setTextSize(ujetStyle.pxToSp(16.0f));
        button.setCustomTypeFace(ujetStyle.getTypeFace());
        button.setRadius((int) ujetStyle.dpToPx(16));
    }

    public final void stylePrimaryButton(UjetStyle ujetStyle, MaterialButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setTypeface(ujetStyle.getTypeFace());
        button.setStrokeColor(ColorStateList.valueOf(ujetStyle.getColorPrimary()));
        int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
        button.setTextColor(new ColorStateList(iArr, new int[]{ujetStyle.getColor(R.color.ujet_white), ujetStyle.getTextPrimaryColor()}));
        button.setBackgroundTintList(new ColorStateList(iArr, new int[]{ujetStyle.getColorPrimary(), ujetStyle.getChatVirtualAgentInlineButtonBackgroundColor()}));
        button.setRippleColor(ColorStateList.valueOf(ujetStyle.getColorPrimary()));
    }

    public final void styleDownloadTranscriptButton(UjetStyle ujetStyle, MaterialButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setTypeface(ujetStyle.getTypeFace());
        button.setStrokeColor(ColorStateList.valueOf(ujetStyle.getColorPrimary()));
        int[][] iArr = {new int[]{android.R.attr.state_enabled, android.R.attr.state_pressed}, new int[]{android.R.attr.state_enabled}, new int[]{-16842910}};
        button.setTextColor(new ColorStateList(iArr, new int[]{ujetStyle.getColor(R.color.ujet_white), ujetStyle.getTextPrimaryColor(), ujetStyle.getColor(R.color.ujet_chat_quick_reply_buttons_disabled_text_color)}));
        button.setBackgroundTintList(new ColorStateList(iArr, new int[]{ujetStyle.getColorPrimary(), ujetStyle.getChatVirtualAgentInlineButtonBackgroundColor(), ujetStyle.getChatVirtualAgentInlineButtonBackgroundColor()}));
        button.setRippleColor(ColorStateList.valueOf(ujetStyle.getColorPrimary()));
    }

    public final void styleSecondaryButton(UjetStyle ujetStyle, MaterialButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setTypeface(ujetStyle.getTypeFace());
        int[][] iArr = {new int[]{-16842910}, new int[]{android.R.attr.state_pressed}, new int[0]};
        button.setTextColor(new ColorStateList(iArr, new int[]{ujetStyle.getDisabledTextColor(), ujetStyle.getTextPrimaryColor(), ujetStyle.getTextPrimaryColor()}));
        button.setBackgroundColor(ujetStyle.getPrimaryBackgroundColor());
        int[] iArr2 = {ujetStyle.getColorPrimary(76), ujetStyle.getColorPrimaryLight(), ujetStyle.getColorPrimaryLight()};
        button.setStrokeColor(new ColorStateList(iArr, iArr2));
        button.setRippleColor(ColorStateList.valueOf(ujetStyle.getColorPrimary()));
        button.setIconTint(new ColorStateList(iArr, iArr2));
    }

    public final void styleChatQuickReplyIndividualButton(UjetStyle ujetStyle, int index, MaterialButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        ViewParent parent = button.getParent();
        LinearLayout linearLayout = parent instanceof LinearLayout ? (LinearLayout) parent : null;
        if (linearLayout != null) {
            linearLayout.setGravity(ujetStyle.getChatQuickReplyGravity());
        }
        button.setTypeface(ujetStyle.getChatQuickReplyTypeFace());
        int[][] iArr = {new int[]{android.R.attr.state_pressed}, new int[0]};
        button.setTextColor(new ColorStateList(iArr, new int[]{ujetStyle.getChatQuickReplyButtonPressedTextColor(), ujetStyle.getChatQuickReplyButtonTextColor()}));
        button.setBackgroundColor(ujetStyle.getChatQuickReplyBackgroundColor());
        int[] iArr2 = {ujetStyle.getChatQuickReplyButtonStrokeColor(), ujetStyle.getChatQuickReplyButtonStrokeColor()};
        button.setStrokeWidth(ujetStyle.getChatQuickReplyButtonStrokeWidth());
        button.setCornerRadius(ujetStyle.getChatQuickReplyButtonCornerRadius());
        if (index > 0) {
            int chatQuickReplyButtonVerticalMargins = ujetStyle.getChatQuickReplyButtonVerticalMargins();
            ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(0, chatQuickReplyButtonVerticalMargins, 0, 0);
            }
        }
        button.setStrokeColor(new ColorStateList(iArr, iArr2));
        button.setRippleColor(ColorStateList.valueOf(ujetStyle.getChatQuickReplyButtonPressedBackgroundColorPrimary()));
        int chatQuickReplyHorizontalPadding = ujetStyle.getChatQuickReplyHorizontalPadding();
        int chatQuickReplyVerticalPadding = ujetStyle.getChatQuickReplyVerticalPadding();
        button.setPadding(chatQuickReplyHorizontalPadding, chatQuickReplyVerticalPadding, chatQuickReplyHorizontalPadding, chatQuickReplyVerticalPadding);
    }

    public final void styleDangerButton(UjetStyle ujetStyle, MaterialButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setTypeface(ujetStyle.getTypeFace());
        int[][] iArr = {new int[]{-16842910}, new int[]{android.R.attr.state_pressed}, new int[0]};
        button.setTextColor(new ColorStateList(iArr, new int[]{ujetStyle.getColor(R.color.ujet_white), ujetStyle.getColor(R.color.ujet_white), ujetStyle.getColor(R.color.ujet_white)}));
        button.setBackgroundColor(ujetStyle.getColor(R.color.ujet_danger));
        button.setStrokeColor(new ColorStateList(iArr, new int[]{ujetStyle.getColor(R.color.ujet_danger), ColorUtils.setAlphaComponent(ujetStyle.getColor(R.color.ujet_danger), 76), ujetStyle.getColor(R.color.ujet_danger)}));
        button.setRippleColor(ColorStateList.valueOf(ujetStyle.getColor(R.color.ujet_white)));
        button.setIconTint(ColorStateList.valueOf(ujetStyle.getColor(R.color.ujet_white)));
    }

    public final void styleChatButton(UjetStyle ujetStyle, ImageView button, boolean applyTint) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        if (applyTint) {
            button.setImageTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{ColorUtils.setAlphaComponent(ujetStyle.getImageTintColor(), 76), ujetStyle.getImageTintColor()}));
        }
        button.setBackgroundColor(ujetStyle.getChatFooterBackgroundColor());
    }

    private final void styleButton(UjetStyle ujetStyle, FancyButton button, int backgroundColor, int textColor) {
        button.setBackgroundColor(backgroundColor);
        button.setFocusBackgroundColor(getFocusColor(backgroundColor));
        button.setDisabledBackgroundColor(getDisabledColor(backgroundColor));
        button.setTextColor(textColor);
        button.setFocusTextColor(getFocusColor(textColor));
        button.setDisabledTextColor(getDisabledColor(textColor));
        button.setBorderWidth(0);
        button.setRadius((int) ujetStyle.getButtonRadius());
        button.setCustomTypeFace(ujetStyle.getTypeFace());
    }

    @JvmStatic
    public static final void styleButtonIconColor(UjetStyle ujetStyle, FancyButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setIconColor(ujetStyle.getColorPrimary(), INSTANCE.getFocusColor(ujetStyle.getColorPrimary()));
    }

    public final int getDisabledColor(int color) {
        return ColorUtils.setAlphaComponent(color, Color.alpha(color) / 2);
    }

    public final int getFocusColor(int color) {
        if (ColorUtils.setAlphaComponent(color, 255) == -16777216) {
            return ColorUtils.setAlphaComponent(color, (int) (Color.alpha(color) * 0.5f));
        }
        return Color.argb(Color.alpha(color), Math.max(0, Color.red(color) - 25), Math.max(0, Color.green(color) - 25), Math.max(0, Color.blue(color) - 25));
    }

    @JvmStatic
    public static final void styleInvertedButton(UjetStyle ujetStyle, FancyButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setBackgroundColor(ujetStyle.getPrimaryBackgroundColor());
        button.setFocusBackgroundColor(ujetStyle.getColorPrimary());
        button.setTextColor(ujetStyle.getColorPrimary());
        button.setFocusTextColor(ujetStyle.getPrimaryBackgroundColor());
        UjetViewStyler ujetViewStyler = INSTANCE;
        button.setDisabledTextColor(ujetViewStyler.getDisabledColor(ujetStyle.getColorPrimary()));
        button.setRadius((int) ujetStyle.getButtonRadius());
        button.setBorderWidth((int) ujetStyle.dpToPx(2.0f));
        button.setBorderColor(ujetStyle.getColorPrimary());
        button.setFocusBorderColor(ujetStyle.getColorPrimary());
        button.setDisabledBorderColor(ujetViewStyler.getDisabledColor(ujetStyle.getColorPrimary()));
    }

    @JvmStatic
    public static final void styleFlatButton(UjetStyle ujetStyle, FancyButton button) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(button, "button");
        button.setBackgroundColor(ujetStyle.getPrimaryBackgroundColor());
        button.setFocusBackgroundColor(ujetStyle.getPrimaryBackgroundColor());
        button.setTextColor(ujetStyle.getColorPrimary());
        UjetViewStyler ujetViewStyler = INSTANCE;
        button.setFocusTextColor(ujetViewStyler.getFocusColor(ujetStyle.getColorPrimary()));
        button.setDisabledTextColor(ujetViewStyler.getDisabledColor(ujetStyle.getColorPrimary()));
        button.setBorderWidth(0);
        button.setRadius((int) ujetStyle.getButtonRadius());
    }

    @JvmStatic
    public static final void stylePickerView(UjetStyle ujetStyle, Picker pickerView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(pickerView, "pickerView");
        pickerView.setColorTextCenter(ujetStyle.getPickerTextCenterColor());
        pickerView.setColorTextNoCenter(ujetStyle.getPickerTextNoCenterColor());
        pickerView.setSeparatorColor(ujetStyle.getPickerSeparatorColor());
        pickerView.setTypeFace(ujetStyle.getTypeFace());
    }

    @JvmStatic
    public static final void overrideTypeface(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (textView.getTypeface() != null) {
            textView.setTypeface(ujetStyle.getTypeFace(), textView.getTypeface().getStyle());
        } else {
            textView.setTypeface(ujetStyle.getTypeFace());
        }
    }

    @JvmStatic
    public static final void stylePrimaryText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(ujetStyle.getTextPrimaryColor());
    }

    @JvmStatic
    public static final void styleSecondaryText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(ujetStyle.getTextSecondaryColor());
    }

    public final void styleSecondaryLinkText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setLinkTextColor(ujetStyle.getTextSecondaryColor());
    }

    public final void styleTertiaryText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(ujetStyle.getTextTertiaryColor());
    }

    public final void styleSecondaryText(UjetStyle ujetStyle, TextView textView, int color) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (ujetStyle.isDarkModeEnabled()) {
            color = ujetStyle.getTextSecondaryColor();
        }
        textView.setTextColor(color);
    }

    public final void styleRemoteChatText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(ujetStyle.getRemoteMessageTextColor());
        textView.setTypeface(ujetStyle.getTypeFace());
    }

    public static /* synthetic */ void styleRemoteChatLinkText$default(UjetViewStyler ujetViewStyler, UjetStyle ujetStyle, TextView textView, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        ujetViewStyler.styleRemoteChatLinkText(ujetStyle, textView, z);
    }

    public final void styleRemoteChatLinkText(UjetStyle ujetStyle, TextView textView, boolean isBackgroundDarkColored) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setLinkTextColor(ujetStyle.getRemoteMessageLinkTextColor(isBackgroundDarkColored));
    }

    public final void styleLocalChatText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(ujetStyle.getLocalMessageTextColor());
        textView.setTypeface(ujetStyle.getTypeFace());
    }

    public final void styleLocalChatLinkText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setLinkTextColor(ujetStyle.getLocalMessageTextColor());
    }

    public final void stylePrimaryEditText(UjetStyle ujetStyle, EditText editText) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setTextColor(ujetStyle.getTextPrimaryColor());
        editText.setHintTextColor(ujetStyle.getPickerTextNoCenterColor());
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ujetStyle.getColorPrimary());
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(ujetStyle.colorPrimary)");
        editText.setBackgroundTintList(colorStateListValueOf);
    }

    @JvmStatic
    public static final void styleSecondaryEditText(UjetStyle ujetStyle, EditText editText) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setTextColor(ujetStyle.getTextSecondaryColor());
        editText.setHintTextColor(ujetStyle.getPickerTextNoCenterColor());
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ujetStyle.getColorPrimary());
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(ujetStyle.colorPrimary)");
        editText.setBackgroundTintList(colorStateListValueOf);
    }

    public final void styleTertiaryEditText(UjetStyle ujetStyle, EditText editText) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setTextColor(ujetStyle.getTextTertiaryColor());
        editText.setHintTextColor(ujetStyle.getPickerTextNoCenterColor());
    }

    public final void styleSurveyTitleText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(ujetStyle.getSurveyTitleColor());
    }

    @JvmStatic
    public static final void styleFragmentBackground(UjetStyle ujetStyle, View view) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "view");
        Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.ujet_fragment_background);
        if (drawable == null) {
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            if (layerDrawable.getNumberOfLayers() > 1) {
                UjetViewStyler ujetViewStyler = INSTANCE;
                Drawable drawable2 = layerDrawable.getDrawable(0);
                Intrinsics.checkNotNullExpressionValue(drawable2, "background.getDrawable(0)");
                ujetViewStyler.setColor(drawable2, ujetStyle.getPrimaryBackgroundOverlayColor());
                Drawable drawable3 = layerDrawable.getDrawable(1);
                Intrinsics.checkNotNullExpressionValue(drawable3, "background.getDrawable(1)");
                ujetViewStyler.setColor(drawable3, ujetStyle.getPickerBackgroundColor());
            } else if (layerDrawable.getNumberOfLayers() > 0) {
                UjetViewStyler ujetViewStyler2 = INSTANCE;
                Drawable drawable4 = layerDrawable.getDrawable(0);
                Intrinsics.checkNotNullExpressionValue(drawable4, "background.getDrawable(0)");
                ujetViewStyler2.setColor(drawable4, ujetStyle.getPrimaryBackgroundOverlayColor());
            }
        } else {
            INSTANCE.setColor(drawable, ujetStyle.getPrimaryBackgroundOverlayColor());
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        int paddingTop = view.getPaddingTop();
        view.setBackground(drawable);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public final void styleChatCustomTitleText(UjetStyle ujetStyle, TextView textView) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setTextColor(ujetStyle.getChatCustomTitleTextColor(ujetStyle.getTextPrimaryColor()));
        int chatCustomTitleTextStyle = ujetStyle.getChatCustomTitleTextStyle();
        float chatCustomTitleTextSize = ujetStyle.getChatCustomTitleTextSize();
        textView.setTypeface(ujetStyle.getTypeFace(), chatCustomTitleTextStyle);
        textView.setTextSize(0, chatCustomTitleTextSize);
    }

    private final void setColor(Drawable drawable, int color) {
        if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(color);
        } else if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(color);
        } else if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(color);
        }
    }

    public final void styleFragmentBottomBackground(UjetStyle ujetStyle, View view) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackground(new ColorDrawable(ujetStyle.getPrimaryBackgroundOverlayColor()));
    }

    @JvmStatic
    public static final void styleDialogBackground(UjetStyle ujetStyle, View view) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackgroundColor(ujetStyle.getDialogBackgroundColor());
    }

    public final void applyAvatarBorderColor(UjetStyle ujetStyle, int color, View view) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "view");
        if (ujetStyle.isRemoveAgentIconBorderEnabled()) {
            color = Color.argb(0, 0, 0, 0);
        }
        view.getBackground().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(color, BlendModeCompat.SRC_IN));
    }

    public final void applyAvatarBackgroundColor(UjetStyle ujetStyle, View view) {
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        Intrinsics.checkNotNullParameter(view, "view");
        view.getBackground().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ujetStyle.isRemoveAgentIconBorderEnabled() ? Color.argb(0, 0, 0, 0) : -1, BlendModeCompat.SRC_IN));
    }
}
