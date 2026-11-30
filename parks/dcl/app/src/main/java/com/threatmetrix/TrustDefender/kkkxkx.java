package com.threatmetrix.TrustDefender;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class kkkxkx implements dddgdg.ggdddg {

    /* JADX INFO: renamed from: b04440444ф0444фф, reason: contains not printable characters */
    public static int f1583b044404440444 = 15;

    /* JADX INFO: renamed from: b0444ф04440444фф, reason: contains not printable characters */
    public static int f1584b044404440444 = 1;

    /* JADX INFO: renamed from: bф044404440444фф, reason: contains not printable characters */
    public static int f1585b044404440444 = 2;

    /* JADX INFO: renamed from: bфф04440444фф, reason: contains not printable characters */
    public static int f1586b04440444;

    /* JADX INFO: renamed from: bффф0444фф, reason: contains not printable characters */
    private static final String f1587b0444;

    /* JADX INFO: renamed from: b0444фф0444фф, reason: contains not printable characters */
    private final CountDownLatch f1588b04440444;

    /* JADX INFO: renamed from: bф0444ф0444фф, reason: contains not printable characters */
    private final xkkxkx f1589b04440444;

    public private static class xkkxkx implements ServiceConnection {

        /* JADX INFO: renamed from: b04440444фф0444ф, reason: contains not printable characters */
        public static int f1590b044404440444 = 2;

        /* JADX INFO: renamed from: b0444ффф0444ф, reason: contains not printable characters */
        public static int f1591b04440444 = 13;

        /* JADX INFO: renamed from: bф0444фф0444ф, reason: contains not printable characters */
        public static int f1592b04440444 = 1;

        /* JADX INFO: renamed from: bфф0444ф0444ф, reason: contains not printable characters */
        public static int f1593b04440444;

        /* JADX INFO: renamed from: b0444044404440444фф, reason: contains not printable characters */
        private volatile IBinder f1594b0444044404440444 = null;

        /* JADX INFO: renamed from: bфффф0444ф, reason: contains not printable characters */
        private final CountDownLatch f1595b0444;

        public xkkxkx(CountDownLatch countDownLatch) {
            this.f1595b0444 = countDownLatch;
        }

        /* JADX INFO: renamed from: b04280428042804280428Ш, reason: contains not printable characters */
        public static int m6344b04280428042804280428() {
            return 1;
        }

        /* JADX INFO: renamed from: b0428Ш042804280428Ш, reason: contains not printable characters */
        public static int m6345b0428042804280428() {
            return 2;
        }

        /* JADX INFO: renamed from: b0428ШШШШ0428, reason: contains not printable characters */
        private static String m6346b04280428(IBinder iBinder) {
            Class cls = Character.TYPE;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    try {
                        parcelObtain.writeInterfaceToken((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Pλ\u001c\u001f\u001e-ζεδ\u0015\u0018\u0017&ί", (char) 214, 'E', (char) 1), String.class, cls, cls).invoke(null, "@ML\u000eHQRKQK\u0015IWN][VR\u001dW^e!UYi%a]_ipfdhes0lrykyvjv9UNr\u0006u\u0004\u0007|\b~\u0005~a}m\u0001\u000f\u0014\b\u0003\u0006", (char) 200, (char) 4));
                        iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        if (((m6347b0428042804280428() + f1592b04440444) * m6347b0428042804280428()) % f1590b044404440444 != f1593b04440444) {
                            f1591b04440444 = 66;
                            f1593b04440444 = m6347b0428042804280428();
                        }
                        String string = parcelObtain2.readString();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return string;
                    } catch (Exception e) {
                        try {
                            kkmkkk.mkmkkk.d(kkkxkx.m6342b04280428(), (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0012ӼafgxԁԂԃhmn\u007fԈ", (char) 241, 'C', (char) 0), String.class, cls, cls).invoke(null, "d\u0001\n\u000e\b\bD\u001a\u0016G\u0018\f\u001f\r\u0016\u001cNp\u0015(\u0018&)\u001f*!'!Z\u0005\u0001]:=", (char) 15, (char) 1), e.toString());
                            int i = f1591b04440444;
                            if (((f1592b04440444 + i) * i) % m6345b0428042804280428() != f1593b04440444) {
                                f1591b04440444 = m6347b0428042804280428();
                                f1593b04440444 = m6347b0428042804280428();
                            }
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            return null;
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }

        /* JADX INFO: renamed from: bШ0428042804280428Ш, reason: contains not printable characters */
        public static int m6347b0428042804280428() {
            return 90;
        }

        /* JADX INFO: renamed from: bШШШШШ0428, reason: contains not printable characters */
        public String m6348b0428() {
            IBinder iBinder = this.f1594b0444044404440444;
            if (iBinder != null) {
                return m6346b04280428(iBinder);
            }
            return null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                int i = f1591b04440444;
                if ((i * (f1592b04440444 + i)) % f1590b044404440444 != 0) {
                    f1591b04440444 = m6347b0428042804280428();
                    f1592b04440444 = m6347b0428042804280428();
                }
                int i2 = f1591b04440444;
                if ((i2 * (f1592b04440444 + i2)) % f1590b044404440444 != 0) {
                    f1591b04440444 = m6347b0428042804280428();
                    f1592b04440444 = m6347b0428042804280428();
                }
                this.f1594b0444044404440444 = iBinder;
                this.f1595b0444.countDown();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.f1594b0444044404440444 = null;
        }
    }

    static {
        int i = f1583b044404440444;
        if ((i * (f1584b044404440444 + i)) % f1585b044404440444 != 0) {
            f1583b044404440444 = m6341b042804280428();
            f1586b04440444 = 95;
        }
        f1587b0444 = kkmkkk.m6355b041D041D041D(kkkxkx.class);
    }

    public kkkxkx() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.f1588b04440444 = countDownLatch;
        this.f1589b04440444 = new xkkxkx(countDownLatch);
    }

    /* JADX INFO: renamed from: b04280428ШШШ0428, reason: contains not printable characters */
    public static int m6340b042804280428() {
        return 2;
    }

    /* JADX INFO: renamed from: b0428Ш0428ШШ0428, reason: contains not printable characters */
    public static int m6341b042804280428() {
        return 63;
    }

    /* JADX INFO: renamed from: bШ0428ШШШ0428, reason: contains not printable characters */
    public static /* synthetic */ String m6342b04280428() {
        String str = f1587b0444;
        int i = f1583b044404440444;
        int i2 = f1584b044404440444;
        int i3 = f1585b044404440444;
        if (((i + i2) * i) % i3 != f1586b04440444) {
            if ((i * (i2 + i)) % i3 != 0) {
                f1583b044404440444 = 99;
                f1586b04440444 = 37;
            }
            f1583b044404440444 = m6341b042804280428();
            f1586b04440444 = m6341b042804280428();
        }
        return str;
    }

    /* JADX INFO: renamed from: bШШ0428ШШ0428, reason: contains not printable characters */
    public static int m6343b04280428() {
        return 0;
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ggdddg
    public boolean bindToGooglePlayService(kkxkxx.kkkxxx kkkxxxVar) throws Exception {
        Class cls = Character.TYPE;
        try {
            if (kkkxxxVar != null) {
                Context context = kkkxxxVar.f1802b041B041B041B;
                int i = f1583b044404440444;
                if (((f1584b044404440444 + i) * i) % m6340b042804280428() != f1586b04440444) {
                    int iM6341b042804280428 = m6341b042804280428();
                    f1583b044404440444 = iM6341b042804280428;
                    if ((iM6341b042804280428 * (f1584b044404440444 + iM6341b042804280428)) % f1585b044404440444 != 0) {
                        f1583b044404440444 = m6341b042804280428();
                        f1586b04440444 = m6341b042804280428();
                    }
                    f1586b04440444 = m6341b042804280428();
                }
                if (context != null) {
                    try {
                        Intent intent = new Intent((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0001ѬѭQVWhѲѳW\\]nѸ", (char) 15, (char) 1), String.class, cls, cls, cls).invoke(null, "Yda!Y`_VZR\u001aLXMZVOI\u0012JOT\u000e@BP\nD>>FK?;=8D~C4@C5./v\u001b\u001b\u0007\u0017\u0018", Character.valueOf(Typography.greater), (char) 202, (char) 2));
                        try {
                            intent.setPackage((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0015Ҁdij{҅҆҇kpq\u0003Ҍ", '2', (char) 0), String.class, cls, cls).invoke(null, "t\u007f|<t{zqum5gshuqjd-ejo", 'O', (char) 3));
                            return kkkxxxVar.f1802b041B041B041B.bindService(intent, this.f1589b04440444, 1);
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                }
            }
            try {
                kkmkkk.wtf(f1587b0444, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(")Δtwv\u0006ΏΎ\u038dmpo~Έ", (char) 19, (char) 165, (char) 2), String.class, cls, cls).invoke(null, "\b.$#U\u0018#!&\u0016(#", Character.valueOf(Typography.cent), (char) 5));
                return false;
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (Exception e5) {
            throw e5;
        }
    }

    @Override // com.threatmetrix.TrustDefender.dddgdg.ggdddg
    public String getAdvertisingId(int i) throws Exception {
        Class cls = Character.TYPE;
        try {
            if (this.f1588b04440444.await(i, TimeUnit.MILLISECONDS)) {
                return this.f1589b04440444.m6348b0428();
            }
            try {
                kkmkkk.mkmkkk.d(f1587b0444, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0003ͮNQP_ͩͨͧGJIX͢", AbstractJsonLexerKt.COLON, (char) 164, (char) 2), String.class, cls, cls).invoke(null, "Njswqq.\u0004\u007f1yx\t5]\u0007\b\u0001\u0007\u0001<^\u0003\u0016\u0006\u0014\u0017\r\u0018\u000f\u0015\u000fHrnWL\u0002\u0018\u001d\u0016Q\"))", (char) 131, (char) 1));
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InterruptedException e2) {
            try {
                kkmkkk.mkmkkk.d(f1587b0444, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("V͂́!$#2̼̻\u001b\u001e\u001d,̶", (char) 133, (char) 5), String.class, cls, cls, cls).invoke(null, " :AC;9sGAp74Bl\u0013:904,e\u0006(9'34(1&*\"Y\u0002{V12", (char) 240, (char) 179, (char) 2), e2.toString());
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Exception e5) {
            kkmkkk.i(f1587b0444, e5.toString());
            int i2 = f1583b044404440444;
            if (((f1584b044404440444 + i2) * i2) % f1585b044404440444 != m6343b04280428()) {
                f1583b044404440444 = m6341b042804280428();
                f1586b04440444 = m6341b042804280428();
            }
        }
        return null;
    }
}
