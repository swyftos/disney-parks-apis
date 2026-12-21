package com.disney.cruise.disneycruise.repositories.mble;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.data.model.Resource;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: MBleNASRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H¦@¢\u0006\u0002\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepository;", "", "getMBlContents", "Lkotlinx/coroutines/flow/Flow;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface MBleNASRepository {
    Object getMBlContents(Continuation<? super Flow<? extends Resource<Template42>>> continuation);
}
