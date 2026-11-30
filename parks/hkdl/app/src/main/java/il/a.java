package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lil/a;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "<init>", "(Lcom/disney/hkdlcore/domain/UiConfigUseCase;)V", C4Constants.LogDomain.DEFAULT, "storeCode", "Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "a", "(Ljava/lang/String;)Lcom/disney/hkdlcore/data/model/OnePlatformListing;", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nConfigProductListUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigProductListUseCase.kt\ncom/disney/hkdlfulfillment/domain/ConfigProductListUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n295#2,2:27\n295#2,2:29\n*S KotlinDebug\n*F\n+ 1 ConfigProductListUseCase.kt\ncom/disney/hkdlfulfillment/domain/ConfigProductListUseCase\n*L\n16#1:27,2\n23#1:29,2\n*E\n"})
public final class a {
    public static final int b = UiConfigUseCase.$stable;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final UiConfigUseCase uiConfigUseCase;

    @Inject
    public a(UiConfigUseCase uiConfigUseCase) {
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        this.uiConfigUseCase = uiConfigUseCase;
    }

    public final OnePlatformListing a(String storeCode) {
        List<OnePlatformListing> listings;
        Intrinsics.checkNotNullParameter(storeCode, "storeCode");
        OnePlatformUiConfig uiConfig = this.uiConfigUseCase.getUiConfig();
        Object obj = null;
        if (uiConfig == null || (listings = uiConfig.getListings()) == null) {
            return null;
        }
        for (Object obj2 : listings) {
            if (Intrinsics.areEqual(((OnePlatformListing) obj2).getStoreCode(), storeCode)) {
                obj = obj2;
                break;
            }
        }
        return (OnePlatformListing) obj;
    }
}
