package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@CheckReturnValue
interface MessageInfo {
    MessageLite getDefaultInstance();

    ProtoSyntax getSyntax();

    boolean isMessageSetWireFormat();
}
