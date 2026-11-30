package com.disney.wdpro.opp.dine.common.crash_helper;

import android.content.Context;
import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelperSecretConfig;", "Lcom/disney/wdpro/commons/settings/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", OppStringUtils.EMPTY_STRING, "getEnvironment", "()Ljava/lang/String;", "secretConfig", "Lcom/disney/wdpro/commons/settings/f;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppCrashHelperSecretConfig extends f {
    public static final int $stable = 8;

    @NotNull
    private f secretConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OppCrashHelperSecretConfig(@NotNull Context context) {
        super(context, (String) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.secretConfig = fetch();
    }

    @NotNull
    public final String getEnvironment() {
        return this.secretConfig.getSelectedEnvironment();
    }
}
