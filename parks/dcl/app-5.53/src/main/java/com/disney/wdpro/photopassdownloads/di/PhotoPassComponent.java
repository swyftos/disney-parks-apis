package com.disney.wdpro.photopassdownloads.di;

import com.disney.wdpro.photopassdownloads.ui.DclDownloadsFragment;
import com.disney.wdpro.photopassdownloads.viewmodels.DpiViewModelFactory;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoPassComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Subcomponent
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\nJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/di/PhotoPassComponent;", "", "workerFactory", "Lcom/disney/wdpro/photopassdownloads/di/PhotoPassWorkerFactory;", "viewModelFactory", "Lcom/disney/wdpro/photopassdownloads/viewmodels/DpiViewModelFactory;", "inject", "", "fragment", "Lcom/disney/wdpro/photopassdownloads/ui/DclDownloadsFragment;", "Builder", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhotoPassComponent {

    /* JADX INFO: compiled from: PhotoPassComponent.kt */
    @Subcomponent.Builder
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/di/PhotoPassComponent$Builder;", "", "build", "Lcom/disney/wdpro/photopassdownloads/di/PhotoPassComponent;", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Builder {
        PhotoPassComponent build();
    }

    void inject(DclDownloadsFragment fragment);

    DpiViewModelFactory viewModelFactory();

    PhotoPassWorkerFactory workerFactory();
}
