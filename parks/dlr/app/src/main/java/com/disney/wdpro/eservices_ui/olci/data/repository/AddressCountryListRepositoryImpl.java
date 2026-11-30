package com.disney.wdpro.eservices_ui.olci.data.repository;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.commons.dto.Country;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/AddressCountryListRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "fetchCountryList", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/Country;", "fetchProvinceList", "", "fetchStatesList", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressCountryListRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressCountryListRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/AddressCountryListRepositoryImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,38:1\n11561#2:39\n11896#2,3:40\n*S KotlinDebug\n*F\n+ 1 AddressCountryListRepositoryImpl.kt\ncom/disney/wdpro/eservices_ui/olci/data/repository/AddressCountryListRepositoryImpl\n*L\n20#1:39\n20#1:40,3\n*E\n"})
public final class AddressCountryListRepositoryImpl implements AddressCountryListRepository {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public AddressCountryListRepositoryImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository
    @NotNull
    public List<Country> fetchCountryList() {
        String[] stringArray = this.context.getResources().getStringArray(R.array.profile_country_codes_names_and_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            Intrinsics.checkNotNull(str);
            List listSplit$default = StringsKt.split$default(str, new String[]{Constants.PIPE_CHARACTER}, false, 0, 6, (Object) null);
            arrayList.add(new Country((String) listSplit$default.get(1), (String) listSplit$default.get(0), (String) listSplit$default.get(2)));
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository
    @NotNull
    public List<String> fetchProvinceList() {
        String[] stringArray = this.context.getResources().getStringArray(R.array.canada_province_codes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt.toList(stringArray);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository
    @NotNull
    public List<String> fetchStatesList() {
        String[] stringArray = this.context.getResources().getStringArray(R.array.us_state_codes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt.toList(stringArray);
    }
}
