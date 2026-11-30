package com.disney.wdpro.recommender.core.viewmodels;

import androidx.lifecycle.s1;
import com.disney.wdpro.recommender.core.RecommenderOnboardingPassthroughParamsCacheImpl;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.core.model.PreferenceExperience;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import com.disney.wdpro.service.business.DestinationCode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$buildRecommendations$1", f = "OldOnboardingViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {885}, m = "invokeSuspend", n = {"selectedParkId", "guestsInParty", "startTime", "endTime", "formatter", "guestIds", "guests", "primaryGuestId", "priorityExperiences", "priorityInterests", "onboardPartyRequest", "date"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11"}, v = 1)
@SourceDebugExtension({"SMAP\nOldOnboardingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldOnboardingViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel$buildRecommendations$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,2330:1\n295#2,2:2331\n1563#2:2333\n1634#2,2:2334\n230#2,2:2336\n1636#2:2338\n37#3,2:2339\n*S KotlinDebug\n*F\n+ 1 OldOnboardingViewModel.kt\ncom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel$buildRecommendations$1\n*L\n865#1:2331,2\n872#1:2333\n872#1:2334,2\n874#1:2336,2\n872#1:2338\n882#1:2339,2\n*E\n"})
final class OldOnboardingViewModel$buildRecommendations$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ OldOnboardingViewModel this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$buildRecommendations$1$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel$buildRecommendations$1$5", f = "OldOnboardingViewModel.kt", i = {}, l = {889}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $date;
        final /* synthetic */ Ref.ObjectRef<List<String>> $guestIds;
        final /* synthetic */ Ref.ObjectRef<List<Guest>> $guests;
        final /* synthetic */ OnboardPartyRequest $onboardPartyRequest;
        final /* synthetic */ Ref.ObjectRef<String> $primaryGuestId;
        final /* synthetic */ Ref.ObjectRef<List<SelectedPreferenceOption>> $priorityExperiences;
        final /* synthetic */ List<SelectedInterestOption> $priorityInterests;
        final /* synthetic */ String $selectedParkId;
        int label;
        final /* synthetic */ OldOnboardingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(OldOnboardingViewModel oldOnboardingViewModel, String str, String str2, Ref.ObjectRef<List<String>> objectRef, Ref.ObjectRef<List<Guest>> objectRef2, OnboardPartyRequest onboardPartyRequest, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<List<SelectedPreferenceOption>> objectRef4, List<SelectedInterestOption> list, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.this$0 = oldOnboardingViewModel;
            this.$selectedParkId = str;
            this.$date = str2;
            this.$guestIds = objectRef;
            this.$guests = objectRef2;
            this.$onboardPartyRequest = onboardPartyRequest;
            this.$primaryGuestId = objectRef3;
            this.$priorityExperiences = objectRef4;
            this.$priorityInterests = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.this$0, this.$selectedParkId, this.$date, this.$guestIds, this.$guests, this.$onboardPartyRequest, this.$primaryGuestId, this.$priorityExperiences, this.$priorityInterests, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object primaryGuestAffiliations;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OldOnboardingViewModel oldOnboardingViewModel = this.this$0;
                this.label = 1;
                primaryGuestAffiliations = oldOnboardingViewModel.getPrimaryGuestAffiliations(this);
                if (primaryGuestAffiliations == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                primaryGuestAffiliations = obj;
            }
            this.this$0.getRecommenderManager().buildRecommendations(this.$selectedParkId, this.$date, (List) primaryGuestAffiliations, (List) this.$guestIds.element, (List) this.$guests.element, this.$onboardPartyRequest, (String) this.$primaryGuestId.element, (List) this.$priorityExperiences.element, this.$priorityInterests, (Boolean) this.this$0.heightToggle.getValue(), (Boolean) this.this$0.accessibilityToggle.getValue(), (Boolean) this.this$0._isEditingPreferences.getValue(), this.this$0._isParkOpen, this.this$0._isParkClose);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldOnboardingViewModel$buildRecommendations$1(OldOnboardingViewModel oldOnboardingViewModel, Continuation<? super OldOnboardingViewModel$buildRecommendations$1> continuation) {
        super(2, continuation);
        this.this$0 = oldOnboardingViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OldOnboardingViewModel$buildRecommendations$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        List list;
        List selectedInterests;
        OnboardPartyRequest onboardPartyRequest;
        String str2;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        PreferenceExperience preferenceExperience;
        Object next;
        String guestId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object value = this.this$0.selectedParkId.getValue();
            if (value == null) {
                throw new IllegalStateException("Required value was null.");
            }
            str = (String) value;
            Object value2 = this.this$0.guestsInParty.getValue();
            if (value2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            List list2 = (List) value2;
            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            String str3 = "";
            objectRef5.element = "";
            Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
            objectRef6.element = "";
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Long l = (Long) this.this$0.selectedStartTime.getValue();
            if (l != null) {
                String str4 = simpleDateFormat.format(new Date(l.longValue()));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                objectRef5.element = str4;
            }
            Long l2 = (Long) this.this$0.selectedEndTime.getValue();
            if (l2 != null) {
                String str5 = simpleDateFormat.format(new Date(l2.longValue()));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                objectRef6.element = str5;
            }
            Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
            Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
            OldOnboardingViewModel oldOnboardingViewModel = this.this$0;
            Pair pairGenerateGuestsAndGuestIdsList = oldOnboardingViewModel.getLinkedGuestUtils().generateGuestsAndGuestIdsList(list2);
            objectRef7.element = pairGenerateGuestsAndGuestIdsList.getFirst();
            objectRef8.element = pairGenerateGuestsAndGuestIdsList.getSecond();
            if (oldOnboardingViewModel.getDestinationCode() != DestinationCode.DLR) {
                Iterator it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ILinkedGuest) next).isPrimaryGuest(), Boxing.boxBoolean(true)));
                ILinkedGuest iLinkedGuest = (ILinkedGuest) next;
                if (iLinkedGuest != null && (guestId = iLinkedGuest.getGuestId()) != null) {
                    str3 = guestId;
                }
                objectRef9.element = str3;
            }
            Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
            Set set = (Set) this.this$0.selectedPriorityExperiences.getValue();
            if (set != null) {
                OldOnboardingViewModel oldOnboardingViewModel2 = this.this$0;
                Set<String> set2 = set;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                for (String str6 : set2) {
                    Object value3 = oldOnboardingViewModel2.priorityExperiences$recommender_lib_release().getValue();
                    Intrinsics.checkNotNull(value3);
                    Iterator<T> it2 = ((PreferenceCategory) value3).getPreferences().iterator();
                    do {
                        if (!it2.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        preferenceExperience = (PreferenceExperience) it2.next();
                    } while (!Intrinsics.areEqual(preferenceExperience.getFacilityId(), str6));
                    arrayList.add(new SelectedPreferenceOption(preferenceExperience.getOptionId(), str6));
                    list2 = list2;
                }
                list = list2;
                objectRef10.element = arrayList;
            } else {
                list = list2;
            }
            selectedInterests = this.this$0.getSelectedInterests();
            onboardPartyRequest = new OnboardPartyRequest((String) objectRef5.element, (String) objectRef6.element, (String[]) ((Collection) objectRef7.element).toArray(new String[0]), (Guest[]) ((Collection) objectRef8.element).toArray(new Guest[0]));
            String itineraryDateOrSelectedDateString$recommender_lib_release = this.this$0.getItineraryDateOrSelectedDateString$recommender_lib_release();
            RecommenderOnboardingPassthroughParamsCacheImpl recommenderOnboardingPassthroughParamsCacheImpl = this.this$0.sharedPassthroughParams;
            this.L$0 = str;
            this.L$1 = SpillingKt.nullOutSpilledVariable(list);
            this.L$2 = SpillingKt.nullOutSpilledVariable(objectRef5);
            this.L$3 = SpillingKt.nullOutSpilledVariable(objectRef6);
            this.L$4 = SpillingKt.nullOutSpilledVariable(simpleDateFormat);
            this.L$5 = objectRef7;
            this.L$6 = objectRef8;
            this.L$7 = objectRef9;
            this.L$8 = objectRef10;
            this.L$9 = selectedInterests;
            this.L$10 = onboardPartyRequest;
            this.L$11 = itineraryDateOrSelectedDateString$recommender_lib_release;
            this.label = 1;
            if (recommenderOnboardingPassthroughParamsCacheImpl.setOnboardingSelectedDate(itineraryDateOrSelectedDateString$recommender_lib_release, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = itineraryDateOrSelectedDateString$recommender_lib_release;
            objectRef = objectRef10;
            objectRef2 = objectRef7;
            objectRef3 = objectRef8;
            objectRef4 = objectRef9;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str7 = (String) this.L$11;
            onboardPartyRequest = (OnboardPartyRequest) this.L$10;
            selectedInterests = (List) this.L$9;
            Ref.ObjectRef objectRef11 = (Ref.ObjectRef) this.L$8;
            Ref.ObjectRef objectRef12 = (Ref.ObjectRef) this.L$7;
            Ref.ObjectRef objectRef13 = (Ref.ObjectRef) this.L$6;
            Ref.ObjectRef objectRef14 = (Ref.ObjectRef) this.L$5;
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            str2 = str7;
            objectRef = objectRef11;
            objectRef4 = objectRef12;
            objectRef3 = objectRef13;
            objectRef2 = objectRef14;
        }
        OnboardPartyRequest onboardPartyRequest2 = onboardPartyRequest;
        List list3 = selectedInterests;
        String str8 = str;
        if (!this.this$0._ignoreGenerateItineraryAttempt) {
            i.d(s1.a(this.this$0), (CoroutineContext) null, (r0) null, new AnonymousClass5(this.this$0, str8, str2, objectRef2, objectRef3, onboardPartyRequest2, objectRef4, objectRef, list3, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
