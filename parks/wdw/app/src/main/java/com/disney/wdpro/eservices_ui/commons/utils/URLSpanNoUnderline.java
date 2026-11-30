package com.disney.wdpro.eservices_ui.commons.utils;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0003%&'B\u0013\b\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0004\u0010\fJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline;", "Landroid/text/style/URLSpan;", "url", "", "<init>", "(Ljava/lang/String;)V", "textColor", "", "textSize", "", "font", "Landroid/graphics/Typeface;", "(Ljava/lang/String;IFLandroid/graphics/Typeface;)V", "value", "Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickUrlListener;", "onClickUrlListener", "getOnClickUrlListener", "()Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickUrlListener;", "Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickListener;", "onClickListener", "getOnClickListener", "()Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickListener;", "getTextColor", "()I", "getTextSize", "()F", "getFont", "()Landroid/graphics/Typeface;", "updateDrawState", "", "ds", "Landroid/text/TextPaint;", "onClick", "widget", "Landroid/view/View;", "setOnClickUrlListener", "setOnClickListener", "OnClickUrlListener", "OnClickListener", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class URLSpanNoUnderline extends URLSpan {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private Typeface font;

    @Nullable
    private OnClickListener onClickListener;

    @Nullable
    private OnClickUrlListener onClickUrlListener;
    private int textColor;
    private float textSize;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ,\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000fJL\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$Companion;", "", "<init>", "()V", "replaceURLSpans", "Landroid/text/Spannable;", "spannableText", "textColor", "", "textSize", "", "font", "Landroid/graphics/Typeface;", "onClickListener", "Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickListener;", "Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickUrlListener;", "onClickUrlListener", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Spannable replaceURLSpans$default(Companion companion, Spannable spannable, int i, float f, Typeface typeface, OnClickUrlListener onClickUrlListener, OnClickListener onClickListener, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                f = CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA;
            }
            return companion.replaceURLSpans(spannable, i3, f, (i2 & 8) != 0 ? null : typeface, (i2 & 16) != 0 ? null : onClickUrlListener, (i2 & 32) != 0 ? null : onClickListener);
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannable) {
            return replaceURLSpans$default(this, spannable, 0, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, null, null, null, 62, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannable, int i) {
            return replaceURLSpans$default(this, spannable, i, CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, null, null, null, 60, null);
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannable, int i, float f) {
            return replaceURLSpans$default(this, spannable, i, f, null, null, null, 56, null);
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannable, int i, float f, @Nullable Typeface typeface) {
            return replaceURLSpans$default(this, spannable, i, f, typeface, null, null, 48, null);
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannable, int i, float f, @Nullable Typeface typeface, @Nullable OnClickUrlListener onClickUrlListener) {
            return replaceURLSpans$default(this, spannable, i, f, typeface, onClickUrlListener, null, 32, null);
        }

        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannableText, int textColor, float textSize, @Nullable Typeface font, @Nullable OnClickListener onClickListener) {
            return replaceURLSpans(spannableText, textColor, textSize, font, null, onClickListener);
        }

        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannableText, int textColor, float textSize, @Nullable OnClickUrlListener onClickListener) {
            return replaceURLSpans(spannableText, textColor, textSize, null, onClickListener, null);
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final Spannable replaceURLSpans(@Nullable Spannable spannableText, final int textColor, float textSize, @Nullable Typeface font, @Nullable OnClickUrlListener onClickUrlListener, @Nullable OnClickListener onClickListener) {
            if (spannableText != null) {
                URLSpan[] uRLSpanArr = (URLSpan[]) spannableText.getSpans(0, spannableText.length(), URLSpan.class);
                Intrinsics.checkNotNull(uRLSpanArr);
                for (final URLSpan uRLSpan : uRLSpanArr) {
                    spannableText.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.eservices_ui.commons.utils.URLSpanNoUnderline$Companion$replaceURLSpans$clickableSpan$1
                        @Override // android.text.style.ClickableSpan
                        public void onClick(View widget) {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            widget.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(uRLSpan.getURL())));
                        }

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public void updateDrawState(TextPaint ds) {
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            ds.setUnderlineText(true);
                            ds.setColor(textColor);
                        }
                    }, spannableText.getSpanStart(uRLSpan), spannableText.getSpanEnd(uRLSpan), 0);
                    spannableText.removeSpan(uRLSpan);
                }
            }
            return spannableText;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickListener;", "", "onClick", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnClickListener {
        void onClick();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/URLSpanNoUnderline$OnClickUrlListener;", "", "onClickUrl", "", "view", "Landroid/view/View;", "url", "", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnClickUrlListener {
        void onClickUrl(@Nullable View view, @Nullable String url);
    }

    public URLSpanNoUnderline(@Nullable String str) {
        super(str);
        this.textColor = -1;
        this.textSize = -1.0f;
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final Spannable replaceURLSpans(@Nullable Spannable spannable) {
        return INSTANCE.replaceURLSpans(spannable);
    }

    private final void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    private final void setOnClickUrlListener(OnClickUrlListener onClickListener) {
        this.onClickUrlListener = onClickListener;
    }

    @Nullable
    public final Typeface getFont() {
        return this.font;
    }

    @Nullable
    public final OnClickListener getOnClickListener() {
        return this.onClickListener;
    }

    @Nullable
    public final OnClickUrlListener getOnClickUrlListener() {
        return this.onClickUrlListener;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        OnClickUrlListener onClickUrlListener = this.onClickUrlListener;
        if (onClickUrlListener != null) {
            Intrinsics.checkNotNull(onClickUrlListener);
            onClickUrlListener.onClickUrl(widget, getURL());
            return;
        }
        OnClickListener onClickListener = this.onClickListener;
        if (onClickListener == null) {
            super.onClick(widget);
            return;
        }
        Intrinsics.checkNotNull(onClickListener);
        onClickListener.onClick();
        super.onClick(widget);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setUnderlineText(false);
        int i = this.textColor;
        if (i != -1) {
            ds.setColor(i);
        }
        float f = this.textSize;
        if (f != -1.0f) {
            ds.setTextSize(f);
        }
        Typeface typeface = this.font;
        if (typeface != null) {
            ds.setTypeface(typeface);
        }
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final Spannable replaceURLSpans(@Nullable Spannable spannable, int i) {
        return INSTANCE.replaceURLSpans(spannable, i);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final Spannable replaceURLSpans(@Nullable Spannable spannable, int i, float f) {
        return INSTANCE.replaceURLSpans(spannable, i, f);
    }

    public URLSpanNoUnderline(@Nullable String str, int i, float f, @Nullable Typeface typeface) {
        super(str);
        this.textColor = i;
        this.textSize = f;
        this.font = typeface;
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final Spannable replaceURLSpans(@Nullable Spannable spannable, int i, float f, @Nullable Typeface typeface) {
        return INSTANCE.replaceURLSpans(spannable, i, f, typeface);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final Spannable replaceURLSpans(@Nullable Spannable spannable, int i, float f, @Nullable Typeface typeface, @Nullable OnClickUrlListener onClickUrlListener) {
        return INSTANCE.replaceURLSpans(spannable, i, f, typeface, onClickUrlListener);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final Spannable replaceURLSpans(@Nullable Spannable spannable, int i, float f, @Nullable Typeface typeface, @Nullable OnClickUrlListener onClickUrlListener, @Nullable OnClickListener onClickListener) {
        return INSTANCE.replaceURLSpans(spannable, i, f, typeface, onClickUrlListener, onClickListener);
    }
}
