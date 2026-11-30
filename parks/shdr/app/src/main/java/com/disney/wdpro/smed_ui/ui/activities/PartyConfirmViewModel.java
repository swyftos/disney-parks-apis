package com.disney.wdpro.smed_ui.ui.activities;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.smed_ui.model.PartyMemberModel;
import com.disney.wdpro.smed_ui.model.PartyToSmedModel;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyCreateParty;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/PartyConfirmViewModel;", "Landroidx/lifecycle/ViewModel;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "partyToSmedModel", "Lcom/disney/wdpro/smed_ui/model/PartyToSmedModel;", "getPartyToSmedModel", "()Lcom/disney/wdpro/smed_ui/model/PartyToSmedModel;", "setPartyToSmedModel", "(Lcom/disney/wdpro/smed_ui/model/PartyToSmedModel;)V", "init", "", "arguments", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "initRefresh", "Lkotlinx/coroutines/Job;", "getVid", "", "", "getVidSize", "getVidAPSize", "getVidTicketSize", "getTermsAndCondition", "Lcom/disney/wdpro/support/acp/model/HarmonyCreateParty$TermsAndConditions;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class PartyConfirmViewModel extends ViewModel {
    private final ACPUtils acpUtils;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    public PartyToSmedModel partyToSmedModel;

    /* JADX INFO: renamed from: com.disney.wdpro.smed_ui.ui.activities.PartyConfirmViewModel$initRefresh$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.smed_ui.ui.activities.PartyConfirmViewModel$initRefresh$1", f = "PartyConfirmViewModel.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    @Inject
    public PartyConfirmViewModel(ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.acpUtils = acpUtils;
        this.coroutineExceptionHandler = new PartyConfirmViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);
    }

    private final Job initRefresh() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new AnonymousClass1(null), 2, null);
    }

    public final PartyToSmedModel getPartyToSmedModel() {
        PartyToSmedModel partyToSmedModel = this.partyToSmedModel;
        if (partyToSmedModel != null) {
            return partyToSmedModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partyToSmedModel");
        return null;
    }

    public final HarmonyCreateParty.TermsAndConditions getTermsAndCondition() {
        return this.acpUtils.getHarmonyCreateParty().getTermsAndConditions();
    }

    public final List<String> getVid() {
        List<PartyMemberModel> member = getPartyToSmedModel().getMember();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(member, 10));
        Iterator<T> it = member.iterator();
        while (it.hasNext()) {
            arrayList.add(((PartyMemberModel) it.next()).getOriginalVisualId());
        }
        return arrayList;
    }

    public final String getVidAPSize() {
        List<PartyMemberModel> member = getPartyToSmedModel().getMember();
        int i = 0;
        if (!(member instanceof Collection) || !member.isEmpty()) {
            Iterator<T> it = member.iterator();
            while (it.hasNext()) {
                if (((PartyMemberModel) it.next()).isAP() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return String.valueOf(i);
    }

    public final String getVidSize() {
        return String.valueOf(getPartyToSmedModel().getMember().size());
    }

    public final String getVidTicketSize() {
        List<PartyMemberModel> member = getPartyToSmedModel().getMember();
        int i = 0;
        if (!(member instanceof Collection) || !member.isEmpty()) {
            Iterator<T> it = member.iterator();
            while (it.hasNext()) {
                if (!((PartyMemberModel) it.next()).isAP() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return String.valueOf(i);
    }

    public final void init(PartyToSmedModel arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (this.partyToSmedModel == null) {
            setPartyToSmedModel(arguments);
            initRefresh();
        }
    }

    public final void setPartyToSmedModel(PartyToSmedModel partyToSmedModel) {
        Intrinsics.checkNotNullParameter(partyToSmedModel, "<set-?>");
        this.partyToSmedModel = partyToSmedModel;
    }
}
