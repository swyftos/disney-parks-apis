package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jb\u0010\u0002\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004`\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "", "getAll", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "maAvatarDTOConfiguration", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTOConfiguration;", "urlToMAAssetTransformer", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;", "customFilterPredicate", "Lkotlin/Function1;", "", "(Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTOConfiguration;Lcom/disney/wdpro/ma/support/avatar/MAAvatarURLToMAAssetTransformer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ma-avatar_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface MAAvatarRepository {

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object getAll$default(MAAvatarRepository mAAvatarRepository, MAAvatarDTOConfiguration mAAvatarDTOConfiguration, MAAvatarURLToMAAssetTransformer mAAvatarURLToMAAssetTransformer, Function1 function1, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAll");
        }
        if ((i & 1) != 0) {
            mAAvatarDTOConfiguration = new MAAvatarDefaultDTOConfigurationImpl();
        }
        if ((i & 2) != 0) {
            mAAvatarURLToMAAssetTransformer = new MAAvatarDefaultURLToMAAssetTransformerImpl();
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return mAAvatarRepository.getAll(mAAvatarDTOConfiguration, mAAvatarURLToMAAssetTransformer, function1, continuation);
    }

    Object getAll(MAAvatarDTOConfiguration mAAvatarDTOConfiguration, MAAvatarURLToMAAssetTransformer mAAvatarURLToMAAssetTransformer, Function1<? super MAAvatarDTO, Boolean> function1, Continuation<? super Result<? extends Map<String, MAAvatarDTO>>> continuation);
}
