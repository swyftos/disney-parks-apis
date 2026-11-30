package q0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.j0;
import j3.e3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s0.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lr0/a;", "Landroid/content/Context;", "context", "", "editable", "", "text", "Lj3/e3;", "selection", "", "b", "(Lr0/a;Landroid/content/Context;ZLjava/lang/CharSequence;J)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProcessText.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProcessText.android.kt\nandroidx/compose/foundation/text/contextmenu/ProcessText_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,128:1\n71#2,5:129\n*S KotlinDebug\n*F\n+ 1 ProcessText.android.kt\nandroidx/compose/foundation/text/contextmenu/ProcessText_androidKt\n*L\n58#1:129,5\n*E\n"})
public final class e {
    public static final void b(@NotNull r0.a aVar, @NotNull Context context, final boolean z5, @NotNull final CharSequence charSequence, final long j6) {
        if (!j0.isSmartSelectionEnabled || e3.h(j6) || charSequence.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List<ResolveInfo> listJ = c.f21114a.j(context2);
        if (listJ.isEmpty()) {
            return;
        }
        aVar.d();
        int size = listJ.size();
        int i6 = 0;
        while (i6 < size) {
            final ResolveInfo resolveInfo = listJ.get(i6);
            r0.c.b(aVar, new s0.a(i6), resolveInfo.loadLabel(packageManager).toString(), 0, new Function1() { // from class: q0.d
                public final Object invoke(Object obj) {
                    return e.c(context2, resolveInfo, z5, charSequence, j6, (g) obj);
                }
            }, 4, null);
            i6++;
            context2 = context;
        }
        aVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Context context, ResolveInfo resolveInfo, boolean z5, CharSequence charSequence, long j6, g gVar) {
        c.f21114a.e().invoke(context, resolveInfo, Boolean.valueOf(z5), charSequence, e3.b(j6));
        gVar.close();
        return Unit.INSTANCE;
    }
}
