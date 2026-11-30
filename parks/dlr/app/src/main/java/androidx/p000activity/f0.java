package androidx.p000activity;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.f1;
import androidx.core.view.insets.ProtectionLayout;
import androidx.core.view.insets.a;
import androidx.core.view.n1;
import androidx.core.view.x0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/activity/f0;", "Landroidx/activity/e0;", "<init>", "()V", "Landroidx/activity/y0;", "statusBarStyle", "navigationBarStyle", "Landroid/view/Window;", "window", "Landroid/view/View;", "view", "", "statusBarIsDark", "navigationBarIsDark", "", "b", "(Landroidx/activity/y0;Landroidx/activity/y0;Landroid/view/Window;Landroid/view/View;ZZ)V", "activity"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEdgeToEdge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdgeApi35\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,400:1\n1255#2:401\n1256#2:404\n1869#3,2:402\n1#4:405\n*S KotlinDebug\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdgeApi35\n*L\n358#1:401\n358#1:404\n361#1:402,2\n*E\n"})
final class f0 extends e0 {
    @Override // androidx.p000activity.d0, androidx.p000activity.b0, androidx.p000activity.h0
    public void b(@NotNull y0 statusBarStyle, @NotNull y0 navigationBarStyle, @NotNull Window window, @NotNull View view, boolean statusBarIsDark, boolean navigationBarIsDark) {
        Intrinsics.checkNotNullParameter(statusBarStyle, "statusBarStyle");
        Intrinsics.checkNotNullParameter(navigationBarStyle, "navigationBarStyle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(view, "view");
        f1.c(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        int iD = statusBarStyle.d(statusBarIsDark);
        int iD2 = navigationBarStyle.d(navigationBarIsDark);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            Iterator it = x0.a(viewGroup).iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (iD != 0 || iD2 != 0) {
                        List listListOf = CollectionsKt.listOf(new a[]{new a(2, iD), new a(1, iD2), new a(4, iD2), new a(8, iD2)});
                        ProtectionLayout protectionLayout = new ProtectionLayout(((ViewGroup) view).getContext(), listListOf);
                        protectionLayout.setTag(listListOf);
                        viewGroup.addView(protectionLayout);
                        break;
                    }
                    break;
                }
                Object tag = ((View) it.next()).getTag();
                if (tag instanceof List) {
                    List list = (List) tag;
                    if (list.size() == 4 && (list.get(0) instanceof a)) {
                        for (Object obj : (Iterable) tag) {
                            if ((obj instanceof a ? (a) obj : null) != null) {
                                a aVar = (a) obj;
                                int iE = aVar.e();
                                if (iE == 1) {
                                    aVar.p(iD2);
                                } else if (iE == 2) {
                                    aVar.p(iD);
                                } else if (iE == 4) {
                                    aVar.p(iD2);
                                } else if (iE == 8) {
                                    aVar.p(iD2);
                                }
                            }
                        }
                        break;
                    }
                }
            }
        }
        window.setNavigationBarContrastEnforced(navigationBarStyle.getNightMode() == 0);
        n1 n1Var = new n1(window, view);
        n1Var.d(!statusBarIsDark);
        n1Var.c(!navigationBarIsDark);
    }
}
