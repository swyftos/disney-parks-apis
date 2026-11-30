package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.PickerTextField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000eR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/StringPickerTextField;", "Lcom/disney/wdpro/support/input/PickerTextField;", "", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "popupTitle", "stringEntries", "", "[Ljava/lang/String;", "loadTitles", "", "setStringEntries", "resourceId", "", "updateContent", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StringPickerTextField extends PickerTextField<String> {
    private static final int NO_RESOURCE_FOUND = -1;

    @Nullable
    private String popupTitle;

    @NotNull
    private String[] stringEntries;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringPickerTextField(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.stringEntries = new String[]{""};
        loadTitles(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void loadTitles(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.StringPickerTextField, 0, 0);
        try {
            setStringEntries(typedArrayObtainStyledAttributes.getResourceId(R.styleable.StringPickerTextField_valuesStringArray, -1));
            String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.StringPickerTextField_popupTitle, 0), new String[0]);
            String string = context.getString(h70.l.default_validation_error_message);
            if (string == null) {
                string = "";
            }
            String strE = com.disney.wdpro.commons.utils.m.e(string, new Object[]{strResolveGlueTextFromRes});
            this.popupTitle = strResolveGlueTextFromRes;
            if (!isEmptyAllowed()) {
                strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.asRequiredLabel(strResolveGlueTextFromRes);
            }
            setLabel(strResolveGlueTextFromRes);
            setErrorMessage(strE);
            loadContent(this.stringEntries, this.popupTitle, getContext());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setStringEntries(int resourceId) {
        if (resourceId != -1) {
            String[] stringArray = ((AbstractFloatLabelTextField) this).context.getResources().getStringArray(resourceId);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            this.stringEntries = stringArray;
        }
    }

    public final void updateContent() {
        loadContent(this.stringEntries, this.popupTitle, ((AbstractFloatLabelTextField) this).context);
    }
}
