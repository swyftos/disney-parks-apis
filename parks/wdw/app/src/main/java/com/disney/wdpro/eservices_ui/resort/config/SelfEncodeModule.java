package com.disney.wdpro.eservices_ui.resort.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/config/SelfEncodeModule;", "", "<init>", "()V", "Lx70/a;", "provideDesfireEV1AdapterImpl", "()Lx70/a;", "Lc80/a;", "provideAESEncryptionAndDecryption", "()Lc80/a;", "La80/c;", "provideNfcEncoderReaderDelegate", "()La80/c;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelfEncodeModule {
    @NotNull
    public final c80.a provideAESEncryptionAndDecryption() {
        return new c80.a();
    }

    @NotNull
    public final x70.a provideDesfireEV1AdapterImpl() {
        return new x70.a();
    }

    @NotNull
    public final a80.c provideNfcEncoderReaderDelegate() {
        return new w70.d();
    }
}
