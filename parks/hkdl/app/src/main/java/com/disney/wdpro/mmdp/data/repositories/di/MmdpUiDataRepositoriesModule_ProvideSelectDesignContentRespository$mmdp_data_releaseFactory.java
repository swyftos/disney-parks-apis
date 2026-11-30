package com.disney.wdpro.mmdp.data.repositories.di;

import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignContentCachedRepository;
import com.disney.wdpro.mmdp.data.repositories.content.selectdesign.MmdpSelectYourDesignContentRespository;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpUiDataRepositoriesModule_ProvideSelectDesignContentRespository$mmdp_data_releaseFactory implements e<MmdpSelectYourDesignContentRespository> {
    private final j<MmdpSelectYourDesignContentCachedRepository> contentRepositoryProvider;
    private final MmdpUiDataRepositoriesModule module;

    private MmdpUiDataRepositoriesModule_ProvideSelectDesignContentRespository$mmdp_data_releaseFactory(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpSelectYourDesignContentCachedRepository> jVar) {
        this.module = mmdpUiDataRepositoriesModule;
        this.contentRepositoryProvider = jVar;
    }

    public static MmdpUiDataRepositoriesModule_ProvideSelectDesignContentRespository$mmdp_data_releaseFactory create(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, j<MmdpSelectYourDesignContentCachedRepository> jVar) {
        return new MmdpUiDataRepositoriesModule_ProvideSelectDesignContentRespository$mmdp_data_releaseFactory(mmdpUiDataRepositoriesModule, jVar);
    }

    public static MmdpSelectYourDesignContentRespository provideSelectDesignContentRespository$mmdp_data_release(MmdpUiDataRepositoriesModule mmdpUiDataRepositoriesModule, MmdpSelectYourDesignContentCachedRepository mmdpSelectYourDesignContentCachedRepository) {
        return (MmdpSelectYourDesignContentRespository) i.e(mmdpUiDataRepositoriesModule.provideSelectDesignContentRespository$mmdp_data_release(mmdpSelectYourDesignContentCachedRepository));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpSelectYourDesignContentRespository m106get() {
        return provideSelectDesignContentRespository$mmdp_data_release(this.module, (MmdpSelectYourDesignContentCachedRepository) this.contentRepositoryProvider.get());
    }
}
