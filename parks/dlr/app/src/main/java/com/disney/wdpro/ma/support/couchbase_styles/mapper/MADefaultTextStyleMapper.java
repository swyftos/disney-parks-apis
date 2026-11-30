package com.disney.wdpro.ma.support.couchbase_styles.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase_styles.MAFontNotFoundException;
import com.disney.wdpro.ma.support.couchbase_styles.MALocalFontResProvider;
import com.disney.wdpro.ma.support.couchbase_styles.model.MATextHexColor;
import com.disney.wdpro.ma.support.couchbase_styles.model.MATextStyle;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawTextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase_styles/mapper/MADefaultTextStyleMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/raw/MARawTextStyle;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/MATextStyle;", "localFontResProvider", "Lcom/disney/wdpro/ma/support/couchbase_styles/MALocalFontResProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase_styles/MALocalFontResProvider;)V", "map", "input", "ma-couchbase-styles_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMADefaultTextStyleMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADefaultTextStyleMapper.kt\ncom/disney/wdpro/ma/support/couchbase_styles/mapper/MADefaultTextStyleMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
public final class MADefaultTextStyleMapper implements ModelMapper<MARawTextStyle, MATextStyle> {

    @NotNull
    private final MALocalFontResProvider localFontResProvider;

    public MADefaultTextStyleMapper(@NotNull MALocalFontResProvider mALocalFontResProvider) {
        Intrinsics.checkNotNullParameter(mALocalFontResProvider, "localFontResProvider");
        this.localFontResProvider = mALocalFontResProvider;
    }

    @NotNull
    public MATextStyle map(@NotNull MARawTextStyle input) throws MAFontNotFoundException {
        Intrinsics.checkNotNullParameter(input, "input");
        MALocalFontResProvider mALocalFontResProvider = this.localFontResProvider;
        String typeface = input.getTypeface();
        if (typeface == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Integer localResForId = mALocalFontResProvider.getLocalResForId(typeface);
        if (localResForId == null) {
            throw new MAFontNotFoundException(input.getTypeface());
        }
        int iIntValue = localResForId.intValue();
        Integer size = input.getSize();
        if (size == null) {
            throw new IllegalArgumentException(("Font size was null for " + input.getTypeface()).toString());
        }
        int iIntValue2 = size.intValue();
        String color = input.getColor();
        if (color != null) {
            return new MATextStyle(iIntValue, iIntValue2, MATextHexColor.m4constructorimpl(color), null);
        }
        throw new IllegalArgumentException(("Color was null for " + input.getTypeface()).toString());
    }
}
