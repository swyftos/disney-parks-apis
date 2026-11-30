package com.disney.wdpro.mmdp.data.utils;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.ma.support.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelperImpl;", "Lcom/disney/wdpro/mmdp/data/utils/AssetUrlHelper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "modifyUrlBasedOnDPIAndType", "", "url", "type", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class AssetUrlHelperImpl implements AssetUrlHelper {

    @NotNull
    private static final String FILE_NAME_TEMPLATE = "{fileName}";

    @NotNull
    private static final String FILE_TYPE_TEMPLATE = "{type}";

    @NotNull
    private final Context context;

    @Inject
    public AssetUrlHelperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.mmdp.data.utils.AssetUrlHelper
    @Nullable
    public String modifyUrlBasedOnDPIAndType(@Nullable String url, @NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (url == null) {
            return null;
        }
        Resources resources = this.context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        String strReplace$default = StringsKt.replace$default(url, FILE_NAME_TEMPLATE, ResourcesExtensionsKt.getDeviceDpi(resources), false, 4, (Object) null);
        if (strReplace$default != null) {
            return StringsKt.replace$default(strReplace$default, FILE_TYPE_TEMPLATE, type, false, 4, (Object) null);
        }
        return null;
    }
}
