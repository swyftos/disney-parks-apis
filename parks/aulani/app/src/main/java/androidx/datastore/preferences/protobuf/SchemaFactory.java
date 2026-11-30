package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@CheckReturnValue
interface SchemaFactory {
    <T> Schema<T> createSchema(Class<T> messageType);
}
