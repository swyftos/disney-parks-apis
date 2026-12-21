package org.jxmpp.jid.parts;

import org.jxmpp.JxmppContext;
import org.jxmpp.stringprep.XmppStringPrepUtil;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Domainpart extends Part {
    private static final long serialVersionUID = 1;

    private Domainpart(String str) {
        super(str);
    }

    public static Domainpart from(String str) throws XmppStringprepException {
        return from(str, JxmppContext.getDefaultContext());
    }

    public static Domainpart from(String str, JxmppContext jxmppContext) throws XmppStringprepException {
        if (str == null) {
            throw new XmppStringprepException(str, "Input 'domain' must not be null");
        }
        if (str.length() > 0 && str.charAt(str.length() - 1) == '.') {
            str = str.substring(0, str.length() - 1);
        }
        String strDomainprep = XmppStringPrepUtil.domainprep(str, jxmppContext);
        Part.assertNotLongerThan1023BytesOrEmpty(strDomainprep);
        return new Domainpart(strDomainprep);
    }
}
