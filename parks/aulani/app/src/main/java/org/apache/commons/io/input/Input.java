package org.apache.commons.io.input;

import java.io.IOException;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
class Input {
    Input() {
    }

    static void checkOpen(boolean z) throws IOException {
        if (!z) {
            throw new IOException("Closed");
        }
    }
}
