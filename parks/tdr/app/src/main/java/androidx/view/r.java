package androidx.view;

import Ka.l;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\r\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\" \u0010\u0011\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\b\u0012\u0004\b\u0010\u0010\f\u001a\u0004\b\u000f\u0010\n\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/activity/F;", "statusBarStyle", "navigationBarStyle", "Lza/G;", "a", "(Landroidx/activity/ComponentActivity;Landroidx/activity/F;Landroidx/activity/F;)V", "", "I", "getDefaultLightScrim", "()I", "getDefaultLightScrim$annotations", "()V", "DefaultLightScrim", "b", "getDefaultDarkScrim", "getDefaultDarkScrim$annotations", "DefaultDarkScrim", "Landroidx/activity/x;", "c", "Landroidx/activity/x;", "Impl", "activity_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f5870a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f5871b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static x f5872c;

    public static final void a(ComponentActivity componentActivity, F f5, F f6) {
        t.f(componentActivity, "<this>");
        t.f(f5, "statusBarStyle");
        t.f(f6, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        t.e(decorView, "window.decorView");
        l<Resources, Boolean> lVarA = f5.a();
        Resources resources = decorView.getResources();
        t.e(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) lVarA.invoke(resources)).booleanValue();
        l<Resources, Boolean> lVarA2 = f6.a();
        Resources resources2 = decorView.getResources();
        t.e(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) lVarA2.invoke(resources2)).booleanValue();
        x vVar = f5872c;
        if (vVar == null) {
            vVar = new v();
        }
        x xVar = vVar;
        Window window = componentActivity.getWindow();
        t.e(window, "window");
        xVar.b(f5, f6, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        t.e(window2, "window");
        xVar.a(window2);
    }

    public static /* synthetic */ void b(ComponentActivity componentActivity, F f5, F f6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            f5 = F.Companion.b(F.INSTANCE, 0, 0, null, 4, null);
        }
        if ((i5 & 2) != 0) {
            f6 = F.Companion.b(F.INSTANCE, f5870a, f5871b, null, 4, null);
        }
        a(componentActivity, f5, f6);
    }
}
