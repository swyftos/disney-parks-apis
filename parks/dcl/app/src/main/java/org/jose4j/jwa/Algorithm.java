package org.jose4j.jwa;

import org.jose4j.keys.KeyPersuasion;

/* JADX INFO: loaded from: classes7.dex */
public interface Algorithm {
    String getAlgorithmIdentifier();

    KeyPersuasion getKeyPersuasion();

    boolean isAvailable();
}
