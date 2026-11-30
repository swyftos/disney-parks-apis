package com.go.disney.disneycruise.onboard.legacyfolio.ui;

import android.os.Handler;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.onboard.legacyfolio.analytics.FolioMetricsAnalytics;
import com.go.disney.disneycruise.onboard.legacyfolio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.FolioDownloadState;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.vo.Resource;
import com.go.disney.disneycruise.vo.Status;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: FolioViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0017J\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0011J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0006\u0010\u001c\u001a\u00020\u0017J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011J\u0016\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\f\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/onboard/legacyfolio/ui/FolioViewModel;", "Landroidx/lifecycle/ViewModel;", "folioRepository", "Lcom/go/disney/disneycruise/onboard/legacyfolio/data/FolioRepository;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "folioMetricsAnalytics", "Lcom/go/disney/disneycruise/onboard/legacyfolio/analytics/FolioMetricsAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/onboard/legacyfolio/data/FolioRepository;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;Lcom/go/disney/disneycruise/onboard/legacyfolio/analytics/FolioMetricsAnalytics;)V", "folioLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/go/disney/disneycruise/vo/Resource;", "Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/Folio;", "guestFolioDownloadLiveData", "Lcom/go/disney/disneycruise/onboard/legacyfolio/data/model/FolioDownloadState;", "repoResultLiveData", "Landroidx/lifecycle/LiveData;", "guestFolioDownloadResultLiveData", "Lokhttp3/ResponseBody;", "handler", "Landroid/os/Handler;", "setHandler", "", "refreshFolio", "getFolioLiveData", "delayMillis", "", "removeCallbacks", "callGetGuestFolioDownload", "outputFile", "Ljava/io/File;", "getGuestFolioDownloadLiveData", "savePDFileToDirectory", "responseBody", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioViewModel.kt\ncom/go/disney/disneycruise/onboard/legacyfolio/ui/FolioViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"})
public final class FolioViewModel extends ViewModel {
    private final MediatorLiveData<Resource<Folio>> folioLiveData;
    private final FolioMetricsAnalytics folioMetricsAnalytics;
    private final FolioRepository folioRepository;
    private final MediatorLiveData<FolioDownloadState> guestFolioDownloadLiveData;
    private LiveData<Resource<ResponseBody>> guestFolioDownloadResultLiveData;
    private Handler handler;
    private LiveData<Resource<Folio>> repoResultLiveData;
    private final ShipConnectivityLiveData shipConnectivityLiveData;

    public FolioViewModel(FolioRepository folioRepository, ShipConnectivityLiveData shipConnectivityLiveData, FolioMetricsAnalytics folioMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        Intrinsics.checkNotNullParameter(folioMetricsAnalytics, "folioMetricsAnalytics");
        this.folioRepository = folioRepository;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.folioMetricsAnalytics = folioMetricsAnalytics;
        this.folioLiveData = new MediatorLiveData<>();
        this.guestFolioDownloadLiveData = new MediatorLiveData<>();
        this.handler = new Handler();
    }

    public final void setHandler(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handler = handler;
    }

    public final void refreshFolio() {
        refreshFolio(0L);
    }

    public final LiveData<Resource<Folio>> getFolioLiveData() {
        return this.folioLiveData;
    }

    private final void refreshFolio(long delayMillis) {
        this.handler.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModel$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FolioViewModel.refreshFolio$lambda$2(this.f$0);
            }
        }, delayMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshFolio$lambda$2(final FolioViewModel folioViewModel) {
        LiveData<Resource<Folio>> liveData = folioViewModel.repoResultLiveData;
        if (liveData != null) {
            folioViewModel.folioLiveData.removeSource(liveData);
        }
        LiveData<Resource<Folio>> folio = folioViewModel.folioRepository.getFolio();
        folioViewModel.repoResultLiveData = folio;
        MediatorLiveData<Resource<Folio>> mediatorLiveData = folioViewModel.folioLiveData;
        Intrinsics.checkNotNull(folio);
        mediatorLiveData.addSource(folio, new FolioViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FolioViewModel.refreshFolio$lambda$2$lambda$1(this.f$0, (Resource) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit refreshFolio$lambda$2$lambda$1(FolioViewModel folioViewModel, Resource resource) {
        long cacheDuration;
        folioViewModel.folioLiveData.setValue(resource);
        Intrinsics.checkNotNull(resource);
        if (resource.status == Status.SUCCESS && folioViewModel.shipConnectivityLiveData.isConnected()) {
            if (folioViewModel.folioRepository.isCacheValid()) {
                cacheDuration = DateUtils.getTimeUntilEndOfEvent(folioViewModel.folioRepository.getCacheTime(), folioViewModel.folioRepository.getCacheDuration());
            } else {
                cacheDuration = folioViewModel.folioRepository.getCacheDuration();
            }
            folioViewModel.refreshFolio(cacheDuration);
        } else if (resource.status == Status.ERROR) {
            FolioMetricsAnalytics folioMetricsAnalytics = folioViewModel.folioMetricsAnalytics;
            String str = resource.message;
            Intrinsics.checkNotNull(str);
            folioMetricsAnalytics.trackGetFolioErrorEvent(str);
        }
        return Unit.INSTANCE;
    }

    public final void removeCallbacks() {
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void callGetGuestFolioDownload(final File outputFile) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        LiveData<Resource<ResponseBody>> liveData = this.guestFolioDownloadResultLiveData;
        if (liveData != null) {
            this.guestFolioDownloadLiveData.removeSource(liveData);
        }
        LiveData<Resource<ResponseBody>> guestFolioDownload = this.folioRepository.getGuestFolioDownload();
        this.guestFolioDownloadResultLiveData = guestFolioDownload;
        if (guestFolioDownload != null) {
            MediatorLiveData<FolioDownloadState> mediatorLiveData = this.guestFolioDownloadLiveData;
            Intrinsics.checkNotNull(guestFolioDownload);
            mediatorLiveData.addSource(guestFolioDownload, new FolioViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FolioViewModel.callGetGuestFolioDownload$lambda$6$lambda$5(this.f$0, outputFile, (Resource) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit callGetGuestFolioDownload$lambda$6$lambda$5(FolioViewModel folioViewModel, File file, Resource resource) {
        Intrinsics.checkNotNull(resource);
        Status status = resource.status;
        if (status == Status.SUCCESS) {
            T t = resource.data;
            Intrinsics.checkNotNull(t);
            folioViewModel.savePDFileToDirectory((ResponseBody) t, file);
        } else if (status == Status.ERROR) {
            folioViewModel.guestFolioDownloadLiveData.setValue(new FolioDownloadState.GuestFolioDownloadError());
            String str = resource.message;
            if (str != null) {
                FolioMetricsAnalytics folioMetricsAnalytics = folioViewModel.folioMetricsAnalytics;
                Intrinsics.checkNotNull(str);
                folioMetricsAnalytics.trackGetGuestFolioDownloadErrorEvent(str);
            }
        }
        return Unit.INSTANCE;
    }

    public final LiveData<FolioDownloadState> getGuestFolioDownloadLiveData() {
        return this.guestFolioDownloadLiveData;
    }

    public final void savePDFileToDirectory(ResponseBody responseBody, File outputFile) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        try {
            if (!outputFile.exists()) {
                outputFile.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
            InputStream inputStreamByteStream = responseBody.byteStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamByteStream.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.close();
                    inputStreamByteStream.close();
                    this.guestFolioDownloadLiveData.setValue(new FolioDownloadState.GuestFolioDownloadSuccess());
                    return;
                }
            }
        } catch (Exception e) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.setValue(Resource.error("Error code: 500", null));
            this.guestFolioDownloadLiveData.addSource(mutableLiveData, new FolioViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioViewModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FolioViewModel.savePDFileToDirectory$lambda$8(this.f$0, (Resource) obj);
                }
            }));
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit savePDFileToDirectory$lambda$8(FolioViewModel folioViewModel, Resource resource) {
        folioViewModel.guestFolioDownloadLiveData.setValue(new FolioDownloadState.GuestFolioDownloadError());
        return Unit.INSTANCE;
    }
}
