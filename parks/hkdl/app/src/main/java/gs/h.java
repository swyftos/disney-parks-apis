package gs;

import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SelectionRequest;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface h {
    SAYTItemResultsData a(String str, String str2) throws IOException;

    SearchItemResultsData b(String str, String str2, double d, double d2) throws IOException;

    SearchItemResultsData c(String str, String str2) throws IOException;

    void d(SelectionRequest selectionRequest) throws IOException;
}
