package com.disney.wdpro.photopasslib.ui.util;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.lal.consent.presentation.ui.models.OnSpanClickListener;
import com.disney.wdpro.support.util.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l4.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0007\u001a\u001e\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u001a\u001e\u0010\r\u001a\u00020\u0001*\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u001a&\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u0015"}, d2 = {"setTextWithIcon", "", "Landroid/widget/TextView;", "iconUrl", "", "contentText", "iconWidth", "", "iconHeight", "setHtml", "html", "onSpanClickListener", "Lcom/disney/wdpro/photopasslib/lal/consent/presentation/ui/models/OnSpanClickListener;", "setPeptasiaText", "code", "color", "makeLinkClickable", "strBuilder", "Landroid/text/SpannableStringBuilder;", "span", "Landroid/text/style/URLSpan;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TextViewExtensionsKt {
    private static final void makeLinkClickable(SpannableStringBuilder spannableStringBuilder, final URLSpan uRLSpan, final OnSpanClickListener onSpanClickListener) {
        spannableStringBuilder.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.photopasslib.ui.util.TextViewExtensionsKt$makeLinkClickable$clickable$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                OnSpanClickListener onSpanClickListener2 = onSpanClickListener;
                if (onSpanClickListener2 != null) {
                    onSpanClickListener2.onSpanClickListener(uRLSpan);
                }
            }
        }, spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
    }

    static /* synthetic */ void makeLinkClickable$default(SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan, OnSpanClickListener onSpanClickListener, int i, Object obj) {
        if ((i & 4) != 0) {
            onSpanClickListener = null;
        }
        makeLinkClickable(spannableStringBuilder, uRLSpan, onSpanClickListener);
    }

    public static final void setHtml(@NotNull TextView textView, @NotNull String str, @Nullable OnSpanClickListener onSpanClickListener) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "html");
        Spanned spannedA = v4.b.a(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedA);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannedA.length(), URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            makeLinkClickable(spannableStringBuilder, uRLSpan, onSpanClickListener);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static /* synthetic */ void setHtml$default(TextView textView, String str, OnSpanClickListener onSpanClickListener, int i, Object obj) {
        if ((i & 2) != 0) {
            onSpanClickListener = null;
        }
        setHtml(textView, str, onSpanClickListener);
    }

    public static final void setPeptasiaText(@NotNull TextView textView, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Typeface typefaceH = h.h(textView.getContext(), R.font.peptasia);
        if (typefaceH != null) {
            textView.setTypeface(typefaceH);
            textView.setText(str != null ? o.c(str, (String) null, 1, (Object) null) : null);
            textView.setTextColor(Color.parseColor(str2));
            textView.setTextSize(2, 32.0f);
        }
    }

    public static final void setTextWithIcon(@NotNull TextView textView, @NotNull String str, @NotNull String str2, int i, int i2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        Intrinsics.checkNotNullParameter(str2, "contentText");
        com.bumptech.glide.b.u(textView).l(str).A0(new ph.c<Drawable>(textView.getContext().getResources().getDimensionPixelSize(i), textView.getContext().getResources().getDimensionPixelSize(i2), str2, textView) { // from class: com.disney.wdpro.photopasslib.ui.util.TextViewExtensionsKt.setTextWithIcon.1
            final /* synthetic */ String $contentText;
            final /* synthetic */ int $iconHeight;
            final /* synthetic */ int $iconWidth;
            final /* synthetic */ TextView $this_setTextWithIcon;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(i, i);
                this.$iconWidth = i;
                this.$iconHeight = i;
                this.$contentText = str2;
                this.$this_setTextWithIcon = textView;
            }

            public void onLoadCleared(Drawable placeholder) {
                this.$this_setTextWithIcon.setText(this.$contentText);
            }

            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, qh.b bVar) {
                onResourceReady((Drawable) obj, (qh.b<? super Drawable>) bVar);
            }

            public void onResourceReady(Drawable resource, qh.b<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                resource.setBounds(0, 0, this.$iconWidth, this.$iconHeight);
                SpannableString spannableString = new SpannableString("  " + this.$contentText);
                spannableString.setSpan(new CenteredImageSpan(resource), 0, 1, 33);
                this.$this_setTextWithIcon.setText(spannableString);
            }
        });
    }
}
