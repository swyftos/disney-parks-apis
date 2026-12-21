package com.facebook.common.closeables;

import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/common/closeables/AutoCloseableDelegate;", "T", "Ljava/io/Closeable;", "Lcom/facebook/common/closeables/AutoCleanupDelegate;", "initialValue", "<init>", "(Ljava/io/Closeable;)V", "fbcore_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutoCloseableDelegate<T extends Closeable> extends AutoCleanupDelegate<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public AutoCloseableDelegate() {
        Closeable closeable = null;
        this(closeable, 1, closeable);
    }

    public /* synthetic */ AutoCloseableDelegate(Closeable closeable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : closeable);
    }

    public AutoCloseableDelegate(@Nullable T t) {
        super(t, AutoCleanupDelegateKt.closeableCleanupFunction);
    }
}
