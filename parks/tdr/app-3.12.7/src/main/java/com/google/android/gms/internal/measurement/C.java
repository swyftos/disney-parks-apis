package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2717j f27064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1 f27065b;

    C(AbstractC2717j abstractC2717j, C1 c10) {
        this.f27064a = abstractC2717j;
        this.f27065b = c10;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC2769q interfaceC2769q = (InterfaceC2769q) obj;
        InterfaceC2769q interfaceC2769q2 = (InterfaceC2769q) obj2;
        AbstractC2717j abstractC2717j = this.f27064a;
        C1 c10 = this.f27065b;
        if (interfaceC2769q instanceof C2803v) {
            return !(interfaceC2769q2 instanceof C2803v) ? 1 : 0;
        }
        if (interfaceC2769q2 instanceof C2803v) {
            return -1;
        }
        return abstractC2717j == null ? interfaceC2769q.a().compareTo(interfaceC2769q2.a()) : (int) C2672d2.a(abstractC2717j.c(c10, Arrays.asList(interfaceC2769q, interfaceC2769q2)).b().doubleValue());
    }
}
