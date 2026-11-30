package com.assaabloy.seos.c.b;

import com.assaabloy.seos.access.apdu.StatusWord;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements z {
    private static int d = 0;
    private static int e = 1;

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) {
        com.assaabloy.seos.c.g.a aVar = new com.assaabloy.seos.c.g.a() { // from class: com.assaabloy.seos.c.b.c.1
            private static int a = 1;
            private static int c;

            @Override // com.assaabloy.seos.c.g.a
            public final com.assaabloy.seos.c.g.d b(com.assaabloy.seos.c.g gVar2, boolean z) {
                com.assaabloy.seos.c.g.d dVar = new com.assaabloy.seos.c.g.d(StatusWord.NO_ERROR);
                int i = c;
                int i2 = i & 89;
                int i3 = ((((i ^ 89) | i2) << 1) - (~(-((i | 89) & (~i2))))) - 1;
                a = i3 % 128;
                if (i3 % 2 != 0) {
                    return dVar;
                }
                throw null;
            }
        };
        int i = (-2) - ((d + 72) ^ (-1));
        e = i % 128;
        if (i % 2 != 0) {
            return aVar;
        }
        throw null;
    }
}
