package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassAllPartyMembers;
import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassPartyMember;
import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassPartyMemberConflict;
import com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassTicketTypes;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestInfo;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestPhoto;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRSBPSelectedParty;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDSPExtensUtilsKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspExpansionAcpUtils;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.fastpassui.commons.MemberConflict;
import com.disney.wdpro.guestphotolib.utils.RemoteConfigUtil;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.sorter.SimplifiedChineseSorter;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u00101\u001a\u0002022\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u00103\u001a\u000204H\u0002J\u0016\u00105\u001a\u0002062\f\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0018H\u0002J\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0082@¢\u0006\u0002\u0010:J\b\u0010;\u001a\u000202H\u0002J\u0012\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018*\u00020BH\u0002J\u0018\u0010E\u001a\u00020\u00152\u0006\u0010F\u001a\u00020=2\u0006\u0010G\u001a\u00020=H\u0002J\u0018\u0010J\u001a\u0002042\u0006\u0010K\u001a\u00020=2\u0006\u0010L\u001a\u00020=H\u0002J\u001a\u0010M\u001a\u0002022\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u0010K\u001a\u00020=H\u0002J\u0010\u0010O\u001a\u0002022\u0006\u0010K\u001a\u00020=H\u0002J\u0016\u0010P\u001a\u0002022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0006\u0010Q\u001a\u000204J\b\u0010U\u001a\u000202H\u0002J\u0006\u0010V\u001a\u000202J\u0016\u0010W\u001a\u00020X2\f\u0010R\u001a\b\u0012\u0004\u0012\u0002080\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u001c\u0010#\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00150\u00150\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010<\u001a\u00020=*\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0018\u0010C\u001a\u00020=*\u00020>8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010@R\u0018\u0010H\u001a\u000206*\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR&\u0010R\u001a\b\u0012\u0004\u0012\u0002080\u0018*\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRCreatePartyViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/app/Application;", "time", "Lcom/disney/wdpro/commons/Time;", "standByPassManager", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "trackingHelper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;)V", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyArguments;", "getArguments", "()Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyArguments;", "setArguments", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyArguments;)V", "maxSelectSize", "", "_items", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem;", FacilityTypeSelectorFragment.ITEMS_ARGS, "Landroidx/lifecycle/LiveData;", "getItems", "()Landroidx/lifecycle/LiveData;", "_event", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/CreatePartyEvent;", "event", "getEvent", "_selectedSize", "kotlin.jvm.PlatformType", "selectedSize", "getSelectedSize", "createPartyAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$CreateParty;", "commonAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$Common;", "linkTicketItem", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$LinkTicket;", "noDataItem", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$NoData;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "init", "", "initRefresh", "Lkotlinx/coroutines/Job;", "checkLastSelection", "", "normalItems", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRCreatePartyItem$Normal;", "loadCardItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearUI", "displayName", "", "Lcom/disney/wdpro/dlr/fastpass_lib/choose_party/model/DLRFastPassPartyMember;", "getDisplayName", "(Lcom/disney/wdpro/dlr/fastpass_lib/choose_party/model/DLRFastPassPartyMember;)Ljava/lang/String;", "toSHDRCreatePartyCardItem", "Lcom/disney/wdpro/dlr/fastpass_lib/choose_party/model/DLRFastPassAllPartyMembers;", "formattedDateString", "getFormattedDateString", "compareCreatePartyGuestName", "left", "right", "isIDEndingIn", "(Ljava/lang/String;)Z", "onClickShowPhoto", "id", "name", "onClickEditName", "nickname", "onClickItem", "updateItemsWithSizeCheck", "onBackToCreateParty", "selectedItems", "getSelectedItems", "(Ljava/util/List;)Ljava/util/List;", "onClickLinkTicket", "navigateToChooseAnExperience", "generateChooseAnExperienceArguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRCreatePartyViewModel extends ViewModel {
    private final SingleLiveEvent<CreatePartyEvent> _event;
    private final MutableLiveData _items;
    private final MutableLiveData _selectedSize;
    public SHDRCreatePartyArguments arguments;
    private final SHDRDspExpansionAcpUtils.Common commonAcp;
    private final Application context;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private final SHDRDspExpansionAcpUtils.CreateParty createPartyAcp;
    private final LiveData event;
    private final LiveData items;
    private final SHDRCreatePartyItem.LinkTicket linkTicketItem;
    private final int maxSelectSize;
    private final SHDRCreatePartyItem.NoData noDataItem;
    private final LiveData selectedSize;
    private final SHDRStandByPassManager standByPassManager;
    private final Time time;
    private final SHDRSBPTrackingHelper trackingHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$initRefresh$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$initRefresh$1", f = "SHDRCreatePartyViewModel.kt", l = {115}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRCreatePartyViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SHDRCreatePartyViewModel.this._items.setValue(CollectionsKt.listOf(SHDRCreatePartyViewModel.this.linkTicketItem));
                SHDRCreatePartyViewModel.this._event.setValue(new CreatePartyEvent.Loading(true));
                SHDRCreatePartyViewModel sHDRCreatePartyViewModel = SHDRCreatePartyViewModel.this;
                this.label = 1;
                obj = sHDRCreatePartyViewModel.loadCardItems(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof SHDRCreatePartyItem.Normal) {
                    arrayList.add(obj2);
                }
            }
            if (SHDRCreatePartyViewModel.this.checkLastSelection(arrayList)) {
                SHDRCreatePartyViewModel.this.navigateToChooseAnExperience();
            } else if (list.isEmpty()) {
                SHDRCreatePartyViewModel.this._event.setValue(CreatePartyEvent.LinkTicket.INSTANCE);
                SHDRCreatePartyViewModel.this._items.setValue(CollectionsKt.listOf(SHDRCreatePartyViewModel.this.noDataItem));
            } else {
                SHDRCreatePartyViewModel.this._items.setValue(CollectionsKt.plus((Collection) CollectionsKt.listOf(SHDRCreatePartyViewModel.this.linkTicketItem), (Iterable) list));
            }
            SHDRCreatePartyViewModel.this._event.setValue(new CreatePartyEvent.Loading(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$loadCardItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel", f = "SHDRCreatePartyViewModel.kt", l = {152, 153}, m = "loadCardItems")
    static final class C03381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03381(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRCreatePartyViewModel.this.loadCardItems(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$onBackToCreateParty$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$onBackToCreateParty$1", f = "SHDRCreatePartyViewModel.kt", l = {359}, m = "invokeSuspend")
    static final class C03391 extends SuspendLambda implements Function2 {
        int label;

        C03391(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRCreatePartyViewModel.this.new C03391(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objLoadCardItems;
            List listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SHDRCreatePartyViewModel.this._event.setValue(new CreatePartyEvent.Loading(true));
                SHDRCreatePartyViewModel sHDRCreatePartyViewModel = SHDRCreatePartyViewModel.this;
                this.label = 1;
                objLoadCardItems = sHDRCreatePartyViewModel.loadCardItems(this);
                if (objLoadCardItems == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objLoadCardItems = obj;
            }
            List list = (List) objLoadCardItems;
            if (list.isEmpty()) {
                SHDRCreatePartyViewModel.this._items.setValue(CollectionsKt.listOf(SHDRCreatePartyViewModel.this.noDataItem));
                SHDRCreatePartyViewModel.this._event.setValue(new CreatePartyEvent.Loading(false));
                return Unit.INSTANCE;
            }
            List list2 = (List) SHDRCreatePartyViewModel.this._items.getValue();
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    if (obj2 instanceof SHDRCreatePartyItem.Normal) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (((SHDRCreatePartyItem.Normal) obj3).isSelected()) {
                        arrayList2.add(obj3);
                    }
                }
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(((SHDRCreatePartyItem.Normal) it.next()).getId());
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<Object> list3 = list;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Object objCopy$default : list3) {
                if (objCopy$default instanceof SHDRCreatePartyItem.Normal) {
                    SHDRCreatePartyItem.Normal normal = (SHDRCreatePartyItem.Normal) objCopy$default;
                    if (listEmptyList.contains(normal.getId())) {
                        objCopy$default = SHDRCreatePartyItem.Normal.copy$default(normal, null, null, null, false, false, false, null, true, null, null, null, null, 3967, null);
                    }
                }
                arrayList3.add(objCopy$default);
            }
            SHDRCreatePartyViewModel sHDRCreatePartyViewModel2 = SHDRCreatePartyViewModel.this;
            sHDRCreatePartyViewModel2.updateItemsWithSizeCheck(CollectionsKt.plus((Collection) CollectionsKt.listOf(sHDRCreatePartyViewModel2.linkTicketItem), (Iterable) arrayList3));
            SHDRCreatePartyViewModel.this._event.setValue(new CreatePartyEvent.Loading(false));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$onClickShowPhoto$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$onClickShowPhoto$1", f = "SHDRCreatePartyViewModel.kt", l = {320}, m = "invokeSuspend")
    static final class C03401 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03401(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$id = str;
            this.$name = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRCreatePartyViewModel.this.new C03401(this.$id, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SHDRStandByPassManager sHDRStandByPassManager = SHDRCreatePartyViewModel.this.standByPassManager;
                String str = this.$id;
                this.label = 1;
                obj = sHDRStandByPassManager.getGuestImage(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SHDRCreatePartyViewModel.this._event.setValue(new CreatePartyEvent.ShowPhoto(new SHDRGuestPhoto((String) obj, this.$name)));
            return Unit.INSTANCE;
        }
    }

    @Inject
    public SHDRCreatePartyViewModel(Application context, Time time, SHDRStandByPassManager standByPassManager, ACPUtils acpUtils, SHDRSBPTrackingHelper trackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(standByPassManager, "standByPassManager");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(trackingHelper, "trackingHelper");
        this.context = context;
        this.time = time;
        this.standByPassManager = standByPassManager;
        this.trackingHelper = trackingHelper;
        this.maxSelectSize = 5;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._items = mutableLiveData;
        this.items = mutableLiveData;
        SingleLiveEvent<CreatePartyEvent> singleLiveEvent = new SingleLiveEvent<>();
        this._event = singleLiveEvent;
        this.event = singleLiveEvent;
        MutableLiveData mutableLiveData2 = new MutableLiveData(0);
        this._selectedSize = mutableLiveData2;
        this.selectedSize = mutableLiveData2;
        SHDRDspExpansionAcpUtils.CreateParty createParty = new SHDRDspExpansionAcpUtils.CreateParty(acpUtils);
        this.createPartyAcp = createParty;
        this.commonAcp = new SHDRDspExpansionAcpUtils.Common(acpUtils);
        this.linkTicketItem = new SHDRCreatePartyItem.LinkTicket(String.valueOf(UUID.randomUUID().getMostSignificantBits()), new SHDRCreatePartyViewModel$linkTicketItem$1(this), createParty.getLinkTicket());
        this.noDataItem = new SHDRCreatePartyItem.NoData(String.valueOf(UUID.randomUUID().getMostSignificantBits()), new SHDRCreatePartyViewModel$noDataItem$1(this), createParty.getLinkTicket());
        this.coroutineExceptionHandler = new SHDRCreatePartyViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkLastSelection(List<SHDRCreatePartyItem.Normal> normalItems) {
        SHDRSBPSelectedParty sHDRSBPSelectedParty;
        List<String> guestIds;
        if (!getArguments().getNeedCheckLastSelection() || (sHDRSBPSelectedParty = (SHDRSBPSelectedParty) SharedPreferenceUtility.getObject(this.context, SHDRSBPSelectedParty.class.getSimpleName(), null, SHDRSBPSelectedParty.class)) == null || (guestIds = sHDRSBPSelectedParty.getGuestIds()) == null) {
            return false;
        }
        List<SHDRCreatePartyItem.Normal> list = normalItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SHDRCreatePartyItem.Normal) it.next()).getId());
        }
        List<String> list2 = guestIds;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (!arrayList.contains((String) it2.next())) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SHDRCreatePartyItem.Normal normal : list) {
            arrayList2.add(SHDRCreatePartyItem.Normal.copy$default(normal, null, null, null, false, false, false, null, guestIds.contains(normal.getId()), null, null, null, null, 3967, null));
        }
        this._items.setValue(CollectionsKt.plus((Collection) CollectionsKt.listOf(this.linkTicketItem), (Iterable) arrayList2));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearUI() {
        this._items.setValue(CollectionsKt.listOf(this.noDataItem));
        this._event.setValue(new CreatePartyEvent.Loading(false));
    }

    private final int compareCreatePartyGuestName(String left, String right) {
        String str = SimplifiedChineseSorter.format(left, true);
        String str2 = SimplifiedChineseSorter.format(right, true);
        if (isIDEndingIn(left) || isIDEndingIn(right)) {
            return ComparisonChain.start().compareFalseFirst(isIDEndingIn(left), isIDEndingIn(right)).compare(str, str2, Ordering.natural().nullsFirst()).result();
        }
        return (SimplifiedChineseSorter.isChineseCharStart(str) && SimplifiedChineseSorter.isChineseCharStart(str2)) ? Collator.getInstance(Locale.SIMPLIFIED_CHINESE).compare(str, str2) : ComparisonChain.start().compareTrueFirst(SimplifiedChineseSorter.isChineseCharStart(str), SimplifiedChineseSorter.isChineseCharStart(str2)).compare(str, str2, Ordering.natural().nullsFirst()).result();
    }

    private final SHDRChooseAnExperienceArguments generateChooseAnExperienceArguments(List<SHDRCreatePartyItem.Normal> selectedItems) {
        List<SHDRCreatePartyItem.Normal> list = selectedItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SHDRCreatePartyItem.Normal normal : list) {
            arrayList.add(new SHDRGuestInfo(normal.getId(), normal.getImgUrl(), normal.getName(), normal.getTicketOrPassName(), normal.isTicket()));
        }
        return new SHDRChooseAnExperienceArguments(getArguments().getCategoryCode(), arrayList, getArguments().getSbpFacilitySequence());
    }

    private final String getDisplayName(DLRFastPassPartyMember dLRFastPassPartyMember) {
        String id = dLRFastPassPartyMember.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String strSubstring = id.substring(dLRFastPassPartyMember.getId().length() - 4, dLRFastPassPartyMember.getId().length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (dLRFastPassPartyMember.getName() != null) {
            String name = dLRFastPassPartyMember.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String string = this.context.getResources().getString(R.string.dlr_fp_valid_name);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (new Regex(string).matches(name)) {
                return dLRFastPassPartyMember.getName() + " " + strSubstring;
            }
        }
        return this.context.getResources().getString(R.string.dlr_fp_default_name) + " " + strSubstring;
    }

    private final String getFormattedDateString(DLRFastPassPartyMember dLRFastPassPartyMember) {
        String date = this.time.formatDate(dLRFastPassPartyMember.getStartDateTime(), this.context.getResources().getString(R.string.create_party_year_month_day_format));
        String date2 = this.time.formatDate(dLRFastPassPartyMember.getEndDateTime(), this.context.getResources().getString(R.string.create_party_year_month_day_format));
        if (Intrinsics.areEqual(date, date2)) {
            Intrinsics.checkNotNull(date);
            return date;
        }
        return date + " - " + date2;
    }

    private final List<SHDRCreatePartyItem.Normal> getSelectedItems(List<? extends SHDRCreatePartyItem> list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof SHDRCreatePartyItem.Normal) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((SHDRCreatePartyItem.Normal) obj2).isSelected()) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    private final Job initRefresh() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new AnonymousClass1(null), 2, null);
    }

    private final boolean isIDEndingIn(String str) {
        String string = this.context.getString(R.string.dlr_fp_default_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.startsWith$default(str, string, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        if (r6 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadCardItems(kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel.C03381
            if (r0 == 0) goto L13
            r0 = r6
            com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$loadCardItems$1 r0 = (com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel.C03381) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$loadCardItems$1 r0 = new com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$loadCardItems$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.L$0
            com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel r5 = (com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L66
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$0
            com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel r5 = (com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L41:
            kotlin.ResultKt.throwOnFailure(r6)
            com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager r6 = r5.standByPassManager
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.cleanPartyCache(r0)
            if (r6 != r1) goto L51
            goto L65
        L51:
            com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager r6 = r5.standByPassManager
            com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRCreatePartyArguments r2 = r5.getArguments()
            java.lang.String r2 = r2.getCategoryCode()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.createParty(r2, r0)
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassAllPartyMembers r6 = (com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassAllPartyMembers) r6
            java.util.List r5 = r5.toSHDRCreatePartyCardItem(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel.loadCardItems(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void onClickEditName(String nickname, String id) {
        this._event.setValue(new CreatePartyEvent.EditName(nickname, id));
    }

    private final void onClickItem(String id) {
        List<? extends SHDRCreatePartyItem> mutableList;
        List list = (List) this._items.getValue();
        if (list == null || (mutableList = CollectionsKt.toMutableList((Collection) list)) == null) {
            return;
        }
        Iterator<? extends SHDRCreatePartyItem> it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getId(), id)) {
                break;
            } else {
                i++;
            }
        }
        SHDRCreatePartyItem sHDRCreatePartyItem = mutableList.get(i);
        if (!(sHDRCreatePartyItem instanceof SHDRCreatePartyItem.Normal)) {
            throw new IllegalArgumentException("updateItem must be SHDRCreatePartyCardItem.Normal");
        }
        SHDRCreatePartyItem.Normal normal = (SHDRCreatePartyItem.Normal) sHDRCreatePartyItem;
        mutableList.set(i, SHDRCreatePartyItem.Normal.copy$default(normal, null, null, null, false, false, false, null, !normal.isSelected(), null, null, null, null, 3967, null));
        updateItemsWithSizeCheck(mutableList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClickLinkTicket() {
        this.trackingHelper.trackCreatePartyLinkTicketClick();
        this._event.setValue(CreatePartyEvent.LinkTicket.INSTANCE);
    }

    private final Job onClickShowPhoto(String id, String name) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03401(id, name, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0108  */
    private final List<SHDRCreatePartyItem> toSHDRCreatePartyCardItem(DLRFastPassAllPartyMembers dLRFastPassAllPartyMembers) {
        List listEmptyList;
        List listEmptyList2;
        String str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List<DLRFastPassPartyMemberConflict> conflicts = dLRFastPassAllPartyMembers.getConflicts();
        Intrinsics.checkNotNullExpressionValue(conflicts, "getConflicts(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : conflicts) {
            String message = ((DLRFastPassPartyMemberConflict) obj).getMessage();
            Intrinsics.checkNotNullExpressionValue(message, "getMessage(...)");
            MemberConflict memberConflictValueOf = MemberConflict.valueOf(message);
            Object arrayList4 = linkedHashMap.get(memberConflictValueOf);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(memberConflictValueOf, arrayList4);
            }
            ((List) arrayList4).add(obj);
        }
        List list = (List) linkedHashMap.get(MemberConflict.NOT_ENTERED_PARK);
        if (list != null) {
            List list2 = list;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                listEmptyList.add(((DLRFastPassPartyMemberConflict) it.next()).getGuestXid());
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list3 = (List) linkedHashMap.get(MemberConflict.BEFORE_SELECTION_TIME);
        if (list3 != null) {
            List list4 = list3;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                listEmptyList2.add(((DLRFastPassPartyMemberConflict) it2.next()).getGuestXid());
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        boolean enableGuestPhoto = RemoteConfigUtil.getEnableGuestPhoto(this.context);
        Iterator<DLRFastPassPartyMember> it3 = dLRFastPassAllPartyMembers.getPartyMembers().iterator();
        while (it3.hasNext()) {
            final DLRFastPassPartyMember next = it3.next();
            final String id = next.getId();
            Intrinsics.checkNotNull(next);
            final String displayName = getDisplayName(next);
            boolean z = next.getTicketType() == DLRFastPassTicketTypes.TICKET;
            String ticketAgeGroupName = next.getTicketAgeGroupName();
            if (ticketAgeGroupName != null) {
                str = " - " + ticketAgeGroupName;
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            String ticketTypeName = next.getTicketTypeName();
            String str2 = (ticketTypeName != null ? ticketTypeName : "") + str;
            String passImageUrl = next.getPassImageUrl();
            String formattedDateString = getFormattedDateString(next);
            String id2 = next.getId();
            if (listEmptyList.contains(id2)) {
                Intrinsics.checkNotNull(id);
                boolean z2 = enableGuestPhoto;
                enableGuestPhoto = z2;
                arrayList2.add(new SHDRCreatePartyItem.NotInPark(id, passImageUrl, displayName, z, z2, str2, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$8(this.f$0, id, displayName);
                    }
                }, this.createPartyAcp.getNotInPark(), formattedDateString));
            } else {
                if (listEmptyList2.contains(id2)) {
                    boolean zIsNextSelectionLimit = next.isNextSelectionLimit();
                    Date nextSelectionTime = next.getNextSelectionTime();
                    Intrinsics.checkNotNullExpressionValue(nextSelectionTime, "getNextSelectionTime(...)");
                    String formattedString = SHDRDSPExtensUtilsKt.toFormattedString(nextSelectionTime, this.context, this.time);
                    Intrinsics.checkNotNull(id);
                    Function0 function0 = new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$9(this.f$0, id, displayName);
                        }
                    };
                    SHDRDspExpansionAcpUtils.CreateParty createParty = this.createPartyAcp;
                    String nextSelectionLimit = zIsNextSelectionLimit ? createParty.getNextSelectionLimit() : createParty.getNextSelection();
                    SHDRDspExpansionAcpUtils.CreateParty createParty2 = this.createPartyAcp;
                    arrayList3.add(new SHDRCreatePartyItem.NextSelection(id, passImageUrl, displayName, str2, z, enableGuestPhoto, formattedString, function0, nextSelectionLimit, zIsNextSelectionLimit ? createParty2.getNextSelectionLimitNotice() : createParty2.getNextSelectionNotice(), zIsNextSelectionLimit, formattedDateString, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$10(this.f$0, next, id);
                        }
                    }));
                } else {
                    Intrinsics.checkNotNull(id);
                    arrayList.add(new SHDRCreatePartyItem.Normal(id, passImageUrl, displayName, z, true, enableGuestPhoto, str2, false, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$11(this.f$0, id);
                        }
                    }, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$12(this.f$0, id, displayName);
                        }
                    }, formattedDateString, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$13(this.f$0, next, id);
                        }
                    }));
                }
                it3 = it3;
            }
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return Integer.valueOf(SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$14(this.f$0, (SHDRCreatePartyItem.Normal) obj2, (SHDRCreatePartyItem.Normal) obj3));
            }
        };
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda9
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$15(function2, obj2, obj3);
            }
        });
        final Function2 function3 = new Function2() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return Integer.valueOf(SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$16(this.f$0, (SHDRCreatePartyItem.NextSelection) obj2, (SHDRCreatePartyItem.NextSelection) obj3));
            }
        };
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda11
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$17(function3, obj2, obj3);
            }
        });
        final Function2 function4 = new Function2() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return Integer.valueOf(SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$18(this.f$0, (SHDRCreatePartyItem.NotInPark) obj2, (SHDRCreatePartyItem.NotInPark) obj3));
            }
        };
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listSortedWith, (Iterable) listSortedWith2), (Iterable) CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRCreatePartyViewModel$$ExternalSyntheticLambda2
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return SHDRCreatePartyViewModel.toSHDRCreatePartyCardItem$lambda$19(function4, obj2, obj3);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$10(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, DLRFastPassPartyMember dLRFastPassPartyMember, String str) {
        String name = dLRFastPassPartyMember.getName();
        Intrinsics.checkNotNull(str);
        sHDRCreatePartyViewModel.onClickEditName(name, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$11(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, String str) {
        Intrinsics.checkNotNull(str);
        sHDRCreatePartyViewModel.onClickItem(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$12(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        sHDRCreatePartyViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$13(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, DLRFastPassPartyMember dLRFastPassPartyMember, String str) {
        String name = dLRFastPassPartyMember.getName();
        Intrinsics.checkNotNull(str);
        sHDRCreatePartyViewModel.onClickEditName(name, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$14(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, SHDRCreatePartyItem.Normal normal, SHDRCreatePartyItem.Normal normal2) {
        return sHDRCreatePartyViewModel.compareCreatePartyGuestName(normal.getName(), normal2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$15(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$16(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, SHDRCreatePartyItem.NextSelection nextSelection, SHDRCreatePartyItem.NextSelection nextSelection2) {
        return sHDRCreatePartyViewModel.compareCreatePartyGuestName(nextSelection.getName(), nextSelection2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$17(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$18(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, SHDRCreatePartyItem.NotInPark notInPark, SHDRCreatePartyItem.NotInPark notInPark2) {
        return sHDRCreatePartyViewModel.compareCreatePartyGuestName(notInPark.getName(), notInPark2.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toSHDRCreatePartyCardItem$lambda$19(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$8(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        sHDRCreatePartyViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toSHDRCreatePartyCardItem$lambda$9(SHDRCreatePartyViewModel sHDRCreatePartyViewModel, String str, String str2) {
        Intrinsics.checkNotNull(str);
        sHDRCreatePartyViewModel.onClickShowPhoto(str, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateItemsWithSizeCheck(List<? extends SHDRCreatePartyItem> items) {
        ArrayList arrayList;
        List<SHDRCreatePartyItem.Normal> selectedItems = getSelectedItems(items);
        boolean z = selectedItems.size() != this.maxSelectSize;
        List<? extends SHDRCreatePartyItem> list = items;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object objCopy$default : list) {
            if (!(objCopy$default instanceof SHDRCreatePartyItem.Normal) || selectedItems.contains(objCopy$default)) {
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                objCopy$default = SHDRCreatePartyItem.Normal.copy$default((SHDRCreatePartyItem.Normal) objCopy$default, null, null, null, false, z, false, null, false, null, null, null, null, 4079, null);
            }
            arrayList.add(objCopy$default);
            arrayList2 = arrayList;
            selectedItems = selectedItems;
        }
        this._selectedSize.setValue(Integer.valueOf(selectedItems.size()));
        this._items.setValue(arrayList2);
    }

    public final SHDRCreatePartyArguments getArguments() {
        SHDRCreatePartyArguments sHDRCreatePartyArguments = this.arguments;
        if (sHDRCreatePartyArguments != null) {
            return sHDRCreatePartyArguments;
        }
        Intrinsics.throwUninitializedPropertyAccessException("arguments");
        return null;
    }

    public final LiveData getEvent() {
        return this.event;
    }

    public final LiveData getItems() {
        return this.items;
    }

    public final LiveData getSelectedSize() {
        return this.selectedSize;
    }

    public final void init(SHDRCreatePartyArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (this.arguments == null) {
            setArguments(arguments);
            initRefresh();
        }
    }

    public final void navigateToChooseAnExperience() {
        List<SHDRCreatePartyItem.Normal> selectedItems = getSelectedItems((List) this._items.getValue());
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArgumentsGenerateChooseAnExperienceArguments = generateChooseAnExperienceArguments(selectedItems);
        List<SHDRCreatePartyItem.Normal> list = selectedItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SHDRCreatePartyItem.Normal) it.next()).getId());
        }
        SharedPreferenceUtility.putObject(this.context, SHDRSBPSelectedParty.class.getSimpleName(), new SHDRSBPSelectedParty(arrayList), SHDRSBPSelectedParty.class);
        this.trackingHelper.trackCreatePartyPartyClick(String.valueOf(selectedItems.size()), getArguments().getFacilityIdList(), getArguments().getFacilityNameList());
        this._event.setValue(new CreatePartyEvent.NavigateToChooseAnExperience(sHDRChooseAnExperienceArgumentsGenerateChooseAnExperienceArguments));
    }

    public final Job onBackToCreateParty() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03391(null), 2, null);
    }

    public final void setArguments(SHDRCreatePartyArguments sHDRCreatePartyArguments) {
        Intrinsics.checkNotNullParameter(sHDRCreatePartyArguments, "<set-?>");
        this.arguments = sHDRCreatePartyArguments;
    }
}
