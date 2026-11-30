package com.assaabloy.mobilekeys.api.internal.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.view.Gravity;
import android.view.View;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.internal.r.c;
import com.assaabloy.mobilekeys.api.internal.r.n;
import com.assaabloy.mobilekeys.endpointApi.dto.EndpointApiProperty;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.e.b.q;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class h implements com.assaabloy.mobilekeys.api.internal.q.e.d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long b;
    private static int d;
    private static int f;

    @NotNull
    private final c a;

    @NotNull
    private final List<ApplicationProperty> c;

    @NotNull
    private final Context e;

    private static String $$c(int i, byte b2, byte b3) {
        int i2 = i + 107;
        int i3 = 3 - (b2 * 2);
        int i4 = b3 * 2;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[1 - i4];
        int i5 = 0 - i4;
        int i10 = -1;
        if (bArr == null) {
            int i11 = i3 + (-i5);
            i3 = i3;
            i2 = i11;
        }
        while (true) {
            i10++;
            bArr2[i10] = (byte) i2;
            int i12 = i3 + 1;
            if (i10 == i5) {
                return new String(bArr2, 0);
            }
            i3 = i12;
            i2 += -bArr[i12];
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        f = 1;
        b = 7271002720330999140L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull Context context, @NotNull c cVar, @NotNull List<? extends ApplicationProperty> list) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cVar, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(list, ResidentOffersDataFactory.EMPTY_STRING);
        this.e = context;
        this.a = cVar;
        this.c = list;
    }

    @SuppressLint({"ApplySharedPref"})
    private final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d c(SharedPreferences sharedPreferences, a aVar) throws Throwable {
        f = (d + 23) % 128;
        c cVar = this.a;
        Map<EndpointApiProperty, String> mapA = com.assaabloy.mobilekeys.api.internal.r.b.a(cVar.d, cVar.b, cVar.e, (ApplicationProperty[]) this.c.toArray(new ApplicationProperty[0]));
        if (aVar.i() != n.e(mapA)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Object[] objArr = new Object[1];
            g("\ue5a8콄\ue5cb翊릹躷ﲙ紋\ue3af蜰\uf61d狩", (Process.myPid() >> 22) + 1, objArr);
            editorEdit.remove(((String) objArr[0]).intern()).commit();
            return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
        }
        d = (f + 111) % 128;
        Intrinsics.checkNotNullExpressionValue(mapA, ResidentOffersDataFactory.EMPTY_STRING);
        this.a.b.d(com.assaabloy.mobilekeys.common.c.e.j.e(mapA, com.assaabloy.mobilekeys.common.c.e.j.c.a));
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        Object[] objArr2 = new Object[1];
        g("\ue5a8콄\ue5cb翊릹躷ﲙ紋\ue3af蜰\uf61d狩", -ImageFormat.getBitsPerPixel(0), objArr2);
        editorEdit2.remove(((String) objArr2[0]).intern()).commit();
        return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.d;
    }

    private static SharedPreferences d(Context context) throws Throwable {
        Object obj;
        int i = f + 121;
        d = i % 128;
        if (i % 2 != 0) {
            Object[] objArr = new Object[1];
            g("⍏捱⌢券㣳⊅텬ﱋ╏⬓\udbd1\uf3ab\u2fee\u2d71쉦\ue928つ㟞쐧\ue094㪋㡓캻\ue601", 1 << ((Process.getThreadPriority(1) << 90) * 24), objArr);
            obj = objArr[0];
        } else {
            Object[] objArr2 = new Object[1];
            g("⍏捱⌢券㣳⊅텬ﱋ╏⬓\udbd1\uf3ab\u2fee\u2d71쉦\ue928つ㟞쐧\ue094㪋㡓캻\ue601", 1 - ((Process.getThreadPriority(0) + 20) >> 6), objArr2);
            obj = objArr2[0];
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) obj).intern(), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, ResidentOffersDataFactory.EMPTY_STRING);
        return sharedPreferences;
    }

    private static boolean e(a aVar) {
        if (aVar.i() != -1) {
            f = (d + 15) % 128;
            return true;
        }
        d = (f + 123) % 128;
        return false;
    }

    private static void g(String str, int i, Object[] objArr) throws Throwable {
        $10 = ($11 + 23) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        q qVar = new q();
        char[] cArrA = q.a(b ^ (-8505602535158831873L), charArray, i);
        qVar.b = 4;
        $11 = ($10 + 89) % 128;
        while (true) {
            int i2 = qVar.b;
            if (i2 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $11 = ($10 + 105) % 128;
            int i3 = i2 - 4;
            qVar.e = i3;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i2] ^ cArrA[i2 % 4]), Long.valueOf(i3), Long.valueOf(b)};
                Object objE = com.assaabloy.mobilekeys.api.internal.e.e(-783806121);
                if (objE == null) {
                    int iRed = 1982 - Color.red(0);
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 19;
                    char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    byte b2 = (byte) ($$b & 1);
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, b3);
                    Class cls = Long.TYPE;
                    objE = com.assaabloy.mobilekeys.api.internal.e.a(iRed, iResolveSizeAndState, c, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i2] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = com.assaabloy.mobilekeys.api.internal.e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objE2 = com.assaabloy.mobilekeys.api.internal.e.a((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2079, Gravity.getAbsoluteGravity(0, 0) + 20, (char) (56878 - (Process.myPid() >> 22)), 1600006126, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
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
        $$a = new byte[]{85, 29, 8, -33};
        $$b = 47;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.e.d
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d b() throws Throwable {
        f = (d + 123) % 128;
        SharedPreferences sharedPreferencesD = d(this.e);
        a aVar = this.a.b;
        Intrinsics.checkNotNullExpressionValue(aVar, ResidentOffersDataFactory.EMPTY_STRING);
        if (!e(aVar)) {
            return com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d.c;
        }
        d = (f + 35) % 128;
        a aVar2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(aVar2, ResidentOffersDataFactory.EMPTY_STRING);
        com.assaabloy.mobilekeys.api.internal.q.e.d.EnumC0104d enumC0104dC = c(sharedPreferencesD, aVar2);
        int i = f + 105;
        d = i % 128;
        if (i % 2 == 0) {
            return enumC0104dC;
        }
        throw null;
    }
}
