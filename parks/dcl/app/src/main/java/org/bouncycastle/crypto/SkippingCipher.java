package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes7.dex */
public interface SkippingCipher {
    long getPosition();

    long seekTo(long j);

    long skip(long j);
}
