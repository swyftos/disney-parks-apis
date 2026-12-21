package com.disney.cruise.disneycruise.vmtm;

import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import java.net.URL;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MbleCoreEnvironmentInstance.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/vmtm/MbleCoreEnvironmentInstance;", "Lcom/disney/wdpro/mblecore/common/MbleCoreEnvironment;", "<init>", "()V", "vmtmUrl", "Ljava/net/URL;", "getMagicBleVmmsUrl", "", "getUrlPathForBle", "replaceUrlSlugs", Constants.BRAZE_WEBVIEW_URL_EXTRA, "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MbleCoreEnvironmentInstance implements MbleCoreEnvironment {
    private URL vmtmUrl = new URL(RemoteConfig.getInstance().getMagicBleVmtmUrl());

    @Inject
    public MbleCoreEnvironmentInstance() {
    }

    public String getMagicBleVmmsUrl() {
        return this.vmtmUrl.getProtocol() + "://" + this.vmtmUrl.getHost();
    }

    public String getUrlPathForBle() {
        String path = this.vmtmUrl.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return replaceUrlSlugs(path);
    }

    private final String replaceUrlSlugs(String url) {
        return StringsKt.trimEnd(StringsKt.trimStart(StringsKt.replace$default(url, "{guestIdValue}", "", false, 4, (Object) null), new char[]{'/'}), new char[]{'/'});
    }
}
