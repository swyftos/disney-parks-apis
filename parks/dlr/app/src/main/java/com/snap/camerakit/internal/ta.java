package com.snap.camerakit.internal;

import android.content.Context;
import android.content.res.AssetManager;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ta implements b56 {
    public final Context a;
    public final String b;
    public final String c;
    public final bu3 d;

    public ta(Context context, a5 a5Var, String str, String str2) {
        vc0.j(str, "rootPath");
        vc0.j(str2, "extensionFilter");
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = new bu3(ae2.i(new Callable() { // from class: com.snap.camerakit.internal.sa
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ta.b(this.a);
            }
        }).s(a5Var.i).v(), 0L, TimeUnit.NANOSECONDS, null);
    }

    public static final List b(ta taVar) throws IllegalAccessException, NoSuchAlgorithmException, IOException, InvocationTargetException {
        String str;
        Object next;
        Iterator it;
        gz4 gz4Var;
        int i;
        gr gw4Var;
        Set setSingleton;
        d34 as3Var;
        CharSequence charSequenceSubSequence;
        vc0.j(taVar, "this$0");
        String[] list = taVar.a.getAssets().list(taVar.b);
        if (list == null) {
            return y7.a;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (String str2 : list) {
            vc0.i(str2, "it");
            String str3 = taVar.c;
            vc0.j(str3, "suffix");
            if (str2.endsWith(str3)) {
                arrayList.add(str2);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str4 = (String) it2.next();
            vc0.i(str4, "lnsAssetPath");
            String strW = rn.w(taVar.c, str4);
            char[] cArr = new char[1];
            cArr[i2] = JwtParser.SEPARATOR_CHAR;
            List listJ = rn.j(strW, cArr);
            String str5 = (String) listJ.get(i2);
            if (listJ.size() > 1) {
                String str6 = (String) listJ.get(1);
                vc0.j(str6, "<this>");
                String strReplace = str6.replace('_', ' ');
                vc0.i(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
                str = strReplace;
            } else {
                str = null;
            }
            Iterator it3 = el.a.entrySet().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!vc0.f(((Map.Entry) next).getKey(), str4));
            Map.Entry entry = (Map.Entry) next;
            String str7 = entry != null ? (String) entry.getValue() : null;
            hp4 hp4Var = hp4.FILE_CHECKSUM;
            gz4 gz4Var2 = (str7 == null || hp4Var == null || rn.l(str7)) ? null : new gz4(str7, hp4Var);
            if (gz4Var2 == null) {
                throw new IllegalStateException("No validation found for lens with id: [" + str5 + ']');
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            InputStream inputStreamOpen = taVar.a.getAssets().open(taVar.b + '/' + str4);
            try {
                vc0.i(inputStreamOpen, "inputStream");
                byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
                while (true) {
                    int i3 = inputStreamOpen.read(bArr);
                    it = it2;
                    if (i3 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i3);
                    it2 = it;
                }
                byte[] bArrDigest = messageDigest.digest();
                vw5 vw5Var = fd.d;
                vc0.i(vw5Var, "base16()");
                String strC = vw5Var.c(bArrDigest);
                if (!vc0.f(gz4Var2.a, strC)) {
                    throw new IllegalStateException("Unexpected checksum [" + strC + "] for lens with id [" + str5 + "], expected [" + gz4Var2.a + ']');
                }
                wd0.a(inputStreamOpen, null);
                String str8 = Constants.SEPARATOR + taVar.b + '/' + str5 + ".png";
                try {
                    AssetManager assets = taVar.a.getAssets();
                    char[] cArr2 = {'/'};
                    vc0.j(str8, "<this>");
                    int length = str8.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            gz4Var = gz4Var2;
                            charSequenceSubSequence = Utils.Str.EMPTY_STRING;
                            break;
                        }
                        char[] cArr3 = cArr2;
                        char cCharAt = str8.charAt(i4);
                        gz4Var = gz4Var2;
                        int i5 = length;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= 1) {
                                i6 = -1;
                                break;
                            }
                            try {
                                if (cCharAt == cArr3[i6]) {
                                    break;
                                }
                                i6++;
                            } catch (IOException unused) {
                                i = 0;
                                fu0.a.f("SimpleAssetListLensRepository", "Expected icon at [" + str8 + "] for lens ID [" + str5 + "] but it does not exist", new Object[0]);
                                gw4Var = ea4.a;
                            }
                        }
                        if (!(i6 >= 0)) {
                            charSequenceSubSequence = str8.subSequence(i4, str8.length());
                            break;
                        }
                        i4++;
                        cArr2 = cArr3;
                        gz4Var2 = gz4Var;
                        length = i5;
                    }
                    assets.open(charSequenceSubSequence.toString()).close();
                    String str9 = "file://" + Constants.SEPARATOR + "android_asset/" + rn.t(str8, Constants.SEPARATOR);
                    vc0.j(str9, "uri");
                    if (!rn.r(str9, "file".concat(":"), true)) {
                        throw new IllegalArgumentException("Cannot create Uri.Local.File from [" + str9 + "] without a file protocol");
                    }
                    gw4Var = new gw4(str9);
                    i = 0;
                    String strA = o06.a(gw4Var);
                    LensesComponent.Lens.Media.Image.Png png = strA != null ? new LensesComponent.Lens.Media.Image.Png(strA) : null;
                    if (png != null) {
                        setSingleton = Collections.singleton(png);
                        vc0.i(setSingleton, "singleton(element)");
                    } else {
                        setSingleton = d30.a;
                    }
                    Set set = setSingleton;
                    if (set.isEmpty()) {
                        as3Var = ii3.a;
                    } else {
                        bi biVar = bi.a;
                        d30 d30Var = d30.a;
                        as3Var = new as3(new sz1(biVar, set, d30Var, biVar, d30Var), ez1.b(sz1.class));
                    }
                    d34 d34Var = as3Var;
                    tb0 tb0Var = new tb0(str5);
                    String str10 = Constants.SEPARATOR + taVar.b + '/' + str4;
                    vc0.j(str10, Constants.resourcePathKey);
                    String strConcat = "file://android_asset/".concat(rn.t(str10, Constants.SEPARATOR));
                    vc0.j(strConcat, "uri");
                    if (!rn.r(strConcat, "file".concat(":"), true)) {
                        throw new IllegalArgumentException(t74.a("Cannot create Uri.Local.File from [", strConcat, "] without a file protocol"));
                    }
                    arrayList2.add(new gp0(tb0Var, new gw4(strConcat), gz4Var, str, gw4Var, null, io2.c, null, v92.a, null, uz4.PRIVATE, d34Var, 96904));
                    i2 = i;
                    it2 = it;
                } catch (IOException unused2) {
                    gz4Var = gz4Var2;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wd0.a(inputStreamOpen, th);
                    throw th2;
                }
            }
        }
        return arrayList2;
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        return fv5Var instanceof dl5 ? this.d.A(new b1(fv5Var)) : this.d;
    }

    public /* synthetic */ ta(Context context, a5 a5Var) {
        this(context, a5Var, "lenses", ".lns");
    }
}
