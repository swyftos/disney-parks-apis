package com.salesforce.android.smi.core.internal;

import android.content.Context;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import com.salesforce.android.smi.core.CoreConfiguration;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo0.h;
import org.jetbrains.annotations.NotNull;
import ti0.f;
import ti0.g;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u00012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0002B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/salesforce/android/smi/core/internal/b;", "Lti0/g;", "Lsi0/h;", "Lti0/f;", "Lkotlin/Pair;", "Landroid/content/Context;", "Lti0/c;", "<init>", "()V", "context", "configuration", "d", "(Landroid/content/Context;Lti0/c;)Lti0/f;", "", "b", "(Landroid/content/Context;)V", "", "h", "Ljava/lang/String;", "getSdkVersion", "()Ljava/lang/String;", LocationServicesSDKClientVersion.SDK_VERSION_NAME, "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalCoreClientFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalCoreClientFactory.kt\ncom/salesforce/android/smi/core/internal/InternalCoreClientFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public final class b extends h<f, Pair<? extends Context, ? extends ti0.c>> implements g {

    @NotNull
    public static final b g = new b();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private static final String sdkVersion = "1.11.0";

    private b() {
        super(new Function1() { // from class: vi0.c
            public final Object invoke(Object obj) {
                return com.salesforce.android.smi.core.internal.b.n((Pair) obj);
            }
        }, new Function1() { // from class: vi0.d
            public final Object invoke(Object obj) {
                return com.salesforce.android.smi.core.internal.b.o((ti0.f) obj);
            }
        }, new Function2() { // from class: vi0.e
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(com.salesforce.android.smi.core.internal.b.p((Pair) obj, (Pair) obj2));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f n(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return InternalCoreClient.INSTANCE.c((Context) pair.getFirst(), (ti0.c) pair.getSecond());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "it");
        fVar.destroy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(Pair pair, Pair pair2) {
        ti0.c cVar;
        Intrinsics.checkNotNullParameter(pair2, "newArg");
        return !Intrinsics.areEqual((pair == null || (cVar = (ti0.c) pair.getSecond()) == null) ? null : new CoreConfiguration(cVar), new CoreConfiguration((ti0.c) pair2.getSecond()));
    }

    @Override // ti0.g
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        g();
    }

    @Override // ti0.g
    @NotNull
    public synchronized f d(@NotNull Context context, @NotNull ti0.c configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return h(new Pair(context, configuration));
    }
}
