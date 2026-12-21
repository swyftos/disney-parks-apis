package org.jivesoftware.smack.compress.provider;

import org.jivesoftware.smack.compress.packet.Compressed;
import org.jivesoftware.smack.packet.XmlEnvironment;
import org.jivesoftware.smack.provider.NonzaProvider;
import org.jivesoftware.smack.xml.XmlPullParser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class CompressedProvider extends NonzaProvider<Compressed> {
    public static final CompressedProvider INSTANCE = new CompressedProvider();

    private CompressedProvider() {
    }

    @Override // org.jivesoftware.smack.provider.Provider
    public Compressed parse(XmlPullParser xmlPullParser, int i, XmlEnvironment xmlEnvironment) {
        return Compressed.INSTANCE;
    }
}
