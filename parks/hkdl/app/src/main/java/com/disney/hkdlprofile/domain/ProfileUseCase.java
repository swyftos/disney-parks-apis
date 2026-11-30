package com.disney.hkdlprofile.domain;

import android.content.Context;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlprofile.data.datasource.RemoteCollectableDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteDashboardDataSource;
import com.disney.hkdlprofile.data.datasource.RemoteLoginDataSource;
import com.disney.hkdlprofile.data.model.MagicAccessCard;
import com.disney.hkdlprofile.data.model.MagicAccessesResponse;
import com.disney.hkdlprofile.data.model.MeResponse;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import com.disney.hkdlprofile.data.repository.MagicAccessesRepository;
import com.disney.hkdlprofile.data.repository.MeRepository;
import com.disney.hkdlprofile.login.apimodels.LoginAssertionRequest;
import com.disney.hkdlprofile.login.apimodels.LoginRequest;
import com.disney.hkdlprofile.model.Collectable;
import com.disney.hkdlprofile.model.HKDLAvatar;
import com.disney.hkdlprofile.model.HKDLProfileEnvironmentKt;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.hkdlprofile.profile.apimodels.Card;
import com.disney.hkdlprofile.profile.apimodels.GetCollectablesResponse;
import com.disney.hkdlprofile.profile.apimodels.Membership;
import com.disney.hkdlprofile.profile.apimodels.ProfileDashboardResponse;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginAssertionResponse;
import com.disney.hkdlprofile.profile.apimodels.ProfileLoginResponse;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.utils.JwtUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u0010\u001eJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0015H\u0086@¢\u0006\u0002\u0010\u001eJ\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0087@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/hkdlprofile/domain/ProfileUseCase;", "", "applicationContext", "Landroid/content/Context;", "meRepository", "Lcom/disney/hkdlprofile/data/repository/MeRepository;", "magicAccessesRepository", "Lcom/disney/hkdlprofile/data/repository/MagicAccessesRepository;", "loginTokenRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "remoteLoginDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource;", "remoteDashboardDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteDashboardDataSource;", "remoteCollectableDataSource", "Lcom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource;", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlprofile/data/repository/MeRepository;Lcom/disney/hkdlprofile/data/repository/MagicAccessesRepository;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Lcom/disney/hkdlprofile/data/datasource/RemoteLoginDataSource;Lcom/disney/hkdlprofile/data/datasource/RemoteDashboardDataSource;Lcom/disney/hkdlprofile/data/datasource/RemoteCollectableDataSource;)V", "login", "Lcom/disney/hkdlprofile/profile/apimodels/ProfileLoginResponse;", "loginToken", "", "userName", "password", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginAssertion", "Lcom/disney/hkdlprofile/profile/apimodels/ProfileLoginAssertionResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHKDLUserProfile", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dashboard", "Lcom/disney/hkdlprofile/profile/apimodels/ProfileDashboardResponse;", "getProfileA2sAccessToken", "collectable", "", "Lcom/disney/hkdlprofile/model/Collectable;", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileUseCase.kt\ncom/disney/hkdlprofile/domain/ProfileUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n1617#2,9:186\n1869#2:195\n1870#2:197\n1626#2:198\n295#2,2:199\n774#2:201\n865#2,2:202\n1374#2:204\n1460#2,5:205\n295#2,2:210\n1563#2:212\n1634#2,3:213\n1563#2:216\n1634#2,3:217\n1#3:196\n*S KotlinDebug\n*F\n+ 1 ProfileUseCase.kt\ncom/disney/hkdlprofile/domain/ProfileUseCase\n*L\n98#1:186,9\n98#1:195\n98#1:197\n98#1:198\n113#1:199,2\n150#1:201\n150#1:202,2\n151#1:204\n151#1:205,5\n152#1:210,2\n160#1:212\n160#1:213,3\n181#1:216\n181#1:217,3\n98#1:196\n*E\n"})
public final class ProfileUseCase {
    public static final String AVATAR_IMAGE_URL = "%s/static/resources/images/avatars/%s.%s.png";
    public static final String CHARACTER_BANNER_MOBILE = "characterBannerMobile";
    public static final String CHARACTER_CIRCLE = "characterCircle";
    public static final String CHARACTER_SMALL = "characterSmall";
    public static final String JWT_PAYLOAD_KEY_IDP = "idp";
    public static final String JWT_PAYLOAD_KEY_P = "__p";
    public static final String JWT_PAYLOAD_KEY_SWID = "swid";
    public static final String STATUS_VALUE_ACTIVE = "ACTIVE";
    private final Context applicationContext;
    private final LoginTokenRepository loginTokenRepository;
    private final MagicAccessesRepository magicAccessesRepository;
    private final MeRepository meRepository;
    private final RemoteCollectableDataSource remoteCollectableDataSource;
    private final RemoteDashboardDataSource remoteDashboardDataSource;
    private final RemoteLoginDataSource remoteLoginDataSource;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.domain.ProfileUseCase$collectable$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.domain.ProfileUseCase", f = "ProfileUseCase.kt", i = {1}, l = {177, 181}, m = "collectable", n = {"token"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileUseCase.this.collectable(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.domain.ProfileUseCase$dashboard$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.domain.ProfileUseCase", f = "ProfileUseCase.kt", i = {1}, l = {124, 127}, m = "dashboard", n = {"profileA2sAccessToken"}, s = {"L$0"}, v = 1)
    static final class C01631 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01631(Continuation<? super C01631> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileUseCase.this.dashboard(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.domain.ProfileUseCase$getHKDLUserProfile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.hkdlprofile.domain.ProfileUseCase", f = "ProfileUseCase.kt", i = {1, 2, 2}, l = {68, 70, 71}, m = "getHKDLUserProfile", n = {"profileA2sAccessToken", "profileA2sAccessToken", "me"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class C01641 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01641(Continuation<? super C01641> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProfileUseCase.this.getHKDLUserProfile(this);
        }
    }

    @Inject
    public ProfileUseCase(Context context, MeRepository meRepository, MagicAccessesRepository magicAccessesRepository, LoginTokenRepository loginTokenRepository, RemoteLoginDataSource remoteLoginDataSource, RemoteDashboardDataSource remoteDashboardDataSource, RemoteCollectableDataSource remoteCollectableDataSource) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(meRepository, "meRepository");
        Intrinsics.checkNotNullParameter(magicAccessesRepository, "magicAccessesRepository");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(remoteLoginDataSource, "remoteLoginDataSource");
        Intrinsics.checkNotNullParameter(remoteDashboardDataSource, "remoteDashboardDataSource");
        Intrinsics.checkNotNullParameter(remoteCollectableDataSource, "remoteCollectableDataSource");
        this.applicationContext = context;
        this.meRepository = meRepository;
        this.magicAccessesRepository = magicAccessesRepository;
        this.loginTokenRepository = loginTokenRepository;
        this.remoteLoginDataSource = remoteLoginDataSource;
        this.remoteDashboardDataSource = remoteDashboardDataSource;
        this.remoteCollectableDataSource = remoteCollectableDataSource;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r12 == r1) goto L23;
     */
    @Deprecated(message = "/uds/svc/collectables does not exist anymore")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collectable(Continuation<? super List<Collectable>> continuation) throws GenericError, NoWhenBranchMatchedException, A2SAccessTokenNotFoundError, CustomError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object profileA2SAccessToken = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            anonymousClass1.label = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, anonymousClass1);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileA2SAccessToken);
        }
        Iterable<GetCollectablesResponse> iterable = (Iterable) profileA2SAccessToken;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (GetCollectablesResponse getCollectablesResponse : iterable) {
            arrayList.add(new Collectable(getCollectablesResponse.getCollectableId(), getCollectablesResponse.getCreatedDatetime(), getCollectablesResponse.getUpdatedDatetime()));
        }
        return arrayList;
        String str = (String) profileA2SAccessToken;
        if (str == null) {
            throw new A2SAccessTokenNotFoundError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        RemoteCollectableDataSource remoteCollectableDataSource = this.remoteCollectableDataSource;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        anonymousClass1.label = 2;
        profileA2SAccessToken = remoteCollectableDataSource.collectable(str, anonymousClass1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.CustomError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.GenericError */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r1 == r3) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object dashboard(Continuation<? super ProfileDashboardResponse> continuation) throws GenericError, NoWhenBranchMatchedException, A2SAccessTokenNotFoundError, CustomError {
        C01631 c01631;
        String tier;
        if (continuation instanceof C01631) {
            c01631 = (C01631) continuation;
            int i = c01631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01631.label = i - Integer.MIN_VALUE;
            } else {
                c01631 = new C01631(continuation);
            }
        } else {
            c01631 = new C01631(continuation);
        }
        Object profileA2SAccessToken = c01631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01631.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            c01631.label = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, c01631);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileA2SAccessToken);
        }
        ProfileDashboardResponse profileDashboardResponse = (ProfileDashboardResponse) profileA2SAccessToken;
        String currentBasePath = HKDLProfileUtils.getCurrentBasePath(this.applicationContext);
        HKDLProfileUtils.storeHKDLAvatarObj(new HKDLAvatar(currentBasePath + profileDashboardResponse.getCharacterImageMappings().getCharacterCircle(), currentBasePath + profileDashboardResponse.getCharacterImageMappings().getCharacterBannerMobile(), currentBasePath + profileDashboardResponse.getCharacterImageMappings().getCharacterSmall()), this.applicationContext);
        Object obj = null;
        String swid = StringsKt.contains$default(profileDashboardResponse.getSwid(), "{", false, 2, (Object) null) ? profileDashboardResponse.getSwid() : "{" + profileDashboardResponse + ".swid}";
        List<Membership> memberships = profileDashboardResponse.getMemberships();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : memberships) {
            if (((Membership) obj2).isPrimary()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList2, CollectionsKt.take(((Membership) it.next()).getCards(), 1));
        }
        for (Object obj3 : arrayList2) {
            if (Intrinsics.areEqual(((Card) obj3).getStatus(), STATUS_VALUE_ACTIVE)) {
                obj = obj3;
                break;
            }
        }
        Card card = (Card) obj;
        String str = (card == null || (tier = card.getTier()) == null) ? "" : tier;
        String firstName = profileDashboardResponse.getFirstName();
        String lastName = profileDashboardResponse.getLastName();
        String myDisneyFansId = profileDashboardResponse.getMyDisneyFansId();
        List<Membership> memberships2 = profileDashboardResponse.getMemberships();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(memberships2, 10));
        Iterator<T> it2 = memberships2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(String.valueOf(((Membership) it2.next()).getNumber()));
        }
        String email = profileDashboardResponse.getEmail();
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(profileDashboardResponse.getCharacterValue(), new String[]{";"}, false, 0, 6, (Object) null));
        HKDLProfileUtils.storeHKDLUserProfileObj(new HKDLUserProfile(firstName, lastName, swid, myDisneyFansId, arrayList3, null, email, str, str2 == null ? "" : str2, 32, null), this.applicationContext);
        return profileA2SAccessToken;
        String str3 = (String) profileA2SAccessToken;
        if (str3 == null) {
            throw new A2SAccessTokenNotFoundError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        RemoteDashboardDataSource remoteDashboardDataSource = this.remoteDashboardDataSource;
        c01631.L$0 = SpillingKt.nullOutSpilledVariable(str3);
        c01631.label = 2;
        profileA2SAccessToken = remoteDashboardDataSource.dashboard(str3, c01631);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError */
    /* JADX WARN: Code duplicated, block: B:102:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:106:0x0200  */
    /* JADX WARN: Code duplicated, block: B:111:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:1: B:84:0x01b7->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:33:0x0102  */
    /* JADX WARN: Code duplicated, block: B:37:0x0110  */
    /* JADX WARN: Code duplicated, block: B:40:0x012c  */
    /* JADX WARN: Code duplicated, block: B:41:0x012e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0135  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    /* JADX WARN: Code duplicated, block: B:48:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:52:0x0147  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160  */
    /* JADX WARN: Code duplicated, block: B:58:0x0165  */
    /* JADX WARN: Code duplicated, block: B:64:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Code duplicated, block: B:76:0x019b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e4  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0110, please report this as an issue */
    public final Object getHKDLUserProfile(Continuation<? super Unit> continuation) throws JSONException, A2SAccessTokenNotFoundError {
        C01641 c01641;
        String str;
        MeResponse meResponse;
        Object magicAccesses;
        MeResponse meResponse2;
        String str2;
        String string;
        Object obj;
        String firstName;
        String str3;
        String lastName;
        String str4;
        String myDisneyFansId;
        String str5;
        List<MagicAccessCard> magicAccessCards;
        List listEmptyList;
        List<MagicAccessCard> magicAccessCards2;
        List listEmptyList2;
        String email;
        String str6;
        List<MagicAccessCard> magicAccessCards3;
        String str7;
        String avatar;
        String str8;
        MagicAccessCard magicAccessCard;
        String tier;
        MagicAccessCard magicAccessCard2;
        boolean zAreEqual;
        boolean z;
        String passAcct;
        String number;
        if (continuation instanceof C01641) {
            c01641 = (C01641) continuation;
            int i = c01641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01641.label = i - Integer.MIN_VALUE;
            } else {
                c01641 = new C01641(continuation);
            }
        } else {
            c01641 = new C01641(continuation);
        }
        Object profileA2SAccessToken = c01641.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01641.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            c01641.label = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, c01641);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
        } else {
            if (i2 == 2) {
                str = (String) c01641.L$0;
                ResultKt.throwOnFailure(profileA2SAccessToken);
                meResponse = (MeResponse) profileA2SAccessToken;
                MagicAccessesRepository magicAccessesRepository = this.magicAccessesRepository;
                c01641.L$0 = str;
                c01641.L$1 = meResponse;
                c01641.label = 3;
                magicAccesses = magicAccessesRepository.getMagicAccesses(str, c01641);
                if (magicAccesses != coroutine_suspended) {
                    meResponse2 = meResponse;
                    profileA2SAccessToken = magicAccesses;
                    str2 = str;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            meResponse2 = (MeResponse) c01641.L$1;
            str2 = (String) c01641.L$0;
            ResultKt.throwOnFailure(profileA2SAccessToken);
        }
        MagicAccessesResponse magicAccessesResponse = (MagicAccessesResponse) profileA2SAccessToken;
        String hKDLProfileWebViewBaseUrl = HKDLProfileEnvironmentKt.hkdlProfileEnvironment(this.applicationContext).getHKDLProfileWebViewBaseUrl();
        String str9 = String.format(AVATAR_IMAGE_URL, Arrays.copyOf(new Object[]{hKDLProfileWebViewBaseUrl, meResponse2.getAvatar(), CHARACTER_CIRCLE}, 3));
        Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
        String str10 = String.format(AVATAR_IMAGE_URL, Arrays.copyOf(new Object[]{hKDLProfileWebViewBaseUrl, meResponse2.getAvatar(), CHARACTER_BANNER_MOBILE}, 3));
        Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
        String str11 = String.format(AVATAR_IMAGE_URL, Arrays.copyOf(new Object[]{hKDLProfileWebViewBaseUrl, meResponse2.getAvatar(), CHARACTER_SMALL}, 3));
        Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
        HKDLAvatar hKDLAvatar = new HKDLAvatar(str9, str10, str11);
        JwtUtils jwtUtils = JwtUtils.INSTANCE;
        String string2 = jwtUtils.extractPayload(str2).getJSONObject(JWT_PAYLOAD_KEY_IDP).getString("__p");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        string = jwtUtils.extractPayload(string2).getString("swid");
        if (string == null) {
            string = "";
        }
        obj = null;
        if (!StringsKt.contains$default(string, "{", false, 2, (Object) null)) {
            string = "{" + string + "}";
        }
        String str12 = string;
        firstName = meResponse2.getFirstName();
        if (firstName == null) {
            str3 = "";
        } else {
            str3 = firstName;
        }
        lastName = meResponse2.getLastName();
        if (lastName == null) {
            str4 = "";
        } else {
            str4 = lastName;
        }
        myDisneyFansId = meResponse2.getMyDisneyFansId();
        if (myDisneyFansId == null) {
            str5 = "";
        } else {
            str5 = myDisneyFansId;
        }
        magicAccessCards = magicAccessesResponse.getMagicAccessCards();
        if (magicAccessCards != null) {
            listEmptyList = new ArrayList();
            for (MagicAccessCard magicAccessCard3 : magicAccessCards) {
                if (magicAccessCard3 != null) {
                    passAcct = magicAccessCard3.getPassAcct();
                } else {
                    passAcct = null;
                }
                if (passAcct == null && !StringsKt.isBlank(passAcct)) {
                    number = magicAccessCard3.getPassAcct();
                } else if (magicAccessCard3 != null) {
                    number = magicAccessCard3.getNumber();
                } else {
                    number = null;
                }
                if (number != null) {
                    listEmptyList.add(number);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        magicAccessCards2 = magicAccessesResponse.getMagicAccessCards();
        if (magicAccessCards2 != null || (listEmptyList2 = CollectionsKt.filterNotNull(magicAccessCards2)) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList2;
        email = meResponse2.getEmail();
        if (email == null) {
            str6 = "";
        } else {
            str6 = email;
        }
        magicAccessCards3 = magicAccessesResponse.getMagicAccessCards();
        if (magicAccessCards3 != null) {
            for (Object obj2 : magicAccessCards3) {
                magicAccessCard2 = (MagicAccessCard) obj2;
                if (magicAccessCard2 != null) {
                    zAreEqual = Intrinsics.areEqual(magicAccessCard2.isPrimary(), Boxing.boxBoolean(true));
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual || !Intrinsics.areEqual(magicAccessCard2.getStatus(), STATUS_VALUE_ACTIVE)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    obj = obj2;
                    break;
                }
            }
            magicAccessCard = (MagicAccessCard) obj;
            if (magicAccessCard != null || (tier = magicAccessCard.getTier()) == null) {
                str7 = "";
            } else {
                str7 = tier;
            }
        } else {
            str7 = "";
        }
        avatar = meResponse2.getAvatar();
        if (avatar == null) {
            str8 = "";
        } else {
            str8 = avatar;
        }
        HKDLUserProfile hKDLUserProfile = new HKDLUserProfile(str3, str4, str12, str5, list, list2, str6, str7, str8);
        HKDLProfileUtils.storeHKDLAvatarObj(hKDLAvatar, this.applicationContext);
        HKDLProfileUtils.storeHKDLUserProfileObj(hKDLUserProfile, this.applicationContext);
        return Unit.INSTANCE;
        String str13 = (String) profileA2SAccessToken;
        if (str13 == null) {
            throw new A2SAccessTokenNotFoundError((Throwable) null, (AkamaiUDSErrorResponse) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
        }
        MeRepository meRepository = this.meRepository;
        c01641.L$0 = str13;
        c01641.label = 2;
        Object me = meRepository.getMe(str13, c01641);
        if (me != coroutine_suspended) {
            str = str13;
            profileA2SAccessToken = me;
            meResponse = (MeResponse) profileA2SAccessToken;
            MagicAccessesRepository magicAccessesRepository2 = this.magicAccessesRepository;
            c01641.L$0 = str;
            c01641.L$1 = meResponse;
            c01641.label = 3;
            magicAccesses = magicAccessesRepository2.getMagicAccesses(str, c01641);
            if (magicAccesses != coroutine_suspended) {
                meResponse2 = meResponse;
                profileA2SAccessToken = magicAccesses;
                str2 = str;
                MagicAccessesResponse magicAccessesResponse2 = (MagicAccessesResponse) profileA2SAccessToken;
                String hKDLProfileWebViewBaseUrl2 = HKDLProfileEnvironmentKt.hkdlProfileEnvironment(this.applicationContext).getHKDLProfileWebViewBaseUrl();
                String str14 = String.format(AVATAR_IMAGE_URL, Arrays.copyOf(new Object[]{hKDLProfileWebViewBaseUrl2, meResponse2.getAvatar(), CHARACTER_CIRCLE}, 3));
                Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                String str15 = String.format(AVATAR_IMAGE_URL, Arrays.copyOf(new Object[]{hKDLProfileWebViewBaseUrl2, meResponse2.getAvatar(), CHARACTER_BANNER_MOBILE}, 3));
                Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                String str16 = String.format(AVATAR_IMAGE_URL, Arrays.copyOf(new Object[]{hKDLProfileWebViewBaseUrl2, meResponse2.getAvatar(), CHARACTER_SMALL}, 3));
                Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
                HKDLAvatar hKDLAvatar2 = new HKDLAvatar(str14, str15, str16);
                JwtUtils jwtUtils2 = JwtUtils.INSTANCE;
                String string3 = jwtUtils2.extractPayload(str2).getJSONObject(JWT_PAYLOAD_KEY_IDP).getString("__p");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                string = jwtUtils2.extractPayload(string3).getString("swid");
                if (string == null) {
                    string = "";
                }
                obj = null;
                if (!StringsKt.contains$default(string, "{", false, 2, (Object) null)) {
                    string = "{" + string + "}";
                }
                String str17 = string;
                firstName = meResponse2.getFirstName();
                if (firstName == null) {
                    str3 = "";
                } else {
                    str3 = firstName;
                }
                lastName = meResponse2.getLastName();
                if (lastName == null) {
                    str4 = "";
                } else {
                    str4 = lastName;
                }
                myDisneyFansId = meResponse2.getMyDisneyFansId();
                if (myDisneyFansId == null) {
                    str5 = "";
                } else {
                    str5 = myDisneyFansId;
                }
                magicAccessCards = magicAccessesResponse2.getMagicAccessCards();
                if (magicAccessCards != null) {
                    listEmptyList = new ArrayList();
                    while (r2.hasNext()) {
                        if (magicAccessCard3 != null) {
                            passAcct = magicAccessCard3.getPassAcct();
                        } else {
                            passAcct = null;
                        }
                        if (passAcct == null) {
                            if (magicAccessCard3 != null) {
                                number = magicAccessCard3.getNumber();
                            } else {
                                number = null;
                            }
                        } else if (magicAccessCard3 != null) {
                            number = magicAccessCard3.getNumber();
                        } else {
                            number = null;
                        }
                        if (number != null) {
                            listEmptyList.add(number);
                        }
                    }
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List list3 = listEmptyList;
                magicAccessCards2 = magicAccessesResponse2.getMagicAccessCards();
                if (magicAccessCards2 != null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                List list4 = listEmptyList2;
                email = meResponse2.getEmail();
                if (email == null) {
                    str6 = "";
                } else {
                    str6 = email;
                }
                magicAccessCards3 = magicAccessesResponse2.getMagicAccessCards();
                if (magicAccessCards3 != null) {
                    while (r1.hasNext()) {
                        magicAccessCard2 = (MagicAccessCard) obj2;
                        if (magicAccessCard2 != null) {
                            zAreEqual = Intrinsics.areEqual(magicAccessCard2.isPrimary(), Boxing.boxBoolean(true));
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (z) {
                            obj = obj2;
                            break;
                        }
                    }
                    magicAccessCard = (MagicAccessCard) obj;
                    if (magicAccessCard != null) {
                        str7 = "";
                    } else {
                        str7 = "";
                    }
                } else {
                    str7 = "";
                }
                avatar = meResponse2.getAvatar();
                if (avatar == null) {
                    str8 = "";
                } else {
                    str8 = avatar;
                }
                HKDLUserProfile hKDLUserProfile2 = new HKDLUserProfile(str3, str4, str17, str5, list3, list4, str6, str7, str8);
                HKDLProfileUtils.storeHKDLAvatarObj(hKDLAvatar2, this.applicationContext);
                HKDLProfileUtils.storeHKDLUserProfileObj(hKDLUserProfile2, this.applicationContext);
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }

    public final Object getProfileA2sAccessToken(Continuation<? super String> continuation) {
        return this.loginTokenRepository.getProfileA2SAccessToken(this.applicationContext, continuation);
    }

    public final Object login(String str, String str2, String str3, Continuation<? super ProfileLoginResponse> continuation) {
        return this.remoteLoginDataSource.login(new LoginRequest(str, str2, str3), continuation);
    }

    public final Object loginAssertion(String str, Continuation<? super ProfileLoginAssertionResponse> continuation) {
        return this.remoteLoginDataSource.loginAssertion(new LoginAssertionRequest(str), continuation);
    }
}
