package co.ujet.android.clean.data.company;

import co.ujet.android.clean.data.company.source.CompanyLocalDataSource;
import co.ujet.android.clean.data.company.source.CompanyRemoteDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.company.CompanyRepository;
import co.ujet.android.clean.entity.company.Company;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CompanyRepositoryImpl implements CompanyRepository {
    public static WeakReference d;
    public final CompanyDataSource a;
    public final CompanyDataSource b;
    public boolean c;

    public CompanyRepositoryImpl(CompanyLocalDataSource companyLocalDataSource, CompanyRemoteDataSource companyRemoteDataSource) {
        this.b = companyLocalDataSource;
        this.a = companyRemoteDataSource;
    }

    @Override // co.ujet.android.clean.domain.company.CompanyRepository
    public final void a(final LoadDataCallback loadDataCallback) {
        if (this.c) {
            this.a.a(new AnonymousClass2(loadDataCallback));
        } else {
            this.b.a(new LoadDataCallback<Company>() { // from class: co.ujet.android.clean.data.company.CompanyRepositoryImpl.1
                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a(Object obj) {
                    loadDataCallback.a((Company) obj);
                }

                @Override // co.ujet.android.clean.domain.LoadDataCallback
                public final void a() {
                    CompanyRepositoryImpl companyRepositoryImpl = CompanyRepositoryImpl.this;
                    companyRepositoryImpl.a.a(companyRepositoryImpl.new AnonymousClass2(loadDataCallback));
                }
            });
        }
    }

    @Override // co.ujet.android.clean.domain.company.CompanyRepository
    public final void b(LoadDataCallback loadDataCallback) {
        this.b.a(loadDataCallback);
    }

    @Override // co.ujet.android.clean.domain.company.CompanyRepository
    public final void a() {
        this.c = true;
    }

    /* JADX INFO: renamed from: co.ujet.android.clean.data.company.CompanyRepositoryImpl$2, reason: invalid class name */
    class AnonymousClass2 implements LoadDataCallback<Company> {
        public final /* synthetic */ LoadDataCallback a;

        public AnonymousClass2(LoadDataCallback loadDataCallback) {
            this.a = loadDataCallback;
        }

        @Override // co.ujet.android.clean.domain.LoadDataCallback
        public final void a(Object obj) {
            Company company = (Company) obj;
            CompanyRepositoryImpl.this.b.a(company);
            this.a.a(company);
            CompanyRepositoryImpl.this.c = false;
        }

        @Override // co.ujet.android.clean.domain.LoadDataCallback
        public final void a() {
            this.a.a();
        }
    }
}
