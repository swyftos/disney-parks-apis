package com.disney.wdpro.park.helpers;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Affiliations;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0015\"\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/park/helpers/p;", "", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "<init>", "(Lcom/disney/wdpro/park/braze/c;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "", "", "b", "()Ljava/util/List;", "Lcom/disney/wdpro/park/helpers/p$a;", "segmentGroup", "e", "(Lcom/disney/wdpro/park/helpers/p$a;)Ljava/util/List;", "Ljava/util/concurrent/CompletableFuture;", "c", "()Ljava/util/concurrent/CompletableFuture;", "", "segmentGroups", "d", "([Lcom/disney/wdpro/park/helpers/p$a;)Ljava/util/List;", "Lcom/disney/wdpro/park/braze/c;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegmentationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentationHelper.kt\ncom/disney/wdpro/park/helpers/SegmentationHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1563#2:71\n1634#2,3:72\n*S KotlinDebug\n*F\n+ 1 SegmentationHelper.kt\ncom/disney/wdpro/park/helpers/SegmentationHelper\n*L\n25#1:71\n25#1:72,3\n*E\n"})
public final class p {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final com.disney.wdpro.park.braze.c brazeHelper;

    @NotNull
    private final ProfileManager profileManager;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/helpers/p$a;", "", "<init>", "(Ljava/lang/String;I)V", "BRAZE_DASHBOARD", "BRAZE_HUB", "PROFILE_AFFILIATIONS", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        BRAZE_DASHBOARD,
        BRAZE_HUB,
        PROFILE_AFFILIATIONS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.BRAZE_DASHBOARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.BRAZE_HUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.PROFILE_AFFILIATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.helpers.SegmentationHelper$profileAsyncAffiliations$1", f = "SegmentationHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableFuture<List<String>> $future;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CompletableFuture<List<String>> completableFuture, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$future = completableFuture;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return p.this.new c(this.$future, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                this.$future.complete(p.this.b());
            } catch (Exception e) {
                this.$future.completeExceptionally(e);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public p(@NotNull com.disney.wdpro.park.braze.c cVar, @NotNull AuthenticationManager authenticationManager, @NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        this.brazeHelper = cVar;
        this.authenticationManager = authenticationManager;
        this.profileManager = profileManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> b() {
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            return CollectionsKt.emptyList();
        }
        EnumSet affiliations = this.profileManager.getAffiliations(userSwid);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(affiliations, 10));
        Iterator it = affiliations.iterator();
        while (it.hasNext()) {
            arrayList.add(((Affiliations.Affiliation.AffiliationType) it.next()).getValue());
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<String> e(a segmentGroup) throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[segmentGroup.ordinal()];
        if (i == 1) {
            return this.brazeHelper.c();
        }
        if (i == 2) {
            return this.brazeHelper.f();
        }
        if (i == 3) {
            return b();
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public CompletableFuture<List<String>> c() {
        CompletableFuture<List<String>> completableFuture = new CompletableFuture<>();
        kotlinx.coroutines.i.d(x1.a, g1.b(), (r0) null, new c(completableFuture, null), 2, (Object) null);
        return completableFuture;
    }

    @NotNull
    public final List<String> d(@NotNull a... segmentGroups) {
        Intrinsics.checkNotNullParameter(segmentGroups, "segmentGroups");
        ArrayList arrayList = new ArrayList();
        for (a aVar : segmentGroups) {
            arrayList.addAll(e(aVar));
        }
        return arrayList;
    }
}
