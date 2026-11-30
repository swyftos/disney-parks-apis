package com.disney.wdpro.ma.orion.ui.pam.jam.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContentModelMapper;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContentRepositoryImpl;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH!¢\u0006\u0002\b\tJ!\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\r\u001a\u00020\u000eH!¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/jam/di/OrionJamPurchaseModalContentBindingsModule;", "", "<init>", "()V", "provideOrionJamPurchaseModalContentSuspendRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContent;", "repo", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl;", "provideOrionJamPurchaseModalContentSuspendRepository$orion_ui_release", "provideOrionJamPurchaseModalContentMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentRepositoryImpl$JamGuestScreenContent;", "impl", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/pam/jam/OrionJamPurchaseModalScreenContentModelMapper;", "provideOrionJamPurchaseModalContentMapper$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionJamPurchaseModalContentBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract ModelMapper<OrionJamPurchaseModalScreenContentRepositoryImpl.JamGuestScreenContent, OrionJamPurchaseModalScreenContent> provideOrionJamPurchaseModalContentMapper$orion_ui_release(@NotNull OrionJamPurchaseModalScreenContentModelMapper impl);

    @NotNull
    public abstract MAScreenContentSuspendRepository<OrionJamPurchaseModalScreenContent> provideOrionJamPurchaseModalContentSuspendRepository$orion_ui_release(@NotNull OrionJamPurchaseModalScreenContentRepositoryImpl repo);
}
