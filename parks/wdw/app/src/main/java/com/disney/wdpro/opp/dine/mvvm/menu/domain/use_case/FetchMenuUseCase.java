package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.models.FetchMenuResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦B¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/FetchMenuResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackActionMenuError", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "trackStartOrderFromTutorial", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FetchMenuUseCase {
    @Nullable
    Object invoke(@NotNull Continuation<? super FetchMenuResponse> continuation);

    void trackActionMenuError(int errorType);

    void trackStartOrderFromTutorial();
}
