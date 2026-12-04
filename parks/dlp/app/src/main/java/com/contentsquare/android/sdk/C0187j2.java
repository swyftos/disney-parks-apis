package com.contentsquare.android.sdk;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nGestureTargetResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureTargetResolver.kt\ncom/contentsquare/android/analytics/internal/uigestureinterceptor/actioneventfactory/GestureTargetResolverChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class C0187j2 implements InterfaceC0177i2 {

    @NotNull
    public final List<InterfaceC0177i2> a;

    public C0187j2(@NotNull InterfaceC0177i2... interfaceC0177i2Arr) {
        Intrinsics.checkNotNullParameter(interfaceC0177i2Arr, "resolvers");
        this.a = ArraysKt.toList(interfaceC0177i2Arr);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0177i2
    @Nullable
    public final C0167h2 a(@NotNull InterfaceC0177i2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "request");
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            C0167h2 c0167h2A = ((InterfaceC0177i2) it.next()).a(aVar);
            if (c0167h2A != null) {
                return c0167h2A;
            }
        }
        return null;
    }
}
