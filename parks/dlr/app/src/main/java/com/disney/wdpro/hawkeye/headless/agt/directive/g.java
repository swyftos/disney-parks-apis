package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KClass;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J:\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006H¦@¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "T", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;", "directive", "Lkotlin/reflect/KClass;", "responseClass", "Lwt/a;", "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/f;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface g {
    @Nullable
    <T extends i> Object a(@NotNull f fVar, @Nullable KClass<T> kClass, @NotNull Continuation<? super wt.a<? extends T>> continuation);
}
