package hk0;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class in extends ip {
    public final il c;
    public final boolean d;

    public /* synthetic */ in(dd ddVar, String str, Exception exc, String str2, int i) {
        this(ddVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : exc, (i & 8) != 0 ? null : str2, null, (i & 32) != 0 ? il.UNKNOWN : null);
    }

    public final il a() {
        return this.c;
    }

    public in(dd codecType, String str, Throwable th, String str2, String str3, il tag) {
        String strB;
        String str4;
        String message;
        String message2;
        String message3;
        String strA;
        Intrinsics.checkNotNullParameter(codecType, "codecType");
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = new StringBuilder("errorMessage: ");
        sb.append(str);
        sb.append(", errorCode: ");
        sb.append((th == null || (message3 = th.getMessage()) == null || (strA = ko.a(message3)) == null) ? str != null ? ko.a(str) : null : strA);
        sb.append(", codecName: ");
        if (str2 == null) {
            strB = (th == null || (message2 = th.getMessage()) == null) ? null : ko.b(message2);
            if (strB == null) {
                strB = str != null ? ko.b(str) : null;
            }
        } else {
            strB = str2;
        }
        sb.append(strB);
        sb.append(", codecType: ");
        sb.append(codecType);
        sb.append(", errorTag: ");
        sb.append(tag);
        sb.append(", extraMessage: ");
        sb.append(str3);
        sb.append(", rootCause: ");
        sb.append(th != null ? com.google.common.base.c0.e(th) : null);
        super(sb.toString(), (Throwable) null);
        String strA2 = (th == null || (message = th.getMessage()) == null || (strA2 = ko.a(message)) == null) ? str != null ? ko.a(str) : null : strA2;
        tag = tag == il.UNKNOWN ? null : tag;
        if (tag == null) {
            tag = Intrinsics.areEqual(strA2, "0xffffec77") ? true : Intrinsics.areEqual(strA2, "0xfffffc03") ? il.CODEC_EXHAUSTED : il.CODEC_OTHER;
        }
        this.c = tag;
        this.d = a() == il.CODEC_EXHAUSTED || a() == il.CODEC_CONFIG || a() == il.CODEC_START;
        int i = km.a[codecType.ordinal()];
        if (i == 1) {
            str4 = "OMX.google.h264.encoder";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str4 = "OMX.google.h264.decoder";
        }
        Intrinsics.areEqual(str2, str4);
    }
}
