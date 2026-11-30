package com.assaabloy.mobilekeys.api.internal.i;

import android.media.AudioTrack;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import com.assaabloy.mobilekeys.api.ReaderConnectionInfoType;
import com.assaabloy.mobilekeys.api.filelogger.Log4KeysLogger;
import com.assaabloy.mobilekeys.api.internal.s;
import com.assaabloy.mobilekeys.api.internal.statistics.ae;
import com.assaabloy.mobilekeys.api.internal.statistics.ah;
import com.assaabloy.mobilekeys.api.internal.util.i;
import com.assaabloy.mobilekeys.api.network.NetworkConnectionEvent;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class e implements s {

    @NotNull
    private final String a;

    @NotNull
    private final Log4KeysLogger d;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.a.e e;

    public e(@NotNull String str, @NotNull com.assaabloy.mobilekeys.api.internal.a.e eVar) throws Throwable {
        Intrinsics.checkNotNullParameter(str, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(eVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = str;
        this.e = eVar;
        try {
            Object[] objArr = {e.class};
            Object objE = com.assaabloy.mobilekeys.api.internal.e.e(1650727570);
            this.d = (Log4KeysLogger) ((Method) (objE == null ? com.assaabloy.mobilekeys.api.internal.e.a(704 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 'Z' - AndroidCharacter.getMirror('0'), (char) (TextUtils.indexOf((CharSequence) ResidentOffersDataFactory.EMPTY_STRING, '0', 0, 0) + 4771), -1006623861, false, "b", new Class[]{Class.class}) : objE)).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    @NotNull
    public final com.assaabloy.mobilekeys.api.internal.a.e getEventBroadcaster() {
        return this.e;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    @NotNull
    public final Log4KeysLogger getLogger() {
        return this.d;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    public final /* synthetic */ Object onSessionClosedEvent() {
        return NetworkConnectionEvent.Companion.connectionClosed$mobilekeys_android_sdk_release(this.a);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    public final /* synthetic */ Object onSessionInfoEvent(StatusWord statusWord) {
        Intrinsics.checkNotNullParameter(statusWord, ResidentOffersDataFactory.EMPTY_STRING);
        NetworkConnectionEvent.Companion companion = NetworkConnectionEvent.Companion;
        String str = this.a;
        ReaderConnectionInfoType readerConnectionInfoTypeFromStatusWord = ReaderConnectionInfoType.fromStatusWord(statusWord);
        Intrinsics.checkNotNullExpressionValue(readerConnectionInfoTypeFromStatusWord, ResidentOffersDataFactory.EMPTY_STRING);
        return companion.connectionInfo$mobilekeys_android_sdk_release(str, readerConnectionInfoTypeFromStatusWord);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    public final /* synthetic */ Object onSessionOpenedEvent() {
        return NetworkConnectionEvent.Companion.connectionOpened$mobilekeys_android_sdk_release(this.a);
    }

    @Override // com.assaabloy.mobilekeys.api.internal.s
    public final void reportOnClosed(@NotNull i iVar) {
        Intrinsics.checkNotNullParameter(iVar, ResidentOffersDataFactory.EMPTY_STRING);
        iVar.a.c(new ah(ae.d, 0, 0L, ResidentOffersDataFactory.EMPTY_STRING, 0L, 0L, 0L, ResidentOffersDataFactory.EMPTY_STRING));
    }
}
