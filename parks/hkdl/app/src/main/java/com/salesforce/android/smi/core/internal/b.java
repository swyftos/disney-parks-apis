package com.salesforce.android.smi.core.internal;

import android.content.Context;
import com.salesforce.android.smi.core.CoreConfiguration;
import kn0.h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rh0.e;
import rh0.f;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u00012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0002B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/salesforce/android/smi/core/internal/b;", "Lrh0/f;", "Lqh0/h;", "Lrh0/e;", "Lkotlin/Pair;", "Landroid/content/Context;", "Lrh0/c;", "<init>", "()V", "context", "configuration", "b", "(Landroid/content/Context;Lrh0/c;)Lrh0/e;", "", "h", "Ljava/lang/String;", "getSdkVersion", "()Ljava/lang/String;", "sdkVersion", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalCoreClientFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalCoreClientFactory.kt\ncom/salesforce/android/smi/core/internal/InternalCoreClientFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public final class b extends h<e, Pair<? extends Context, ? extends rh0.c>> implements f {
    public static final b g = new b();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final String sdkVersion = "1.11.0";

    private b() {
        super(new Function1() { // from class: th0.c
            public final Object invoke(Object obj) {
                return com.salesforce.android.smi.core.internal.b.l((Pair) obj);
            }
        }, new Function1() { // from class: th0.d
            public final Object invoke(Object obj) {
                return com.salesforce.android.smi.core.internal.b.m((rh0.e) obj);
            }
        }, new Function2() { // from class: th0.e
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(com.salesforce.android.smi.core.internal.b.n((Pair) obj, (Pair) obj2));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e l(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return InternalCoreClient.INSTANCE.a((Context) pair.getFirst(), (rh0.c) pair.getSecond());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "it");
        eVar.destroy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(Pair pair, Pair pair2) {
        rh0.c cVar;
        Intrinsics.checkNotNullParameter(pair2, "newArg");
        return !Intrinsics.areEqual((pair == null || (cVar = (rh0.c) pair.getSecond()) == null) ? null : new CoreConfiguration(cVar), new CoreConfiguration((rh0.c) pair2.getSecond()));
    }

    @Override // rh0.f
    public synchronized e b(Context context, rh0.c configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return f(new Pair(context, configuration));
    }
}
