package com.assaabloy.mobilekeys.api.internal.statistics;

import android.telephony.cdma.CdmaCellLocation;
import android.view.KeyEvent;
import android.view.View;
import kotlin.Pair;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class n extends ai {
    private static int c = 1;
    private static int d;

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    static {
        a();
        new b((byte) 0);
        View.resolveSize(0, 0);
        KeyEvent.getMaxKeyCode();
        CdmaCellLocation.convertQuartSecToDecDegrees(0);
        int i = c + 113;
        d = i % 128;
        if (i % 2 != 0) {
            int i2 = 99 / 0;
        }
    }

    public n() {
        super(z.b.a, new Pair[0]);
    }

    static void a() {
    }
}
