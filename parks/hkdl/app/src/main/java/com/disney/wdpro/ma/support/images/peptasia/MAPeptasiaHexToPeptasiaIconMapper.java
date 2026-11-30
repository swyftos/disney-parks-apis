package com.disney.wdpro.ma.support.images.peptasia;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", MMEConstants.EMPTY, "<init>", "()V", "transform", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAPeptasiaIcon;", "peptasiaHex", MMEConstants.EMPTY, "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPeptasiaHexToPeptasiaIconMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPeptasiaHexToPeptasiaIconMapper.kt\ncom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,21:1\n138#2,4:22\n*S KotlinDebug\n*F\n+ 1 MAPeptasiaHexToPeptasiaIconMapper.kt\ncom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper\n*L\n14#1:22,4\n*E\n"})
public final class MAPeptasiaHexToPeptasiaIconMapper {
    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper() {
    }

    public final Result<MAImageAssetType.MAPeptasiaIcon> transform(String peptasiaHex) {
        Intrinsics.checkNotNullParameter(peptasiaHex, "peptasiaHex");
        try {
            return new Result.Success(new MAImageAssetType.MAPeptasiaIcon(String.valueOf((char) Integer.parseInt(peptasiaHex, CharsKt.checkRadix(16))), 0.0f, null, 6, null));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
