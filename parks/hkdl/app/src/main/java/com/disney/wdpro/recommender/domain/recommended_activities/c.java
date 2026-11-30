package com.disney.wdpro.recommender.domain.recommended_activities;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H¦B¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/domain/recommended_activities/c;", "", "Ljava/time/LocalDate;", "itineraryDate", "", "considerInteractions", "", "type", "a", "(Ljava/time/LocalDate;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {
    static /* synthetic */ Object b(c cVar, LocalDate localDate, boolean z, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invoke");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return cVar.a(localDate, z, str, continuation);
    }

    Object a(LocalDate localDate, boolean z, String str, Continuation<? super Boolean> continuation);
}
