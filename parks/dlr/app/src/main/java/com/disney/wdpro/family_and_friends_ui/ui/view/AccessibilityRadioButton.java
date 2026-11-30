package com.disney.wdpro.family_and_friends_ui.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.util.AccessibilityUtils;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u001c\u0010\u0011\u001a\u00020\u00122\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0017J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\rR\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityRadioButton;", "Landroid/widget/RadioButton;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "appendedContentDescriptionAtTheEnd", "getAppendedContentDescriptionAtTheEnd", "()Ljava/lang/String;", "setTextArrayAttribute", "", "onInitializeAccessibilityNodeInfo", "info", "Landroid/view/accessibility/AccessibilityNodeInfo;", "getContentDescription", "", "contentDescriptionAppend", "getContentDescriptionAppend", "appendContentDescriptionAtTheEnd", "contentDescriptionAtTheEnd", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"AppCompatCustomView"})
@SourceDebugExtension({"SMAP\nAccessibilityRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityRadioButton.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityRadioButton\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,100:1\n63#2,9:101\n*S KotlinDebug\n*F\n+ 1 AccessibilityRadioButton.kt\ncom/disney/wdpro/family_and_friends_ui/ui/view/AccessibilityRadioButton\n*L\n43#1:101,9\n*E\n"})
public final class AccessibilityRadioButton extends RadioButton {

    @Nullable
    private String appendedContentDescriptionAtTheEnd;

    public AccessibilityRadioButton(@Nullable Context context) {
        super(context);
    }

    private final String getContentDescriptionAppend() {
        if (isChecked()) {
            String string = getContext().getString(R.string.accessibility_selected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = getContext().getString(R.string.accessibility_unselected);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final void setTextArrayAttribute(Context context, AttributeSet attrs) {
        if (attrs == null || context == null) {
            return;
        }
        int[] iArr = R.styleable.ArrayTextView;
        Intrinsics.checkNotNullExpressionValue(iArr, "ArrayTextView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, iArr, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ArrayTextView_textArray, 0);
        if (resourceId != 0) {
            String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, resourceId, new String[0]);
            setText(strResolveGlueTextFromRes);
            setContentDescription(strResolveGlueTextFromRes);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void appendContentDescriptionAtTheEnd(@NotNull String contentDescriptionAtTheEnd) {
        Intrinsics.checkNotNullParameter(contentDescriptionAtTheEnd, "contentDescriptionAtTheEnd");
        this.appendedContentDescriptionAtTheEnd = contentDescriptionAtTheEnd;
    }

    @Nullable
    public final String getAppendedContentDescriptionAtTheEnd() {
        return this.appendedContentDescriptionAtTheEnd;
    }

    @Override // android.view.View
    @SuppressLint({"GetContentDescriptionOverride"})
    @NotNull
    public CharSequence getContentDescription() {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.a(R.string.accessibility_radiobutton);
        dVar.m(getContentDescriptionAppend());
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Context context = getContext();
        String string2 = getText().toString();
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.RadioGroup");
        int iIndexOfChild = ((RadioGroup) parent).indexOfChild(this) + 1;
        ViewParent parent2 = getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.widget.RadioGroup");
        String contentPositionInSection = AccessibilityUtils.getContentPositionInSection(context, string2, iIndexOfChild, ((RadioGroup) parent2).getChildCount(), string);
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar2.f(contentPositionInSection);
        String str = this.appendedContentDescriptionAtTheEnd;
        if (str != null && str.length() != 0) {
            dVar2.f(this.appendedContentDescriptionAtTheEnd);
        }
        String string3 = dVar2.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    @Override // android.widget.RadioButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(@NotNull AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setCheckable(false);
        info.setClassName(AccessibilityRadioButton.class.getName());
    }

    public AccessibilityRadioButton(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setTextArrayAttribute(context, attributeSet);
    }

    public AccessibilityRadioButton(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setTextArrayAttribute(context, attributeSet);
    }
}
