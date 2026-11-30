package p005g1;

import androidx.compose.foundation.layout.e3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import h1.a2;
import h1.b2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m2 f14015a = new m2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function3<e3, Composer, Integer, Unit> f14016b = v.c(1425358052, false, b.f14019a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Function3<e3, Composer, Integer, Unit> f14017c = v.c(-1179219109, false, a.f14018a);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$-1179219109$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2144:1\n207#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$-1179219109$1\n*L\n1347#1:2145\n*E\n"})
    static final class a implements Function3<e3, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14018a = new a();

        a() {
        }

        public final void a(e3 e3Var, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1179219109, i6, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda$-1179219109.<anonymous> (TimePicker.kt:1346)");
            }
            a2.Companion companion = a2.INSTANCE;
            af.g(b2.b(a2.a(ra.S), composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e3) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$1425358052$1\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,2144:1\n204#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ComposableSingletons$TimePickerKt$lambda$1425358052$1\n*L\n1329#1:2145\n*E\n"})
    static final class b implements Function3<e3, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f14019a = new b();

        b() {
        }

        public final void a(e3 e3Var, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(1425358052, i6, -1, "androidx.compose.material3.ComposableSingletons$TimePickerKt.lambda$1425358052.<anonymous> (TimePicker.kt:1328)");
            }
            a2.Companion companion = a2.INSTANCE;
            af.g(b2.b(a2.a(ra.L), composer, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((e3) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public final Function3<e3, Composer, Integer, Unit> a() {
        return f14017c;
    }

    public final Function3<e3, Composer, Integer, Unit> b() {
        return f14016b;
    }
}
