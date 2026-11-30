package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class b30 extends zh {
    public static final int b = Integer.numberOfLeadingZeros(31);
    public static final b30 c = new b30();

    public b30() {
        super("CharMatcher.whitespace()");
    }

    @Override // com.snap.camerakit.internal.db6
    public final boolean a(char c2) {
        return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c2) >>> b) == c2;
    }
}
