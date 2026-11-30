package com.disney.wdpro.fnb.commons.views;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.r0;
import com.bumptech.glide.request.h;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.friendsservices.utils.Constants;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ph.j;
import zg.q;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a#\u0010\n\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\u000e\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0003\u001a#\u0010\u0015\u001a\u00020\u0001*\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0019\u001a\u00020\u0001*\u00020\u00112\b\b\u0003\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001d\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001f\u0010\u0003\u001ag\u0010*\u001a\u00020\u0001*\u00020 2\u0006\u0010!\u001a\u00020\u00122\b\b\u0001\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u00062\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010$2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\u0004\u0012\u00020\u00010&2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010$H\u0007¢\u0006\u0004\b*\u0010+\u001a#\u0010.\u001a\u00020\u0001*\u00020\u00002\u0006\u0010,\u001a\u00020\u00122\b\b\u0002\u0010-\u001a\u00020\u0012¢\u0006\u0004\b.\u0010/\"\u0014\u00100\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Landroid/view/View;", "", "j", "(Landroid/view/View;)V", "i", "Landroid/view/ViewGroup;", "", "layoutId", "", "attachToRoot", "g", "(Landroid/view/ViewGroup;IZ)Landroid/view/View;", "", ComposeSessionReplayConstants.CSS.HEIGHT, "m", "(Landroid/view/View;F)V", "e", "Landroid/widget/TextView;", "", "peptasia", "default", "s", "(Landroid/widget/TextView;Ljava/lang/String;Ljava/lang/String;)V", "linkColor", "underline", "v", "(Landroid/widget/TextView;IZ)V", "Landroid/view/View$OnClickListener;", "listener", "k", "(Landroid/view/View;Landroid/view/View$OnClickListener;)V", "f", "Landroid/widget/ImageView;", "url", "placeHolder", "loopCount", "Lkotlin/Function0;", "onResourceReady", "Lkotlin/Function1;", "Lzg/q;", "onLoadFailed", "onAnimationEnd", "n", "(Landroid/widget/ImageView;Ljava/lang/String;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "roleDescription", HexAttribute.HEX_ATTR_CLASS_NAME, "t", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "BUTTON_ROLE", "Ljava/lang/String;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewExtKt {

    @NotNull
    private static final String BUTTON_ROLE = "button";

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J7\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/disney/wdpro/fnb/commons/views/ViewExtKt$a", "Lcom/bumptech/glide/request/h;", "Lkh/c;", "Lzg/q;", "e", "", "model", "Lph/j;", "target", "", "isFirstResource", "onLoadFailed", "(Lzg/q;Ljava/lang/Object;Lph/j;Z)Z", "resource", "Lxg/a;", "dataSource", "a", "(Lkh/c;Ljava/lang/Object;Lph/j;Lxg/a;Z)Z", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements h<kh.c> {
        final /* synthetic */ int $loopCount;
        final /* synthetic */ Function0<Unit> $onAnimationEnd;
        final /* synthetic */ Function1<q, Unit> $onLoadFailed;
        final /* synthetic */ Function0<Unit> $onResourceReady;

        /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.views.ViewExtKt$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/fnb/commons/views/ViewExtKt$a$a", "Landroidx/vectordrawable/graphics/drawable/b;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "onAnimationEnd", "(Landroid/graphics/drawable/Drawable;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0009a extends androidx.vectordrawable.graphics.drawable.b {
            final /* synthetic */ Function0<Unit> $onAnimationEnd;

            C0009a(Function0<Unit> function0) {
                this.$onAnimationEnd = function0;
            }

            public void onAnimationEnd(Drawable drawable) {
                this.$onAnimationEnd.invoke();
            }
        }

        a(Function1<? super q, Unit> function1, int i, Function0<Unit> function0, Function0<Unit> function2) {
            this.$onLoadFailed = function1;
            this.$loopCount = i;
            this.$onResourceReady = function0;
            this.$onAnimationEnd = function2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onResourceReady(kh.c resource, Object model, j<kh.c> target, xg.a dataSource, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            int i = this.$loopCount;
            if (i <= 0) {
                i = -1;
            }
            resource.o(i);
            resource.l(new C0009a(this.$onAnimationEnd));
            this.$onResourceReady.invoke();
            return false;
        }

        public boolean onLoadFailed(q e, Object model, j<kh.c> target, boolean isFirstResource) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(target, "target");
            this.$onLoadFailed.invoke(e);
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/fnb/commons/views/ViewExtKt$b", "Landroidx/core/view/a;", "Landroid/view/View;", "v", "Ly4/j;", "info", "", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ly4/j;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends androidx.core.view.a {
        final /* synthetic */ String $className;
        final /* synthetic */ String $roleDescription;

        b(String str, String str2) {
            this.$className = str;
            this.$roleDescription = str2;
        }

        public void onInitializeAccessibilityNodeInfo(View v, y4.j info) {
            Intrinsics.checkNotNullParameter(v, "v");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(v, info);
            info.q0(this.$className);
            info.S0(this.$roleDescription);
        }
    }

    public static final void e(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.performAccessibilityAction(64, null);
        view.sendAccessibilityEvent(4);
    }

    public static final void f(@Nullable View view) {
        if (view != null) {
            view.performHapticFeedback(Build.VERSION.SDK_INT >= 30 ? 16 : 1);
        }
    }

    @NotNull
    public static final View g(@NotNull ViewGroup viewGroup, int i, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static /* synthetic */ View h(ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return g(viewGroup, i, z);
    }

    public static final void i(@Nullable View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void j(@Nullable View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static final void k(@Nullable View view, @NotNull final View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "listener");
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.fnb.commons.views.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewExtKt.l(onClickListener, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(View.OnClickListener onClickListener, View view) {
        view.performHapticFeedback(Build.VERSION.SDK_INT >= 30 ? 16 : 1);
        onClickListener.onClick(view);
    }

    public static final void m(@Nullable View view, float f) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = (int) f;
    }

    @JvmOverloads
    public static final void n(@NotNull ImageView imageView, @NotNull String str, int i, int i2, @NotNull Function0<Unit> function0, @NotNull Function1<? super q, Unit> function1, @NotNull Function0<Unit> function2) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(function0, "onResourceReady");
        Intrinsics.checkNotNullParameter(function1, "onLoadFailed");
        Intrinsics.checkNotNullParameter(function2, "onAnimationEnd");
        com.bumptech.glide.b.u(imageView).d().Y(i).o0(new a(function1, i2, function0, function2)).G0(str).z0(imageView);
    }

    public static /* synthetic */ void o(ImageView imageView, String str, int i, int i2, Function0 function0, Function1 function1, Function0 function2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.fnb.commons.views.a
                public final Object invoke() {
                    return ViewExtKt.p();
                }
            };
        }
        Function0 function3 = function0;
        if ((i3 & 16) != 0) {
            function1 = new Function1() { // from class: com.disney.wdpro.fnb.commons.views.b
                public final Object invoke(Object obj2) {
                    return ViewExtKt.q((q) obj2);
                }
            };
        }
        Function1 function4 = function1;
        if ((i3 & 32) != 0) {
            function2 = new Function0() { // from class: com.disney.wdpro.fnb.commons.views.c
                public final Object invoke() {
                    return ViewExtKt.r();
                }
            };
        }
        n(imageView, str, i, i4, function3, function4, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(q qVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r() {
        return Unit.INSTANCE;
    }

    public static final void s(@NotNull TextView textView, @Nullable String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(str2, "default");
        textView.setText(new SpannedString(y.l("&#" + y.n(str, str2) + Constants.SEMICOLON_STRING)));
    }

    public static final void t(@NotNull View view, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(str, "roleDescription");
        Intrinsics.checkNotNullParameter(str2, HexAttribute.HEX_ATTR_CLASS_NAME);
        r0.n0(view, new b(str2, str));
    }

    public static /* synthetic */ void u(View view, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = BUTTON_ROLE;
        }
        t(view, str, str2);
    }

    public static final void v(@NotNull TextView textView, final int i, final boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        SpannableString spannableString = new SpannableString(textView.getText());
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        for (URLSpan uRLSpan : uRLSpanArr) {
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            final String url = uRLSpan.getURL();
            spannableString.setSpan(new URLSpan(url) { // from class: com.disney.wdpro.fnb.commons.views.ViewExtKt$urlSpanNoUnderline$newSpan$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(z);
                    textPaint.setColor(i);
                }
            }, spanStart, spanEnd, 0);
        }
        textView.setText(spannableString);
    }

    public static /* synthetic */ void w(TextView textView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Color.rgb(0, 121, 188);
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        v(textView, i, z);
    }
}
