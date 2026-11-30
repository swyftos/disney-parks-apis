package com.google.common.io;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
final class Java8Compatibility {
    static void clear(Buffer b) {
        b.clear();
    }

    static void flip(Buffer b) {
        b.flip();
    }

    private Java8Compatibility() {
    }
}
