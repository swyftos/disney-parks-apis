package p009p0;

import android.os.Trace;
import androidx.compose.runtime.snapshots.b;
import androidx.compose.runtime.snapshots.g;
import androidx.compose.ui.platform.g1;
import j3.Placeholder;
import j3.TextStyle;
import j3.e;
import j3.f0;
import j3.h3;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.h0;
import p008n1.w;
import p008n1.w2;
import x3.d;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u001a\u0010#\u001a\u00020\u00128@X\u0081\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"", "text", "Lj3/g3;", "style", "Ln3/m$b;", "fontFamilyResolver", "", "e", "(Ljava/lang/String;Lj3/g3;Ln3/m$b;Ln1/m;I)V", "Lj3/e;", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "d", "(Lj3/e;Lj3/g3;Ln3/m$b;Ljava/util/List;Ln1/m;I)V", "", "textLength", "", "j", "(I)Z", "Ln1/w2;", "Ljava/util/concurrent/Executor;", "a", "Ln1/w2;", "getLocalBackgroundTextMeasurementExecutor", "()Ln1/w2;", "LocalBackgroundTextMeasurementExecutor", "b", "Ljava/lang/Boolean;", "backingCoreCountSatisfactory", "i", "()Z", "getCoreCountSatisfactory$annotations", "()V", "coreCountSatisfactory", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.android.kt\nandroidx/compose/foundation/text/BasicText_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,167:1\n75#2:168\n75#2:169\n75#2:170\n75#2:177\n75#2:178\n75#2:179\n1282#3,6:171\n1282#3,6:180\n27#4,3:186\n31#4:213\n27#4,3:214\n31#4:241\n453#5,4:189\n461#5,5:198\n457#5,10:203\n453#5,4:217\n461#5,5:226\n457#5,10:231\n149#6,5:193\n149#6,5:221\n*S KotlinDebug\n*F\n+ 1 BasicText.android.kt\nandroidx/compose/foundation/text/BasicText_androidKt\n*L\n70#1:168\n72#1:169\n73#1:170\n104#1:177\n106#1:178\n107#1:179\n76#1:171,6\n110#1:180,6\n77#1:186,3\n77#1:213\n111#1:214,3\n111#1:241\n78#1:189,4\n78#1:198,5\n78#1:203,10\n112#1:217,4\n112#1:226,5\n112#1:231,10\n78#1:193,5\n112#1:221,5\n*E\n"})
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final w2<Executor> f20671a = h0.j(new Function0() { // from class: p0.k0
        public final Object invoke() {
            return m0.h();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Boolean f20672b;

    /* JADX WARN: Code duplicated, block: B:13:0x004f A[Catch: RejectedExecutionException -> 0x00a2, TryCatch #0 {RejectedExecutionException -> 0x00a2, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x006b, B:24:0x0076, B:26:0x0088, B:29:0x009d, B:28:0x0090, B:21:0x0071, B:13:0x004f), top: B:37:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[Catch: RejectedExecutionException -> 0x00a2, TryCatch #0 {RejectedExecutionException -> 0x00a2, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x006b, B:24:0x0076, B:26:0x0088, B:29:0x009d, B:28:0x0090, B:21:0x0071, B:13:0x004f), top: B:37:0x0049 }] */
    public static final void d(@NotNull final e eVar, @NotNull final TextStyle textStyle, @NotNull final m.b bVar, @Nullable final List<e.Range<Placeholder>> list, @Nullable p008n1.m mVar, int i6) {
        boolean z5;
        boolean zW;
        Object objN;
        if (w.P()) {
            w.Y(-650368117, i6, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:102)");
        }
        Executor executor = (Executor) mVar.l(f20671a);
        if (executor == null || !j(eVar.length())) {
            mVar.s(-517807721);
            mVar.q();
        } else {
            mVar.s(-518708178);
            final t tVar = (t) mVar.l(g1.l());
            final d dVar = (d) mVar.l(g1.f());
            if (((i6 & 112) ^ 48) > 32) {
                try {
                    if (mVar.changed(textStyle)) {
                        z5 = true;
                    } else if ((i6 & 48) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zW = z5 | mVar.w(tVar.ordinal()) | mVar.P(list) | ((((i6 & 14) ^ 6) <= 4 && mVar.changed(eVar)) || (i6 & 6) == 4) | mVar.changed(dVar) | mVar.P(bVar);
                    objN = mVar.N();
                    if (zW || objN == p008n1.m.INSTANCE.a()) {
                        Object obj = new Runnable() { // from class: p0.j0
                            @Override // java.lang.Runnable
                            public final void run() {
                                m0.g(textStyle, tVar, list, eVar, dVar, bVar);
                            }
                        };
                        mVar.G(obj);
                        objN = obj;
                    }
                    executor.execute((Runnable) objN);
                } catch (RejectedExecutionException unused) {
                }
                mVar.q();
            } else {
                if ((i6 & 48) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zW = z5 | mVar.w(tVar.ordinal()) | mVar.P(list) | ((((i6 & 14) ^ 6) <= 4 && mVar.changed(eVar)) || (i6 & 6) == 4) | mVar.changed(dVar) | mVar.P(bVar);
                objN = mVar.N();
                if (zW) {
                    Object obj2 = new Runnable() { // from class: p0.j0
                        @Override // java.lang.Runnable
                        public final void run() {
                            m0.g(textStyle, tVar, list, eVar, dVar, bVar);
                        }
                    };
                    mVar.G(obj2);
                    objN = obj2;
                } else {
                    Object obj3 = new Runnable() { // from class: p0.j0
                        @Override // java.lang.Runnable
                        public final void run() {
                            m0.g(textStyle, tVar, list, eVar, dVar, bVar);
                        }
                    };
                    mVar.G(obj3);
                    objN = obj3;
                }
                executor.execute((Runnable) objN);
                mVar.q();
            }
        }
        if (w.P()) {
            w.X();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f A[Catch: RejectedExecutionException -> 0x009c, TryCatch #0 {RejectedExecutionException -> 0x009c, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x0066, B:24:0x0071, B:26:0x0083, B:29:0x0097, B:28:0x008b, B:21:0x006c, B:13:0x004f), top: B:37:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b A[Catch: RejectedExecutionException -> 0x009c, TryCatch #0 {RejectedExecutionException -> 0x009c, blocks: (B:11:0x0049, B:17:0x0056, B:19:0x0066, B:24:0x0071, B:26:0x0083, B:29:0x0097, B:28:0x008b, B:21:0x006c, B:13:0x004f), top: B:37:0x0049 }] */
    public static final void e(@NotNull final String str, @NotNull final TextStyle textStyle, @NotNull final m.b bVar, @Nullable p008n1.m mVar, int i6) {
        boolean z5;
        boolean zW;
        Object objN;
        if (w.P()) {
            w.Y(1589371739, i6, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:68)");
        }
        Executor executor = (Executor) mVar.l(f20671a);
        if (executor == null || !j(str.length())) {
            mVar.s(1255196839);
            mVar.q();
        } else {
            mVar.s(1254328095);
            final t tVar = (t) mVar.l(g1.l());
            final d dVar = (d) mVar.l(g1.f());
            if (((i6 & 112) ^ 48) > 32) {
                try {
                    if (mVar.changed(textStyle)) {
                        z5 = true;
                    } else if ((i6 & 48) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zW = z5 | mVar.w(tVar.ordinal()) | ((((i6 & 14) ^ 6) <= 4 && mVar.changed(str)) || (i6 & 6) == 4) | mVar.changed(dVar) | mVar.P(bVar);
                    objN = mVar.N();
                    if (zW || objN == p008n1.m.INSTANCE.a()) {
                        Object obj = new Runnable() { // from class: p0.l0
                            @Override // java.lang.Runnable
                            public final void run() {
                                m0.f(textStyle, tVar, str, dVar, bVar);
                            }
                        };
                        mVar.G(obj);
                        objN = obj;
                    }
                    executor.execute((Runnable) objN);
                } catch (RejectedExecutionException unused) {
                }
                mVar.q();
            } else {
                if ((i6 & 48) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zW = z5 | mVar.w(tVar.ordinal()) | ((((i6 & 14) ^ 6) <= 4 && mVar.changed(str)) || (i6 & 6) == 4) | mVar.changed(dVar) | mVar.P(bVar);
                objN = mVar.N();
                if (zW) {
                    Object obj2 = new Runnable() { // from class: p0.l0
                        @Override // java.lang.Runnable
                        public final void run() {
                            m0.f(textStyle, tVar, str, dVar, bVar);
                        }
                    };
                    mVar.G(obj2);
                    objN = obj2;
                } else {
                    Object obj3 = new Runnable() { // from class: p0.l0
                        @Override // java.lang.Runnable
                        public final void run() {
                            m0.f(textStyle, tVar, str, dVar, bVar);
                        }
                    };
                    mVar.G(obj3);
                    objN = obj3;
                }
                executor.execute((Runnable) objN);
                mVar.q();
            }
        }
        if (w.P()) {
            w.X();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(TextStyle textStyle, t tVar, String str, d dVar, m.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            b bVarO = g.Companion.o(g.INSTANCE, null, null, 3, null);
            try {
                g gVarL = bVarO.l();
                try {
                    f0.b(str, h3.d(textStyle, tVar), CollectionsKt.emptyList(), dVar, bVar, null, 32, null).b();
                    Unit unit = Unit.INSTANCE;
                    bVarO.s(gVarL);
                    bVarO.C().a();
                    bVarO.d();
                    Trace.endSection();
                } catch (Throwable th) {
                    bVarO.s(gVarL);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    bVarO.d();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(TextStyle textStyle, t tVar, List list, e eVar, d dVar, m.b bVar) {
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            b bVarO = g.Companion.o(g.INSTANCE, null, null, 3, null);
            try {
                g gVarL = bVarO.l();
                try {
                    TextStyle textStyleD = h3.d(textStyle, tVar);
                    if (list == null) {
                        list = CollectionsKt.emptyList();
                    }
                    new j3.w(eVar, textStyleD, list, dVar, bVar).b();
                    Unit unit = Unit.INSTANCE;
                    bVarO.s(gVarL);
                    bVarO.C().a();
                    bVarO.d();
                    Trace.endSection();
                } catch (Throwable th) {
                    bVarO.s(gVarL);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    bVarO.d();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Executor h() {
        return null;
    }

    public static final boolean i() {
        if (f20672b == null) {
            f20672b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
        }
        Boolean bool = f20672b;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public static final boolean j(int i6) {
        return i6 >= 8 && i6 < 1000 && i();
    }
}
