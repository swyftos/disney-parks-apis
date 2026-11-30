package com.disney.wdpro.park.checklist.adapters;

import android.content.Context;
import android.widget.TextView;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.park.t6;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroid/widget/TextView;", "Lcom/disney/wdpro/support/dashboard/Text;", "text", "Lcom/disney/wdpro/facility/flex/TextDTO;", "textUI", "", "a", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/facility/flex/TextDTO;)V", "", "textColor", "background", "c", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final void a(@NotNull TextView textView, @Nullable Text text, @Nullable TextDTO textDTO) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (text != null) {
            textView.setText(text.getText());
            String accessibilityText = text.getAccessibilityText();
            if (accessibilityText != null) {
                textView.setContentDescription(accessibilityText);
            }
        }
        if (textDTO != null) {
            c(textView, textDTO.getTextColor(), textDTO.getBackgroundColor());
        }
    }

    public static /* synthetic */ void b(TextView textView, Text text, TextDTO textDTO, int i, Object obj) {
        if ((i & 2) != 0) {
            textDTO = null;
        }
        a(textView, text, textDTO);
    }

    public static final void c(@NotNull TextView textView, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        ColorUI colorUI = new ColorUI(str);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(colorUI.getColor(context, t6.black));
        ColorUI colorUI2 = new ColorUI(str2);
        Context context2 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setBackgroundColor(colorUI2.getColor(context2, t6.transparent));
    }
}
