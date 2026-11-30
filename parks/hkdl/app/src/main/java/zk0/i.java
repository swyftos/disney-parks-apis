package zk0;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\b\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u000f*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u001b\u001a\u00020\u0018*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroid/view/Window;", "Lkotlin/Function1;", "Landroid/view/View;", "", "onDecorViewReady", "f", "(Landroid/view/Window;Lkotlin/jvm/functions/Function1;)V", "", "a", "Lkotlin/Lazy;", "b", "()Ljava/lang/String;", "tooltipString", "(Landroid/view/View;)Landroid/view/Window;", "phoneWindow", "Lzk0/h;", "e", "(Landroid/view/View;)Lzk0/h;", "windowType", "", "Lzk0/g;", "c", "(Landroid/view/Window;)Ljava/util/List;", "touchEventInterceptors", "", "d", "(Landroid/view/View;)I", "windowAttachCount", "curtains_release"}, k = 2, mv = {1, 4, 1})
public final class i {
    private static final Lazy a = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) b.a);

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"curtains/WindowsKt$onDecorViewReady$1$1", "Lzk0/d;", "", "onContentChanged", "()V", "curtains_release"}, k = 1, mv = {1, 4, 1})
    public static final class a implements d {
        final /* synthetic */ al0.d a;
        final /* synthetic */ Window b;
        final /* synthetic */ Function1 c;

        a(al0.d dVar, Window window, Function1 function1) {
            this.a = dVar;
            this.b = window;
            this.c = function1;
        }

        @Override // zk0.d
        public void onContentChanged() {
            this.a.b().remove(this);
            Function1 function1 = this.c;
            View viewPeekDecorView = this.b.peekDecorView();
            Intrinsics.checkNotNullExpressionValue(viewPeekDecorView, "peekDecorView()");
            function1.invoke(viewPeekDecorView);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    static final class b extends Lambda implements Function0<String> {
        public static final b a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            try {
                return Resources.getSystem().getString(Resources.getSystem().getIdentifier("tooltip_popup_title", "string", "android"));
            } catch (Resources.NotFoundException unused) {
                return "Tooltip";
            }
        }
    }

    public static final Window a(View phoneWindow) {
        Intrinsics.checkNotNullParameter(phoneWindow, "$this$phoneWindow");
        al0.f fVar = al0.f.c;
        View rootView = phoneWindow.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        return fVar.e(rootView);
    }

    private static final String b() {
        return (String) a.getValue();
    }

    public static final List<g> c(Window touchEventInterceptors) {
        Intrinsics.checkNotNullParameter(touchEventInterceptors, "$this$touchEventInterceptors");
        return al0.c.INSTANCE.c(touchEventInterceptors).d();
    }

    public static final int d(View windowAttachCount) {
        Intrinsics.checkNotNullParameter(windowAttachCount, "$this$windowAttachCount");
        return android.view.a.a(windowAttachCount);
    }

    public static final h e(View windowType) {
        Intrinsics.checkNotNullParameter(windowType, "$this$windowType");
        View rootView = windowType.getRootView();
        if (Intrinsics.areEqual(rootView.getClass().getName(), "androidx.compose.ui.window.PopupLayout")) {
            return h.POPUP_WINDOW;
        }
        al0.f fVar = al0.f.c;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        if (fVar.b(rootView)) {
            return h.PHONE_WINDOW;
        }
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams)) {
            layoutParams = null;
        }
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        if (layoutParams2 == null) {
            return h.UNKNOWN;
        }
        CharSequence title = layoutParams2.getTitle();
        if (Intrinsics.areEqual(title, "Toast")) {
            return h.TOAST;
        }
        if (!Intrinsics.areEqual(title, b()) && !Intrinsics.areEqual(title, "TooltipPopup")) {
            Intrinsics.checkNotNullExpressionValue(title, "title");
            return StringsKt.startsWith$default(title, (CharSequence) "PopupWindow:", false, 2, (Object) null) ? h.POPUP_WINDOW : h.UNKNOWN;
        }
        return h.TOOLTIP;
    }

    public static final void f(Window onDecorViewReady, Function1<? super View, Unit> onDecorViewReady2) {
        Intrinsics.checkNotNullParameter(onDecorViewReady, "$this$onDecorViewReady");
        Intrinsics.checkNotNullParameter(onDecorViewReady2, "onDecorViewReady");
        View viewPeekDecorView = onDecorViewReady.peekDecorView();
        if (viewPeekDecorView != null) {
            onDecorViewReady2.invoke(viewPeekDecorView);
        } else {
            al0.d dVarC = al0.c.INSTANCE.c(onDecorViewReady);
            dVarC.b().add(new a(dVarC, onDecorViewReady, onDecorViewReady2));
        }
    }
}
