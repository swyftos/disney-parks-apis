package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.httpclient.Uri;
import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UrlBuilderImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mblecore/api/UrlBuilderImpl;", "Lcom/disney/wdpro/mblecore/api/UrlBuilder;", "environment", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "<init>", "(Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;)V", "buildTokenListUrl", "", "swid", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UrlBuilderImpl implements UrlBuilder {
    private final MbleCoreEnvironment environment;

    @Inject
    public UrlBuilderImpl(MbleCoreEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.environment = environment;
    }

    @Override // com.disney.wdpro.mblecore.api.UrlBuilder
    public String buildTokenListUrl(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Preconditions.checkArgument(!Strings.isNullOrEmpty(swid));
        String string = new Uri.Builder().encodedPath(this.environment.getMagicBleVmmsUrl()).appendEncodedPath(this.environment.getUrlPathForBle()).appendPath(swid).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
