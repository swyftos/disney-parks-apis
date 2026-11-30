package com.disney.id.android.core.configuration;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/core/configuration/IdentityConfigHeaderOverride;", "", "<init>", "()V", "COUNTRY_CODE", "", "PREDEFINED", "", "getPREDEFINED", "()Ljava/util/List;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IdentityConfigHeaderOverride {
    public static final IdentityConfigHeaderOverride INSTANCE = new IdentityConfigHeaderOverride();
    public static final String COUNTRY_CODE = "x-disney-identity-country-code";
    private static final List<String> PREDEFINED = CollectionsKt.listOf(COUNTRY_CODE);
    public static final int $stable = 8;

    private IdentityConfigHeaderOverride() {
    }

    public final List<String> getPREDEFINED() {
        return PREDEFINED;
    }
}
