package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.sag.data.configuration.ScanAndGoConfiguration;
import com.disney.wdpro.sag.data.configuration.ScanAndGoEnvironment;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/hd;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "environment", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;", "b", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/sag/data/configuration/ScanAndGoEnvironment;)Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class hd {
    @Singleton
    @NotNull
    public final ScanAndGoConfiguration a(@NotNull Context context, @NotNull ScanAndGoEnvironment environment) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(environment, "environment");
        ScanAndGoConfiguration.Builder builder = new ScanAndGoConfiguration.Builder();
        String string = context.getString(vk.k.scan_and_go_facet_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return builder.withFacetId(string).withDiscountFaqUrl(environment.getScanAndGoApiConfiguration().getFaqDiscountsAndPromotionsUrl()).withWDWTermsAndConditions().build();
    }

    @Singleton
    @NotNull
    public final ScanAndGoEnvironment b(@NotNull com.disney.wdpro.android.mdx.application.settings.e environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }
}
