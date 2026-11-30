package com.disney.wdpro.mstemplate.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.mstemplate.service.VideoTemplateService;
import com.disney.wdpro.mstemplate.service.VideoTemplateServiceImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mstemplate/di/VideoTemplateModule;", "", "<init>", "()V", "provideVideoTemplateService", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateService;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "videoTemplateService", "Lcom/disney/wdpro/mstemplate/service/VideoTemplateServiceImpl;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoTemplateModule {
    public final VideoTemplateService provideVideoTemplateService(ProxyFactory proxyFactory, VideoTemplateServiceImpl videoTemplateService) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(videoTemplateService, "videoTemplateService");
        Object objCreateProxy = proxyFactory.createProxy(videoTemplateService);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (VideoTemplateService) objCreateProxy;
    }
}
