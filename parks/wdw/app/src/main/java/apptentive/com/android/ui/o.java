package apptentive.com.android.ui;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u0003\u001a\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u0003¨\u0006\u000f"}, d2 = {"Landroid/content/Context;", "", "e", "(Landroid/content/Context;)V", "Landroidx/appcompat/view/d;", "f", "(Landroidx/appcompat/view/d;)V", "", "d", "()Z", "a", "", "c", "(Landroid/content/Context;)Ljava/lang/Integer;", "b", "apptentive-core-ui_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class o {
    private static final void a(Context context) {
        Integer numC = c(context);
        if (numC != null) {
            context.getTheme().applyStyle(numC.intValue(), true);
        }
    }

    private static final void b(Context context) {
        int identifier = context.getResources().getIdentifier("ApptentiveThemeOverride", "style", context.getPackageName());
        if (identifier != 0) {
            context.getTheme().applyStyle(identifier, true);
        }
    }

    private static final Integer c(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 130).applicationInfo;
            Integer numValueOf = applicationInfo != null ? Integer.valueOf(applicationInfo.theme) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return null;
            }
            return numValueOf;
        } catch (Exception e) {
            fb.d.e(fb.g.a.d(), "Unable to resolve application default theme", e);
        }
    }

    private static final boolean d() {
        return ApptentiveKitSDKState.INSTANCE.getSharedPrefDataStore().j("com.apptentive.sdk.hostapptheme", "host_app_theme_key", true);
    }

    public static final void e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (!(context instanceof Activity)) {
            context.getTheme().applyStyle(za.c.Theme_Apptentive, true);
        }
        if (d()) {
            a(context);
        }
        context.getTheme().applyStyle(za.c.DisableAndroidBackgroundStyle, true);
        b(context);
    }

    public static final void f(@NotNull androidx.appcompat.view.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        int iC = dVar.c();
        dVar.getTheme().applyStyle(za.c.Theme_Apptentive, true);
        dVar.getTheme().applyStyle(iC, true);
        if (d()) {
            a(dVar);
        }
        dVar.getTheme().applyStyle(za.c.DisableAndroidBackgroundStyle, true);
        b(dVar);
    }
}
