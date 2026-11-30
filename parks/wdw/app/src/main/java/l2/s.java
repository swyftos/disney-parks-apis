package l2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.net.URL;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nk0.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u.b;
import u.c;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\" \u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00060\u0006*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroid/content/Context;", "Ljava/net/URL;", "url", "", "b", "(Landroid/content/Context;Ljava/net/URL;)Lkotlin/Unit;", "Landroid/net/Uri;", "c", "(Landroid/content/Context;Landroid/net/Uri;)Lkotlin/Unit;", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "a", "Ljava/util/logging/Logger;", "logger", "(Ljava/net/URL;)Landroid/net/Uri;", "toUri", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/NavigationExtKt\n+ 2 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,75:1\n68#2:76\n60#2,7:77\n1282#3,6:84\n*S KotlinDebug\n*F\n+ 1 NavigationExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/NavigationExtKt\n*L\n56#1:76\n56#1:77,7\n66#1:84,6\n*E\n"})
public final class s {
    private static final Logger a = Logger.getLogger("CustomTab");

    private static final Uri a(URL url) {
        return Uri.parse(url.toString());
    }

    @Nullable
    public static final Unit b(@NotNull Context context, @NotNull URL url) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            a.log(Level.INFO, "Launching url in custom tab: " + a(url));
            String strA = b.a(context, Collections.EMPTY_LIST);
            c cVarA = new c.e().h(true).j(false).e(true).i(context, e.smi_enter_anim, 0).d(context, 0, e.smi_exit_anim).a();
            if (strA != null) {
                cVarA.a.setPackage(strA);
                cVarA.b(context, Uri.parse(url.toString()));
                return Unit.INSTANCE;
            }
            Uri uriA = a(url);
            Intrinsics.checkNotNullExpressionValue(uriA, "<get-toUri>(...)");
            return c(context, uriA);
        } catch (Exception e) {
            a.log(Level.WARNING, "Failed to launch customTab: " + e.getMessage());
            Uri uriA2 = a(url);
            Intrinsics.checkNotNullExpressionValue(uriA2, "<get-toUri>(...)");
            return c(context, uriA2);
        }
    }

    private static final Unit c(Context context, Uri uri) {
        try {
            a.log(Level.INFO, "CustomTab not supported. Opening using default method");
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return null;
            }
            activity.startActivity(new Intent("android.intent.action.VIEW", uri));
            return Unit.INSTANCE;
        } catch (Exception e) {
            a.log(Level.WARNING, "Failed to launch default url activity: " + e.getMessage());
            return Unit.INSTANCE;
        }
    }
}
