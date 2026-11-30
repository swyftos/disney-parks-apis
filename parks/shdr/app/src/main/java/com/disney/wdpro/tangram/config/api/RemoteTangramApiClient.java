package com.disney.wdpro.tangram.config.api;

import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ \u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H'J0\u0010\u0007\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClient;", "", "fetchRemoteStructure", "Lcom/disney/wdpro/tangram/config/model/RemoteStructureResponse;", "queryParams", "", "", "fetchRemoteStructureSync", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Ljava/util/Map;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RemoteTangramApiClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String IS_IN_PARK_KEY = "isInPark";
    public static final String PAGE_CATEGORY_KEY = "pageCategory";
    public static final String SWID_KEY = "swid";
    public static final String TYPE_KEY = "type";

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/tangram/config/api/RemoteTangramApiClient$Companion;", "", "<init>", "()V", "PAGE_CATEGORY_KEY", "", "TYPE_KEY", "IS_IN_PARK_KEY", "SWID_KEY", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String IS_IN_PARK_KEY = "isInPark";
        public static final String PAGE_CATEGORY_KEY = "pageCategory";
        public static final String SWID_KEY = "swid";
        public static final String TYPE_KEY = "type";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RemoteStructureResponse fetchRemoteStructure$default(RemoteTangramApiClient remoteTangramApiClient, Map map, int i, Object obj) throws IOException {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRemoteStructure");
            }
            if ((i & 1) != 0) {
                map = null;
            }
            return remoteTangramApiClient.fetchRemoteStructure(map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object fetchRemoteStructureSync$default(RemoteTangramApiClient remoteTangramApiClient, Map map, CoroutineDispatcher coroutineDispatcher, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchRemoteStructureSync");
            }
            if ((i & 1) != 0) {
                map = null;
            }
            if ((i & 2) != 0) {
                coroutineDispatcher = Dispatchers.getIO();
            }
            return remoteTangramApiClient.fetchRemoteStructureSync(map, coroutineDispatcher, continuation);
        }
    }

    @Cacheable
    RemoteStructureResponse fetchRemoteStructure(Map<String, String> queryParams) throws IOException;

    Object fetchRemoteStructureSync(Map<String, String> map, CoroutineDispatcher coroutineDispatcher, Continuation continuation);
}
