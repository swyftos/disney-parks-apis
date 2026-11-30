package org.bouncycastle.x509.util;

import java.util.Collection;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface StreamParser {
    Object read() throws StreamParsingException;

    Collection readAll() throws StreamParsingException;
}
