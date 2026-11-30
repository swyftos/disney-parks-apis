package com.disney.wdpro.hawkeye.domain.avatar;

import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTOConfiguration;
import com.disney.wdpro.ma.support.avatar.MAAvatarRepository;
import com.disney.wdpro.ma.support.avatar.MAAvatarURLToMAAssetTransformer;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.q;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\nJD\u0010\n\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006`\t*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\n\u0010\u000bJJ\u0010\u000e\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006`\t*\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/avatar/c;", "Lcom/disney/wdpro/hawkeye/domain/avatar/e;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;", "Lsu/q;", "guestResponse", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;Lsu/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "characterIdList", "i", "(Lcom/disney/wdpro/ma/support/avatar/MAAvatarRepository;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c extends e {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String DELIMITER_BEFORE = ";entityType=Avatar";

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.domain.avatar.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/avatar/c$a;", "", "<init>", "()V", "", "DELIMITER_BEFORE", "Ljava/lang/String;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String DELIMITER_BEFORE = ";entityType=Avatar";

        private Companion() {
        }
    }

    static /* synthetic */ Object d(final c cVar, MAAvatarRepository mAAvatarRepository, final q qVar, Continuation<? super Result<? extends Map<String, MAAvatarDTO>>> continuation) {
        return MAAvatarRepository.getAll$default(mAAvatarRepository, (MAAvatarDTOConfiguration) null, (MAAvatarURLToMAAssetTransformer) null, new Function1() { // from class: com.disney.wdpro.hawkeye.domain.avatar.b
            public final Object invoke(Object obj) {
                return Boolean.valueOf(c.h(this.a, qVar, (MAAvatarDTO) obj));
            }
        }, continuation, 3, (Object) null);
    }

    static /* synthetic */ Object e(c cVar, MAAvatarRepository mAAvatarRepository, final List<String> list, Continuation<? super Result<? extends Map<String, MAAvatarDTO>>> continuation) {
        return MAAvatarRepository.getAll$default(mAAvatarRepository, (MAAvatarDTOConfiguration) null, (MAAvatarURLToMAAssetTransformer) null, new Function1() { // from class: com.disney.wdpro.hawkeye.domain.avatar.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(c.f(list, (MAAvatarDTO) obj));
            }
        }, continuation, 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean f(List list, MAAvatarDTO mAAvatarDTO) {
        Intrinsics.checkNotNullParameter(mAAvatarDTO, "it");
        return list.contains(StringsKt.substringBefore$default(mAAvatarDTO.getId(), ";entityType=Avatar", (String) null, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean h(c cVar, q qVar, MAAvatarDTO mAAvatarDTO) {
        Intrinsics.checkNotNullParameter(mAAvatarDTO, "it");
        return cVar.c(qVar).contains(StringsKt.substringBefore$default(mAAvatarDTO.getId(), ";entityType=Avatar", (String) null, 2, (Object) null));
    }

    @Nullable
    default Object a(@NotNull MAAvatarRepository mAAvatarRepository, @NotNull q qVar, @NotNull Continuation<? super Result<? extends Map<String, MAAvatarDTO>>> continuation) {
        return d(this, mAAvatarRepository, qVar, continuation);
    }

    @Nullable
    default Object i(@NotNull MAAvatarRepository mAAvatarRepository, @NotNull List<String> list, @NotNull Continuation<? super Result<? extends Map<String, MAAvatarDTO>>> continuation) {
        return e(this, mAAvatarRepository, list, continuation);
    }
}
