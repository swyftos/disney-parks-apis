package qj0;

import android.content.Context;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import bb.f;
import kh0.k;
import kh0.k0;
import kh0.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import sb.h;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lqj0/d;", "Lkh0/l;", "<init>", "()V", "", "link", "Lkh0/k;", "a", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lkh0/k;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageLoaderSingleton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageLoaderSingleton.kt\ncom/salesforce/android/smi/ui/internal/common/domain/imageLoader/MarkdownImageTransformer\n+ 2 LocalPlatformContext.android.kt\ncoil3/compose/LocalPlatformContext_androidKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,60:1\n5#2:61\n75#3:62\n*S KotlinDebug\n*F\n+ 1 ImageLoaderSingleton.kt\ncom/salesforce/android/smi/ui/internal/common/domain/imageLoader/MarkdownImageTransformer\n*L\n39#1:61\n39#1:62\n*E\n"})
public final class d implements l {
    public static final d a = new d();

    private d() {
    }

    public k a(String str, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(str, "link");
        composer.v(1091049394);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1091049394, i, -1, "com.salesforce.android.smi.ui.internal.common.domain.imageLoader.MarkdownImageTransformer.transform (ImageLoaderSingleton.kt:37)");
        }
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        k kVar = new k(f.a(new rb.f.a(context).c(str).r(h.d).a(), c.a(context), (Function1) null, (Function1) null, (u2.h) null, 0, composer, 0, 60), g3.h(Modifier.a, 0.0f, 1, (Object) null), (String) null, e.a.h(), u2.h.a.e(), 0.0f, (j0) null, 100, (DefaultConstructorMarker) null);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return kVar;
    }

    public /* bridge */ k0 b(u3.d dVar, long j, long j2) {
        return l.a.b(this, dVar, j, j2);
    }

    public /* bridge */ long c(i2.d dVar, Composer composer, int i) {
        return l.a.a(this, dVar, composer, i);
    }
}
