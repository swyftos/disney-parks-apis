package org.pgpainless.key.selection.key;

/* JADX INFO: loaded from: classes3.dex */
public interface KeySelectionStrategy<K, R, O> {
    boolean accept(O o, K k);
}
