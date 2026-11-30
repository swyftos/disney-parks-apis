package rh0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.core.internal.InternalCoreClient;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p0;
import ln0.i;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\f\u0012\b\u0012\u00060\u000fj\u0002`\u00100\u000eH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u000eH¦@¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\rR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lrh0/e;", "", "Ljava/util/UUID;", "conversationId", "Lrh0/d;", "d", "(Ljava/util/UUID;)Lrh0/d;", "Lkotlinx/coroutines/p0;", "scope", "", "e", "(Lkotlinx/coroutines/p0;)V", "stop", "()V", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/salesforce/android/smi/core/data/domain/businessHours/BusinessHoursInfo;", "b", "destroy", "Lln0/i;", "Lqh0/c;", "c", "()Lln0/i;", "networkConnectivityStatusFlow", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.b;

    /* JADX INFO: renamed from: rh0.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lrh0/e$a;", "", "<init>", "()V", "Lrh0/f;", "c", "Lrh0/f;", "a", "()Lrh0/f;", "Factory", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion b = new Companion();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final f Factory = com.salesforce.android.smi.core.internal.b.g;
        private final /* synthetic */ InternalCoreClient.Companion a = InternalCoreClient.INSTANCE;

        private Companion() {
        }

        public final f a() {
            return Factory;
        }
    }

    Object a(Continuation<? super Result<RemoteConfiguration>> continuation);

    Object b(Continuation<? super Result<BusinessHoursInfo>> continuation);

    i<kn0.c> c();

    d d(UUID conversationId);

    void destroy();

    void e(p0 scope);

    void stop();
}
