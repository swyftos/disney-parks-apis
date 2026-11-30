package rrdmyaixwdidvtq;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰΰΰϕΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0000¢\u0006\u0002\u0010\u0007\u001aQ\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0000¢\u0006\u0002\u0010\n\u001a0\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a0\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000¨\u0006\r"}, d2 = {"multimapOf", "Lcom/inmobile/sse/utilities/MultiMap;", "K", "V", "pairs", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lcom/inmobile/sse/utilities/MultiMap;", "mutableMultimapOf", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "([Lkotlin/Pair;)Lcom/inmobile/sse/utilities/MutableMultiMap;", "toMultimap", "toMutableMultiMap", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/MultiMapKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n13579#2,2:139\n13579#2,2:141\n1549#3:143\n1620#3,3:144\n*S KotlinDebug\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/MultiMapKt\n*L\n121#1:139,2\n127#1:141,2\n136#1:143\n136#1:144,3\n*E\n"})
public final class C0665 {

    /* JADX INFO: renamed from: ф044404440444фф0444, reason: contains not printable characters */
    public static int f44320444044404440444 = 0;

    /* JADX INFO: renamed from: ф0444фф0444ф0444, reason: contains not printable characters */
    public static int f4433044404440444 = 2;

    /* JADX INFO: renamed from: фф04440444фф0444, reason: contains not printable characters */
    public static int f4434044404440444 = 20;

    /* JADX INFO: renamed from: фффф0444ф0444, reason: contains not printable characters */
    public static int f443504440444 = 1;

    /* JADX INFO: renamed from: Ѓ04030403Ѓ0403Ѓ0403, reason: contains not printable characters */
    public static final <K, V> InterfaceC0677<K, V> m110280403040304030403(InterfaceC0677<K, ? extends V> interfaceC0677) {
        Intrinsics.checkNotNullParameter(interfaceC0677, "<this>");
        return m11030040304030403(interfaceC0677);
    }

    /* JADX INFO: renamed from: ЃЃ0403Ѓ0403Ѓ0403, reason: contains not printable characters */
    public static final <K, V> InterfaceC0719<K, V> m11029040304030403(Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        C0468 c0468 = new C0468();
        for (Pair<? extends K, ? extends V> pair : pairs) {
            K kComponent1 = pair.component1();
            int i = f4434044404440444;
            if ((i * (m11034044404440444() + i)) % f4433044404440444 != 0) {
                f4434044404440444 = m11033044404440444();
                f44320444044404440444 = 61;
            }
            V vComponent2 = pair.component2();
            if (((m11033044404440444() + f443504440444) * m11033044404440444()) % f4433044404440444 != f44320444044404440444) {
                f4434044404440444 = m11033044404440444();
                f44320444044404440444 = m11033044404440444();
            }
            c0468.m100960403040304030403(kComponent1, vComponent2);
        }
        return c0468;
    }

    /* JADX INFO: renamed from: ЃЃЃ04030403Ѓ0403, reason: contains not printable characters */
    public static final <K, V> InterfaceC0677<K, V> m11030040304030403(InterfaceC0677<K, ? extends V> interfaceC0677) {
        Intrinsics.checkNotNullParameter(interfaceC0677, "<this>");
        Set<InterfaceC0677.InterfaceC0678<K, ? extends V>> setMo10097040304030403 = interfaceC0677.mo10097040304030403();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setMo10097040304030403, 10));
        Iterator<T> it = setMo10097040304030403.iterator();
        while (it.hasNext()) {
            InterfaceC0677.InterfaceC0678 interfaceC0678 = (InterfaceC0677.InterfaceC0678) it.next();
            arrayList.add(TuplesKt.to(interfaceC0678.mo1010104030403(), interfaceC0678.mo1010204030403()));
            int i = f4434044404440444;
            int i2 = i * (f443504440444 + i);
            int iM110310444044404440444 = m110310444044404440444();
            int i3 = f4434044404440444;
            if (((f443504440444 + i3) * i3) % f4433044404440444 != m110320444044404440444()) {
                f4434044404440444 = 62;
                f44320444044404440444 = 22;
            }
            if (i2 % iM110310444044404440444 != 0) {
                f4434044404440444 = 87;
                f44320444044404440444 = 82;
            }
        }
        return new C0468(arrayList);
    }

    /* JADX INFO: renamed from: ф04440444ф0444ф0444, reason: contains not printable characters */
    public static int m110310444044404440444() {
        return 2;
    }

    /* JADX INFO: renamed from: ф0444ф04440444ф0444, reason: contains not printable characters */
    public static int m110320444044404440444() {
        return 0;
    }

    /* JADX INFO: renamed from: фф0444ф0444ф0444, reason: contains not printable characters */
    public static int m11033044404440444() {
        return 54;
    }

    /* JADX INFO: renamed from: ффф04440444ф0444, reason: contains not printable characters */
    public static int m11034044404440444() {
        return 1;
    }
}
