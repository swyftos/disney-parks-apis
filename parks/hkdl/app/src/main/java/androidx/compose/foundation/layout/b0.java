package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/i$m;", "verticalArrangement", "Ly1/e$b;", "horizontalAlignment", "Lu2/d0;", "a", "(Landroidx/compose/foundation/layout/i$m;Ly1/e$b;Landroidx/compose/runtime/Composer;I)Lu2/d0;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Lu3/b;", "b", "(ZIIII)J", "Lu2/d0;", "getDefaultColumnMeasurePolicy", "()Lu2/d0;", "getDefaultColumnMeasurePolicy$annotations", "()V", "DefaultColumnMeasurePolicy", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,382:1\n80#2,6:383\n87#2,3:398\n90#2,2:407\n94#2:412\n391#3,9:389\n400#3,3:409\n4360#4,6:401\n1282#5,6:413\n*S KotlinDebug\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n89#1:383,6\n89#1:398,3\n89#1:407,2\n89#1:412\n89#1:389,9\n89#1:409,3\n89#1:401,6\n112#1:413,6\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u2.d0 f3311a = new ColumnMeasurePolicy(i.f3440a.k(), y1.e.INSTANCE.k());

    @PublishedApi
    public static final u2.d0 a(i.m mVar, y1.e.b bVar, Composer composer, int i6) {
        u2.d0 d0Var;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1089876336, i6, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:108)");
        }
        if (Intrinsics.areEqual(mVar, i.f3440a.k()) && Intrinsics.areEqual(bVar, y1.e.INSTANCE.k())) {
            composer.v(-1446569784);
            composer.t();
            d0Var = f3311a;
        } else {
            composer.v(-1446515937);
            boolean z6 = ((((i6 & 14) ^ 6) > 4 && composer.changed(mVar)) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(bVar)) || (i6 & 48) == 32);
            Object objO = composer.O();
            if (z6 || objO == Composer.INSTANCE.a()) {
                objO = new ColumnMeasurePolicy(mVar, bVar);
                composer.I(objO);
            }
            d0Var = (ColumnMeasurePolicy) objO;
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return d0Var;
    }

    public static final long b(boolean z6, int i6, int i7, int i8, int i9) {
        return !z6 ? u3.c.a(i7, i9, i6, i8) : u3.b.INSTANCE.a(i7, i9, i6, i8);
    }
}
