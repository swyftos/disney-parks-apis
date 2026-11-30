package org.apache.tika.parser;

import org.apache.tika.metadata.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface PasswordProvider {
    String getPassword(Metadata metadata);
}
