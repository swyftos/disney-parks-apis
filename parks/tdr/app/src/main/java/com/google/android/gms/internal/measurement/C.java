package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C implements Comparator {
    final /* synthetic */ AbstractC0928j a;
    final /* synthetic */ C1 b;

    C(AbstractC0928j abstractC0928j, C1 c1) {
        this.a = abstractC0928j;
        this.b = c1;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC0980q interfaceC0980q = (InterfaceC0980q) obj;
        InterfaceC0980q interfaceC0980q2 = (InterfaceC0980q) obj2;
        AbstractC0928j abstractC0928j = this.a;
        C1 c1 = this.b;
        if (interfaceC0980q instanceof C1014v) {
            return !(interfaceC0980q2 instanceof C1014v) ? 1 : 0;
        }
        if (interfaceC0980q2 instanceof C1014v) {
            return -1;
        }
        return abstractC0928j == null ? interfaceC0980q.a().compareTo(interfaceC0980q2.a()) : (int) C0883d2.a(abstractC0928j.c(c1, Arrays.asList(interfaceC0980q, interfaceC0980q2)).b().doubleValue());
    }
}
