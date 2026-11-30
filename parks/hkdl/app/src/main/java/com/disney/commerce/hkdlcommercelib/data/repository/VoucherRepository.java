package com.disney.commerce.hkdlcommercelib.data.repository;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.commerce.hkdlcommercelib.data.datasource.RemoteVoucherDataSource;
import com.disney.commerce.hkdlcommercelib.domain.entity.EligibilityEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.responses.EligibilityResponse;
import com.disney.commerce.hkdlcommercelib.models.responses.VoucherResponse;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/data/repository/VoucherRepository;", C4Constants.LogDomain.DEFAULT, "remoteVoucherDataSource", "Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteVoucherDataSource;", "loginTokenRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "applicationContext", "Landroid/content/Context;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/data/datasource/RemoteVoucherDataSource;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Landroid/content/Context;)V", "getVoucherList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "voucherCodeList", C4Constants.LogDomain.DEFAULT, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVoucherRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoucherRepository.kt\ncom/disney/commerce/hkdlcommercelib/data/repository/VoucherRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1563#2:42\n1634#2,2:43\n1563#2:45\n1634#2,3:46\n1636#2:49\n*S KotlinDebug\n*F\n+ 1 VoucherRepository.kt\ncom/disney/commerce/hkdlcommercelib/data/repository/VoucherRepository\n*L\n28#1:42\n28#1:43,2\n31#1:45\n31#1:46,3\n28#1:49\n*E\n"})
public final class VoucherRepository {
    public static final int $stable = 8;
    private final Context applicationContext;
    private final LoginTokenRepository loginTokenRepository;
    private final RemoteVoucherDataSource remoteVoucherDataSource;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.data.repository.VoucherRepository$getVoucherList$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.data.repository.VoucherRepository", f = "VoucherRepository.kt", i = {0, 0, 1, 1, 1}, l = {20, 24}, m = "getVoucherList", n = {"voucherCodeList", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "voucherCodeList", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, C4Replicator.REPLICATOR_AUTH_TOKEN}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoucherRepository.this.getVoucherList(null, null, this);
        }
    }

    @Inject
    public VoucherRepository(RemoteVoucherDataSource remoteVoucherDataSource, LoginTokenRepository loginTokenRepository, Context context) {
        Intrinsics.checkNotNullParameter(remoteVoucherDataSource, "remoteVoucherDataSource");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        this.remoteVoucherDataSource = remoteVoucherDataSource;
        this.loginTokenRepository = loginTokenRepository;
        this.applicationContext = context;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
    
        if (r1 == r3) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getVoucherList(List<String> list, String str, Continuation<? super List<VoucherEntity>> continuation) throws NoWhenBranchMatchedException, CustomError {
        AnonymousClass1 anonymousClass1;
        List<String> list2;
        String str2;
        List listEmptyList;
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
            anonymousClass1.L$0 = list;
            anonymousClass1.L$1 = str;
            anonymousClass1.label = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, anonymousClass1);
            if (profileA2SAccessToken != coroutine_suspended) {
                list2 = list;
                str2 = str;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str2 = (String) anonymousClass1.L$1;
            list2 = (List) anonymousClass1.L$0;
            ResultKt.throwOnFailure(profileA2SAccessToken);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileA2SAccessToken);
        }
        Iterable<VoucherResponse> iterable = (Iterable) profileA2SAccessToken;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (VoucherResponse voucherResponse : iterable) {
            String voucherCode = voucherResponse.getVoucherCode();
            if (voucherCode == null) {
                voucherCode = C4Constants.LogDomain.DEFAULT;
            }
            List<EligibilityResponse> eligibilities = voucherResponse.getEligibilities();
            if (eligibilities != null) {
                List<EligibilityResponse> list3 = eligibilities;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (EligibilityResponse eligibilityResponse : list3) {
                    listEmptyList.add(new EligibilityEntity(eligibilityResponse.getEligibilityId(), eligibilityResponse.getExpiryDate(), eligibilityResponse.getEligibilityTypeId()));
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList.add(new VoucherEntity(voucherCode, listEmptyList));
        }
        return arrayList;
        String str3 = (String) profileA2SAccessToken;
        if (str3 == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        RemoteVoucherDataSource remoteVoucherDataSource = this.remoteVoucherDataSource;
        String strJoinToString$default = CollectionsKt.joinToString$default(list2, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
        anonymousClass1.label = 2;
        profileA2SAccessToken = remoteVoucherDataSource.getVoucherList(str3, strJoinToString$default, str2, anonymousClass1);
    }
}
