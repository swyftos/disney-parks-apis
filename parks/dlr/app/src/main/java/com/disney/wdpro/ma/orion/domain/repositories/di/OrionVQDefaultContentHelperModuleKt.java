package com.disney.wdpro.ma.orion.domain.repositories.di;

import com.disney.wdpro.httpclient.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/httpclient/k0$c;", "", "kotlin.jvm.PlatformType", "buildDecodedString", "(Lcom/disney/wdpro/httpclient/k0$c;)Ljava/lang/String;", "decode", "(Ljava/lang/String;)Ljava/lang/String;", "orion-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionVQDefaultContentHelperModuleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildDecodedString(k0.c cVar) {
        String string = cVar.g().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return decode(string);
    }

    private static final String decode(String str) {
        return k0.d(str);
    }
}
