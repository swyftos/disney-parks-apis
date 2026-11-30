package com.disney.hkdlprofile.domain;

import com.disney.hkdlprofile.data.datasource.RemoteQrCodeDataSource;
import com.disney.hkdlprofile.profile.apimodels.GetQrCodeResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlprofile/domain/ProfileResourceUseCase;", "", "remoteQrCodeDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteQrCodeDataSource;", "<init>", "(Lcom/disney/hkdlprofile/data/datasource/RemoteQrCodeDataSource;)V", "qrCode", "Lcom/disney/hkdlprofile/profile/apimodels/GetQrCodeResponse;", "profileA2SAccessToken", "", "width", "", "height", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileResourceUseCase {
    private final RemoteQrCodeDataSource remoteQrCodeDataSource;

    @Inject
    public ProfileResourceUseCase(RemoteQrCodeDataSource remoteQrCodeDataSource) {
        Intrinsics.checkNotNullParameter(remoteQrCodeDataSource, "remoteQrCodeDataSource");
        this.remoteQrCodeDataSource = remoteQrCodeDataSource;
    }

    public final Object qrCode(String str, int i, int i2, Continuation<? super GetQrCodeResponse> continuation) {
        return this.remoteQrCodeDataSource.qrCode(str, i, i2, continuation);
    }
}
