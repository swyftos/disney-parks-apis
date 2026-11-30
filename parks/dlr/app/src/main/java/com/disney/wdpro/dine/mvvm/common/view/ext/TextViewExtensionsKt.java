package com.disney.wdpro.dine.mvvm.common.view.ext;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a;\u0010\u0005\u001a\u00020\u0001*\u00020\u00022*\u0010\u0006\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007\"\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"setTextWithVisibility", "", "Landroid/widget/TextView;", "value", "", "setTextWithStyleSpans", "textEntries", "", "Lkotlin/Pair;", "", "", "(Landroid/widget/TextView;[Lkotlin/Pair;)V", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextViewExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextViewExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/view/ext/TextViewExtensionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,36:1\n14060#2,2:37\n*S KotlinDebug\n*F\n+ 1 TextViewExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/view/ext/TextViewExtensionsKt\n*L\n30#1:37,2\n*E\n"})
public final class TextViewExtensionsKt {
    public static final void setTextWithStyleSpans(@NotNull TextView textView, @NotNull Pair<String, Integer>... pairArr) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(pairArr, "textEntries");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (Pair<String, Integer> pair : pairArr) {
            String str = (String) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new StyleSpan(iIntValue), length, str.length() + length, 33);
        }
        textView.setText(spannableStringBuilder);
    }

    public static final void setTextWithVisibility(@NotNull TextView textView, @Nullable CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (charSequence == null || charSequence.length() == 0) {
            ViewExtensionsKt.setAsGone(textView);
        } else {
            textView.setText(charSequence);
            ViewExtensionsKt.setAsVisible(textView);
        }
    }
}
