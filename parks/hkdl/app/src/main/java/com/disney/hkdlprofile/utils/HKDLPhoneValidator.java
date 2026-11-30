package com.disney.hkdlprofile.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlprofile/utils/HKDLPhoneValidator;", "Lcom/disney/wdpro/support/input/validation/a;", "<init>", "()V", "", "input", "", "validate", "(Ljava/lang/String;)Z", "areaCode", "Ljava/lang/String;", "getAreaCode", "()Ljava/lang/String;", "setAreaCode", "(Ljava/lang/String;)V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HKDLPhoneValidator extends com.disney.wdpro.support.input.validation.a {
    private String areaCode = "852";

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final void setAreaCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.areaCode = str;
    }

    public boolean validate(String input) {
        dd0.h hVarK = dd0.h.k();
        try {
            dd0.m mVarI = hVarK.I(input, hVarK.s(Integer.parseInt(this.areaCode)));
            return hVarK.w(mVarI) && hVarK.q(mVarI) == dd0.h.c.MOBILE;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
