package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class ri2 {
    public static final my5 d = new jq();
    public final int a;
    public final th4[] b;
    public int c;

    public ri2(th4... th4VarArr) {
        if (th4VarArr.length <= 0) {
            throw new IllegalArgumentException();
        }
        this.b = th4VarArr;
        this.a = th4VarArr.length;
        String str = th4VarArr[0].c;
        str = (str == null || str.equals("und")) ? Utils.Str.EMPTY_STRING : str;
        int i = th4VarArr[0].e | 16384;
        int i2 = 1;
        while (true) {
            th4[] th4VarArr2 = this.b;
            if (i2 >= th4VarArr2.length) {
                return;
            }
            String str2 = th4VarArr2[i2].c;
            if (!str.equals((str2 == null || str2.equals("und")) ? Utils.Str.EMPTY_STRING : str2)) {
                th4[] th4VarArr3 = this.b;
                LogInstrumentation.e("TrackGroup", bn5.a(Utils.Str.EMPTY_STRING, new IllegalStateException("Different languages combined in one TrackGroup: '" + th4VarArr3[0].c + "' (track 0) and '" + th4VarArr3[i2].c + "' (track " + i2 + ")")));
                return;
            }
            th4[] th4VarArr4 = this.b;
            if (i != (th4VarArr4[i2].e | 16384)) {
                LogInstrumentation.e("TrackGroup", bn5.a(Utils.Str.EMPTY_STRING, new IllegalStateException("Different role flags combined in one TrackGroup: '" + Integer.toBinaryString(th4VarArr4[0].e) + "' (track 0) and '" + Integer.toBinaryString(this.b[i2].e) + "' (track " + i2 + ")")));
                return;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ri2.class == obj.getClass()) {
            ri2 ri2Var = (ri2) obj;
            if (this.a == ri2Var.a && Arrays.equals(this.b, ri2Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = Arrays.hashCode(this.b) + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER;
        }
        return this.c;
    }
}
