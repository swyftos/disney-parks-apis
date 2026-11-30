package com.disney.wdpro.photopasscommons.ext;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroid/widget/TextView;", "", "clickableValue", "", "hasUnderLineText", "Lkotlin/Function0;", "", "action", "a", "(Landroid/widget/TextView;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintLayout", "b", "(Landroid/widget/TextView;Landroidx/constraintlayout/widget/ConstraintLayout;)V", "photopasscommons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class o {

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/photopasscommons/ext/o$a", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "view", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ClickableSpan {
        final /* synthetic */ Function0<Unit> $action;
        final /* synthetic */ boolean $hasUnderLineText;

        a(Function0<Unit> function0, boolean z) {
            this.$action = function0;
            this.$hasUnderLineText = z;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.$action.invoke();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            super.updateDrawState(ds);
            ds.setUnderlineText(this.$hasUnderLineText);
            ds.setFakeBoldText(!this.$hasUnderLineText);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/photopasscommons/ext/o$b", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ ConstraintLayout $constraintLayout;
        final /* synthetic */ Ref.ObjectRef<ViewGroup.LayoutParams> $layoutParams;
        final /* synthetic */ TextView $this_setUpTextViewAdjustWithListener;

        b(TextView textView, Ref.ObjectRef<ViewGroup.LayoutParams> objectRef, ConstraintLayout constraintLayout) {
            this.$this_setUpTextViewAdjustWithListener = textView;
            this.$layoutParams = objectRef;
            this.$constraintLayout = constraintLayout;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CharSequence text = this.$this_setUpTextViewAdjustWithListener.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() > 0) {
                if (this.$this_setUpTextViewAdjustWithListener.getLineCount() > 1) {
                    ((ViewGroup.LayoutParams) this.$layoutParams.element).width = -1;
                } else {
                    ((ViewGroup.LayoutParams) this.$layoutParams.element).width = -2;
                }
                this.$constraintLayout.setLayoutParams((ViewGroup.LayoutParams) this.$layoutParams.element);
            }
            this.$this_setUpTextViewAdjustWithListener.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    public static final void a(@NotNull TextView textView, @NotNull String str, boolean z, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str, "clickableValue");
        Intrinsics.checkNotNullParameter(function0, "action");
        SpannableString spannableString = new SpannableString(textView.getText());
        a aVar = new a(function0, z);
        int iIndexOf$default = StringsKt.indexOf$default(spannableString, str, 0, false, 6, (Object) null);
        spannableString.setSpan(aVar, iIndexOf$default, str.length() + iIndexOf$default, 33);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static final void b(@NotNull TextView textView, @NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(constraintLayout, "constraintLayout");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = constraintLayout.getLayoutParams();
        textView.getViewTreeObserver().addOnPreDrawListener(new b(textView, objectRef, constraintLayout));
    }
}
