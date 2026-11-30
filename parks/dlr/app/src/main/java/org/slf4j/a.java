package org.slf4j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class a {
    static iq0.a a;

    static void a(iq0.a aVar) {
        if (aVar == null) {
            throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
        }
        a = aVar;
    }
}
