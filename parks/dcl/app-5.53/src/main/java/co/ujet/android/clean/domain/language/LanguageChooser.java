package co.ujet.android.clean.domain.language;

import android.text.TextUtils;
import co.ujet.android.clean.data.company.CompanyRepositoryImpl;
import co.ujet.android.clean.data.device.DeviceRepositoryImpl;
import co.ujet.android.clean.data.enduser.EndUserRepositoryImpl;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.domain.company.CompanyRepository;
import co.ujet.android.clean.domain.device.DeviceRepository;
import co.ujet.android.clean.domain.enduser.EndUserRepository;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.company.Language;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.internal.Configuration;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class LanguageChooser {
    public final Locale a;
    public final Configuration b;
    public final CompanyRepository c;
    public final EndUserRepository d;
    public final DeviceRepository e;
    public final LocalRepository f;
    public Callback g;

    public interface Callback {
        void a(String str);
    }

    public LanguageChooser(Locale locale, Configuration configuration, CompanyRepositoryImpl companyRepositoryImpl, EndUserRepositoryImpl endUserRepositoryImpl, DeviceRepositoryImpl deviceRepositoryImpl, LocalRepository localRepository) {
        this.a = locale;
        this.b = configuration;
        this.c = companyRepositoryImpl;
        this.d = endUserRepositoryImpl;
        this.e = deviceRepositoryImpl;
        this.f = localRepository;
    }

    public final void a(Callback callback) {
        this.g = callback;
        this.d.b(new LoadDataCallback<String>() { // from class: co.ujet.android.clean.domain.language.LanguageChooser.1
            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a(Object obj) {
                final String str = (String) obj;
                final LanguageChooser languageChooser = LanguageChooser.this;
                languageChooser.c.a(new LoadDataCallback<Company>() { // from class: co.ujet.android.clean.domain.language.LanguageChooser.2
                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a(Object obj2) {
                        Company company = (Company) obj2;
                        if (LanguageChooser.this.a(company, str)) {
                            LanguageChooser.this.a(str);
                        } else {
                            LanguageChooser.this.a(company);
                        }
                    }

                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a() {
                        LanguageChooser.this.a(Locale.ENGLISH.getLanguage());
                    }
                });
            }

            @Override // co.ujet.android.clean.domain.LoadDataCallback
            public final void a() {
                final LanguageChooser languageChooser = LanguageChooser.this;
                languageChooser.c.a(new LoadDataCallback<Company>() { // from class: co.ujet.android.clean.domain.language.LanguageChooser.3
                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a(Object obj) {
                        LanguageChooser.this.a((Company) obj);
                    }

                    @Override // co.ujet.android.clean.domain.LoadDataCallback
                    public final void a() {
                        LanguageChooser.this.a(Locale.ENGLISH.getLanguage());
                    }
                });
            }
        });
    }

    public final void a(Company company) {
        String language;
        if (company.c().length <= 0) {
            a(Locale.ENGLISH.getLanguage());
            return;
        }
        if (!TextUtils.isEmpty(this.b.f) && a(company, this.b.f)) {
            language = this.b.f;
        } else if (a(company, this.a.toLanguageTag())) {
            language = this.a.toLanguageTag();
        } else if (a(company, this.a.getLanguage())) {
            language = this.a.getLanguage();
        } else {
            Locale locale = Locale.ENGLISH;
            language = a(company, locale.getLanguage()) ? locale.getLanguage() : company.c()[0].a();
        }
        a(language);
    }

    public final boolean a(Company company, String str) {
        for (Language language : company.c()) {
            if (language.a().equals(str)) {
                for (String str2 : this.e.b()) {
                    if (str2.equals(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void a(String str) {
        this.f.setUserPreferredLanguage(str);
        Callback callback = this.g;
        if (callback != null) {
            callback.a(str);
        }
    }
}
