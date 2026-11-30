package com.assaabloy.mobilekeys.api.analytics;

import android.graphics.Color;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class c {

    @NotNull
    public final String a;

    @NotNull
    private final Map<String, String> c;

    @Nullable
    public final com.assaabloy.mobilekeys.api.analytics.a d;

    @NotNull
    public final String e;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static long b;
        private static int f;
        private static int g;

        @Nullable
        private com.assaabloy.mobilekeys.api.analytics.a a;

        @Nullable
        private String c;

        @NotNull
        private Map<String, String> d;

        @NotNull
        private String e;

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:10:0x0022
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        private static java.lang.String $$c(short r5, int r6, byte r7) {
            /*
                byte[] r0 = com.assaabloy.mobilekeys.api.analytics.c.a.$$a
                int r6 = r6 * 4
                int r6 = r6 + 4
                int r5 = 108 - r5
                int r7 = r7 * 4
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r4 = r7
                r3 = r2
                goto L24
            L14:
                r3 = r2
            L15:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L22
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L22:
                r4 = r0[r6]
            L24:
                int r4 = -r4
                int r5 = r5 + r4
                int r6 = r6 + 1
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.assaabloy.mobilekeys.api.analytics.c.a.$$c(short, int, byte):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            g = 0;
            f = 1;
            b = -7913517511176724336L;
        }

        public a(@NotNull String str) throws Throwable {
            Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
            this.e = str;
            Object[] objArr = new Object[1];
            h("㡏\ue350䫓鰉㡾꜑숽", (KeyEvent.getMaxKeyCode() >> 16) + 1, objArr);
            this.c = ((String) objArr[0]).intern();
            this.d = new HashMap();
        }

        private static void h(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            int i2 = ($11 + 97) % 128;
            $10 = i2;
            if (str != null) {
                int i3 = i2 + 107;
                $11 = i3 % 128;
                if (i3 % 2 == 0) {
                    charArray = str.toCharArray();
                    int i4 = 68 / 0;
                } else {
                    charArray = str.toCharArray();
                }
            } else {
                charArray = str;
            }
            q qVar = new q();
            char[] cArrA = q.a(b ^ (-8505602535158831873L), charArray, i);
            qVar.b = 4;
            while (true) {
                int i5 = qVar.b;
                if (i5 >= cArrA.length) {
                    objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                    return;
                }
                int i10 = i5 - 4;
                qVar.e = i10;
                try {
                    Object[] objArr2 = {Long.valueOf(cArrA[i5] ^ cArrA[i5 % 4]), Long.valueOf(i10), Long.valueOf(b)};
                    Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                    if (objE == null) {
                        int iArgb = Color.argb(0, 0, 0, 0) + 1982;
                        int maximumDrawingCacheSize = 19 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        String str$$c = $$c(b2, b3, b3);
                        Class cls = Long.TYPE;
                        objE = com.assaabloy.mobilekeys.api.internal.e.a(iArgb, maximumDrawingCacheSize, packedPositionType, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                    }
                    cArrA[i5] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                    Object[] objArr3 = {qVar, qVar};
                    Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                    if (objE2 == null) {
                        byte b4 = (byte) 1;
                        byte b5 = (byte) (b4 - 1);
                        objE2 = com.assaabloy.mobilekeys.api.internal.e.a(2078 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 20, (char) (TextUtils.getOffsetBefore(ResidentOffersDataFactory.EMPTY_STRING, 0) + 56878), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objE2).invoke(null, objArr3);
                    $10 = ($11 + 109) % 128;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
        }

        static void init$0() {
            $$a = new byte[]{60, 109, -67, SeosApduFactory.INS_GET_DATA};
            $$b = 202;
        }

        @NotNull
        public final c c() throws Throwable {
            g = (f + 79) % 128;
            if (StringsKt.isBlank(this.e)) {
                Object[] objArr = new Object[1];
                h("杀ḧ\u0ef4盽朓娧號믂皟䡩鑎ꦺ䑙禭ꋇ蘘初柷냆琑⇑锖셞抡㾘荓\uef0c卽ആ냐ﷱ䄩ᬊ\udedaங㿸\uea80찊ᠯⷰ\uf8b9敏⛾᩠홡", -ExpandableListView.getPackedPositionChild(0L), objArr);
                throw new RuntimeException(((String) objArr[0]).intern());
            }
            String str = this.e;
            String str2 = this.c;
            Intrinsics.checkNotNull(str2);
            c cVar = new c(str, str2, this.a, this.d, (byte) 0);
            f = (g + 111) % 128;
            return cVar;
        }

        @NotNull
        public final a e(@NotNull com.assaabloy.mobilekeys.api.analytics.a aVar) {
            g = (f + 95) % 128;
            Intrinsics.checkNotNullParameter(aVar, ResidentOffersDataFactory.EMPTY_STRING);
            this.a = aVar;
            int i = f + 21;
            g = i % 128;
            if (i % 2 != 0) {
                int i2 = 72 / 0;
            }
            return this;
        }
    }

    private c(String str, String str2, com.assaabloy.mobilekeys.api.analytics.a aVar, Map<String, String> map) {
        this.a = str;
        this.e = str2;
        this.d = aVar;
        this.c = map;
    }

    public /* synthetic */ c(String str, String str2, com.assaabloy.mobilekeys.api.analytics.a aVar, Map map, byte b) {
        this(str, str2, aVar, map);
    }
}
