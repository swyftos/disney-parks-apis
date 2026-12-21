package org.apache.commons.lang3.function;

import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
@FunctionalInterface
public interface ByteConsumer {
    public static final ByteConsumer NOP = new ByteConsumer() { // from class: org.apache.commons.lang3.function.ByteConsumer$$ExternalSyntheticLambda1
        @Override // org.apache.commons.lang3.function.ByteConsumer
        public final void accept(byte b) {
            ByteConsumer.lambda$static$0(b);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0(byte b) {
    }

    void accept(byte b);

    static ByteConsumer nop() {
        return NOP;
    }

    default ByteConsumer andThen(final ByteConsumer byteConsumer) {
        Objects.requireNonNull(byteConsumer);
        return new ByteConsumer() { // from class: org.apache.commons.lang3.function.ByteConsumer$$ExternalSyntheticLambda0
            @Override // org.apache.commons.lang3.function.ByteConsumer
            public final void accept(byte b) {
                this.f$0.lambda$andThen$0(byteConsumer, b);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$0(ByteConsumer byteConsumer, byte b) {
        accept(b);
        byteConsumer.accept(b);
    }
}
