package androidx.camera.core.impl;

import androidx.camera.core.CameraFilter;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface CameraConfig extends ReadableConfig {
    public static final Config.Option<CameraFilter> OPTION_CAMERA_FILTER = Config.Option.create("camerax.core.camera.cameraFilter", CameraFilter.class);
    public static final Config.Option<UseCaseConfigFactory> OPTION_USECASE_CONFIG_FACTORY = Config.Option.create("camerax.core.camera.useCaseConfigFactory", UseCaseConfigFactory.class);

    public interface Builder<B> {
        B setCameraFilter(CameraFilter cameraFilter);

        B setUseCaseConfigFactory(UseCaseConfigFactory useCaseConfigFactory);
    }

    default CameraFilter getCameraFilter() {
        return (CameraFilter) retrieveOption(OPTION_CAMERA_FILTER, CameraFilters.ANY);
    }

    UseCaseConfigFactory getUseCaseConfigFactory();
}
