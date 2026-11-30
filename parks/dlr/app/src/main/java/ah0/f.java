package ah0;

import android.content.Context;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.core.internal.InternalCoreClient;
import com.salesforce.android.smi.network.api.auth.UserVerificationProvider;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursInfo;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 *2\u00020\u0001:\u0001*J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006JF\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\r2\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH¦@¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\r2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\f\u0012\b\u0012\u00060\u001bj\u0002`\u001c0\rH¦@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\f\u0012\b\u0012\u00060\u001fj\u0002` 0\rH¦@¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010#\u001a\u00020&H&¢\u0006\u0004\b'\u0010(J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\u0006\u0010)\u001a\u00020\u000bH¦@¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0016H&¢\u0006\u0004\b,\u0010\u001aR\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lah0/f;", "", "Ljava/util/UUID;", "conversationId", "Lah0/d;", "h", "(Ljava/util/UUID;)Lah0/d;", "", "limit", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "olderThanConversation", "", "forceRefresh", "Lcom/salesforce/android/smi/common/api/Result;", "", "c", "(ILcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Ljava/util/UUID;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sortedByActivityDescending", "f", "(IZLcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/p0;", "scope", "", "j", "(Lkotlinx/coroutines/p0;)V", "stop", "()V", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursInfo;", "Lcom/salesforce/android/smi/core/data/domain/businessHours/BusinessHoursInfo;", "d", "Lah0/i;", "provider", "i", "(Lah0/i;)V", "Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;", "e", "(Lcom/salesforce/android/smi/network/api/auth/UserVerificationProvider;)V", "deregisterDevice", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "destroy", "Lzm0/i;", "Lzg0/c;", "g", "()Lzm0/i;", "networkConnectivityStatusFlow", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.b;

    /* JADX INFO: renamed from: ah0.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096A¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0096A¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001b"}, d2 = {"Lah0/f$a;", "Lah0/e;", "<init>", "()V", "Landroid/content/Context;", "context", "", "token", "Lcom/salesforce/android/smi/common/api/Result;", "d", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clearAuthorization", "", "b", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/logging/Level;", MyPlansAnalytics.ACTION_STACK_LEVEL, "Lah0/h;", "logCategory", "a", "(Ljava/util/logging/Level;Lah0/h;)V", "Lah0/g;", "c", "Lah0/g;", "()Lah0/g;", "Factory", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements e {
        static final /* synthetic */ Companion b = new Companion();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private static final g Factory = com.salesforce.android.smi.core.internal.b.g;
        private final /* synthetic */ InternalCoreClient.Companion a = InternalCoreClient.INSTANCE;

        private Companion() {
        }

        @Override // ah0.e
        public void a(@NotNull Level level, @NotNull h logCategory) {
            Intrinsics.checkNotNullParameter(level, MyPlansAnalytics.ACTION_STACK_LEVEL);
            Intrinsics.checkNotNullParameter(logCategory, "logCategory");
            this.a.a(level, logCategory);
        }

        @Nullable
        public Object b(@NotNull Context context, boolean z, @NotNull Continuation<? super Result<Unit>> continuation) {
            return this.a.b(context, z, continuation);
        }

        @NotNull
        public final g c() {
            return Factory;
        }

        @Nullable
        public Object d(@NotNull Context context, @NotNull String str, @NotNull Continuation<? super Result<String>> continuation) {
            return this.a.d(context, str, continuation);
        }
    }

    @Nullable
    Object a(boolean z, @NotNull Continuation<? super Result<Unit>> continuation);

    @Nullable
    Object b(@NotNull Continuation<? super Result<RemoteConfiguration>> continuation);

    @Nullable
    Object c(int i, @Nullable Conversation conversation, @Nullable UUID uuid, boolean z, @NotNull Continuation<? super Result<? extends List<? extends Conversation>>> continuation);

    @Nullable
    Object d(@NotNull Continuation<? super Result<BusinessHoursInfo>> continuation);

    void destroy();

    void e(@NotNull UserVerificationProvider provider);

    @Nullable
    Object f(int i, boolean z, @Nullable Conversation conversation, @NotNull Continuation<? super Result<? extends List<? extends Conversation>>> continuation);

    @NotNull
    zm0.i<ym0.c> g();

    @NotNull
    d h(@NotNull UUID conversationId);

    void i(@NotNull i provider);

    void j(@NotNull p0 scope);

    void stop();
}
