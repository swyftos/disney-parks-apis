package com.disney.wdpro.eservices_ui.olci.domain.repository;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyContent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;", "", "getContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PetPolicyContent;", "savePetInformation", "", "numberOfPets", "", "petPolicyAcknowledge", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OlciSimplPetPolicyRepository {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void savePetInformation$default(OlciSimplPetPolicyRepository olciSimplPetPolicyRepository, int i, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: savePetInformation");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        olciSimplPetPolicyRepository.savePetInformation(i, str);
    }

    @Nullable
    PetPolicyContent getContent();

    void savePetInformation(int numberOfPets, @Nullable String petPolicyAcknowledge);
}
