package com.assaabloy.mobilekeys.api;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.disney.id.android.Guest;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/assaabloy/mobilekeys/api/SeosResource;", "Ljava/io/Closeable;", "close", "", "open", "read", "Lcom/assaabloy/seos/access/apdu/ApduCommand;", "write", Guest.DATA, "Lcom/assaabloy/seos/access/apdu/ApduResult;", "mobilekeys-android-sdk_release"}, k = 1, mv = {1, 1, OTResponseCode.MULTI_PROFILE_PROFILE_RENAMED_SUCCESSFULLY})
public interface SeosResource extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws SeosResourceException;

    void open() throws SeosResourceException;

    ApduCommand read() throws SeosResourceException;

    void write(ApduResult data) throws SeosResourceException;
}
