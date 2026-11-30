package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.service.business.UserApiClientImpl;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/support/ftue/j;", "Lcom/disney/wdpro/commons/deeplink/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "c", "()Lcom/disney/wdpro/support/ftue/j;", "Landroid/content/Context;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends com.disney.wdpro.commons.deeplink.b {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry d(j jVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent(jVar.context, (Class<?>) FtueActivity.class);
        intent.setAction(FtueActivity.ACTION_START_LOB);
        intent.putExtra("feature", uri.getQueryParameter("feature"));
        String queryParameter = uri.getQueryParameter(FtueActivity.EXTRA_SUCCESS_URL);
        if (queryParameter != null) {
            intent.putExtra(FtueActivity.EXTRA_SUCCESS_URL, queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS);
        if (queryParameter2 != null) {
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, UserApiClientImpl.PARAM_COUNTRY_CODE_VAL);
            String lowerCase = queryParameter2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean z = true;
            if (!Intrinsics.areEqual(lowerCase, UserApiClientImpl.PARAM_EPC_ANDROID_DEFAULT_VALUE) && Intrinsics.areEqual(lowerCase, "false")) {
                z = false;
            }
            intent.putExtra(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, z);
        }
        return new IntentNavigationEntry.b(intent).m();
    }

    @NotNull
    public final j c() {
        register(com.disney.wdpro.commons.deeplink.r.FLOW.getLink(), new Function1() { // from class: com.disney.wdpro.support.ftue.i
            public final Object invoke(Object obj) {
                return j.d(this.a, (Uri) obj);
            }
        });
        return this;
    }
}
