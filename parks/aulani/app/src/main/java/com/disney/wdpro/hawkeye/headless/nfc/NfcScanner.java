package com.disney.wdpro.hawkeye.headless.nfc;

import android.app.Activity;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.wdpro.hawkeye.headless.nfc.readers.common.NFCReaderResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: NfcScanner.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0013J\b\u0010\u0018\u001a\u00020\u0013H\u0007J\b\u0010\u0019\u001a\u00020\u0013H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner;", "Landroidx/lifecycle/LifecycleObserver;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "nfcAdapter", "Landroid/nfc/NfcAdapter;", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner$Config;", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/nfc/NfcAdapter;Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner$Config;)V", "readerCallback", "Landroid/nfc/NfcAdapter$ReaderCallback;", "response", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/nfc/readers/common/NFCReaderResponse;", "results", "Lkotlinx/coroutines/flow/Flow;", "getResults", "()Lkotlinx/coroutines/flow/Flow;", "attach", "", "decodeGuestId", "tag", "Landroid/nfc/Tag;", "detach", "onPause", "onStart", "Companion", "Config", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NfcScanner implements LifecycleObserver {
    private static final int EXTRA_READER_PRESENCE_CHECK_DELAY = 3000;
    private static final Bundle NFC_EXTRA_READER_DEFAULT_OPTIONS;
    private static final int NFC_READER_MODE_DEFAULT_FLAGS = 1;
    private final AppCompatActivity activity;
    private final Config config;
    private final NfcAdapter nfcAdapter;
    private final NfcAdapter.ReaderCallback readerCallback;
    private final Channel<NFCReaderResponse> response;
    private final Flow<NFCReaderResponse> results;

    public NfcScanner(AppCompatActivity appCompatActivity, NfcAdapter nfcAdapter, Config config) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "activity");
        Intrinsics.checkNotNullParameter(nfcAdapter, "nfcAdapter");
        Intrinsics.checkNotNullParameter(config, ConfigurationDownloader.CONFIG_CACHE_NAME);
        this.activity = appCompatActivity;
        this.nfcAdapter = nfcAdapter;
        this.config = config;
        ReceiveChannel receiveChannelChannel$default = ChannelKt.Channel$default(-1, (BufferOverflow) null, (Function1) null, 6, (Object) null);
        this.response = receiveChannelChannel$default;
        this.results = FlowKt.receiveAsFlow(receiveChannelChannel$default);
        this.readerCallback = new NfcAdapter.ReaderCallback() { // from class: com.disney.wdpro.hawkeye.headless.nfc.NfcScanner$$ExternalSyntheticLambda0
            @Override // android.nfc.NfcAdapter.ReaderCallback
            public final void onTagDiscovered(Tag tag) {
                NfcScanner.m503readerCallback$lambda2(this.f$0, tag);
            }
        };
    }

    public /* synthetic */ NfcScanner(AppCompatActivity appCompatActivity, NfcAdapter nfcAdapter, Config config, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            NfcTagDecoder nfcTagDecoder = null;
            config = new Config(false, nfcTagDecoder, 3, nfcTagDecoder);
        }
        this(appCompatActivity, nfcAdapter, config);
    }

    /* JADX INFO: compiled from: NfcScanner.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/nfc/NfcScanner$Config;", "", "autoLifecycle", "", "nfcTagDecoder", "Lcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;", "(ZLcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;)V", "getAutoLifecycle", "()Z", "getNfcTagDecoder", "()Lcom/disney/wdpro/hawkeye/headless/nfc/NfcTagDecoder;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "hawkeye-headless-nfc_release"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Config {
        private final boolean autoLifecycle;
        private final NfcTagDecoder nfcTagDecoder;

        /* JADX WARN: Illegal instructions before constructor call */
        public Config() {
            NfcTagDecoder nfcTagDecoder = null;
            this(false, nfcTagDecoder, 3, nfcTagDecoder);
        }

        public static /* synthetic */ Config copy$default(Config config, boolean z, NfcTagDecoder nfcTagDecoder, int i, Object obj) {
            if ((i & 1) != 0) {
                z = config.autoLifecycle;
            }
            if ((i & 2) != 0) {
                nfcTagDecoder = config.nfcTagDecoder;
            }
            return config.copy(z, nfcTagDecoder);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getAutoLifecycle() {
            return this.autoLifecycle;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final NfcTagDecoder getNfcTagDecoder() {
            return this.nfcTagDecoder;
        }

        public final Config copy(boolean autoLifecycle, NfcTagDecoder nfcTagDecoder) {
            Intrinsics.checkNotNullParameter(nfcTagDecoder, "nfcTagDecoder");
            return new Config(autoLifecycle, nfcTagDecoder);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.autoLifecycle == config.autoLifecycle && Intrinsics.areEqual(this.nfcTagDecoder, config.nfcTagDecoder);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.autoLifecycle;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + this.nfcTagDecoder.hashCode();
        }

        public String toString() {
            return "Config(autoLifecycle=" + this.autoLifecycle + ", nfcTagDecoder=" + this.nfcTagDecoder + ')';
        }

        public Config(boolean z, NfcTagDecoder nfcTagDecoder) {
            Intrinsics.checkNotNullParameter(nfcTagDecoder, "nfcTagDecoder");
            this.autoLifecycle = z;
            this.nfcTagDecoder = nfcTagDecoder;
        }

        public final boolean getAutoLifecycle() {
            return this.autoLifecycle;
        }

        public /* synthetic */ Config(boolean z, NfcDefaultTagDecoder nfcDefaultTagDecoder, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? new NfcDefaultTagDecoder() : nfcDefaultTagDecoder);
        }

        public final NfcTagDecoder getNfcTagDecoder() {
            return this.nfcTagDecoder;
        }
    }

    public final Flow<NFCReaderResponse> getResults() {
        return this.results;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: readerCallback$lambda-2, reason: not valid java name */
    public static final void m503readerCallback$lambda2(NfcScanner nfcScanner, Tag tag) {
        Object obj;
        Intrinsics.checkNotNullParameter(nfcScanner, "this$0");
        try {
            Result.Companion companion = Result.Companion;
            Log.d("NFC", Intrinsics.stringPlus("Scanning Tag: ", tag.getId()));
            NFCReaderResponse nFCReaderResponseDecodeGuestId = nfcScanner.decodeGuestId(tag);
            Log.d("NFC", Intrinsics.stringPlus("Guest Id Found: ", nFCReaderResponseDecodeGuestId));
            obj = Result.constructor-impl(Boolean.valueOf(nfcScanner.response.offer(nFCReaderResponseDecodeGuestId)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public final void attach() {
        if (this.config.getAutoLifecycle()) {
            this.activity.getLifecycle().addObserver(this);
        }
        this.nfcAdapter.enableReaderMode((Activity) this.activity, this.readerCallback, 1, NFC_EXTRA_READER_DEFAULT_OPTIONS);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onStart() {
        Log.d("NFC", "Enabling Reader Mode");
        this.nfcAdapter.enableReaderMode((Activity) this.activity, this.readerCallback, 1, NFC_EXTRA_READER_DEFAULT_OPTIONS);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Log.d("NFC", "Disabling Reader Mode");
        this.nfcAdapter.disableReaderMode((Activity) this.activity);
    }

    public final void detach() {
        this.nfcAdapter.disableReaderMode((Activity) this.activity);
        this.activity.getLifecycle().removeObserver(this);
    }

    private final NFCReaderResponse decodeGuestId(Tag tag) {
        return NfcTagDecoder.DefaultImpls.decodeGuestId$default(this.config.getNfcTagDecoder(), tag, null, 2, null);
    }

    static {
        Bundle bundle = new Bundle();
        bundle.putInt("presence", EXTRA_READER_PRESENCE_CHECK_DELAY);
        NFC_EXTRA_READER_DEFAULT_OPTIONS = bundle;
    }
}
