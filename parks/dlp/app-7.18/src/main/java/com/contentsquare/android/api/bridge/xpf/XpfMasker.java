package com.contentsquare.android.api.bridge.xpf;

import com.contentsquare.android.core.features.logging.Logger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/contentsquare/android/api/bridge/xpf/XpfMasker;", "", "()V", "logger", "Lcom/contentsquare/android/core/features/logging/Logger;", "maskedViewsCount", "", "addMaskedView", "", "isForceMaskEnabled", "", "removeMaskedView", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class XpfMasker {

    @NotNull
    public static final XpfMasker INSTANCE = new XpfMasker();

    @NotNull
    private static final Logger logger = new Logger("XpfMasker");
    private static int maskedViewsCount;

    private XpfMasker() {
    }

    public final synchronized void addMaskedView() {
        maskedViewsCount++;
    }

    public final synchronized boolean isForceMaskEnabled() {
        return maskedViewsCount > 0;
    }

    public final synchronized void removeMaskedView() {
        maskedViewsCount--;
    }
}
