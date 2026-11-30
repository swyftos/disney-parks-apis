package org.jxmpp.jid.parts;

import org.jxmpp.JxmppContext;
import org.jxmpp.stringprep.XmppStringPrepUtil;
import org.jxmpp.stringprep.XmppStringprepException;
import org.jxmpp.util.XmppStringUtils;

/* JADX INFO: loaded from: classes7.dex */
public class Localpart extends Part {
    private static final long serialVersionUID = 1;

    private Localpart(String str) {
        super(str);
    }

    public static Localpart fromUnescaped(String str) throws XmppStringprepException {
        return from(XmppStringUtils.escapeLocalpart(str));
    }

    public static Localpart from(String str) throws XmppStringprepException {
        return from(str, JxmppContext.getDefaultContext());
    }

    public static Localpart from(String str, JxmppContext jxmppContext) throws XmppStringprepException {
        String strLocalprep = XmppStringPrepUtil.localprep(str, jxmppContext);
        Part.assertNotLongerThan1023BytesOrEmpty(strLocalprep);
        return new Localpart(strLocalprep);
    }
}
