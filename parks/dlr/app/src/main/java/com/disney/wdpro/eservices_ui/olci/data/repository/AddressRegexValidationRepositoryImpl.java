package com.disney.wdpro.eservices_ui.olci.data.repository;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.FormType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/repository/AddressRegexValidationRepositoryImpl;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRegexValidationRepository;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getZipCodeRegex", "", "formType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;", "getAddressRegex", "getCityTownRegex", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddressRegexValidationRepositoryImpl implements AddressRegexValidationRepository {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FormType.values().length];
            try {
                iArr[FormType.US.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FormType.CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FormType.GB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FormType.ALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public AddressRegexValidationRepositoryImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository
    @NotNull
    public String getAddressRegex() {
        String string = this.context.getString(R.string.regex_empty_or_at_least_one_letter);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository
    @NotNull
    public String getCityTownRegex() {
        String string = this.context.getString(R.string.regex_city_min_char);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository
    @NotNull
    public String getZipCodeRegex(@NotNull FormType formType) {
        Intrinsics.checkNotNullParameter(formType, "formType");
        int i = WhenMappings.$EnumSwitchMapping$0[formType.ordinal()];
        if (i == 1) {
            String string = this.context.getString(R.string.regex_us_ca_postalcode);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (i == 2) {
            String string2 = this.context.getString(R.string.regex_ca_postalcode);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i == 3) {
            String string3 = this.context.getString(R.string.regex_uk_postalcode);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (i != 4) {
            return "";
        }
        String string4 = this.context.getString(R.string.regex_worldwide_postalcode);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }
}
