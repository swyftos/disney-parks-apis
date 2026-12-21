package co.ujet.android.clean.domain.company.usecase;

import co.ujet.android.clean.data.company.CompanyRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.company.CompanyRepository;
import co.ujet.android.clean.entity.company.Company;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class GetCompany extends UseCase<RequestValues, ResponseValue> {
    public final CompanyRepository c;

    public static final class RequestValues implements UseCase.RequestValues {
        public final boolean a;
        public final boolean b;

        public RequestValues(boolean z) {
            this.a = z;
            this.b = false;
        }

        public RequestValues(boolean z, int i) {
            this.a = false;
            this.b = z;
        }
    }

    public static final class ResponseValue implements UseCase.ResponseValue {
        public final Company a;

        public ResponseValue(Company company) {
            this.a = company;
        }

        public final Company a() {
            return this.a;
        }
    }

    public GetCompany(CompanyRepositoryImpl companyRepositoryImpl) {
        this.c = companyRepositoryImpl;
    }

    @Override // co.ujet.android.clean.domain.UseCase
    public final void a(UseCase.RequestValues requestValues) {
        RequestValues requestValues2 = (RequestValues) requestValues;
        if (requestValues2.a) {
            this.c.a();
        }
        if (requestValues2.b) {
            this.c.b(new LoadDataCallback<Company>() { // from class: co.ujet.android.clean.domain.company.usecase.GetCompany.1
                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a(Object obj) {
                    GetCompany.this.b.a(new ResponseValue((Company) obj));
                }

                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a() {
                    GetCompany.this.b.onError();
                }
            });
        } else {
            this.c.a(new LoadDataCallback<Company>() { // from class: co.ujet.android.clean.domain.company.usecase.GetCompany.2
                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a(Object obj) {
                    GetCompany.this.b.a(new ResponseValue((Company) obj));
                }

                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a() {
                    GetCompany.this.b.onError();
                }
            });
        }
    }
}
