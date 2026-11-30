package com.google.crypto.tink.config;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
public final class GlobalTinkFlags {
    public static final TinkFlag validateKeysetsOnParsing = new TinkFlagImpl(false);

    private static class TinkFlagImpl implements TinkFlag {
        private final AtomicBoolean b;

        TinkFlagImpl(boolean b) {
            this.b = new AtomicBoolean(b);
        }

        @Override // com.google.crypto.tink.config.TinkFlag
        public boolean getValue() {
            return this.b.get();
        }

        @Override // com.google.crypto.tink.config.TinkFlag
        public void setValue(boolean t) {
            this.b.set(t);
        }
    }

    private GlobalTinkFlags() {
    }
}
