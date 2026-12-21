package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3183p extends AbstractC3186p2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f30196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f30197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccountManager f30198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f30199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30200g;

    C3183p(W1 w10) {
        super(w10);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3186p2
    protected final boolean j() {
        Calendar calendar = Calendar.getInstance();
        this.f30196c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f30197d = language.toLowerCase(locale2) + "-" + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    final long o() {
        h();
        return this.f30200g;
    }

    public final long p() {
        k();
        return this.f30196c;
    }

    public final String q() {
        k();
        return this.f30197d;
    }

    final void r() {
        h();
        this.f30199f = null;
        this.f30200g = 0L;
    }

    final boolean s() {
        h();
        long jA = this.f30193a.c().a();
        if (jA - this.f30200g > 86400000) {
            this.f30199f = null;
        }
        Boolean bool = this.f30199f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (androidx.core.content.a.a(this.f30193a.f(), "android.permission.GET_ACCOUNTS") != 0) {
            this.f30193a.b().y().a("Permission error checking for dasher/unicorn accounts");
            this.f30200g = jA;
            this.f30199f = Boolean.FALSE;
            return false;
        }
        if (this.f30198e == null) {
            this.f30198e = AccountManager.get(this.f30193a.f());
        }
        try {
            Account[] result = this.f30198e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.f30199f = Boolean.TRUE;
                this.f30200g = jA;
                return true;
            }
            Account[] result2 = this.f30198e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f30199f = Boolean.TRUE;
                this.f30200g = jA;
                return true;
            }
            this.f30200g = jA;
            this.f30199f = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException | OperationCanceledException | IOException e10) {
            this.f30193a.b().t().b("Exception checking account types", e10);
        }
    }
}
