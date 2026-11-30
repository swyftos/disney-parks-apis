package ak;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nMultiWindowTouchEventProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWindowTouchEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/MultiWindowTouchEventProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1855#2,2:39\n1855#2,2:41\n*S KotlinDebug\n*F\n+ 1 MultiWindowTouchEventProvider.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/eventsproviders/MultiWindowTouchEventProvider\n*L\n23#1:39,2\n34#1:41,2\n*E\n"})
public final class hm implements Runnable {

    @NotNull
    public final gj.t a;

    @NotNull
    public final bm b;

    @NotNull
    public final n0 c;

    @NotNull
    public final a9 d;

    @Nullable
    public ArrayList e;

    public hm(@NotNull gj.t tVar, @NotNull bm bmVar, @NotNull n0 n0Var, @NotNull a9 a9Var) {
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(bmVar, "throttleOperator");
        Intrinsics.checkNotNullParameter(n0Var, "touchProcessor");
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = tVar;
        this.b = bmVar;
        this.c = n0Var;
        this.d = a9Var;
    }

    public final synchronized void a(@NotNull MotionEvent motionEvent) {
        try {
            Intrinsics.checkNotNullParameter(motionEvent, "event");
            ArrayList arrayListA = this.c.a(motionEvent, this.a.a());
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    this.d.b((da) it.next());
                }
            } else {
                this.e = arrayListA;
                bm bmVar = this.b;
                Intrinsics.checkNotNullParameter(this, "runnable");
                bmVar.a(this, bmVar.c);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.d.b((da) it.next());
            }
        }
    }
}
