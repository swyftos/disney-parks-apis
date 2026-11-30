package com.disney.wdpro.eservices_ui.key.dto.theming;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import com.google.common.base.s;
import java.io.IOException;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001a\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u001a\u0010\"\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0018\u0010%\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010(\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*H\u0002¨\u0006,"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/dto/theming/ThemeChecker;", "", "<init>", "()V", "checkIntegrity", "", "context", "Landroid/content/Context;", "theme", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme;", "checkCoverLayerIntegrity", "coverLayer", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$CoverLayer;", "checkStatesIntegrity", "states", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$States;", "checkGradientIntegrity", "gradient", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Gradient;", "checkJsonLayerIntegrity", "jsonLayer", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$JsonLayer;", "checkLabelIntegrity", "label", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Label;", "checkFontStyleIntegrity", "themeFontStyle", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$FontStyle;", "checkButtonIntegrity", "button", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Button;", "checkButtonStyleIntegrity", "themeButtonStyle", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$ButtonStyle;", "checkPrimaryButtonStyleIntegrity", "style", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$PrimaryButtonStyle;", "checkSoundIntegrity", "sound", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Sound;", "checkAnimationIntegrity", "animation", "Lcom/disney/wdpro/eservices_ui/key/dto/theming/Theme$Animation;", "Companion", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ThemeChecker {

    @NotNull
    private static final String DRAWABLE = "drawable";

    @NotNull
    private static final String FONT = "font";

    @NotNull
    private static final String LONG_ASPECT_RATIO_SUFFIX = "_long";

    @NotNull
    private static final String NO_RESOURCE_ERROR = "No resources were found with such name";

    @NotNull
    private static final String RAW = "raw";

    @Inject
    public ThemeChecker() {
    }

    private final void checkAnimationIntegrity(Context context, Theme.Animation animation) {
        s.u(animation, "The animation attribute cannot be null", new Object[0]);
        String resource = animation.getResource();
        if (resource == null || resource.length() == 0) {
            return;
        }
        s.p(context.getResources().getIdentifier(animation.getResource(), RAW, context.getPackageName()) != 0, NO_RESOURCE_ERROR, new Object[0]);
    }

    private final void checkButtonIntegrity(Context context, Theme.Button button) {
        s.u(button, "The buttons attribute cannot be null", new Object[0]);
        checkPrimaryButtonStyleIntegrity(context, button.getPrimary());
        checkButtonStyleIntegrity(context, button.getSecondary());
        checkButtonStyleIntegrity(context, button.getLearnMore());
    }

    private final void checkButtonStyleIntegrity(Context context, Theme.ButtonStyle themeButtonStyle) {
        if (themeButtonStyle == null) {
            throw new IllegalStateException("button style cannot be null");
        }
        String fontFamily = themeButtonStyle.getFontFamily();
        if (fontFamily == null) {
            throw new IllegalStateException("The fontFamily of the button cannot be null");
        }
        String color = themeButtonStyle.getColor();
        if (color == null) {
            throw new IllegalStateException("The color of the button cannot be null");
        }
        String highlightedColor = themeButtonStyle.getHighlightedColor();
        if (highlightedColor == null) {
            throw new IllegalStateException("The highlightedColor of the button cannot be null");
        }
        String textColor = themeButtonStyle.getTextColor();
        if (textColor == null) {
            throw new IllegalStateException("The textColor of the button cannot be null");
        }
        String highlightedTextColor = themeButtonStyle.getHighlightedTextColor();
        if (highlightedTextColor == null) {
            throw new IllegalStateException("The highlightedTextColor of the button cannot be null");
        }
        s.p(context.getResources().getIdentifier(fontFamily, "font", context.getPackageName()) != 0, "The provided font could not be found", new Object[0]);
        Color.parseColor(color);
        Color.parseColor(highlightedColor);
        Color.parseColor(textColor);
        Color.parseColor(highlightedTextColor);
    }

    private final void checkCoverLayerIntegrity(Context context, Theme.CoverLayer coverLayer) {
        s.u(coverLayer, "The cover layer attribute cannot be null", new Object[0]);
        String maskImg = coverLayer.getMaskImg();
        if (maskImg == null) {
            throw new IllegalStateException("Theme image mask cannot be null");
        }
        s.p(context.getResources().getIdentifier(maskImg, DRAWABLE, context.getPackageName()) != 0, NO_RESOURCE_ERROR, new Object[0]);
        checkStatesIntegrity(coverLayer.getStates());
    }

    private final void checkFontStyleIntegrity(Context context, Theme.FontStyle themeFontStyle) {
        if (themeFontStyle == null) {
            throw new IllegalStateException("label cannot be null");
        }
        String fontFamily = themeFontStyle.getFontFamily();
        if (fontFamily == null) {
            throw new IllegalStateException("fontFamily cannot be null");
        }
        String color = themeFontStyle.getColor();
        if (color == null) {
            throw new IllegalStateException("font Color cannot be null");
        }
        s.p(context.getResources().getIdentifier(fontFamily, "font", context.getPackageName()) != 0, "The provided font could not be found", new Object[0]);
        Color.parseColor(color);
    }

    private final void checkGradientIntegrity(Theme.Gradient gradient) {
        if (gradient == null) {
            throw new IllegalStateException("state gradient cannot be null");
        }
        String innerColor = gradient.getInnerColor();
        if (innerColor == null) {
            throw new IllegalStateException("innerColor cannot be null");
        }
        String outerColor = gradient.getOuterColor();
        if (outerColor == null) {
            throw new IllegalStateException("outerColor cannot be null");
        }
        Color.parseColor(innerColor);
        Color.parseColor(outerColor);
    }

    private final void checkJsonLayerIntegrity(Context context, Theme.JsonLayer jsonLayer) {
        s.u(jsonLayer, "The jsonLayer attribute cannot be null", new Object[0]);
        String lottieOutline = jsonLayer.getLottieOutline();
        if (lottieOutline == null) {
            throw new IllegalStateException("The json file for the outline cannot be null");
        }
        String lottieLoading = jsonLayer.getLottieLoading();
        if (lottieLoading == null) {
            throw new IllegalStateException("The json file for the outline cannot be null");
        }
        try {
            String[] list = context.getResources().getAssets().list("");
            s.p(Arrays.asList(Arrays.copyOf(list, list.length)).contains(lottieOutline), "The json file for Lottie outline animation could not be found: " + lottieOutline, new Object[0]);
            String[] list2 = context.getResources().getAssets().list("");
            s.p(Arrays.asList(Arrays.copyOf(list2, list2.length)).contains(lottieLoading), "The json file for Lottie loading animation could not be found: " + lottieLoading, new Object[0]);
        } catch (IOException unused) {
        }
    }

    private final void checkLabelIntegrity(Context context, Theme.Label label) {
        s.u(label, "The labels attribute cannot be null", new Object[0]);
        checkFontStyleIntegrity(context, label.getTitle());
        checkFontStyleIntegrity(context, label.getUnlockSuccess());
    }

    private final void checkPrimaryButtonStyleIntegrity(Context context, Theme.PrimaryButtonStyle style) {
        checkButtonStyleIntegrity(context, style);
        String errorStateColor = style != null ? style.getErrorStateColor() : null;
        if (errorStateColor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String errorStateColor2 = style != null ? style.getErrorStateColor() : null;
        if (errorStateColor2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String errorStateTextColor = style != null ? style.getErrorStateTextColor() : null;
        if (errorStateTextColor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String highlightedErrorStateTextColor = style != null ? style.getHighlightedErrorStateTextColor() : null;
        if (highlightedErrorStateTextColor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Color.parseColor(errorStateColor);
        Color.parseColor(errorStateColor2);
        Color.parseColor(errorStateTextColor);
        Color.parseColor(highlightedErrorStateTextColor);
    }

    private final void checkSoundIntegrity(Context context, Theme.Sound sound) {
        s.u(sound, "The sound attribute cannot be null", new Object[0]);
        String unlockSuccess = sound.getUnlockSuccess();
        if (unlockSuccess == null) {
            throw new IllegalStateException("unlockSuccess sound cannot be null");
        }
        String unlockError = sound.getUnlockError();
        if (unlockError == null) {
            throw new IllegalStateException("unlockError sound cannot be null");
        }
        try {
            String[] list = context.getResources().getAssets().list("");
            s.p(Arrays.asList(Arrays.copyOf(list, list.length)).contains(unlockSuccess), "The sound file for unlock success could not be found: " + unlockSuccess, new Object[0]);
            String[] list2 = context.getResources().getAssets().list("");
            s.p(Arrays.asList(Arrays.copyOf(list2, list2.length)).contains(unlockError), "The sound file for unlock error could not be found: " + unlockError, new Object[0]);
        } catch (IOException unused) {
        }
    }

    private final void checkStatesIntegrity(Theme.States states) {
        if (states == null) {
            throw new IllegalStateException("Theme state field cannot be null");
        }
        checkGradientIntegrity(states.getActive());
        checkGradientIntegrity(states.getOpening());
        checkGradientIntegrity(states.getInactive());
        checkGradientIntegrity(states.getError());
        checkGradientIntegrity(states.getPulse());
    }

    public final void checkIntegrity(@NotNull Context context, @Nullable Theme theme) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (theme != null) {
            s.u(theme.getId(), "Theme id cannot be null", new Object[0]);
            String backgroundImage = theme.getBackgroundImage();
            if (backgroundImage != null) {
                s.p(context.getResources().getIdentifier(backgroundImage, DRAWABLE, context.getPackageName()) != 0, NO_RESOURCE_ERROR, new Object[0]);
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                sb.append(backgroundImage);
                sb.append(LONG_ASPECT_RATIO_SUFFIX);
                s.p(resources.getIdentifier(sb.toString(), DRAWABLE, context.getPackageName()) != 0, NO_RESOURCE_ERROR, new Object[0]);
            }
            checkCoverLayerIntegrity(context, theme.getCoverLayer());
            checkJsonLayerIntegrity(context, theme.getJsonLayer());
            checkLabelIntegrity(context, theme.getLabel());
            checkButtonIntegrity(context, theme.getButton());
            checkSoundIntegrity(context, theme.getSound());
            checkAnimationIntegrity(context, theme.getAnimation());
        }
    }
}
