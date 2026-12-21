package org.jxmpp.jid.parts;

import okhttp3.HttpUrl;
import org.jxmpp.JxmppContext;
import org.jxmpp.stringprep.XmppStringPrepUtil;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Resourcepart extends Part {
    public static final Resourcepart EMPTY = new Resourcepart(HttpUrl.FRAGMENT_ENCODE_SET);
    private static final long serialVersionUID = 1;

    private Resourcepart(String str) {
        super(str);
    }

    public static Resourcepart fromOrThrowUnchecked(CharSequence charSequence) {
        try {
            return from(charSequence.toString());
        } catch (XmppStringprepException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Resourcepart from(String str) throws XmppStringprepException {
        return from(str, JxmppContext.getDefaultContext());
    }

    public static Resourcepart from(String str, JxmppContext jxmppContext) throws XmppStringprepException {
        String strResourceprep = XmppStringPrepUtil.resourceprep(str, jxmppContext);
        Part.assertNotLongerThan1023BytesOrEmpty(strResourceprep);
        return new Resourcepart(strResourceprep);
    }
}
