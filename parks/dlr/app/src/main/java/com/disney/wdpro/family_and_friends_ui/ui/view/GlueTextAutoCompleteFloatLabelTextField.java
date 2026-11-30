package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0014J\u0016\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rJ\u001e\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAutoCompleteFloatLabelTextField;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "initializeEditText", "Landroid/widget/EditText;", "setAutoCompleteOptions", "", "autoCompleteOptions", "", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlueTextAutoCompleteFloatLabelTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlueTextAutoCompleteFloatLabelTextField.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAutoCompleteFloatLabelTextField\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,78:1\n63#2,9:79\n*S KotlinDebug\n*F\n+ 1 GlueTextAutoCompleteFloatLabelTextField.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAutoCompleteFloatLabelTextField\n*L\n23#1:79,9\n*E\n"})
public final class GlueTextAutoCompleteFloatLabelTextField extends FloatLabelTextField {
    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public GlueTextAutoCompleteFloatLabelTextField(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    @NotNull
    protected EditText initializeEditText(@Nullable Context context) {
        AutoCompleteTextView autoCompleteTextView = new AutoCompleteTextView(context);
        autoCompleteTextView.setImeOptions(5);
        return autoCompleteTextView;
    }

    public final void setAutoCompleteOptions(@NotNull List<String> autoCompleteOptions) {
        Intrinsics.checkNotNullParameter(autoCompleteOptions, "autoCompleteOptions");
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        Intrinsics.checkNotNull(editText, "null cannot be cast to non-null type android.widget.AutoCompleteTextView");
        ((AutoCompleteTextView) editText).setAdapter(new ArrayAdapter(((AbstractFloatLabelTextField) this).context, R.layout.simple_dropdown_item_1line, new ArrayList(autoCompleteOptions)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GlueTextAutoCompleteFloatLabelTextField(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            int[] iArr = com.disney.wdpro.family_and_friends_ui.R.styleable.FloatingLabelTextField;
            Intrinsics.checkNotNullExpressionValue(iArr, "FloatingLabelTextField");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.disney.wdpro.family_and_friends_ui.R.styleable.FloatingLabelTextField_floatingLabel, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(com.disney.wdpro.family_and_friends_ui.R.styleable.FloatingLabelTextField_validationMessage, 0);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(com.disney.wdpro.family_and_friends_ui.R.styleable.FloatingLabelTextField_enableReplacingFinalLabelAsteriskWithRequired, false);
            if (resourceId != 0) {
                String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId, new String[0]);
                setLabel(z ? ProfileGlueTextUtilsKt.asRequiredLabel(strResolveGlueTextFromRes) : strResolveGlueTextFromRes);
            }
            if (resourceId2 != 0) {
                setErrorMessage(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId2, new String[0]));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setAutoCompleteOptions(@NotNull List<String> autoCompleteOptions, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(autoCompleteOptions, "autoCompleteOptions");
        Intrinsics.checkNotNullParameter(context, "context");
        EditText editText = ((AbstractFloatLabelTextField) this).editText;
        Intrinsics.checkNotNull(editText, "null cannot be cast to non-null type android.widget.AutoCompleteTextView");
        ((AutoCompleteTextView) editText).setAdapter(new ArrayAdapter(context, R.layout.simple_dropdown_item_1line, new ArrayList(autoCompleteOptions)));
    }

    public /* synthetic */ GlueTextAutoCompleteFloatLabelTextField(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
