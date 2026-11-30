package p003d;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.p000activity.View;
import androidx.p000activity.v0;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b0;
import p008k1.g2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00058G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ld/w;", "", "<init>", "()V", "Lk1/g2;", "Landroidx/activity/v0;", "b", "Lk1/g2;", "LocalOnBackPressedDispatcherOwner", "c", "(Landroidx/compose/runtime/Composer;I)Landroidx/activity/v0;", "current", "activity-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,176:1\n75#2:177\n75#2:178\n75#2:179\n23#3,8:180\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n*L\n60#1:177\n61#1:178\n62#1:179\n62#1:180,8\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f11639a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final g2<v0> LocalOnBackPressedDispatcherOwner = b0.h(null, new Function0() { // from class: d.v
        public final Object invoke() {
            return w.b();
        }
    }, 1, null);

    private w() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 b() {
        return null;
    }

    @JvmName(name = "getCurrent")
    public final v0 c(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-2068013981, i6, -1, "androidx.activity.compose.LocalOnBackPressedDispatcherOwner.<get-current> (BackHandler.kt:59)");
        }
        v0 v0VarA = (v0) composer.p(LocalOnBackPressedDispatcherOwner);
        if (v0VarA == null) {
            composer.v(1208426157);
            v0VarA = View.a((android.view.View) composer.p(AndroidCompositionLocals_androidKt.k()));
        } else {
            composer.v(1208423708);
        }
        composer.t();
        if (v0VarA == null) {
            composer.v(1208428160);
            Object baseContext = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof v0) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            v0VarA = (v0) baseContext;
        } else {
            composer.v(1208423789);
        }
        composer.t();
        if (d.P()) {
            d.X();
        }
        return v0VarA;
    }
}
