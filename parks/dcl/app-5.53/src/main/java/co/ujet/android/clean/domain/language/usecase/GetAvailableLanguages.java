package co.ujet.android.clean.domain.language.usecase;

import co.ujet.android.clean.data.company.CompanyRepositoryImpl;
import co.ujet.android.clean.data.device.DeviceRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.company.CompanyRepository;
import co.ujet.android.clean.domain.device.DeviceRepository;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.company.Language;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetAvailableLanguages extends UseCase<RequestValues, ResponseValue> {
    public final CompanyRepository c;
    public final DeviceRepository d;

    public static final class RequestValues implements UseCase.RequestValues {
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final ArrayList a;

        public ResponseValue(ArrayList arrayList) {
            this.a = arrayList;
        }
    }

    public GetAvailableLanguages(CompanyRepositoryImpl companyRepositoryImpl, DeviceRepositoryImpl deviceRepositoryImpl) {
        this.c = companyRepositoryImpl;
        this.d = deviceRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        this.c.a(new LoadDataCallback<Company>() { // from class: co.ujet.android.clean.domain.language.usecase.GetAvailableLanguages.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                GetAvailableLanguages getAvailableLanguages = GetAvailableLanguages.this;
                Language[] languageArrC = ((Company) obj).c();
                String[] strArrB = getAvailableLanguages.d.b();
                ArrayList arrayList = new ArrayList();
                for (Language language : languageArrC) {
                    for (String str : strArrB) {
                        if (str.equals(language.a())) {
                            arrayList.add(language.a());
                            break;
                        }
                    }
                }
                getAvailableLanguages.b.a(new ResponseValue(arrayList));
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                GetAvailableLanguages.this.b.onError();
            }
        });
    }
}
