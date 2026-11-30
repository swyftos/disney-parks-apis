package com.disney.wdpro.ma.support.avatar.mapper;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.avatar.MAAvatarURLToMAAssetTransformer;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/mapper/MAAvatarMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lkotlin/Pair;", "Lcom/disney/wdpro/facility/model/Avatar;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "input", "map", "(Lkotlin/Pair;)Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "Lcom/disney/wdpro/analytics/o;", "ma-avatar_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAvatarMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAvatarMapper.kt\ncom/disney/wdpro/ma/support/avatar/mapper/MAAvatarMapper\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,34:1\n27#2,5:35\n*S KotlinDebug\n*F\n+ 1 MAAvatarMapper.kt\ncom/disney/wdpro/ma/support/avatar/mapper/MAAvatarMapper\n*L\n18#1:35,5\n*E\n"})
public final class MAAvatarMapper implements ModelMapper<Pair<? extends Avatar, ? extends MAAvatarURLToMAAssetTransformer>, MAAvatarDTO> {

    @NotNull
    private final o crashHelper;

    @Inject
    public MAAvatarMapper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public MAAvatarDTO map(@NotNull Pair<? extends Avatar, ? extends MAAvatarURLToMAAssetTransformer> input) throws NoWhenBranchMatchedException {
        Result.Success failure;
        Intrinsics.checkNotNullParameter(input, "input");
        o oVar = this.crashHelper;
        try {
            String id = ((Avatar) input.getFirst()).getId();
            String name = ((Avatar) input.getFirst()).getName();
            if (id == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (name == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            MAAvatarURLToMAAssetTransformer mAAvatarURLToMAAssetTransformer = (MAAvatarURLToMAAssetTransformer) input.getSecond();
            String imageAvatar = ((Avatar) input.getFirst()).getImageAvatar();
            Intrinsics.checkNotNullExpressionValue(imageAvatar, "getImageAvatar(...)");
            failure = new Result.Success(new MAAvatarDTO(id, name, mAAvatarURLToMAAssetTransformer.invoke(imageAvatar)));
            if (failure instanceof Result.Success) {
                return (MAAvatarDTO) failure.getData();
            }
            if (failure instanceof Result.Failure) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
    }
}
