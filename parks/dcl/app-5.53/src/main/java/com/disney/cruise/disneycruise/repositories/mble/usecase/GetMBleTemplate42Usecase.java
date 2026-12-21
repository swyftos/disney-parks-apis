package com.disney.cruise.disneycruise.repositories.mble.usecase;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.repositories.mble.MBleNASRepository;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.data.model.Resource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: GetMBleTemplate42Usecase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0086@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/cruise/disneycruise/repositories/mble/usecase/GetMBleTemplate42Usecase;", "", "repository", "Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepository;", "<init>", "(Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template42;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class GetMBleTemplate42Usecase {
    private final MBleNASRepository repository;

    @Inject
    public GetMBleTemplate42Usecase(MBleNASRepository mBleNASRepository) {
        Intrinsics.checkNotNullParameter(mBleNASRepository, "repository");
        this.repository = mBleNASRepository;
    }

    public final Object invoke(Continuation<? super Flow<? extends Resource<Template42>>> continuation) {
        return this.repository.getMBlContents(continuation);
    }
}
