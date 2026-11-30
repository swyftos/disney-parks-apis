package com.disney.wdpro.ma.support.ma_loader;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.view.factory.MADefaultAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.images.peptasia.MAFontDrawableCropStrategyFactory;
import com.disney.wdpro.ma.support.images.peptasia.MAImagePeptasiaLoader;
import com.disney.wdpro.ma.support.images.resource.MAResourceLoader;
import com.disney.wdpro.ma.support.images.url.MAImageUrlLoader;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/RendererFactoryProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "dummyCrashHelper", "com/disney/wdpro/ma/support/ma_loader/RendererFactoryProvider$dummyCrashHelper$1", "Lcom/disney/wdpro/ma/support/ma_loader/RendererFactoryProvider$dummyCrashHelper$1;", "drawableFactoryProvider", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RendererFactoryProvider {

    @NotNull
    private final MADrawableFactoryProvider drawableFactoryProvider;

    @NotNull
    private final RendererFactoryProvider$dummyCrashHelper$1 dummyCrashHelper;

    @NotNull
    private final MAImageLoader imageLoader;

    @NotNull
    private final MADefaultAssetTypeRendererFactory rendererFactory;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.disney.wdpro.analytics.o, com.disney.wdpro.ma.support.ma_loader.RendererFactoryProvider$dummyCrashHelper$1] */
    public RendererFactoryProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r0 = new o() { // from class: com.disney.wdpro.ma.support.ma_loader.RendererFactoryProvider$dummyCrashHelper$1
            public /* bridge */ /* synthetic */ String getCurrentSessionId() {
                return super.getCurrentSessionId();
            }

            public void init() {
            }

            @Deprecated(message = "Deprecated in Java")
            public void logHandledException(Throwable exception) {
            }

            public /* bridge */ /* synthetic */ boolean recordBreadcrumb(String str, Map map) {
                return super.recordBreadcrumb(str, map);
            }

            public boolean recordCustomEvent(String eventType, String eventName, Map<String, Object> eventAttributes) {
                return false;
            }

            public /* bridge */ /* synthetic */ void recordHandledException(Exception exc) {
                super.recordHandledException(exc);
            }

            public /* bridge */ /* synthetic */ void removeAttribute(String str) {
                super.removeAttribute(str);
            }

            public void sendBreadcrumb(String crumb) {
            }

            public /* bridge */ /* synthetic */ void setAttribute(String str, String str2) {
                super.setAttribute(str, str2);
            }

            public void shutDown() {
            }

            public /* bridge */ /* synthetic */ void trackTimedActionEnd(String str) {
                super.trackTimedActionEnd(str);
            }

            public /* bridge */ /* synthetic */ void trackTimedActionStart(String str, Map map) {
                super.trackTimedActionStart(str, map);
            }

            public /* bridge */ /* synthetic */ void trackTimedActionUpdate(String str, Map map) {
                super.trackTimedActionUpdate(str, map);
            }

            public /* bridge */ /* synthetic */ void trackTimedActionsFlagAsBackgrounded() {
                super.trackTimedActionsFlagAsBackgrounded();
            }

            public /* bridge */ /* synthetic */ void sendBreadcrumb(String str, boolean z) {
                super.sendBreadcrumb(str, z);
            }

            public /* bridge */ /* synthetic */ void trackTimedActionEnd(String str, String str2) {
                super.trackTimedActionEnd(str, str2);
            }
        };
        this.dummyCrashHelper = r0;
        MADrawableFactoryProvider mADrawableFactoryProvider = new MADrawableFactoryProvider((o) r0, new LinkedHashMap());
        this.drawableFactoryProvider = mADrawableFactoryProvider;
        MADefaultImageLoader mADefaultImageLoader = new MADefaultImageLoader(new MAImageUrlLoader(mADrawableFactoryProvider), new MAResourceLoader(), new MAImagePeptasiaLoader((o) r0, androidx.core.content.a.getColor(context, R.color.disney_blue), new MAFontDrawableCropStrategyFactory()));
        this.imageLoader = mADefaultImageLoader;
        this.rendererFactory = new MADefaultAssetTypeRendererFactory(mADefaultImageLoader, (o) r0, new MACrossFadeAnimator());
    }

    @NotNull
    public final MADefaultAssetTypeRendererFactory getRendererFactory() {
        return this.rendererFactory;
    }
}
