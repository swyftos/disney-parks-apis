package androidx.view;

import Ka.l;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\r\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\" \u0010\u0011\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u0012\u0004\b\u0010\u0010\f\u001a\u0004\b\u000f\u0010\n\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/activity/F;", "statusBarStyle", "navigationBarStyle", "Lza/G;", "a", "(Landroidx/activity/ComponentActivity;Landroidx/activity/F;Landroidx/activity/F;)V", "", "I", "getDefaultLightScrim", "()I", "getDefaultLightScrim$annotations", "()V", "DefaultLightScrim", "b", "getDefaultDarkScrim", "getDefaultDarkScrim$annotations", "DefaultDarkScrim", "Landroidx/activity/x;", "c", "Landroidx/activity/x;", "Impl", "activity_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f15222a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f15223b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static x f15224c;

    public static final void a(ComponentActivity componentActivity, F statusBarStyle, F navigationBarStyle) {
        C4448t.f(componentActivity, "<this>");
        C4448t.f(statusBarStyle, "statusBarStyle");
        C4448t.f(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        C4448t.e(decorView, "window.decorView");
        l<Resources, Boolean> lVarA = statusBarStyle.a();
        Resources resources = decorView.getResources();
        C4448t.e(resources, "view.resources");
        boolean zBooleanValue = lVarA.invoke(resources).booleanValue();
        l<Resources, Boolean> lVarA2 = navigationBarStyle.a();
        Resources resources2 = decorView.getResources();
        C4448t.e(resources2, "view.resources");
        boolean zBooleanValue2 = lVarA2.invoke(resources2).booleanValue();
        x vVar = f15224c;
        if (vVar == null) {
            vVar = new v();
        }
        x xVar = vVar;
        Window window = componentActivity.getWindow();
        C4448t.e(window, "window");
        xVar.b(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        C4448t.e(window2, "window");
        xVar.a(window2);
    }

    public static /* synthetic */ void b(ComponentActivity componentActivity, F f10, F f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = F.Companion.b(F.INSTANCE, 0, 0, null, 4, null);
        }
        if ((i10 & 2) != 0) {
            f11 = F.Companion.b(F.INSTANCE, f15222a, f15223b, null, 4, null);
        }
        a(componentActivity, f10, f11);
    }
}
