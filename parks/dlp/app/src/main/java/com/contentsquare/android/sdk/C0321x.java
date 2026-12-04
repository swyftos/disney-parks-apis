package com.contentsquare.android.sdk;

import android.view.View;
import com.contentsquare.android.core.utils.SystemInstantiable;
import com.contentsquare.android.internal.core.logmonitor.LogMonitor;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nAnimationSupervisor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSupervisor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/animations/AnimationSupervisor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n483#2,7:79\n215#3,2:86\n1747#4,2:88\n1749#4:91\n1#5:90\n*S KotlinDebug\n*F\n+ 1 AnimationSupervisor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/animations/AnimationSupervisor\n*L\n49#1:79,7\n50#1:86,2\n61#1:88,2\n61#1:91\n*E\n"})
public final class C0321x {

    @NotNull
    public final SystemInstantiable a;

    @NotNull
    public final C0312w b;

    @NotNull
    public final C0330y c;

    @NotNull
    public final LinkedHashMap d;

    public C0321x(@NotNull SystemInstantiable systemInstantiable, @NotNull C0312w c0312w, @NotNull C0330y c0330y) {
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(c0312w, "animationStateChecker");
        Intrinsics.checkNotNullParameter(c0330y, "animationTelemetrySender");
        this.a = systemInstantiable;
        this.b = c0312w;
        this.c = c0330y;
        this.d = new LinkedHashMap();
    }

    public final boolean a(@NotNull View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "root");
        Collection collectionValues = this.d.values();
        if (collectionValues != null && collectionValues.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            View view2 = (View) ((WeakReference) it.next()).get();
            if (view2 != null) {
                C0312w c0312w = this.b;
                Intrinsics.checkNotNullExpressionValue(view2, "it");
                c0312w.getClass();
                if (C0312w.a(view2) && Intrinsics.areEqual(view2.getRootView(), view)) {
                    z = true;
                    break;
                }
            }
        }
        C0330y c0330y = this.c;
        if (z && c0330y.c == null) {
            c0330y.c = new C0330y.a(c0330y.b.currentTimeMillis());
        } else if (!z) {
            c0330y.c = null;
        }
        C0330y.a aVar = c0330y.c;
        if (aVar != null && c0330y.b.currentTimeMillis() - aVar.a > 1000 && !aVar.b) {
            LogMonitor.INSTANCE.warn("Session Replay detected long animation", MapsKt.mapOf(TuplesKt.to("srLink", c0330y.a.a())));
            C0330y.a aVar2 = c0330y.c;
            if (aVar2 != null) {
                aVar2.b = true;
            }
        }
        return z;
    }

    public final void a() {
        LinkedHashMap linkedHashMap = this.d;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((WeakReference) entry.getValue()).get() == null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            this.d.remove(((Map.Entry) it.next()).getKey());
        }
    }
}
