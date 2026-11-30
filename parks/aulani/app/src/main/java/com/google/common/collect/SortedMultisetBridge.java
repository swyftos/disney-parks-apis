package com.google.common.collect;

import java.util.SortedSet;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@ElementTypesAreNonnullByDefault
interface SortedMultisetBridge<E> extends Multiset<E> {
    @Override // com.google.common.collect.Multiset
    SortedSet<E> elementSet();
}
