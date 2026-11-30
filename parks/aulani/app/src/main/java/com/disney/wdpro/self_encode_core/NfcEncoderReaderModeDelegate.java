package com.disney.wdpro.self_encode_core;

import android.app.Activity;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.self_encode_core.interfaces.NfcReaderModeDelegate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcEncoder.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J>\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00060\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/self_encode_core/NfcEncoderReaderModeDelegate;", "Lcom/disney/wdpro/self_encode_core/interfaces/NfcReaderModeDelegate;", "()V", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "disableReaderMode", "", "activity", "Landroid/app/Activity;", "enableReaderMode", "flags", "", "sendDisabledNfc", "Lkotlin/Function0;", "callback", "Lkotlin/Function1;", "Landroid/nfc/Tag;", "onCleared", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class NfcEncoderReaderModeDelegate implements NfcReaderModeDelegate {
    private NfcAdapter nfcAdapter;

    @Inject
    public NfcEncoderReaderModeDelegate() {
    }

    @Override // com.disney.wdpro.self_encode_core.interfaces.NfcReaderModeDelegate
    public void enableReaderMode(final Activity activity, int flags, Function0<Unit> sendDisabledNfc, final Function1<? super Tag, Unit> callback) {
        Intrinsics.checkNotNullParameter(sendDisabledNfc, "sendDisabledNfc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(activity);
        this.nfcAdapter = defaultAdapter;
        if (defaultAdapter != null && !defaultAdapter.isEnabled()) {
            sendDisabledNfc.invoke();
            return;
        }
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.enableReaderMode(activity, new NfcAdapter.ReaderCallback() { // from class: com.disney.wdpro.self_encode_core.NfcEncoderReaderModeDelegate$$ExternalSyntheticLambda1
                @Override // android.nfc.NfcAdapter.ReaderCallback
                public final void onTagDiscovered(Tag tag) {
                    NfcEncoderReaderModeDelegate.enableReaderMode$lambda$1(activity, callback, tag);
                }
            }, flags, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableReaderMode$lambda$1(Activity activity, final Function1 function1, final Tag tag) {
        Intrinsics.checkNotNullParameter(function1, "$callback");
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.disney.wdpro.self_encode_core.NfcEncoderReaderModeDelegate$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NfcEncoderReaderModeDelegate.enableReaderMode$lambda$1$lambda$0(function1, tag);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableReaderMode$lambda$1$lambda$0(Function1 function1, Tag tag) {
        Intrinsics.checkNotNullParameter(function1, "$callback");
        function1.invoke(tag);
    }

    @Override // com.disney.wdpro.self_encode_core.interfaces.NfcReaderModeDelegate
    public void disableReaderMode(Activity activity) {
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.disableReaderMode(activity);
        }
    }

    @Override // com.disney.wdpro.self_encode_core.interfaces.NfcReaderModeDelegate
    public void onCleared() {
        this.nfcAdapter = null;
    }
}
