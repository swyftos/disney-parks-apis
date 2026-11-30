package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;", "", "<init>", "(Ljava/lang/String;I)V", Constants.ISO_CODE_US, Constants.ISO_CODE_CA, Constants.ISO_CODE_GB, "ALL", "NONE", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum FormType {
    US,
    CA,
    GB,
    ALL,
    NONE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<FormType> getEntries() {
        return $ENTRIES;
    }
}
