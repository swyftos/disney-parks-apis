package se0;

import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class h {
    final String a = UUID.randomUUID().toString();
    final String b;

    h(String str) {
        if (str == null) {
            this.b = null;
        } else {
            this.b = str.substring(Math.max(0, str.length() - 6));
        }
    }
}
