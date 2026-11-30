package com.disney.wdpro.opp.dine.settings;

import android.content.Context;
import com.disney.wdpro.commons.settings.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/settings/OppMooEnvironmentsSecretConfig;", "Lcom/disney/wdpro/commons/settings/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OppMooEnvironmentsSecretConfig extends f {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OppMooEnvironmentsSecretConfig(@NotNull Context context) {
        super(context, "OPP_ENV_SETTINGS");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
