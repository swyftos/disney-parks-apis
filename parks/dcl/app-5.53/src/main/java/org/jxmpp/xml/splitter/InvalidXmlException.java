package org.jxmpp.xml.splitter;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public abstract class InvalidXmlException extends IOException {
    private static final long serialVersionUID = 1;
    private final char unexpectedChar;
    private final String xml;

    protected InvalidXmlException(CharSequence charSequence, char c, CharSequence charSequence2) {
        super(charSequence.toString());
        this.unexpectedChar = c;
        this.xml = charSequence2.toString();
    }

    public static final class InvalidEmptyTagException extends InvalidXmlException {
        private static final long serialVersionUID = 1;

        private InvalidEmptyTagException(CharSequence charSequence, char c, CharSequence charSequence2) {
            super(charSequence, c, charSequence2);
        }

        public static InvalidEmptyTagException create(char c, CharSequence charSequence) {
            StringBuilder sb = new StringBuilder();
            sb.append("Invalid empty tag, expected '>', but got '");
            sb.append(c);
            sb.append("'. Parsed xml so far: ");
            sb.append(charSequence);
            return new InvalidEmptyTagException(sb, c, charSequence);
        }
    }

    public static final class InvalidAttributeDeclarationException extends InvalidXmlException {
        private static final long serialVersionUID = 1;

        private InvalidAttributeDeclarationException(CharSequence charSequence, char c, CharSequence charSequence2) {
            super(charSequence, c, charSequence2);
        }

        public static InvalidAttributeDeclarationException create(char c, CharSequence charSequence) {
            StringBuilder sb = new StringBuilder();
            sb.append("Invalid attribute declaration, expected ''' or '\"', but got '");
            sb.append(c);
            sb.append("'. Parsed xml so far: ");
            sb.append(charSequence);
            return new InvalidAttributeDeclarationException(sb, c, charSequence);
        }
    }
}
