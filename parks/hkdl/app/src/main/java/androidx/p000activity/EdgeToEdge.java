package androidx.p000activity;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.w0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\u000e\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\" \u0010\u0012\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u0012\u0004\b\u0011\u0010\r\u001a\u0004\b\u0010\u0010\u000b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/activity/s;", "Landroidx/activity/y0;", "statusBarStyle", "navigationBarStyle", "", "c", "(Landroidx/activity/s;Landroidx/activity/y0;Landroidx/activity/y0;)V", "", "a", "I", "getDefaultLightScrim", "()I", "getDefaultLightScrim$annotations", "()V", "DefaultLightScrim", "b", "getDefaultDarkScrim", "getDefaultDarkScrim$annotations", "DefaultDarkScrim", "Landroidx/activity/h0;", "Landroidx/activity/h0;", "Impl", "activity"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "EdgeToEdge")
@SourceDebugExtension({"SMAP\nEdgeToEdge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,400:1\n1#2:401\n1255#3,2:402\n*S KotlinDebug\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdge\n*L\n111#1:402,2\n*E\n"})
public final class EdgeToEdge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f808a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f809b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h0 f810c;

    @JvmOverloads
    @JvmName(name = "enable")
    public static final void b(s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        d(sVar, null, null, 3, null);
    }

    @JvmOverloads
    @JvmName(name = "enable")
    public static final void c(final s sVar, final y0 y0Var, final y0 y0Var2) {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(y0Var, "statusBarStyle");
        Intrinsics.checkNotNullParameter(y0Var2, "navigationBarStyle");
        final View decorView = sVar.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        h0 e0Var = f810c;
        if (e0Var == null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 35) {
                e0Var = new f0();
            } else {
                e0Var = i6 >= 30 ? new e0() : new d0();
            }
            f810c = e0Var;
        }
        final h0 h0Var = e0Var;
        final Runnable runnable = new Runnable() { // from class: androidx.activity.a0
            @Override // java.lang.Runnable
            public final void run() {
                EdgeToEdge.e(h0Var, y0Var, y0Var2, sVar, decorView);
            }
        };
        ViewGroup viewGroup = (ViewGroup) decorView;
        Iterator it = w0.a(viewGroup).iterator();
        while (it.hasNext()) {
            if (((View) it.next()).getTag() instanceof h0) {
                runnable.run();
                Window window = sVar.getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                h0Var.a(window);
            }
        }
        final Context context = viewGroup.getContext();
        View view = new View(context) { // from class: androidx.activity.EdgeToEdge$enableEdgeToEdge$1$2
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                runnable.run();
            }
        };
        view.setTag(h0Var);
        view.setVisibility(8);
        view.setWillNotDraw(true);
        viewGroup.addView(view);
        runnable.run();
        Window window2 = sVar.getWindow();
        Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
        h0Var.a(window2);
    }

    public static /* synthetic */ void d(s sVar, y0 y0Var, y0 y0Var2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            y0Var = y0.Companion.c(y0.INSTANCE, 0, 0, null, 4, null);
        }
        if ((i6 & 2) != 0) {
            y0Var2 = y0.Companion.c(y0.INSTANCE, f808a, f809b, null, 4, null);
        }
        c(sVar, y0Var, y0Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(h0 h0Var, y0 y0Var, y0 y0Var2, s sVar, View view) {
        Window window = sVar.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        Function1<Resources, Boolean> function1A = y0Var.a();
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        boolean zBooleanValue = ((Boolean) function1A.invoke(resources)).booleanValue();
        Function1<Resources, Boolean> function1A2 = y0Var2.a();
        Resources resources2 = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        h0Var.b(y0Var, y0Var2, window, view, zBooleanValue, ((Boolean) function1A2.invoke(resources2)).booleanValue());
    }
}
