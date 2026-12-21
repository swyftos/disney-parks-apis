package com.facebook.common.closeables;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"closeableCleanupFunction", "Lkotlin/Function1;", "Ljava/io/Closeable;", "", "fbcore_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AutoCleanupDelegateKt {
    private static final Function1 closeableCleanupFunction = new Function1() { // from class: com.facebook.common.closeables.AutoCleanupDelegateKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj) {
            return AutoCleanupDelegateKt.closeableCleanupFunction$lambda$0((Closeable) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closeableCleanupFunction$lambda$0(Closeable closeable) throws IOException {
        Intrinsics.checkNotNullParameter(closeable, "it");
        closeable.close();
        return Unit.INSTANCE;
    }
}
