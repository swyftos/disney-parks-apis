package com.disney.cruise.disneycruise.utils;

import android.app.Application;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdobeExperiencePlatformHelperImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/cruise/disneycruise/utils/AdobeExperiencePlatformHelperImpl;", "", "<init>", "()V", "Landroid/app/Application;", "application", "", "isAssuranceEnabled", "(Landroid/app/Application;)Z", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdobeExperiencePlatformHelperImpl {
    public static final AdobeExperiencePlatformHelperImpl INSTANCE = new AdobeExperiencePlatformHelperImpl();

    public boolean isAssuranceEnabled(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return false;
    }

    private AdobeExperiencePlatformHelperImpl() {
    }
}
