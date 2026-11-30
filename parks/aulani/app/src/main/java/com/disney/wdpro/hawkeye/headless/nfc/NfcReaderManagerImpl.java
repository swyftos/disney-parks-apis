package com.disney.wdpro.hawkeye.headless.nfc;

import android.content.Context;
import android.nfc.NfcAdapter;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcReaderManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00040\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManagerImpl;", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager;", "Landroidx/lifecycle/LifecycleObserver;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$Config;", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$Config;)V", "nfcScanner", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner;", "weakRefActivity", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "attach", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcReaderManager$NfcScannerAttachmentState;", "getDefaultNfcAdapter", "Landroid/nfc/NfcAdapter;", "getScanner", "nfcAdapter", "isNfcEnabled", "", "onDestroy", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NfcReaderManagerImpl implements NfcReaderManager, LifecycleObserver {
    private final NfcReaderManager.Config config;
    private NfcScanner nfcScanner;
    private final WeakReference<AppCompatActivity> weakRefActivity;

    public NfcReaderManagerImpl(AppCompatActivity appCompatActivity, NfcReaderManager.Config config) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
        Intrinsics.checkNotNullParameter(config, ConfigurationDownloader.CONFIG_CACHE_NAME);
        this.config = config;
        this.weakRefActivity = new WeakReference<>(appCompatActivity);
        if (config.getAutoLifecycle()) {
            appCompatActivity.getLifecycle().addObserver(this);
        }
    }

    public /* synthetic */ NfcReaderManagerImpl(AppCompatActivity appCompatActivity, NfcReaderManager.Config config, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appCompatActivity, (i & 2) != 0 ? new NfcReaderManager.Config(false, null, 3, null) : config);
    }

    @Override // com.disney.wdpro.hawkeye.headless.nfc.NfcReaderManager
    public NfcReaderManager.NfcScannerAttachmentState attach() {
        AppCompatActivity appCompatActivity = this.weakRefActivity.get();
        if (appCompatActivity == null) {
            return new NfcReaderManager.NfcScannerAttachmentState.Failure(NfcReaderManager.NfcErrorState.NfcUnknownState.INSTANCE);
        }
        NfcAdapter defaultNfcAdapter = getDefaultNfcAdapter(appCompatActivity);
        if (defaultNfcAdapter != null && defaultNfcAdapter.isEnabled()) {
            return new NfcReaderManager.NfcScannerAttachmentState.Success(getScanner(appCompatActivity, defaultNfcAdapter));
        }
        if (defaultNfcAdapter == null) {
            return new NfcReaderManager.NfcScannerAttachmentState.Failure(NfcReaderManager.NfcErrorState.NfcAdapterNotFound.INSTANCE);
        }
        return !defaultNfcAdapter.isEnabled() ? new NfcReaderManager.NfcScannerAttachmentState.Failure(NfcReaderManager.NfcErrorState.NfcNotEnabled.INSTANCE) : new NfcReaderManager.NfcScannerAttachmentState.Failure(NfcReaderManager.NfcErrorState.NfcUnknownState.INSTANCE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        NfcScanner nfcScanner = this.nfcScanner;
        if (nfcScanner != null) {
            nfcScanner.detach();
        }
        this.nfcScanner = null;
    }

    private final NfcScanner getScanner(AppCompatActivity activity, NfcAdapter nfcAdapter) {
        NfcScanner nfcScanner = this.nfcScanner;
        if (nfcScanner != null) {
            return nfcScanner;
        }
        NfcScanner nfcScanner2 = new NfcScanner(activity, nfcAdapter, new NfcScanner.Config(this.config.getAutoLifecycle(), this.config.getNfcTagDecoder()));
        nfcScanner2.attach();
        this.nfcScanner = nfcScanner2;
        return nfcScanner2;
    }

    private final NfcAdapter getDefaultNfcAdapter(AppCompatActivity activity) {
        return NfcAdapter.getDefaultAdapter((Context) activity);
    }

    @Override // com.disney.wdpro.hawkeye.headless.nfc.NfcReaderManager
    public boolean isNfcEnabled() {
        NfcAdapter defaultNfcAdapter;
        AppCompatActivity appCompatActivity = this.weakRefActivity.get();
        return (appCompatActivity == null || (defaultNfcAdapter = getDefaultNfcAdapter(appCompatActivity)) == null || !defaultNfcAdapter.isEnabled()) ? false : true;
    }
}
