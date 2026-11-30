package androidx.compose.foundation.lazy;

import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import h0.j0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.q0;
import p002c0.j1;
import u1.h;
import u1.z;
import u2.e0;
import u3.f;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/LazyListState;", "c", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "Lh0/j0;", "a", "Lh0/j0;", "EmptyLazyListMeasureResult", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,719:1\n1282#2,6:720\n1282#2,6:726\n1282#2,6:732\n1282#2,6:738\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListStateKt\n*L\n79#1:720,6\n101#1:726,6\n103#1:732,6\n131#1:738,6\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j0 f3762a = new j0(null, 0, false, 0.0f, new a(), 0.0f, false, q0.a(EmptyCoroutineContext.INSTANCE), f.b(1.0f, 0.0f, 2, null), u3.c.b(0, 0, 0, 0, 15, null), CollectionsKt.emptyList(), 0, 0, 0, false, j1.Vertical, 0, 0, null);

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"androidx/compose/foundation/lazy/b$a", "Lu2/e0;", "", "s", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Lu2/a;", "c", "Ljava/util/Map;", "q", "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final Map<u2.a, Integer> alignmentLines = MapsKt.emptyMap();

        a() {
        }

        @Override // u2.e0
        public int getHeight() {
            return this.height;
        }

        @Override // u2.e0
        public int getWidth() {
            return this.width;
        }

        @Override // u2.e0
        public Map<u2.a, Integer> q() {
            return this.alignmentLines;
        }

        @Override // u2.e0
        public void s() {
        }
    }

    public static final LazyListState c(final int i6, final int i7, Composer composer, int i8, int i9) {
        if ((i9 & 1) != 0) {
            i6 = 0;
        }
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1470655220, i8, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:77)");
        }
        Object[] objArr = new Object[0];
        z<LazyListState, ?> zVarA = LazyListState.INSTANCE.a();
        boolean z6 = true;
        boolean z7 = (((i8 & 14) ^ 6) > 4 && composer.z(i6)) || (i8 & 6) == 4;
        if ((((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) <= 32 || !composer.z(i7)) && (i8 & 48) != 32) {
            z6 = false;
        }
        boolean z8 = z7 | z6;
        Object objO = composer.O();
        if (z8 || objO == Composer.INSTANCE.a()) {
            objO = new Function0() { // from class: h0.a1
                public final Object invoke() {
                    return androidx.compose.foundation.lazy.b.d(i6, i7);
                }
            };
            composer.I(objO);
        }
        LazyListState lazyListState = (LazyListState) h.i(objArr, zVarA, (Function0) objO, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return lazyListState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LazyListState d(int i6, int i7) {
        return new LazyListState(i6, i7);
    }
}
