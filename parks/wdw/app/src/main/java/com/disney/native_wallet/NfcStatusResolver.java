package com.disney.native_wallet;

import android.content.Context;
import android.nfc.NfcAdapter;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J!\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/native_wallet/NfcStatusResolver;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "resolve", "Lcom/disney/native_wallet/NfcStatus;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "hasNfcFeature", C4Constants.LogDomain.DEFAULT, "adapterEnabled", "resolve$native_wallet_release", "(ZLjava/lang/Boolean;)Lcom/disney/native_wallet/NfcStatus;", "native_wallet_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NfcStatusResolver {
    public static final int $stable = 0;

    @NotNull
    public static final NfcStatusResolver INSTANCE = new NfcStatusResolver();

    private NfcStatusResolver() {
    }

    @NotNull
    public final NfcStatus resolve(@NotNull Context context) {
        NfcAdapter defaultAdapter;
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        if (context.getPackageManager().hasSystemFeature("android.hardware.nfc") && (defaultAdapter = NfcAdapter.getDefaultAdapter(context)) != null) {
            return defaultAdapter.isEnabled() ? NfcStatus.AVAILABLE : NfcStatus.DISABLED;
        }
        return NfcStatus.UNAVAILABLE;
    }

    @NotNull
    public final NfcStatus resolve$native_wallet_release(boolean hasNfcFeature, @Nullable Boolean adapterEnabled) {
        if (hasNfcFeature && adapterEnabled != null) {
            return adapterEnabled.booleanValue() ? NfcStatus.AVAILABLE : NfcStatus.DISABLED;
        }
        return NfcStatus.UNAVAILABLE;
    }
}
