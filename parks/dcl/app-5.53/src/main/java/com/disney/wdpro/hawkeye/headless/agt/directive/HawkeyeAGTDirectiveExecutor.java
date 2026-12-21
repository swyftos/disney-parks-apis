package com.disney.wdpro.hawkeye.headless.agt.directive;

import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: HawkeyeAGTDirectiveExecutor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J;\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u0002H\u0004\u0018\u00010\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "", "execute", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "T", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "directive", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "responseClass", "Lkotlin/reflect/KClass;", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface HawkeyeAGTDirectiveExecutor {
    <T extends HawkeyeAGTDirectiveResponse> Object execute(HawkeyeAGTDirective hawkeyeAGTDirective, KClass<T> kClass, Continuation<? super HawkeyeResult<? extends T>> continuation);
}
