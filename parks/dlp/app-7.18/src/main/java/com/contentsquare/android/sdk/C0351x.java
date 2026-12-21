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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nAnimationSupervisor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSupervisor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/animations/AnimationSupervisor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n483#2,7:79\n215#3,2:86\n1747#4,2:88\n1749#4:91\n1#5:90\n*S KotlinDebug\n*F\n+ 1 AnimationSupervisor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/animations/AnimationSupervisor\n*L\n49#1:79,7\n50#1:86,2\n61#1:88,2\n61#1:91\n*E\n"})
public final class C0351x {

    @NotNull
    public final SystemInstantiable a;

    @NotNull
    public final C0342w b;

    @NotNull
    public final C0360y c;

    @NotNull
    public final LinkedHashMap d;

    public C0351x(@NotNull SystemInstantiable systemInstantiable, @NotNull C0342w c0342w, @NotNull C0360y c0360y) {
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(c0342w, "animationStateChecker");
        Intrinsics.checkNotNullParameter(c0360y, "animationTelemetrySender");
        this.a = systemInstantiable;
        this.b = c0342w;
        this.c = c0360y;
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
                C0342w c0342w = this.b;
                Intrinsics.checkNotNullExpressionValue(view2, "it");
                c0342w.getClass();
                if (C0342w.a(view2) && Intrinsics.areEqual(view2.getRootView(), view)) {
                    z = true;
                    break;
                }
            }
        }
        C0360y c0360y = this.c;
        if (z && c0360y.c == null) {
            c0360y.c = new C0360y.a(c0360y.b.currentTimeMillis());
        } else if (!z) {
            c0360y.c = null;
        }
        C0360y.a aVar = c0360y.c;
        if (aVar != null && c0360y.b.currentTimeMillis() - aVar.a > 1000 && !aVar.b) {
            LogMonitor.INSTANCE.warn("Session Replay detected long animation", MapsKt.mapOf(TuplesKt.to("srLink", c0360y.a.a())));
            C0360y.a aVar2 = c0360y.c;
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
