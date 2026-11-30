package p004i1;

import androidx.compose.foundation.layout.f3;
import j1.a2;
import j1.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.m;
import p008n1.w;
import v1.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final q2 f14072a = new q2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static Function3<f3, m, Integer, Unit> f14073b = v.c(1425358052, false, b.f14076a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static Function3<f3, m, Integer, Unit> f14074c = v.c(-1179219109, false, a.f14075a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$-1179219109$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2144:1\n207#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$-1179219109$1\n*L\n1347#1:2145\n*E\n"})
    static final class a implements Function3<f3, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14075a = new a();

        a() {
        }

        public final void a(f3 f3Var, m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1179219109, i6, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda$-1179219109.<anonymous> (TimePicker.kt:1346)");
            }
            a2.Companion companion = a2.INSTANCE;
            jg.j(b2.b(a2.a(wa.m3c_time_picker_pm), mVar, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262142);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f3) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$1425358052$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2144:1\n204#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$1425358052$1\n*L\n1329#1:2145\n*E\n"})
    static final class b implements Function3<f3, m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14076a = new b();

        b() {
        }

        public final void a(f3 f3Var, m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1425358052, i6, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda$1425358052.<anonymous> (TimePicker.kt:1328)");
            }
            a2.Companion companion = a2.INSTANCE;
            jg.j(b2.b(a2.a(wa.m3c_time_picker_am), mVar, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262142);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f3) obj, (m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Function3<f3, m, Integer, Unit> a() {
        return f14074c;
    }

    @NotNull
    public final Function3<f3, m, Integer, Unit> b() {
        return f14073b;
    }
}
