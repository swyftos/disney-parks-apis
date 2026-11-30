package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class bq0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final of0 k;
    public final jt3 l;

    public bq0(byte[] bArr, int i) {
        int i2;
        um umVar = new um(bArr);
        int i3 = i * 8;
        int i4 = i3 / 8;
        umVar.b = i4;
        umVar.c = i3 - (i4 * 8);
        umVar.b();
        this.a = umVar.a(16);
        this.b = umVar.a(16);
        this.c = umVar.a(24);
        this.d = umVar.a(24);
        int iA = umVar.a(20);
        this.e = iA;
        int i5 = 6;
        switch (iA) {
            case 8000:
                i2 = 4;
                break;
            case 16000:
                i2 = 5;
                break;
            case 22050:
                i2 = 6;
                break;
            case 24000:
                i2 = 7;
                break;
            case 32000:
                i2 = 8;
                break;
            case 44100:
                i2 = 9;
                break;
            case 48000:
                i2 = 10;
                break;
            case 88200:
                i2 = 1;
                break;
            case 96000:
                i2 = 11;
                break;
            case 176400:
                i2 = 2;
                break;
            case 192000:
                i2 = 3;
                break;
            default:
                i2 = -1;
                break;
        }
        this.f = i2;
        this.g = umVar.a(3) + 1;
        int iA2 = umVar.a(5) + 1;
        this.h = iA2;
        if (iA2 == 8) {
            i5 = 1;
        } else if (iA2 == 12) {
            i5 = 2;
        } else if (iA2 == 16) {
            i5 = 4;
        } else if (iA2 == 20) {
            i5 = 5;
        } else if (iA2 != 24) {
            i5 = -1;
        }
        this.i = i5;
        int iA3 = umVar.a(4);
        int iA4 = umVar.a(32);
        int i6 = up3.a;
        this.j = ((((long) iA3) & KeyboardMap.kValueMask) << 32) | (((long) iA4) & KeyboardMap.kValueMask);
        this.k = null;
        this.l = null;
    }

    public static jt3 b(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            int i2 = up3.a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                LogInstrumentation.w("FlacStreamMetadata", "Failed to parse Vorbis comment: ".concat(str));
            } else {
                arrayList.add(new wv5(strArrSplit[0], strArrSplit[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new jt3(arrayList);
    }

    public final long a(long j) {
        long j2 = (j * ((long) this.e)) / 1000000;
        long j3 = this.j - 1;
        int i = up3.a;
        return Math.max(0L, Math.min(j2, j3));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    public final th4 c(byte[] bArr, jt3 jt3Var) {
        bArr[4] = ByteCompanionObject.MIN_VALUE;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        jt3 jt3Var2 = this.l;
        if (jt3Var2 != null) {
            if (jt3Var == null) {
                jt3Var = jt3Var2;
            } else {
                et3[] et3VarArr = jt3Var.a;
                if (et3VarArr.length == 0) {
                    jt3Var = jt3Var2;
                } else {
                    jt3Var = new jt3((et3[]) up3.r(jt3Var2.a, et3VarArr));
                }
            }
        }
        s54 s54Var = new s54();
        s54Var.k = "audio/flac";
        s54Var.l = i;
        s54Var.x = this.g;
        s54Var.y = this.e;
        s54Var.m = Collections.singletonList(bArr);
        s54Var.i = jt3Var;
        return new th4(s54Var);
    }

    public bq0(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, of0 of0Var, jt3 jt3Var) {
        int i8;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        int i9 = 4;
        switch (i5) {
            case 8000:
                i8 = 4;
                break;
            case 16000:
                i8 = 5;
                break;
            case 22050:
                i8 = 6;
                break;
            case 24000:
                i8 = 7;
                break;
            case 32000:
                i8 = 8;
                break;
            case 44100:
                i8 = 9;
                break;
            case 48000:
                i8 = 10;
                break;
            case 88200:
                i8 = 1;
                break;
            case 96000:
                i8 = 11;
                break;
            case 176400:
                i8 = 2;
                break;
            case 192000:
                i8 = 3;
                break;
            default:
                i8 = -1;
                break;
        }
        this.f = i8;
        this.g = i6;
        this.h = i7;
        if (i7 == 8) {
            i9 = 1;
        } else if (i7 == 12) {
            i9 = 2;
        } else if (i7 != 16) {
            i9 = i7 != 20 ? i7 != 24 ? -1 : 6 : 5;
        }
        this.i = i9;
        this.j = j;
        this.k = of0Var;
        this.l = jt3Var;
    }
}
