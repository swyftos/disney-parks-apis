package aj0;

import android.content.Context;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ib.f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qg0.k;
import qg0.k0;
import qg0.l;
import zb.h;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laj0/d;", "Lqg0/l;", "<init>", "()V", "", "link", "Lqg0/k;", "b", "(Ljava/lang/String;Ln1/m;I)Lqg0/k;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageLoaderSingleton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageLoaderSingleton.kt\ncom/salesforce/android/smi/ui/internal/common/domain/imageLoader/MarkdownImageTransformer\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,60:1\n5#2:61\n75#3:62\n*S KotlinDebug\n*F\n+ 1 ImageLoaderSingleton.kt\ncom/salesforce/android/smi/ui/internal/common/domain/imageLoader/MarkdownImageTransformer\n*L\n39#1:61\n39#1:62\n*E\n"})
public final class d implements l {

    @NotNull
    public static final d a = new d();

    private d() {
    }

    public /* bridge */ long a(@NotNull l2.d dVar, @Nullable m mVar, int i) {
        return l.a.a(this, dVar, mVar, i);
    }

    @NotNull
    public k b(@NotNull String str, @Nullable m mVar, int i) {
        Intrinsics.checkNotNullParameter(str, "link");
        mVar.s(1091049394);
        if (w.P()) {
            w.Y(1091049394, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.imageLoader.MarkdownImageTransformer.transform (ImageLoaderSingleton.kt:37)");
        }
        Context context = (Context) mVar.l(AndroidCompositionLocals_androidKt.g());
        k kVar = new k(f.a(new yb.f.a(context).c(str).m(h.d).a(), c.a(context), (Function1) null, (Function1) null, (x2.h) null, 0, mVar, 0, 60), i3.h(e.a, 0.0f, 1, (Object) null), (String) null, b2.e.a.h(), x2.h.a.e(), 0.0f, (j0) null, 100, (DefaultConstructorMarker) null);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return kVar;
    }

    @NotNull
    public /* bridge */ k0 c(@NotNull x3.d dVar, long j, long j2) {
        return l.a.b(this, dVar, j, j2);
    }
}
