package com.disney.wdpro.park.onetrust;

import android.content.Context;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/onetrust/g;", "Lcom/disney/wdpro/park/onetrust/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "a", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams$SdkParamsBuilder;", "c", "()Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams$SdkParamsBuilder;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProfileSyncParams$OTProfileSyncParamsBuilder;", "b", "()Lcom/onetrust/otpublishers/headless/Public/DataModel/OTProfileSyncParams$OTProfileSyncParamsBuilder;", "Landroid/content/Context;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements f {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.park.onetrust.f
    @NotNull
    public OTPublishersHeadlessSDK a() {
        return new OTPublishersHeadlessSDK(this.context);
    }

    @Override // com.disney.wdpro.park.onetrust.f
    @NotNull
    public OTProfileSyncParams.OTProfileSyncParamsBuilder b() {
        OTProfileSyncParams.OTProfileSyncParamsBuilder oTProfileSyncParamsBuilderNewInstance = OTProfileSyncParams.OTProfileSyncParamsBuilder.newInstance();
        Intrinsics.checkNotNullExpressionValue(oTProfileSyncParamsBuilderNewInstance, "newInstance(...)");
        return oTProfileSyncParamsBuilderNewInstance;
    }

    @Override // com.disney.wdpro.park.onetrust.f
    @NotNull
    public OTSdkParams.SdkParamsBuilder c() {
        OTSdkParams.SdkParamsBuilder sdkParamsBuilderNewInstance = OTSdkParams.SdkParamsBuilder.newInstance();
        Intrinsics.checkNotNullExpressionValue(sdkParamsBuilderNewInstance, "newInstance(...)");
        return sdkParamsBuilderNewInstance;
    }
}
