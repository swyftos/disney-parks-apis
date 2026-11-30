package com.disney.wdpro.ma.view_commons;

import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J$\u0010\f\u001a\u00020\u0003*\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/MAViewCommonsViewExtensions;", "", "showTextOnlyIfPresent", "", "Landroid/widget/TextView;", "txt", "", "visibilityOnFailure", "", "setTextWithContentDescription", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "contentDesc", "showOnlyIf", "Landroid/view/View;", "predicate", "Lkotlin/Function0;", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAViewCommonsViewExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void setTextWithContentDescription(@NotNull MAViewCommonsViewExtensions mAViewCommonsViewExtensions, @NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textView, "$receiver");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "txt");
            Intrinsics.checkNotNullParameter(str, "contentDesc");
            MAViewCommonsViewExtensions.super.setTextWithContentDescription(textView, textWithAccessibility, str);
        }

        @Deprecated
        public static void showOnlyIf(@NotNull MAViewCommonsViewExtensions mAViewCommonsViewExtensions, @NotNull View view, int i, @NotNull Function0<Boolean> function0) {
            Intrinsics.checkNotNullParameter(view, "$receiver");
            Intrinsics.checkNotNullParameter(function0, "predicate");
            MAViewCommonsViewExtensions.super.showOnlyIf(view, i, function0);
        }

        @Deprecated
        public static void showTextOnlyIfPresent(@NotNull MAViewCommonsViewExtensions mAViewCommonsViewExtensions, @NotNull TextView textView, @NotNull String str, int i) {
            Intrinsics.checkNotNullParameter(textView, "$receiver");
            Intrinsics.checkNotNullParameter(str, "txt");
            MAViewCommonsViewExtensions.super.showTextOnlyIfPresent(textView, str, i);
        }
    }

    static /* synthetic */ void showOnlyIf$default(MAViewCommonsViewExtensions mAViewCommonsViewExtensions, View view, int i, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showOnlyIf");
        }
        if ((i2 & 1) != 0) {
            i = 8;
        }
        mAViewCommonsViewExtensions.showOnlyIf(view, i, function0);
    }

    static /* synthetic */ void showTextOnlyIfPresent$default(MAViewCommonsViewExtensions mAViewCommonsViewExtensions, TextView textView, String str, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTextOnlyIfPresent");
        }
        if ((i2 & 2) != 0) {
            i = 8;
        }
        mAViewCommonsViewExtensions.showTextOnlyIfPresent(textView, str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean showTextOnlyIfPresent$lambda$0(TextView textView) {
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text.length() > 0;
    }

    default void setTextWithContentDescription(@NotNull TextView textView, @NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "txt");
        Intrinsics.checkNotNullParameter(str, "contentDesc");
        textView.setText(textWithAccessibility.getText());
        textView.setContentDescription(str);
    }

    default void showOnlyIf(@NotNull View view, int i, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(function0, "predicate");
        if (((Boolean) function0.invoke()).booleanValue()) {
            i = 0;
        }
        view.setVisibility(i);
    }

    default void showTextOnlyIfPresent(@NotNull final TextView textView, @NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "txt");
        textView.setText(str);
        showOnlyIf(textView, i, new Function0() { // from class: com.disney.wdpro.ma.view_commons.a
            public final Object invoke() {
                return Boolean.valueOf(MAViewCommonsViewExtensions.showTextOnlyIfPresent$lambda$0(textView));
            }
        });
    }
}
