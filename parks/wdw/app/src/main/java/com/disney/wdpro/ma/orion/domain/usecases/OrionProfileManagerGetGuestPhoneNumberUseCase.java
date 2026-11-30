package com.disney.wdpro.ma.orion.domain.usecases;

import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.international_phone_numbers.e;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0096B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionProfileManagerGetGuestPhoneNumberUseCase;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGetGuestPhoneNumberUseCase;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "countries", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;Ljava/util/List;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "Ljava/util/List;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGetGuestPhoneNumberUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGetGuestPhoneNumberUseCase.kt\ncom/disney/wdpro/ma/orion/domain/usecases/OrionProfileManagerGetGuestPhoneNumberUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1#2:54\n295#3,2:55\n*S KotlinDebug\n*F\n+ 1 OrionGetGuestPhoneNumberUseCase.kt\ncom/disney/wdpro/ma/orion/domain/usecases/OrionProfileManagerGetGuestPhoneNumberUseCase\n*L\n38#1:55,2\n*E\n"})
public final class OrionProfileManagerGetGuestPhoneNumberUseCase implements OrionGetGuestPhoneNumberUseCase {

    @NotNull
    private final List<e> countries;

    @NotNull
    private final ProfileManager profileManager;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.domain.usecases.OrionProfileManagerGetGuestPhoneNumberUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.usecases.OrionProfileManagerGetGuestPhoneNumberUseCase", f = "OrionGetGuestPhoneNumberUseCase.kt", i = {}, l = {26}, m = "invoke", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OrionProfileManagerGetGuestPhoneNumberUseCase.this.invoke(this);
        }
    }

    public OrionProfileManagerGetGuestPhoneNumberUseCase(@NotNull ProfileManager profileManager, @NotNull List<? extends e> list) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        Intrinsics.checkNotNullParameter(list, "countries");
        this.profileManager = profileManager;
        this.countries = list;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0058 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:11:0x0025, B:19:0x003f, B:21:0x0048, B:23:0x004e, B:32:0x0064, B:34:0x006a, B:36:0x0070, B:46:0x0088, B:50:0x0091, B:53:0x0098, B:54:0x00a0, B:56:0x00a6, B:60:0x00b9, B:62:0x00bd, B:65:0x00c5, B:66:0x00c9, B:68:0x00cf, B:72:0x00ec, B:74:0x00f2, B:41:0x007a, B:43:0x0080, B:28:0x0058, B:30:0x005e, B:16:0x0034), top: B:79:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:11:0x0025, B:19:0x003f, B:21:0x0048, B:23:0x004e, B:32:0x0064, B:34:0x006a, B:36:0x0070, B:46:0x0088, B:50:0x0091, B:53:0x0098, B:54:0x00a0, B:56:0x00a6, B:60:0x00b9, B:62:0x00bd, B:65:0x00c5, B:66:0x00c9, B:68:0x00cf, B:72:0x00ec, B:74:0x00f2, B:41:0x007a, B:43:0x0080, B:28:0x0058, B:30:0x005e, B:16:0x0034), top: B:79:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:11:0x0025, B:19:0x003f, B:21:0x0048, B:23:0x004e, B:32:0x0064, B:34:0x006a, B:36:0x0070, B:46:0x0088, B:50:0x0091, B:53:0x0098, B:54:0x00a0, B:56:0x00a6, B:60:0x00b9, B:62:0x00bd, B:65:0x00c5, B:66:0x00c9, B:68:0x00cf, B:72:0x00ec, B:74:0x00f2, B:41:0x007a, B:43:0x0080, B:28:0x0058, B:30:0x005e, B:16:0x0034), top: B:79:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:11:0x0025, B:19:0x003f, B:21:0x0048, B:23:0x004e, B:32:0x0064, B:34:0x006a, B:36:0x0070, B:46:0x0088, B:50:0x0091, B:53:0x0098, B:54:0x00a0, B:56:0x00a6, B:60:0x00b9, B:62:0x00bd, B:65:0x00c5, B:66:0x00c9, B:68:0x00cf, B:72:0x00ec, B:74:0x00f2, B:41:0x007a, B:43:0x0080, B:28:0x0058, B:30:0x005e, B:16:0x0034), top: B:79:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase
    @Nullable
    public Object invoke(@NotNull Continuation<? super Result<String>> continuation) {
        AnonymousClass1 anonymousClass1;
        Phone homePhone;
        String internationalPrefix;
        Phone homePhone2;
        String number;
        Object next;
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
        Object profileAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(profileAsync);
                ProfileManager profileManager = this.profileManager;
                anonymousClass1.label = 1;
                profileAsync = profileManager.getProfileAsync(anonymousClass1);
                if (profileAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(profileAsync);
            }
            Profile profile = (Profile) profileAsync;
            Phone mobilePhone = profile.getMobilePhone();
            if (mobilePhone == null || (internationalPrefix = mobilePhone.getInternationalPrefix()) == null) {
                homePhone = profile.getHomePhone();
                if (homePhone != null) {
                    internationalPrefix = homePhone.getInternationalPrefix();
                } else {
                    internationalPrefix = null;
                }
            } else {
                if (internationalPrefix.length() <= 0) {
                    internationalPrefix = null;
                }
                if (internationalPrefix == null) {
                    homePhone = profile.getHomePhone();
                    if (homePhone != null) {
                        internationalPrefix = homePhone.getInternationalPrefix();
                    } else {
                        internationalPrefix = null;
                    }
                }
            }
            Phone mobilePhone2 = profile.getMobilePhone();
            if (mobilePhone2 == null || (number = mobilePhone2.getNumber()) == null) {
                homePhone2 = profile.getHomePhone();
                if (homePhone2 != null) {
                    number = homePhone2.getNumber();
                } else {
                    number = null;
                }
            } else {
                if (number.length() <= 0) {
                    number = null;
                }
                if (number == null) {
                    homePhone2 = profile.getHomePhone();
                    if (homePhone2 != null) {
                        number = homePhone2.getNumber();
                    } else {
                        number = null;
                    }
                }
            }
            if (number != null && number.length() != 0) {
                if (internationalPrefix != null && internationalPrefix.length() != 0) {
                    Iterator<T> it = this.countries.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((e) next).b(), internationalPrefix));
                    e eVar = (e) next;
                    String strB = eVar != null ? eVar.b() : null;
                    number = PhoneNumberUtils.formatNumber(number, eVar != null ? eVar.a() : null);
                    if (strB != null) {
                        String str = Marker.ANY_NON_NULL_MARKER + strB + EADetailsManagerImpl.NAME_SPACER + number;
                        if (str != null) {
                            number = str;
                        }
                    }
                }
                return new Result.Success(number);
            }
            return new Result.Failure(new IllegalArgumentException("The phone number was null"));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
