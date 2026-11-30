package com.disney.wdpro.profile_ui.ui.style;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/style/ClickableSpanNoUnderline;", "Landroid/text/style/ClickableSpan;", "url", "", "listener", "Lcom/disney/wdpro/profile_ui/ui/style/ClickableSpanNoUnderline$OnURLClickListener;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/profile_ui/ui/style/ClickableSpanNoUnderline$OnURLClickListener;)V", "getUrl", "()Ljava/lang/String;", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "OnURLClickListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClickableSpanNoUnderline extends ClickableSpan {

    @Nullable
    private final OnURLClickListener listener;

    @NotNull
    private final String url;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/style/ClickableSpanNoUnderline$OnURLClickListener;", "", "onURLClick", "", "view", "Landroid/view/View;", "url", "", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnURLClickListener {
        void onURLClick(@NotNull View view, @NotNull String url);
    }

    public ClickableSpanNoUnderline(@NotNull String str, @Nullable OnURLClickListener onURLClickListener) {
        Intrinsics.checkNotNullParameter(str, "url");
        this.url = str;
        this.listener = onURLClickListener;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Context context = widget.getContext();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.url));
        intent.putExtra("com.android.browser.application_id", context.getPackageName());
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Activity was not found for intent, ");
            sb.append(intent);
        }
        OnURLClickListener onURLClickListener = this.listener;
        if (onURLClickListener != null) {
            onURLClickListener.onURLClick(widget, this.url);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setUnderlineText(false);
    }
}
