package com.disney.wdpro.dlr.di;

import android.content.Context;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dlr/di/ga;", "", "<init>", "()V", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "environment", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;", "b", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;)Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ga {
    @Singleton
    @NotNull
    public final ScanAndGoConfiguration a(@NotNull Context context, @NotNull ScanAndGoEnvironment environment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(environment, "environment");
        ScanAndGoConfiguration.Builder builder = new ScanAndGoConfiguration.Builder();
        String string = context.getString(com.disney.wdpro.dlr.t.scan_and_go_facet_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return ScanAndGoConfiguration.Builder.withProp65Disclaimer$default(builder.withFacetId(string).withDiscountFaqUrl(environment.getScanAndGoApiConfiguration().getFaqDiscountsAndPromotionsUrl()).withDLRTermsAndConditions(), false, 1, (Object) null).build();
    }

    @Singleton
    @NotNull
    public final ScanAndGoEnvironment b(@NotNull DLREnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }
}
