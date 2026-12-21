package com.go.disney.disneycruise.onboard.folio.data.local;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FolioPersonDetailDao.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0097@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0002\u0010\tJ\b\u0010\u000b\u001a\u00020\u0005H'J\u0014\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\rH'¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/local/FolioPersonDetailDao;", "", "<init>", "()V", "setPersonDetails", "", "personDetails", "", "Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertPersonDetails", "deletePersonDetails", "getPersonalDetails", "Lkotlinx/coroutines/flow/Flow;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioPersonDetailDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioPersonDetailDao.kt\ncom/go/disney/disneycruise/onboard/folio/data/local/FolioPersonDetailDao\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
public abstract class FolioPersonDetailDao {
    public abstract void deletePersonDetails();

    public abstract Flow<List<PersonDetail>> getPersonalDetails();

    public abstract Object insertPersonDetails(List<PersonDetail> list, Continuation<? super Unit> continuation);

    public Object setPersonDetails(List<PersonDetail> list, Continuation<? super Unit> continuation) {
        return setPersonDetails$suspendImpl(this, list, continuation);
    }

    static /* synthetic */ Object setPersonDetails$suspendImpl(FolioPersonDetailDao folioPersonDetailDao, List<PersonDetail> list, Continuation<? super Unit> continuation) {
        Object objInsertPersonDetails;
        folioPersonDetailDao.deletePersonDetails();
        return (list == null || (objInsertPersonDetails = folioPersonDetailDao.insertPersonDetails(list, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objInsertPersonDetails;
    }
}
