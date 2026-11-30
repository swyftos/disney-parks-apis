package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.extensions.ViewKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "localize", C4Constants.LogDomain.DEFAULT, "key", "isLocalizeNotFound", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TranslationUseCase {
    public static final int $stable = 8;
    private final Context applicationContext;

    @Inject
    public TranslationUseCase(Context context) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.applicationContext = context;
    }

    public final boolean isLocalizeNotFound(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual(ViewKt.localize(this.applicationContext, key), key);
    }

    public final String localize(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ViewKt.localize(this.applicationContext, key);
    }
}
