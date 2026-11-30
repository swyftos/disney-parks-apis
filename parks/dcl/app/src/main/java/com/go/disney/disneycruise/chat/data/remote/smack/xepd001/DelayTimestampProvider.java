package com.go.disney.disneycruise.chat.data.remote.smack.xepd001;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.ExtensionElementProvider;
import org.jivesoftware.smack.xml.XmlPullParser;

/* JADX INFO: compiled from: DelayTimestampProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xepd001/DelayTimestampProvider;", "Lorg/jivesoftware/smack/provider/ExtensionElementProvider;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xepd001/DelayTimestampExtension;", "<init>", "()V", "parse", "parser", "Lorg/jivesoftware/smack/xml/XmlPullParser;", "initialDepth", "", "xmlEnvironment", "Lorg/jivesoftware/smack/packet/XmlEnvironment;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DelayTimestampProvider extends ExtensionElementProvider<DelayTimestampExtension> {
    @Override // org.jivesoftware.smack.provider.Provider
    public DelayTimestampExtension parse(XmlPullParser parser, int initialDepth, XmlEnvironment xmlEnvironment) {
        Intrinsics.checkNotNullParameter(parser, "parser");
        return new DelayTimestampExtension(parser.getAttributeValue(null, "stamp"));
    }
}
