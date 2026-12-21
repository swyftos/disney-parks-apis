package com.go.disney.disneycruise.unity.api.onboard.avatar.remote;

import com.disney.ix.disneyme.core.models.dna.Dna;
import com.disney.ix.disneyme.core.models.item.Item;
import com.disney.ix.disneyme.core.models.outfits.Outfit;
import com.disney.ix.disneyme.core.models.outfits.Outfits;
import com.disney.ix.disneyme.http.DisneyMeClientManager;
import com.disney.ix.sdk.api.avatar.model.definitions.Equipment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.disneyunchartedadventure.data.PlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.OnboardPlayRemoteConfigManager;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper;
import com.go.disney.disneycruise.unity.api.onboard.avatar.ext.ApiMapperKt;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AvatarApiClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 :2\u00020\u0001:\u0001:B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\nH\u0086@¢\u0006\u0004\b\u0016\u0010\rJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00140\nH\u0086@¢\u0006\u0004\b\u001e\u0010\rJ&\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b#\u0010$J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010 \u001a\u00020\u0018H\u0086@¢\u0006\u0004\b&\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00104\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;", "", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "configBaseProxy", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;", "onboardRemoteConfigManager", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;)V", "Lkotlin/Result;", "Lcom/disney/ix/disneyme/core/models/dna/Dna;", "getAvatarDNA-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvatarDNA", "dna", "", "updateAvatarDna-gIAlu-s", "(Lcom/disney/ix/disneyme/core/models/dna/Dna;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAvatarDna", "", "Lcom/disney/ix/disneyme/core/models/item/Item;", "getAvatarInventory-IoAF18A", "getAvatarInventory", "", AnalyticsConstants.EVENT_ID, "markItemAsSeen-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markItemAsSeen", "Lcom/disney/ix/disneyme/core/models/outfits/Outfit;", "getOutfits-IoAF18A", "getOutfits", "outfitId", "Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;", "equipment", "addOutfit-0E7RQCE", "(Ljava/lang/String;Lcom/disney/ix/sdk/api/avatar/model/definitions/Equipment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addOutfit", "removeOutfit-gIAlu-s", "removeOutfit", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/go/disney/disneycruise/onboard/config/ConfigBaseProxy;", "Lcom/go/disney/disneycruise/disneyunchartedadventure/data/PlayRemoteConfigManager;", "Lcom/disney/ix/disneyme/http/DisneyMeClientManager;", "disneyMeManager", "Lcom/disney/ix/disneyme/http/DisneyMeClientManager;", "manifest", "Ljava/util/List;", "getManifest$onboard_release", "()Ljava/util/List;", "setManifest$onboard_release", "(Ljava/util/List;)V", "firstName", "Ljava/lang/String;", "getFirstName$onboard_release", "()Ljava/lang/String;", "setFirstName$onboard_release", "(Ljava/lang/String;)V", "Companion", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAvatarApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarApiClient.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"})
public final class AvatarApiClient {
    private final ConfigBaseProxy configBaseProxy;
    private DisneyMeClientManager disneyMeManager;
    private String firstName;
    private final GuestData guestData;
    private List<Item> manifest;
    private final PlayRemoteConfigManager onboardRemoteConfigManager;

    @Inject
    public AvatarApiClient(GuestData guestData, ConfigBaseProxy configBaseProxy, @Named(OnboardPlayRemoteConfigManager.NAME) PlayRemoteConfigManager playRemoteConfigManager) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(configBaseProxy, "configBaseProxy");
        Intrinsics.checkNotNullParameter(playRemoteConfigManager, "onboardRemoteConfigManager");
        this.guestData = guestData;
        this.configBaseProxy = configBaseProxy;
        this.onboardRemoteConfigManager = playRemoteConfigManager;
        this.manifest = CollectionsKt.emptyList();
        String strAddSlashUrlIfNeeded = StringUtils.addSlashUrlIfNeeded(configBaseProxy.getPlayAssemblyServiceBaseUrl());
        String castawayId = guestData.getCastawayId();
        this.firstName = guestData.getFirstName();
        BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass1(strAddSlashUrlIfNeeded, castawayId, null), 1, (Object) null);
    }

    public final List<Item> getManifest$onboard_release() {
        return this.manifest;
    }

    /* JADX INFO: renamed from: getFirstName$onboard_release, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient$1, reason: invalid class name */
    /* JADX INFO: compiled from: AvatarApiClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient$1", f = "AvatarApiClient.kt", i = {}, l = {53, 60, 66, 72, 78, 84, VirtualQueueJobServiceHelper.DEFAULT_DELAY, 96}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAvatarApiClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AvatarApiClient.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n295#2,2:149\n295#2,2:151\n*S KotlinDebug\n*F\n+ 1 AvatarApiClient.kt\ncom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient$1\n*L\n54#1:149,2\n56#1:151,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $baseUrl;
        final /* synthetic */ String $castawayId;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$baseUrl = str;
            this.$castawayId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AvatarApiClient.this.new AnonymousClass1(this.$baseUrl, this.$castawayId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x01d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x01c0 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:7:0x003c, B:89:0x038d, B:13:0x007c, B:85:0x034c, B:16:0x00b5, B:81:0x0310, B:19:0x00e6, B:77:0x02d5, B:22:0x0116, B:73:0x0299, B:25:0x013c, B:69:0x0263, B:28:0x0160, B:65:0x022f, B:31:0x0178, B:37:0x01b4, B:38:0x01ba, B:40:0x01c0, B:44:0x01d5, B:46:0x01d9, B:48:0x01df, B:49:0x01e5, B:51:0x01eb, B:55:0x0200, B:57:0x0204, B:61:0x020d, B:34:0x018e), top: B:98:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:46:0x01d9 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:7:0x003c, B:89:0x038d, B:13:0x007c, B:85:0x034c, B:16:0x00b5, B:81:0x0310, B:19:0x00e6, B:77:0x02d5, B:22:0x0116, B:73:0x0299, B:25:0x013c, B:69:0x0263, B:28:0x0160, B:65:0x022f, B:31:0x0178, B:37:0x01b4, B:38:0x01ba, B:40:0x01c0, B:44:0x01d5, B:46:0x01d9, B:48:0x01df, B:49:0x01e5, B:51:0x01eb, B:55:0x0200, B:57:0x0204, B:61:0x020d, B:34:0x018e), top: B:98:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:60:0x020b  */
        /* JADX WARN: Code duplicated, block: B:63:0x0229  */
        /* JADX WARN: Code duplicated, block: B:64:0x022b  */
        /* JADX WARN: Code duplicated, block: B:67:0x025c  */
        /* JADX WARN: Code duplicated, block: B:68:0x025e  */
        /* JADX WARN: Code duplicated, block: B:71:0x0294  */
        /* JADX WARN: Code duplicated, block: B:72:0x0296  */
        /* JADX WARN: Code duplicated, block: B:75:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:76:0x02cc  */
        /* JADX WARN: Code duplicated, block: B:79:0x0308  */
        /* JADX WARN: Code duplicated, block: B:80:0x030a  */
        /* JADX WARN: Code duplicated, block: B:83:0x0345  */
        /* JADX WARN: Code duplicated, block: B:84:0x0346  */
        /* JADX WARN: Code duplicated, block: B:88:0x0383  */
        /* JADX WARN: Code duplicated, block: B:94:0x03b6  */
        /* JADX WARN: Code duplicated, block: B:96:0x03c5  */
        /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v11 java.lang.Object, still in use, count: 2, list:
              (r10v11 java.lang.Object) from 0x0200: PHI (r10 I:??) = (r10v8 java.lang.Object), (r10v11 java.lang.Object) binds: [B:54:0x01ff, B:53:0x01fe] A[DONT_GENERATE, DONT_INLINE]
              (r10v11 java.lang.Object) from 0x01f0: CHECK_CAST (com.disney.ix.asset.domain.model.AssetFile) (r10v11 java.lang.Object)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
            	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
            	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
            	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 990
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: getAvatarDNA-IoAF18A, reason: not valid java name */
    public final Object m1686getAvatarDNAIoAF18A(Continuation<? super Result<Dna>> continuation) {
        AvatarApiClient$getAvatarDNA$1 avatarApiClient$getAvatarDNA$1;
        if (continuation instanceof AvatarApiClient$getAvatarDNA$1) {
            avatarApiClient$getAvatarDNA$1 = (AvatarApiClient$getAvatarDNA$1) continuation;
            int i = avatarApiClient$getAvatarDNA$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                avatarApiClient$getAvatarDNA$1.label = i - Integer.MIN_VALUE;
            } else {
                avatarApiClient$getAvatarDNA$1 = new AvatarApiClient$getAvatarDNA$1(this, continuation);
            }
        } else {
            avatarApiClient$getAvatarDNA$1 = new AvatarApiClient$getAvatarDNA$1(this, continuation);
        }
        Object avatarDNA = avatarApiClient$getAvatarDNA$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = avatarApiClient$getAvatarDNA$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(avatarDNA);
            DisneyMeClientManager disneyMeClientManager = this.disneyMeManager;
            if (disneyMeClientManager == null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
            }
            Result.Companion companion2 = Result.Companion;
            avatarApiClient$getAvatarDNA$1.label = 1;
            avatarDNA = disneyMeClientManager.getAvatarDNA(avatarApiClient$getAvatarDNA$1);
            if (avatarDNA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(avatarDNA);
        }
        return Result.constructor-impl(avatarDNA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: updateAvatarDna-gIAlu-s, reason: not valid java name */
    public final Object m1691updateAvatarDnagIAlus(Dna dna, Continuation<? super Result<Unit>> continuation) {
        AvatarApiClient$updateAvatarDna$1 avatarApiClient$updateAvatarDna$1;
        if (continuation instanceof AvatarApiClient$updateAvatarDna$1) {
            avatarApiClient$updateAvatarDna$1 = (AvatarApiClient$updateAvatarDna$1) continuation;
            int i = avatarApiClient$updateAvatarDna$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                avatarApiClient$updateAvatarDna$1.label = i - Integer.MIN_VALUE;
            } else {
                avatarApiClient$updateAvatarDna$1 = new AvatarApiClient$updateAvatarDna$1(this, continuation);
            }
        } else {
            avatarApiClient$updateAvatarDna$1 = new AvatarApiClient$updateAvatarDna$1(this, continuation);
        }
        Object obj = avatarApiClient$updateAvatarDna$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = avatarApiClient$updateAvatarDna$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DisneyMeClientManager disneyMeClientManager = this.disneyMeManager;
            if (disneyMeClientManager == null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
            }
            Result.Companion companion2 = Result.Companion;
            avatarApiClient$updateAvatarDna$1.label = 1;
            if (disneyMeClientManager.updateAvatarDNA(dna, avatarApiClient$updateAvatarDna$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Result.constructor-impl(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: getAvatarInventory-IoAF18A, reason: not valid java name */
    public final Object m1687getAvatarInventoryIoAF18A(Continuation<? super Result<? extends List<Item>>> continuation) {
        AvatarApiClient$getAvatarInventory$1 avatarApiClient$getAvatarInventory$1;
        if (continuation instanceof AvatarApiClient$getAvatarInventory$1) {
            avatarApiClient$getAvatarInventory$1 = (AvatarApiClient$getAvatarInventory$1) continuation;
            int i = avatarApiClient$getAvatarInventory$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                avatarApiClient$getAvatarInventory$1.label = i - Integer.MIN_VALUE;
            } else {
                avatarApiClient$getAvatarInventory$1 = new AvatarApiClient$getAvatarInventory$1(this, continuation);
            }
        } else {
            avatarApiClient$getAvatarInventory$1 = new AvatarApiClient$getAvatarInventory$1(this, continuation);
        }
        Object avatarInventory = avatarApiClient$getAvatarInventory$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = avatarApiClient$getAvatarInventory$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(avatarInventory);
            DisneyMeClientManager disneyMeClientManager = this.disneyMeManager;
            if (disneyMeClientManager != null) {
                avatarApiClient$getAvatarInventory$1.L$0 = this;
                avatarApiClient$getAvatarInventory$1.label = 1;
                avatarInventory = disneyMeClientManager.getAvatarInventory(avatarApiClient$getAvatarInventory$1);
                if (avatarInventory == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (AvatarApiClient) avatarApiClient$getAvatarInventory$1.L$0;
        ResultKt.throwOnFailure(avatarInventory);
        List<Item> list = (List) avatarInventory;
        if (list != null) {
            this.manifest = list;
            return Result.constructor-impl(list);
        }
        Result.Companion companion2 = Result.Companion;
        return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: markItemAsSeen-gIAlu-s, reason: not valid java name */
    public final Object m1689markItemAsSeengIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        AvatarApiClient$markItemAsSeen$1 avatarApiClient$markItemAsSeen$1;
        if (continuation instanceof AvatarApiClient$markItemAsSeen$1) {
            avatarApiClient$markItemAsSeen$1 = (AvatarApiClient$markItemAsSeen$1) continuation;
            int i = avatarApiClient$markItemAsSeen$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                avatarApiClient$markItemAsSeen$1.label = i - Integer.MIN_VALUE;
            } else {
                avatarApiClient$markItemAsSeen$1 = new AvatarApiClient$markItemAsSeen$1(this, continuation);
            }
        } else {
            avatarApiClient$markItemAsSeen$1 = new AvatarApiClient$markItemAsSeen$1(this, continuation);
        }
        Object obj = avatarApiClient$markItemAsSeen$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = avatarApiClient$markItemAsSeen$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DisneyMeClientManager disneyMeClientManager = this.disneyMeManager;
            if (disneyMeClientManager == null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
            }
            Result.Companion companion2 = Result.Companion;
            avatarApiClient$markItemAsSeen$1.label = 1;
            if (disneyMeClientManager.markItemAsSeen(str, avatarApiClient$markItemAsSeen$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Result.constructor-impl(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: getOutfits-IoAF18A, reason: not valid java name */
    public final Object m1688getOutfitsIoAF18A(Continuation<? super Result<? extends List<Outfit>>> continuation) {
        AvatarApiClient$getOutfits$1 avatarApiClient$getOutfits$1;
        List listEmptyList;
        if (continuation instanceof AvatarApiClient$getOutfits$1) {
            avatarApiClient$getOutfits$1 = (AvatarApiClient$getOutfits$1) continuation;
            int i = avatarApiClient$getOutfits$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                avatarApiClient$getOutfits$1.label = i - Integer.MIN_VALUE;
            } else {
                avatarApiClient$getOutfits$1 = new AvatarApiClient$getOutfits$1(this, continuation);
            }
        } else {
            avatarApiClient$getOutfits$1 = new AvatarApiClient$getOutfits$1(this, continuation);
        }
        Object outfits = avatarApiClient$getOutfits$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = avatarApiClient$getOutfits$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(outfits);
            DisneyMeClientManager disneyMeClientManager = this.disneyMeManager;
            if (disneyMeClientManager == null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
            }
            avatarApiClient$getOutfits$1.label = 1;
            outfits = disneyMeClientManager.getOutfits(avatarApiClient$getOutfits$1);
            if (outfits == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(outfits);
        }
        Outfits outfits2 = (Outfits) outfits;
        Result.Companion companion2 = Result.Companion;
        if (outfits2 == null || (listEmptyList = outfits2.getOutfits()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return Result.constructor-impl(listEmptyList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: addOutfit-0E7RQCE, reason: not valid java name */
    public final Object m1685addOutfit0E7RQCE(String str, Equipment equipment, Continuation<? super Result<Unit>> continuation) {
        AvatarApiClient$addOutfit$1 avatarApiClient$addOutfit$1;
        if (continuation instanceof AvatarApiClient$addOutfit$1) {
            avatarApiClient$addOutfit$1 = (AvatarApiClient$addOutfit$1) continuation;
            int i = avatarApiClient$addOutfit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                avatarApiClient$addOutfit$1.label = i - Integer.MIN_VALUE;
            } else {
                avatarApiClient$addOutfit$1 = new AvatarApiClient$addOutfit$1(this, continuation);
            }
        } else {
            avatarApiClient$addOutfit$1 = new AvatarApiClient$addOutfit$1(this, continuation);
        }
        Object obj = avatarApiClient$addOutfit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = avatarApiClient$addOutfit$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DisneyMeClientManager disneyMeClientManager = this.disneyMeManager;
            if (disneyMeClientManager == null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
            }
            Result.Companion companion2 = Result.Companion;
            com.disney.ix.disneyme.core.models.dna.Equipment api = ApiMapperKt.toApi(equipment);
            avatarApiClient$addOutfit$1.label = 1;
            if (disneyMeClientManager.addOutfit(str, api, avatarApiClient$addOutfit$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Result.constructor-impl(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: removeOutfit-gIAlu-s, reason: not valid java name */
    public final Object m1690removeOutfitgIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        AvatarApiClient$removeOutfit$1 avatarApiClient$removeOutfit$1;
        if (continuation instanceof AvatarApiClient$removeOutfit$1) {
            avatarApiClient$removeOutfit$1 = (AvatarApiClient$removeOutfit$1) continuation;
            int i = avatarApiClient$removeOutfit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                avatarApiClient$removeOutfit$1.label = i - Integer.MIN_VALUE;
            } else {
                avatarApiClient$removeOutfit$1 = new AvatarApiClient$removeOutfit$1(this, continuation);
            }
        } else {
            avatarApiClient$removeOutfit$1 = new AvatarApiClient$removeOutfit$1(this, continuation);
        }
        Object obj = avatarApiClient$removeOutfit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = avatarApiClient$removeOutfit$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            DisneyMeClientManager disneyMeClientManager = this.disneyMeManager;
            if (disneyMeClientManager == null) {
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(new Throwable("DisneyMeManager is not initialized")));
            }
            Result.Companion companion2 = Result.Companion;
            avatarApiClient$removeOutfit$1.label = 1;
            if (disneyMeClientManager.removeOutfit(str, avatarApiClient$removeOutfit$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Result.constructor-impl(Unit.INSTANCE);
    }
}
