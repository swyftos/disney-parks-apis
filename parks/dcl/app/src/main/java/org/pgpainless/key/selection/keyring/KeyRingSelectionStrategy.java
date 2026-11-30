package org.pgpainless.key.selection.keyring;

/* JADX INFO: loaded from: classes3.dex */
public interface KeyRingSelectionStrategy<R, C, O> {
    boolean accept(O o, R r);
}
