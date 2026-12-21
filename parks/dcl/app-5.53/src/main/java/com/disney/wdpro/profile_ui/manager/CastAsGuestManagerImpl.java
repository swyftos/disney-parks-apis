package com.disney.wdpro.profile_ui.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.business.CastAsGuestApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CastAsGuestManagerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl;", "Lcom/disney/wdpro/profile_ui/manager/CastAsGuestManager;", "Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "castAsGuestApiClient", "<init>", "(Lcom/disney/wdpro/service/business/CastAsGuestApiClient;)V", "Lcom/disney/wdpro/service/business/CastAsGuestApiClient;", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCastAsGuestManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastAsGuestManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1855#2,2:130\n1#3:132\n*S KotlinDebug\n*F\n+ 1 CastAsGuestManagerImpl.kt\ncom/disney/wdpro/profile_ui/manager/CastAsGuestManagerImpl\n*L\n91#1:130,2\n*E\n"})
public final class CastAsGuestManagerImpl implements CastAsGuestManager {
    private final CastAsGuestApiClient castAsGuestApiClient;

    @Inject
    public CastAsGuestManagerImpl(CastAsGuestApiClient castAsGuestApiClient) {
        Intrinsics.checkNotNullParameter(castAsGuestApiClient, "castAsGuestApiClient");
        this.castAsGuestApiClient = castAsGuestApiClient;
    }
}
