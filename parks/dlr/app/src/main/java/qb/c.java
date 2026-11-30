package qb;

import android.graphics.Bitmap;
import apptentive.com.android.feedback.Apptentive;
import hb.BitmapImage;
import hb.n;
import hb.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.f0;
import okio.h;
import okio.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.Options;
import yb.j;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lhb/n;", "image", "Lyb/p;", "options", "", "Lbc/a;", "transformations", "Ldc/r;", "logger", "Landroid/graphics/Bitmap;", "a", "(Lhb/n;Lyb/p;Ljava/util/List;Ldc/r;)Landroid/graphics/Bitmap;", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nEngineInterceptor.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.android.kt\ncoil3/intercept/EngineInterceptor_androidKt\n+ 2 logging.kt\ncoil3/util/LoggingKt\n*L\n1#1,52:1\n68#2,4:53\n68#2,4:57\n*S KotlinDebug\n*F\n+ 1 EngineInterceptor.android.kt\ncoil3/intercept/EngineInterceptor_androidKt\n*L\n31#1:53,4\n37#1:57,4\n*E\n"})
public final class c {
    @NotNull
    public static final Bitmap a(@NotNull n nVar, @NotNull Options options, @NotNull List<? extends bc.a> list, @Nullable r rVar) {
        if (nVar instanceof BitmapImage) {
            Bitmap bitmap = ((BitmapImage) nVar).getBitmap();
            Bitmap.Config configC = okio.b.c(bitmap);
            if (ArraysKt.contains(f0.f(), configC)) {
                return bitmap;
            }
            if (rVar != null) {
                r.a aVar = r.a.Info;
                if (rVar.a().compareTo(aVar) <= 0) {
                    rVar.b("EngineInterceptor", aVar, "Converting bitmap with config " + configC + " to apply transformations: " + list + '.', null);
                }
            }
        } else if (rVar != null) {
            r.a aVar2 = r.a.Info;
            if (rVar.a().compareTo(aVar2) <= 0) {
                rVar.b("EngineInterceptor", aVar2, "Converting image of type " + Reflection.getOrCreateKotlinClass(nVar.getClass()).getQualifiedName() + " to apply transformations: " + list + '.', null);
            }
        }
        return h.a.a(v.a(nVar, options.getContext().getResources()), j.k(options), options.getSize(), options.getScale(), options.getPrecision() == zb.c.INEXACT);
    }
}
