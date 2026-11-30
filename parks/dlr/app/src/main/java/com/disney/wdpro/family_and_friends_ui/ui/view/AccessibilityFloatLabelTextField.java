package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import com.disney.wdpro.support.input.ContentAwareTextField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityFloatLabelTextField;", "Lcom/disney/wdpro/support/input/ContentAwareTextField;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/support/accessibility/d;", "builder", "", "appendAccessibilityTextBeforeValue", "(Lcom/disney/wdpro/support/accessibility/d;)V", "", "accessibilityExtraResourceBeforeValue", "Ljava/lang/String;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityFloatLabelTextField extends ContentAwareTextField {

    @Nullable
    private String accessibilityExtraResourceBeforeValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityFloatLabelTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    protected void appendAccessibilityTextBeforeValue(@NotNull com.disney.wdpro.support.accessibility.d builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        String str = this.accessibilityExtraResourceBeforeValue;
        if (str != null) {
            builder.m(str);
        }
        super/*com.disney.wdpro.support.input.AbstractFloatLabelTextField*/.appendAccessibilityTextBeforeValue(builder);
    }
}
