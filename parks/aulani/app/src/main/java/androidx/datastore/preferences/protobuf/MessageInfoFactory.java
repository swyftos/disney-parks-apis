package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@CheckReturnValue
interface MessageInfoFactory {
    boolean isSupported(Class<?> clazz);

    MessageInfo messageInfoFor(Class<?> clazz);
}
