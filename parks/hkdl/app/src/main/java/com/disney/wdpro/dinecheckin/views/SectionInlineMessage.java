package com.disney.wdpro.dinecheckin.views;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import op.d;
import op.e;
import op.g;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "message", "", "e", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "disclaimer", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "disclaimerIcon", "Landroid/widget/ImageView;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SectionInlineMessage extends ConstraintLayout {
    private final TextView disclaimer;
    private final ImageView disclaimerIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SectionInlineMessage(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_inline_message, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(d.disclaimerText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.disclaimer = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(d.disclaimerIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.disclaimerIcon = (ImageView) viewFindViewById2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(String message) {
        if (message == null || StringsKt.isBlank(message)) {
            ViewExtKt.f(this);
            return;
        }
        this.disclaimer.setText(message);
        ViewExtKt.g(this);
        ImageView imageView = this.disclaimerIcon;
        ViewExtKt.m(imageView, "", null, 2, null);
        imageView.setContentDescription(imageView.getContext().getString(g.dine_check_in_inline_message_icon_description));
    }
}
