package com.disney.wdpro.eservices_ui.commons.data.repository;

import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.friendsservices.model.ConnectedFriend;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/repository/FriendsRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/commons/data/repository/FriendsRepository;", "friendApi", "Lcom/disney/wdpro/friendsservices/business/FriendApiClient;", "executor", "Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;", "<init>", "(Lcom/disney/wdpro/friendsservices/business/FriendApiClient;Lcom/disney/wdpro/eservices_ui/commons/utils/Executor;)V", "retrieveManagedUsers", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "", "", "userSwid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FriendsRepositoryImpl implements FriendsRepository {

    @NotNull
    private final Executor executor;

    @NotNull
    private final FriendApiClient friendApi;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.data.repository.FriendsRepositoryImpl$retrieveManagedUsers$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.data.repository.FriendsRepositoryImpl$retrieveManagedUsers$2", f = "FriendsRepositoryImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nFriendsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/commons/data/repository/FriendsRepositoryImpl$retrieveManagedUsers$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n774#2:26\n865#2,2:27\n1563#2:29\n1634#2,3:30\n*S KotlinDebug\n*F\n+ 1 FriendsRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/commons/data/repository/FriendsRepositoryImpl$retrieveManagedUsers$2\n*L\n17#1:26\n17#1:27,2\n19#1:29\n19#1:30,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends List<? extends String>>>, Object> {
        final /* synthetic */ String $userSwid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userSwid = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FriendsRepositoryImpl.this.new AnonymousClass2(this.$userSwid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List friendsWithPlans = FriendsRepositoryImpl.this.friendApi.retrieveFriendsByPlans().getFriendsWithPlans();
                String str = this.$userSwid;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : friendsWithPlans) {
                    if (Intrinsics.areEqual(((ConnectedFriend) obj2).getManagedBySwid(), str)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((ConnectedFriend) it.next()).getXid());
                }
                return new Result.Success(arrayList2);
            } catch (Exception e) {
                return new Result.Failure(e);
            }
        }

        public final Object invoke(Continuation<? super Result<? extends List<String>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public FriendsRepositoryImpl(@NotNull FriendApiClient friendApiClient, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(friendApiClient, "friendApi");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.friendApi = friendApiClient;
        this.executor = executor;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.data.repository.FriendsRepository
    @Nullable
    public Object retrieveManagedUsers(@NotNull String str, @NotNull Continuation<? super Result<? extends List<String>>> continuation) {
        return this.executor.launchInNetWorkThread(new AnonymousClass2(str, null), continuation);
    }
}
