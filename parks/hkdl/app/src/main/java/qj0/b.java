package qj0;

import ab.s;
import android.content.Context;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import qh0.h;
import rj0.PdfPageReference;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lqj0/b;", "Lqh0/h;", "Lab/s;", "Landroid/content/Context;", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageLoaderSingleton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageLoaderSingleton.kt\ncom/salesforce/android/smi/ui/internal/common/domain/imageLoader/ImageLoaderSingleton\n+ 2 ImageLoader.kt\ncoil3/ImageLoader$Builder\n+ 3 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n*L\n1#1,60:1\n124#2:61\n149#3:62\n165#3:63\n*S KotlinDebug\n*F\n+ 1 ImageLoaderSingleton.kt\ncom/salesforce/android/smi/ui/internal/common/domain/imageLoader/ImageLoaderSingleton\n*L\n24#1:61\n30#1:62\n31#1:63\n*E\n"})
public final class b extends h<s, Context> {
    public static final b g = new b();
    public static final int h = 8;

    private b() {
        super(new Function1() { // from class: qj0.a
            public final Object invoke(Object obj) {
                return b.j((Context) obj);
            }
        }, (Function1) null, (Function2) null, 6, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s.a aVar = new s.a(context);
        ab.h.a aVar2 = new ab.h.a();
        aVar2.g(new hb.b.b(false, 1, (DefaultConstructorMarker) null));
        aVar2.k(rj0.a.a, Reflection.getOrCreateKotlinClass(Uri.class));
        aVar2.h(rj0.b.INSTANCE, Reflection.getOrCreateKotlinClass(PdfPageReference.class));
        return aVar.h(aVar2.p()).d();
    }
}
