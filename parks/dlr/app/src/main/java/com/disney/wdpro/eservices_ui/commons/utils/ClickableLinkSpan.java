package com.disney.wdpro.eservices_ui.commons.utils;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/ClickableLinkSpan;", "Landroid/text/SpannableString;", "source", "", "textToFind", "", "onClick", "Lkotlin/Function0;", "", "textColor", "", "textSize", "", "textTypeFace", "Landroid/graphics/Typeface;", "isUnderlineText", "", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Ljava/lang/Float;Landroid/graphics/Typeface;Z)V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClickableLinkSpan extends SpannableString {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableLinkSpan(@NotNull CharSequence charSequence, @Nullable String str, @NotNull final Function0<Unit> function0, @Nullable final Integer num, @Nullable final Float f, @NotNull final Typeface typeface, final boolean z) {
        super(charSequence);
        Intrinsics.checkNotNullParameter(charSequence, "source");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(typeface, "textTypeFace");
        int length = charSequence.length();
        int iIndexOf$default = 0;
        if (str != null && StringsKt.indexOf$default(charSequence, str, 0, false, 6, (Object) null) >= 0) {
            iIndexOf$default = StringsKt.indexOf$default(charSequence, str, 0, false, 6, (Object) null);
            length = iIndexOf$default + str.length();
        }
        setSpan(new ClickableSpan() { // from class: com.disney.wdpro.eservices_ui.commons.utils.ClickableLinkSpan$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                function0.invoke();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                Integer num2 = num;
                Float f2 = f;
                boolean z2 = z;
                Typeface typeface2 = typeface;
                if (num2 != null) {
                    ds.setColor(num2.intValue());
                }
                if (f2 != null) {
                    ds.setTextSize(f2.floatValue());
                }
                ds.setUnderlineText(z2);
                ds.setTypeface(typeface2);
            }
        }, iIndexOf$default, length, 33);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ClickableLinkSpan(CharSequence charSequence, String str, Function0 function0, Integer num, Float f, Typeface typeface, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 2) != 0 ? null : str;
        function0 = (i & 4) != 0 ? new Function0() { // from class: com.disney.wdpro.eservices_ui.commons.utils.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0;
        num = (i & 8) != 0 ? null : num;
        f = (i & 16) != 0 ? null : f;
        if ((i & 32) != 0) {
            typeface = Typeface.DEFAULT_BOLD;
            Intrinsics.checkNotNullExpressionValue(typeface, "DEFAULT_BOLD");
        }
        this(charSequence, str, function0, num, f, typeface, (i & 64) != 0 ? false : z);
    }
}
