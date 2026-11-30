package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor;

import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\"\u0015\u0010\u0003\u001a\u00020\u0001*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"toChooseAnExperienceViewTypeWrapper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/ChooseAnExperienceViewTypeWrapper;", "", "viewTypeWrapper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "getViewTypeWrapper", "(Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;)Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/ChooseAnExperienceViewTypeWrapper;", "dlr-fastpass-lib_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SHDRChooseAnExperienceAdaptorKt {
    public static final ChooseAnExperienceViewTypeWrapper getViewTypeWrapper(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem) {
        Intrinsics.checkNotNullParameter(sHDRChooseAnExperienceItem, "<this>");
        if (sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.EditGroupAndChangeCategory) {
            return ChooseAnExperienceViewTypeWrapper.EditGroupAndChangeCategory;
        }
        if (sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.NormalCard) {
            return ChooseAnExperienceViewTypeWrapper.NormalCard;
        }
        if (sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.NotAvailableCard) {
            return ChooseAnExperienceViewTypeWrapper.NotAvailableCard;
        }
        if (sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.GoToDpa) {
            return ChooseAnExperienceViewTypeWrapper.GoToDpa;
        }
        if (sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.Loading) {
            return ChooseAnExperienceViewTypeWrapper.Loading;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final ChooseAnExperienceViewTypeWrapper toChooseAnExperienceViewTypeWrapper(int i) {
        for (ChooseAnExperienceViewTypeWrapper chooseAnExperienceViewTypeWrapper : ChooseAnExperienceViewTypeWrapper.values()) {
            if (i == chooseAnExperienceViewTypeWrapper.getValue()) {
                return chooseAnExperienceViewTypeWrapper;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
