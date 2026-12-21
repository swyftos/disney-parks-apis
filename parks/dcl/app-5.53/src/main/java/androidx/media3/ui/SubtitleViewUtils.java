package androidx.media3.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.LanguageFeatureSpan;
import androidx.media3.common.util.Assertions;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.common.base.Predicate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
final class SubtitleViewUtils {
    public static float resolveTextSize(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }

    public static void removeAllEmbeddedStyling(Cue.Builder builder) {
        builder.clearWindowColor();
        if (builder.getText() instanceof Spanned) {
            if (!(builder.getText() instanceof Spannable)) {
                builder.setText(SpannableString.valueOf(builder.getText()));
            }
            removeSpansIf((Spannable) Assertions.checkNotNull(builder.getText()), new Predicate() { // from class: androidx.media3.ui.SubtitleViewUtils$$ExternalSyntheticLambda0
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.m3003$r8$lambda$TgHOhWdEPxVxCaraSXvPLLfvus(obj);
                }
            });
        }
        removeEmbeddedFontSizes(builder);
    }

    /* JADX INFO: renamed from: $r8$lambda$TgHOhWdEPxVxCaraSX-vPLLfvus, reason: not valid java name */
    public static /* synthetic */ boolean m3003$r8$lambda$TgHOhWdEPxVxCaraSXvPLLfvus(Object obj) {
        return !(obj instanceof LanguageFeatureSpan);
    }

    public static void removeEmbeddedFontSizes(Cue.Builder builder) {
        builder.setTextSize(-3.4028235E38f, LinearLayoutManager.INVALID_OFFSET);
        if (builder.getText() instanceof Spanned) {
            if (!(builder.getText() instanceof Spannable)) {
                builder.setText(SpannableString.valueOf(builder.getText()));
            }
            removeSpansIf((Spannable) Assertions.checkNotNull(builder.getText()), new Predicate() { // from class: androidx.media3.ui.SubtitleViewUtils$$ExternalSyntheticLambda1
                public final boolean apply(Object obj) {
                    return SubtitleViewUtils.m3002$r8$lambda$2KRqBfSJVKtfgYwRCZOSzqT5Ww(obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$2KRqBfSJVKt-fgYwRCZOSzqT5Ww, reason: not valid java name */
    public static /* synthetic */ boolean m3002$r8$lambda$2KRqBfSJVKtfgYwRCZOSzqT5Ww(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    private static void removeSpansIf(Spannable spannable, Predicate<Object> predicate) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (predicate.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    private SubtitleViewUtils() {
    }
}
