package com.disney.wdpro.profile_ui.ui.views;

import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u00020\r2\b\b\u0001\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\n\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/AccessibilityStatefulBehavior;", "", "view", "Landroid/widget/TextView;", "viewText", "", "defaultDisableMessage", "componentName", "<init>", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getView", "()Landroid/widget/TextView;", "setEnabled", "", "enabled", "", "errorMessage", "setOnClickListener", "onClickListener", "Landroid/view/View$OnClickListener;", "setViewText", "setText", "textResource", "", "Landroid/view/View;", "setDisabledMessage", "disabledMessage", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AccessibilityStatefulBehavior {

    @NotNull
    private final String componentName;

    @NotNull
    private String defaultDisableMessage;

    @NotNull
    private final TextView view;

    @NotNull
    private String viewText;

    public AccessibilityStatefulBehavior(@NotNull TextView textView, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(textView, "view");
        Intrinsics.checkNotNullParameter(str, "viewText");
        Intrinsics.checkNotNullParameter(str2, "defaultDisableMessage");
        Intrinsics.checkNotNullParameter(str3, "componentName");
        this.view = textView;
        this.viewText = str;
        this.defaultDisableMessage = str2;
        this.componentName = str3;
    }

    @NotNull
    public final TextView getView() {
        return this.view;
    }

    public final void setDisabledMessage(@NotNull String disabledMessage) {
        Intrinsics.checkNotNullParameter(disabledMessage, "disabledMessage");
        this.defaultDisableMessage = disabledMessage;
    }

    public final void setEnabled(boolean enabled, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.view.setEnabled(enabled);
        TextView textView = this.view;
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(textView.getContext());
        dVar.f(this.viewText);
        if (!enabled) {
            dVar.m(errorMessage);
        }
        dVar.m(this.componentName);
        textView.setContentDescription(dVar.toString());
    }

    public final void setOnClickListener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.view.setOnClickListener(onClickListener);
    }

    public final void setText(int textResource) {
        String string = this.view.getResources().getString(textResource);
        Intrinsics.checkNotNull(string);
        setViewText(string);
        this.view.setText(string);
    }

    public final void setViewText(@NotNull String viewText) {
        Intrinsics.checkNotNullParameter(viewText, "viewText");
        this.viewText = viewText;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    public final void setEnabled(boolean enabled) {
        setEnabled(enabled, this.defaultDisableMessage);
    }
}
