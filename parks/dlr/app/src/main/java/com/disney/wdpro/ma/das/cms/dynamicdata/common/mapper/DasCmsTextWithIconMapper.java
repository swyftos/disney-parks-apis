package com.disney.wdpro.ma.das.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCmsTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/mapper/DasCmsTextWithIconMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCmsTextWithIcon;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCmsTextWithIconMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCmsTextWithIconMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/common/mapper/DasCmsTextWithIconMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final class DasCmsTextWithIconMapper implements ModelMapper<DasCmsTextWithIcon, DasTextWithIcon> {

    @NotNull
    private final MAAssetCache<DasCMSDocument> assetCache;

    @Inject
    public DasCmsTextWithIconMapper(@NotNull MAAssetCache<DasCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @Nullable
    public DasTextWithIcon map(@NotNull DasCmsTextWithIcon input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String assetId = input.getAssetId();
        MAAssetType mAAssetType = assetId != null ? this.assetCache.get(assetId) : null;
        if (mAAssetType == null) {
            return null;
        }
        return new DasTextWithIcon(mAAssetType, TextWithAccessibility.Companion.toAccessibilityText(input.getText(), input.getTextAccessibility()));
    }
}
