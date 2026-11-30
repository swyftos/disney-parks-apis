package w70;

import android.app.Activity;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw70/d;", "La80/c;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "flags", "Lkotlin/Function0;", "", "sendDisabledNfc", "Lkotlin/Function1;", "Landroid/nfc/Tag;", "callback", "b", "(Landroid/app/Activity;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "a", "(Landroid/app/Activity;I)V", "Landroid/nfc/NfcAdapter;", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements a80.c {

    @Nullable
    private NfcAdapter nfcAdapter;

    @Inject
    public d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Activity activity, final Function1 function1, final Tag tag) {
        activity.runOnUiThread(new Runnable() { // from class: w70.c
            @Override // java.lang.Runnable
            public final void run() {
                d.f(function1, tag);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Function1 function1, Tag tag) {
        function1.invoke(tag);
    }

    @Override // a80.c
    public void a(@NotNull Activity activity, int flags) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            nfcAdapter.enableReaderMode(activity, null, flags, null);
        }
    }

    @Override // a80.c
    public void b(@NotNull final Activity activity, int flags, @NotNull Function0<Unit> sendDisabledNfc, @NotNull final Function1<? super Tag, Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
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
            nfcAdapter.enableReaderMode(activity, new NfcAdapter.ReaderCallback() { // from class: w70.b
                @Override // android.nfc.NfcAdapter.ReaderCallback
                public final void onTagDiscovered(Tag tag) {
                    d.e(activity, callback, tag);
                }
            }, flags, null);
        }
    }
}
