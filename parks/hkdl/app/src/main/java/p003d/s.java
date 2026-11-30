package p003d;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b0;
import p008k1.g2;
import p008k1.y;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lk1/g2;", "Landroid/app/Activity;", "a", "Lk1/g2;", "c", "()Lk1/g2;", "LocalActivity", "activity-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocalActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalActivity.kt\nandroidx/activity/compose/LocalActivityKt\n+ 2 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,38:1\n23#2,8:39\n*S KotlinDebug\n*F\n+ 1 LocalActivity.kt\nandroidx/activity/compose/LocalActivityKt\n*L\n36#1:39,8\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g2<Activity> f11636a = b0.i(new Function1() { // from class: d.r
        public final Object invoke(Object obj) {
            return s.b((y) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity b(y yVar) {
        Context baseContext = (Context) yVar.a(AndroidCompositionLocals_androidKt.g());
        while (baseContext instanceof ContextWrapper) {
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        baseContext = null;
        return (Activity) baseContext;
    }

    public static final g2<Activity> c() {
        return f11636a;
    }
}
