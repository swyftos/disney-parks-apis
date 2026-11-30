package com.disney.wdpro.park.adobe;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.Identity;
import com.adobe.marketing.mobile.MobileCore;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\r2\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\r2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/adobe/u;", "Lcom/disney/wdpro/park/adobe/s;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "", "f", "(Landroid/content/Context;)Z", "", "swId", "", "h", "(Ljava/lang/String;)V", "g", "()V", "Lkotlin/Function1;", "onComplete", "c", "(Lkotlin/jvm/functions/Function1;)V", "b", "()Ljava/lang/String;", "Lkotlin/Function0;", "resendMobilePushIdentifierToken", "a", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "SWID_KEY", "Ljava/lang/String;", "experienceCloudId", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class u implements s {
    public static final int $stable = 8;

    @NotNull
    private final String SWID_KEY;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @Nullable
    private String experienceCloudId;

    @Inject
    public u(@NotNull Context context, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.context = context;
        this.authenticationManager = authenticationManager;
        this.SWID_KEY = "SWID_KEY";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(u uVar, Function1 function1, String str) {
        uVar.experienceCloudId = str;
        function1.invoke(str);
    }

    private final boolean f(Context context) {
        NetworkInfo activeNetworkInfo;
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    private final void g() {
        MobileCore.m();
        this.experienceCloudId = null;
    }

    private final void h(String swId) {
        x.t(this.context, this.SWID_KEY, swId);
    }

    @Override // com.disney.wdpro.park.adobe.s
    public void a(@NotNull Function0<Unit> resendMobilePushIdentifierToken) {
        Intrinsics.checkNotNullParameter(resendMobilePushIdentifierToken, "resendMobilePushIdentifierToken");
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null || userSwid.length() == 0) {
            return;
        }
        String strB = b();
        if (strB.length() == 0) {
            h(userSwid);
        } else {
            if (Intrinsics.areEqual(userSwid, strB)) {
                return;
            }
            g();
            resendMobilePushIdentifierToken.invoke();
            h(userSwid);
        }
    }

    @Override // com.disney.wdpro.park.adobe.s
    @NotNull
    public String b() {
        String strE = x.e(this.context, this.SWID_KEY, "");
        return strE == null ? "" : strE;
    }

    @Override // com.disney.wdpro.park.adobe.s
    public void c(@NotNull final Function1<? super String, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        String str = this.experienceCloudId;
        if (str != null) {
            onComplete.invoke(str);
            return;
        }
        synchronized (this) {
            try {
                String str2 = this.experienceCloudId;
                if (str2 != null) {
                    onComplete.invoke(str2);
                } else if (f(this.context)) {
                    Identity.d(new AdobeCallback() { // from class: com.disney.wdpro.park.adobe.t
                        public final void b(Object obj) {
                            u.e(this.a, onComplete, (String) obj);
                        }
                    });
                } else {
                    onComplete.invoke((Object) null);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
