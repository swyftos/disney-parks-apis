package un;

import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SelectionRequest;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public interface h {
    public static final String DESTINATION_DLP = "dlp;entityType=destination";
    public static final String DESTINATION_DLR = "80008297;entityType=destination";
    public static final String DESTINATION_HKDL = "hkdl;entityType=destination";
    public static final String DESTINATION_SHDR = "shdr;entityType=destination";
    public static final String DESTINATION_WDW = "80007798;entityType=destination";

    SAYTItemResultsData a(String str, String str2) throws IOException;

    SearchItemResultsData b(String str, String str2, double d, double d2) throws IOException;

    SearchItemResultsData c(String str, String str2) throws IOException;

    void d(SelectionRequest selectionRequest) throws IOException;
}
