package co.ujet.android.clean.data.company.source;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.clean.data.company.CompanyDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CompanyLocalDataSource implements CompanyDataSource {
    public static WeakReference d;
    public final Serializer a;
    public final SharedPreferences b;
    public Company c;

    public CompanyLocalDataSource(Context context, Uson uson) {
        this.b = context.getSharedPreferences("co.ujet.android.data.company", 0);
        this.a = uson;
    }

    @Override // co.ujet.android.clean.data.company.CompanyDataSource
    public final void a(LoadDataCallback loadDataCallback) {
        Object obj = this.c;
        if (obj != null) {
            loadDataCallback.a(obj);
            return;
        }
        Company company = (Company) this.a.deserialize(this.b.getString("company", null), Company.class);
        if (company == null) {
            loadDataCallback.a();
        } else {
            this.c = company;
            loadDataCallback.a(company);
        }
    }

    @Override // co.ujet.android.clean.data.company.CompanyDataSource
    public final void a(Company company) {
        this.b.edit().putString("company", this.a.serialize(company, Company.class)).apply();
        this.c = company;
    }
}
