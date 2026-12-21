package com.contentsquare.android.sdk;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nGestureTargetResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureTargetResolver.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/actioneventfactory/GestureTargetResolverChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class C0217j2 implements InterfaceC0207i2 {

    @NotNull
    public final List<InterfaceC0207i2> a;

    public C0217j2(@NotNull InterfaceC0207i2... interfaceC0207i2Arr) {
        Intrinsics.checkNotNullParameter(interfaceC0207i2Arr, "resolvers");
        this.a = ArraysKt.toList(interfaceC0207i2Arr);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0207i2
    @Nullable
    public final C0197h2 a(@NotNull InterfaceC0207i2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "request");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            C0197h2 c0197h2A = ((InterfaceC0207i2) it.next()).a(aVar);
            if (c0197h2A != null) {
                return c0197h2A;
            }
        }
        return null;
    }
}
