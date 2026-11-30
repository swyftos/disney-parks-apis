package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopass.services.dto.CBAffiliation;
import com.disney.wdpro.photopass.services.model.ARAffilliation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/AffiliationPrecondition;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/Precondition;", "userInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;)V", "validatePrecondition", "", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAffiliationPrecondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AffiliationPrecondition.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/AffiliationPrecondition\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,23:1\n774#2:24\n865#2,2:25\n1761#2,3:27\n*S KotlinDebug\n*F\n+ 1 AffiliationPrecondition.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/AffiliationPrecondition\n*L\n17#1:24\n17#1:25,2\n19#1:27,3\n*E\n"})
public final class AffiliationPrecondition implements Precondition {
    public static final int $stable = 8;

    @NotNull
    private final UserInteractor userInteractor;

    @Inject
    public AffiliationPrecondition(@NotNull UserInteractor userInteractor) {
        Intrinsics.checkNotNullParameter(userInteractor, "userInteractor");
        this.userInteractor = userInteractor;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.Precondition
    @Nullable
    public Object validatePrecondition(@NotNull ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, @NotNull Continuation<? super Boolean> continuation) {
        boolean z = false;
        if (aRPlusLensInfoDrawerUI.getAffiliations().isEmpty()) {
            return Boxing.boxBoolean(false);
        }
        List<ARAffilliation> affiliations = this.userInteractor.getUserRestriction().getAffiliations();
        ArrayList<ARAffilliation> arrayList = new ArrayList();
        for (Object obj : affiliations) {
            if (Intrinsics.areEqual(((ARAffilliation) obj).getOwn(), Boxing.boxBoolean(true))) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            loop1: for (ARAffilliation aRAffilliation : arrayList) {
                List<CBAffiliation> affiliations2 = aRPlusLensInfoDrawerUI.getAffiliations();
                if (!(affiliations2 instanceof Collection) || !affiliations2.isEmpty()) {
                    Iterator<T> it = affiliations2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((CBAffiliation) it.next()).getId(), aRAffilliation.getAffiliationId())) {
                            z = true;
                            break loop1;
                        }
                    }
                }
            }
        }
        return Boxing.boxBoolean(!z);
    }
}
