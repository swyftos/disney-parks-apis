package org.jxmpp.stringprep;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class XmppStringprepException extends IOException {
    private static final long serialVersionUID = -8491853210107124624L;
    private final String causingString;

    public XmppStringprepException(String str, Exception exc) {
        super("XmppStringprepException caused by '" + str + "': " + exc);
        initCause(exc);
        this.causingString = str;
    }

    public XmppStringprepException(String str, String str2) {
        super(str2);
        this.causingString = str;
    }

    public static class MissingDomainpart extends XmppStringprepException {
        private static final long serialVersionUID = 1;

        private MissingDomainpart(String str) {
            super(str, "The provided string does not have a domainpart");
        }

        public static MissingDomainpart from(String str, String str2) {
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append(str);
                sb.append('@');
            }
            if (str2 != null) {
                sb.append('/');
                sb.append(str2);
            }
            return new MissingDomainpart(sb.toString());
        }
    }
}
