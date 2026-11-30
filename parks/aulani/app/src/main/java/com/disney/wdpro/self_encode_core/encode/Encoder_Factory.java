package com.disney.wdpro.self_encode_core.encode;

import com.disney.wdpro.self_encode_core.adapters.DesfireEV1AdapterImpl;
import com.disney.wdpro.self_encode_core.interfaces.NfcReaderModeDelegate;
import com.disney.wdpro.self_encode_core.utils.AESEncryptionAndDecryption;
import dagger.internal.Factory;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class Encoder_Factory implements Factory<Encoder> {
    private final Provider<AESEncryptionAndDecryption> aesEncryptionAndDecryptionProvider;
    private final Provider<DesfireEV1AdapterImpl> desfireEV1AdapterImplProvider;
    private final Provider<CoroutineDispatcher> ioDispatcherProvider;
    private final Provider<NfcReaderModeDelegate> nfcReaderModeDelegateProvider;

    public Encoder_Factory(Provider<NfcReaderModeDelegate> provider, Provider<AESEncryptionAndDecryption> provider2, Provider<DesfireEV1AdapterImpl> provider3, Provider<CoroutineDispatcher> provider4) {
        this.nfcReaderModeDelegateProvider = provider;
        this.aesEncryptionAndDecryptionProvider = provider2;
        this.desfireEV1AdapterImplProvider = provider3;
        this.ioDispatcherProvider = provider4;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Encoder m511get() {
        return provideInstance(this.nfcReaderModeDelegateProvider, this.aesEncryptionAndDecryptionProvider, this.desfireEV1AdapterImplProvider, this.ioDispatcherProvider);
    }

    public static Encoder provideInstance(Provider<NfcReaderModeDelegate> provider, Provider<AESEncryptionAndDecryption> provider2, Provider<DesfireEV1AdapterImpl> provider3, Provider<CoroutineDispatcher> provider4) {
        return new Encoder((NfcReaderModeDelegate) provider.get(), (AESEncryptionAndDecryption) provider2.get(), (DesfireEV1AdapterImpl) provider3.get(), (CoroutineDispatcher) provider4.get());
    }

    public static Encoder_Factory create(Provider<NfcReaderModeDelegate> provider, Provider<AESEncryptionAndDecryption> provider2, Provider<DesfireEV1AdapterImpl> provider3, Provider<CoroutineDispatcher> provider4) {
        return new Encoder_Factory(provider, provider2, provider3, provider4);
    }

    public static Encoder newEncoder(NfcReaderModeDelegate nfcReaderModeDelegate, AESEncryptionAndDecryption aESEncryptionAndDecryption, DesfireEV1AdapterImpl desfireEV1AdapterImpl, CoroutineDispatcher coroutineDispatcher) {
        return new Encoder(nfcReaderModeDelegate, aESEncryptionAndDecryption, desfireEV1AdapterImpl, coroutineDispatcher);
    }
}
