package com.disney.hkdlreservation.domain;

import android.content.Context;
import com.disney.hkdlcore.extensions.ViewKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/hkdlreservation/domain/TranslationUseCase;", "", "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "localize", "", "key", "hkdl-reservation-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TranslationUseCase {
    public static final int $stable = 8;
    private final Context applicationContext;

    @Inject
    public TranslationUseCase(Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
    }

    public final String localize(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ViewKt.localize(this.applicationContext, key);
    }
}
