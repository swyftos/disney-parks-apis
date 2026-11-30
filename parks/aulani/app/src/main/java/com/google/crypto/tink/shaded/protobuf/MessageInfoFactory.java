package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: aulani-dex\classes6.dex */
@CheckReturnValue
interface MessageInfoFactory {
    boolean isSupported(Class<?> clazz);

    MessageInfo messageInfoFor(Class<?> clazz);
}
