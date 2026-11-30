package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"loggedInUserSwid", "", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getLoggedInUserSwid", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)Ljava/lang/String;", "ma-authentication_release"}, k = 2, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginExtensions.kt\ncom/disney/wdpro/ma/support/authentication/LoginExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,8:1\n1#2:9\n*E\n"})
public final class LoginExtensionsKt {
    public static final String getLoggedInUserSwid(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<this>");
        String userSwid = authenticationManager.getUserSwid();
        if (userSwid == null || !authenticationManager.isUserAuthenticated()) {
            return null;
        }
        return userSwid;
    }
}
