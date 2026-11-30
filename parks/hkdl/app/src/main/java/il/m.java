package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.MyExperience;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lil/m;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "<init>", "(Lcom/disney/hkdlcore/domain/UiConfigUseCase;)V", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class m {
    public static final int b = UiConfigUseCase.$stable;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final UiConfigUseCase uiConfigUseCase;

    @Inject
    public m(UiConfigUseCase uiConfigUseCase) {
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        this.uiConfigUseCase = uiConfigUseCase;
    }

    public final Object a(Continuation<? super List<String>> continuation) throws Exception {
        MyExperience myExperience;
        List<String> template;
        OnePlatformUiConfig uiConfig = this.uiConfigUseCase.getUiConfig();
        if (uiConfig == null || (myExperience = uiConfig.getMyExperience()) == null || (template = myExperience.getTemplate()) == null) {
            throw new Exception("null template file");
        }
        return template;
    }
}
